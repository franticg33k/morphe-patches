package android.telephony;

import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.reflect.Method;

/**
 * Minimal ColorOS multi-SIM telephony compatibility backed by Android's standard
 * TelephonyManager and SubscriptionManager.
 */
public class OplusOSTelephonyManager {
    private final Context context;

    private OplusOSTelephonyManager(Context context) {
        Context app = context != null ? context.getApplicationContext() : null;
        this.context = app != null ? app : context;
    }

    public static OplusOSTelephonyManager getDefault(Context context) {
        return new OplusOSTelephonyManager(context);
    }

    public static int oplusgetSubId(Context context, int slotIndex) {
        if (context == null || slotIndex < 0) {
            return -1;
        }
        Context app = context.getApplicationContext();
        if (app == null) {
            app = context;
        }
        try {
            Object service = app.getSystemService("telephony_subscription_service");
            if (service != null) {
                try {
                    Method method =
                            service.getClass().getMethod("getSubscriptionIds", int.class);
                    Object result = method.invoke(service, slotIndex);
                    if (result instanceof int[]) {
                        int[] ids = (int[]) result;
                        if (ids.length > 0) {
                            return ids[0];
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            if (slotIndex == 0) {
                return SubscriptionManager.getDefaultSubscriptionId();
            }
        } catch (Throwable ignored) {
        }
        return -1;
    }

    private TelephonyManager getTelephonyManager() {
        if (context == null) {
            return null;
        }
        try {
            return (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private TelephonyManager getTelephonyManagerForSlot(int slotIndex) {
        TelephonyManager base = getTelephonyManager();
        if (base == null) {
            return null;
        }
        try {
            int subId = oplusgetSubId(context, slotIndex);
            if (subId >= 0) {
                return base.createForSubscriptionId(subId);
            }
        } catch (Throwable ignored) {
        }
        return base;
    }

    public String getSubscriberIdGemini(int slotIndex) {
        TelephonyManager manager = getTelephonyManagerForSlot(slotIndex);
        if (manager == null) {
            return "";
        }
        try {
            String value = manager.getSubscriberId();
            return value != null ? value : "";
        } catch (Throwable ignored) {
            return "";
        }
    }

    public String getLine1NumberGemini(int slotIndex) {
        TelephonyManager manager = getTelephonyManagerForSlot(slotIndex);
        if (manager == null) {
            return "";
        }
        try {
            String value = manager.getLine1Number();
            return value != null ? value : "";
        } catch (Throwable ignored) {
            return "";
        }
    }

    public int getSimStateGemini(int slotIndex) {
        TelephonyManager manager = getTelephonyManager();
        if (manager == null || slotIndex < 0) {
            return TelephonyManager.SIM_STATE_UNKNOWN;
        }
        try {
            return manager.getSimState(slotIndex);
        } catch (Throwable ignored) {
            return TelephonyManager.SIM_STATE_UNKNOWN;
        }
    }

    public boolean hasIccCardGemini(int slotIndex) {
        try {
            int state = getSimStateGemini(slotIndex);
            if (state == TelephonyManager.SIM_STATE_ABSENT
                    || state == TelephonyManager.SIM_STATE_UNKNOWN) {
                TelephonyManager manager = getTelephonyManager();
                return manager != null && manager.hasIccCard();
            }
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public int getCallStateGemini(int slotIndex) {
        TelephonyManager manager = getTelephonyManagerForSlot(slotIndex);
        if (manager == null) {
            return TelephonyManager.CALL_STATE_IDLE;
        }
        try {
            Method method = manager.getClass().getMethod("getCallState", int.class);
            Object value = method.invoke(manager, slotIndex);
            if (value instanceof Integer) {
                return (Integer) value;
            }
        } catch (Throwable ignored) {
        }
        try {
            return manager.getCallState();
        } catch (Throwable ignored) {
            return TelephonyManager.CALL_STATE_IDLE;
        }
    }
}
