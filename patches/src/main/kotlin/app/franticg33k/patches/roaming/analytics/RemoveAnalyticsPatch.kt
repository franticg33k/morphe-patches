package app.franticg33k.patches.roaming.analytics

import app.franticg33k.patches.roaming.compat.roamingNonColorOsCompatPatch
import app.franticg33k.patches.roaming.shared.Constants.COMPATIBILITY_ROAMING
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private const val NULL_RETURN = "const/4 p0, 0x0\nreturn-object p0"

private val VOID_STUBS: List<Fingerprint> = listOf(
    AnalyticsUtilsQueueFingerprint,
    AnalyticsUtilsScheduleFingerprint,
)

private val NULL_RETURN_STUBS: List<Fingerprint> = listOf(
    AnalyticsControllerUploadBuriedPointDataFingerprint,
    AnalyticsControllerUploadStatSourceFingerprint,
    AnalyticsControllerUploadUsageFingerprint,
    RemoteConsoleUploadBuriedPointFingerprint,
    RemoteConsoleUploadStatSourceFingerprint,
    RemoteConsoleUploadStatusFingerprint,
    RemoteConsoleUploadUsageFingerprint,
)

@Suppress("unused")
val removeRoamingAnalyticsPatch = bytecodePatch(
    name = "Remove Analytics / Tracking",
    description = "Disables 0Roaming's built-in analytics and telemetry: AnalyticsController's " +
        "three upload wrappers and RemoteConsole's four upload endpoints return null " +
        "(uploadBuriedPoint, uploadStatSource, uploadStatus, uploadUsage), and o7.a's local " +
        "event collector q and periodic upload scheduler x become no-ops. Normal API metadata " +
        "and account functionality stay intact. Static and packaging verified on 16.1.3; " +
        "patched methods runtime-checked via on-device invocations on Samsung Android 16 and " +
        "app launch verified; full UI flow not yet exercised.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ROAMING)
    dependsOn(roamingNonColorOsCompatPatch)

    execute {
        for (fingerprint in VOID_STUBS) {
            fingerprint.method.addInstructions(0, "return-void")
        }
        for (fingerprint in NULL_RETURN_STUBS) {
            fingerprint.method.addInstructions(0, NULL_RETURN)
        }
    }
}
