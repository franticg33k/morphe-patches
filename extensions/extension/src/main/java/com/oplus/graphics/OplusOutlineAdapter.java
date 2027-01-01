package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;

/** Minimal ColorOS outline-adapter compatibility backed by Android's standard Outline. */
public final class OplusOutlineAdapter {
    private final Outline outline;
    private final int style;

    public OplusOutlineAdapter(Outline outline, int style) {
        this.outline = outline;
        this.style = style;
    }

    public void setSmoothRoundRect(Rect rect, float radius) {
        if (outline == null || rect == null) {
            return;
        }
        try {
            outline.setRoundRect(rect, Math.max(0f, radius));
        } catch (Throwable ignored) {
        }
    }
}
