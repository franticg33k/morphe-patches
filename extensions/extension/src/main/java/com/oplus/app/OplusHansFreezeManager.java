package com.oplus.app;

import android.content.Context;

/** Minimal ColorOS freeze-delay manager; freeze protection is unavailable off ColorOS. */
public final class OplusHansFreezeManager {
    private static final OplusHansFreezeManager INSTANCE = new OplusHansFreezeManager();

    private OplusHansFreezeManager() {
    }

    public static OplusHansFreezeManager getInstance() {
        return INSTANCE;
    }

    public void requestFrozenDelay(
            Context context,
            long delayMs,
            String reason,
            IOplusProtectConnection connection) {
    }
}
