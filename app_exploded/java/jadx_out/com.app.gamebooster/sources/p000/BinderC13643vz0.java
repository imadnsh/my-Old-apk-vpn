package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.Objects;

/* renamed from: vz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BinderC13643vz0 extends Binder implements InterfaceC9650Sm0 {

    /* renamed from: a */
    public final C8265ut f59437a;

    /* renamed from: b */
    public final /* synthetic */ C1306Te f59438b;

    public BinderC13643vz0(C1306Te c1306Te, C8265ut c8265ut) {
        this.f59438b = c1306Te;
        attachInterface(this, InterfaceC9650Sm0.f14117a9);
        this.f59437a = c8265ut;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long clearCallingIdentity;
        String str = InterfaceC9650Sm0.f14117a9;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        C8265ut c8265ut = this.f59437a;
        C1306Te c1306Te = this.f59438b;
        if (i == 1) {
            String readString = parcel.readString();
            Objects.requireNonNull(readString);
            c1306Te.m7051l(c8265ut);
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                c8265ut.m35005a(readString);
                return true;
            } finally {
            }
        }
        if (i != 2) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int readInt = parcel.readInt();
        String readString2 = parcel.readString();
        Objects.requireNonNull(readString2);
        c1306Te.m7051l(c8265ut);
        clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            c1306Te.m7045f(c8265ut, readInt, readString2);
            return true;
        } finally {
        }
    }
}
