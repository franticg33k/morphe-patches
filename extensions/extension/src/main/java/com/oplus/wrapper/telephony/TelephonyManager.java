package com.oplus.wrapper.telephony;

/** Minimal colorOS TelephonyManager wrapper backed by the real Android TelephonyManager. */
public final class TelephonyManager {
    private final android.telephony.TelephonyManager manager;

    public TelephonyManager(android.telephony.TelephonyManager manager) {
        this.manager = manager;
    }

    public boolean isMultiSimEnabled() {
        if (manager == null) {
            return false;
        }
        try {
            return manager.getPhoneCount() > 1;
        } catch (Throwable ignored) {
            return false;
        }
    }
}
