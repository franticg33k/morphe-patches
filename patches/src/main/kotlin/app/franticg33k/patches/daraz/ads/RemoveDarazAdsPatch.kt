package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.BuilderInstruction
import com.android.tools.smali.dexlib2.builder.Label
import com.android.tools.smali.dexlib2.builder.MutableMethodImplementation
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21t
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction35c
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference

/*
 * Daraz 9.42.3 ships no third-party ad SDK; the visible ads are first-party Mars splash ads and
 * an order-list ad tile. This patch kills the splash one at its single funnel.
 *
 * Both splash branches in `com.lazada.splash.i.l` - the ad branch (`MaterialVO.isAd()` true) and
 * the brand branch - end in `SplashPresenterImpl.onCreateSplashUI`. The guard inserted at index 0
 * re-checks `MaterialVO.isAd()` and, when true, takes the app's OWN early return: it calls the
 * listener's `onSplashStop()` and returns, exactly the path `onCreateSplashUI` already takes for
 * "SkipSplash=true" (AGENTS.md rule 5). Brand splashes (isAd false) fall through untouched, so
 * only ads are removed.
 *
 * The guard is built with dexlib2 builders, not inline smali, for the reasons documented in
 * nepalipatro's RemoveAdsPatch: `addInstructions(index, String)` assembles inside a fixed
 * 16-register template and drops rejected lines silently. Every format used here (21t, 35c, 11x,
 * 10x) encodes registers as 4-bit nibbles, so all named registers stay under v16 - asserted
 * below against the method's real parameter layout.
 */

private const val MATERIAL_VO_IS_AD =
    "Lcom/lazada/android/splash/db/MaterialVO;->isAd()Z"
private const val ON_SPLASH_STOP =
    "Lcom/lazada/android/splash/ui/ISplashPresenter${'$'}OnSplashListener;->onSplashStop()V"

private fun methodReference(descriptor: String): ImmutableMethodReference {
    val arrow = descriptor.indexOf("->")
    val definingClass = descriptor.substring(0, arrow)
    val remainder = descriptor.substring(arrow + 2)
    val open = remainder.indexOf('(')
    val name = remainder.substring(0, open)
    val tail = remainder.substring(open + 1)
    val close = tail.lastIndexOf(')')
    val parameterTypes = tail.substring(0, close)
        .split(";")
        .filter { it.isNotEmpty() }
        .map { "$it;" }
    return ImmutableMethodReference(definingClass, name, parameterTypes, tail.substring(close + 1))
}

/** A branch whose target is a [Target] name, resolved once positions are final. */
private class Branch(val opcode: Opcode, val register: Int, val target: String)

/** A label placed at this point; the following instruction is its target. */
private class Target(val name: String)

/** Inserts [program] at [index], resolving branch targets afterwards (three passes). */
private fun MutableMethod.insertProgram(index: Int, program: List<Any>, label: String) {
    val implementation = checkNotNull(implementation) { "Daraz: $label has no implementation" }
    val parkingLabel = implementation.newLabelForIndex(0)

    var cursor = index
    val branchPositions = ArrayList<Pair<Int, Branch>>()
    program.forEach { item ->
        when (item) {
            is BuilderInstruction -> { implementation.addInstruction(cursor, item); cursor++ }
            is Branch -> {
                implementation.addInstruction(cursor, BuilderInstruction21t(item.opcode, item.register, parkingLabel))
                branchPositions += cursor to item
                cursor++
            }
            is Target -> Unit
        }
    }

    val labels = HashMap<String, Label>()
    program.filterIsInstance<Target>().forEach { target ->
        var preceding = 0
        for (item in program) {
            if (item === target) break
            if (item is BuilderInstruction || item is Branch) preceding++
        }
        labels[target.name] = implementation.newLabelForIndex(index + preceding)
    }
    branchPositions.forEach { (position, branch) ->
        implementation.replaceInstruction(
            position,
            BuilderInstruction21t(branch.opcode, branch.register, requireNotNull(labels[branch.target]) { "unknown ${branch.target}" }),
        )
    }
}

private const val RUN = "morphe_run"
private const val STOP = "morphe_stop"

/**
 * `if (material == null || !material.isAd()) fall through;`
 * `if (listener != null) listener.onSplashStop();`
 * `return;`
 *
 * p3 is the MaterialVO, p4 the listener. In 9.42.3 `onCreateSplashUI` is `.locals 8` with five
 * parameter slots, so p3/p4 land on v11/v12 - both nibble-representable, asserted below. v0 is
 * dead at entry (its first original use is a `const-string` write), so it doubles as scratch.
 */
private fun splashAdGuard(material: Int, listener: Int, scratch: Int) = listOf(
    Branch(Opcode.IF_EQZ, material, RUN),
    BuilderInstruction35c(Opcode.INVOKE_VIRTUAL, 1, material, scratch, 0, 0, 0, methodReference(MATERIAL_VO_IS_AD)),
    BuilderInstruction11x(Opcode.MOVE_RESULT, scratch),
    Branch(Opcode.IF_EQZ, scratch, RUN),
    Branch(Opcode.IF_EQZ, listener, STOP),
    BuilderInstruction35c(Opcode.INVOKE_INTERFACE, 1, listener, 0, 0, 0, 0, methodReference(ON_SPLASH_STOP)),
    Target(STOP),
    BuilderInstruction10x(Opcode.RETURN_VOID),
    Target(RUN),
)

@Suppress("unused")
val removeDarazSplashAdsPatch = bytecodePatch(
    name = "Remove Splash Ads",
    description = "Removes the first-party Mars splash ads from Daraz. Every splash funnel ends " +
        "in SplashPresenterImpl.onCreateSplashUI; a guard there checks MaterialVO.isAd() and, " +
        "for ads, takes the app's own onSplashStop early return so no ad UI is ever created. " +
        "Brand (non-ad) splashes are left intact.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val method = SplashCreateSplashUIFingerprint.method
        val implementation = checkNotNull(method.implementation) {
            "Daraz: onCreateSplashUI has no implementation"
        }
        if (AccessFlags.STATIC.isSet(method.accessFlags)) {
            throw PatchException(
                "Daraz: onCreateSplashUI became static; the guard reads MaterialVO from its " +
                    "parameter slot"
            )
        }
        // p3 = MaterialVO, p4 = listener. Parameter slots count from registerCount - arity.
        val parameterBase = implementation.registerCount - (method.parameterTypes.size + 1)
        val material = parameterBase + 3
        val listener = parameterBase + 4
        if (material > 15 || listener > 15) {
            throw PatchException(
                "Daraz: onCreateSplashUI parameter slots v$material/v$listener exceed the v15 " +
                    "nibble limit of the 21t/35c encodings"
            )
        }
        method.insertProgram(0, splashAdGuard(material, listener, scratch = 0), "splash ad guard")
    }
}

@Suppress("unused")
val removeDarazOrderListAdsPatch = bytecodePatch(
    name = "Remove Order-List Ads",
    description = "Removes the Chameleon 'advertisement' tile from the Daraz orders tab by " +
        "neutralising the delegate that builds it, so the ad view is never created.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val method = OrderListAdDelegateFingerprint.method
        checkNotNull(method.implementation) {
            "Daraz: order-list ad delegate has no implementation"
        }
        // Pure no-op: the method only builds and hands over the ad tile view, so returning
        // immediately drops the tile without disturbing the orders list around it.
        method.addInstructions(0, "return-void")
    }
}