package com.oplus.app;

import android.os.RemoteException;

/** Minimal ColorOS freeze-protection callback interface. */
public interface IOplusProtectConnection {
    void onError(int code) throws RemoteException;

    void onSuccess() throws RemoteException;

    void onTimeout() throws RemoteException;

    class Stub implements IOplusProtectConnection {
        public Stub() {
        }

        @Override
        public void onError(int code) throws RemoteException {
        }

        @Override
        public void onSuccess() throws RemoteException {
        }

        @Override
        public void onTimeout() throws RemoteException {
        }
    }
}
