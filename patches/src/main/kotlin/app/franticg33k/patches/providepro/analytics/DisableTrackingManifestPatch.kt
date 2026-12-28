package app.franticg33k.patches.providepro.analytics

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

/*
 * Manifest half of the analytics/tracking removal.
 *
 * Firebase Analytics and Crashlytics read collection flags from ApplicationInfo meta-data at
 * startup:
 *   - the APK only had `firebase_analytics_collection_enabled=true` nested inside MainActivity,
 *     not at the application level, so this patch adds application-level false flags for both
 *     Firebase Analytics and Crashlytics (plus Google Analytics ad-id/SSAID collection flags),
 *     and also flips the existing activity-level value to false;
 *   - tracking/advertising permissions are removed: READ_PHONE_STATE, AD_ID,
 *     ACCESS_ADSERVICES_{AD_ID,ATTRIBUTION,TOPICS} and BIND_GET_INSTALL_REFERRER_SERVICE.
 *
 * Firebase Core/Remote Config providers, FirebaseInitProvider, ads components and deep-link
 * intent filters are intentionally left intact so app configuration and content links keep
 * working.
 */

private val TRACKING_PERMISSIONS = listOf(
    "android.permission.READ_PHONE_STATE",
    "com.google.android.gms.permission.AD_ID",
    "android.permission.ACCESS_ADSERVICES_AD_ID",
    "android.permission.ACCESS_ADSERVICES_ATTRIBUTION",
    "android.permission.ACCESS_ADSERVICES_TOPICS",
    "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE",
)

private val DISABLED_APP_META = listOf(
    "firebase_analytics_collection_enabled",
    "firebase_crashlytics_collection_enabled",
    "google_analytics_adid_collection_enabled",
    "google_analytics_ssaid_collection_enabled",
)

@Suppress("unused")
val disableProvideproTrackingManifestPatch = resourcePatch(
    name = "Disable Tracking Manifest",
    description = "Adds application-level firebase_analytics_collection_enabled=false, " +
        "firebase_crashlytics_collection_enabled=false and Ad ID/SSAID collection flags, sets " +
        "the existing activity-level Firebase Analytics flag to false, and removes tracking " +
        "permissions (READ_PHONE_STATE, AD_ID, ACCESS_ADSERVICES_* and install-referrer). Keeps " +
        "Firebase Core and Remote Config intact. Static and packaging verified on 1.4.1; not yet " +
        "exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val app = manifest.getElementsByTagName("application").item(0) as Element
            val flagSet = DISABLED_APP_META.toSet()

            // Flip every existing Firebase/GA collection meta-data entry (including the nested
            // MainActivity one) to false.
            val metadatas = app.getElementsByTagName("meta-data")
            for (i in 0 until metadatas.length) {
                val meta = metadatas.item(i) as Element
                val name = meta.getAttribute("android:name")
                if (name in flagSet) {
                    meta.setAttribute("android:value", "false")
                }
            }

            // Ensure each flag also exists as a direct child of <application>, which is what
            // FirebaseAnalytics / Crashlytics / DataCollectionArbiter read from ApplicationInfo.
            for (name in DISABLED_APP_META) {
                var present = false
                val children = app.childNodes
                for (i in 0 until children.length) {
                    val child = children.item(i)
                    if (child is Element &&
                        child.tagName == "meta-data" &&
                        child.getAttribute("android:name") == name
                    ) {
                        child.setAttribute("android:value", "false")
                        present = true
                        break
                    }
                }
                if (!present) {
                    val meta = document.createElement("meta-data")
                    meta.setAttribute("android:name", name)
                    meta.setAttribute("android:value", "false")
                    app.appendChild(meta)
                }
            }

            // Remove tracking/advertising permissions.
            val permissionSet = TRACKING_PERMISSIONS.toSet()
            val permissions = manifest.getElementsByTagName("uses-permission")
            for (i in permissions.length - 1 downTo 0) {
                val permission = permissions.item(i) as Element
                if (permission.getAttribute("android:name") in permissionSet) {
                    manifest.removeChild(permission)
                }
            }
        }
    }
}
