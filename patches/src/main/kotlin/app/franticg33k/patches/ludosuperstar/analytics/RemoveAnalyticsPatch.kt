package app.franticg33k.patches.ludosuperstar.analytics

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.JsEdit
import app.franticg33k.patches.ludosuperstar.shared.LUDO_MAIN_JS
import app.franticg33k.patches.ludosuperstar.shared.LUDO_TSDK_JS
import app.franticg33k.patches.ludosuperstar.shared.editJsResource
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Removes Ludo World's JavaScript analytics and telemetry calls.
 *
 * Ludo World 2.1.10 is a Cocos Creator 2.x game. The reporting paths are JavaScript bundles:
 *
 *   assets/assets/main/index.js
 *     - FirebaseEventTrack.EventReport / FirebaseSetScreen / FirebaseSetUserProperty
 *     - MSDKEventTrack.eventReport
 *     - TsdkFacade.setupBadJsInit (BadJS/setup hook)
 *     - ITopManager.EventTracking / MSDKEventReport / SetScreenName / SetUserProperty
 *       (jsb.reflection into AppActivity)
 *     - SNSReport.notifyReport / reportNetworkAverageSpeed / localGameReport / reportPlayerExit
 *   assets/src/assets/Script/TSDK/tsdk.js
 *     - tsdk.lE.prototype.notifySNSReport / notifySNSReportVecVal
 *     - tsdk.TSCore.prototype.notifySNSReport / notifySNSReportVecVal
 *     - tsdk.TSPlatAPI.prototype.setupBadJs
 *
 * Each function gets a leading `return;` inserted immediately after its opening brace. The
 * function body is left in place byte-for-byte so source offsets and other modules are not
 * disturbed, while the function returns undefined instead of sending anything. Callers do not
 * consume return values from these reporting functions.
 *
 * The companion patches cover the native side and manifest:
 *   - Disable Native Analytics: stubs AppActivity's four analytics bridges and LudoAnalytics'
 *     Firebase/MSDK/initialize methods (leaving AppActivity.initSDK, login, IAP and Firebase
 *     Messaging configuration intact).
 *   - Disable Tracking Manifest: adds application-level collection-off flags and removes
 *     READ_PHONE_STATE, READ_LOGS, AD_ID and install-referrer permissions.
 *
 * Evidence and status
 * -------------------
 * static: every anchor below occurs exactly once in the 2.1.10 bundles. The helper asserts
 * unique pristine anchors, recognises already-inserted `return;` on a second pass, and throws
 * PatchException on drift instead of editing a different function.
 *
 * packaging: applied through the real Morphe patcher; the output APK's JS entries read back
 * changed.
 *
 * runtime: NOT exercised. No device or emulator was available, so this is static and packaging
 * verification only.
 */

private val ANALYTICS_MAIN_EDITS = listOf(
    "FirebaseEventTrack.EventReport (JS no-op)" to
        "e.EventReport = function(e, t, a) {\n",
    "FirebaseEventTrack.FirebaseSetScreen (JS no-op)" to
        "e.FirebaseSetScreen = function(e) {\n",
    "FirebaseEventTrack.FirebaseSetUserProperty (JS no-op)" to
        "e.FirebaseSetUserProperty = function(e) {\n",
    "MSDKEventTrack.eventReport (JS no-op)" to
        "e.eventReport = function(e, t) {\n",
    "TsdkFacade.setupBadJsInit (JS no-op)" to
        "setupBadJsInit: function() {\n",
    "SNSReport.notifyReport (JS no-op)" to
        "e.notifyReport = function(e, t, a, r, l, d, u) {\n",
    "SNSReport.reportNetworkAverageSpeed (JS no-op)" to
        "e.reportNetworkAverageSpeed = function(e) {\n",
    "SNSReport.localGameReport (JS no-op)" to
        "e.localGameReport = function(e, t, a, r, l, d, u, f) {\n",
    "SNSReport.reportPlayerExit (JS no-op)" to
        "e.reportPlayerExit = function(e, t) {\n",
    "ITopManager.EventTracking (JS no-op)" to
        "t.EventTracking = function(e, t) {\n",
    "ITopManager.MSDKEventReport (JS no-op)" to
        "t.MSDKEventReport = function(e, t, a) {\n",
    "ITopManager.SetScreenName (JS no-op)" to
        "t.SetScreenName = function(e) {\n",
    "ITopManager.SetUserProperty (JS no-op)" to
        "t.SetUserProperty = function(e) {\n",
).map { (label, header) ->
    JsEdit(
        label = label,
        from = header,
        to = header + "return;\n",
    )
}

private val ANALYTICS_TSDK_EDITS = listOf(
    "TSDK lE.notifySNSReport (JS no-op)" to
        "tsdk.lE.prototype.notifySNSReport = function(t, e) {\n",
    "TSDK lE.notifySNSReportVecVal (JS no-op)" to
        "tsdk.lE.prototype.notifySNSReportVecVal = function(t, e) {\n",
    "TSDK TSCore.notifySNSReport (JS no-op)" to
        "tsdk.TSCore.prototype.notifySNSReport = function(t, e) {\n",
    "TSDK TSCore.notifySNSReportVecVal (JS no-op)" to
        "tsdk.TSCore.prototype.notifySNSReportVecVal = function(t, e) {\n",
    "TSDK TSPlatAPI.setupBadJs (JS no-op)" to
        "tsdk.TSPlatAPI.prototype.setupBadJs = function(t) {\n",
).map { (label, header) ->
    JsEdit(
        label = label,
        from = header,
        to = header + "return;\n",
    )
}

@Suppress("unused")
val removeLudosuperstarAnalyticsPatch = rawResourcePatch(
    name = "Remove Analytics / Tracking",
    description = "Disables Ludo World's JavaScript reporting: inserts an early return into " +
        "FirebaseEventTrack, MSDKEventTrack, SNSReport (notify/report/exit), TsdkFacade's BadJS " +
        "hook, ITopManager's analytics bridges and TSDK's notifySNSReport/setupBadJs functions. " +
        "Paired with Disable Native Analytics for AppActivity/LudoAnalytics and Disable Tracking " +
        "Manifest for Firebase/GA collection flags and tracking permissions. Static and " +
        "packaging verified on 2.1.10; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        editJsResource(
            resourceContext = this,
            path = LUDO_MAIN_JS,
            edits = ANALYTICS_MAIN_EDITS,
            patchName = "Remove Analytics / Tracking (main bundle)",
        )
        editJsResource(
            resourceContext = this,
            path = LUDO_TSDK_JS,
            edits = ANALYTICS_TSDK_EDITS,
            patchName = "Remove Analytics / Tracking (TSDK)",
        )
    }
}
