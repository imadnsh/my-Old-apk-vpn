package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.AbstractC9309Md1;
import p000.C13740wd0;
import p000.C8192tl;
import p000.InterfaceC11781kd0;
import p000.RunnableC1027PP;
import p000.XX1;
import p000.YY1;

/* renamed from: androidx.fragment.app.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1829v extends AbstractC9309Md1 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1831x f21026a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1829v(AbstractC1831x abstractC1831x) {
        super(false);
        this.f21026a = abstractC1831x;
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackCancelled() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractC1831x abstractC1831x = this.f21026a;
        if (m9841M) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + abstractC1831x);
        }
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + abstractC1831x.f21051h);
        }
        C1808a c1808a = abstractC1831x.f21051h;
        if (c1808a != null) {
            c1808a.f20965s = false;
            c1808a.m9805g();
            abstractC1831x.f21051h.m35813d(true, new RunnableC1027PP(abstractC1831x, 16));
            abstractC1831x.f21051h.m9806h(false, true);
            abstractC1831x.f21052i = true;
            abstractC1831x.m9898z(true);
            abstractC1831x.m9849G();
            abstractC1831x.f21052i = false;
            abstractC1831x.f21051h = null;
        }
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackPressed() {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractC1831x abstractC1831x = this.f21026a;
        if (m9841M) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + abstractC1831x);
        }
        C1829v c1829v = abstractC1831x.f21053j;
        ArrayList arrayList = abstractC1831x.f21057n;
        abstractC1831x.f21052i = true;
        abstractC1831x.m9898z(true);
        abstractC1831x.f21052i = false;
        if (abstractC1831x.f21051h == null) {
            if (c1829v.isEnabled()) {
                if (AbstractC1831x.m9841M(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                abstractC1831x.m9858T();
                return;
            } else {
                if (AbstractC1831x.m9841M(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                abstractC1831x.f21050g.m7372d();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1831x.m9840H(abstractC1831x.f21051h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC11781kd0 interfaceC11781kd0 = (InterfaceC11781kd0) it.next();
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    ((YY1) interfaceC11781kd0).m8639z((AbstractComponentCallbacksC1822o) it2.next());
                }
            }
        }
        Iterator it3 = abstractC1831x.f21051h.f60475a.iterator();
        while (it3.hasNext()) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) it3.next()).f59827b;
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.mTransitioning = false;
            }
        }
        Iterator it4 = abstractC1831x.m9875f(new ArrayList(Collections.singletonList(abstractC1831x.f21051h)), 0, 1).iterator();
        while (it4.hasNext()) {
            C1815h c1815h = (C1815h) it4.next();
            ArrayList arrayList2 = c1815h.f21006c;
            if (AbstractC1831x.m9841M(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            c1815h.m9829m(arrayList2);
            c1815h.m9822c(arrayList2);
        }
        Iterator it5 = abstractC1831x.f21051h.f60475a.iterator();
        while (it5.hasNext()) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = ((C13740wd0) it5.next()).f59827b;
            if (abstractComponentCallbacksC1822o2 != null && abstractComponentCallbacksC1822o2.mContainer == null) {
                abstractC1831x.m9877g(abstractComponentCallbacksC1822o2).m9777k();
            }
        }
        abstractC1831x.f21051h = null;
        abstractC1831x.m9881i0();
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + c1829v.isEnabled() + " for  FragmentManager " + abstractC1831x);
        }
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackProgressed(C8192tl c8192tl) {
        boolean m9841M = AbstractC1831x.m9841M(2);
        AbstractC1831x abstractC1831x = this.f21026a;
        if (m9841M) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + abstractC1831x);
        }
        if (abstractC1831x.f21051h != null) {
            Iterator it = abstractC1831x.m9875f(new ArrayList(Collections.singletonList(abstractC1831x.f21051h)), 0, 1).iterator();
            while (it.hasNext()) {
                C1815h c1815h = (C1815h) it.next();
                c1815h.getClass();
                AbstractC10379bz0.m10865q(c8192tl, "backEvent");
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + c8192tl.f57970c);
                }
                ArrayList arrayList = c1815h.f21006c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    AbstractC8539yz.m36252x0(((C1806E) it2.next()).f20958k, arrayList2);
                }
                List m34825u1 = AbstractC8207tz.m34825u1(AbstractC8207tz.m34829y1(arrayList2));
                int size = m34825u1.size();
                for (int i = 0; i < size; i++) {
                    ((XX1) m34825u1.get(i)).mo8224d(c8192tl, c1815h.f21004a);
                }
            }
            Iterator it3 = abstractC1831x.f21057n.iterator();
            while (it3.hasNext()) {
                ((InterfaceC11781kd0) it3.next()).getClass();
            }
        }
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackStarted(C8192tl c8192tl) {
        boolean m9841M = AbstractC1831x.m9841M(3);
        AbstractC1831x abstractC1831x = this.f21026a;
        if (m9841M) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + abstractC1831x);
        }
        abstractC1831x.m9895w();
        abstractC1831x.m9896x(new C1830w(abstractC1831x), false);
    }
}
