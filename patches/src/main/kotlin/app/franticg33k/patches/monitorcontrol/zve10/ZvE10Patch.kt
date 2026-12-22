package app.franticg33k.patches.monitorcontrol.zve10

import app.franticg33k.patches.monitorcontrol.shared.Constants.COMPATIBILITY_MONITORCONTROL
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.morphe.patcher.extensions.InstructionExtensions.removeInstruction
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.iface.reference.TypeReference
import com.android.tools.smali.dexlib2.util.ReferenceUtil

private const val EXT = "Lapp/franticg33k/extension/monitorcontrol/ZvE10;"

private fun fail(what: String, why: String): Nothing = throw IllegalStateException(
    "Monitor & Control ZV-E10: $what: $why. The app changed; run tools/fingerprints.py " +
        "--app monitorcontrol and re-anchor (docs/monitorcontrol-zve10-analysis.md).",
)

private fun MutableMethod.insns() = implementation!!.instructions.toList()

private fun MethodReference.sig() =
    "$definingClass->$name(${parameterTypes.joinToString("")})$returnType"

/** `invoke-*` instructions as (index, instruction, method reference). */
private fun MutableMethod.invokes() = insns().withIndex().mapNotNull { (i, ins) ->
    ((ins as? ReferenceInstruction)?.reference as? MethodReference)?.let { Triple(i, ins, it) }
}

/** `{vC, vD, vE}` of a <=5-register invoke as smali, for re-emitting the original call. */
private fun FiveRegisterInstruction.regs(): String =
    listOf(registerC, registerD, registerE, registerF, registerG).take(registerCount)
        .joinToString(", ") { "v$it" }

@Suppress("unused")
val zvE10Patch = bytecodePatch(
    name = "ZV-E10 support",
    description = "EXPERIMENTAL, static-only so far (not yet run on a device). Lets Monitor & " +
        "Control connect to the Sony ZV-E10 and show its live view, ported from " +
        "peiyuanix/zv-e10-monitor-control-patcher (written against app 3.0.1; re-derived here " +
        "for 3.1.0's renamed code).\n\n" +
        "P1: stops rejecting cameras that do not report Follow Focus Position Setting (a Cinema " +
        "Line feature) - the 'Unsupported Camera' result.\n" +
        "P2: sends SDIO_GetDisplayStringList only when the camera lists it. The ZV-E10 rejects " +
        "it and the rejection poisons the session ('Failed to connect'); the app then gets an " +
        "empty label list instead.\n" +
        "P3: starts the live-view frame download when LiveView Status turns 'enabled' after " +
        "the player has asked for frames (the ZV-E10 reports it about a second late; the " +
        "stock app only checks once, so the picture stays black).\n\n" +
        "P4: never covers the live view with the 'This app does not support operation in still " +
        "image shooting modes' overlay.\n" +
        "P5: keeps the regular (transparent, DISP) monitor header in still modes instead of the " +
        "opaque reduced one that covers the picture in full-screen landscape.\n" +
        "P6: white-balance presets without artwork (Flash, Fluorescent, C.Temp, Custom) show as " +
        "text instead of crashing the picker (Resource ID #0x0).\n" +
        "P7: in still modes the record button is drawn disabled and pressing it does nothing " +
        "(stock starts a movie). Movie mode is the app's own movie exposure-mode set.\n\n" +
        "Uninstall the original app first (different signing key).",
    default = false,
) {
    compatibleWith(COMPATIBILITY_MONITORCONTROL)
    extendWith("extensions/extension.mpe")

    execute {
        // ---- P1: the follow-focus gate ------------------------------------------------------
        // `if (!hasFollowFocus && !modelWhitelisted) { log "...FollowFocusPositionSetting not
        // supported..."; abort }`. The log sits right after the last `if-nez`; forcing that
        // condition register true makes the branch always jump to the supported path.
        SessionInitFingerprint.method.apply {
            val list = insns()
            val logAt = list.indexOfFirst {
                ((it as? ReferenceInstruction)?.reference as? com.android.tools.smali.dexlib2.iface.reference.StringReference)
                    ?.string?.contains("FollowFocusPositionSetting not supported") == true
            }
            if (logAt < 0) fail("P1", "rejection log not found in $definingClass->$name")
            val ifAt = (logAt - 1 downTo 0).firstOrNull { list[it].opcode == Opcode.IF_NEZ }
                ?: fail("P1", "no if-nez before the rejection log")
            if (list[ifAt - 1].opcode != Opcode.MOVE_RESULT) {
                fail("P1", "expected move-result before the gate, found ${list[ifAt - 1].opcode}")
            }
            val reg = (list[ifAt] as OneRegisterInstruction).registerA
            if (reg > 15) fail("P1", "gate register v$reg does not fit const/4")
            addInstruction(ifAt, "const/4 v$reg, 0x1")
        }

        // ---- P2: skip SDIO_GetDisplayStringList unless the camera lists it -----------------
        SessionInitFingerprint.method.apply {
            val request = DisplayStringRequestFingerprint.method
            val calls = invokes().filter {
                it.third.definingClass == request.definingClass &&
                    it.third.name == request.name &&
                    it.third.parameterTypes.map(CharSequence::toString) ==
                    request.parameterTypes.map(CharSequence::toString)
            }
            if (calls.size != 1) fail("P2", "expected one call to ${request.definingClass}->${request.name}, found ${calls.size}")
            val (at, call, _) = calls.single()
            call as FiveRegisterInstruction

            // The camera's "operations supported" probe: the one-enum-argument boolean on the
            // session object. Its argument is the SDIO operation enum, which also owns the
            // constant for 0x9215 (referenced from the request method itself).
            val probe = invokes().firstOrNull { (_, ins, ref) ->
                ins.opcode == Opcode.INVOKE_VIRTUAL && ref.returnType == "Z" &&
                    ref.parameterTypes.size == 1 &&
                    ref.parameterTypes[0].startsWith("L") &&
                    !ref.parameterTypes[0].startsWith("Ljava/") &&
                    !ref.definingClass.startsWith("Ljava/")
            } ?: fail("P2", "operations-supported probe not found")
            val opEnum = probe.third.parameterTypes[0].toString()
            val opField = request.insns().firstNotNullOfOrNull {
                ((it as? ReferenceInstruction)?.reference as? FieldReference)
                    ?.takeIf { f -> f.definingClass == opEnum && f.type == opEnum }
            } ?: fail("P2", "SDIO_GetDisplayStringList constant not found in ${request.name}")
            val probeSession = (probe.second as FiveRegisterInstruction).registerC

            // A register that is dead at the call: the highest local, and not an argument of it.
            val receiver = if (accessFlags and com.android.tools.smali.dexlib2.AccessFlags.STATIC.value != 0) 0 else 1
            val scratch = implementation!!.registerCount - parameterTypes.size - receiver - 1
            val args = listOf(call.registerC, call.registerD, call.registerE, call.registerF, call.registerG)
                .take(call.registerCount)
            if (scratch in args || scratch > 15 || probeSession == scratch) {
                fail("P2", "no free scratch register at the request call")
            }
            val service = "v${call.registerE}" // third arg of K(this, id, service)
            val before = implementation!!.instructions.count()
            addInstructionsWithLabels(
                at,
                """
                    sget-object v$scratch, ${opField.definingClass}->${opField.name}:$opEnum
                    invoke-virtual {v$probeSession, v$scratch}, ${probe.third.sig()}
                    move-result v$scratch
                    if-eqz v$scratch, :zv_no_display_strings
                    invoke-virtual {${call.regs()}}, ${ReferenceUtil.getReferenceString((call as ReferenceInstruction).reference)}
                    goto :zv_display_done
                    :zv_no_display_strings
                    invoke-static {$service}, $EXT->publishEmptyDisplayStrings(Ljava/lang/Object;)V
                    :zv_display_done
                    nop
                """,
            )
            // The original call is now `added` instructions further down, still in place.
            removeInstruction(at + (implementation!!.instructions.count() - before))
        }

        // ---- P3: start live view when the status becomes "enabled" after the request -------
        val poller = LiveViewPollerStopFingerprint.method.definingClass
        val (isEnabled, task) = LiveViewRequestFingerprint.method.let { request ->
            val list = request.insns()
            val isEnabled = request.invokes().filter { (_, _, ref) ->
                ref.definingClass == poller && ref.parameterTypes.isEmpty() && ref.returnType == "Z"
            }.map { it.third }.distinct()
            if (isEnabled.size != 1) fail("P3", "expected one boolean no-arg poller call in ${request.name}, found ${isEnabled.size}")
            val tasks = list.mapNotNull { (it as? ReferenceInstruction)?.reference as? TypeReference }
                .map { it.type }.filter { it != "Ljava/util/Timer;" && it != poller }.distinct()
            if (tasks.size != 1) fail("P3", "expected one TimerTask class in ${request.name}, found $tasks")
            isEnabled.single() to tasks.single()
        }
        LiveViewStatusUpdateFingerprint.method.apply {
            val list = insns()
            // `iput-object <status>, p0, Poller;-><status field>` straight after the status decode.
            val decode = invokes().firstOrNull { (_, ins, ref) ->
                ins.opcode == Opcode.INVOKE_STATIC && ref.parameterTypes.toList() == listOf("I") &&
                    ref.returnType == ref.definingClass
            } ?: fail("P3", "status decode (static (I)Self) not found in $name")
            val store = (decode.first + 1 until list.size).firstOrNull { i ->
                list[i].opcode == Opcode.IPUT_OBJECT && (list[i] as ReferenceInstruction).reference
                    .let { it is FieldReference && it.definingClass == poller }
            } ?: fail("P3", "status store not found in $name")
            val dotted = task.removePrefix("L").removeSuffix(";").replace('/', '.')
            addInstructionsWithLabels(
                store + 1,
                """
                    invoke-virtual {p0}, ${isEnabled.sig()}
                    move-result v0
                    if-eqz v0, :zv_no_restart
                    const-string v0, "$dotted"
                    invoke-static {p0, v0}, $EXT->restartDownloadTimer(Ljava/lang/Object;Ljava/lang/String;)V
                    :zv_no_restart
                    nop
                """,
            )
        }

        // ---- P4: never show the still-mode overlay over the live view ---------------------
        // J2(show, ...): `if-eqz p1, :hide`. Forcing the flag false always takes the app's own
        // hide branch (overlay GONE, assist view to front).
        StillModeOverlayFingerprint.method.apply {
            val list = insns()
            val p1 = firstParamRegister()
            val gate = list.firstOrNull { it.opcode == Opcode.IF_EQZ || it.opcode == Opcode.IF_NEZ }
                ?: fail("P4", "no branch in $definingClass->$name")
            if (gate.opcode != Opcode.IF_EQZ || (gate as OneRegisterInstruction).registerA != p1) {
                fail("P4", "expected the first branch to be if-eqz p1 (show flag), found ${gate.opcode} v${(gate as OneRegisterInstruction).registerA}")
            }
            val setTexts = invokes().count { (_, _, ref) -> ref.name == "setText" && ref.parameterTypes.map(CharSequence::toString) == listOf("I") }
            val toFront = invokes().count { (_, _, ref) -> ref.name == "bringToFront" }
            if (setTexts != 3 || toFront < 2) fail("P4", "overlay body changed (setText(I) x$setTexts, bringToFront x$toFront)")
            if (p1 > 15) fail("P4", "show flag p1=v$p1 does not fit const/4")
            addInstruction(0, "const/4 p1, 0x0")
        }

        // ---- P5: always use the movie-mode monitor header ---------------------------------
        // I2(stillMode, scaling, ...): p1 picks the opaque background colour and hides DISP.
        MonitorHeaderModeFingerprint.method.apply {
            val p1 = firstParamRegister()
            val reads = insns().count {
                (it.opcode == Opcode.IF_EQZ || it.opcode == Opcode.IF_NEZ) && (it as OneRegisterInstruction).registerA == p1
            }
            val background = invokes().count { (_, _, ref) -> ref.name == "setBackgroundColor" }
            if (reads < 2 || background != 1) fail("P5", "header body changed (p1 branches x$reads, setBackgroundColor x$background)")
            if (p1 > 15) fail("P5", "still flag p1=v$p1 does not fit const/4")
            addInstruction(0, "const/4 p1, 0x0")
        }

        // ---- P6: picker row with icon id 0 -> no icon --------------------------------------
        WheelPickerItemFingerprint.method.apply {
            val p3 = firstParamRegister() + 2
            val store = insns().indexOfFirst {
                it.opcode == Opcode.IPUT_OBJECT && (it as OneRegisterInstruction).registerA == p3 &&
                    ((it as ReferenceInstruction).reference as FieldReference).type == "Ljava/lang/Integer;"
            }
            if (store < 0) fail("P6", "icon store (iput-object p3, Integer) not found in $definingClass-><init>")
            addInstructions(
                store,
                """
                    invoke-static {p3}, $EXT->iconOrNull(Ljava/lang/Integer;)Ljava/lang/Integer;
                    move-result-object p3
                """,
            )
        }

        // ---- P7: record button in still modes ---------------------------------------------
        val movieRec = enumConstant(ControlCodeEnumFingerprint.method, "MovieRec")
        val exposureMode = enumConstant(DevicePropertyEnumFingerprint.method, "ExposureProgramMode")
        val recEnabledProp = enumConstant(DevicePropertyEnumFingerprint.method, "MovieRecButtonToggleEnableStatus")

        // The SDK camera's record start/stop: the two ()Z methods that send MovieRec
        // (`store.q(MovieRec, false)` = down, `q(MovieRec, true)` = down + up).
        val recButtons = SdkCameraFingerprint.classDef.methods.filter { m ->
            m.returnType == "Z" && m.parameterTypes.isEmpty() && m.implementation?.instructions?.any {
                it.opcode == Opcode.SGET_OBJECT && (it as ReferenceInstruction).reference.let { r ->
                    r is FieldReference && ReferenceUtil.getFieldDescriptor(r) == ReferenceUtil.getFieldDescriptor(movieRec)
                }
            } == true
        }
        if (recButtons.size != 2) fail("P7", "expected 2 MovieRec senders in ${SdkCameraFingerprint.classDef.type}, found ${recButtons.size}")
        val send = recButtons.flatMap { it.invokes() }.map { it.third }.filter {
            it.returnType == "Z" && it.parameterTypes.map(CharSequence::toString) == listOf(movieRec.type, "Z")
        }.distinctBy { it.sig() }
        if (send.size != 1) fail("P7", "expected one (control, Z)Z sender, found ${send.map { it.sig() }}")
        val storeType = send.single().definingClass
        val storeField = recButtons.flatMap { it.insns() }.mapNotNull {
            ((it as? ReferenceInstruction)?.reference as? FieldReference)
                ?.takeIf { f -> it.opcode == Opcode.IGET_OBJECT && f.type == storeType }
        }.distinctBy { ReferenceUtil.getFieldDescriptor(it) }
        if (storeField.size != 1) fail("P7", "expected one $storeType field read in the record senders, found ${storeField.size}")

        val store = mutableClassDefBy(storeType)
        val read = store.methods.filter {
            it.returnType == "Ljava/lang/Long;" && it.parameterTypes.map(CharSequence::toString) == listOf(exposureMode.type)
        }
        if (read.size != 1) fail("P7", "expected one (${exposureMode.type})Long property read in $storeType, found ${read.size}")
        fun MutableMethod.reads(f: FieldReference) = insns().any {
            it.opcode == Opcode.SGET_OBJECT && ((it as ReferenceInstruction).reference as? FieldReference)
                ?.let(ReferenceUtil::getFieldDescriptor) == ReferenceUtil.getFieldDescriptor(f)
        }
        // The exposure-mode decode: the static (J)Enum the store applies to ExposureProgramMode values.
        val decode = store.methods.filter { it.implementation != null && it.reads(exposureMode) }
            .flatMap { it.invokes() }.map { it.third }
            .filter {
                it.parameterTypes.map(CharSequence::toString) == listOf("J") && it.returnType == it.definingClass &&
                    !it.definingClass.startsWith("Ljava/")
            }
            .distinctBy { it.sig() }
        if (decode.size != 1) fail("P7", "expected one ExposureProgramMode decode in $storeType, found ${decode.map { it.sig() }}")
        val recEnabled = store.methods.filter {
            it.returnType == "Z" && it.parameterTypes.isEmpty() && it.implementation != null && it.reads(recEnabledProp)
        }
        if (recEnabled.size != 1) fail("P7", "expected one MovieRecButtonToggleEnableStatus getter in $storeType, found ${recEnabled.size}")

        // `if (still mode) <body>`, skipping to `label` otherwise. Uses v[a] and v[a+1].
        fun stillCheck(storeReg: String, a: Int, label: String) = """
            sget-object v$a, ${ReferenceUtil.getFieldDescriptor(exposureMode)}
            invoke-virtual {$storeReg, v$a}, ${read.single().sig()}
            move-result-object v$a
            if-eqz v$a, :$label
            invoke-virtual {v$a}, Ljava/lang/Long;->longValue()J
            move-result-wide v$a
            invoke-static {v$a, v${a + 1}}, ${decode.single().sig()}
            move-result-object v$a
            invoke-static {v$a}, $EXT->isStillMode(Ljava/lang/Object;)Z
            move-result v$a
            if-eqz v$a, :$label
        """

        // Upstream cd(): "recording enabled" -> false in still modes, so the button draws disabled.
        recEnabled.single().apply {
            if (implementation!!.registerCount - 1 < 2) fail("P7", "$name has fewer than 2 locals")
            addInstructionsWithLabels(
                0,
                stillCheck("p0", 0, "zv_rec_enabled_stock") + """
                    const/4 v0, 0x0
                    return v0
                    :zv_rec_enabled_stock
                    nop
                """,
            )
        }
        // Upstream s0(): sending MovieRec in a still mode starts a movie; report success, send nothing.
        recButtons.forEach { m ->
            m.apply {
                if (implementation!!.registerCount - 1 < 3) fail("P7", "$name has fewer than 3 locals")
                addInstructionsWithLabels(
                    0,
                    """
                        iget-object v0, p0, ${ReferenceUtil.getFieldDescriptor(storeField.single())}
                        if-eqz v0, :zv_rec_stock
                    """ + stillCheck("v0", 1, "zv_rec_stock") + """
                        const/4 v0, 0x1
                        return v0
                        :zv_rec_stock
                        nop
                    """,
                )
            }
        }
    }
}

/** Register number of p1 for an instance method whose parameters are all single-width. */
private fun MutableMethod.firstParamRegister(): Int {
    if (parameterTypes.any { it == "J" || it == "D" }) fail("register", "$name has wide parameters")
    return implementation!!.registerCount - parameterTypes.size
}

/** The enum constant a `<clinit>` creates with the name literal [literal]: the next sput-object of its own type. */
private fun enumConstant(clinit: MutableMethod, literal: String): FieldReference {
    val list = clinit.insns()
    val at = list.withIndex().filter { (_, ins) ->
        ((ins as? ReferenceInstruction)?.reference as? StringReference)?.string == literal
    }.map { it.index }
    if (at.size != 1) fail("P7", "expected '$literal' once in ${clinit.definingClass}-><clinit>, found ${at.size}")
    return (at.single() + 1 until list.size).firstNotNullOfOrNull { i ->
        ((list[i] as? ReferenceInstruction)?.reference as? FieldReference)?.takeIf {
            list[i].opcode == Opcode.SPUT_OBJECT && it.type == clinit.definingClass
        }
    } ?: fail("P7", "no constant stored after '$literal' in ${clinit.definingClass}")
}
