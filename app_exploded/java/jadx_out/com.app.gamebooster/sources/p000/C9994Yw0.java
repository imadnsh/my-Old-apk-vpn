package p000;

import android.view.View;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: Yw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9994Yw0 implements InterfaceC9255Ld1, LifecycleEventListener {

    /* renamed from: d */
    public static boolean f18919d;

    /* renamed from: e */
    public static boolean f18920e;

    /* renamed from: a */
    public static final C9994Yw0 f18916a = new C9994Yw0();

    /* renamed from: b */
    public static final HashSet f18917b = new HashSet();

    /* renamed from: c */
    public static WeakReference f18918c = new WeakReference(null);

    /* renamed from: f */
    public static final boolean f18921f = true;

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        AbstractC10379bz0.m10865q(view, "v");
        Qt2 m35851k = f18921f ? AbstractC13935xn2.m35851k(view, qt2) : qt2;
        AbstractC10379bz0.m10862n(m35851k);
        Iterator it = f18917b.iterator();
        while (it.hasNext()) {
            m35851k = ((InterfaceC9255Ld1) it.next()).mo1405j(view, qt2);
            AbstractC10379bz0.m10864p(m35851k, "onApplyWindowInsets(...)");
        }
        return m35851k;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        View view = (View) f18918c.get();
        if (f18919d && view != null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33424m(view, null);
            f18919d = false;
            f18918c.clear();
        }
        f18920e = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }
}
