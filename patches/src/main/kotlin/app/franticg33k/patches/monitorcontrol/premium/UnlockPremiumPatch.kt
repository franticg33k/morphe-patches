package app.franticg33k.patches.monitorcontrol.premium

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.franticg33k.patches.monitorcontrol.shared.Constants.COMPATIBILITY_MONITORCONTROL
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11n

private const val FORCE_TRUE = """
    const/4 v0, 0x1
    return v0
"""

/**
 * Prepends an unconditional `true` return, which leaves the original body unreachable.
 *
 * Length-agnostic on purpose: no instruction index into the original body is assumed, so an app
 * update that reshapes the method body still gets the same result as long as the method is still
 * the one the fingerprint resolved.
 *
 * `v0` is a local: both targets are static with fewer parameter registers than
 * `registerCount`, and that is asserted rather than assumed - writing to a parameter register
 * would silently change the argument instead of the result.
 */
private fun MutableMethod.forceTrueReturn() {
    val body = implementation ?: throw PatchException(
        "Monitor & Control: $definingClass->$name has no body; the fingerprint resolved an " +
            "abstract or native method. Re-read the class and re-aim this edit " +
            "(docs/monitorcontrol-premium-analysis.md)."
    )
    val localCount = body.registerCount - parameterTypes.size
    check(localCount >= 1) {
        "Monitor & Control: $definingClass->$name has no local register to return true from " +
            "(registerCount=${body.registerCount}, " +
            "parameters=${parameterTypes.size}); the method body was reshaped - re-read it and " +
            "re-aim this edit (docs/monitorcontrol-premium-analysis.md)."
    }

    // Idempotency: recognise our own output instead of prepending a second copy.
    val instructions = body.instructions
    val first = instructions.firstOrNull() as? BuilderInstruction11n
    val second = instructions.getOrNull(1)
    if (first?.opcode == Opcode.CONST_4 && first.narrowLiteral == 1 &&
        second?.opcode == Opcode.RETURN
    ) {
        return
    }

    addInstructions(0, FORCE_TRUE)
}

@Suppress("unused")
val unlockMonitorControlPremiumPatch = bytecodePatch(
    name = "Unlock Premium",
    description = "Unlocks the Creators' Cloud paid features in Monitor & Control (Basic and " +
        "Premium plans): Snapshot, Image overlay, EL Zone, HDMI/UVC output, and the framing-preset " +
        "expansion (2 -> 10 presets). Entitlement is a purely local decision: the app caches the " +
        "purchased product id and maps it to a plan, then asks that plan whether it contains a " +
        "feature constant. The patch turns on the app's own " +
        "'sonyAccount.forceActiveSubscription' config switch (so the plan resolves to PREMIUM and " +
        "the Account screen shows an active plan) and makes the single feature-gate method answer " +
        "true for every feature.",
    default = true
) {
    compatibleWith(COMPATIBILITY_MONITORCONTROL)

    execute {
        // The plan lookup. `SubscriptionUtil.c()` short-circuits to ProductInfo(PREMIUM, 1) when
        // this config switch is true, so every feature list downstream is the Premium one and the
        // Account screen stops offering "update license". The APK ships assets/config.json empty,
        // which is why the switch is off in the store build.
        ForceActiveSubscriptionFingerprint.method.forceTrueReturn()

        // The feature gate itself. Kept as a second, independent edit: it stays correct even if a
        // later build reworks the product-id -> plan map, and it is the method the 30 call sites
        // actually ask.
        PremiumFeatureCheckFingerprint.method.forceTrueReturn()
    }
}
