package com.oplus.dynamicframerate;

import android.os.Bundle;

/** Minimal ColorOS dynamic-frame-rate compatibility; no ColorOS frame-rate control exists. */
public final class DynamicFrameRateManager {
    private DynamicFrameRateManager() {
    }

    public static int getDynamicFrameRateType() {
        return 0;
    }

    public static int getSuggestFrameRate(float velocity, int type) {
        return 0;
    }

    public static boolean setFrameRate(Object scene, int sceneType, int frameRate, Bundle extras) {
        return false;
    }
}
