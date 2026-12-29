package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O21 extends Binder implements InterfaceC13118sn0 {

    /* renamed from: b */
    public static final /* synthetic */ int f10607b = 0;

    /* renamed from: a */
    public final /* synthetic */ MultiInstanceInvalidationService f10608a;

    public O21(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f10608a = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: b */
    public final int mo5110b(InterfaceC12792qn0 interfaceC12792qn0, String str) {
        AbstractC10379bz0.m10865q(interfaceC12792qn0, "callback");
        int i = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f10608a;
        synchronized (multiInstanceInvalidationService.f21492c) {
            try {
                int i2 = multiInstanceInvalidationService.f21490a + 1;
                multiInstanceInvalidationService.f21490a = i2;
                if (multiInstanceInvalidationService.f21492c.register(interfaceC12792qn0, Integer.valueOf(i2))) {
                    multiInstanceInvalidationService.f21491b.put(Integer.valueOf(i2), str);
                    i = i2;
                } else {
                    multiInstanceInvalidationService.f21490a--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: d */
    public final void mo5111d(int i, String[] strArr) {
        AbstractC10379bz0.m10865q(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f10608a;
        synchronized (multiInstanceInvalidationService.f21492c) {
            String str = (String) multiInstanceInvalidationService.f21491b.get(Integer.valueOf(i));
            if (str == null) {
                AbstractC6925S.m30769z("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.f21492c.beginBroadcast();
            for (int i2 = 0; i2 < beginBroadcast; i2++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f21492c.getBroadcastCookie(i2);
                    AbstractC10379bz0.m10863o(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f21491b.get(num);
                    if (i != intValue && str.equals(str2)) {
                        try {
                            ((InterfaceC12792qn0) multiInstanceInvalidationService.f21492c.getBroadcastItem(i2)).mo4617a(strArr);
                        } catch (RemoteException e) {
                            AbstractC6925S.m30742A("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                } finally {
                    multiInstanceInvalidationService.f21492c.finishBroadcast();
                }
            }
        }
    }

    @Override // p000.InterfaceC13118sn0
    /* renamed from: e */
    public final void mo5112e(InterfaceC12792qn0 interfaceC12792qn0, int i) {
        AbstractC10379bz0.m10865q(interfaceC12792qn0, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f10608a;
        synchronized (multiInstanceInvalidationService.f21492c) {
            multiInstanceInvalidationService.f21492c.unregister(interfaceC12792qn0);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        InterfaceC12792qn0 interfaceC12792qn0 = null;
        InterfaceC12792qn0 interfaceC12792qn02 = null;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC12792qn0)) {
                    C12629pn0 c12629pn0 = new C12629pn0();
                    c12629pn0.f55076a = readStrongBinder;
                    interfaceC12792qn0 = c12629pn0;
                } else {
                    interfaceC12792qn0 = (InterfaceC12792qn0) queryLocalInterface;
                }
            }
            int mo5110b = mo5110b(interfaceC12792qn0, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(mo5110b);
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            mo5111d(parcel.readInt(), parcel.createStringArray());
            return true;
        }
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC12792qn0)) {
                C12629pn0 c12629pn02 = new C12629pn0();
                c12629pn02.f55076a = readStrongBinder2;
                interfaceC12792qn02 = c12629pn02;
            } else {
                interfaceC12792qn02 = (InterfaceC12792qn0) queryLocalInterface2;
            }
        }
        mo5112e(interfaceC12792qn02, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
