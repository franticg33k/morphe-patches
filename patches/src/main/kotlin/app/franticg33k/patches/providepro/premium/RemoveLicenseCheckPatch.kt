package app.franticg33k.patches.providepro.premium

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

/**
 * Neutralises PairIP's Play Store licence client so the re-signed APK (and installs without
 * Play licensing) runs without the licence dialog/kill switch.
 *
 * `checkLicense` is the static entry point called from `com.pairip.application.Application`
 * (and in some PairIP variants from LicenseContentProvider). Returning immediately from all
 * four methods mirrors the Prismatica/JellyWatch/Provide Lite license patches and covers both
 * the direct call and any asynchronous response/error callback that was already scheduled.
 */
@Suppress("unused")
val removeProvideproLicenseCheckPatch = bytecodePatch(
    name = "Remove License Check",
    description = "Bypasses the PairIP Google Play licensing check so Provide Pro runs without " +
        "a valid Play Store license after re-signing. Stubs LicenseClient.checkLicense, " +
        "processResponse, handleError and LicenseResponseHelper.validateResponse. Static and " +
        "packaging verified on 1.4.1; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        PairipCheckLicenseFingerprint.method.addInstructions(0, "return-void")
        PairipProcessResponseFingerprint.method.addInstructions(0, "return-void")
        PairipValidateResponseFingerprint.method.addInstructions(0, "return-void")
        PairipHandleErrorFingerprint.method.addInstructions(0, "return-void")
    }
}
