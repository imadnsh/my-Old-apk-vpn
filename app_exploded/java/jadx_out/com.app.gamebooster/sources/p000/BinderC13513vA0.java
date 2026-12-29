package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: vA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BinderC13513vA0 extends Binder implements InterfaceC9704Tm0 {

    /* renamed from: a */
    public final /* synthetic */ C13676wA0 f58883a;

    public BinderC13513vA0(C13676wA0 c13676wA0) {
        this.f58883a = c13676wA0;
        attachInterface(this, InterfaceC9704Tm0.f14984b9);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = InterfaceC9704Tm0.f14984b9;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 2) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int readInt = parcel.readInt();
        String readString = parcel.readString();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.f58883a.m35330h(new C0383Fr(readInt, readString));
            Binder.restoreCallingIdentity(clearCallingIdentity);
            parcel2.writeNoException();
            return true;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }
}
