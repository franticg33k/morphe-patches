package app.franticg33k.patches.providepro.manifest

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

/**
 * Removes the PairIP manifest leftovers: `com.pairip.licensecheck.LicenseActivity`, any
 * LicenseContentProvider entry, and the `com.android.vending.CHECK_LICENSE` permission.
 *
 * The application is still `com.pairip.application.Application` (its attachBaseContext is what
 * calls LicenseClient.checkLicense, which RemoveLicenseCheckPatch stubs). Removing the activity
 * and permission means even an accidental launch of the PairIP dialog cannot happen and the
 * patched APK no longer advertises a Play licence check.
 */
@Suppress("unused")
val removeProvideproLicenseActivityPatch = resourcePatch(
    name = "Remove License Activity",
    description = "Removes the PairIP LicenseActivity, LicenseContentProvider (if present) and " +
        "the com.android.vending.CHECK_LICENSE permission from AndroidManifest.xml, so a " +
        "re-signed Provide Pro APK does not launch the PairIP licence/paywall dialog. Static and " +
        "packaging verified on 1.4.1; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        document("AndroidManifest.xml").use { document ->
            val app = document.getElementsByTagName("application").item(0) as Element
            val manifest = document.documentElement

            // PairIP LicenseActivity
            val activities = app.getElementsByTagName("activity")
            for (i in activities.length - 1 downTo 0) {
                val activity = activities.item(i) as Element
                if (activity.getAttribute("android:name") ==
                    "com.pairip.licensecheck.LicenseActivity"
                ) {
                    app.removeChild(activity)
                }
            }

            // PairIP LicenseContentProvider (present in some PairIP variants; defensive here)
            val providers = app.getElementsByTagName("provider")
            for (i in providers.length - 1 downTo 0) {
                val provider = providers.item(i) as Element
                val name = provider.getAttribute("android:name")
                if (name == "com.pairip.licensecheck.LicenseContentProvider" ||
                    name.endsWith(".com.pairip.licensecheck.LicenseContentProvider")
                ) {
                    app.removeChild(provider)
                }
            }

            // com.android.vending.CHECK_LICENSE permission
            val permissions = manifest.getElementsByTagName("uses-permission")
            for (i in permissions.length - 1 downTo 0) {
                val permission = permissions.item(i) as Element
                if (permission.getAttribute("android:name") ==
                    "com.android.vending.CHECK_LICENSE"
                ) {
                    manifest.removeChild(permission)
                }
            }
        }
    }
}
