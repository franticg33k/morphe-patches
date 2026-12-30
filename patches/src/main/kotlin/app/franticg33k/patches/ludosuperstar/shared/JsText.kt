package app.franticg33k.patches.ludosuperstar.shared

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.ResourcePatchContext
import java.util.logging.Logger

/*
 * Ludo World is a Cocos Creator 2.x game. Its gameplay, ad gate and analytics glue are readable
 * JavaScript bundles under assets/, not dex bytecode:
 *
 *   assets/assets/main/index.js      - bundled game modules (AdsAppCtrl, AdsCtrl, ITopManager,
 *                                      FirebaseEventTrack, MSDKEventTrack, SNSReport, GamePanel)
 *   assets/src/assets/Script/TSDK/tsdk.js - Tencent TSDK core/adapter (notifySNSReport, badjs)
 *
 * Unlike Hermes bytecode there is no fixed layout or checksum, so a plain UTF-8 text replacement
 * is safe as long as every anchor is proven unique before writing. Each edit carries:
 *
 *   - `from`: the exact pristine text, asserted to occur once;
 *   - `to`: the exact replacement, asserted to occur once in an already-patched file.
 *
 * The patched output is checked first so the patch is idempotent when a second patcher run is
 * made against an APK that already contains the edit. A missing, duplicated or drifted anchor
 * throws PatchException instead of touching a different function.
 */

internal const val LUDO_MAIN_JS = "assets/assets/main/index.js"
internal const val LUDO_TSDK_JS = "assets/src/assets/Script/TSDK/tsdk.js"

internal class JsEdit(
    val label: String,
    val from: String,
    val to: String,
) {
    init {
        require(from.isNotEmpty()) { "$label: empty pristine anchor" }
        require(to.isNotEmpty()) { "$label: empty replacement" }
        require(from != to) { "$label: replacement is identical to the pristine anchor" }
    }
}

internal fun editJsResource(
    resourceContext: ResourcePatchContext,
    path: String,
    edits: List<JsEdit>,
    patchName: String,
) {
    val file = resourceContext.get(path, false)
    if (!file.isFile) {
        throw PatchException(
            "Ludo World: $patchName could not find $path in the APK. " +
                "This patch is pinned to 2.1.10; re-extract the APK and re-pin the anchors.",
        )
    }

    val pristineText = file.readText(Charsets.UTF_8)
    var text = pristineText
    var written = 0
    var already = 0

    for (edit in edits) {
        val patchedMatches = countOccurrences(text, edit.to)
        val pristineMatches = countOccurrences(text, edit.from)

        if (patchedMatches == 1) {
            // Either a full replacement or a prefix-anchored insertion. In the latter case the
            // pristine header is still present inside the patched text, which is expected.
            if (pristineMatches > 1) {
                throw PatchException(
                    "Ludo World: $patchName anchor '${edit.label}' is ambiguous in $path: " +
                        "${edit.to.length}-character replacement matched once but its pristine " +
                        "form matched $pristineMatches times. Refusing to edit.",
                )
            }
            already++
            report("Ludo World: ${edit.label} is already patched in $path; leaving it alone.")
            continue
        }

        if (pristineMatches != 1 || patchedMatches != 0) {
            throw PatchException(
                "Ludo World: $patchName could not uniquely locate '${edit.label}' in $path. " +
                    "Expected its pristine anchor exactly once, found $pristineMatches " +
                    "pristine and $patchedMatches already-patched matches. The bundle is " +
                    "pinned to version 2.1.10; an app update must fail here rather than edit " +
                    "something else. Re-extract, re-read the JS module named in the label, " +
                    "and update the anchor plus replacement in the patch source.",
            )
        }

        text = text.replaceFirst(edit.from, edit.to)
        written++
        report("Ludo World: patched ${edit.label} in $path.")
    }

    when {
        written > 0 -> {
            file.writeText(text, Charsets.UTF_8)
            report(
                "Ludo World: $patchName wrote $written edit(s) into $path " +
                    "(${text.length - pristineText.length} chars; $already already present).",
            )
        }

        else -> report(
            "Ludo World: $patchName found all ${edits.size} edit(s) already present in $path; " +
                "file was not rewritten.",
        )
    }
}

private fun countOccurrences(haystack: String, needle: String): Int {
    var count = 0
    var index = haystack.indexOf(needle)
    while (index >= 0) {
        count++
        index = haystack.indexOf(needle, index + needle.length.coerceAtLeast(1))
    }
    return count
}

internal fun report(message: String) {
    logger.info(message)
    println(message)
}

private val logger: Logger = Logger.getLogger("LudoWorldPatches")
