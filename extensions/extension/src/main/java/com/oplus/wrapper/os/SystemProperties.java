package com.oplus.wrapper.os;

import java.lang.reflect.Method;

/**
 * Minimal ColorOS wrapper compatibility for non-ColorOS devices.
 *
 * 0Roaming calls these OPPO framework wrapper classes unguarded on Android 14+, but the classes
 * only exist in ColorOS. On other devices the app throws NoClassDefFoundError during startup.
 * This implementation delegates to AOSP's hidden SystemProperties when reflection is permitted
 * and otherwise returns the caller's default, which keeps the app running on stock Android.
 */
public final class SystemProperties {
    private static volatile Method getMethod;
    private static volatile boolean lookupDone;

    private SystemProperties() {
    }

    private static String getProp(String key) {
        if (key == null) {
            return "";
        }
        try {
            Method method = getMethod;
            if (method == null && !lookupDone) {
                synchronized (SystemProperties.class) {
                    if (!lookupDone) {
                        Class<?> clazz = Class.forName("android.os.SystemProperties");
                        method = clazz.getDeclaredMethod("get", String.class);
                        method.setAccessible(true);
                        getMethod = method;
                        lookupDone = true;
                    } else {
                        method = getMethod;
                    }
                }
            }
            if (method == null) {
                return "";
            }
            Object value = method.invoke(null, key);
            return value instanceof String ? (String) value : "";
        } catch (Throwable ignored) {
            synchronized (SystemProperties.class) {
                lookupDone = true;
                getMethod = null;
            }
            return "";
        }
    }

    public static String get(String key) {
        return getProp(key);
    }

    public static String get(String key, String def) {
        String value = getProp(key);
        return value == null || value.isEmpty() ? def : value;
    }

    public static boolean getBoolean(String key, boolean def) {
        String value = getProp(key);
        if (value == null || value.isEmpty()) {
            return def;
        }
        return "1".equals(value)
                || "y".equalsIgnoreCase(value)
                || "yes".equalsIgnoreCase(value)
                || "on".equalsIgnoreCase(value)
                || "true".equalsIgnoreCase(value);
    }

    public static int getInt(String key, int def) {
        String value = getProp(key);
        if (value == null || value.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(value, 10);
        } catch (NumberFormatException ignored) {
            return def;
        }
    }
}
