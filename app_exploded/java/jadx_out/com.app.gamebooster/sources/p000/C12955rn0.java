package p000;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: rn0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12955rn0 implements InterfaceC13118sn0 {

    /* renamed from: a */
    public IBinder f56456a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f56456a;
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: b */
    public final int mo5110b(InterfaceC12792qn0 interfaceC12792qn0, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            obtain.writeStrongInterface(interfaceC12792qn0);
            obtain.writeString(str);
            this.f56456a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: d */
    public final void mo5111d(int i, String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            obtain.writeInt(i);
            obtain.writeStringArray(strArr);
            this.f56456a.transact(3, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: e */
    public final void mo5112e(InterfaceC12792qn0 interfaceC12792qn0, int i) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
            obtain.writeStrongInterface(interfaceC12792qn0);
            obtain.writeInt(i);
            this.f56456a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
