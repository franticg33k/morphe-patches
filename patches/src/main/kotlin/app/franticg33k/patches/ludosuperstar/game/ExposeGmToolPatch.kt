package app.franticg33k.patches.ludosuperstar.game

import app.franticg33k.patches.ludosuperstar.shared.Constants.COMPATIBILITY_LUDOSUPERSTAR
import app.franticg33k.patches.ludosuperstar.shared.JsEdit
import app.franticg33k.patches.ludosuperstar.shared.LUDO_MAIN_JS
import app.franticg33k.patches.ludosuperstar.shared.editJsResource
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Exposes Ludo World's built-in GM/debug tool in offline and computer games.
 *
 * Ludo World has no client-side "premium/lifetime" entitlement in its readable JS; the generic
 * scaffold name "Unlock Premium / Lifetime" was not accurate, so this patch is named for what
 * the hidden feature actually is.
 *
 * `GamePanel.initGMSwitch` (`main-186`, lines 127-133 in the readable module) reads the server
 * common-data table `NewGMToolController`, checks isOpen/showVersion/GMUins against the local
 * player uin, and then calls:
 *
 *     this.changeGMToolStatus(r && c && o);
 *
 * When true, `changeGMToolStatus` loads/activates `prefabs/GMToolSwitch`. That prefab's toggle
 * activates `top/GMTool`, the in-game debug panel implemented by `GMTool` (`main-176`):
 *
 *   - SetGMDiceCount writes `GameInfoModel.GMDiceCount` (1-6 presets or a custom value), which
 *     the offline/computer game controller uses when rolling local dice;
 *   - onAddBtnClicked writes `PlayerInfoModel.playerInfoItemList[seat].setItemIdPropsCount(...)`
 *     and sends `MessageIDS.MsgID_InitSelfProps` to update local prop counts in offline games.
 *
 * This patch only replaces the gate with `this.changeGMToolStatus(!0);`. The GM panel itself
 * is the game's own code; it is not added by this patch.
 *
 * Scope and limits:
 *   - The panel is an existing offline/computer-game debug feature. In online matches,
 *     `OnlineCtrl.onCastResult` uses the dice returned by the server and the server owns
 *     currency, inventory, rewards and match results. Forcing this gate does not create coins,
 *     gems or online props, bypass purchase validation, or change server-side game state.
 *   - The panel is opened from the game panel during a match; it does not unlock a store item
 *     or subscription.
 *
 * Evidence and status
 * -------------------
 * static: the gate line occurs exactly once in the 2.1.10 `assets/assets/main/index.js`; the
 * surrounding GamePanel/GMTool modules were read directly from the APK's readable JS bundle.
 *
 * packaging: applied through the real Morphe patcher; the output index.js reads back changed.
 *
 * runtime: NOT exercised. No device or emulator was available, so offline dice/prop behavior
 * and any online anti-cheat reaction are statically and packaging-verified only.
 */

private val GM_EDITS = listOf(
    JsEdit(
        label = "GamePanel.initGMSwitch GM gate",
        from = "this.changeGMToolStatus(r && c && o);",
        to = "this.changeGMToolStatus(!0);",
    ),
)

@Suppress("unused")
val exposeLudosuperstarGmToolPatch = rawResourcePatch(
    name = "Expose GM Tool",
    description = "Forces Ludo World's GamePanel GM gate open so the game's built-in GM/debug " +
        "panel is available during a match. The panel sets local dice values and adds local " +
        "prop counts for offline/computer games. Online matches use server-returned dice and " +
        "server-owned rewards/inventory, so this does not grant online currency, gems or " +
        "purchases. Static and packaging verified on 2.1.10; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_LUDOSUPERSTAR)

    execute {
        editJsResource(
            resourceContext = this,
            path = LUDO_MAIN_JS,
            edits = GM_EDITS,
            patchName = "Expose GM Tool",
        )
    }
}
