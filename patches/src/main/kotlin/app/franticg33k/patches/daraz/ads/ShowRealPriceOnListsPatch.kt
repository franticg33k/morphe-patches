package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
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