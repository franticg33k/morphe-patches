package app.franticg33k.patches.marriage.economy

import app.franticg33k.patches.marriage.bundle.HERMES_BUNDLE_ENTRY
import app.franticg33k.patches.marriage.bundle.Site
import app.franticg33k.patches.marriage.bundle.editHermesBundle
import app.franticg33k.patches.marriage.shared.Constants.COMPATIBILITY_MARRIAGE
import app.morphe.patcher.patch.rawResourcePatch

/*
 * "Watch ad" that pays even when no ad was ever shown.
 *
 * ---------------------------------------------------------------------------------------------
 * What the app does (Marriage 2.8.58, HBC v96)
 * ---------------------------------------------------------------------------------------------
 * Rewarded ads run through one listener, Function #17812, attached to the AdMob rewarded ad in
 * `triggerRewardedAdFlow` (Function #17813). The listener switches on the event type, and the
 * reward is granted in exactly one branch:
 *
 *     RewardedAdEventType.EARNED_REWARD ->  rewardUser(payload)        ; closure slot 12
 *     AdEventType.ERROR                 ->  if (isShowing.current) return
 *                                           modal.hide()
 *                                           topMessage.show({ title: 'Ad Error', ... })
 *
 * `rewardUser` (Function #17817) is an async POST and **never looks at the ad**:
 *
 *     encodeCipher(Constants.Ciphers.AD_KEY)
 *       -> POST a/redeemAdReward { key, value, currency }
 *       -> show the returned coins/diamonds
 *       -> app.sync()
 *
 * So the ad impression is only a UI gate. When AdMob has no fill - the common case on a device
 * with no ad inventory - the ERROR branch fires, the user gets an ad error message
 * ("No Ads Available" / "Ad Error"), and nothing is redeemed.
 *
 * ---------------------------------------------------------------------------------------------
 * The edit
 * ---------------------------------------------------------------------------------------------
 * The ERROR branch hides the loading modal at 0x50d5e5, then builds the error message. Replacing
 * that load with a jump into the EARNED_REWARD body makes a failed load take the reward path:
 *
 *     0x50d5e5  51 03 03 04     Call1 r3, r3, r4                ; modal.hide()
 *     0x50d5e9  2e 04 01 03     LoadFromEnvironment r4, r1, 3   ; -> error message
 *     0x50d5ed  36 03 04 0b df  GetByIdShort r3, r4, 'show'
 *
 *     0x50d5e9  8e e0 00 00     Jmp -0x20 (-> 0xcd) ; Unreachable ; Unreachable
 *
 * 0xcd (file offset 0x50d5cb) is the EARNED_REWARD body itself (`GetEnvironment r1,1 ;
 * LoadFromEnvironment r1,r1,12 ; Call2 r1,r1,r0,r5`), a valid branch target because it is
 * already a switch case label. The argument it receives is the environment object instead of
 * the ad payload, which is harmless: `rewardUser`'s generator contains no `LoadParam`, so the
 * parameter is never read - the currency comes from the closure, not the call.
 *
 * The two spare bytes are `Unreachable` (0x00), so the branch is 4 bytes in, 4 bytes out and
 * every later instruction in the listener keeps its address.
 *
 * Only the load-failure path is touched. An ad that does load and is dismissed early still pays
 * nothing, because that path never enters this branch.
 *
 * ---------------------------------------------------------------------------------------------
 * What this does and does not prove
 * ---------------------------------------------------------------------------------------------
 * Verified on a device (2.8.45): pressing a "Watch ad" button with no ad available pays out for
 * both coins and gems. That is also the evidence that `a/redeemAdReward` does not require an
 * impression token or a per-account proof - the server accepts the request on its own.
 *
 * The 2.8.58 site was re-pinned from a static disassembly of the new bundle (hermes-dec) and
 * packaging-verified through the real patcher; the new build has NOT been run on a device here.
 * If a future build adds server-side verification, this patch will still redeem but the server
 * will answer with its own error, and the app will show "No reward received from server".
 */

private val AD_ERROR_REWARD = Site(
    name = "rewarded-ad ERROR branch calls rewardUser",
    // 0x50d5e5..0x50d5f1: Call1 r3,r3,r4 ; LoadFromEnvironment r4,r1,3 ; GetByIdShort r3,r4,'show'
    signature = "510303042e0401033603040bdf",
    editOffset = 4,
    expected = "2e040103", // LoadFromEnvironment r4, r1, 3
    replacement = "8ee00000", // Jmp -0x20 (-> 0xcd) ; Unreachable ; Unreachable
)

@Suppress("unused")
val rewardOnAdFailurePatch = rawResourcePatch(
    name = "Reward when the ad fails to load",
    description = "The reward for a rewarded ad is granted by one branch of the ad listener, " +
        "and the redemption call it makes (a/redeemAdReward) never checks that an ad was " +
        "actually shown. This routes the ad-load-failure branch into that same reward call, so " +
        "pressing \"Watch ad\" with no ad available pays out instead of showing \"Ad Error\".",
    default = true,
) {
    compatibleWith(COMPATIBILITY_MARRIAGE)

    execute {
        editHermesBundle(get(HERMES_BUNDLE_ENTRY), listOf(AD_ERROR_REWARD))
    }
}
