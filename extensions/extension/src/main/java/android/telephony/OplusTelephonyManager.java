package android.telephony;

import android.content.Context;

/** Minimal ColorOS telephony compatibility backed by Android's standard TelephonyManager. */
public class OplusTelephonyManager {
    private final Context context;

    private OplusTelephonyManager(Context context) {
        Context app = context != null ? context.getApplicationContext() : null;
        this.context = app != null ? app : context;
    }

    public static OplusTelephonyManager getInstance(Context context) {
        return new OplusTelephonyManager(context);
    }

    public String getCellIdentityOperator(int slotIndex) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager base =
                    (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (base == null) {
                return null;
            }
            TelephonyManager manager = base;
            try {
                int subId = OplusOSTelephonyManager.oplusgetSubId(context, slotIndex);
                if (subId >= 0) {
                    manager = base.createForSubscriptionId(subId);
                }
            } catch (Throwable ignored) {
            }
            String operator = manager.getNetworkOperator();
            if (operator == null || operator.isEmpty()) {
                return null;
            }
            return operator;
        } catch (Throwable ignored) {
            return null;
        }
    }
}
