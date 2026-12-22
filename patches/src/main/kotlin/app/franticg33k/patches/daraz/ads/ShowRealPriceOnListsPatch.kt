package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction22c
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableFieldReference
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference

/*
 * Show the real price instead of the promotional one on listing tiles.
 *
 * The recommendation/listing tiles (home JustForYou feed and its duplicates) carry two prices:
 * `itemPrice` (the real price, declared on each hierarchy's RecommendBaseComponent) and
 * `itemDiscountPrice` (the promo price, declared on the tile component itself). The delegate
 * renders `itemDiscountPrice` as the main price when a promo exists. Rule 7 - patch the single
 * writer: each component's `setItemDiscountPrice` is the one place the promo price lands, so the
 * patch rewrites its body to copy `itemPrice` into `itemDiscountPrice` instead. Every consumer
 * then sees the real price, with no null risk and no template change.
 *
 * Three component classes share the setter name, so each gets its own fingerprint pinned to its
 * stable (non-obfuscated) definingClass, and the field references use the correct defining class
 * per hierarchy (the two `component` packages share one RecommendBaseComponent; the `recommend`
 * package has its own).
 */

private val ITEM_PRICE = "itemPrice:Ljava/lang/String;"
private val ITEM_DISCOUNT_PRICE = "itemDiscountPrice:Ljava/lang/String;"

private class PriceSwap(
    val self: String,
    val base: String,
)

private val PRICE_SWAPS = listOf(
    PriceSwap(
        self = "Lcom/lazada/android/component/recommendation/been/component/JustForYouV2Component;",
        base = "Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;",
    ),
    PriceSwap(
        self = "Lcom/lazada/android/component/recommendation/been/componentnew/JustForYouV11Component;",
        base = "Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;",
    ),
    PriceSwap(
        self = "Lcom/lazada/android/recommend/been/component/JustForYouV2Component;",
        base = "Lcom/lazada/android/recommend/been/component/RecommendBaseComponent;",
    ),
)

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

    val method = JustForYouV2ComponentFingerprint.method
    swapIn(method, PRICE_SWAPS[0])
}

@Suppress("unused")
val showRealPriceOnListsV11Patch = bytecodePatch(
    name = "Show Real Price On Listings (V11)",
    description = "Same real-price swap for the JustForYouV11 tile component.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    val method = JustForYouV11ComponentFingerprint.method
    swapIn(method, PRICE_SWAPS[1])
}

@Suppress("unused")
val showRealPriceOnListsRecommendPatch = bytecodePatch(
    name = "Show Real Price On Listings (Recommend)",
    description = "Same real-price swap for the recommend-package JustForYouV2 tile component.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    val method = RecommendJustForYouV2ComponentFingerprint.method
    swapIn(method, PRICE_SWAPS[2])
}

private fun swapIn(method: MutableMethod, swap: PriceSwap) {
    val implementation = checkNotNull(method.implementation) {
        "Daraz: setItemDiscountPrice has no implementation"
    }
    if (AccessFlags.STATIC.isSet(method.accessFlags)) {
        throw PatchException("Daraz: setItemDiscountPrice became static; the swap reads the receiver")
    }
    // v0 is dead at entry (the original body only touches p1/p0), so it is the scratch.
    implementation.addInstruction(
        0,
        BuilderInstruction22c(Opcode.IGET_OBJECT, 0, 0, fieldRef(swap.base, ITEM_PRICE)),
    )
    implementation.addInstruction(
        1,
        BuilderInstruction22c(Opcode.IPUT_OBJECT, 0, 0, fieldRef(swap.self, ITEM_DISCOUNT_PRICE)),
    )
    implementation.addInstruction(2, BuilderInstruction10x(Opcode.RETURN_VOID))
}

/**
 * Search results page: the SRP DX parser writes the promo price ("priceShow") into the
 * "discountPrice" slot the cell template renders as the main price. Swapping that one
 * const-string literal to "originalPriceShow" makes the main price the real price; the
 * strikethrough ("priceText" <- "originalPriceShow") then matches it. The literal is unique in
 * the search stack, so the swap is the whole edit - const-string encoding is register+pool
 * index, so a longer literal does not move any instruction.
 */
@Suppress("unused")
val showRealPriceOnSearchPatch = bytecodePatch(
    name = "Show Real Price On Search",
    description = "SRP cells render the promo price as the main price; the DX parser's " +
        "\"priceShow\" source literal is swapped to \"originalPriceShow\" so the main price is " +
        "the real one.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val method = SearchPriceParserFingerprint.method
        val implementation = checkNotNull(method.implementation) {
            "Daraz: SRP price parser has no implementation"
        }
        val matches = implementation.instructions.filterIsInstance<BuilderInstruction21c>()
            .filter { it.opcode == Opcode.CONST_STRING && (it.reference as? StringReference)?.getString() == "priceShow" }
        if (matches.size != 1) {
            throw PatchException(
                "Daraz: expected exactly one const-string \"priceShow\" in the SRP parser, " +
                    "found ${matches.size}"
            )
        }
        val target = matches[0]
        val index = implementation.instructions.indexOf(target)
        implementation.replaceInstruction(
            index,
            BuilderInstruction21c(Opcode.CONST_STRING, target.registerA, ImmutableStringReference("originalPriceShow")),
        )
    }
}

/**
 * PDP: the pricemask section's getPriceText reads the promo price ("priceText"). Swapping that
 * literal to "originalPriceText" makes the visible PDP price the real one. Caveat: for products
 * with no discount the server may omit originalPriceText, in which case this getter returns null
 * - the discounted case (the one that matters here) always carries it.
 */
@Suppress("unused")
val showRealPriceOnPdpPatch = bytecodePatch(
    name = "Show Real Price On PDP",
    description = "The PDP pricemask price getter reads the promo price; its \"priceText\" source " +
        "literal is swapped to \"originalPriceText\" so the visible price is the real one.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val implementation = checkNotNull(PdpPriceMaskGetPriceTextFingerprint.method.implementation) {
            "Daraz: PDP getPriceText has no implementation"
        }
        val matches = implementation.instructions.filterIsInstance<BuilderInstruction21c>()
            .filter { it.opcode == Opcode.CONST_STRING && (it.reference as? StringReference)?.getString() == "priceText" }
        if (matches.size != 1) {
            throw PatchException(
                "Daraz: expected exactly one const-string \"priceText\" in PDP getPriceText, found ${matches.size}"
            )
        }
        implementation.replaceInstruction(
            implementation.instructions.indexOf(matches[0]),
            BuilderInstruction21c(Opcode.CONST_STRING, matches[0].registerA, ImmutableStringReference("originalPriceText")),
        )
    }
}