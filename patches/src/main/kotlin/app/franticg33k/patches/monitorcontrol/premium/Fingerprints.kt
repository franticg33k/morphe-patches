package app.franticg33k.patches.monitorcontrol.premium

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

// Monitor & Control is fully R8-minified: the entitlement code lives in single/double-letter
// classes (`Ljo;` = SubscriptionUtil, `Lho;` = plan enum, `Leo;` = feature enum, `Lio;` =
// ProductInfo in 3.1.0) and every one of those names rotates on a rebuild. Nothing below names an
// obfuscated class or method. See docs/monitorcontrol-premium-analysis.md for the trace.
//
// The model, as read off 3.1.0:
//
//   jo.<clinit>  maps five Play/App-Store product ids to a plan:
//                  monitorctl-1m/-1y          -> BASIC   {FRAMING_PRESET_EXPANSION, HDMI_UVC, SNAPSHOT}
//                  monitorctl-premium-1m/-1y  -> PREMIUM {above + OVERLAY, EL_ZONE}
//                  monitorctl-trial           -> BASIC
//   jo.c()       returns ProductInfo(plan, cycle) for the *cached* product id, and short-circuits to
//                ProductInfo(PREMIUM, 1) when be.k() - the app's own `sonyAccount.
//                forceActiveSubscription` config switch - is true.
//   jo.d(Leo)    is "does the current plan's feature list contain this constant". 30 call sites,
//                no other implementation of the check anywhere in the dex.
//
// So the two edits below are: switch on the app's built-in force-subscription path, and make the
// single feature gate answer true unconditionally.

/**
 * Resolves the `SubscriptionUtil` class (`Ljo;` in 3.1.0) from two literals that live in its
 * `<clinit>`: the `HandlerThread` name it creates and one of the product ids it maps to a plan.
 * Both are unique in the dex set. Used only as `classFingerprint` for
 * [PremiumFeatureCheckFingerprint]; it is never patched itself.
 */
object SubscriptionUtilClassFingerprint : Fingerprint(
    strings = listOf("SubscriptionUtil", "monitorctl-premium-1m"),
)

/**
 * The single premium feature gate (`Ljo;->d(Leo;)Z` in 3.1.0).
 *
 * `d` is `plan.features.contains(feature)` and nothing else - there is no second implementation of
 * "is this feature entitled" in the app. All 30 call sites (Snapshot, Image overlay, EL Zone,
 * HDMI/UVC, framing-preset expansion, the toolbar toggles) go through it, which is why the patch
 * targets it instead of any caller.
 *
 * The parameter type is the obfuscated feature enum, so it cannot be pinned by descriptor. Shape
 * disambiguates: within the SubscriptionUtil class this is the only static method returning `Z`
 * with exactly one reference parameter whose body calls `List.contains`.
 */
object PremiumFeatureCheckFingerprint : Fingerprint(
    classFingerprint = SubscriptionUtilClassFingerprint,
    returnType = "Z",
    custom = { method, _ ->
        val parameters = method.parameterTypes
        val isStatic = method.accessFlags and AccessFlags.STATIC.value != 0
        val takesOneReference = parameters.size == 1 &&
            parameters[0].startsWith("L") &&
            parameters[0].endsWith(";")
        val checksFeatureList = method.implementation?.instructions
            ?.filterIsInstance<ReferenceInstruction>()
            ?.mapNotNull { it.reference as? MethodReference }
            ?.any { it.name == "contains" && it.definingClass == "Ljava/util/List;" }
            ?: false

        isStatic && takesOneReference && checksFeatureList
    },
)

/**
 * The app's own force-subscription switch (`Lbe;->k()Z` in 3.1.0).
 *
 * It reads `sonyAccount.forceActiveSubscription` out of `assets/config.json` (loaded by
 * `BaseApplication.onCreate` into the `AppConfig` singleton) and logs the result. The APK ships
 * that file empty, so the switch is off in every shipped build - but it is the exact hook Sony's
 * own QA builds use to make `SubscriptionUtil.c()` answer `PREMIUM` regardless of what the account
 * service said. It has two callers: the plan lookup, and the Account screen's "show subscription
 * status" branch.
 *
 * Anchored on the two config keys plus the log line, all three in the same body; the method takes
 * no parameters and returns `Z`.
 */
object ForceActiveSubscriptionFingerprint : Fingerprint(
    returnType = "Z",
    strings = listOf(
        "sonyAccount",
        "forceActiveSubscription",
        "isSonyAccountForceActiveSubscription=",
    ),
)
