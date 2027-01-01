package app.franticg33k.patches.providepro.analytics

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

/*
 * Suppresses the three analytics/tracking SDKs without breaking Firebase Core or Remote Config:
 *
 *  - Firebase Analytics: `logEvent`, `setUserId`, `setUserProperty` become no-ops and
 *    `setAnalyticsCollectionEnabled` is made a no-op so Dart code cannot re-enable collection.
 *    The companion manifest patch also sets `firebase_analytics_collection_enabled=false` at
 *    the application level, which stops automatic events (first_open/session_start) and uploads.
 *  - Firebase Crashlytics: `log`, both `recordException` overloads, `setUserId` and both
 *    `setCrashlyticsCollectionEnabled` overloads become no-ops; the manifest patch sets
 *    `firebase_crashlytics_collection_enabled=false` and DataCollectionArbiter reads that flag
 *    at startup, so crash reports are not collected or uploaded.
 *  - AppsFlyer: `AFa1tSDK` is the concrete AppsFlyerLib returned by `getInstance()` and is
 *    used both by the Flutter plugin and by native ad SDKs. `init` returns `this` without doing
 *    anything, and `start`/logging/session/purchase methods return immediately. The Flutter
 *    plugin's `initSdk` additionally short-circuits to `Result.success("success")`, so it never
 *    touches the SDK or registers listeners while Dart still completes its startup call.
 *
 * Firebase Core and Firebase Remote Config classes are deliberately untouched: the app uses
 * Remote Config for runtime configuration, and removing FirebaseInitProvider would break it.
 */

private const val PLUGIN_INIT_SUCCESS =
    "const-string v0, \"success\"\n" +
        "invoke-interface {p2, v0}, Lio/flutter/plugin/common/MethodChannel\$Result;->success(Ljava/lang/Object;)V\n" +
        "return-void"

private val VOID_STUBS: List<Fingerprint> = listOf(
    // Firebase Analytics
    FirebaseAnalyticsLogEventFingerprint,
    FirebaseAnalyticsSetCollectionFingerprint,
    FirebaseAnalyticsSetUserIdFingerprint,
    FirebaseAnalyticsSetUserPropertyFingerprint,
    // Firebase Crashlytics
    FirebaseCrashlyticsLogFingerprint,
    FirebaseCrashlyticsRecordExceptionFingerprint,
    FirebaseCrashlyticsRecordExceptionCustomFingerprint,
    FirebaseCrashlyticsSetCollectionBooleanFingerprint,
    FirebaseCrashlyticsSetCollectionPrimitiveFingerprint,
    FirebaseCrashlyticsSetUserIdFingerprint,
    // AppsFlyer start / event / revenue / session / purchase logging
    AppsFlyerStartContextFingerprint,
    AppsFlyerStartContextStringFingerprint,
    AppsFlyerStartWithListenerFingerprint,
    AppsFlyerLogEventFingerprint,
    AppsFlyerLogEventWithListenerFingerprint,
    AppsFlyerLogAdRevenueFingerprint,
    AppsFlyerLogSessionFingerprint,
    AppsFlyerSetCustomerIdFingerprint,
    AppsFlyerValidateInAppFingerprint,
    AppsFlyerValidateInAppDetailsFingerprint,
)

@Suppress("unused")
val removeProvideproAnalyticsPatch = bytecodePatch(
    name = "Remove Analytics / Tracking",
    description = "Disables Firebase Analytics, Firebase Crashlytics and AppsFlyer collection in " +
        "Provide Pro's dex bytecode: all event/crash/session/purchase logging and collection " +
        "setters become no-ops, AppsFlyer init returns without initialising and Flutter's initSdk " +
        "returns success early. Firebase Core and Remote Config stay functional. Paired with " +
        "DisableTrackingManifestPatch for the manifest flags and tracking permissions. Static " +
        "and packaging verified on 1.4.1; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        for (fingerprint in VOID_STUBS) {
            fingerprint.method.addInstructions(0, "return-void")
        }

        // init(String, AppsFlyerConversionListener, Context) returns AppsFlyerLib; returning
        // `this` keeps callers that chain on the returned instance working without starting SDK.
        AppsFlyerInitFingerprint.method.addInstructions(0, "return-object p0")

        // Flutter plugin initSdk(MethodCall, Result)V: report success and never touch AppsFlyer.
        AppsFlyerPluginInitSdkFingerprint.method.addInstructions(0, PLUGIN_INIT_SUCCESS)
    }
}
