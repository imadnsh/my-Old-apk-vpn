package p000;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: Vm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9812Vm0 implements InterfaceC9920Xm0 {

    /* renamed from: a */
    public IBinder f16471a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f16471a;
    }

    /* renamed from: f */
    public final InterfaceC9596Rm0 m7743f() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9920Xm0.f17987d9);
            this.f16471a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return AbstractBinderC9542Qm0.m6095f(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public final InterfaceC9596Rm0 m7744g(InterfaceC9704Tm0 interfaceC9704Tm0) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9920Xm0.f17987d9);
            obtain.writeLong(0L);
            obtain.writeStrongInterface(interfaceC9704Tm0);
            this.f16471a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return AbstractBinderC9542Qm0.m6095f(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: h */
    public final InterfaceC9596Rm0 m7745h() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9920Xm0.f17987d9);
            obtain.writeLong(0L);
            this.f16471a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return AbstractBinderC9542Qm0.m6095f(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
