package app.franticg33k.patches.roaming.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    /*
     * Pinned to the single analyzed build. The fingerprints are readable names in this release,
     * but the patches stub exact methods in the app's obfuscated-free internal controllers and
     * `o7.a`; a new release must be re-analyzed before it is advertised as compatible.
     */
    val COMPATIBILITY_ROAMING = Compatibility(
        name = "0Roaming",
        packageName = "com.redteamobile.roaming",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xD81B60,
        targets = listOf(
            AppTarget(
                version = "16.1.3",
                isExperimental = false,
                minSdk = null,
            ),
        ),
    )
}
