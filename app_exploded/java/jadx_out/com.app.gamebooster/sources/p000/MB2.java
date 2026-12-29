package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class MB2 implements XB2, IInterface {

    /* renamed from: a */
    public final IBinder f9215a;

    public MB2(IBinder iBinder) {
        this.f9215a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9215a;
    }

    @Override // p000.XB2
    /* renamed from: c */
    public final void mo4675c(String str, Bundle bundle, BinderC12377oC2 binderC12377oC2) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        obtain.writeString(str);
        int i = HB2.f5550a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(binderC12377oC2);
        try {
            this.f9215a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
