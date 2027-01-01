package app.franticg33k.patches.roaming.compat

import app.morphe.patcher.Fingerprint

/*
 * 0Roaming checks that the installed APK is signed with a hardcoded ColorOS certificate
 * (`n7.i0.b()` -> `n7.i0.e(String)`) during startup. Patching and re-signing the APK with
 * the Morphe key makes that check fail, which sets the unsupported-device state `n7.e.e = 4`
 * and makes MainActivity/LocationDetailActivity show the "not supported on this device"
 * dialog and abort startup. The fingerprint pins the exact VersionUtil method so only the
 * re-signing check is neutralized; the region, system-user and post-OTA UID checks in
 * `n7.e.f()` remain in place.
 */

object VersionUtilSignatureMatchFingerprint : Fingerprint(
    definingClass = "Ln7/i0;",
    name = "b",
    returnType = "Z",
    parameters = emptyList(),
)
