package app.franticg33k.patches.providepro.premium

import app.morphe.patcher.Fingerprint

/*
 * PairIP Play Store licensing surface. Provide Pro wraps its Application in
 * `com.pairip.application.Application`, whose attachBaseContext calls
 * `LicenseClient.checkLicense(Context)`, and ships the PairIP LicenseActivity. The app is
 * re-signed by the patcher, so a real Play license check fails and bounces to the PairIP
 * paywall/error dialog. These four methods are the same stable PairIP entry points used by the
 * other PairIP apps in this repo.
 */

object PairipCheckLicenseFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "checkLicense",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)

object PairipProcessResponseFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "processResponse",
    returnType = "V",
    parameters = listOf("I", "Landroid/os/Bundle;"),
)

object PairipValidateResponseFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseResponseHelper;",
    name = "validateResponse",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;", "Ljava/lang/String;"),
)

object PairipHandleErrorFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "handleError",
    returnType = "V",
    parameters = listOf("Lcom/pairip/licensecheck/LicenseCheckException;"),
)
