package app.franticg33k.patches.roaming.premium

import app.franticg33k.patches.roaming.compat.roamingNonColorOsCompatPatch
import app.franticg33k.patches.roaming.shared.Constants.COMPATIBILITY_ROAMING
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val unlockRoamingPremiumPatch = bytecodePatch(
    name = "Unlimited / Free Data (Client-Side)",
    description = "Bypasses 0Roaming's client-side data quota and time enforcement: " +
        "OrderController.getRemainDataFromCos reports 1024 GB remaining, " +
        "OrderController.checkTimeExpired becomes a no-op, and TaskProcessor's queued expiry " +
        "handlers are skipped. Only client-side quota/time enforcement is bypassed; carrier and " +
        "server-side enforcement (plan provisioning, activation, network quota and account " +
        "expiry) remains and can still block data. Static and packaging verified on 16.1.3; " +
        "patched methods runtime-checked via on-device invocations on Samsung Android 16 and " +
        "app launch verified; full UI/account flow not yet exercised.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ROAMING)
    dependsOn(roamingNonColorOsCompatPatch)

    execute {
        // 1048576.0f (0x49800000) is 1024 GB in the app's MB-based formatter (>=1024 divides
        // once by 1024 and adds the GB unit), and is far enough above zero that
        // getRemainDataWithCheckOver never takes its remain == 0 expiry branch.
        OrderControllerGetRemainDataFromCosFingerprint.method.addInstructions(
            0,
            "const v0, 0x49800000\nreturn v0",
        )

        // Otherwise getOrderEndTimeWithCheck would mark an elapsed order OBSOLETE/EXPIRED and
        // enqueue an expiry task.
        OrderControllerCheckTimeExpiredFingerprint.method.addInstructions(0, "return-void")

        // Drop any expiry tasks already queued, including ones enqueued from server responses.
        TaskProcessorProcessExpiredForDataTasksFingerprint.method.addInstructions(0, "return-void")
        TaskProcessorProcessExpiredFreeTasksFingerprint.method.addInstructions(0, "return-void")
        TaskProcessorProcessExpiredTasksFingerprint.method.addInstructions(0, "return-void")
    }
}
