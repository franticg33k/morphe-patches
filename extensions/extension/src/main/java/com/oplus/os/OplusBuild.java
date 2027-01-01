package com.oplus.os;

/** Minimal ColorOS OplusBuild compatibility for non-ColorOS devices. */
public final class OplusBuild {
    public static final class VERSION {
        public static String RELEASE = "";
        public static int SDK_VERSION = 0;
        public static int SDK_SUB_VERSION = 0;

        private VERSION() {
        }
    }

    private OplusBuild() {
    }

    public static int getOplusOSVERSION() {
        return 0;
    }
}
