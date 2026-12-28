package app.franticg33k.patches.providepro.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    /*
     * Pinned to a single version: the premium and ad patches edit exact instruction bytes in
     * the arm64-v8a Dart AOT snapshot `libapp.so`, whose layout changes with any Dart rebuild.
     * Advertising other versions would offer a patch whose anchors will fail mid-patch; a target
     * list makes the manager refuse an unverified build up front.
     *
     * Adding a version is a deliberate act: re-disassemble the new `libapp.so`, re-locate the
     * entitlement writer/initializer and the central ad gate, update the anchors in
     * premium/UnlockPremiumPatch.kt and ads/RemoveAdsPatch.kt, then add the same version here
     * and to tools/appdata/providepro.yml.
     */
    val COMPATIBILITY_PROVIDEPRO = Compatibility(
        name = "Provide Pro-Immersive watching",
        packageName = "com.providepro.adfreemini",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFB8C00,
        targets = listOf(
            AppTarget(
                version = "1.4.1",
                isExperimental = false,
                minSdk = null,
            ),
        ),
    )
}
