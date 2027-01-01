package app.franticg33k.patches.roaming.analytics

import app.morphe.patcher.Fingerprint

/*
 * 0Roaming's first-party analytics/telemetry stack:
 *
 *  - `AnalyticsController` owns the three upload wrappers (buried-point events, stat-source
 *    events and usage/order analytics).
 *  - `RemoteConsole` owns the four HTTP endpoints those wrappers reach (`uploadBuriedPoint`,
 *    `uploadStatSource`, `uploadStatus`, `uploadUsage`).
 *  - `o7.a` (AnalyticsUtils) is the local queue. `q(LinkedHashMap, String, boolean)` is the
 *    single collector used by every event method (`p`, `i`, `l`, `m`, `s`, `t`, `u`, `w`): it
 *    builds an `EventDataModel`, caches it in `redtea_upload_ha_data` and schedules an upload.
 *    `x(Context)` schedules the periodic usage upload runnable from MainActivity and the plan
 *    receivers. Stubbing both stops local collection/scheduling before any upload wrapper runs.
 *
 * The normal API metadata helper `StatisticsUtil.appendStatisticsParams` is deliberately left
 * untouched because `RemoteConsole.getBaseJson` uses it for ordinary non-analytics requests.
 * Each class and method name is readable and pinned to its exact defining class and signature.
 */

object AnalyticsControllerUploadBuriedPointDataFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/controller/AnalyticsController;",
    name = "uploadBuriedPointData",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;"),
)

object AnalyticsControllerUploadStatSourceFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/controller/AnalyticsController;",
    name = "uploadStatSource",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;"),
)

object AnalyticsControllerUploadUsageFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/controller/AnalyticsController;",
    name = "uploadUsage",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;"),
)

object RemoteConsoleUploadBuriedPointFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/RemoteConsole;",
    name = "uploadBuriedPoint",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;"),
)

object RemoteConsoleUploadStatSourceFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/RemoteConsole;",
    name = "uploadStatSource",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;", "Ljava/lang/String;"),
)

object RemoteConsoleUploadStatusFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/RemoteConsole;",
    name = "uploadStatus",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/ArrayList;"),
)

object RemoteConsoleUploadUsageFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/remote/RemoteConsole;",
    name = "uploadUsage",
    returnType = "Lcom/redteamobile/masterbase/remote/model/BaseResponse;",
    parameters = listOf("Ljava/util/List;"),
)

object AnalyticsUtilsQueueFingerprint : Fingerprint(
    definingClass = "Lo7/a;",
    name = "q",
    returnType = "V",
    parameters = listOf("Ljava/util/LinkedHashMap;", "Ljava/lang/String;", "Z"),
)

object AnalyticsUtilsScheduleFingerprint : Fingerprint(
    definingClass = "Lo7/a;",
    name = "x",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)
