package com.oplus.wrapper.os;

/** Minimal ColorOS Trace wrapper; tracing is debug-only, so these calls are no-ops. */
public final class Trace {
    public static final long TRACE_TAG_VIEW = 1L << 28;

    private Trace() {
    }

    public static void traceBegin(long tag, String name) {
    }

    public static void traceEnd(long tag) {
    }

    public static void asyncTraceBegin(long tag, String name, int cookie) {
    }

    public static void asyncTraceEnd(long tag, String name, int cookie) {
    }
}
