package app.franticg33k.patches.ludosuperstar.ads

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityInitAdsFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityInitBannerAdsFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityInitInterstitialAdsFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityLoadRewardedVideoAdFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnCloseBannerAdFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnLoadBannerAd250Fingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnLoadBannerAd50Fingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnLoadInterstitialAdFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnShowInterstitialAdFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityOnShowRewardedAdsFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoBannerAdsInitFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoBannerAdsLoadFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoFacebookAdsInitFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoFacebookAdsLoadFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoFacebookAdsShowFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoInterstitialAdsInitFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoInterstitialAdsLoadFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoInterstitialAdsShowFingerprint
import app.franticg33k.patches.ludosuperstar.shared.stubVoidMethods
import app.morphe.patcher.patch.bytecodePatch

/*
 * Native half of the Ludo World ad removal.
 *
 * Ludo World 2.1.10 bundles Facebook Audience Network behind three small wrapper classes in
 * `org.cocos2dx.javascript`:
 *
 *   RewardedAd/FacebookAds      initAds -> AudienceNetworkAds.initialize + RewardedVideoAd
 *                               loadAds -> RewardedVideoAd.loadAd(...)
 *                               showAds -> RewardedVideoAd.showAd(...)
 *   InterstitialAd/InterstitialAds  same shape around InterstitialAd
 *   BannerAd/BannerAds          initAds -> AudienceNetworkAds.initialize + AdView + layout inflation
 *                               loadAds -> AdView.loadAd()
 *
 * AppActivity exposes JS-callable bridge methods for those wrappers, and its `onNewIntent`
 * calls FacebookAds.loadAds() and InterstitialAds.loadAds() directly (no JavaScript involved).
 * The JS patch makes all bridge calls no-ops; this bytecode patch also stubs the bridge methods
 * and the wrapper init/load/show entry points with `return-void`. That stops native ad SDK
 * initialization and prefetch as well as displaying, while leaving the wrappers' constructors
 * and destroy() intact so AppActivity lifecycle cleanup still runs harmlessly.
 *
 * Evidence and status
 * -------------------
 * static: each fingerprint is pinned to the exact class, method name, return type and parameter
 * descriptors in the 2.1.10 dex (unobfuscated app/SDK wrapper classes); every one resolves to
 * exactly one method.
 *
 * packaging: applied through the real Morphe patcher; the dex entries read back patched.
 *
 * runtime: NOT exercised. No device or emulator was available, so this is static and packaging
 * verification only.
 */

private val VOID_STUBS = listOf(
    // JS -> native bridge entry points in AppActivity.
    LudoAppActivityInitAdsFingerprint,
    LudoAppActivityLoadRewardedVideoAdFingerprint,
    LudoAppActivityOnShowRewardedAdsFingerprint,
    LudoAppActivityInitInterstitialAdsFingerprint,
    LudoAppActivityOnLoadInterstitialAdFingerprint,
    LudoAppActivityOnShowInterstitialAdFingerprint,
    LudoAppActivityInitBannerAdsFingerprint,
    LudoAppActivityOnLoadBannerAd50Fingerprint,
    LudoAppActivityOnLoadBannerAd250Fingerprint,
    LudoAppActivityOnCloseBannerAdFingerprint,
    // Native wrapper callees, also reachable directly from AppActivity.onNewIntent.
    LudoFacebookAdsInitFingerprint,
    LudoFacebookAdsLoadFingerprint,
    LudoFacebookAdsShowFingerprint,
    LudoInterstitialAdsInitFingerprint,
    LudoInterstitialAdsLoadFingerprint,
    LudoInterstitialAdsShowFingerprint,
    LudoBannerAdsInitFingerprint,
    LudoBannerAdsLoadFingerprint,
)

@Suppress("unused")
val disableLudosuperstarNativeAdsPatch = bytecodePatch(
    name = "Disable Native Ad SDKs",
    description = "Stubs Ludo World's native ad bridge and Facebook Audience Network wrapper entry " +
        "points (AppActivity init/load/show/banner methods; FacebookAds, InterstitialAds and " +
        "BannerAds initAds/loadAds/showAds) with return-void. This blocks native ad SDK " +
        "initialization and prefetch, including the direct onNewIntent prefetch path, while " +
        "keeping constructors and destroy() for lifecycle cleanup. Works with the Remove Ads JS " +
        "patch. Static and packaging verified on 2.1.10; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        stubVoidMethods("Disable Native Ad SDKs", VOID_STUBS)
    }
}
