package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.bytecodePatch
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction22c
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableFieldReference

@Suppress("unused")
val priceSwapProbePatch = bytecodePatch(
    name = "Price Swap Probe",
    description = "probe",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    PriceSwapTileA.method.implementation!!.addInstruction(
        0,
        BuilderInstruction22c(
            Opcode.IGET_OBJECT, 0, 0,
            ImmutableFieldReference(
                "Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;",
                "itemPrice", "Ljava/lang/String;",
            ),
        ),
    )
}
