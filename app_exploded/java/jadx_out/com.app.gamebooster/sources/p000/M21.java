package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class M21 extends Binder implements InterfaceC12792qn0 {

    /* renamed from: a */
    public final /* synthetic */ C13734wb0 f9142a;

    public M21(C13734wb0 c13734wb0) {
        this.f9142a = c13734wb0;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationCallback");
    }

    @Override // p000.InterfaceC12792qn0
    /* renamed from: a */
    public final void mo4617a(String[] strArr) {
        AbstractC10379bz0.m10865q(strArr, "tables");
        C13734wb0 c13734wb0 = this.f9142a;
        ((Executor) c13734wb0.f59802d).execute(new RunnableC10383c01(1, c13734wb0, strArr));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationCallback");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        mo4617a(parcel.createStringArray());
        return true;
    }
}
