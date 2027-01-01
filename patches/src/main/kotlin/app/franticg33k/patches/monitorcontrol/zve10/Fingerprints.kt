package app.franticg33k.patches.monitorcontrol.zve10

import app.morphe.patcher.Fingerprint

// Monitor & Control is R8-minified; every anchor below is a string literal the app logs, which
// survives renames. Resolved on 3.1.0 as: en.i (session init), mp0.K (display-string request),
// a92.K / a92.t (live-view poller), an.e0 (live-view request). See tools/appdata/monitorcontrol.yml.

/**
 * `Len;->i(Lkp0;)V` - the session-initialisation callback that rejects "unsupported" cameras and
 * then starts the optional feature services. Both literals below are in this one body: the
 * follow-focus rejection log (P1) and the "operation unsupported" log of the service that sits
 * right after the display-string service (P2 edits the request just before it).
 */
object SessionInitFingerprint : Fingerprint(
    strings = listOf(
        "onInitialized -> FAILED[Unsupported Camera][FollowFocusPositionSetting not supported. Model:{}]",
        "operation[SDIO_GetShutterInformation] is unsupported.",
    ),
)

/** `Lmp0;->K(Lly0;Lsp0;)V` - sends SDIO_GetDisplayStringList (0x9215). Only the call to it is patched. */
object DisplayStringRequestFingerprint : Fingerprint(
    strings = listOf("mDisplayStringListCallback"),
)

/** `La92;->K()V` - the live-view poller's timer stop; used to resolve the poller class. */
object LiveViewPollerStopFingerprint : Fingerprint(
    strings = listOf("stopDownloadTimer"),
)

/** `La92;->t(Ljava/util/LinkedHashMap;)V` - the poller's LiveView Status update; the only such method in the class. */
object LiveViewStatusUpdateFingerprint : Fingerprint(
    classFingerprint = LiveViewPollerStopFingerprint,
    returnType = "V",
    parameters = listOf("Ljava/util/LinkedHashMap;"),
)

/** `Lan;->e0(Lem2;Z)V` - the live-view request that starts the frame-download timer (only if status is already enabled). */
object LiveViewRequestFingerprint : Fingerprint(
    strings = listOf("startDownloadTimer"),
)

private const val SCREEN_SCALING_STATUS =
    "Ljp/co/sony/playmemoriesmobile/proremote/data/globaldata/classes/ScreenScalingStatus;"

/**
 * `Lis2;->I2(ZLScreenScalingStatus;Z)V` - upstream `MonitorUiController.C4`: lays out the monitor
 * header for still (p1 = true: opaque background, DISP hidden) or movie mode. The only method in
 * the app with this signature; ScreenScalingStatus is a kept (unobfuscated) class. P5.
 */
object MonitorHeaderModeFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("Z", SCREEN_SCALING_STATUS, "Z"),
)

/**
 * `Lis2;->J2(ZZLxc3;Z)V` - upstream `R6/h0.vb`: shows (p1 = true) the "does not support operation in
 * still image shooting modes" overlay over the live view, else hides it. Same monitor-UI class as
 * the header method; the only (Z, Z, object, Z)V there. P4.
 */
object StillModeOverlayFingerprint : Fingerprint(
    classFingerprint = MonitorHeaderModeFingerprint,
    returnType = "V",
    parameters = listOf("Z", "Z", "L", "Z"),
)

/** `Lze4;-><init>(Boolean, String, Integer, Boolean)V` - upstream `WheelPicker$e`: one picker row (icon id is the Integer). P6. */
object WheelPickerItemFingerprint : Fingerprint(
    name = "<init>",
    returnType = "V",
    parameters = listOf("Ljava/lang/Boolean;", "Ljava/lang/String;", "Ljava/lang/Integer;", "Ljava/lang/Boolean;"),
)

/** `Lox0;-><clinit>` - the SDIO control-code enum; P7 takes its "MovieRec" constant from here. */
object ControlCodeEnumFingerprint : Fingerprint(
    strings = listOf("MovieRec", "MovieRecToggle", "RemoteKeyUp"),
)

/** `Lky0;-><clinit>` - the device-property enum; P7 takes ExposureProgramMode and MovieRecButtonToggleEnableStatus from here. */
object DevicePropertyEnumFingerprint : Fingerprint(
    strings = listOf("MovieRecButtonToggleEnableStatus", "ExposureProgramMode"),
)

/** A method of `Lya3;`, the SDK (USB/network PTP) camera class the ZV-E10 gets; resolves that class. P7. */
object SdkCameraFingerprint : Fingerprint(
    strings = listOf("<sAndQMode> FAILED[No switch target.({})]"),
)
