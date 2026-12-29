package p000;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: ao2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ComponentCallbacks2C10185ao2 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final LinkedHashMap f21534a;

    /* renamed from: b */
    public final InterfaceC10348bo2 f21535b;

    public ComponentCallbacks2C10185ao2(InterfaceC10348bo2 interfaceC10348bo2) {
        AbstractC10379bz0.m10865q(interfaceC10348bo2, "viewManagerResolver");
        this.f21534a = new LinkedHashMap();
        this.f21535b = interfaceC10348bo2;
    }

    /* renamed from: a */
    public final synchronized ViewManager m10469a(String str) {
        try {
            AbstractC10379bz0.m10865q(str, "className");
            ViewManager viewManager = (ViewManager) this.f21534a.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String concat = "RCT".concat(str);
            ViewManager viewManager2 = (ViewManager) this.f21534a.get(concat);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.f21535b == null) {
                throw new IllegalViewOperationException("No ViewManager found for class ".concat(str));
            }
            ViewManager m10470b = m10470b(str);
            if (m10470b != null) {
                return m10470b;
            }
            ViewManager m10470b2 = m10470b(concat);
            if (m10470b2 != null) {
                return m10470b2;
            }
            throw new IllegalViewOperationException("Can't find ViewManager '" + str + "' nor '" + concat + "' in ViewManagerRegistry, existing names are: " + this.f21535b.mo7148x());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final ViewManager m10470b(String str) {
        InterfaceC10348bo2 interfaceC10348bo2 = this.f21535b;
        ViewManager mo7109G = interfaceC10348bo2 != null ? interfaceC10348bo2.mo7109G(str) : null;
        if (mo7109G != null) {
            this.f21534a.put(str, mo7109G);
        }
        return mo7109G;
    }

    /* renamed from: c */
    public final void m10471c() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f21534a.values());
        }
        PQ1 pq1 = new PQ1(1, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            pq1.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new RunnableC10740eA1(pq1, 29));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f21534a.values());
        }
        PQ1 pq1 = new PQ1(2, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            pq1.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Zn2(pq1, 0));
        }
    }

    public ComponentCallbacks2C10185ao2(List list) {
        AbstractC10379bz0.m10865q(list, "viewManagerList");
        List list2 = list;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (Object obj : list2) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.f21534a = AbstractC10949fW0.m29450w0(linkedHashMap);
        this.f21535b = null;
    }
}
