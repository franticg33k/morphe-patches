package android.app;

import android.content.Context;

/** Minimal ColorOS stage-protection whitelist compatibility; protection registration is a no-op. */
public class OplusWhiteListManager {
    public OplusWhiteListManager(Context context) {
    }

    public void addStageProtectInfo(String packageName, long timeoutMs) {
    }

    public void removeStageProtectInfo(String packageName) {
    }
}
