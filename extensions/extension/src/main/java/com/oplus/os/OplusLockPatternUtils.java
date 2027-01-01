package com.oplus.os;

/** Minimal ColorOS lock-pattern utility compatibility. */
public final class OplusLockPatternUtils {
    public OplusLockPatternUtils() {
    }

    public byte[] cryptoEngCommand(byte[] command) {
        return command == null ? new byte[0] : command;
    }
}
