package app.franticg33k.patches.daraz.shared

import app.morphe.patcher.patch.Compatibility

internal object Constants {
    // Daraz compatibility is package-name-only on purpose (AGENTS.md rule 14): the ad stacks
    // below are first-party Lazada/Mars code that has been stable across 9.x, and a version
    // pin would stop the patches being offered for builds they would still work on. The
    // locators (Fingerprints.kt) decide per bundle.
    val COMPATIBILITY_DARAZ = Compatibility(
        name = "Daraz",
        packageName = "com.daraz.android",
        appIconColor = 0xF57224,
    )
}