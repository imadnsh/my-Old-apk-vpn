package p000;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* renamed from: N8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ComponentCallbacks2C0878N8 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final /* synthetic */ Configuration f9933a;

    /* renamed from: b */
    public final /* synthetic */ C9876Wr0 f9934b;

    public ComponentCallbacks2C0878N8(Configuration configuration, C9876Wr0 c9876Wr0) {
        this.f9933a = configuration;
        this.f9934b = c9876Wr0;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f9933a;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f9934b.f17215a.entrySet().iterator();
        while (it.hasNext()) {
            C9768Ur0 c9768Ur0 = (C9768Ur0) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c9768Ur0 == null || Configuration.needNewResources(updateFrom, c9768Ur0.f15769b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f9934b.f17215a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.f9934b.f17215a.clear();
    }
}
