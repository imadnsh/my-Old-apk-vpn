package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000.AbstractC8323vk;
import p000.C13740wd0;
import p000.InterfaceC11781kd0;
import p000.InterfaceC11944ld0;

/* renamed from: androidx.fragment.app.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1830w implements InterfaceC11944ld0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1831x f21027a;

    public C1830w(AbstractC1831x abstractC1831x) {
        this.f21027a = abstractC1831x;
    }

    @Override // p000.InterfaceC11944ld0
    /* renamed from: a */
    public final boolean mo9802a(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean m9860V;
        boolean m9841M = AbstractC1831x.m9841M(2);
        AbstractC1831x abstractC1831x = this.f21027a;
        if (m9841M) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + abstractC1831x.f21044a);
        }
        if (abstractC1831x.f21047d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            m9860V = false;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        } else {
            C1808a c1808a = (C1808a) AbstractC8323vk.m35196g(1, abstractC1831x.f21047d);
            abstractC1831x.f21051h = c1808a;
            Iterator it = c1808a.f60475a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) it.next()).f59827b;
                if (abstractComponentCallbacksC1822o != null) {
                    abstractComponentCallbacksC1822o.mTransitioning = true;
                }
            }
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            m9860V = abstractC1831x.m9860V(arrayList3, arrayList4, null, -1, 0);
        }
        if (!abstractC1831x.f21057n.isEmpty() && arrayList3.size() > 0) {
            ((Boolean) arrayList4.get(arrayList3.size() - 1)).getClass();
            LinkedHashSet<AbstractComponentCallbacksC1822o> linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(AbstractC1831x.m9840H((C1808a) it2.next()));
            }
            Iterator it3 = abstractC1831x.f21057n.iterator();
            while (it3.hasNext()) {
                InterfaceC11781kd0 interfaceC11781kd0 = (InterfaceC11781kd0) it3.next();
                for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 : linkedHashSet) {
                    interfaceC11781kd0.getClass();
                }
            }
        }
        return m9860V;
    }
}
