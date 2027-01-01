# franticg33k's Morphe Patches

A collection of [Morphe](https://morphe.software) patches for apps I use.

## Patches

<!-- PATCHES_START EXPANDED -->
> **[v1.9.0-dev.11](https://github.com/franticg33k/morphe-patches/releases/tag/v1.9.0-dev.11)**&nbsp;&nbsp;•&nbsp;&nbsp;`dev`&nbsp;&nbsp;•&nbsp;&nbsp;62 patches total
<details open>
<summary>📦 Nepalipatro&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Block Ad Server](#block-ad-server) | Stops Nepali Patro's ads. Eight byte-asserted edits to libapp.so plus an in-place host rewrite: the ad-only host ads-delivery.nepalipatro.com.np is rewritten to an unresolvable .xx domain of the same length; the interstitial_html dispatch in the ad-queue callback is retargeted so the full-screen page is never pushed; showHtmlInterstitialAdDialog - the single function that raises the HTML interstitial roadblock - is stubbed out; the popup/popup_html branch is forced down the app's own 'blocked' return; and the five raster formats (slider, banner, popup, card_view, circular) are dropped to the build's own empty-widget tail, so the image creatives Remove Ads cannot see - they are fetched by Dart through CachedNetworkImage, not by a WebView - are never requested at all. The host rewrite alone is not enough: the ad URLs are also cached in SharedPreferences under PREF_SLIDER_DATA, and whether to present the shell at all comes from remote config, which the app rewrites on every launch. Pairs with Remove Ads, which stops the HTML creatives and the AdMob interstitials. |  |
| [Remove Ads](#remove-ads) | Disables both ad stacks in Nepali Patro: Google Mobile Ads (AdMob) and the first-party flutter_adserver HTML ad server. AdMob's method-channel entry point is short-circuited for every load and show call so no ad is ever created, and the WebView loaders the ad server uses are neutralised - loadData and loadDataWithBaseUrl become no-ops, while loadUrl only refuses the ads-delivery.nepalipatro.com.np host and data: URLs so normal in-app browsing keeps working. |  |

</details>

<details open>
<summary>📦 Ludo World&nbsp;&nbsp;•&nbsp;&nbsp;7 patches</summary>
<br>

**🎯 Supported versions:**

| 2.1.10 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Bypass Forced Update Popup](#bypass-forced-update-popup) | Skips only Ludo World 2.1.10's forced Google Play dialog with Upgrade and Exit Game buttons. Keeps remote version checks, optional update prompts and ad-free reward callbacks unchanged. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Disable Native Ad SDKs](#disable-native-ad-sdks) | Stubs Ludo World's native ad bridge and Facebook Audience Network wrapper entry points (AppActivity init/load/show/banner methods; FacebookAds, InterstitialAds and BannerAds initAds/loadAds/showAds) with return-void. This blocks native ad SDK initialization and prefetch, including the direct onNewIntent prefetch path, while keeping constructors and destroy() for lifecycle cleanup. Works with the Remove Ads JS patch. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Disable Native Analytics](#disable-native-analytics) | Stubs Ludo World's native analytics bridges: AppActivity.EventTracking, MSDKEventReport, SetScreenName and SetUserProperty, plus LudoAnalytics' Firebase event/screen/user-property/FirstReport and MSDK initialize/event-report methods all return immediately. Keeps AppActivity.initSDK, login, IAP, push and Firebase Messaging configuration intact. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Disable Tracking Manifest](#disable-tracking-manifest) | Adds application-level firebase_analytics_collection_enabled=false, firebase_crashlytics_collection_enabled=false and Google Analytics Ad ID/SSAID collection flags, and removes READ_PHONE_STATE, READ_LOGS, AD_ID and install-referrer permissions from Ludo World's manifest. Keeps Firebase Core/Messaging, IMSDK and Facebook components intact so login and notifications keep working. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Expose GM Tool](#expose-gm-tool) | Forces Ludo World's GamePanel GM gate open so the game's built-in GM/debug panel is available during a match. The panel sets local dice values and adds local prop counts for offline/computer games. Online matches use server-returned dice and server-owned rewards/inventory, so this does not grant online currency, gems or purchases. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Remove Ads](#remove-ads) | Removes Ludo World's client-side ads at the Cocos JS ad manager: AdsAppCtrl and AdsMiniCtrl invoke the reward callback directly instead of loading/showing a native ad, report loaded=true so UI stays enabled, and make rewarded/interstitial/banner loaders and ITopManager's Android ad bridge no-ops. A rewarded button therefore runs its existing reward callback without an ad video. Client-side only: the server's acceptance of the resulting reward RPC is not verified. Paired with Disable Native Ad SDKs for the native Facebook ads wrappers. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |
| [Remove Analytics / Tracking](#remove-analytics-tracking) | Disables Ludo World's JavaScript reporting: inserts an early return into FirebaseEventTrack, MSDKEventTrack, SNSReport (notify/report/exit), TsdkFacade's BadJS hook, ITopManager's analytics bridges and TSDK's notifySNSReport/setupBadJs functions. Paired with Disable Native Analytics for AppActivity/LudoAnalytics and Disable Tracking Manifest for Firebase/GA collection flags and tracking permissions. Static and packaging verified on 2.1.10; not yet exercised on a device. |  |

</details>

<details open>
<summary>📦 Provide Pro-Immersive watching&nbsp;&nbsp;•&nbsp;&nbsp;6 patches</summary>
<br>

**🎯 Supported versions:**

| 1.4.1 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Disable Tracking Manifest](#disable-tracking-manifest) | Adds application-level firebase_analytics_collection_enabled=false, firebase_crashlytics_collection_enabled=false and Ad ID/SSAID collection flags, sets the existing activity-level Firebase Analytics flag to false, and removes tracking permissions (READ_PHONE_STATE, AD_ID, ACCESS_ADSERVICES_* and install-referrer). Keeps Firebase Core and Remote Config intact. Static and packaging verified on 1.4.1; not yet exercised on a device. |  |
| [Remove Ads](#remove-ads) | Blocks Provide Pro's ads by NOP'ing the central Dart ad show gate in libapp.so (0x276424: tbnz w1,#4 -> nop), so every app-open, interstitial, channel, rewarded and native-format placement takes the existing VIP/skip path at 0x276428 and returns no ad. Pinned to 1.4.1 arm64-v8a by a unique 12-byte anchor, length-preserving, and idempotent. Statically and packaging verified on 1.4.1; not yet exercised on a device. |  |
| [Remove Analytics / Tracking](#remove-analytics-tracking) | Disables Firebase Analytics, Firebase Crashlytics and AppsFlyer collection in Provide Pro's dex bytecode: all event/crash/session/purchase logging and collection setters become no-ops, AppsFlyer init returns without initialising and Flutter's initSdk returns success early. Firebase Core and Remote Config stay functional. Paired with DisableTrackingManifestPatch for the manifest flags and tracking permissions. Static and packaging verified on 1.4.1; not yet exercised on a device. |  |
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity, LicenseContentProvider (if present) and the com.android.vending.CHECK_LICENSE permission from AndroidManifest.xml, so a re-signed Provide Pro APK does not launch the PairIP licence/paywall dialog. Static and packaging verified on 1.4.1; not yet exercised on a device. |  |
| [Remove License Check](#remove-license-check) | Bypasses the PairIP Google Play licensing check so Provide Pro runs without a valid Play Store license after re-signing. Stubs LicenseClient.checkLicense, processResponse, handleError and LicenseResponseHelper.validateResponse. Static and packaging verified on 1.4.1; not yet exercised on a device. |  |
| [Unlock Premium / Lifetime](#unlock-premium-lifetime) | Unlocks Provide Pro's VIP/lifetime tier in the Dart AOT snapshot (libapp.so): forces the entitlement initializer to build VIP=true, NOPs both guards of the single entitlement writer so it always stores VIP=true on field +39, and NOPs its expiry guard so field +43 gets the lifetime sentinel. Pinned to 1.4.1 arm64-v8a by unique byte anchors, length-preserving, and idempotent. Statically and packaging verified on 1.4.1; not yet exercised on a device. |  |

</details>

<details open>
<summary>📦 byAir&nbsp;&nbsp;•&nbsp;&nbsp;3 patches</summary>
<br>

**🎯 Supported versions:**

| 2.41.0 | 2.42.0 | 2.45.0 |
| :---: | :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Enable Online Pro](#enable-online-pro) | Experimental companion patch that keeps byAir's online Pro status from being downgraded: forces the pro-status sync to always persist isSubscriber = true into the local user table, so a later RevenueCat refresh or a failed network round-trip cannot turn Pro back off. |  |
| [Enable Pro](#enable-pro) | Unlocks byAir Pro: forces the RevenueCat entitlement to "subscriber" and marks the local user as a subscriber, which is what the pro banner, flight-details and flight-time gates read. |  |
| [Remove Update Prompt](#remove-update-prompt) | Removes byAir's forced-update screen ("Pack up for Update! 🚀" / "Update Now") by pinning its version gate to "no update required". byAir fetches a server-side minimum version code on launch and, if your build is older, blocks the whole app behind a non-dismissible screen whose only action opens Google Play. With the gate closed a patched older build keeps running and never calls the min-version endpoint, so you no longer have to re-patch every time byAir ships a release. |  |

</details>

<details open>
<summary>📦 0Roaming&nbsp;&nbsp;•&nbsp;&nbsp;4 patches</summary>
<br>

**🎯 Supported versions:**

| 16.1.3 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Non-ColorOS Launch Compatibility](#non-coloros-launch-compatibility) | Supplies minimal implementations of the ColorOS-only framework classes that 0Roaming 16.1.3 calls unguarded on non-ColorOS Android 14+ devices, preventing startup NoClassDefFoundError on Samsung and other non-ColorOS phones while ColorOS's own framework classes still take precedence there. Includes com.oplus.wrapper.* (SystemProperties, TelephonyManager, ServiceState, MccTable, Activity, Trace, Debug), com.oplus.content.OplusFeatureConfigManager/OplusRemovableAppInfo, com.oplus.app.IOplusProtectConnection/OplusHansFreezeManager, com.oplus.osense.OsenseResEventClient/BgRunningCallback, com.oplus.view.OplusWindowAttributesManager/ViewRootManager/OplusView, com.oplus.inner.view.WindowManagerWrapper, com.oplus.inner.telephony.TelephonyManagerWrapper, com.oplus.graphics.OplusOutline/OplusOutlineAdapter/OplusPath/OplusPathAdapter/OplusBlurParam, com.oplus.dynamicframerate.DynamicFrameRateManager/AnimationVelocityCalculator, com.oplus.os.OplusBuild/WaveformEffect/LinearmotorVibrator/OplusLockPatternUtils, com.oplus.zoomwindow.OplusZoomWindowInfo/OplusZoomWindowManager, android.app.OplusWhiteListManager, android.content.pm.OplusPackageManager, and android.telephony.OplusOSTelephonyManager/OplusTelephonyManager. They delegate to standard Android APIs or safe no-ops. Also bypasses VersionUtil.isMatchVersion (n7.i0.b), the hardcoded ColorOS APK-signature check that rejects APKs re-signed with the Morphe key and sets the unsupported-device dialog state during startup. Static and packaging verified on 16.1.3; app launch and on-device class loading verified on Samsung SM-S918B Android 16; deeper compatibility paths and the signature-gate bypass not yet runtime-exercised. |  |
| [Remove Ads](#remove-ads) | Removes 0Roaming's first-party ads: skips the ad fetch in RemoteConsole.loadAdvertisement, returns null from AdvertisementResponse.getAdvertisements, and stubs MainLocationFragment.a2 so the main-screen banner renderer never shows the local guide banner or any remote ad banner. Other screens remain functional. Static and packaging verified on 16.1.3; patched methods runtime-checked via on-device invocations on Samsung Android 16 and app launch verified; full UI flow not yet exercised. |  |
| [Remove Analytics / Tracking](#remove-analytics-tracking) | Disables 0Roaming's built-in analytics and telemetry: AnalyticsController's three upload wrappers and RemoteConsole's four upload endpoints return null (uploadBuriedPoint, uploadStatSource, uploadStatus, uploadUsage), and o7.a's local event collector q and periodic upload scheduler x become no-ops. Normal API metadata and account functionality stay intact. Static and packaging verified on 16.1.3; patched methods runtime-checked via on-device invocations on Samsung Android 16 and app launch verified; full UI flow not yet exercised. |  |
| [Unlimited / Free Data (Client-Side)](#unlimited-free-data-client-side) | Bypasses 0Roaming's client-side data quota and time enforcement: OrderController.getRemainDataFromCos reports 1024 GB remaining, OrderController.checkTimeExpired becomes a no-op, and TaskProcessor's queued expiry handlers are skipped. Only client-side quota/time enforcement is bypassed; carrier and server-side enforcement (plan provisioning, activation, network quota and account expiry) remains and can still block data. Static and packaging verified on 16.1.3; patched methods runtime-checked via on-device invocations on Samsung Android 16 and app launch verified; full UI/account flow not yet exercised. |  |

</details>

<details open>
<summary>📦 Provide Lite&nbsp;&nbsp;•&nbsp;&nbsp;3 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove Ads](#remove-ads) | Blocks all ad display in Provide Lite by forcing the app's central ad gate (in libapp.so) to always take its 'skip' path. Two branch instructions are rewritten to unconditional skips: the global 'ad enabled' flag check (tbz -> b #skip) and the interstitial/rewarded cooldown gate (b.ge -> b #skip). Verified on v1.4.6 (Dart 3.7.0, arm64, obfuscated) — no ad-show invocation is reached. |  |
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity and LicenseContentProvider from AndroidManifest.xml and the com.android.vending.CHECK_LICENSE permission, so the app runs without a valid Play Store license (required because the APK is re-signed during patching). |  |
| [Unlock Premium](#unlock-premium) | Patches the Dart AOT-compiled libapp.so to unlock all premium / VIP features. Forces the VIP state to always be true by rewriting the constant-pool loads (add xN, x22, #0x30 -> add xN, x22, #0x20) inside the cacheIsVipKey readers (getter + 3 callers). Verified on v1.4.6 (Dart 3.7.0, arm64, obfuscated) — flutter.cacheIsVipKey=true on device. |  |

</details>

<details open>
<summary>📦 Marriage Card Game&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 15.6 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove Interstitial Ads](#remove-interstitial-ads) | Stops the between-games Unity LevelPlay/IronSource interstitial from being loaded or shown. The app's own `mm_noads_new` purchase sets `Settings.playWithJokerOld` to suppress it, so this also gives that paid behaviour to builds without the purchase. |  |
| [Skip Public Zone Rewarded Ad](#skip-public-zone-rewarded-ad) | Skips the rewarded Unity LevelPlay video that gates the Public Zone matchmaker and reports it as watched immediately, so the room search starts at once. The app's `mm_noads_new` purchase does not cover this ad. |  |

</details>

<details open>
<summary>📦 Atlas Photo&nbsp;&nbsp;•&nbsp;&nbsp;3 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml. |  |
| [Remove License Check](#remove-license-check) | Bypasses the PairIP Google Play Licensing check so Atlas Photo runs without a valid Play Store license. |  |
| [Unlock Pro](#unlock-pro) | Forces Atlas Photo's Hermes (React Native) JS runtime to treat every session as a Pro subscriber by patching the setIsProMember store writer, so the isProMember flag is always truthy. Unlocks all Pro features and removes the Pro paywall. |  |

</details>

<details open>
<summary>📦 Fricam&nbsp;&nbsp;•&nbsp;&nbsp;3 patches</summary>
<br>

**🎯 Supported versions:**

| 1.6.5 | 1.7.0 | 1.7.4 | 1.8.5 |
| :---: | :---: | :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml so the app runs without a valid Play Store license (required because the APK is re-signed during patching). |  |
| [Unlock Edge](#unlock-edge) | Unlocks the Fricam Edge feature for free. Edge is a self-hosted companion sidecar that runs beside your Frigate NVR and streams low-latency + AI-detection frames into the app over WebRTC. Unlike Pro there is no local persistence for Edge: on every RevenueCat sync the app recomputes the "fricam_edge" entitlement and publishes it into an in-memory StateFlow that drives the pairing/settings/diagnostics UI. The patch forces that published flag true so the Edge UI and the self-hosted (edge-local / Frigate-direct) routes open without a subscription. Note: Fricam's managed Cloudflare relay (edge-remote, monthly allowance) is authenticated server-side and is not bypassed - run the open-source sidecar yourself to get the full value. |  |
| [Unlock Premium](#unlock-premium) | Unlocks all Fricam Pro features for free. Fricam's Pro state terminates in a plain SharedPreferences boolean (pro_unlocked in fricam_billing) written by a single PurchaseManager writer; every UI feature gate re-reads it via the static master ProGate. Fingerprints anchor on the stable prefs keys + signatures, so they survive the R8 class/method renames between 1.3.x and 1.4.0.1. The patch forces the RevenueCat entitlement check and the master gate to always return true (layered P1+P2), hardens the persist path so no refresh can downgrade, and neutralizes the PairIP Play Store license check that gates the app on launch. |  |

</details>

<details open>
<summary>📦 JellyWatch&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml. |  |
| [Unlock Premium](#unlock-premium) | Unlocks all premium features and shop items in JellyWatch. |  |

</details>

<details open>
<summary>📦 JellyWatch TV&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml. |  |
| [Unlock Premium](#unlock-premium) | Unlocks all premium features in JellyWatch TV. Premium entitlement is server-verified against verify.jellywatch.app and surfaced to the UI as a PremiumStatus data class (isPremium = first boolean field); the patch forces that field to true and neutralizes the PairIP Play Store license check that gates the app on launch. |  |

</details>

<details open>
<summary>📦 NostalgiaTV&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 0.10.2 | 0.11.6 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml so the licensing layer can never launch the Play Store paywall, even if a license code path is reached. |  |
| [Unlock Premium](#unlock-premium) | Unlocks every client-side NostalgiaTV Pro feature by pinning the single pro state authority to true, and removes the PairIP Play Store license/paywall wrapper. All pro gating reads one StateFlow (ProStatusRepository.isProUser) that is written through one setter; the setter's argument is forced to true and the flow's initial seed is flipped to true, so the flag can never be revoked. That covers the 10-channel lineup cap, Docker companion link, on-demand library, custom themes, simulated commercials, channel editor, multiple profiles and player controls. PairIP's license check, response handling, paywall launch and error dialog are stubbed out so the app never redirects to the Play Store on launch. |  |

</details>

<details open>
<summary>📦 Prismatica Pro&nbsp;&nbsp;•&nbsp;&nbsp;4 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove License Activity](#remove-license-activity) | Removes the PairIP LicenseActivity from AndroidManifest.xml. |  |
| [Remove License Check](#remove-license-check) | Bypasses the PairIP Google Play Licensing check so the app runs without a valid Play Store license. |  |
| [Remove Watermark](#remove-watermark) | Removes the "PRISMATICA" watermark from the live preview and GPU exports by retargeting the free-tier gate of the procedural GLSL fragment shader embedded in libharwin_native.so: `if (uIsPro == 0)` becomes `if (uIsPro == 2)`, a value the renderer can never pass because the uniform is filled from one native field that only holds 0 or 1. Builds that already gate on `uIsPro == 2` (1.5.8 and later) have the branch unreachable and are reported as already watermark-free instead of failing. |  |
| [Unlock Pro](#unlock-pro) | Unlocks Prismatica Pro by pinning PurchaseService._pro at its single startup writer in the Dart AOT snapshot (libapp.so). The pro flag is a plain bool with no receipt or signature check; `initialize` restores it from one SharedPreferences bool and every paywall reads one bit of it. The patch retargets the null-coalesce branch and rewrites the false literal to the exact value a real purchase writes (NULL+0x20), and does the same in the async catch handler, so no Pro feature can fall back to the paywall. Covered: Batch Export, cross-project grade copy/paste. Grading tools are free and unchanged. Statically and packaging verified on 1.5.8; not yet exercised on a device. |  |

</details>

<details open>
<summary>📦 Daraz&nbsp;&nbsp;•&nbsp;&nbsp;6 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Remove Notification Prompt](#remove-notification-prompt) | Removes the POST_NOTIFICATIONS permission dialog by neutralising PostNotificationPermission.c, the single static entry that raises it. |  |
| [Remove Order-List Ads](#remove-order-list-ads) | Removes the Chameleon 'advertisement' tile from the Daraz orders tab by neutralising the delegate that builds it, so the ad view is never created. |  |
| [Remove PopLayer Popups](#remove-poplayer-popups) | Disables every Alibaba PopLayer campaign popup (launch, PDP, maintab) by flipping PopLayer.isValidActivity to return false, the gate every pop consults. |  |
| [Remove Splash Ads](#remove-splash-ads) | Removes the first-party Mars splash ads from Daraz. Every splash funnel ends in SplashPresenterImpl.onCreateSplashUI; a guard there checks MaterialVO.isAd() and, for ads, takes the app's own onSplashStop early return so no ad UI is ever created. Brand (non-ad) splashes are left intact. |  |
| [Show Real Price On PDP](#show-real-price-on-pdp) | The PDP pricemask price getter reads the promo price; its "priceText" source literal is swapped to "originalPriceText" so the visible price is the real one. |  |
| [Show Real Price On Search](#show-real-price-on-search) | SRP cells render the promo price as the main price; the DX parser's "priceShow" source literal is swapped to "originalPriceShow" so the main price is the real one. |  |

</details>

<details open>
<summary>📦 Marriage&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 2.8.58 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Reward when the ad fails to load](#reward-when-the-ad-fails-to-load) | The reward for a rewarded ad is granted by one branch of the ad listener, and the redemption call it makes (a/redeemAdReward) never checks that an ad was actually shown. This routes the ad-load-failure branch into that same reward call, so pressing "Watch ad" with no ad available pays out instead of showing "Ad Error". |  |
| [Skip hourly gift cooldown](#skip-hourly-gift-cooldown) | Removes the one-hour countdown gate on the lobby gift button, so the gift screen opens on every press instead of after the timer. The window is computed on the device (account.giftTimeStamp + 1 h) - this only removes that gate; whether the server accepts a claim inside the hour is up to the server. |  |

</details>

<details open>
<summary>📦 Creators' App&nbsp;&nbsp;•&nbsp;&nbsp;6 patches</summary>
<br>

**🎯 Supported versions:**

| 🧪&nbsp;3.5.0 | 3.6.0 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Scan camera QR to join Wi-Fi](#scan-camera-qr-to-join-wi-fi) | EXPERIMENTAL. Only one setup has been tested: a ZV-E10 on app 3.6.0 over Wi-Fi Direct (Smartphone Connect). It hooks several internal screens of Sony's app, so a Sony update can break it, and some failures fall back to the stock behaviour without an error. Works together with ZV-E10 Wi-Fi support, which you need to enable as well.<br><br>One-step Wi-Fi connection for the original ZV-E10. Scan the QR code the camera shows (Network > Smartphone Connect / Ctrl w/ Smartphone) and the app joins the camera's hotspot, runs its own search, and selects the ZV-E10 for you, so you land on the connected page with Remote Shooting and Import. No typing the password into Android's Wi-Fi settings.<br><br>HOW: adds a "ZV-E10" row to the first-time model picker (the stock guide for the Mark II is a Bluetooth pairing that does not work on the ZV-E10) and puts the same prompt in front of the gear menu's "Connect only via Wi-Fi". The prompt offers: Reconnect to the last camera (saved after a successful join, no scan needed), Scan the camera's QR code, or Already connected. Android's own Wi-Fi approval prompt still appears each time.<br><br>WORKS: the Wi-Fi QR of Sony cameras that use the "W01:S:…;P:…;C:…;M:…;" format; Remote Shooting after the connection (tested on a ZV-E10, app 3.6.0, Wi-Fi Direct / Smartphone Connect).<br><br>CAMERA LIMITS (the ZV-E10 itself; no patch can change these):<br>- The Wi-Fi QR only exists on the camera's Smartphone Connect screen, so the camera must be showing it every time you connect.<br>- Bluetooth pairing does not work on the ZV-E10 (its Bluetooth service lacks what the app needs). This patch replaces it with the QR.<br>- Movies are not copied automatically, and Import and Send to Smartphone only work with PC Remote off (see ZV-E10 Wi-Fi support).<br><br>ANDROID LIMITS: Android's own Wi-Fi approval prompt appears every time, Location must be on, and joining does not work while a VPN is on.<br><br>NOT COVERED BY THIS PATCH: Import, other cameras, and reconnecting after the camera was restarted were not checked. It adds the CAMERA permission. |  |
| [Skip mandatory sign-in](#skip-mandatory-sign-in) | Creators' App forces a Creators' Cloud sign-in before connecting a first camera when the region is mainland China, or when a Sony server flag turns it on for other regions. This makes that check always answer "not required", so no region workaround is needed. Sign-in stays available and optional.<br><br>SUPPORTED: connecting a first camera without signing in, on any region. First-launch sign-in was already skippable. With this on, the upstream tip of choosing Hong Kong as the region is not needed.<br>NOT SUPPORTED: Creators' Cloud features (cloud upload, cloud registration) still need an account. Not tested on a device. |  |
| [ZV-E10 USB support](#zv-e10-usb-support) | EXPERIMENTAL. Not yet tested on a device with app 3.6.0; the behaviour below is what the upstream project saw on 3.5.0 with the same changes.<br><br>Lets Creators' App use the original ZV-E10 over USB (PC Remote): adds it to the supported-camera list and forces USB sessions into remote-control mode. NOTE: this applies to every camera on USB, so other cameras lose USB contents transfer with it (the app cannot know the model before it connects).<br><br>WORKS over USB (camera set to PC Remote: On, Cnct Method: USB): connection, live view and exposure controls, photo capture, automatic copy of photos to the phone, movie recording.<br><br>CAMERA LIMITS (the ZV-E10 itself; no patch can change these):<br>- Over USB the camera only offers PC Remote, and in PC Remote it exposes no storage and refuses to send images. So Import and Send to Smartphone cannot work over USB. Use Wi-Fi with PC Remote off to transfer.<br>- A movie is never copied automatically after recording: the camera's save-destination setting covers still images only.<br>- Bluetooth pairing does not work on the ZV-E10, but over USB it is not needed: the camera appears by itself, there is no Add camera step.<br><br>NOT COVERED BY THIS PATCH:<br>- The Import button is not hidden on the USB camera card (upstream hides it; that part is not ported). Tapping it shows a storage error, which is expected.<br>- Other firmware versions, other app versions, other cameras.<br><br>HOW TO USE: on the camera set Network > PC Remote Function to PC Remote: On and PC Remote Cnct Method: USB. Plug the camera into the phone with a data-capable USB-C cable and allow USB access for Creators' App when Android asks. The ZV-E10 then appears by itself on the Cameras tab (no scan, no picker) with a Remote Shooting button. If another app (e.g. Gallery) asks for USB access, tap Cancel, or live view stops until you reconnect. Set Still Img. Save Dest. to PC+Camera so photos also stay on the card. Uninstall the original app first (different signing key).<br>Support list is from the upstream project (ZV-E10 firmware 2.03, app 3.5.0); it has not been re-tested on 3.6.0. |  |
| [ZV-E10 Wi-Fi support](#zv-e10-wi-fi-support) | EXPERIMENTAL. Only one setup has been tested: a ZV-E10 on app 3.6.0 over Wi-Fi Direct (Smartphone Connect). PC Remote over Wi-Fi, Import, other firmware and other app versions are untested, and it may stop working when Sony updates the app.<br><br>Lets Creators' App list, connect to and use the original ZV-E10 over Wi-Fi (PC Remote and Smartphone Connect): accepts its protocol version, keeps a PC Remote session in remote-control mode, and enables Import / camera-initiated transfer.<br><br>WORKS over Wi-Fi: connection, live view and exposure controls, photo capture, automatic copy of photos to the phone, movie recording. With Smartphone Connect (PC Remote OFF on the camera) also Send to Smartphone from the camera and Import (browse the card from the phone). Upstream saw all of this on 3.5.0; this patch's own device test on 3.6.0 covered connection and Remote Shooting.<br><br>CAMERA LIMITS (the ZV-E10 itself; no patch can change these):<br>- It offers two Wi-Fi services with different abilities: PC Remote (remote control) and Smartphone Connect / Send to Smartphone (file transfer).<br>- While PC Remote is on, the camera exposes no storage and refuses to send images, so Import and Send to Smartphone cannot work then. Turn PC Remote off to transfer.<br>- Smartphone Connect works over Wi-Fi Direct only (the camera's own hotspot), not through a router. PC Remote also works through a router (access point).<br>- A movie is never copied automatically after recording: the camera's save-destination setting covers still images only. Use Import or send it from the camera.<br>- Bluetooth pairing does not work: the ZV-E10's Bluetooth service lacks what the app's pairing flow needs (it stops right after bonding). Use the Wi-Fi search list, or the QR patch, instead.<br><br>NOT COVERED BY THIS PATCH: other firmware versions, other app versions, other cameras.<br><br>SETUP (from upstream's testing on 3.5.0): for remote control set the camera's Network > PC Remote Function to PC Remote: On, with Cnct Method Wi-Fi Access Point or Wi-Fi Direct; in the app use Cameras > gear icon > Connect only via Wi-Fi. For transfer / Import turn PC Remote OFF, start Send to Smartphone or Smartphone Connect on the camera, join its DIRECT-... hotspot, then Connect only via Wi-Fi. Set Still Img. Save Dest. to PC+Camera (or Phone+Camera) so photos also stay on the card. Uninstall the original app first (different signing key).<br>Support list is from the upstream project (ZV-E10 firmware 2.03, app 3.5.0); it has not been re-tested on 3.6.0. |  |
| [ZV-E10 core](#zv-e10-core) | Shared fixes for using the original ZV-E10 with Creators' App: skips the SDIO_GetDeviceLog request the camera rejects (which poisons the session), keeps a remote-control session out of contents-transfer mode, and starts live view when it is already running. Enabled automatically by the Wi-Fi and USB patches; does nothing on its own. |  |
| [ZV-E10 debug trace](#zv-e10-debug-trace) | Debug only. Logs the app's PTP/IP session with the camera (every operation it sends, whether the camera answered, failed or timed out, and who closed the session) to logcat under the tag ZVPATCH. Use it to find out why a connected camera does not open Remote Shooting or Import: `adb logcat -s ZVPATCH`. Not for everyday use. |  |

</details>

<details open>
<summary>📦 Karobar&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock Premium](#unlock-premium) | Unlocks Karobar's premium features by editing the Dart AOT snapshot (lib/arm64-v8a/libapp.so). Forces UserModelExtension.hasPremiumAccess and UserModelExtension.isPaidUser to return true, and keeps the post-login "subscription expired" sheet from firing on an expired account. Client-side only: features the backend enforces still hit their server-side limits. |  |

</details>

<details open>
<summary>📦 Monitor & Control&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 3.1.0 | 3.1.1 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock Premium](#unlock-premium) | Unlocks the Creators' Cloud paid features in Monitor & Control (Basic and Premium plans): Snapshot, Image overlay, EL Zone, HDMI/UVC output, and the framing-preset expansion (2 -> 10 presets). Entitlement is a purely local decision: the app caches the purchased product id and maps it to a plan, then asks that plan whether it contains a feature constant. The patch turns on the app's own 'sonyAccount.forceActiveSubscription' config switch (so the plan resolves to PREMIUM and the Account screen shows an active plan) and makes the single feature-gate method answer true for every feature. |  |
| [ZV-E10 support](#zv-e10-support) | EXPERIMENTAL, static-only so far (not yet run on a device). Lets Monitor & Control connect to the Sony ZV-E10 and show its live view, ported from peiyuanix/zv-e10-monitor-control-patcher (written against app 3.0.1; re-derived here for 3.1.0's renamed code).<br><br>P1: stops rejecting cameras that do not report Follow Focus Position Setting (a Cinema Line feature) - the 'Unsupported Camera' result.<br>P2: sends SDIO_GetDisplayStringList only when the camera lists it. The ZV-E10 rejects it and the rejection poisons the session ('Failed to connect'); the app then gets an empty label list instead.<br>P3: starts the live-view frame download when LiveView Status turns 'enabled' after the player has asked for frames (the ZV-E10 reports it about a second late; the stock app only checks once, so the picture stays black).<br><br>P4: never covers the live view with the 'This app does not support operation in still image shooting modes' overlay.<br>P5: keeps the regular (transparent, DISP) monitor header in still modes instead of the opaque reduced one that covers the picture in full-screen landscape.<br>P6: white-balance presets without artwork (Flash, Fluorescent, C.Temp, Custom) show as text instead of crashing the picker (Resource ID #0x0).<br>P7: in still modes the record button is drawn disabled and pressing it does nothing (stock starts a movie). Movie mode is the app's own movie exposure-mode set.<br><br>Uninstall the original app first (different signing key). |  |

</details>

<details open>
<summary>📦 Native Camera&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

**🎯 Supported versions:**

| 1.4 | 1.4.2 | 1.4.4 | 1.4.5 | 1.4.8 |
| :---: | :---: | :---: | :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock Premium](#unlock-premium) | Forces the premium entitlement in Native Camera. Premium status is a local 'is_premium' SharedPreferences flag (in the 'rawcam_prefs' file) read on cold start into a StateFlow. Unlocks RAW DNG, 10-bit/HLG/UHDR video, custom boosted modes and the sub-40-Mbps bitrate cap. It also neutralizes PairIP's Play Store licensing (fired from both Application.attachBaseContext and LicenseContentProvider.onCreate, so a repacked copy no longer gets bounced to the Play Store paywall at launch). |  |

</details>

<details open>
<summary>📦 Bolpatra Nepal&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock Premium, Skip Login & Make Free Trial Permanent](#unlock-premium-skip-login-make-free-trial-permanent) | Patches the Dart AOT-compiled libapp.so of Bolpatra Nepal to skip the login screen, unlock premium/paid features, and make the 7-day free trial permanent. LoginManager::isNotValidatedUser is forced to always return false, lifting the Free-plan paywall and the trial-expiry gate: the trial expiry is computed client-side from the server plan_end_date into statics (isPaid = (plan_end_date - now).inDays <= 0) that only isNotValidatedUser reads, so with it pinned to false the free trial never expires and premium features stay unlocked forever (PPMO/EGP contact redirect, hidden works tab, document download and gallery gates). The isActive() result is left honest so the app stops attaching the invalid Authorization header, and the four login redirects (notice View, document download, gallery, subscription purchase) are bypassed at the branch level so actions run straight through without sending the user to the login page. Verified on v1.1.33 (Dart 3.9.2, arm64, non-obfuscated). |  |

</details>

<!-- PATCHES_END -->

## Usage

Add this repo as a patch source in Morphe:

```
https://github.com/franticg33k/morphe-patches
```

Or click: https://morphe.software/add-source?github=franticg33k/morphe-patches

## Credits

- byAir patches based on [early.egg3707/ee-morphe-patches](https://gitlab.com/early.egg3707/ee-morphe-patches).
