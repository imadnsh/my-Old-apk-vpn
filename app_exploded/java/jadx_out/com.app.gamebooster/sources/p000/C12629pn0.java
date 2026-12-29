package p000;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: pn0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12629pn0 implements InterfaceC12792qn0 {

    /* renamed from: a */
    public IBinder f55076a;

    @Override // p000.InterfaceC12792qn0
    /* renamed from: a */
    public final void mo4617a(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
            obtain.writeStringArray(strArr);
            this.f55076a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f55076a;
    }
}
