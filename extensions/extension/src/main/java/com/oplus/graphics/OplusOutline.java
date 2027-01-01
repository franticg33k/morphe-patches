package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;

/** Minimal ColorOS smooth-outline compatibility backed by Android's standard Outline. */
public final class OplusOutline {
    private final Outline outline;

    public OplusOutline(Outline outline) {
        this.outline = outline;
    }

    public void setSmoothRoundRect(
            int left,
            int top,
            int right,
            int bottom,
            float radiusX,
            float radiusY) {
        if (outline == null) {
            return;
        }
        try {
            float radius = Math.max(0f, (radiusX + radiusY) / 2f);
            outline.setRoundRect(left, top, right, bottom, radius);
        } catch (Throwable ignored) {
        }
    }

    public void setSmoothRoundRect(Rect rect, float radiusX, float radiusY) {
        if (outline == null || rect == null) {
            return;
        }
        try {
            float radius = Math.max(0f, (radiusX + radiusY) / 2f);
            outline.setRoundRect(rect, radius);
        } catch (Throwable ignored) {
        }
    }
}
