package app.franticg33k.patches.ludosuperstar.shared

import app.morphe.patcher.Fingerprint

/*
 * Native bridge surface for Ludo World 2.1.10.
 *
 * Gameplay JS reaches Android through org.cocos2dx.javascript.AppActivity. The JS patches
 * stop the calls, and the bytecode companions make the native entry points no-ops as well so
 * a missed call site (or a native startup call) cannot start an ad or analytics SDK. Every
 * fingerprint is pinned to class + exact method name + return type + parameter descriptors,
 * which are stable non-obfuscated app classes.
 */

private const val APP_ACTIVITY = "Lorg/cocos2dx/javascript/AppActivity;"
private const val FACEBOOK_ADS =
    "Lorg/cocos2dx/javascript/RewardedAd/FacebookAds;"
private const val INTERSTITIAL_ADS =
    "Lorg/cocos2dx/javascript/InterstitialAd/InterstitialAds;"
private const val BANNER_ADS =
    "Lorg/cocos2dx/javascript/BannerAd/BannerAds;"
private const val LUDO_ANALYTICS =
    "Lorg/cocos2dx/javascript/Analytics/LudoAnalytics;"

// ------------------------------------------------------------------------------------------
// Native ads
// ------------------------------------------------------------------------------------------

object LudoAppActivityInitAdsFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "initAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoAppActivityInitBannerAdsFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "initBannerAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoAppActivityInitInterstitialAdsFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "initInterstitialAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoAppActivityLoadRewardedVideoAdFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "loadRewardedVideoAd",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAppActivityOnShowRewardedAdsFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onShowRewardedAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoAppActivityOnLoadInterstitialAdFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onLoadInterstitialAd",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAppActivityOnLoadBannerAd50Fingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onLoadBannerAd50",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAppActivityOnLoadBannerAd250Fingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onLoadBannerAd250",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAppActivityOnCloseBannerAdFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onCloseBannerAd",
    returnType = "V",
    parameters = emptyList(),
)

object LudoAppActivityOnShowInterstitialAdFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "onShowInterstitialAd",
    returnType = "V",
    parameters = emptyList(),
)

// The AppActivity bridge is not the only entry point: onNewIntent calls FacebookAds.loadAds()
// and InterstitialAds.loadAds() directly, and the wrappers instantiate AudienceNetworkAds /
// RewardedVideoAd / InterstitialAd / AdView. Stubbing the wrapper callees closes that native
// prefetch path even when JavaScript never calls jsb.reflection.
object LudoFacebookAdsInitFingerprint : Fingerprint(
    definingClass = FACEBOOK_ADS,
    name = "initAds",
    returnType = "V",
    parameters = listOf("Lorg/cocos2dx/javascript/AppActivity;", "Ljava/lang/String;"),
)

object LudoFacebookAdsLoadFingerprint : Fingerprint(
    definingClass = FACEBOOK_ADS,
    name = "loadAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoFacebookAdsShowFingerprint : Fingerprint(
    definingClass = FACEBOOK_ADS,
    name = "showAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoInterstitialAdsInitFingerprint : Fingerprint(
    definingClass = INTERSTITIAL_ADS,
    name = "initAds",
    returnType = "V",
    parameters = listOf("Lorg/cocos2dx/javascript/AppActivity;", "Ljava/lang/String;"),
)

object LudoInterstitialAdsLoadFingerprint : Fingerprint(
    definingClass = INTERSTITIAL_ADS,
    name = "loadAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoInterstitialAdsShowFingerprint : Fingerprint(
    definingClass = INTERSTITIAL_ADS,
    name = "showAds",
    returnType = "V",
    parameters = emptyList(),
)

object LudoBannerAdsInitFingerprint : Fingerprint(
    definingClass = BANNER_ADS,
    name = "initAds",
    returnType = "V",
    parameters = listOf("Lorg/cocos2dx/javascript/AppActivity;", "Ljava/lang/String;"),
)

object LudoBannerAdsLoadFingerprint : Fingerprint(
    definingClass = BANNER_ADS,
    name = "loadAds",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

// ------------------------------------------------------------------------------------------
// Native analytics / tracking bridges
// ------------------------------------------------------------------------------------------

object LudoAppActivityEventTrackingFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "EventTracking",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

object LudoAppActivityMsdkEventReportFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "MSDKEventReport",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;"),
)

object LudoAppActivitySetScreenNameFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "SetScreenName",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAppActivitySetUserPropertyFingerprint : Fingerprint(
    definingClass = APP_ACTIVITY,
    name = "SetUserProperty",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object LudoAnalyticsFirebaseSetEventFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "FirebaseSetEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/app/Activity;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
    ),
)

object LudoAnalyticsFirebaseSetScreenNameFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "FirebaseSetScreenName",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;", "Ljava/lang/String;"),
)

object LudoAnalyticsFirebaseUserPropertyFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "FirebaseUserProperty",
    returnType = "V",
    parameters = listOf(
        "Landroid/app/Activity;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
    ),
)

object LudoAnalyticsFirstReportFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "FirstReport",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;"),
)

object LudoAnalyticsMsdkEventReportFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "MSDKEventReport",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;"),
)

object LudoAnalyticsMsdkInitAnalyticsFingerprint : Fingerprint(
    definingClass = LUDO_ANALYTICS,
    name = "MSDKInitAnalytics",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;"),
)
