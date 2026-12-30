package app.franticg33k.patches.ludosuperstar.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    val COMPATIBILITY_LUDOSUPERSTAR = Compatibility(
        name = "Ludo World",
        packageName = "com.tencent.ludosuperstar",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x3949AB,
        // All Ludo World anchors and JS edits are verified against this exact release.
        // Do not add 2.1.20: it uses a different Unity/IL2CPP resource layout.
        targets = listOf(
            AppTarget(
                version = "2.1.10",
                isExperimental = false,
                minSdk = null,
            ),
        ),
    )
}
