package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.bytecodePatch
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import app.franticg33k.patches.fricam.premium.PairipCheckLicenseFingerprint
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction22c
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableFieldReference

private val ITEM_PRICE = "itemPrice:Ljava/lang/String;"
private val ITEM_DISCOUNT_PRICE = "itemDiscountPrice:Ljava/lang/String;"

private fun fieldRef(defining: String, descriptor: String): ImmutableFieldReference {
    val colon = descriptor.lastIndexOf(':')
    return ImmutableFieldReference(defining, descriptor.substring(0, colon), descriptor.substring(colon + 1))
}

@Suppress("unused")
val showRealPriceOnListsPatch = bytecodePatch(
    name = "Show Real Price On Listings",
    description = "Listing tiles render itemDiscountPrice (the promo price) as the main price. " +
        "Each tile component's setItemDiscountPrice is rewritten to copy itemPrice (the real " +
        "price) into it instead, so every listing tile shows the real price.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    compatibleWith(COMPATIBILITY_DARAZ)

    PairipCheckLicenseFingerprint.method.implementation!!.addInstruction(0, BuilderInstruction22c(Opcode.IGET_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;", ITEM_PRICE)))
    PriceSwapTileA.method.implementation!!.addInstruction(1, BuilderInstruction22c(Opcode.IPUT_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/component/recommendation/been/component/JustForYouV2Component;", ITEM_DISCOUNT_PRICE)))
    PriceSwapTileA.method.implementation!!.addInstruction(2, BuilderInstruction10x(Opcode.RETURN_VOID))
}

@Suppress("unused")
val showRealPriceOnListsV11Patch = bytecodePatch(
    name = "Show Real Price On Listings (V11)",
    description = "Same real-price swap for the JustForYouV11 tile component.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    compatibleWith(COMPATIBILITY_DARAZ)

    PriceSwapTileB.method.implementation!!.addInstruction(0, BuilderInstruction22c(Opcode.IGET_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;", ITEM_PRICE)))
    PriceSwapTileB.method.implementation!!.addInstruction(1, BuilderInstruction22c(Opcode.IPUT_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/component/recommendation/been/component/JustForYouV11Component;", ITEM_DISCOUNT_PRICE)))
    PriceSwapTileB.method.implementation!!.addInstruction(2, BuilderInstruction10x(Opcode.RETURN_VOID))
}

@Suppress("unused")
val showRealPriceOnListsRecommendPatch = bytecodePatch(
    name = "Show Real Price On Listings (Recommend)",
    description = "Same real-price swap for the recommend-package JustForYouV2 tile component.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    compatibleWith(COMPATIBILITY_DARAZ)

    PriceSwapTileC.method.implementation!!.addInstruction(0, BuilderInstruction22c(Opcode.IGET_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/recommend/been/component/RecommendBaseComponent;", ITEM_PRICE)))
    PriceSwapTileC.method.implementation!!.addInstruction(1, BuilderInstruction22c(Opcode.IPUT_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/recommend/been/component/JustForYouV2Component;", ITEM_DISCOUNT_PRICE)))
    PriceSwapTileC.method.implementation!!.addInstruction(2, BuilderInstruction10x(Opcode.RETURN_VOID))
}

