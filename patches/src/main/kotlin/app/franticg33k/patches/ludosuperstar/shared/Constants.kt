package app.franticg33k.patches.ludosuperstar.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    val COMPATIBILITY_LUDOSUPERSTAR = Compatibility(
        name = "Ludo World",
        packageName = "com.tencent.ludosuperstar",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x3949AB,
    )
}
