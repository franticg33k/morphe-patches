package app.franticg33k.patches.ludosuperstar.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructionsOrNull
import app.morphe.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.Opcode

/*
 * Prepends `return-void` to every fingerprinted method once.
 *
 * A method whose first instruction is already `return-void` is treated as already patched and
 * left alone, so re-running the patcher on an output APK is idempotent instead of stacking
 * dead return instructions. Fingerprint resolution still proves each target method exists
 * exactly once before this helper runs.
 */
context(_: BytecodePatchContext)
internal fun stubVoidMethods(patchName: String, fingerprints: List<Fingerprint>) {
    for (fingerprint in fingerprints) {
        val method = fingerprint.method
        val label = fingerprint.name ?: method.name
        val first = method.instructionsOrNull?.firstOrNull()
        if (first?.opcode == Opcode.RETURN_VOID) {
            report(
                "Ludo World: $patchName already stubbed $label with return-void; leaving it alone.",
            )
            continue
        }
        method.addInstructions(0, "return-void")
        report("Ludo World: $patchName stubbed $label with return-void.")
    }
}
