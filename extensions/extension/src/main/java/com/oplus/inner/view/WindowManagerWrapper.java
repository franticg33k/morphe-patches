package com.oplus.inner.view;

import android.view.WindowManager;

/** Minimal ColorOS WindowManager wrapper compatibility. */
public final class WindowManagerWrapper {
    private WindowManagerWrapper() {
    }

    public static final class LayoutParamsWrapper {
        private LayoutParamsWrapper() {
        }

        public static void setStatusBarStateByWindowManager(
                WindowManager.LayoutParams params,
                int state) {
        }
    }
}
