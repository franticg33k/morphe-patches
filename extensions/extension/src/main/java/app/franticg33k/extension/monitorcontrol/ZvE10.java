package app.franticg33k.extension.monitorcontrol;

import android.util.Log;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Helpers for the Monitor &amp; Control ZV-E10 patch. The app is R8-minified, so nothing here names an
 * app class: fields are found by TYPE (each target class has exactly one field of the type asked for)
 * and the one app class that is needed is passed in by name from the patch, which resolved it from
 * bytecode. A lookup that fails logs and leaves the app on its stock behaviour.
 */
@SuppressWarnings("unused")
public final class ZvE10 {
    private static final String TAG = "ZVPATCH";

    private ZvE10() {}

    private static Field fieldOfType(Class<?> c, Class<?> type) {
        Field found = null;
        for (Field f : c.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers()) || f.getType() != type) continue;
            if (found != null) throw new IllegalStateException(c.getName() + ": more than one " + type.getName());
            found = f;
        }
        if (found == null) throw new IllegalStateException(c.getName() + ": no " + type.getName());
        found.setAccessible(true);
        return found;
    }

    /**
     * The display-string service (obfuscated, generic holder) keeps its result in its single
     * {@code Object} field. The stock path fills it from SDIO_GetDisplayStringList; when the camera
     * does not offer that operation the request is skipped, and the service must still hold an
     * empty map or the connect step that reads it gets null.
     */
    public static void publishEmptyDisplayStrings(Object service) {
        try {
            Field f = fieldOfType(service.getClass(), Object.class);
            if (f.get(service) == null) f.set(service, new LinkedHashMap<Object, Object>());
        } catch (Throwable t) {
            Log.w(TAG, "publishEmptyDisplayStrings failed", t);
        }
    }

    /**
     * White-balance presets without artwork (Flash, Fluorescent, C.Temp, Custom) map to icon id 0;
     * the wheel picker then asks Resources for drawable #0x0 and crashes. Called from the picker row
     * constructor with the icon id it was given; 0 becomes "no icon", which the picker already
     * handles by drawing text only.
     */
    public static Integer iconOrNull(Integer icon) {
        return icon != null && icon == 0 ? null : icon;
    }

    private static Class<?> movieModesOf;
    private static Set<?> movieModes;

    /**
     * True when {@code mode} (the app's decoded Exposure Program Mode enum value) is a still-image
     * mode. "Movie" is the app's own definition: the largest static {@code EnumSet} of that enum that
     * contains Movie Recording(P) - the set the app itself uses to decide whether to show its
     * still-mode overlay. Null, "Undefined" (the decode of an unknown value) or any lookup failure
     * answers false, i.e. leave the stock behaviour alone.
     */
    public static boolean isStillMode(Object mode) {
        try {
            if (!(mode instanceof Enum)) return false;
            Enum<?> e = (Enum<?>) mode;
            if (is(e, "Undefined")) return false;
            Set<?> movie = movieSet(e.getDeclaringClass());
            return movie != null && !movie.contains(mode);
        } catch (Throwable t) {
            Log.w(TAG, "isStillMode failed", t);
            return false;
        }
    }

    private static boolean is(Enum<?> e, String n) {
        return n.equals(e.name()) || n.equals(String.valueOf(e));
    }

    private static synchronized Set<?> movieSet(Class<?> c) throws IllegalAccessException {
        if (c == movieModesOf) return movieModes;
        Object probe = null;
        for (Object o : c.getEnumConstants()) {
            Enum<?> e = (Enum<?>) o;
            if (is(e, "MovieRecordingP") || is(e, "Movie Recording(P)")) probe = e;
        }
        Set<?> best = null;
        if (probe != null) {
            for (Field f : c.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers()) || !Set.class.isAssignableFrom(f.getType())) continue;
                f.setAccessible(true);
                Set<?> s = (Set<?>) f.get(null);
                if (s != null && s.contains(probe) && (best == null || s.size() > best.size())) best = s;
            }
        }
        if (best == null) Log.w(TAG, c.getName() + ": no movie-mode set found; record button left stock");
        movieModesOf = c;
        movieModes = best;
        return best;
    }

    /**
     * Live view only starts when LiveView Status is already "enabled" at the moment the player asks
     * for frames. The ZV-E10 reports "not enabled" first and "enabled" about a second later, so the
     * download timer never starts. Called after each status change with the poller; redoes what the
     * stock request path does: cancel the old timer, schedule the frame download at the poller's
     * own period.
     *
     * @param taskClass the poller's TimerTask class, resolved by the patch; it is built with (1, poller)
     */
    public static void restartDownloadTimer(Object poller, String taskClass) {
        try {
            synchronized (poller) {
                Class<?> c = poller.getClass();
                Field timerField = fieldOfType(c, Timer.class);
                Field periodField = fieldOfType(c, long.class);
                Timer old = (Timer) timerField.get(poller);
                if (old != null) {
                    old.cancel();
                    old.purge();
                }
                Constructor<?> ctor = Class.forName(taskClass, true, c.getClassLoader())
                        .getDeclaredConstructor(int.class, Object.class);
                ctor.setAccessible(true);
                TimerTask task = (TimerTask) ctor.newInstance(1, poller);
                Timer timer = new Timer();
                timerField.set(poller, timer);
                timer.schedule(task, 0L, periodField.getLong(poller));
            }
        } catch (Throwable t) {
            Log.w(TAG, "restartDownloadTimer failed", t);
        }
    }
}
