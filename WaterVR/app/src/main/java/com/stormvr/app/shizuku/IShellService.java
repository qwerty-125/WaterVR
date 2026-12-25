package com.stormvr.app.shizuku;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface IShellService extends IInterface {
    public static final String DESCRIPTOR = "com.stormvr.app.shizuku.IShellService";

    void destroy() throws RemoteException;

    String[] exec(String[] strArr, long j) throws RemoteException;

    String helper(String str) throws RemoteException;

    void helperSend(String str) throws RemoteException;

    public static class Default implements IShellService {
        @Override // com.stormvr.app.shizuku.IShellService
        public void destroy() throws RemoteException {
        }

        @Override // com.stormvr.app.shizuku.IShellService
        public String[] exec(String[] argv, long timeoutMs) throws RemoteException {
            return null;
        }

        @Override // com.stormvr.app.shizuku.IShellService
        public String helper(String line) throws RemoteException {
            return null;
        }

        @Override // com.stormvr.app.shizuku.IShellService
        public void helperSend(String line) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IShellService {
        static final int TRANSACTION_destroy = 16777115;
        static final int TRANSACTION_exec = 2;
        static final int TRANSACTION_helper = 3;
        static final int TRANSACTION_helperSend = 4;

        public Stub() {
            attachInterface(this, IShellService.DESCRIPTOR);
        }

        public static IShellService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IShellService.DESCRIPTOR);
            if (iin != null && (iin instanceof IShellService)) {
                return (IShellService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IShellService.DESCRIPTOR);
            }
            switch (code) {
                case 1598968902:
                    reply.writeString(IShellService.DESCRIPTOR);
                    return true;
                default:
                    switch (code) {
                        case 2:
                            String[] _arg0 = data.createStringArray();
                            long _arg1 = data.readLong();
                            String[] _result = exec(_arg0, _arg1);
                            reply.writeNoException();
                            reply.writeStringArray(_result);
                            return true;
                        case 3:
                            String _arg2 = data.readString();
                            String _result2 = helper(_arg2);
                            reply.writeNoException();
                            reply.writeString(_result2);
                            return true;
                        case 4:
                            String _arg3 = data.readString();
                            helperSend(_arg3);
                            return true;
                        case 16777115:
                            destroy();
                            reply.writeNoException();
                            return true;
                        default:
                            return super.onTransact(code, data, reply, flags);
                    }
            }
        }

        private static class Proxy implements IShellService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IShellService.DESCRIPTOR;
            }

            @Override // com.stormvr.app.shizuku.IShellService
            public void destroy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellService.DESCRIPTOR);
                    this.mRemote.transact(16777115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.stormvr.app.shizuku.IShellService
            public String[] exec(String[] argv, long timeoutMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellService.DESCRIPTOR);
                    _data.writeStringArray(argv);
                    _data.writeLong(timeoutMs);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.stormvr.app.shizuku.IShellService
            public String helper(String line) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellService.DESCRIPTOR);
                    _data.writeString(line);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.stormvr.app.shizuku.IShellService
            public void helperSend(String line) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellService.DESCRIPTOR);
                    _data.writeString(line);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
