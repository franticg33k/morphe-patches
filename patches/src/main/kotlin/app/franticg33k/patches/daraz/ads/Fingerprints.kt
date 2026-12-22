package app.franticg33k.patches.daraz.ads

import app.morphe.patcher.Fingerprint

/*
 * Daraz 9.42.3 (com.daraz.android) carries no third-party ad network in the dex at all - no
 * AdMob, AppLovin, IronSource, Unity, MoPub, InMobi, Vungle or Pangle classes. Every visible ad
 * is first-party, served through the Lazada/Mars stack:
 *
 *  1. Splash ads - `com.lazada.splash.*` + `com.lazada.android.splash.*`. EnterActivity boots
 *     through `com.lazada.app_init.enter.b` into `com.lazada.splash.i` ("Mars-Boot"), which
 *     decides via `MaterialVO.isAd()` / `MarsSplashItem.isAd` and then calls
 *     `SplashPresenterImpl.onCreateSplashUI`. Both the ad branch and the brand branch funnel
 *     through that one method, so one guard there covers every splash format.
 *
 *  2. Order-list ads - `com.lazada.android.ad.orderlist.delegate.a.a(OrderListAdModel)` builds
 *     the Chameleon/DX "advertisement" tile for the orders tab. Neutralising it stops the tile
 *     being created at all.
 *
 *  3. Ad tracking/exposure - `com.lazada.android.ad.core.*` and `ReportExposureRequest`. These
 *     only report; they render nothing, so they are left alone (see the analysis doc).
 *
 * Resilience rules (AGENTS.md §3, 11-15): no obfuscated definingClass pins, no immediate
 * operands, no versions. `onCreateSplashUI` is a stable Lazada name carrying its own log
 * literal; the order-list delegate is obfuscated (`a`), so it is anchored on its two stable
 * const-strings instead of its name.
 */

/**
 * `SplashPresenterImpl.onCreateSplashUI(Z, Activity, MaterialVO, OnSplashListener)`.
 * The const-string is the method's own "isColdBoot" log line; requiring it both identifies the
 * method and forces a concrete implementation.
 */
object SplashCreateSplashUIFingerprint : Fingerprint(
    name = "onCreateSplashUI",
    returnType = "V",
    parameters = listOf(
        "Z",
        "Landroid/app/Activity;",
        "Lcom/lazada/android/splash/db/MaterialVO;",
        "Lcom/lazada/android/splash/ui/ISplashPresenter${'$'}OnSplashListener;",
    ),
    strings = listOf("onCreateSplashUI.isColdBoot: "),
)

/**
 * The order-list ad tile builder. Obfuscated method name (`a`), so it is anchored on the two
 * stable strings of its body - the Chameleon business name "advertisement" and its own error
 * tag - plus the unambiguous single-parameter signature.
 */
object OrderListAdDelegateFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("Lcom/lazada/android/ad/orderlist/model/OrderListAdModel;"),
    strings = listOf("advertisement", "AdSDK_OrderListTileCreateError"),
)

/**
 * `com.alibaba.poplayer.PopLayer.isValidActivity(Activity)`. Every PopLayer campaign popup
 * consults this gate before popping; in 9.42.3 it is a two-instruction `return true`. Flipping
 * it disables every PopLayer popup (launch, PDP, maintab) in one place.
 */
object PopLayerIsValidActivityFingerprint : Fingerprint(
    definingClass = "Lcom/lazada/android/poplayer/LazPopLayer;",
    name = "isValidActivity",
    returnType = "Z",
    parameters = listOf("Landroid/app/Activity;"),
)

/**
 * `PostNotificationPermission.c(AppCompatActivity)` - the static entry that shows the
 * POST_NOTIFICATIONS system dialog. Anchored on its own "sys_dialog_pop_source" literal; the
 * obfuscated name is not pinned.
 */
object NotificationPromptFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("Landroidx/appcompat/app/AppCompatActivity;"),
    strings = listOf("sys_dialog_pop_source"),
)

/*
 * The three listing-tile components that carry `setItemDiscountPrice`. Same stable setter name,
 * so each is pinned to its own non-obfuscated definingClass.
 */
object PriceSwapTileA : Fingerprint(
    definingClass = "Lcom/lazada/android/component/recommendation/been/component/JustForYouV2Component;",
    name = "setItemDiscountPrice",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

object PriceSwapTileB : Fingerprint(
    definingClass = "Lcom/lazada/android/component/recommendation/been/componentnew/JustForYouV11Component;",
    name = "setItemDiscountPrice",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

object PriceSwapTileC : Fingerprint(
    definingClass = "Lcom/lazada/android/recommend/been/component/JustForYouV2Component;",
    name = "setItemDiscountPrice",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

/**
 * The SRP DX parser method that maps server JSON into the cell data map. It is the only place in
 * the search stack that reads "priceShow" (the promo price) and writes it into the "discountPrice"
 * slot the template renders as the main price; "originalPriceShow" only feeds the "priceText"
 * strikethrough. Swapping the source literal is the single-writer edit.
 */
object SearchPriceParserFingerprint : Fingerprint(
    strings = listOf("priceShow", "discountPrice"),
)

/**
 * The PDP pricemask section's lazy price getter: caches into the field, else reads JSON key
 * "priceText" (the promo price). Stable name + stable definingClass, so it is pinned directly.
 * The pricev3/pricev4 sections bind the fastjson-deserialized PriceModel.priceText with no
 * writer to hook, so this getter is the provable visible-price chokepoint for the PDP.
 */
object PdpPriceMaskGetPriceTextFingerprint : Fingerprint(
    definingClass = "Lcom/lazada/android/pdp/sections/pricemaskv1/PriceMaskV1SectionModel;",
    name = "getPriceText",
    returnType = "Ljava/lang/String;",
)

object PriceSwapTileProbe : Fingerprint(
    definingClass = "Lcom/lazada/android/component/recommendation/been/component/JustForYouV2Component;",
    name = "setItemDiscountPrice",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)
