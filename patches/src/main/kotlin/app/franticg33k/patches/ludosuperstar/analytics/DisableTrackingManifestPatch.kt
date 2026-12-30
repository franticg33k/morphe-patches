package app.franticg33k.patches.ludosuperstar.analytics

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

/*
 * Manifest half of Ludo World's analytics/tracking removal.
 *
 * Firebase Analytics and Crashlytics read these collection flags from ApplicationInfo
 * meta-data at startup. 2.1.10 had none of them, so this patch adds them as direct children of
 * <application> with value `false`:
 *
 *   firebase_analytics_collection_enabled
 *   firebase_crashlytics_collection_enabled
 *   google_analytics_adid_collection_enabled
 *   google_analytics_ssaid_collection_enabled
 *
 * It also removes the tracking/advertising permissions that are only used for device/install
 * fingerprinting or log collection:
 *
 *   android.permission.READ_PHONE_STATE
 *   android.permission.READ_LOGS
 *   com.google.android.gms.permission.AD_ID
 *   com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE
 *
 * Intentionally left intact: INTERNET/network permissions, CAMERA (unrelated to the analysis
 * target), FirebaseInitProvider / FirebaseMessaging / FCM receivers and IMSDK/Facebook
 * components, because Ludo World uses Firebase Messaging + IMSDK/Facebook for login, push and
 * account services. The manifest contains no IMSDK/Facebook tracking initialization to remove
 * safely without risking sign-in.
 *
 * Evidence and status
 * -------------------
 * static: AndroidManifest.xml in the 2.1.10 base APK contains the four permissions and none of
 * the meta-data flags before patching.
 *
 * packaging: applied through the real Morphe patcher; the output manifest reads back with the
 * flags added and permissions removed.
 *
 * runtime: NOT exercised. No device or emulator was available, so this is static and packaging
 * verification only.
 */

private val TRACKING_PERMISSIONS = listOf(
    "android.permission.READ_PHONE_STATE",
    "android.permission.READ_LOGS",
    "com.google.android.gms.permission.AD_ID",
    "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE",
)

private val DISABLED_APP_META = listOf(
    "firebase_analytics_collection_enabled",
    "firebase_crashlytics_collection_enabled",
    "google_analytics_adid_collection_enabled",
    "google_analytics_ssaid_collection_enabled",
)

@Suppress("unused")
val disableLudosuperstarTrackingManifestPatch = resourcePatch(
    name = "Disable Tracking Manifest",
    description = "Adds application-level firebase_analytics_collection_enabled=false, " +
        "firebase_crashlytics_collection_enabled=false and Google Analytics Ad ID/SSAID " +
        "collection flags, and removes READ_PHONE_STATE, READ_LOGS, AD_ID and install-referrer " +
        "permissions from Ludo World's manifest. Keeps Firebase Core/Messaging, IMSDK and " +
        "Facebook components intact so login and notifications keep working. Static and " +
        "packaging verified on 2.1.10; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val app = manifest.getElementsByTagName("application").item(0) as Element
            val flagSet = DISABLED_APP_META.toSet()

            // Flip any existing collection flag anywhere in <application> to false.
            val metadatas = app.getElementsByTagName("meta-data")
            for (i in 0 until metadatas.length) {
                val meta = metadatas.item(i) as Element
                val name = meta.getAttribute("android:name")
                if (name in flagSet) {
                    meta.setAttribute("android:value", "false")
                }
            }

            // Ensure each flag exists directly under <application>, where FirebaseAnalytics
            // and DataCollectionArbiter read it from ApplicationInfo.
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
