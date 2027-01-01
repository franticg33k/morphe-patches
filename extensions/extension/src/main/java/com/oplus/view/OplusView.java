package com.oplus.view;

import android.view.View;

/** Minimal ColorOS view-shadow compatibility; custom shadow geometry is a no-op off ColorOS. */
public final class OplusView {
    public OplusView(View view) {
    }

    public void setOverrideLightSourceGeometry(
            float x,
            float y,
            float z,
            float radius,
            float height) {
    }
}
