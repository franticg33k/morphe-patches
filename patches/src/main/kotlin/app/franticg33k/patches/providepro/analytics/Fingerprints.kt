package app.franticg33k.patches.providepro.analytics

import app.morphe.patcher.Fingerprint

/*
 * Tracking/analytics method surface of the three SDKs Provide Pro actually ships:
 *
 *  - Firebase Analytics   (com.google.firebase.analytics.FirebaseAnalytics)
 *  - Firebase Crashlytics (com.google.firebase.crashlytics.FirebaseCrashlytics)
 *  - AppsFlyer            (com.appsflyer.internal.AFa1tSDK, the concrete AppsFlyerLib returned
 *                          by AppsFlyerLib.getInstance(), plus the Flutter plugin's initSdk)
 *
 * All classes are stable, non-obfuscated SDK packages. Methods are pinned by class + name +
 * exact descriptor; overloaded methods get one fingerprint each so every overload resolves
 * exactly once and no call path is left unpatched.
 */

// ------------------------------------------------------------------------------------------
// Firebase Analytics
// ------------------------------------------------------------------------------------------

object FirebaseAnalyticsLogEventFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Landroid/os/Bundle;"),
)

object FirebaseAnalyticsSetCollectionFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    name = "setAnalyticsCollectionEnabled",
    returnType = "V",
    parameters = listOf("Z"),
)

object FirebaseAnalyticsSetUserIdFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    name = "setUserId",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object FirebaseAnalyticsSetUserPropertyFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    name = "setUserProperty",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

// ------------------------------------------------------------------------------------------
// Firebase Crashlytics
// ------------------------------------------------------------------------------------------

object FirebaseCrashlyticsLogFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "log",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

object FirebaseCrashlyticsRecordExceptionFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "recordException",
    returnType = "V",
    parameters = listOf("Ljava/lang/Throwable;"),
)

object FirebaseCrashlyticsRecordExceptionCustomFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "recordException",
    returnType = "V",
    parameters = listOf(
        "Ljava/lang/Throwable;",
        "Lcom/google/firebase/crashlytics/CustomKeysAndValues;",
    ),
)

object FirebaseCrashlyticsSetCollectionBooleanFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "setCrashlyticsCollectionEnabled",
    returnType = "V",
    parameters = listOf("Ljava/lang/Boolean;"),
)

object FirebaseCrashlyticsSetCollectionPrimitiveFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "setCrashlyticsCollectionEnabled",
    returnType = "V",
    parameters = listOf("Z"),
)

object FirebaseCrashlyticsSetUserIdFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "setUserId",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

// ------------------------------------------------------------------------------------------
// AppsFlyer - concrete singleton returned by AppsFlyerLib.getInstance()
// ------------------------------------------------------------------------------------------

object AppsFlyerInitFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "init",
    returnType = "Lcom/appsflyer/AppsFlyerLib;",
    parameters = listOf(
        "Ljava/lang/String;",
        "Lcom/appsflyer/AppsFlyerConversionListener;",
        "Landroid/content/Context;",
    ),
)

object AppsFlyerStartContextFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)

object AppsFlyerStartContextStringFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;"),
)

object AppsFlyerStartWithListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;",
    ),
)

object AppsFlyerLogEventFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
    ),
)

object AppsFlyerLogEventWithListenerFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/attribution/AppsFlyerRequestListener;",
    ),
)

object AppsFlyerLogAdRevenueFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logAdRevenue",
    returnType = "V",
    parameters = listOf("Lcom/appsflyer/AFAdRevenueData;", "Ljava/util/Map;"),
)

object AppsFlyerLogSessionFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logSession",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)

object AppsFlyerSetCustomerIdFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "setCustomerIdAndLogSession",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Landroid/content/Context;"),
)

object AppsFlyerValidateInAppFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "validateAndLogInAppPurchase",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
    ),
)

object AppsFlyerValidateInAppDetailsFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "validateAndLogInAppPurchase",
    returnType = "V",
    parameters = listOf(
        "Lcom/appsflyer/AFPurchaseDetails;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/AppsFlyerInAppPurchaseValidationCallback;",
    ),
)

// Flutter plugin entry point. Dart only calls initSdk/onDeepLinking/cancelListening; short-
// circuiting initSdk to Result.success("success") stops the plugin from touching the SDK at all.
object AppsFlyerPluginInitSdkFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/appsflyersdk/AppsflyerSdkPlugin;",
    name = "initSdk",
    returnType = "V",
    parameters = listOf(
        "Lio/flutter/plugin/common/MethodCall;",
        "Lio/flutter/plugin/common/MethodChannel\$Result;",
    ),
)
