package app.franticg33k.patches.roaming.ads

import app.franticg33k.patches.roaming.compat.roamingNonColorOsCompatPatch
import app.franticg33k.patches.roaming.shared.Constants.COMPATIBILITY_ROAMING
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private const val NULL_RETURN = "const/4 p0, 0x0\nreturn-object p0"

@Suppress("unused")
val removeRoamingAdsPatch = bytecodePatch(
    name = "Remove Ads",
    description = "Removes 0Roaming's first-party ads: skips the ad fetch in " +
        "RemoteConsole.loadAdvertisement, returns null from AdvertisementResponse.getAdvertisements, " +
        "and stubs MainLocationFragment.a2 so the main-screen banner renderer never shows the " +
        "local guide banner or any remote ad banner. Other screens remain functional. " +
        "Static and packaging verified on 16.1.3; patched methods runtime-checked via " +
        "on-device invocations on Samsung Android 16 and app launch verified; full UI flow " +
        "not yet exercised.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_ROAMING)
    dependsOn(roamingNonColorOsCompatPatch)

    execute {
        RemoteConsoleLoadAdvertisementFingerprint.method.addInstructions(0, NULL_RETURN)
        AdvertisementResponseGetAdvertisementsFingerprint.method.addInstructions(0, NULL_RETURN)

        // The banner view defaults to `gone` in view_main_fragment_content.xml, and a2 is the
        // only method that makes it visible (for either the local guide list or a remote list).
        // Returning immediately leaves it hidden without needing to touch its adapter or list.
        MainLocationBannerFingerprint.method.addInstructions(0, "return-void")
    }
}
