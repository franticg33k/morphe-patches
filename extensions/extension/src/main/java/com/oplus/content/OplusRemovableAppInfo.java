package com.oplus.content;

/** Minimal ColorOS removable-app info holder. */
public final class OplusRemovableAppInfo {
    private final String packageName;

    public OplusRemovableAppInfo() {
        this(null);
    }

    public OplusRemovableAppInfo(String packageName) {
        this.packageName = packageName;
    }

    public String getPackageName() {
        return packageName;
    }
}
