package com.oplus.osense;

import android.content.Context;
import com.oplus.osense.task.BgRunningCallback;

/** Minimal ColorOS resource-event client; no background-running requests are registered. */
public final class OsenseResEventClient {
    private static final OsenseResEventClient INSTANCE = new OsenseResEventClient();

    private OsenseResEventClient() {
    }

    public static OsenseResEventClient getInstance() {
        return INSTANCE;
    }

    public void startBackgroundRunning(
            Context context,
            int requestType,
            BgRunningCallback callback) {
    }

    public boolean stopBackgroundRunning(Context context, int requestId) {
        return false;
    }
}
