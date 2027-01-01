package app.franticg33k.patches.ludosuperstar.analytics

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsFirebaseSetEventFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsFirebaseSetScreenNameFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsFirebaseUserPropertyFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsFirstReportFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsMsdkEventReportFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAnalyticsMsdkInitAnalyticsFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityEventTrackingFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivityMsdkEventReportFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivitySetScreenNameFingerprint
import app.franticg33k.patches.ludosuperstar.shared.LudoAppActivitySetUserPropertyFingerprint
import app.franticg33k.patches.ludosuperstar.shared.stubVoidMethods
import app.morphe.patcher.patch.bytecodePatch

/*
 * Native half of Ludo World's analytics/monitoring removal.
 *
 * JS reports reach Android through AppActivity's four static bridge methods
 * (EventTracking, MSDKEventReport, SetScreenName, SetUserProperty). Those forward into
 * LudoAnalytics, which drives Firebase Analytics (`FirebaseSetEvent`,
 * `FirebaseSetScreenName`, `FirebaseUserProperty`, `FirstReport`) and Tencent IMSDKStat
 * (`MSDKInitAnalytics`, `MSDKEventReport`, plus per-event reporting inside those methods).
 *
 * This patch prepends `return-void` to all ten void methods. It deliberately does NOT touch
 * AppActivity.initSDK / initUISDK, Facebook/Google login, IAP/Midas, push registration or
 * Firebase Messaging: those are app functionality, not analytics, and removing SDK
 * initialization wholesale would break login and notifications.
 *
 * Evidence and status
 * -------------------
 * static: all ten fingerprints resolve to exactly one method by non-obfuscated class + name +
 * V return + exact parameters in the 2.1.10 dex.
 *
 * packaging: applied through the real Morphe patcher; the dex entries read back patched.
 *
 * runtime: NOT exercised. No device or emulator was available, so this is static and packaging
 * verification only.
 */

private val VOID_STUBS = listOf(
    // JS bridge entry points in AppActivity.
    LudoAppActivityEventTrackingFingerprint,
    LudoAppActivityMsdkEventReportFingerprint,
    LudoAppActivitySetScreenNameFingerprint,
    LudoAppActivitySetUserPropertyFingerprint,
    // Firebase / IMSDK analytics implementation in LudoAnalytics.
    LudoAnalyticsFirebaseSetEventFingerprint,
    LudoAnalyticsFirebaseSetScreenNameFingerprint,
    LudoAnalyticsFirebaseUserPropertyFingerprint,
    LudoAnalyticsFirstReportFingerprint,
    LudoAnalyticsMsdkEventReportFingerprint,
    LudoAnalyticsMsdkInitAnalyticsFingerprint,
)

@Suppress("unused")
val disableLudosuperstarNativeAnalyticsPatch = bytecodePatch(
    name = "Disable Native Analytics",
    description = "Stubs Ludo World's native analytics bridges: AppActivity.EventTracking, " +
        "MSDKEventReport, SetScreenName and SetUserProperty, plus LudoAnalytics' Firebase " +
        "event/screen/user-property/FirstReport and MSDK initialize/event-report methods all " +
        "return immediately. Keeps AppActivity.initSDK, login, IAP, push and Firebase Messaging " +
        "configuration intact. Static and packaging verified on 2.1.10; not yet exercised on a " +
        "device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        stubVoidMethods("Disable Native Analytics", VOID_STUBS)
    }
}
