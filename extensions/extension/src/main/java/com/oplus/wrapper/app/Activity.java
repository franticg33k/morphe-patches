package com.oplus.wrapper.app;

/** Minimal ColorOS Activity wrapper: the root-view back animation is a no-op off ColorOS. */
public final class Activity {
    private Activity() {
    }

    public static void enableRootViewBackAnim(android.app.Activity activity, boolean enabled) {
    }
}
