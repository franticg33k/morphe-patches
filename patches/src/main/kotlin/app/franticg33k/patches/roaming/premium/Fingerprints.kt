package app.franticg33k.patches.roaming.premium

import app.morphe.patcher.Fingerprint

/*
 * 0Roaming keeps remaining data and order expiry client-side in `OrderController`:
 *
 *  - `getRemainDataFromCos(OrderModel)` returns remaining data in MB (`-1` when unknown); this
 *    is the value `getRemainDataWithCheckOver` and the UI's data card read.
 *  - `checkTimeExpired(OrderModel, long, boolean)` flips PURCHASED/ACTIVATED orders to
 *    OBSOLETE/EXPIRED and queues an expiry task once the order end time has passed.
 *  - `TaskProcessor.processExpired*` drain those queued expiry tasks (including ones enqueued
 *    from server `overData`/expiry responses) and call the remote expire endpoints.
 *
 * All four classes and method names are readable and pinned by defining class and signature.
 * The patch only changes these client-side checks; carrier/server-side quota, provisioning and
 * account expiry are outside the APK and remain authoritative.
 */

object OrderControllerGetRemainDataFromCosFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/controller/OrderController;",
    name = "getRemainDataFromCos",
    returnType = "F",
    parameters = listOf("Lcom/redteamobile/masterbase/remote/model/OrderModel;"),
)

object OrderControllerCheckTimeExpiredFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/controller/OrderController;",
    name = "checkTimeExpired",
    returnType = "V",
    parameters = listOf("Lcom/redteamobile/masterbase/remote/model/OrderModel;", "J", "Z"),
)

object TaskProcessorProcessExpiredForDataTasksFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/TaskProcessor;",
    name = "processExpiredForDataTasks",
    returnType = "V",
    parameters = emptyList(),
)

object TaskProcessorProcessExpiredFreeTasksFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/TaskProcessor;",
    name = "processExpiredFreeTasks",
    returnType = "V",
    parameters = emptyList(),
)

object TaskProcessorProcessExpiredTasksFingerprint : Fingerprint(
    definingClass = "Lcom/redteamobile/masterbase/core/TaskProcessor;",
    name = "processExpiredTasks",
    returnType = "V",
    parameters = emptyList(),
)
