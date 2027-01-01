package com.oplus.content;

/** Minimal ColorOS feature-flag configuration manager; no ColorOS features are present. */
public final class OplusFeatureConfigManager {
    private static final OplusFeatureConfigManager INSTANCE = new OplusFeatureConfigManager();

    private OplusFeatureConfigManager() {
    }

    public static OplusFeatureConfigManager getInstance() {
        return INSTANCE;
    }

    public boolean hasFeature(String name) {
        return false;
    }
}
