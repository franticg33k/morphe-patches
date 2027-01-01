package com.oplus.view;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.graphics.OplusBlurParam;

/** Minimal ColorOS root-view blur manager; background blur is unavailable off ColorOS. */
public final class ViewRootManager {
    public ViewRootManager(View view) {
    }

    public Drawable getBackgroundBlurDrawable() {
        return null;
    }

    public void setBlurParams(OplusBlurParam params) {
    }

    public void setBlurRadius(int radius) {
    }

    public void setColor(int color) {
    }

    public void setCornerRadius(float topLeft, float topRight, float bottomLeft, float bottomRight) {
    }
}
