package app.franticg33k.patches.roaming.ads

import app.morphe.patcher.Fingerprint

/*
 * 0Roaming 16.1.3 has no third-party ad SDK in its dex. The ads are first-party:
 *
 *  - `RemoteConsole.loadAdvertisement()` fetches the server ad payload;
 *  - `AdvertisementResponse.getAdvertisements()` exposes the parsed ad list to the location
 *    list screen, which skips its banner when the list is null or empty;
 *  - `MainLocationFragment.a2(List)` is the single renderer for the main-screen banner. Both
 *    the local user-guide banners built by `F1()` and the remote ad list reach it, and it is
 *    the only place that makes the banner view visible (the XML default is `gone`).
 *
 * All three classes and method names are non-obfuscated, so each fingerprint pins its defining
 * class and exact signature. Suppressing the banner renderer covers both local and remote ads;
 * the other two edits skip the network fetch and make any remaining consumer see no ads.
 */

object AdvertisementResponseGetAdvertisementsFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/model/AdvertisementResponse;",
    name = "getAdvertisements",
    returnType = "Ljava/util/List;",
    parameters = emptyList(),
)

object RemoteConsoleLoadAdvertisementFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/RemoteConsole;",
    name = "loadAdvertisement",
    returnType = "Lcom/redteamobile/masterbase/remote/model/AdvertisementResponse;",
    parameters = emptyList(),
)

object MainLocationBannerFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/roaming/fragments/MainLocationFragment;",
    name = "a2",
    returnType = "V",
    parameters = listOf("Ljava/util/List;"),
)
