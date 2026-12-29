package app.franticg33k.patches.providepro.ads

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.franticg33k.patches.providepro.shared.DART_SNAPSHOT_ENTRY
import app.franticg33k.patches.providepro.shared.SnapshotEdit
import app.franticg33k.patches.providepro.shared.editDartSnapshot
import app.franticg33k.patches.providepro.shared.hexBytes
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Removes Provide Pro's full-screen ads at the central Dart show gate.
 *
 * Where the gate lives
 * --------------------
 * The app's ad layer is Flutter/Dart (`lib/arm64-v8a/libapp.so`); the native TopOn/Pangle/
 * Smaato/Tramini classes are only plugin bindings. The central ad-request/show function starts
 * at 0x276298 and has ten direct call sites (app-open, channel/content, rewarded-video and
 * helper/placement paths). Every placement request converges here before any ad SDK call; the
 * format is selected only after this gate, so app-open, interstitial, rewarded and the
 * config-driven native-format placement page all share it:
 *
 *     0x276418  bl    0x2b8930          ; fetch the entitlement/settings object
 *     0x27641c  ldur  w1, [x0, #39]     ; VIP flag (same +39 field UnlockPremiumPatch writes)
 *     0x276420  add   x1, x1, x28, lsl #32
 *     0x276424  tbnz  w1, #4, 0x27645c  ; bit 4 set == false -> build/show ad
 *     0x276428  ...                     ; VIP true path: complete callback(false), return null
 * ...
 *     0x27645c  ...                     ; ad-request/show path that builds the ad object
 *
 * Dart's tagged bool convention: true is `NULL+0x20` (bit 4 clear), false is `NULL+0x30` (bit 4
 * set). So a VIP user falls through 0x276424 to the skip path at 0x276428; a non-VIP user jumps
 * to 0x27645c and proceeds into the ad flow.
 *
 * The edit
 * --------
 * Rewrite the 4-byte `tbnz w1, #4, 0x27645c` at 0x276424 to `nop` (`1f 20 03 d5`). Execution
 * then always falls through into the existing skip path at 0x276428, which completes the ad
 * callback with `false` and returns null - exactly what the app already does for a VIP user.
 * The ad path at 0x27645c becomes unreachable from this gate, and because this is the single
 * central gate, all ten call sites (and every configured format dispatched from it) are
 * covered without touching the ad SDK classes.
 *
 * This intentionally does not depend on UnlockPremiumPatch: the gate is neutralised even if
 * only the ads patch is selected. It also does not touch the ad SDK's manifest/components, so
 * the rest of the app's plugin registration stays intact. No banner ad format exists in the
 * app's ad-format enum; the non-full-screen SDK bindings are mediation plugins, and static
 * xref analysis found no separate app-level ad display path outside this gate.
 *
 * Evidence and status
 * -------------------
 * static: the 12-byte anchor below was read out of the 1.4.1 arm64-v8a snapshot (sha256
 * 74d6d673e93bb9ed04cc3dd36cf77c47db8182997c36f5bb70b652d449123167); it matches exactly once in
 * the pristine `libapp.so`.
 *
 * packaging: proven with tools/patch.py - the merged APK gets the edited `libapp.so`, the split
 * set is re-signed and rebuilds cleanly.
 *
 * runtime: NOT exercised. No device or emulator was observed while writing this patch, so it is
 * statically and packaging-verified only. Confirm on-device that app-open, interstitial,
 * channel, rewarded and native-format placements no longer display an ad.
 */

private val AD_GATE_ANCHOR = hexBytes(
    "01 70 42 b8 21 80 1c 8b c1 01 20 37",
)
private val AD_GATE_FROM = hexBytes("c1 01 20 37") // tbnz w1, #4, 0x27645c
private val AD_GATE_TO = hexBytes("1f 20 03 d5") // nop

private val RECOVERY_HINT =
    "libapp.so is a Dart AOT snapshot and this anchor is pinned to Provide Pro 1.4.1 " +
        "(arm64-v8a, sha256 74d6d673e93bb9ed04cc3dd36cf77c47db8182997c36f5bb70b652d449123167). " +
        "An app update must fail here rather than edit something else: re-pull 1.4.1, or for a " +
        "new version disassemble lib/arm64-v8a/libapp.so (e.g. `aarch64-linux-gnu-objdump -D`), " +
        "re-locate the central ad gate (`ldur wN,[xM,#39]` followed by the bit-4 branch near the " +
        "old offset), and update the anchor and assertion here together. Do not guess an offset."

@Suppress("unused")
val removeProvideproAdsPatch = rawResourcePatch(
    name = "Remove Ads",
    description = "Blocks Provide Pro's ads by NOP'ing the central Dart ad show gate in " +
        "libapp.so (0x276424: tbnz w1,#4 -> nop), so every app-open, interstitial, channel, " +
        "rewarded and native-format placement takes the existing VIP/skip path at 0x276428 and " +
        "returns no ad. Pinned to 1.4.1 arm64-v8a by a unique 12-byte anchor, length-preserving, " +
        "and idempotent. Statically and packaging verified on 1.4.1; not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        val libFile = get(DART_SNAPSHOT_ENTRY, false)
        val edits = listOf(
            SnapshotEdit(
                label = "central full-screen ad show gate",
                anchor = AD_GATE_ANCHOR,
                editAt = 8,
                from = AD_GATE_FROM,
                to = AD_GATE_TO,
                meaning = "tbnz w1,#4 (VIP false -> show path) replaced with nop, always skipping",
            ),
        )
        editDartSnapshot(libFile, "Provide Pro", edits, RECOVERY_HINT)
    }
}
