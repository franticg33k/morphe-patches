package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;

/** Minimal ColorOS smooth-path compatibility backed by Android's standard Path. */
public final class OplusPath {
    private final Path path;

    public OplusPath(Path path) {
        this.path = path;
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
            Path.Direction direction,
            float weight) {
        if (path == null || rect == null || radii == null) {
            return;
        }
        try {
            path.addRoundRect(rect, radii, direction);
        } catch (Throwable ignored) {
        }
    }
}
