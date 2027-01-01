package com.oplus.zoomwindow;

/** Minimal ColorOS zoom-window manager; zoom windows are unavailable off ColorOS. */
public final class OplusZoomWindowManager {
    private static final OplusZoomWindowManager INSTANCE = new OplusZoomWindowManager();

    private OplusZoomWindowManager() {
    }

    public static OplusZoomWindowManager getInstance() {
        return INSTANCE;
    }

    public OplusZoomWindowInfo getCurrentZoomWindowState() {
        return new OplusZoomWindowInfo();
    }
}
