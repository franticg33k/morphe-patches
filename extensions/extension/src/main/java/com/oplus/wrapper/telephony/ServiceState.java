package com.oplus.wrapper.telephony;

/** Minimal ColorOS ServiceState wrapper backed by the real Android ServiceState. */
public final class ServiceState {
    private final android.telephony.ServiceState serviceState;

    public ServiceState(android.telephony.ServiceState serviceState) {
        this.serviceState = serviceState;
    }

    public int getDataRegState() {
        if (serviceState == null) {
            return android.telephony.ServiceState.STATE_OUT_OF_SERVICE;
        }
        try {
            java.lang.reflect.Method method =
                    serviceState.getClass().getMethod("getDataRegState");
            Object value = method.invoke(serviceState);
            if (value instanceof Integer) {
                return (Integer) value;
            }
        } catch (Throwable ignored) {
        }
        try {
            return serviceState.getState();
        } catch (Throwable ignored) {
            return android.telephony.ServiceState.STATE_OUT_OF_SERVICE;
        }
    }
}
