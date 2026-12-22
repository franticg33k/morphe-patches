package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11n
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction22c
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableFieldReference

/*
 * Quality-of-life patches for Daraz 9.42.3, on top of the ad removals.
 *
 *  1. PopLayer popups - the Alibaba campaign popup system (launch coupons, PDP offers, maintab
 *     banners) gates every pop through `PopLayer.isValidActivity(Activity)`, which in this build
 *     is a two-instruction `return true`. The patch rewrites it to `return false`, so no PopLayer
 *     popup is ever shown; config prefetch and tracking keep running, nothing else changes.
 *
 *  2. Notification permission prompt - `PostNotificationPermission.c(AppCompatActivity)` is the
 *     single static entry that raises the POST_NOTIFICATIONS system dialog (called from
 *     EnterActivity and DialogPermRequestActivity). Returning immediately removes the prompt;
 *     the app degrades to no-notification permission instead of asking.
 */

@Suppress("unused")
val removeDarazPopupsPatch = bytecodePatch(
    name = "Remove PopLayer Popups",
    description = "Disables every Alibaba PopLayer campaign popup (launch, PDP, maintab) by " +
        "flipping PopLayer.isValidActivity to return false, the gate every pop consults.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val method = PopLayerIsValidActivityFingerprint.method
        val implementation = checkNotNull(method.implementation) {
            "Daraz: PopLayer.isValidActivity has no implementation"
        }
        // The override is `.locals 4`; v0 is dead at entry (its first original use is the
        // `const/4 v0, 0x0` write), so prepend `const/4 v0, 0x0; return v0` and let the
        // original body become dead code after the return, which the verifier accepts.
        implementation.addInstruction(0, BuilderInstruction11n(Opcode.CONST_4, 0, 0))
        implementation.addInstruction(1, BuilderInstruction11x(Opcode.RETURN, 0))
    }
}

@Suppress("unused")
val removeDarazNotificationPromptPatch = bytecodePatch(
    name = "Remove Notification Prompt",
    description = "Removes the POST_NOTIFICATIONS permission dialog by neutralising " +
        "PostNotificationPermission.c, the single static entry that raises it.",
    default = true
) {
    compatibleWith(COMPATIBILITY_DARAZ)

    execute {
        val method = NotificationPromptFingerprint.method
        checkNotNull(method.implementation) {
            "Daraz: PostNotificationPermission.c has no implementation"
        }
        method.implementation!!.addInstruction(0, BuilderInstruction10x(Opcode.RETURN_VOID))
    }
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

    PriceSwapTileA.method.implementation!!.addInstruction(0, BuilderInstruction22c(Opcode.IGET_OBJECT, 0, 0, fieldRef("Lcom/lazada/android/component/recommendation/been/component/RecommendBaseComponent;", ITEM_PRICE)))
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

