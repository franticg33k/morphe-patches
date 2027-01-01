package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;

/** Minimal ColorOS path-adapter compatibility backed by Android's standard Path. */
public final class OplusPathAdapter {
    private final Path path;
    private final int style;

    public OplusPathAdapter(Path path, int style) {
        this.path = path;
        this.style = style;
    }

    public void addSmoothRoundRect(
            float left,
            float top,
            float right,
            float bottom,
            float radiusX,
            float radiusY,
            Path.Direction direction) {
        addSmoothRoundRect(new RectF(left, top, right, bottom), radiusX, radiusY, direction);
    }

    public void addSmoothRoundRect(
            RectF rect,
            float radiusX,
            float radiusY,
            Path.Direction direction) {
        if (path == null || rect == null) {
            return;
        }
        try {
            path.addRoundRect(
                    rect,
                    Math.max(0f, radiusX),
                    Math.max(0f, radiusY),
                    direction);
        } catch (Throwable ignored) {
        }
    }

    public void addSmoothRoundRect(
            RectF rect,
            float[] radii,
            Path.Direction direction) {
        if (path == null || rect == null || radii == null) {
            return;
        }
        try {
            path.addRoundRect(rect, radii, direction);
        } catch (Throwable ignored) {
        }
    }
}
