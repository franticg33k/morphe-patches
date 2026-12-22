package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.franticg33k.patches.daraz.shared.Constants.COMPATIBILITY_DARAZ
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction10x
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11n
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11x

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
        val x = JustForYouV2ComponentFingerprint.method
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