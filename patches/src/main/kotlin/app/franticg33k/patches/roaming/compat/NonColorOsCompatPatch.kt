package app.franticg33k.patches.roaming.compat

import app.franticg33k.patches.roaming.shared.Constants.COMPATIBILITY_ROAMING
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val roamingNonColorOsCompatPatch = bytecodePatch(
    name = "Non-ColorOS Launch Compatibility",
    description = "Supplies minimal implementations of the ColorOS-only framework classes that " +
        "0Roaming 16.1.3 calls unguarded on non-ColorOS Android 14+ devices, preventing startup " +
        "NoClassDefFoundError on Samsung and other non-ColorOS phones while ColorOS's own " +
        "framework classes still take precedence there. Includes com.oplus.wrapper.* " +
        "(SystemProperties, TelephonyManager, ServiceState, MccTable, Activity, Trace, Debug), " +
        "com.oplus.content.OplusFeatureConfigManager/OplusRemovableAppInfo, " +
        "com.oplus.app.IOplusProtectConnection/OplusHansFreezeManager, " +
        "com.oplus.osense.OsenseResEventClient/BgRunningCallback, " +
        "com.oplus.view.OplusWindowAttributesManager/ViewRootManager/OplusView, " +
        "com.oplus.inner.view.WindowManagerWrapper, " +
        "com.oplus.inner.telephony.TelephonyManagerWrapper, " +
        "com.oplus.graphics.OplusOutline/OplusOutlineAdapter/OplusPath/OplusPathAdapter/" +
        "OplusBlurParam, com.oplus.dynamicframerate.DynamicFrameRateManager/" +
        "AnimationVelocityCalculator, com.oplus.os.OplusBuild/WaveformEffect/" +
        "LinearmotorVibrator/OplusLockPatternUtils, com.oplus.zoomwindow." +
        "OplusZoomWindowInfo/OplusZoomWindowManager, android.app.OplusWhiteListManager, " +
        "android.content.pm.OplusPackageManager, and android.telephony." +
        "OplusOSTelephonyManager/OplusTelephonyManager. They delegate to standard Android APIs " +
        "or safe no-ops. Also bypasses VersionUtil.isMatchVersion (n7.i0.b), the hardcoded " +
        "ColorOS APK-signature check that rejects APKs re-signed with the Morphe key and sets " +
        "the unsupported-device dialog state during startup. Static and packaging verified on " +
        "16.1.3; app launch and on-device class loading verified on Samsung SM-S918B Android 16; " +
        "deeper compatibility paths and the signature-gate bypass not yet runtime-exercised.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ROAMING)
    extendWith("extensions/extension.mpe")

    execute {
        // Startup calls n7.e.f(), which sets n7.e.e = 4 when n7.i0.b() reports a signature
        // mismatch. That makes BaseActivity/MainActivity show the "not supported on this
        // device" dialog and stop. Patched APKs are signed with the Morphe key, not ColorOS's
        // certificate, so force the signature-match result to true.
        VersionUtilSignatureMatchFingerprint.method.addInstructions(0, "const/4 v0, 0x1\nreturn v0")
    }
}
