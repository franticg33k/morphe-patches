package com.oplus.view;

import android.view.Window;

/** Minimal ColorOS window-attributes compatibility; status-bar state is a no-op off ColorOS. */
public final class OplusWindowAttributesManager {
    private OplusWindowAttributesManager() {
    }

    public static void setStatusBarState(Window window, int state) {
    }
}
