package app.franticg33k.patches.monitorcontrol.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_MONITORCONTROL = Compatibility(
        name = "Monitor & Control",
        packageName = "jp.co.sony.playmemoriesmobile.proremote",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x212121,
        // Only 3.1.0 (versionCode 21) has been read. The fingerprint set is name-free - it
        // anchors on "SubscriptionUtil" / the Play product ids / the app's own config keys - so a
        // later build is a re-verify (run tools/fingerprints.py), not necessarily a re-pin.
        targets = listOf(
            AppTarget(
                version = "3.1.0",
                isExperimental = false,
                minSdk = null,
            ),
            AppTarget(
                version = "3.1.1",
                isExperimental = false,
                minSdk = null,
            ),
        ),
    )
}
