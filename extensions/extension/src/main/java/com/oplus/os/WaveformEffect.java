package com.oplus.os;

/** Minimal ColorOS linear-motor waveform description. */
public final class WaveformEffect {
    public static final class Builder {
        public Builder() {
        }

        public Builder setAsynchronous(boolean asynchronous) {
            return this;
        }

        public Builder setEffectStrength(int strength) {
            return this;
        }

        public Builder setEffectType(int type) {
            return this;
        }

        public Builder setStrengthSettingEnabled(boolean enabled) {
            return this;
        }

        public WaveformEffect build() {
            return new WaveformEffect();
        }
    }
}
