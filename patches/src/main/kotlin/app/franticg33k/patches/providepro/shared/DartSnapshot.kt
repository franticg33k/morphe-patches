package app.franticg33k.patches.providepro.shared

import app.morphe.patcher.patch.PatchException
import java.io.File
import java.util.logging.Logger

/*
 * A length-preserving editor for Provide Pro's Dart AOT snapshot (`libapp.so`).
 *
 * The app's business logic (premium entitlement, ad gate) is Flutter/Dart compiled AOT into
 * `lib/arm64-v8a/libapp.so`; the dex layer has no VIP or ad model to fingerprint. Native edits
 * therefore anchor on exact instruction bytes from the 1.4.1 arm64 snapshot and must satisfy:
 *
 *  1. every edit is the same number of bytes in and out - the snapshot has no relocator, so a
 *     4-byte instruction may only be replaced by another 4-byte instruction;
 *  2. every anchor is searched by bytes, never by a bare file offset, and must match exactly
 *     once; zero matches (a new build) and two matches (an ambiguous build) both throw;
 *  3. the bytes at the edit offset are asserted before writing;
 *  4. a site whose pre-image is gone but whose post-image (`patchedAnchor`) is present exactly
 *     once is reported as already patched, not failed - the manager may re-apply patches over
 *     an already-patched APK.
 *
 * Every failure is a [PatchException] carrying the observed bytes and a recovery instruction.
 * The snapshot is pinned to 1.4.1 (arm64-v8a, sha256
 * 74d6d673e93bb9ed04cc3dd36cf77c47db8182997c36f5bb70b652d449123167), so an app update fails
 * loudly here rather than editing an unrelated instruction.
 */

/** Archive path of the arm64 Dart AOT snapshot inside the merged APK. */
internal const val DART_SNAPSHOT_ENTRY = "lib/arm64-v8a/libapp.so"

private val logger = Logger.getLogger("morphe.providepro.snapshot")

/** One length-preserving native edit, plus the anchor that proves we found the intended site. */
internal class SnapshotEdit(
    val label: String,
    val anchor: ByteArray,
    val editAt: Int,
    val from: ByteArray,
    val to: ByteArray,
    val meaning: String,
) {
    init {
        require(from.isNotEmpty()) { "$label: edit must not be empty" }
        require(from.size == to.size) { "$label: length-preserving edits only" }
        require(editAt >= 0 && editAt + from.size <= anchor.size) {
            "$label: edit range escapes its anchor"
        }
        require(anchor.copyOfRange(editAt, editAt + from.size).contentEquals(from)) {
            "$label: `from` does not match the anchor it sits in"
        }
    }

    /** The anchor as it reads after this edit - i.e. our own output. */
    val patchedAnchor: ByteArray = anchor.copyOf().also { to.copyInto(it, editAt) }
}

/**
 * Applies [edits] to the Dart snapshot [file].
 *
 * @param patchLabel prefix for every log line and error (`Provide Pro`).
 * @param recoverHint patch-specific guidance appended to anchor-drift errors.
 */
internal fun editDartSnapshot(
    file: File,
    patchLabel: String,
    edits: List<SnapshotEdit>,
    recoverHint: String,
) {
    if (!file.isFile) {
        throw PatchException(
            "$patchLabel: $DART_SNAPSHOT_ENTRY is missing (looked for ${file.absolutePath}). " +
                "This patch only applies to the arm64-v8a APK, and the native split must still " +
                "carry the Flutter AOT snapshot.",
        )
    }

    val bytes = file.readBytes()
    var written = 0
    for (edit in edits) {
        val pristine = findAllIndices(bytes, edit.anchor)
        if (pristine.size == 1) {
            val at = pristine.single()
            assertBytes(bytes, at + edit.editAt, edit.from, edit.label, patchLabel)
            edit.to.copyInto(bytes, at + edit.editAt)
            written++
            report(
                "$patchLabel: ${edit.label} patched at 0x${(at + edit.editAt).toString(16)} " +
                    "(${edit.meaning}).",
            )
            continue
        }

        val already = findAllIndices(bytes, edit.patchedAnchor)
        if (pristine.isEmpty() && already.size == 1) {
            report(
                "$patchLabel: ${edit.label} at 0x${already.single().toString(16)} is already " +
                    "patched (${edit.meaning}); leaving it alone.",
            )
            continue
        }

        val first = pristine.firstOrNull()
        throw PatchException(
            "$patchLabel: could not locate ${edit.label} in $DART_SNAPSHOT_ENTRY. Expected its " +
                "${edit.anchor.size}-byte anchor exactly once, found ${pristine.size} unpatched " +
                "and ${already.size} already-patched matches. " +
                "Observed bytes at the first unpatched candidate " +
                "(${first?.let { "0x${it.toString(16)}" } ?: "none"}): " +
                "${first?.let { hexAt(bytes, it + edit.editAt, edit.from.size) } ?: "n/a"}; " +
                "expected ${hex(edit.from)}. " +
                "$recoverHint",
        )
    }

    when {
        written == edits.size -> {
            file.writeBytes(bytes)
            report(
                "$patchLabel: wrote ${edits.size} edit(s) into $DART_SNAPSHOT_ENTRY. " +
                    "Static and packaging verified; not yet exercised on a device.",
            )
        }

        written == 0 -> report(
            "$patchLabel: all ${edits.size} native edit(s) are already present; " +
                "$DART_SNAPSHOT_ENTRY was not rewritten.",
        )

        else -> {
            file.writeBytes(bytes)
            report(
                "$patchLabel: wrote $written of ${edits.size} edit(s) into " +
                    "$DART_SNAPSHOT_ENTRY (the rest were already patched).",
            )
        }
    }
}

/** A patch's own output is dropped by the desktop CLI unless printed, and by the UI unless logged. */
private fun report(message: String) {
    logger.info(message)
    println(message)
}

private fun assertBytes(
    bytes: ByteArray,
    at: Int,
    expected: ByteArray,
    label: String,
    patchLabel: String,
) {
    if (at < 0 || at + expected.size > bytes.size) {
        throw PatchException(
            "$patchLabel: $label edit range 0x${at.toString(16)}.." +
                "0x${(at + expected.size).toString(16)} is outside $DART_SNAPSHOT_ENTRY " +
                "(${bytes.size} bytes).",
        )
    }
    val actual = bytes.copyOfRange(at, at + expected.size)
    if (!actual.contentEquals(expected)) {
        throw PatchException(
            "$patchLabel: $label mismatch at 0x${at.toString(16)}: expected " +
                "${hex(expected)}, got ${hex(actual)}. Do not re-run against an edited file; " +
                "re-pull the APK and start from the pristine snapshot.",
        )
    }
}

/** Every start index of [pattern] in this array. Overlapping matches included; callers count them. */
private fun findAllIndices(haystack: ByteArray, pattern: ByteArray): List<Int> {
    val hits = mutableListOf<Int>()
    if (pattern.isEmpty() || pattern.size > haystack.size) return hits
    for (start in 0..haystack.size - pattern.size) {
        var matched = true
        for (i in pattern.indices) {
            if (haystack[start + i] != pattern[i]) {
                matched = false
                break
            }
        }
        if (matched) hits.add(start)
    }
    return hits
}

/** Parses a whitespace-tolerant hex string, e.g. `"c0 c2 00 91"`. */
internal fun hexBytes(text: String): ByteArray {
    val compact = text.filterNot { it.isWhitespace() }
    require(compact.length % 2 == 0) { "hex string of odd length: $text" }
    return ByteArray(compact.length / 2) { index ->
        compact.substring(index * 2, index * 2 + 2).toInt(16).toByte()
    }
}

private fun hexAt(bytes: ByteArray, at: Int, size: Int): String {
    if (at < 0 || at >= bytes.size) return "n/a"
    return hex(bytes.copyOfRange(at, minOf(at + size, bytes.size)))
}

private fun hex(bytes: ByteArray): String = bytes.joinToString(" ") { "%02x".format(it) }
