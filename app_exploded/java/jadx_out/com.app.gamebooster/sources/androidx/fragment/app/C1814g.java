package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.AbstractC14065yd0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8930Fd0;
import p000.C0961OP;
import p000.C1094QP;
import p000.C1205S3;
import p000.C1969bi;
import p000.C7923pu;
import p000.C8192tl;
import p000.C8822Dd0;
import p000.Fn2;
import p000.InterfaceC13254te0;
import p000.RunnableC0400G7;
import p000.RunnableC0896NP;
import p000.RunnableC1614YN;
import p000.RunnableC7512k5;
import p000.RunnableC8876Ed0;
import p000.ViewTreeObserverOnPreDrawListenerC12766qe1;
import p000.XX1;
import p000.YE1;

/* renamed from: androidx.fragment.app.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1814g extends XX1 {

    /* renamed from: c */
    public final ArrayList f20988c;

    /* renamed from: d */
    public final C1806E f20989d;

    /* renamed from: e */
    public final C1806E f20990e;

    /* renamed from: f */
    public final AbstractC8930Fd0 f20991f;

    /* renamed from: g */
    public final Object f20992g;

    /* renamed from: h */
    public final ArrayList f20993h;

    /* renamed from: i */
    public final ArrayList f20994i;

    /* renamed from: j */
    public final C1969bi f20995j;

    /* renamed from: k */
    public final ArrayList f20996k;

    /* renamed from: l */
    public final ArrayList f20997l;

    /* renamed from: m */
    public final C1969bi f20998m;

    /* renamed from: n */
    public final C1969bi f20999n;

    /* renamed from: o */
    public final boolean f21000o;

    /* renamed from: p */
    public final C7923pu f21001p = new C7923pu();

    /* renamed from: q */
    public Object f21002q;

    /* renamed from: r */
    public boolean f21003r;

    public C1814g(ArrayList arrayList, C1806E c1806e, C1806E c1806e2, AbstractC8930Fd0 abstractC8930Fd0, Object obj, ArrayList arrayList2, ArrayList arrayList3, C1969bi c1969bi, ArrayList arrayList4, ArrayList arrayList5, C1969bi c1969bi2, C1969bi c1969bi3, boolean z) {
        this.f20988c = arrayList;
        this.f20989d = c1806e;
        this.f20990e = c1806e2;
        this.f20991f = abstractC8930Fd0;
        this.f20992g = obj;
        this.f20993h = arrayList2;
        this.f20994i = arrayList3;
        this.f20995j = c1969bi;
        this.f20996k = arrayList4;
        this.f20997l = arrayList5;
        this.f20998m = c1969bi2;
        this.f20999n = c1969bi3;
        this.f21000o = z;
    }

    /* renamed from: f */
    public static void m9813f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = Fn2.f4524a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                m9813f(childAt, arrayList);
            }
        }
    }

    @Override // p000.XX1
    /* renamed from: a */
    public final boolean mo8221a() {
        Object obj;
        AbstractC8930Fd0 abstractC8930Fd0 = this.f20991f;
        if (!abstractC8930Fd0.mo1557l()) {
            return false;
        }
        ArrayList<C1094QP> arrayList = this.f20988c;
        if (!arrayList.isEmpty()) {
            for (C1094QP c1094qp : arrayList) {
                if (Build.VERSION.SDK_INT < 34 || (obj = c1094qp.f12451b) == null || !abstractC8930Fd0.mo1558m(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.f20992g;
        return obj2 == null || abstractC8930Fd0.mo1558m(obj2);
    }

    @Override // p000.XX1
    /* renamed from: b */
    public final void mo8222b(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        this.f21001p.m33439a();
    }

    @Override // p000.XX1
    /* renamed from: c */
    public final void mo8223c(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        boolean isLaidOut = viewGroup.isLaidOut();
        ArrayList<C1094QP> arrayList = this.f20988c;
        if (!isLaidOut || this.f21003r) {
            for (C1094QP c1094qp : arrayList) {
                C1806E c1806e = c1094qp.f20987a;
                if (AbstractC1831x.m9841M(2)) {
                    if (this.f21003r) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + c1806e);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + c1806e);
                    }
                }
                c1094qp.f20987a.m9795c(this);
            }
            this.f21003r = false;
            return;
        }
        Object obj = this.f21002q;
        AbstractC8930Fd0 abstractC8930Fd0 = this.f20991f;
        C1806E c1806e2 = this.f20990e;
        C1806E c1806e3 = this.f20989d;
        if (obj != null) {
            abstractC8930Fd0.mo2313c(obj);
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + c1806e3 + " to " + c1806e2);
                return;
            }
            return;
        }
        Pair m9814g = m9814g(viewGroup, c1806e2, c1806e3);
        ArrayList arrayList2 = (ArrayList) m9814g.f51157a;
        Object obj2 = m9814g.f51158b;
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C1094QP) it.next()).f20987a);
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C1806E c1806e4 = (C1806E) it2.next();
            abstractC8930Fd0.mo1565u(c1806e4.f20950c, obj2, this.f21001p, new RunnableC0896NP(c1806e4, this, 1));
        }
        m9816i(arrayList2, viewGroup, new C0961OP(this, viewGroup, obj2, 0));
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + c1806e3 + " to " + c1806e2);
        }
    }

    @Override // p000.XX1
    /* renamed from: d */
    public final void mo8224d(C8192tl c8192tl, ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        Object obj = this.f21002q;
        if (obj != null) {
            this.f20991f.mo2316r(obj, c8192tl.f57970c);
        }
    }

    @Override // p000.XX1
    /* renamed from: e */
    public final void mo8225e(ViewGroup viewGroup) {
        Object obj;
        AbstractC10379bz0.m10865q(viewGroup, "container");
        boolean isLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.f20988c;
        if (isLaidOut) {
            boolean m9815h = m9815h();
            C1806E c1806e = this.f20990e;
            C1806E c1806e2 = this.f20989d;
            if (m9815h && (obj = this.f20992g) != null && !mo8221a()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + c1806e2 + " and " + c1806e + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (mo8221a() && m9815h()) {
                YE1 ye1 = new YE1();
                Pair m9814g = m9814g(viewGroup, c1806e, c1806e2);
                ArrayList arrayList2 = (ArrayList) m9814g.f51157a;
                Object obj2 = m9814g.f51158b;
                ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((C1094QP) it.next()).f20987a);
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    C1806E c1806e3 = (C1806E) it2.next();
                    RunnableC7512k5 runnableC7512k5 = new RunnableC7512k5(ye1, 28);
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e3.f20950c;
                    this.f20991f.mo2317v(obj2, this.f21001p, runnableC7512k5, new RunnableC0896NP(c1806e3, this, 0));
                }
                m9816i(arrayList2, viewGroup, new C1205S3(this, viewGroup, obj2, ye1, 3));
            }
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C1806E c1806e4 = ((C1094QP) it3.next()).f20987a;
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + c1806e4);
                }
            }
        }
    }

    /* renamed from: g */
    public final Pair m9814g(ViewGroup viewGroup, C1806E c1806e, C1806E c1806e2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        AbstractC8930Fd0 abstractC8930Fd0;
        Object obj2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList5 = this.f20988c;
        Iterator it = arrayList5.iterator();
        View view2 = null;
        boolean z = false;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f20994i;
            arrayList2 = this.f20993h;
            obj = this.f20992g;
            abstractC8930Fd0 = this.f20991f;
            if (!hasNext) {
                break;
            }
            if (((C1094QP) it.next()).f12453d == null || c1806e2 == null || c1806e == null || this.f20995j.isEmpty() || obj == null) {
                arrayList4 = arrayList5;
            } else {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e.f20950c;
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1806e2.f20950c;
                C8822Dd0 c8822Dd0 = AbstractC14065yd0.f61304a;
                arrayList4 = arrayList5;
                AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "inFragment");
                AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o2, "outFragment");
                if (this.f21000o) {
                    abstractComponentCallbacksC1822o2.getEnterTransitionCallback();
                } else {
                    abstractComponentCallbacksC1822o.getEnterTransitionCallback();
                }
                ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(viewGroup, new RunnableC0400G7(c1806e, c1806e2, this, 12));
                C1969bi c1969bi = this.f20998m;
                arrayList2.addAll(c1969bi.values());
                ArrayList arrayList6 = this.f20997l;
                if (!arrayList6.isEmpty()) {
                    Object obj3 = arrayList6.get(0);
                    AbstractC10379bz0.m10864p(obj3, "exitingNames[0]");
                    View view3 = (View) c1969bi.get((String) obj3);
                    abstractC8930Fd0.mo1563s(view3, obj);
                    view2 = view3;
                }
                C1969bi c1969bi2 = this.f20999n;
                arrayList.addAll(c1969bi2.values());
                ArrayList arrayList7 = this.f20996k;
                if (!arrayList7.isEmpty()) {
                    Object obj4 = arrayList7.get(0);
                    AbstractC10379bz0.m10864p(obj4, "enteringNames[0]");
                    View view4 = (View) c1969bi2.get((String) obj4);
                    if (view4 != null) {
                        ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(viewGroup, new RunnableC1614YN(abstractC8930Fd0, view4, rect));
                        z = true;
                    }
                }
                abstractC8930Fd0.mo1566w(obj, view, arrayList2);
                Object obj5 = this.f20992g;
                abstractC8930Fd0.mo1562q(obj5, null, null, obj5, arrayList);
            }
            arrayList5 = arrayList4;
        }
        ArrayList arrayList8 = arrayList5;
        ArrayList arrayList9 = arrayList;
        ArrayList arrayList10 = new ArrayList();
        Iterator it2 = arrayList8.iterator();
        Object obj6 = null;
        Object obj7 = null;
        while (it2.hasNext()) {
            ArrayList arrayList11 = arrayList9;
            C1094QP c1094qp = (C1094QP) it2.next();
            Iterator it3 = it2;
            C1806E c1806e3 = c1094qp.f20987a;
            boolean z2 = z;
            Object mo1556h = abstractC8930Fd0.mo1556h(c1094qp.f12451b);
            if (mo1556h != null) {
                ArrayList arrayList12 = arrayList2;
                ArrayList arrayList13 = new ArrayList();
                Object obj8 = obj;
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = c1806e3.f20950c;
                Object obj9 = obj7;
                View view5 = abstractComponentCallbacksC1822o3.mView;
                Object obj10 = obj6;
                AbstractC10379bz0.m10864p(view5, "operation.fragment.mView");
                m9813f(view5, arrayList13);
                if (obj8 != null && (c1806e3 == c1806e2 || c1806e3 == c1806e)) {
                    if (c1806e3 == c1806e2) {
                        arrayList13.removeAll(AbstractC8207tz.m34829y1(arrayList12));
                    } else {
                        arrayList13.removeAll(AbstractC8207tz.m34829y1(arrayList11));
                    }
                }
                if (arrayList13.isEmpty()) {
                    abstractC8930Fd0.mo1552a(view, mo1556h);
                    obj2 = mo1556h;
                    arrayList3 = arrayList13;
                } else {
                    abstractC8930Fd0.mo1553b(mo1556h, arrayList13);
                    abstractC8930Fd0.mo1562q(mo1556h, mo1556h, arrayList13, null, null);
                    obj2 = mo1556h;
                    arrayList3 = arrayList13;
                    if (c1806e3.f20948a == 3) {
                        c1806e3.f20956i = false;
                        ArrayList arrayList14 = new ArrayList(arrayList3);
                        arrayList14.remove(abstractComponentCallbacksC1822o3.mView);
                        abstractC8930Fd0.mo1561p(obj2, abstractComponentCallbacksC1822o3.mView, arrayList14);
                        ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(viewGroup, new RunnableC7512k5(arrayList3, 29));
                    }
                }
                if (c1806e3.f20948a == 2) {
                    arrayList10.addAll(arrayList3);
                    if (z2) {
                        abstractC8930Fd0.mo1564t(obj2, rect);
                    }
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            AbstractC10379bz0.m10864p(next, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View) next));
                        }
                    }
                } else {
                    abstractC8930Fd0.mo1563s(view2, obj2);
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        Iterator it5 = arrayList3.iterator();
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            AbstractC10379bz0.m10864p(next2, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View) next2));
                        }
                    }
                }
                if (c1094qp.f12452c) {
                    obj6 = abstractC8930Fd0.mo1560o(obj10, obj2);
                    arrayList9 = arrayList11;
                    it2 = it3;
                    z = z2;
                    arrayList2 = arrayList12;
                    obj = obj8;
                    obj7 = obj9;
                } else {
                    obj7 = abstractC8930Fd0.mo1560o(obj9, obj2);
                    obj6 = obj10;
                    arrayList9 = arrayList11;
                    it2 = it3;
                    z = z2;
                    arrayList2 = arrayList12;
                    obj = obj8;
                }
            } else {
                arrayList9 = arrayList11;
                it2 = it3;
                z = z2;
            }
        }
        Object mo1559n = abstractC8930Fd0.mo1559n(obj6, obj7, obj);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Final merged transition: " + mo1559n + " for container " + viewGroup);
        }
        return new Pair(arrayList10, mo1559n);
    }

    /* renamed from: h */
    public final boolean m9815h() {
        ArrayList arrayList = this.f20988c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C1094QP) it.next()).f20987a.f20950c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public final void m9816i(ArrayList arrayList, ViewGroup viewGroup, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC14065yd0.m36166a(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f20994i;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList3.get(i);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            arrayList2.add(AbstractC12631pn2.m33417f(view));
            AbstractC12631pn2.m33425n(view, null);
        }
        boolean m9841M = AbstractC1831x.m9841M(2);
        ArrayList arrayList4 = this.f20993h;
        if (m9841M) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC10379bz0.m10864p(next, "sharedElementFirstOutViews");
                View view2 = (View) next;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view2);
                sb.append(" Name: ");
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                sb.append(AbstractC12631pn2.m33417f(view2));
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                AbstractC10379bz0.m10864p(next2, "sharedElementLastInViews");
                View view3 = (View) next2;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view3);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                sb2.append(AbstractC12631pn2.m33417f(view3));
                Log.v("FragmentManager", sb2.toString());
            }
        }
        interfaceC13254te0.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size2; i2++) {
            View view4 = (View) arrayList4.get(i2);
            WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
            String m33417f = AbstractC12631pn2.m33417f(view4);
            arrayList5.add(m33417f);
            if (m33417f != null) {
                AbstractC12631pn2.m33425n(view4, null);
                String str = (String) this.f20995j.get(m33417f);
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList2.get(i3))) {
                        AbstractC12631pn2.m33425n((View) arrayList3.get(i3), m33417f);
                        break;
                    }
                    i3++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(viewGroup, new RunnableC8876Ed0(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        AbstractC14065yd0.m36166a(0, arrayList);
        this.f20991f.mo1567x(this.f20992g, arrayList4, arrayList3);
    }
}
