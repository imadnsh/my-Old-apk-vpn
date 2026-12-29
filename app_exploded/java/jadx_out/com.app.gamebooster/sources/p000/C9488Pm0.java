package p000;

import android.content.res.AssetFileDescriptor;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: Pm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9488Pm0 implements InterfaceC9596Rm0 {

    /* renamed from: a */
    public IBinder f11870a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11870a;
    }

    /* renamed from: f */
    public final void m5690f() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9596Rm0.f13340Z8);
            this.f11870a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public final void m5691g(String str, BinderC13643vz0 binderC13643vz0) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9596Rm0.f13340Z8);
            obtain.writeString(str);
            obtain.writeStrongInterface(binderC13643vz0);
            this.f11870a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: h */
    public final void m5692h(AssetFileDescriptor assetFileDescriptor, BinderC13806wz0 binderC13806wz0) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9596Rm0.f13340Z8);
            obtain.writeTypedObject(assetFileDescriptor, 0);
            obtain.writeStrongInterface(binderC13806wz0);
            this.f11870a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
