package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N21 implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ int f9840a;

    /* renamed from: b */
    public final /* synthetic */ Object f9841b;

    public /* synthetic */ N21(Object obj, int i) {
        this.f9840a = i;
        this.f9841b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IInterface iInterface;
        int i = this.f9840a;
        Object obj = this.f9841b;
        switch (i) {
            case 0:
                AbstractC10379bz0.m10865q(componentName, "name");
                AbstractC10379bz0.m10865q(iBinder, "service");
                C13734wb0 c13734wb0 = (C13734wb0) obj;
                int i2 = O21.f10607b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC13118sn0)) {
                    C12955rn0 c12955rn0 = new C12955rn0();
                    c12955rn0.f56456a = iBinder;
                    iInterface = c12955rn0;
                } else {
                    iInterface = (InterfaceC13118sn0) queryLocalInterface;
                }
                c13734wb0.f59805g = iInterface;
                ((Executor) c13734wb0.f59802d).execute((K21) c13734wb0.f59809k);
                break;
            case 1:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(componentName)));
                }
                ((GB2) obj).m2507c(new RunnableC11357hy2(13, this, iBinder));
                break;
            case 2:
                C13358uC2 c13358uC2 = (C13358uC2) obj;
                c13358uC2.f58285b.m33171c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                c13358uC2.m34856a().post(new VB2(this, iBinder));
                break;
            default:
                C13847xC2 c13847xC2 = (C13847xC2) obj;
                c13847xC2.f60217b.m34518a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                c13847xC2.m35670a().post(new C13195tC2(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f9840a) {
            case 0:
                AbstractC10379bz0.m10865q(componentName, "name");
                C13734wb0 c13734wb0 = (C13734wb0) this.f9841b;
                ((Executor) c13734wb0.f59802d).execute((K21) c13734wb0.f59810l);
                c13734wb0.f59805g = null;
                break;
            case 1:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(componentName)));
                }
                ((GB2) this.f9841b).m2507c(new K82(this, 16));
                break;
            case 2:
                C13358uC2 c13358uC2 = (C13358uC2) this.f9841b;
                c13358uC2.f58285b.m33171c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                c13358uC2.m34856a().post(new C11888lC2(this, 1));
                break;
            default:
                C13847xC2 c13847xC2 = (C13847xC2) this.f9841b;
                c13847xC2.f60217b.m34518a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                c13847xC2.m35670a().post(new C12543pC2(this, 1));
                break;
        }
    }
}
