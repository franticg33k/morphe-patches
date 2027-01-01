package android.content.pm;

import android.content.Context;
import android.os.RemoteException;
import com.oplus.content.OplusRemovableAppInfo;

/** Minimal ColorOS package-manager compatibility; removable-app metadata is unavailable. */
public class OplusPackageManager {
    private OplusPackageManager() {
    }

    public static OplusPackageManager getOplusPackageManager(Context context) {
        return new OplusPackageManager();
    }

    public OplusRemovableAppInfo getRemovableAppInfo(String packageName)
            throws RemoteException {
        return null;
    }
}
