package app.franticg33k.patches.ludosuperstar.game

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.JsEdit
import app.franticg33k.patches.ludosuperstar.shared.LUDO_MAIN_JS
import app.franticg33k.patches.ludosuperstar.shared.editJsResource
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Bypasses Ludo World's forced Google Play update dialog on the verified 2.1.10 Cocos bundle.
 *
 * UpgradeCfgModel.checkVersion sends forced configuration updates to the shared `h` dialog with
 * its second argument set to true. That dialog offers only "Upgrade" and "Exit Game"; both
 * callbacks exit the process. Optional promotion updates use the same helper with false and
 * retain the normal "Not Now" choice.
 *
 * The guard therefore suppresses only the forced-dialog presentation. All remote version
 * comparisons, UpgradeCfg loading, notification values, Google Play launch helpers and optional
 * update calls remain intact. The pristine anchor includes the following declaration so it cannot
 * match one of the other similarly named local dialog helpers in the bundle.
 *
 * Evidence and status
 * -------------------
 * static: the exact helper prefix and forced call sites were read in 2.1.10's
 * assets/assets/main/index.js. The helper prefix occurs exactly once.
 *
 * packaging: applied through the pinned Morphe patcher to the original 2.1.10 base APK. The
 * output entry reads back with the guard exactly once, every update call remains intact, and a
 * second run leaves index.js byte-identical. A fixture with a drifted helper prefix failed loudly
 * with PatchException and no partial popup edit. ZIP CRC, zipalign and signature checks passed.
 *
 * runtime: NOT exercised. No device or emulator was available for the forced-update A/B test.
 */
private val FORCE_UPDATE_POPUP_EDITS = listOf(
    JsEdit(
        label = "UpgradeCfgModel forced dialog guard",
        from = "h = function(e, t) {\nvar a = {",
        to = "h = function(e, t) {\nif (t) return;\nvar a = {",
    ),
)

@Suppress("unused")
val bypassLudosuperstarForceUpdatePopupPatch = rawResourcePatch(
    name = "Bypass Forced Update Popup",
    description = "Skips only Ludo World 2.1.10's forced Google Play dialog with Upgrade and " +
        "Exit Game buttons. Keeps remote version checks, optional update prompts and ad-free " +
        "reward callbacks unchanged. Static and packaging verified on 2.1.10; not yet exercised " +
        "on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        editJsResource(
            resourceContext = this,
            path = LUDO_MAIN_JS,
            edits = FORCE_UPDATE_POPUP_EDITS,
            patchName = "Bypass Forced Update Popup",
        )
    }
}
