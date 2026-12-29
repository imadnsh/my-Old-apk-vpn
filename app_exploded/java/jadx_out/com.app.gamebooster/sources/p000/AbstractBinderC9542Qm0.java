package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: Qm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractBinderC9542Qm0 extends Binder implements InterfaceC9596Rm0 {
    /* renamed from: f */
    public static InterfaceC9596Rm0 m6095f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC9596Rm0.f13340Z8);
        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC9596Rm0)) {
            return (InterfaceC9596Rm0) queryLocalInterface;
        }
        C9488Pm0 c9488Pm0 = new C9488Pm0();
        c9488Pm0.f11870a = iBinder;
        return c9488Pm0;
    }
}
