package app.franticg33k.patches.providepro.premium

import app.franticg33k.patches.providepro.shared.Constants.COMPATIBILITY_PROVIDEPRO
import app.franticg33k.patches.providepro.shared.DART_SNAPSHOT_ENTRY
import app.franticg33k.patches.providepro.shared.SnapshotEdit
import app.franticg33k.patches.providepro.shared.editDartSnapshot
import app.franticg33k.patches.providepro.shared.hexBytes
import app.morphe.patcher.patch.rawResourcePatch

/*
 * Unlocks Provide Pro's VIP/lifetime tier at the single Dart AOT entitlement writer.
 *
 * The model
 * ---------
 * Provide Pro is a Flutter app: the premium state lives in Dart, compiled AOT into
 * `lib/arm64-v8a/libapp.so` (Dart snapshot, arm64-v8a, 1.4.1). The entitlement object carries:
 *
 *   field at +39 (0x27)   tagged Dart bool, VIP active:
 *                            true  = add xN, NULL, #0x20   (bit 4 clear)
 *                            false = add xN, NULL, #0x30   (bit 4 set)
 *   field at +43 (0x2b)   expiry, written with the pool constant loaded from [x27, #280]
 *                         (the lifetime / non-expiring sentinel used when no timestamp applies)
 *
 * The single writer of both fields is the function at 0x3ba738. Its normal control flow handles
 * several purchase states (a bool argument in w2, an expiry argument in x1/x3), and every path
 * can store either true or false into +39 and either the lifetime sentinel or a computed expiry
 * into +43. The six readers (paywall/menu gates) all load +39 and branch on bit 4, so pinning
 * the writer covers every VIP gate without touching readers.
 *
 * The edits (length-preserving, 16 bytes total)
 * ---------------------------------------------
 * 1. CI/default entitlement construction, 0x36a430..0x36a443:
 *
 *        0x36a430  mov   x1, x0
 *        0x36a434  add   x0, x22, #0x30     ; false  ->  add x0, x22, #0x20  ; true
 *        0x36a438  stur  x1, [x29, #-8]
 *        0x36a43c  stur  w0, [x1, #39]      ; store VIP flag
 *        0x36a440  ldr   x0, [x27, #280]    ; lifetime sentinel
 *        0x36a444  stur  w0, [x1, #43]
 *
 *    This is the initial entitlement state built before the writer runs ("CI" in Dart's AOT
 *    snapshot, the cache/initializer path). Rewriting the `#0x30` literal to `#0x20` makes the
 *    freshly built state VIP=true instead of VIP=false, so no startup path can begin on the
 *    paywall even if the writer is not reached.
 *
 * 2. Writer success block, 0x3ba760..0x3ba76f:
 *
 *        0x3ba760  cmn   x1, #1
 *        0x3ba764  b.ne  0x3ba784            ; ---- NOP
 *        0x3ba768  tbnz  w2, #4, 0x3ba77c    ; ---- NOP
 *        0x3ba76c  add   x3, x22, #0x20      ; true
 *        0x3ba770  stur  w3, [x0, #39]       ; store VIP flag = true
 *        0x3ba774  ldr   x2, [x27, #280]     ; lifetime sentinel
 *        0x3ba778  b     0x3ba7c4
 *
 *    NOP'ing both branches forces execution of the existing true path at 0x3ba76c - the exact
 *    value a real lifetime purchase uses, not a fabricated one. The branch targets (0x3ba77c's
 *    "true" literal and 0x3ba784) become unreachable.
 *
 * 3. Writer expiry block, 0x3ba7c4..0x3ba7d3:
 *
 *        0x3ba7c4  cmn   x1, #1
 *        0x3ba7c8  b.ne  0x3ba7d8            ; ---- NOP
 *        0x3ba7cc  stur  w2, [x0, #43]       ; store lifetime expiry
 *        0x3ba7d0  mov   x1, x0
 *        0x3ba7d4  b     0x3ba80c
 *
 *    NOP'ing the expiry guard makes the writer always take the "no expiry" path, storing the
 *    same pool constant that the CI initializer stores. Together the three edits pin VIP=true and
 *    expiry=lifetime at both creation and the single writer.
 *
 * Deliberately not done
 * ---------------------
 *  - Patching the six entitlement readers. One writer + initializer is smaller and survives new
 *    gates added on the Dart side.
 *  - Faking a Play Billing purchase or injecting SharedPreferences state. The VIP state is
 *    rebuilt from Dart on launch; a real acknowledged purchase is not needed to flip this field.
 *  - Touching PairIP here. See RemoveLicenseCheckPatch + manifest/RemoveLicenseActivityPatch,
 *    which ship as companion patches for the re-signed APK.
 *
 * Evidence and status
 * -------------------
 * static: the anchors below were read out of the 1.4.1 arm64-v8a snapshot (sha256
 * 74d6d673e93bb9ed04cc3dd36cf77c47db8182997c36f5bb70b652d449123167); each matches exactly once
 * in the pristine `libapp.so`, and the patched post-images do not occur anywhere in it.
 *
 * packaging: proven with tools/patch.py - the merged APK gets the edited `libapp.so`, the split
 * set is re-signed and rebuilds cleanly.
 *
 * runtime: NOT exercised. No device or emulator was observed while writing this patch, so it is
 * statically and packaging-verified only. Confirm on-device that the paywall is gone and VIP/
 * lifetime features are unlocked.
 */

private val CI_INIT_ANCHOR = hexBytes(
    "e1 03 00 aa c0 c2 00 91 a1 83 1f f8 20 70 02 b8 60 8f 40 f9",
)
private val CI_INIT_FROM = hexBytes("c0 c2 00 91") // add x0, x22, #0x30  (false)
private val CI_INIT_TO = hexBytes("c0 82 00 91") // add x0, x22, #0x20  (true)

private val WRITER_SUCCESS_ANCHOR = hexBytes(
    "3f 04 00 b1 01 01 00 54 a2 00 20 37 c3 82 00 91",
)
private val WRITER_SUCCESS_FROM = hexBytes("01 01 00 54 a2 00 20 37") // b.ne ; tbnz
private val WRITER_SUCCESS_TO = hexBytes("1f 20 03 d5 1f 20 03 d5") // nop ; nop

private val WRITER_EXPIRY_ANCHOR = hexBytes(
    "3f 04 00 b1 81 00 00 54 02 b0 02 b8 e1 03 00 aa",
)
private val WRITER_EXPIRY_FROM = hexBytes("81 00 00 54") // b.ne
private val WRITER_EXPIRY_TO = hexBytes("1f 20 03 d5") // nop

private val RECOVERY_HINT =
    "libapp.so is a Dart AOT snapshot and every anchor in this patch is pinned to Provide Pro " +
        "1.4.1 (arm64-v8a, sha256 74d6d673e93bb9ed04cc3dd36cf77c47db8182997c36f5bb70b652d449123167). " +
        "An app update must fail here rather than edit something else: re-pull 1.4.1, or for a " +
        "new version disassemble lib/arm64-v8a/libapp.so (e.g. `aarch64-linux-gnu-objdump -D`), " +
        "re-locate the entitlement field +39/+43 writes around the old offsets, and update the " +
        "anchors and assertions here together. Do not guess an offset."

@Suppress("unused")
val unlockProvideproPremiumPatch = rawResourcePatch(
    name = "Unlock Premium / Lifetime",
    description = "Unlocks Provide Pro's VIP/lifetime tier in the Dart AOT snapshot (libapp.so): " +
        "forces the entitlement initializer to build VIP=true, NOPs both guards of the single " +
        "entitlement writer so it always stores VIP=true on field +39, and NOPs its expiry guard " +
        "so field +43 gets the lifetime sentinel. Pinned to 1.4.1 arm64-v8a by unique byte " +
        "anchors, length-preserving, and idempotent. Statically and packaging verified on 1.4.1; " +
        "not yet exercised on a device.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_PROVIDEPRO)

    execute {
        val libFile = get(DART_SNAPSHOT_ENTRY, false)
        val edits = listOf(
            SnapshotEdit(
                label = "entitlement initializer (CI/default VIP)",
                anchor = CI_INIT_ANCHOR,
                editAt = 4,
                from = CI_INIT_FROM,
                to = CI_INIT_TO,
                meaning = "default VIP false (NULL+0x30) -> VIP true (NULL+0x20)",
            ),
            SnapshotEdit(
                label = "entitlement writer (success path)",
                anchor = WRITER_SUCCESS_ANCHOR,
                editAt = 4,
                from = WRITER_SUCCESS_FROM,
                to = WRITER_SUCCESS_TO,
                meaning = "force the existing VIP=true store at +39 and lifetime sentinel at +43",
            ),
            SnapshotEdit(
                label = "entitlement writer (expiry path)",
                anchor = WRITER_EXPIRY_ANCHOR,
                editAt = 4,
                from = WRITER_EXPIRY_FROM,
                to = WRITER_EXPIRY_TO,
                meaning = "always take the no-expiry / lifetime store into +43",
            ),
        )
        editDartSnapshot(libFile, "Provide Pro", edits, RECOVERY_HINT)
    }
}
