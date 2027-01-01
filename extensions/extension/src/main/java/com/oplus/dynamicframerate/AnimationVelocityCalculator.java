package com.oplus.dynamicframerate;

import android.animation.ValueAnimator;

/** Minimal ColorOS animation-velocity compatibility; no dynamic frame-rate hints are emitted. */
public final class AnimationVelocityCalculator {
    public AnimationVelocityCalculator(ValueAnimator animator) {
    }

    public float calculator(int height, ValueAnimator animator) {
        return 0f;
    }
}
