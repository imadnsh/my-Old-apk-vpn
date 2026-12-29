package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: QI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractServiceConnectionC1087QI implements ServiceConnection {
    private Context mApplicationContext;

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC11482im0 interfaceC11482im0;
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i = AbstractBinderC11319hm0.f46585a;
        if (iBinder == null) {
            interfaceC11482im0 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC11482im0.f47305Y8);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11482im0)) {
                C11156gm0 c11156gm0 = new C11156gm0();
                c11156gm0.f45815a = iBinder;
                interfaceC11482im0 = c11156gm0;
            } else {
                interfaceC11482im0 = (InterfaceC11482im0) queryLocalInterface;
            }
        }
        onCustomTabsServiceConnected(componentName, new C1020PI(interfaceC11482im0, componentName));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
