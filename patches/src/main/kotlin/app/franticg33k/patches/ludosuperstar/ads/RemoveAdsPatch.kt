package app.franticg33k.patches.ludosuperstar.ads

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.JsEdit
import app.franticg33k.patches.ludosuperstar.shared.LUDO_MAIN_JS
import app.franticg33k.patches.ludosuperstar.shared.editJsResource
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Removes Ludo World's ad gate from the bundled Cocos JavaScript.
 *
 * Ludo World 2.1.10 is a Cocos Creator 2.x game. Its ad manager (`AdsAppCtrl`, module
 * `main-015`) and mini-game/Facebook ad manager (`AdsMiniCtrl`, module `main-019`) are readable
 * JavaScript inside `assets/assets/main/index.js`. Android selects `AdsAppCtrl` through
 * `AdManager` (`main-007`). The native layer is only a Facebook Audience Network wrapper with
 * three bridge classes: `RewardedAd/FacebookAds`, `InterstitialAd/InterstitialAds` and
 * `BannerAd/BannerAds`.
 *
 * What the normal rewarded flow does:
 *
 *   Reward button -> AdsAppCtrl.showAds(key, onReward, shareConfig)
 *     -> AdsCtrl.showAds(key, onReward) stores the callback
 *     -> T(key) checks ITopManager.getAdsLoadStutas(key)
 *        -> if loaded: ITopManager.onShowRewardedAds(key) -> AppActivity -> FacebookAds.showAds()
 *        -> if not loaded: share alert S() (no reward) and native loadRewardedVideoAd(...)
 *   Native rewarded close -> ITopManager.onRewardedAdsClose(true)
 *     -> MessageIDS.MsgID_GetRewardedAds -> AdsCtrl.onRewarded(true) -> stored callback.
 *
 * This patch rewrites the JS entry points so:
 *
 *   - AdsAppCtrl.showAds keeps the share-config field `M`, then invokes the supplied reward
 *     callback directly (`void 0 !== a && a();`) instead of setting the native callback or
 *     loading/showing an ad. The callback is the caller's existing reward function, so the
 *     same in-game RPC/UI path runs without a 30-second ad video.
 *   - AdsMiniCtrl.showAds does the same for the Facebook Instant Games path.
 *   - AdsAppCtrl.loadAds / loadBannerAds50 / loadBannerAds250 / closeBannerAds and the
 *     AdsMiniCtrl loader become no-ops.
 *   - AdsAppCtrl.isLoaded / AdsMiniCtrl.isLoaded return true so UI buttons that check
 *     "ad ready" stay enabled rather than hiding or falling back to share prompts.
 *   - ITopManager's Android bridge methods (initAds, loadRewardedVideoAd, onShowRewardedAds,
 *     initInterstitialAds, onLoadInterstitialAd, initBannerAds, onLoadBannerAd,
 *     onCloseBannerAd) become no-ops, so no startup/login prefetch or banner request reaches
 *     `jsb.reflection`.
 *
 * The companion `Disable Native Ad SDKs` bytecode patch additionally makes the AppActivity
 * bridges and the three Facebook ad wrapper entry points return immediately. That covers
 * native-side paths that do not come back through JavaScript, notably AppActivity.onNewIntent
 * calling FacebookAds.loadAds() and InterstitialAds.loadAds() directly.
 *
 * Reward caveat: this only removes the client-side ad gate. It does not create or sign any
 * server reward token. The game's reward callers then call their normal server RPCs; whether
 * the server grants the currency without an ad impression is NOT verified here (no device or
 * server test was run). The patch therefore skips ads and calls the existing reward callback,
 * and makes no claim that an online account's coins/gems are guaranteed to be granted.
 *
 * Evidence and status
 * -------------------
 * static: every anchor below occurs exactly once in the 2.1.10 assets/assets/main/index.js
 * read from the Aptoide base.apk (versionCode 300007). The JS helper asserts the pristine
 * anchor and recognizes the already-patched replacement so a second pass is idempotent.
 *
 * packaging: applied through the real Morphe patcher; the output APK's index.js reads back
 * changed (verified separately from the build).
 *
 * runtime: NOT exercised. No device or emulator was available, so ad suppression and reward
 * callback behavior are statically and packaging-verified only.
 */

private val ADS_EDITS = listOf(
    JsEdit(
        label = "AdsAppCtrl.showAds reward gate",
        from = """
a.showAds = function(t, a, i) {
M = null;
u.default.objIsNull(i) || (M = i);
t = I;
e.prototype.showAds.call(this, t, a);
T(t);
};""".trimIndent(),
        to = """
a.showAds = function(t, a, i) {
M = null;
u.default.objIsNull(i) || (M = i);
void 0 !== a && a();
};""".trimIndent(),
    ),
    JsEdit(
        label = "AdsAppCtrl.loadAds",
        from = """
a.loadAds = function(t) {
t = I;
e.prototype.loadAds.call(this, t);
this.isSupport() && v(t);
};""".trimIndent(),
        to = "a.loadAds = function(t) {};",
    ),
    JsEdit(
        label = "AdsAppCtrl.isLoaded",
        from = """
a.isLoaded = function() {
return y("ca-app-pub-5324315716300507/1894512001");
};""".trimIndent(),
        to = """
a.isLoaded = function() {
return !0; /* AdsAppCtrl */
};""".trimIndent(),
    ),
    JsEdit(
        label = "AdsAppCtrl.loadBannerAds50",
        from = """
a.loadBannerAds50 = function(e, t) {
var a = r.default.getAdShowCount(e), n = l.default.isOpenAdInSelect(t, a);
i.default.getLogger().info("AdsAppCtrl loadBannerAds50 showKey = " + e + "  modeKey = " + t + "  adCount = " + a + "  isOpenAd = " + n);
n && s.default.getInstance().onLoadBannerAd("694767507637236_694781800969140", !0, e);
};""".trimIndent(),
        to = "a.loadBannerAds50 = function(e, t) {};",
    ),
    JsEdit(
        label = "AdsAppCtrl.loadBannerAds250",
        from = """
a.loadBannerAds250 = function(e, t) {
var a = r.default.getAdShowCount(e), n = l.default.isOpenAdInExit(t, a);
i.default.getLogger().info("AdsAppCtrl loadBannerAds250 showKey = " + e + "  modeKey = " + t + "  adCount = " + a + "  isOpenAd = " + n);
n && s.default.getInstance().onLoadBannerAd("694767507637236_772612503186069", !1, e);
};""".trimIndent(),
        to = "a.loadBannerAds250 = function(e, t) {};",
    ),
    JsEdit(
        label = "AdsAppCtrl.closeBannerAds",
        from = """
a.closeBannerAds = function() {
s.default.getInstance().onCloseBannerAd();
};""".trimIndent(),
        to = "a.closeBannerAds = function() {};",
    ),
    JsEdit(
        label = "AdsMiniCtrl.loadAds",
        from = """
a.loadAds = function() {
v = !1;
this.isSupport() && this.isSupportAd() && A("333219677162998_637003830117913");
};""".trimIndent(),
        to = "a.loadAds = function() {};",
    ),
    JsEdit(
        label = "AdsMiniCtrl.isLoaded",
        from = """
a.isLoaded = function() {
return w;
};""".trimIndent(),
        to = """
a.isLoaded = function() {
return !0; /* AdsMiniCtrl */
};""".trimIndent(),
    ),
    JsEdit(
        label = "AdsMiniCtrl.showAds reward gate",
        from = """
a.showAds = function(t, a, i) {
L = null;
f.default.objIsNull(i) || (L = i);
if (this.isSupportAd()) {
t = S;
v = !1;
if (1 == T.get(t)) k(); else {
T.set(t, !0);
l.default.removeTimeCallBack(C.get(t));
var n = l.default.addTimeCallBack(2, function() {
T.set(t, !1);
});
C.set(t, n);
e.prototype.showAds.call(this, t, a);
F(t);
}
} else k();
};""".trimIndent(),
        to = """
a.showAds = function(t, a, i) {
L = null;
f.default.objIsNull(i) || (L = i);
void 0 !== a && a();
};""".trimIndent(),
    ),
    JsEdit(
        label = "ITopManager.initAds",
        from = """
t.initAds = function() {
if (this.isApk && s.default.getInstance().isSupport()) {
n.default.getLogger().info("ITopManager initAds");
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "initAds", "()V");
}
};""".trimIndent(),
        to = "t.initAds = function() {};",
    ),
    JsEdit(
        label = "ITopManager.loadRewardedVideoAd",
        from = """
t.loadRewardedVideoAd = function(e) {
void 0 === e && (e = "");
if (this.isApk && !this.isAdLoading) {
this.adsId = e;
this.isAdLoading = !0;
this.loadRewardAdGroup.set(e, !1);
n.default.getLogger().info("ITopManager:loadRewardedVideoAd loadType = " + e);
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "loadRewardedVideoAd", "(Ljava/lang/String;)V", e);
}
};""".trimIndent(),
        to = "t.loadRewardedVideoAd = function(e) {};",
    ),
    JsEdit(
        label = "ITopManager.onShowRewardedAds",
        from = """
t.onShowRewardedAds = function(e) {
void 0 === e && (e = "");
if (this.isApk) {
this.loadRewardAdGroup.set(e, !1);
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "onShowRewardedAds", "()V");
}
};""".trimIndent(),
        to = "t.onShowRewardedAds = function(e) {};",
    ),
    JsEdit(
        label = "ITopManager.initInterstitialAds",
        from = """
t.initInterstitialAds = function() {
if (this.isApk && l.default.isSupportInterstitialAd()) {
n.default.getLogger().info("ITopManager initInterstitialAds");
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "initInterstitialAds", "()V");
}
};""".trimIndent(),
        to = "t.initInterstitialAds = function() {};",
    ),
    JsEdit(
        label = "ITopManager.onLoadInterstitialAd",
        from = """
t.onLoadInterstitialAd = function(e) {
void 0 === e && (e = "");
if (this.isApk && !this.isInterstitialAdLoading) {
this.InterstitialAdsId = e;
this.isInterstitialAdLoading = !0;
this.isLoadedInterstitialAd = !1;
this.loadRewardAdGroup.set(e, !1);
n.default.getLogger().info("ITopManager:onLoadInterstitialAd adsId = " + e);
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "onLoadInterstitialAd", "(Ljava/lang/String;)V", e);
}
};""".trimIndent(),
        to = "t.onLoadInterstitialAd = function(e) {};",
    ),
    JsEdit(
        label = "ITopManager.initBannerAds",
        from = """
t.initBannerAds = function() {
if (this.isApk && l.default.isSupportBannerAd()) {
n.default.getLogger().info("ITopManager initBannerAds");
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "initBannerAds", "()V");
}
};""".trimIndent(),
        to = "t.initBannerAds = function() {};",
    ),
    JsEdit(
        label = "ITopManager.onLoadBannerAd",
        from = """
t.onLoadBannerAd = function(e, t, a) {
void 0 === e && (e = "");
void 0 === t && (t = !1);
var i = t ? "onLoadBannerAd50" : "onLoadBannerAd250";
if (this.isApk) {
n.default.getLogger().info("ITopManager:onLoadBannerAd key = " + a);
n.default.getLogger().info("ITopManager:onLoadBannerAd funName = " + i);
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", i, "(Ljava/lang/String;)V", a + "");
}
};""".trimIndent(),
        to = "t.onLoadBannerAd = function(e, t, a) {};",
    ),
    JsEdit(
        label = "ITopManager.onCloseBannerAd",
        from = """
t.onCloseBannerAd = function() {
if (this.isApk) {
n.default.getLogger().info("ITopManager onCloseBannerAd");
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "onCloseBannerAd", "()V");
}
};""".trimIndent(),
        to = "t.onCloseBannerAd = function() {};",
    ),
    JsEdit(
        label = "ITopManager.onShowInterstitialAd (bridge guard)",
        from = """
t.onShowInterstitialAd = function(e, t, a) {
void 0 === e && (e = "");
if (this.isApk) {
n.default.getLogger().info("ITopManager onShowInterstitialAd adsId = " + e);
if (this.isLoadedInterstitialAd) {
this.isLoadedInterstitialAd = !1;
this.loadRewardAdGroup.set(e, !1);
jsb.reflection.callStaticMethod("org/cocos2dx/javascript/AppActivity", "onShowInterstitialAd", "()V");
var i = d.default.getAdShowCount(t);
d.default.setAdShowCount(t, ++i);
d.default.remomeAdGameCount(a);
} else this.onLoadInterstitialAd(e);
}
};""".trimIndent(),
        to = "t.onShowInterstitialAd = function(e, t, a) {};",
    ),
)

@Suppress("unused")
val removeLudosuperstarAdsPatch = rawResourcePatch(
    name = "Remove Ads",
    description = "Removes Ludo World's client-side ads at the Cocos JS ad manager: AdsAppCtrl and " +
        "AdsMiniCtrl invoke the reward callback directly instead of loading/showing a native ad, " +
        "report loaded=true so UI stays enabled, and make rewarded/interstitial/banner loaders " +
        "and ITopManager's Android ad bridge no-ops. A rewarded button therefore runs its existing " +
        "reward callback without an ad video. Client-side only: the server's acceptance of the " +
        "resulting reward RPC is not verified. Paired with Disable Native Ad SDKs for the native " +
        "Facebook ads wrappers. Static and packaging verified on 2.1.10; not yet exercised on a " +
        "device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        editJsResource(
            resourceContext = this,
            path = LUDO_MAIN_JS,
            edits = ADS_EDITS,
            patchName = "Remove Ads",
        )
    }
}
