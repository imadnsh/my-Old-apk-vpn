package p000;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.facebook.react.bridge.MemoryPressureListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: D9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ComponentCallbacks2C0209D9 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final /* synthetic */ int f2469a = 0;

    /* renamed from: b */
    public final Object f2470b;

    public ComponentCallbacks2C0209D9(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f2470b = new CopyOnWriteArrayList();
        context.getApplicationContext().registerComponentCallbacks(this);
    }

    /* renamed from: a */
    private final void m1470a(Configuration configuration) {
    }

    /* renamed from: b */
    private final void m1471b() {
    }

    /* renamed from: c */
    private final void m1472c() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.f2469a) {
            case 0:
                break;
            default:
                AbstractC10379bz0.m10865q(configuration, "newConfig");
                break;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        int i = this.f2469a;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        switch (this.f2469a) {
            case 0:
                if (i >= 40) {
                    ((C0337F9) this.f2470b).getClass();
                    break;
                }
                break;
            default:
                Iterator it = ((CopyOnWriteArrayList) this.f2470b).iterator();
                AbstractC10379bz0.m10864p(it, "iterator(...)");
                while (it.hasNext()) {
                    ((MemoryPressureListener) it.next()).handleMemoryPressure(i);
                }
                break;
        }
    }

    public ComponentCallbacks2C0209D9(C0337F9 c0337f9) {
        this.f2470b = c0337f9;
    }
}
