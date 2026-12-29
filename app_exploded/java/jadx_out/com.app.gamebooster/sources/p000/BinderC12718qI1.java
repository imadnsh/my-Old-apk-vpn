package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: qI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BinderC12718qI1 extends Binder implements InterfaceC9870Wo0 {

    /* renamed from: b */
    public static final /* synthetic */ int f55427b = 0;

    /* renamed from: a */
    public final /* synthetic */ C12881rI1 f55428a;

    public BinderC12718qI1(C12881rI1 c12881rI1) {
        this.f55428a = c12881rI1;
        attachInterface(this, InterfaceC9870Wo0.f17193e9);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = InterfaceC9870Wo0.f17193e9;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        this.f55428a.mo9368a(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }
}
