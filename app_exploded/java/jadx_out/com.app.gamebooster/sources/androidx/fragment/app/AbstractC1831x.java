package androidx.fragment.app;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC0804Lz;
import p000.AbstractC10150ad0;
import p000.AbstractC10379bz0;
import p000.AbstractC10476cd0;
import p000.AbstractC11455id0;
import p000.AbstractC1206S4;
import p000.AbstractC13019s81;
import p000.AbstractC13577vd0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.C0673K4;
import p000.C10640dd0;
import p000.C10803ed0;
import p000.C10966fd0;
import p000.C11129gd0;
import p000.C11292hd0;
import p000.C1141R4;
import p000.C12435od0;
import p000.C13132sr2;
import p000.C13286to2;
import p000.C13740wd0;
import p000.C13893xZ1;
import p000.C14040yS0;
import p000.C1600YA;
import p000.C8014rH;
import p000.C8257ul;
import p000.C9076Hw0;
import p000.C9741Ud1;
import p000.EL1;
import p000.FN0;
import p000.HL1;
import p000.InterfaceC10970fe1;
import p000.InterfaceC11133ge1;
import p000.InterfaceC11781kd0;
import p000.InterfaceC11944ld0;
import p000.InterfaceC12439oe1;
import p000.InterfaceC1269T4;
import p000.InterfaceC12762qd0;
import p000.InterfaceC12914rZ0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC9795Vd1;
import p000.InterfaceC9903Xd1;
import p000.Q71;
import p000.RQ1;
import p000.RunnableC1464W3;
import p000.X81;
import p000.XD0;
import p000.XN0;
import p000.YY1;

/* renamed from: androidx.fragment.app.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC1831x {

    /* renamed from: A */
    public final C11129gd0 f21028A;

    /* renamed from: B */
    public final X81 f21029B;

    /* renamed from: C */
    public C1141R4 f21030C;

    /* renamed from: D */
    public C1141R4 f21031D;

    /* renamed from: E */
    public C1141R4 f21032E;

    /* renamed from: F */
    public ArrayDeque f21033F;

    /* renamed from: G */
    public boolean f21034G;

    /* renamed from: H */
    public boolean f21035H;

    /* renamed from: I */
    public boolean f21036I;

    /* renamed from: J */
    public boolean f21037J;

    /* renamed from: K */
    public boolean f21038K;

    /* renamed from: L */
    public ArrayList f21039L;

    /* renamed from: M */
    public ArrayList f21040M;

    /* renamed from: N */
    public ArrayList f21041N;

    /* renamed from: O */
    public C1832y f21042O;

    /* renamed from: P */
    public final RunnableC1464W3 f21043P;

    /* renamed from: b */
    public boolean f21045b;

    /* renamed from: e */
    public ArrayList f21048e;

    /* renamed from: g */
    public C9741Ud1 f21050g;

    /* renamed from: n */
    public final ArrayList f21057n;

    /* renamed from: o */
    public final C9076Hw0 f21058o;

    /* renamed from: p */
    public final CopyOnWriteArrayList f21059p;

    /* renamed from: q */
    public final C10803ed0 f21060q;

    /* renamed from: r */
    public final C10803ed0 f21061r;

    /* renamed from: s */
    public final C10803ed0 f21062s;

    /* renamed from: t */
    public final C10803ed0 f21063t;

    /* renamed from: u */
    public final C10966fd0 f21064u;

    /* renamed from: v */
    public int f21065v;

    /* renamed from: w */
    public AbstractC10476cd0 f21066w;

    /* renamed from: x */
    public AbstractC10150ad0 f21067x;

    /* renamed from: y */
    public AbstractComponentCallbacksC1822o f21068y;

    /* renamed from: z */
    public AbstractComponentCallbacksC1822o f21069z;

    /* renamed from: a */
    public final ArrayList f21044a = new ArrayList();

    /* renamed from: c */
    public final C1803B f21046c = new C1803B();

    /* renamed from: d */
    public ArrayList f21047d = new ArrayList();

    /* renamed from: f */
    public final LayoutInflaterFactory2C1828u f21049f = new LayoutInflaterFactory2C1828u(this);

    /* renamed from: h */
    public C1808a f21051h = null;

    /* renamed from: i */
    public boolean f21052i = false;

    /* renamed from: j */
    public final C1829v f21053j = new C1829v(this);

    /* renamed from: k */
    public final AtomicInteger f21054k = new AtomicInteger();

    /* renamed from: l */
    public final Map f21055l = AbstractC8432xM.m35727m();

    /* renamed from: m */
    public final Map f21056m = AbstractC8432xM.m35727m();

    public AbstractC1831x() {
        Collections.synchronizedMap(new HashMap());
        this.f21057n = new ArrayList();
        this.f21058o = new C9076Hw0(this);
        this.f21059p = new CopyOnWriteArrayList();
        this.f21060q = new C10803ed0(this, 0);
        this.f21061r = new C10803ed0(this, 1);
        this.f21062s = new C10803ed0(this, 2);
        this.f21063t = new C10803ed0(this, 3);
        this.f21064u = new C10966fd0(this);
        this.f21065v = -1;
        this.f21028A = new C11129gd0(this);
        this.f21029B = new X81(24);
        this.f21033F = new ArrayDeque();
        this.f21043P = new RunnableC1464W3(this, 19);
    }

    /* renamed from: C */
    public static AbstractComponentCallbacksC1822o m9838C(ViewGroup viewGroup) {
        AbstractComponentCallbacksC1822o m9839F = m9839F(viewGroup);
        if (m9839F != null) {
            return m9839F;
        }
        throw new IllegalStateException("View " + viewGroup + " does not have a Fragment set");
    }

    /* renamed from: F */
    public static AbstractComponentCallbacksC1822o m9839F(View view) {
        while (view != null) {
            Object tag = view.getTag(2131362230);
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = tag instanceof AbstractComponentCallbacksC1822o ? (AbstractComponentCallbacksC1822o) tag : null;
            if (abstractComponentCallbacksC1822o != null) {
                return abstractComponentCallbacksC1822o;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* renamed from: H */
    public static HashSet m9840H(C1808a c1808a) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < c1808a.f60475a.size(); i++) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) c1808a.f60475a.get(i)).f59827b;
            if (abstractComponentCallbacksC1822o != null && c1808a.f60481g) {
                hashSet.add(abstractComponentCallbacksC1822o);
            }
        }
        return hashSet;
    }

    /* renamed from: M */
    public static boolean m9841M(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: N */
    public static boolean m9842N(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (abstractComponentCallbacksC1822o.mHasMenu && abstractComponentCallbacksC1822o.mMenuVisible) {
            return true;
        }
        Iterator it = abstractComponentCallbacksC1822o.mChildFragmentManager.f21046c.m9786e().iterator();
        boolean z = false;
        while (it.hasNext()) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = (AbstractComponentCallbacksC1822o) it.next();
            if (abstractComponentCallbacksC1822o2 != null) {
                z = m9842N(abstractComponentCallbacksC1822o2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: P */
    public static boolean m9843P(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (abstractComponentCallbacksC1822o == null) {
            return true;
        }
        AbstractC1831x abstractC1831x = abstractComponentCallbacksC1822o.mFragmentManager;
        return abstractComponentCallbacksC1822o.equals(abstractC1831x.f21069z) && m9843P(abstractC1831x.f21068y);
    }

    /* renamed from: g0 */
    public static void m9844g0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (m9841M(2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC1822o);
        }
        if (abstractComponentCallbacksC1822o.mHidden) {
            abstractComponentCallbacksC1822o.mHidden = false;
            abstractComponentCallbacksC1822o.mHiddenChanged = !abstractComponentCallbacksC1822o.mHiddenChanged;
        }
    }

    /* renamed from: A */
    public final void m9845A(C1808a c1808a, boolean z) {
        if (z && (this.f21066w == null || this.f21037J)) {
            return;
        }
        m9897y(z);
        C1808a c1808a2 = this.f21051h;
        if (c1808a2 != null) {
            c1808a2.f20965s = false;
            c1808a2.m9805g();
            if (m9841M(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f21051h + " as part of execSingleAction for action " + c1808a);
            }
            this.f21051h.m9806h(false, false);
            this.f21051h.mo9802a(this.f21039L, this.f21040M);
            Iterator it = this.f21051h.f60475a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) it.next()).f59827b;
                if (abstractComponentCallbacksC1822o != null) {
                    abstractComponentCallbacksC1822o.mTransitioning = false;
                }
            }
            this.f21051h = null;
        }
        c1808a.mo9802a(this.f21039L, this.f21040M);
        this.f21045b = true;
        try {
            m9863Y(this.f21039L, this.f21040M);
            m9871d();
            m9881i0();
            boolean z2 = this.f21038K;
            C1803B c1803b = this.f21046c;
            if (z2) {
                this.f21038K = false;
                Iterator it2 = c1803b.m9785d().iterator();
                while (it2.hasNext()) {
                    C1802A c1802a = (C1802A) it2.next();
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                    if (abstractComponentCallbacksC1822o2.mDeferStart) {
                        if (this.f21045b) {
                            this.f21038K = true;
                        } else {
                            abstractComponentCallbacksC1822o2.mDeferStart = false;
                            c1802a.m9777k();
                        }
                    }
                }
            }
            c1803b.f20937b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            m9871d();
            throw th;
        }
    }

    /* renamed from: B */
    public final void m9846B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9 = i;
        boolean z4 = ((C1808a) arrayList.get(i9)).f60490p;
        ArrayList arrayList3 = this.f21041N;
        if (arrayList3 == null) {
            this.f21041N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f21041N;
        C1803B c1803b = this.f21046c;
        arrayList4.addAll(c1803b.m9787f());
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21069z;
        int i10 = i9;
        boolean z5 = false;
        while (true) {
            int i11 = 1;
            if (i10 >= i2) {
                boolean z6 = z4;
                boolean z7 = z5;
                this.f21041N.clear();
                if (!z6 && this.f21065v >= 1) {
                    for (int i12 = i9; i12 < i2; i12++) {
                        Iterator it = ((C1808a) arrayList.get(i12)).f60475a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = ((C13740wd0) it.next()).f59827b;
                            if (abstractComponentCallbacksC1822o2 != null && abstractComponentCallbacksC1822o2.mFragmentManager != null) {
                                c1803b.m9788g(m9877g(abstractComponentCallbacksC1822o2));
                            }
                        }
                    }
                }
                int i13 = i9;
                while (i13 < i2) {
                    C1808a c1808a = (C1808a) arrayList.get(i13);
                    if (((Boolean) arrayList2.get(i13)).booleanValue()) {
                        c1808a.m9804f(-1);
                        AbstractC1831x abstractC1831x = c1808a.f20964r;
                        ArrayList arrayList5 = c1808a.f60475a;
                        boolean z8 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            C13740wd0 c13740wd0 = (C13740wd0) arrayList5.get(size);
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = c13740wd0.f59827b;
                            if (abstractComponentCallbacksC1822o3 != null) {
                                abstractComponentCallbacksC1822o3.mBeingSaved = false;
                                abstractComponentCallbacksC1822o3.setPopDirection(z8);
                                int i14 = c1808a.f60480f;
                                int i15 = 8194;
                                int i16 = 4097;
                                if (i14 != 4097) {
                                    if (i14 != 8194) {
                                        i15 = 4100;
                                        if (i14 != 8197) {
                                            i16 = 4099;
                                            if (i14 != 4099) {
                                                i15 = i14 != 4100 ? 0 : 8197;
                                            }
                                        }
                                    }
                                    i15 = i16;
                                }
                                abstractComponentCallbacksC1822o3.setNextTransition(i15);
                                abstractComponentCallbacksC1822o3.setSharedElementNames(c1808a.f60489o, c1808a.f60488n);
                            }
                            switch (c13740wd0.f59826a) {
                                case 1:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    z8 = true;
                                    abstractC1831x.m9870c0(abstractComponentCallbacksC1822o3, true);
                                    abstractC1831x.m9862X(abstractComponentCallbacksC1822o3);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c13740wd0.f59826a);
                                case 3:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    abstractC1831x.m9865a(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 4:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    abstractC1831x.getClass();
                                    m9844g0(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 5:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    abstractC1831x.m9870c0(abstractComponentCallbacksC1822o3, true);
                                    abstractC1831x.m9853L(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 6:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    abstractC1831x.m9869c(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 7:
                                    abstractComponentCallbacksC1822o3.setAnimations(c13740wd0.f59829d, c13740wd0.f59830e, c13740wd0.f59831f, c13740wd0.f59832g);
                                    abstractC1831x.m9870c0(abstractComponentCallbacksC1822o3, true);
                                    abstractC1831x.m9878h(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 8:
                                    abstractC1831x.m9874e0(null);
                                    z8 = true;
                                case 9:
                                    abstractC1831x.m9874e0(abstractComponentCallbacksC1822o3);
                                    z8 = true;
                                case 10:
                                    c13740wd0.f59834i = abstractComponentCallbacksC1822o3.mMaxState;
                                    abstractC1831x.m9872d0(abstractComponentCallbacksC1822o3, c13740wd0.f59833h);
                                    z8 = true;
                            }
                        }
                    } else {
                        c1808a.m9804f(1);
                        AbstractC1831x abstractC1831x2 = c1808a.f20964r;
                        ArrayList arrayList6 = c1808a.f60475a;
                        int size2 = arrayList6.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            C13740wd0 c13740wd02 = (C13740wd0) arrayList6.get(i17);
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o4 = c13740wd02.f59827b;
                            if (abstractComponentCallbacksC1822o4 != null) {
                                abstractComponentCallbacksC1822o4.mBeingSaved = false;
                                abstractComponentCallbacksC1822o4.setPopDirection(false);
                                abstractComponentCallbacksC1822o4.setNextTransition(c1808a.f60480f);
                                abstractComponentCallbacksC1822o4.setSharedElementNames(c1808a.f60488n, c1808a.f60489o);
                            }
                            switch (c13740wd02.f59826a) {
                                case 1:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9870c0(abstractComponentCallbacksC1822o4, false);
                                    abstractC1831x2.m9865a(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c13740wd02.f59826a);
                                case 3:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9862X(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 4:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9853L(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 5:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9870c0(abstractComponentCallbacksC1822o4, false);
                                    m9844g0(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 6:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9878h(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 7:
                                    i3 = i13;
                                    abstractComponentCallbacksC1822o4.setAnimations(c13740wd02.f59829d, c13740wd02.f59830e, c13740wd02.f59831f, c13740wd02.f59832g);
                                    abstractC1831x2.m9870c0(abstractComponentCallbacksC1822o4, false);
                                    abstractC1831x2.m9869c(abstractComponentCallbacksC1822o4);
                                    i17++;
                                    i13 = i3;
                                case 8:
                                    abstractC1831x2.m9874e0(abstractComponentCallbacksC1822o4);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                                case 9:
                                    abstractC1831x2.m9874e0(null);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                                case 10:
                                    c13740wd02.f59833h = abstractComponentCallbacksC1822o4.mMaxState;
                                    abstractC1831x2.m9872d0(abstractComponentCallbacksC1822o4, c13740wd02.f59834i);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                            }
                        }
                    }
                    i13++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList arrayList7 = this.f21057n;
                if (z7 && !arrayList7.isEmpty()) {
                    LinkedHashSet<AbstractComponentCallbacksC1822o> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(m9840H((C1808a) it2.next()));
                    }
                    if (this.f21051h == null) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            InterfaceC11781kd0 interfaceC11781kd0 = (InterfaceC11781kd0) it3.next();
                            for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o5 : linkedHashSet) {
                                interfaceC11781kd0.getClass();
                            }
                        }
                        Iterator it4 = arrayList7.iterator();
                        while (it4.hasNext()) {
                            InterfaceC11781kd0 interfaceC11781kd02 = (InterfaceC11781kd0) it4.next();
                            Iterator it5 = linkedHashSet.iterator();
                            while (it5.hasNext()) {
                                ((YY1) interfaceC11781kd02).m8639z((AbstractComponentCallbacksC1822o) it5.next());
                            }
                        }
                    }
                }
                for (int i18 = i9; i18 < i2; i18++) {
                    C1808a c1808a2 = (C1808a) arrayList.get(i18);
                    if (booleanValue) {
                        for (int size3 = c1808a2.f60475a.size() - 1; size3 >= 0; size3--) {
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o6 = ((C13740wd0) c1808a2.f60475a.get(size3)).f59827b;
                            if (abstractComponentCallbacksC1822o6 != null) {
                                m9877g(abstractComponentCallbacksC1822o6).m9777k();
                            }
                        }
                    } else {
                        Iterator it6 = c1808a2.f60475a.iterator();
                        while (it6.hasNext()) {
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o7 = ((C13740wd0) it6.next()).f59827b;
                            if (abstractComponentCallbacksC1822o7 != null) {
                                m9877g(abstractComponentCallbacksC1822o7).m9777k();
                            }
                        }
                    }
                }
                m9856R(this.f21065v, true);
                Iterator it7 = m9875f(arrayList, i9, i2).iterator();
                while (it7.hasNext()) {
                    C1815h c1815h = (C1815h) it7.next();
                    c1815h.f21008e = booleanValue;
                    c1815h.m9828l();
                    c1815h.m9824e();
                }
                while (i9 < i2) {
                    C1808a c1808a3 = (C1808a) arrayList.get(i9);
                    if (((Boolean) arrayList2.get(i9)).booleanValue() && c1808a3.f20966t >= 0) {
                        c1808a3.f20966t = -1;
                    }
                    if (c1808a3.f60491q != null) {
                        for (int i19 = 0; i19 < c1808a3.f60491q.size(); i19++) {
                            ((Runnable) c1808a3.f60491q.get(i19)).run();
                        }
                        c1808a3.f60491q = null;
                    }
                    i9++;
                }
                if (z7) {
                    for (int i20 = 0; i20 < arrayList7.size(); i20++) {
                        ((InterfaceC11781kd0) arrayList7.get(i20)).getClass();
                    }
                    return;
                }
                return;
            }
            C1808a c1808a4 = (C1808a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                z = z4;
                i4 = i10;
                z2 = z5;
                int i21 = 1;
                ArrayList arrayList8 = this.f21041N;
                ArrayList arrayList9 = c1808a4.f60475a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    C13740wd0 c13740wd03 = (C13740wd0) arrayList9.get(size4);
                    int i22 = c13740wd03.f59826a;
                    if (i22 != i21) {
                        if (i22 != 3) {
                            switch (i22) {
                                case 8:
                                    abstractComponentCallbacksC1822o = null;
                                    break;
                                case 9:
                                    abstractComponentCallbacksC1822o = c13740wd03.f59827b;
                                    break;
                                case 10:
                                    c13740wd03.f59834i = c13740wd03.f59833h;
                                    break;
                            }
                            size4--;
                            i21 = 1;
                        }
                        arrayList8.add(c13740wd03.f59827b);
                        size4--;
                        i21 = 1;
                    }
                    arrayList8.remove(c13740wd03.f59827b);
                    size4--;
                    i21 = 1;
                }
            } else {
                ArrayList arrayList10 = this.f21041N;
                ArrayList arrayList11 = c1808a4.f60475a;
                int i23 = 0;
                while (i23 < arrayList11.size()) {
                    C13740wd0 c13740wd04 = (C13740wd0) arrayList11.get(i23);
                    boolean z9 = z4;
                    int i24 = c13740wd04.f59826a;
                    if (i24 != i11) {
                        i5 = i10;
                        if (i24 != 2) {
                            if (i24 == 3 || i24 == 6) {
                                arrayList10.remove(c13740wd04.f59827b);
                                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o8 = c13740wd04.f59827b;
                                if (abstractComponentCallbacksC1822o8 == abstractComponentCallbacksC1822o) {
                                    arrayList11.add(i23, new C13740wd0(abstractComponentCallbacksC1822o8, 9));
                                    i23++;
                                    z3 = z5;
                                    abstractComponentCallbacksC1822o = null;
                                    i6 = 1;
                                }
                            } else if (i24 == 7) {
                                i6 = 1;
                            } else if (i24 == 8) {
                                arrayList11.add(i23, new C13740wd0(abstractComponentCallbacksC1822o, 9, 0));
                                c13740wd04.f59828c = true;
                                i23++;
                                abstractComponentCallbacksC1822o = c13740wd04.f59827b;
                            }
                            z3 = z5;
                            i6 = 1;
                        } else {
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o9 = c13740wd04.f59827b;
                            int i25 = abstractComponentCallbacksC1822o9.mContainerId;
                            int size5 = arrayList10.size() - 1;
                            boolean z10 = false;
                            while (size5 >= 0) {
                                int i26 = size5;
                                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o10 = (AbstractComponentCallbacksC1822o) arrayList10.get(size5);
                                boolean z11 = z5;
                                if (abstractComponentCallbacksC1822o10.mContainerId != i25) {
                                    i7 = i25;
                                } else if (abstractComponentCallbacksC1822o10 == abstractComponentCallbacksC1822o9) {
                                    i7 = i25;
                                    z10 = true;
                                } else {
                                    if (abstractComponentCallbacksC1822o10 == abstractComponentCallbacksC1822o) {
                                        i7 = i25;
                                        i8 = 0;
                                        arrayList11.add(i23, new C13740wd0(abstractComponentCallbacksC1822o10, 9, 0));
                                        i23++;
                                        abstractComponentCallbacksC1822o = null;
                                    } else {
                                        i7 = i25;
                                        i8 = 0;
                                    }
                                    C13740wd0 c13740wd05 = new C13740wd0(abstractComponentCallbacksC1822o10, 3, i8);
                                    c13740wd05.f59829d = c13740wd04.f59829d;
                                    c13740wd05.f59831f = c13740wd04.f59831f;
                                    c13740wd05.f59830e = c13740wd04.f59830e;
                                    c13740wd05.f59832g = c13740wd04.f59832g;
                                    arrayList11.add(i23, c13740wd05);
                                    arrayList10.remove(abstractComponentCallbacksC1822o10);
                                    i23++;
                                    abstractComponentCallbacksC1822o = abstractComponentCallbacksC1822o;
                                }
                                size5 = i26 - 1;
                                i25 = i7;
                                z5 = z11;
                            }
                            z3 = z5;
                            i6 = 1;
                            if (z10) {
                                arrayList11.remove(i23);
                                i23--;
                            } else {
                                c13740wd04.f59826a = 1;
                                c13740wd04.f59828c = true;
                                arrayList10.add(abstractComponentCallbacksC1822o9);
                            }
                        }
                        i23 += i6;
                        i11 = i6;
                        z4 = z9;
                        i10 = i5;
                        z5 = z3;
                    } else {
                        i5 = i10;
                        i6 = i11;
                    }
                    z3 = z5;
                    arrayList10.add(c13740wd04.f59827b);
                    i23 += i6;
                    i11 = i6;
                    z4 = z9;
                    i10 = i5;
                    z5 = z3;
                }
                z = z4;
                i4 = i10;
                z2 = z5;
            }
            z5 = z2 || c1808a4.f60481g;
            i10 = i4 + 1;
            z4 = z;
        }
    }

    /* renamed from: D */
    public final AbstractComponentCallbacksC1822o m9847D(int i) {
        C1803B c1803b = this.f21046c;
        ArrayList arrayList = c1803b.f20936a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = (AbstractComponentCallbacksC1822o) arrayList.get(size);
            if (abstractComponentCallbacksC1822o != null && abstractComponentCallbacksC1822o.mFragmentId == i) {
                return abstractComponentCallbacksC1822o;
            }
        }
        for (C1802A c1802a : c1803b.f20937b.values()) {
            if (c1802a != null) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                if (abstractComponentCallbacksC1822o2.mFragmentId == i) {
                    return abstractComponentCallbacksC1822o2;
                }
            }
        }
        return null;
    }

    /* renamed from: E */
    public final AbstractComponentCallbacksC1822o m9848E(String str) {
        C1803B c1803b = this.f21046c;
        ArrayList arrayList = c1803b.f20936a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = (AbstractComponentCallbacksC1822o) arrayList.get(size);
            if (abstractComponentCallbacksC1822o != null && str.equals(abstractComponentCallbacksC1822o.mTag)) {
                return abstractComponentCallbacksC1822o;
            }
        }
        for (C1802A c1802a : c1803b.f20937b.values()) {
            if (c1802a != null) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                if (str.equals(abstractComponentCallbacksC1822o2.mTag)) {
                    return abstractComponentCallbacksC1822o2;
                }
            }
        }
        return null;
    }

    /* renamed from: G */
    public final void m9849G() {
        Iterator it = m9873e().iterator();
        while (it.hasNext()) {
            C1815h c1815h = (C1815h) it.next();
            if (c1815h.f21009f) {
                if (m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c1815h.f21009f = false;
                c1815h.m9824e();
            }
        }
    }

    /* renamed from: I */
    public final ViewGroup m9850I(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        ViewGroup viewGroup = abstractComponentCallbacksC1822o.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC1822o.mContainerId <= 0 || !this.f21067x.mo9303c()) {
            return null;
        }
        View mo9302b = this.f21067x.mo9302b(abstractComponentCallbacksC1822o.mContainerId);
        if (mo9302b instanceof ViewGroup) {
            return (ViewGroup) mo9302b;
        }
        return null;
    }

    /* renamed from: J */
    public final C11129gd0 m9851J() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21068y;
        return abstractComponentCallbacksC1822o != null ? abstractComponentCallbacksC1822o.mFragmentManager.m9851J() : this.f21028A;
    }

    /* renamed from: K */
    public final X81 m9852K() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21068y;
        return abstractComponentCallbacksC1822o != null ? abstractComponentCallbacksC1822o.mFragmentManager.m9852K() : this.f21029B;
    }

    /* renamed from: L */
    public final void m9853L(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (m9841M(2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC1822o);
        }
        if (abstractComponentCallbacksC1822o.mHidden) {
            return;
        }
        abstractComponentCallbacksC1822o.mHidden = true;
        abstractComponentCallbacksC1822o.mHiddenChanged = true ^ abstractComponentCallbacksC1822o.mHiddenChanged;
        m9876f0(abstractComponentCallbacksC1822o);
    }

    /* renamed from: O */
    public final boolean m9854O() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21068y;
        if (abstractComponentCallbacksC1822o == null) {
            return true;
        }
        return abstractComponentCallbacksC1822o.isAdded() && this.f21068y.getParentFragmentManager().m9854O();
    }

    /* renamed from: Q */
    public final boolean m9855Q() {
        return this.f21035H || this.f21036I;
    }

    /* renamed from: R */
    public final void m9856R(int i, boolean z) {
        AbstractC10476cd0 abstractC10476cd0;
        if (this.f21066w == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.f21065v) {
            this.f21065v = i;
            C1803B c1803b = this.f21046c;
            HashMap hashMap = c1803b.f20937b;
            Iterator it = c1803b.f20936a.iterator();
            while (it.hasNext()) {
                C1802A c1802a = (C1802A) hashMap.get(((AbstractComponentCallbacksC1822o) it.next()).mWho);
                if (c1802a != null) {
                    c1802a.m9777k();
                }
            }
            for (C1802A c1802a2 : hashMap.values()) {
                if (c1802a2 != null) {
                    c1802a2.m9777k();
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a2.f20933c;
                    if (abstractComponentCallbacksC1822o.mRemoving && !abstractComponentCallbacksC1822o.isInBackStack()) {
                        if (abstractComponentCallbacksC1822o.mBeingSaved && !c1803b.f20938c.containsKey(abstractComponentCallbacksC1822o.mWho)) {
                            c1803b.m9790i(c1802a2.m9780n(), abstractComponentCallbacksC1822o.mWho);
                        }
                        c1803b.m9789h(c1802a2);
                    }
                }
            }
            Iterator it2 = c1803b.m9785d().iterator();
            while (it2.hasNext()) {
                C1802A c1802a3 = (C1802A) it2.next();
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a3.f20933c;
                if (abstractComponentCallbacksC1822o2.mDeferStart) {
                    if (this.f21045b) {
                        this.f21038K = true;
                    } else {
                        abstractComponentCallbacksC1822o2.mDeferStart = false;
                        c1802a3.m9777k();
                    }
                }
            }
            if (this.f21034G && (abstractC10476cd0 = this.f21066w) != null && this.f21065v == 7) {
                ((C1826s) abstractC10476cd0).f21019e.invalidateMenu();
                this.f21034G = false;
            }
        }
    }

    /* renamed from: S */
    public final void m9857S() {
        if (this.f21066w == null) {
            return;
        }
        this.f21035H = false;
        this.f21036I = false;
        this.f21042O.f21076f = false;
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.noteStateNotSaved();
            }
        }
    }

    /* renamed from: T */
    public final boolean m9858T() {
        return m9859U(-1, 0);
    }

    /* renamed from: U */
    public final boolean m9859U(int i, int i2) {
        m9898z(false);
        m9897y(true);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21069z;
        if (abstractComponentCallbacksC1822o != null && i < 0 && abstractComponentCallbacksC1822o.getChildFragmentManager().m9858T()) {
            return true;
        }
        boolean m9860V = m9860V(this.f21039L, this.f21040M, null, i, i2);
        if (m9860V) {
            this.f21045b = true;
            try {
                m9863Y(this.f21039L, this.f21040M);
            } finally {
                m9871d();
            }
        }
        m9881i0();
        boolean z = this.f21038K;
        C1803B c1803b = this.f21046c;
        if (z) {
            this.f21038K = false;
            Iterator it = c1803b.m9785d().iterator();
            while (it.hasNext()) {
                C1802A c1802a = (C1802A) it.next();
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                if (abstractComponentCallbacksC1822o2.mDeferStart) {
                    if (this.f21045b) {
                        this.f21038K = true;
                    } else {
                        abstractComponentCallbacksC1822o2.mDeferStart = false;
                        c1802a.m9777k();
                    }
                }
            }
        }
        c1803b.f20937b.values().removeAll(Collections.singleton(null));
        return m9860V;
    }

    /* renamed from: V */
    public final boolean m9860V(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int i3 = -1;
        if (!this.f21047d.isEmpty()) {
            if (str != null || i >= 0) {
                int size = this.f21047d.size() - 1;
                while (size >= 0) {
                    C1808a c1808a = (C1808a) this.f21047d.get(size);
                    if ((str != null && str.equals(c1808a.f60483i)) || (i >= 0 && i == c1808a.f20966t)) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i3 = size;
                } else if (z) {
                    i3 = size;
                    while (i3 > 0) {
                        C1808a c1808a2 = (C1808a) this.f21047d.get(i3 - 1);
                        if ((str == null || !str.equals(c1808a2.f60483i)) && (i < 0 || i != c1808a2.f20966t)) {
                            break;
                        }
                        i3--;
                    }
                } else if (size != this.f21047d.size() - 1) {
                    i3 = size + 1;
                }
            } else {
                i3 = z ? 0 : this.f21047d.size() - 1;
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.f21047d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((C1808a) this.f21047d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: W */
    public final void m9861W(AbstractC11455id0 abstractC11455id0) {
        C9076Hw0 c9076Hw0 = this.f21058o;
        c9076Hw0.getClass();
        ((CopyOnWriteArrayList) c9076Hw0.f6091c).add(new C10640dd0(abstractC11455id0));
    }

    /* renamed from: X */
    public final void m9862X(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (m9841M(2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC1822o + " nesting=" + abstractComponentCallbacksC1822o.mBackStackNesting);
        }
        boolean isInBackStack = abstractComponentCallbacksC1822o.isInBackStack();
        if (abstractComponentCallbacksC1822o.mDetached && isInBackStack) {
            return;
        }
        C1803B c1803b = this.f21046c;
        synchronized (c1803b.f20936a) {
            c1803b.f20936a.remove(abstractComponentCallbacksC1822o);
        }
        abstractComponentCallbacksC1822o.mAdded = false;
        if (m9842N(abstractComponentCallbacksC1822o)) {
            this.f21034G = true;
        }
        abstractComponentCallbacksC1822o.mRemoving = true;
        m9876f0(abstractComponentCallbacksC1822o);
    }

    /* renamed from: Y */
    public final void m9863Y(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((C1808a) arrayList.get(i)).f60490p) {
                if (i2 != i) {
                    m9846B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((C1808a) arrayList.get(i2)).f60490p) {
                        i2++;
                    }
                }
                m9846B(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m9846B(arrayList, arrayList2, i2, size);
        }
    }

    /* renamed from: Z */
    public final void m9864Z(Bundle bundle) {
        C9076Hw0 c9076Hw0;
        int i;
        boolean z;
        int i2;
        C1802A c1802a;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f21066w.f22651b.getClassLoader());
                this.f21056m.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f21066w.f22651b.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        C1803B c1803b = this.f21046c;
        HashMap hashMap2 = c1803b.f20938c;
        HashMap hashMap3 = c1803b.f20937b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        C12435od0 c12435od0 = (C12435od0) bundle.getParcelable("state");
        if (c12435od0 == null) {
            return;
        }
        hashMap3.clear();
        Iterator it = c12435od0.f54108a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c9076Hw0 = this.f21058o;
            i = 2;
            if (!hasNext) {
                break;
            }
            Bundle m9790i = c1803b.m9790i(null, (String) it.next());
            if (m9790i != null) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = (AbstractComponentCallbacksC1822o) this.f21042O.f21071a.get(((C1833z) m9790i.getParcelable("state")).f21078b);
                if (abstractComponentCallbacksC1822o != null) {
                    if (m9841M(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC1822o);
                    }
                    c1802a = new C1802A(c9076Hw0, c1803b, abstractComponentCallbacksC1822o, m9790i);
                } else {
                    c1802a = new C1802A(this.f21058o, this.f21046c, this.f21066w.f22651b.getClassLoader(), m9851J(), m9790i);
                }
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                abstractComponentCallbacksC1822o2.mSavedFragmentState = m9790i;
                abstractComponentCallbacksC1822o2.mFragmentManager = this;
                if (m9841M(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC1822o2.mWho + "): " + abstractComponentCallbacksC1822o2);
                }
                c1802a.m9778l(this.f21066w.f22651b.getClassLoader());
                c1803b.m9788g(c1802a);
                c1802a.f20935e = this.f21065v;
            }
        }
        C1832y c1832y = this.f21042O;
        c1832y.getClass();
        Iterator it2 = new ArrayList(c1832y.f21071a.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = (AbstractComponentCallbacksC1822o) it2.next();
            if (hashMap3.get(abstractComponentCallbacksC1822o3.mWho) == null) {
                if (m9841M(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC1822o3 + " that was not found in the set of active Fragments " + c12435od0.f54108a);
                }
                this.f21042O.m9903e(abstractComponentCallbacksC1822o3);
                abstractComponentCallbacksC1822o3.mFragmentManager = this;
                C1802A c1802a2 = new C1802A(c9076Hw0, c1803b, abstractComponentCallbacksC1822o3);
                c1802a2.f20935e = 1;
                c1802a2.m9777k();
                abstractComponentCallbacksC1822o3.mRemoving = true;
                c1802a2.m9777k();
            }
        }
        ArrayList<String> arrayList = c12435od0.f54109b;
        c1803b.f20936a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                AbstractComponentCallbacksC1822o m9783b = c1803b.m9783b(str3);
                if (m9783b == null) {
                    throw new IllegalStateException(AbstractC8323vk.m35203n("No instantiated fragment for (", str3, ")"));
                }
                if (m9841M(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m9783b);
                }
                c1803b.m9782a(m9783b);
            }
        }
        if (c12435od0.f54110c != null) {
            this.f21047d = new ArrayList(c12435od0.f54110c.length);
            int i3 = 0;
            while (true) {
                C1809b[] c1809bArr = c12435od0.f54110c;
                if (i3 >= c1809bArr.length) {
                    break;
                }
                C1809b c1809b = c1809bArr[i3];
                ArrayList arrayList2 = c1809b.f20968b;
                C1808a c1808a = new C1808a(this);
                int[] iArr = c1809b.f20967a;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    C13740wd0 c13740wd0 = new C13740wd0();
                    int i6 = i4 + 1;
                    int i7 = i;
                    c13740wd0.f59826a = iArr[i4];
                    if (m9841M(i7)) {
                        Log.v("FragmentManager", "Instantiate " + c1808a + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    c13740wd0.f59833h = FN0.values()[c1809b.f20969c[i5]];
                    c13740wd0.f59834i = FN0.values()[c1809b.f20970d[i5]];
                    int i8 = i4 + 2;
                    c13740wd0.f59828c = iArr[i6] != 0 ? z : false;
                    int i9 = iArr[i8];
                    c13740wd0.f59829d = i9;
                    int i10 = iArr[i4 + 3];
                    c13740wd0.f59830e = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    c13740wd0.f59831f = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    c13740wd0.f59832g = i13;
                    c1808a.f60476b = i9;
                    c1808a.f60477c = i10;
                    c1808a.f60478d = i12;
                    c1808a.f60479e = i13;
                    c1808a.m35812b(c13740wd0);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                c1808a.f60480f = c1809b.f20971e;
                c1808a.f60483i = c1809b.f20972f;
                c1808a.f60481g = true;
                c1808a.f60484j = c1809b.f20974h;
                c1808a.f60485k = c1809b.f20975i;
                c1808a.f60486l = c1809b.f20976j;
                c1808a.f60487m = c1809b.f20977k;
                c1808a.f60488n = c1809b.f20978l;
                c1808a.f60489o = c1809b.f20979m;
                c1808a.f60490p = c1809b.f20980n;
                c1808a.f20966t = c1809b.f20973g;
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((C13740wd0) c1808a.f60475a.get(i15)).f59827b = c1803b.m9783b(str4);
                    }
                }
                c1808a.m9804f(1);
                if (m9841M(i14)) {
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(i3, "restoreAllState: back stack #", " (index ");
                    m4814u.append(c1808a.f20966t);
                    m4814u.append("): ");
                    m4814u.append(c1808a);
                    Log.v("FragmentManager", m4814u.toString());
                    PrintWriter printWriter = new PrintWriter(new C14040yS0());
                    c1808a.m9808j("  ", printWriter, false);
                    printWriter.close();
                }
                this.f21047d.add(c1808a);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.f21047d = new ArrayList();
        }
        this.f21054k.set(c12435od0.f54111d);
        String str5 = c12435od0.f54112e;
        if (str5 != null) {
            AbstractComponentCallbacksC1822o m9783b2 = c1803b.m9783b(str5);
            this.f21069z = m9783b2;
            m9890r(m9783b2);
        }
        ArrayList arrayList3 = c12435od0.f54113f;
        if (arrayList3 != null) {
            for (int i16 = i2; i16 < arrayList3.size(); i16++) {
                this.f21055l.put((String) arrayList3.get(i16), (C8257ul) c12435od0.f54114g.get(i16));
            }
        }
        this.f21033F = new ArrayDeque(c12435od0.f54115h);
    }

    /* renamed from: a */
    public final C1802A m9865a(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        String str = abstractComponentCallbacksC1822o.mPreviousWho;
        if (str != null) {
            AbstractC13577vd0.m35179c(abstractComponentCallbacksC1822o, str);
        }
        if (m9841M(2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC1822o);
        }
        C1802A m9877g = m9877g(abstractComponentCallbacksC1822o);
        abstractComponentCallbacksC1822o.mFragmentManager = this;
        C1803B c1803b = this.f21046c;
        c1803b.m9788g(m9877g);
        if (!abstractComponentCallbacksC1822o.mDetached) {
            c1803b.m9782a(abstractComponentCallbacksC1822o);
            abstractComponentCallbacksC1822o.mRemoving = false;
            if (abstractComponentCallbacksC1822o.mView == null) {
                abstractComponentCallbacksC1822o.mHiddenChanged = false;
            }
            if (m9842N(abstractComponentCallbacksC1822o)) {
                this.f21034G = true;
            }
        }
        return m9877g;
    }

    /* renamed from: a0 */
    public final Bundle m9866a0() {
        ArrayList arrayList;
        C1809b[] c1809bArr;
        Bundle bundle = new Bundle();
        m9849G();
        m9895w();
        m9898z(true);
        this.f21035H = true;
        this.f21042O.f21076f = true;
        C1803B c1803b = this.f21046c;
        c1803b.getClass();
        HashMap hashMap = c1803b.f20937b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (C1802A c1802a : hashMap.values()) {
            if (c1802a != null) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
                c1803b.m9790i(c1802a.m9780n(), abstractComponentCallbacksC1822o.mWho);
                arrayList2.add(abstractComponentCallbacksC1822o.mWho);
                if (m9841M(2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC1822o + ": " + abstractComponentCallbacksC1822o.mSavedFragmentState);
                }
            }
        }
        HashMap hashMap2 = this.f21046c.f20938c;
        if (!hashMap2.isEmpty()) {
            C1803B c1803b2 = this.f21046c;
            synchronized (c1803b2.f20936a) {
                try {
                    if (c1803b2.f20936a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c1803b2.f20936a.size());
                        Iterator it = c1803b2.f20936a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = (AbstractComponentCallbacksC1822o) it.next();
                            arrayList.add(abstractComponentCallbacksC1822o2.mWho);
                            if (m9841M(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC1822o2.mWho + "): " + abstractComponentCallbacksC1822o2);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.f21047d.size();
            if (size > 0) {
                c1809bArr = new C1809b[size];
                for (int i = 0; i < size; i++) {
                    c1809bArr[i] = new C1809b((C1808a) this.f21047d.get(i));
                    if (m9841M(2)) {
                        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "saveAllState: adding back stack #", ": ");
                        m4814u.append(this.f21047d.get(i));
                        Log.v("FragmentManager", m4814u.toString());
                    }
                }
            } else {
                c1809bArr = null;
            }
            C12435od0 c12435od0 = new C12435od0();
            c12435od0.f54112e = null;
            ArrayList arrayList3 = new ArrayList();
            c12435od0.f54113f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            c12435od0.f54114g = arrayList4;
            c12435od0.f54108a = arrayList2;
            c12435od0.f54109b = arrayList;
            c12435od0.f54110c = c1809bArr;
            c12435od0.f54111d = this.f21054k.get();
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = this.f21069z;
            if (abstractComponentCallbacksC1822o3 != null) {
                c12435od0.f54112e = abstractComponentCallbacksC1822o3.mWho;
            }
            arrayList3.addAll(this.f21055l.keySet());
            arrayList4.addAll(this.f21055l.values());
            c12435od0.f54115h = new ArrayList(this.f21033F);
            bundle.putParcelable("state", c12435od0);
            for (String str : this.f21056m.keySet()) {
                bundle.putBundle(AbstractC8323vk.m35202m("result_", str), (Bundle) this.f21056m.get(str));
            }
            for (String str2 : hashMap2.keySet()) {
                bundle.putBundle(AbstractC8323vk.m35202m("fragment_", str2), (Bundle) hashMap2.get(str2));
            }
        } else if (m9841M(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m9867b(AbstractC10476cd0 abstractC10476cd0, AbstractC10150ad0 abstractC10150ad0, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        String str;
        if (this.f21066w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f21066w = abstractC10476cd0;
        this.f21067x = abstractC10150ad0;
        this.f21068y = abstractComponentCallbacksC1822o;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21059p;
        if (abstractComponentCallbacksC1822o != null) {
            copyOnWriteArrayList.add(new C11292hd0(abstractComponentCallbacksC1822o));
        } else if (abstractC10476cd0 instanceof InterfaceC12762qd0) {
            copyOnWriteArrayList.add((InterfaceC12762qd0) abstractC10476cd0);
        }
        if (this.f21068y != null) {
            m9881i0();
        }
        if (abstractC10476cd0 instanceof InterfaceC9795Vd1) {
            InterfaceC9795Vd1 interfaceC9795Vd1 = (InterfaceC9795Vd1) abstractC10476cd0;
            C9741Ud1 onBackPressedDispatcher = interfaceC9795Vd1.getOnBackPressedDispatcher();
            this.f21050g = onBackPressedDispatcher;
            XN0 xn0 = interfaceC9795Vd1;
            if (abstractComponentCallbacksC1822o != null) {
                xn0 = abstractComponentCallbacksC1822o;
            }
            onBackPressedDispatcher.m7369a(xn0, this.f21053j);
        }
        if (abstractComponentCallbacksC1822o != null) {
            C1832y c1832y = abstractComponentCallbacksC1822o.mFragmentManager.f21042O;
            HashMap hashMap = c1832y.f21072b;
            C1832y c1832y2 = (C1832y) hashMap.get(abstractComponentCallbacksC1822o.mWho);
            if (c1832y2 == null) {
                c1832y2 = new C1832y(c1832y.f21074d);
                hashMap.put(abstractComponentCallbacksC1822o.mWho, c1832y2);
            }
            this.f21042O = c1832y2;
        } else if (abstractC10476cd0 instanceof InterfaceC13449uo2) {
            C13286to2 viewModelStore = ((InterfaceC13449uo2) abstractC10476cd0).getViewModelStore();
            AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
            C8014rH c8014rH = C8014rH.f56040b;
            AbstractC10379bz0.m10865q(c8014rH, "defaultCreationExtras");
            RQ1 rq1 = new RQ1(viewModelStore, C1832y.f21070g, c8014rH);
            XD0 m34068K = AbstractC13019s81.m34068K(C1832y.class);
            String mo8167h = m34068K.mo8167h();
            if (mo8167h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f21042O = (C1832y) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
        } else {
            this.f21042O = new C1832y(false);
        }
        this.f21042O.f21076f = m9855Q();
        this.f21046c.f20939d = this.f21042O;
        Object obj = this.f21066w;
        if ((obj instanceof HL1) && abstractComponentCallbacksC1822o == null) {
            EL1 savedStateRegistry = ((HL1) obj).getSavedStateRegistry();
            savedStateRegistry.m1859c("android:support:fragments", new C1600YA(this, 2));
            Bundle m1857a = savedStateRegistry.m1857a("android:support:fragments");
            if (m1857a != null) {
                m9864Z(m1857a);
            }
        }
        Object obj2 = this.f21066w;
        if (obj2 instanceof InterfaceC1269T4) {
            AbstractC1206S4 activityResultRegistry = ((InterfaceC1269T4) obj2).getActivityResultRegistry();
            if (abstractComponentCallbacksC1822o != null) {
                str = AbstractC0804Lz.m4595l(abstractComponentCallbacksC1822o.mWho, ":", new StringBuilder());
            } else {
                str = "";
            }
            String m35202m = AbstractC8323vk.m35202m("FragmentManager:", str);
            this.f21030C = activityResultRegistry.m6635c(AbstractC0804Lz.m4593j(m35202m, "StartActivityForResult"), new C0673K4(2), new C13893xZ1(this, 18));
            this.f21031D = activityResultRegistry.m6635c(AbstractC0804Lz.m4593j(m35202m, "StartIntentSenderForResult"), new C0673K4(4), new C13132sr2(this, 16));
            this.f21032E = activityResultRegistry.m6635c(AbstractC0804Lz.m4593j(m35202m, "RequestPermissions"), new C0673K4(1), new Q71(this));
        }
        Object obj3 = this.f21066w;
        if (obj3 instanceof InterfaceC9903Xd1) {
            ((InterfaceC9903Xd1) obj3).addOnConfigurationChangedListener(this.f21060q);
        }
        Object obj4 = this.f21066w;
        if (obj4 instanceof InterfaceC12439oe1) {
            ((InterfaceC12439oe1) obj4).addOnTrimMemoryListener(this.f21061r);
        }
        Object obj5 = this.f21066w;
        if (obj5 instanceof InterfaceC10970fe1) {
            ((InterfaceC10970fe1) obj5).addOnMultiWindowModeChangedListener(this.f21062s);
        }
        Object obj6 = this.f21066w;
        if (obj6 instanceof InterfaceC11133ge1) {
            ((InterfaceC11133ge1) obj6).addOnPictureInPictureModeChangedListener(this.f21063t);
        }
        Object obj7 = this.f21066w;
        if ((obj7 instanceof InterfaceC12914rZ0) && abstractComponentCallbacksC1822o == null) {
            ((InterfaceC12914rZ0) obj7).addMenuProvider(this.f21064u);
        }
    }

    /* renamed from: b0 */
    public final void m9868b0() {
        synchronized (this.f21044a) {
            try {
                if (this.f21044a.size() == 1) {
                    this.f21066w.f22652c.removeCallbacks(this.f21043P);
                    this.f21066w.f22652c.post(this.f21043P);
                    m9881i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m9869c(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (m9841M(2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC1822o);
        }
        if (abstractComponentCallbacksC1822o.mDetached) {
            abstractComponentCallbacksC1822o.mDetached = false;
            if (abstractComponentCallbacksC1822o.mAdded) {
                return;
            }
            this.f21046c.m9782a(abstractComponentCallbacksC1822o);
            if (m9841M(2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC1822o);
            }
            if (m9842N(abstractComponentCallbacksC1822o)) {
                this.f21034G = true;
            }
        }
    }

    /* renamed from: c0 */
    public final void m9870c0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        ViewGroup m9850I = m9850I(abstractComponentCallbacksC1822o);
        if (m9850I == null || !(m9850I instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m9850I).setDrawDisappearingViewsLast(!z);
    }

    /* renamed from: d */
    public final void m9871d() {
        this.f21045b = false;
        this.f21040M.clear();
        this.f21039L.clear();
    }

    /* renamed from: d0 */
    public final void m9872d0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, FN0 fn0) {
        if (abstractComponentCallbacksC1822o.equals(this.f21046c.m9783b(abstractComponentCallbacksC1822o.mWho)) && (abstractComponentCallbacksC1822o.mHost == null || abstractComponentCallbacksC1822o.mFragmentManager == this)) {
            abstractComponentCallbacksC1822o.mMaxState = fn0;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1822o + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: e */
    public final HashSet m9873e() {
        C1815h c1815h;
        HashSet hashSet = new HashSet();
        Iterator it = this.f21046c.m9785d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C1802A) it.next()).f20933c.mContainer;
            if (viewGroup != null) {
                AbstractC10379bz0.m10865q(m9852K(), "factory");
                Object tag = viewGroup.getTag(2131362548);
                if (tag instanceof C1815h) {
                    c1815h = (C1815h) tag;
                } else {
                    c1815h = new C1815h(viewGroup);
                    viewGroup.setTag(2131362548, c1815h);
                }
                hashSet.add(c1815h);
            }
        }
        return hashSet;
    }

    /* renamed from: e0 */
    public final void m9874e0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (abstractComponentCallbacksC1822o != null) {
            if (!abstractComponentCallbacksC1822o.equals(this.f21046c.m9783b(abstractComponentCallbacksC1822o.mWho)) || (abstractComponentCallbacksC1822o.mHost != null && abstractComponentCallbacksC1822o.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1822o + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = this.f21069z;
        this.f21069z = abstractComponentCallbacksC1822o;
        m9890r(abstractComponentCallbacksC1822o2);
        m9890r(this.f21069z);
    }

    /* renamed from: f */
    public final HashSet m9875f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((C1808a) arrayList.get(i)).f60475a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) it.next()).f59827b;
                if (abstractComponentCallbacksC1822o != null && (viewGroup = abstractComponentCallbacksC1822o.mContainer) != null) {
                    hashSet.add(C1815h.m9818j(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* renamed from: f0 */
    public final void m9876f0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        ViewGroup m9850I = m9850I(abstractComponentCallbacksC1822o);
        if (m9850I != null) {
            if (abstractComponentCallbacksC1822o.getPopExitAnim() + abstractComponentCallbacksC1822o.getPopEnterAnim() + abstractComponentCallbacksC1822o.getExitAnim() + abstractComponentCallbacksC1822o.getEnterAnim() > 0) {
                if (m9850I.getTag(2131362657) == null) {
                    m9850I.setTag(2131362657, abstractComponentCallbacksC1822o);
                }
                ((AbstractComponentCallbacksC1822o) m9850I.getTag(2131362657)).setPopDirection(abstractComponentCallbacksC1822o.getPopDirection());
            }
        }
    }

    /* renamed from: g */
    public final C1802A m9877g(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        String str = abstractComponentCallbacksC1822o.mWho;
        C1803B c1803b = this.f21046c;
        C1802A c1802a = (C1802A) c1803b.f20937b.get(str);
        if (c1802a != null) {
            return c1802a;
        }
        C1802A c1802a2 = new C1802A(this.f21058o, c1803b, abstractComponentCallbacksC1822o);
        c1802a2.m9778l(this.f21066w.f22651b.getClassLoader());
        c1802a2.f20935e = this.f21065v;
        return c1802a2;
    }

    /* renamed from: h */
    public final void m9878h(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (m9841M(2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC1822o);
        }
        if (abstractComponentCallbacksC1822o.mDetached) {
            return;
        }
        abstractComponentCallbacksC1822o.mDetached = true;
        if (abstractComponentCallbacksC1822o.mAdded) {
            if (m9841M(2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC1822o);
            }
            C1803B c1803b = this.f21046c;
            synchronized (c1803b.f20936a) {
                c1803b.f20936a.remove(abstractComponentCallbacksC1822o);
            }
            abstractComponentCallbacksC1822o.mAdded = false;
            if (m9842N(abstractComponentCallbacksC1822o)) {
                this.f21034G = true;
            }
            m9876f0(abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: h0 */
    public final void m9879h0(IllegalStateException illegalStateException) {
        AbstractC6925S.m30751h("FragmentManager", illegalStateException.getMessage());
        AbstractC6925S.m30751h("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C14040yS0());
        AbstractC10476cd0 abstractC10476cd0 = this.f21066w;
        if (abstractC10476cd0 == null) {
            try {
                m9894v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                AbstractC6925S.m30752i("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            ((C1826s) abstractC10476cd0).f21019e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            AbstractC6925S.m30752i("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* renamed from: i */
    public final void m9880i(boolean z, Configuration configuration) {
        if (z && (this.f21066w instanceof InterfaceC9903Xd1)) {
            m9879h0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.performConfigurationChanged(configuration);
                if (z) {
                    abstractComponentCallbacksC1822o.mChildFragmentManager.m9880i(true, configuration);
                }
            }
        }
    }

    /* renamed from: i0 */
    public final void m9881i0() {
        synchronized (this.f21044a) {
            try {
                if (!this.f21044a.isEmpty()) {
                    this.f21053j.setEnabled(true);
                    if (m9841M(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.f21047d.size() + (this.f21051h != null ? 1 : 0) > 0 && m9843P(this.f21068y);
                if (m9841M(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.f21053j.setEnabled(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: j */
    public final boolean m9882j(MenuItem menuItem) {
        if (this.f21065v < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null && abstractComponentCallbacksC1822o.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m9883k(Menu menu, MenuInflater menuInflater) {
        if (this.f21065v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null && abstractComponentCallbacksC1822o.isMenuVisible() && abstractComponentCallbacksC1822o.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(abstractComponentCallbacksC1822o);
                z = true;
            }
        }
        if (this.f21048e != null) {
            for (int i = 0; i < this.f21048e.size(); i++) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = (AbstractComponentCallbacksC1822o) this.f21048e.get(i);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC1822o2)) {
                    abstractComponentCallbacksC1822o2.onDestroyOptionsMenu();
                }
            }
        }
        this.f21048e = arrayList;
        return z;
    }

    /* renamed from: l */
    public final void m9884l() {
        boolean z = true;
        this.f21037J = true;
        m9898z(true);
        m9895w();
        AbstractC10476cd0 abstractC10476cd0 = this.f21066w;
        boolean z2 = abstractC10476cd0 instanceof InterfaceC13449uo2;
        C1803B c1803b = this.f21046c;
        if (z2) {
            z = c1803b.f20939d.f21075e;
        } else {
            FragmentActivity fragmentActivity = abstractC10476cd0.f22651b;
            if (fragmentActivity != null) {
                z = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.f21055l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C8257ul) it.next()).f58631a.iterator();
                while (it2.hasNext()) {
                    c1803b.f20939d.m9901c((String) it2.next(), false);
                }
            }
        }
        m9893u(-1);
        Object obj = this.f21066w;
        if (obj instanceof InterfaceC12439oe1) {
            ((InterfaceC12439oe1) obj).removeOnTrimMemoryListener(this.f21061r);
        }
        Object obj2 = this.f21066w;
        if (obj2 instanceof InterfaceC9903Xd1) {
            ((InterfaceC9903Xd1) obj2).removeOnConfigurationChangedListener(this.f21060q);
        }
        Object obj3 = this.f21066w;
        if (obj3 instanceof InterfaceC10970fe1) {
            ((InterfaceC10970fe1) obj3).removeOnMultiWindowModeChangedListener(this.f21062s);
        }
        Object obj4 = this.f21066w;
        if (obj4 instanceof InterfaceC11133ge1) {
            ((InterfaceC11133ge1) obj4).removeOnPictureInPictureModeChangedListener(this.f21063t);
        }
        Object obj5 = this.f21066w;
        if ((obj5 instanceof InterfaceC12914rZ0) && this.f21068y == null) {
            ((InterfaceC12914rZ0) obj5).removeMenuProvider(this.f21064u);
        }
        this.f21066w = null;
        this.f21067x = null;
        this.f21068y = null;
        if (this.f21050g != null) {
            this.f21053j.remove();
            this.f21050g = null;
        }
        C1141R4 c1141r4 = this.f21030C;
        if (c1141r4 != null) {
            c1141r4.m6196b();
            this.f21031D.m6196b();
            this.f21032E.m6196b();
        }
    }

    /* renamed from: m */
    public final void m9885m(boolean z) {
        if (z && (this.f21066w instanceof InterfaceC12439oe1)) {
            m9879h0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.performLowMemory();
                if (z) {
                    abstractComponentCallbacksC1822o.mChildFragmentManager.m9885m(true);
                }
            }
        }
    }

    /* renamed from: n */
    public final void m9886n(boolean z, boolean z2) {
        if (z2 && (this.f21066w instanceof InterfaceC10970fe1)) {
            m9879h0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.performMultiWindowModeChanged(z);
                if (z2) {
                    abstractComponentCallbacksC1822o.mChildFragmentManager.m9886n(z, true);
                }
            }
        }
    }

    /* renamed from: o */
    public final void m9887o() {
        Iterator it = this.f21046c.m9786e().iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = (AbstractComponentCallbacksC1822o) it.next();
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.onHiddenChanged(abstractComponentCallbacksC1822o.isHidden());
                abstractComponentCallbacksC1822o.mChildFragmentManager.m9887o();
            }
        }
    }

    /* renamed from: p */
    public final boolean m9888p(MenuItem menuItem) {
        if (this.f21065v < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null && abstractComponentCallbacksC1822o.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public final void m9889q(Menu menu) {
        if (this.f21065v < 1) {
            return;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.performOptionsMenuClosed(menu);
            }
        }
    }

    /* renamed from: r */
    public final void m9890r(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (abstractComponentCallbacksC1822o != null) {
            if (abstractComponentCallbacksC1822o.equals(this.f21046c.m9783b(abstractComponentCallbacksC1822o.mWho))) {
                abstractComponentCallbacksC1822o.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    /* renamed from: s */
    public final void m9891s(boolean z, boolean z2) {
        if (z2 && (this.f21066w instanceof InterfaceC11133ge1)) {
            m9879h0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                abstractComponentCallbacksC1822o.performPictureInPictureModeChanged(z);
                if (z2) {
                    abstractComponentCallbacksC1822o.mChildFragmentManager.m9891s(z, true);
                }
            }
        }
    }

    /* renamed from: t */
    public final boolean m9892t(Menu menu) {
        boolean z = false;
        if (this.f21065v < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : this.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null && abstractComponentCallbacksC1822o.isMenuVisible() && abstractComponentCallbacksC1822o.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21068y;
        if (abstractComponentCallbacksC1822o != null) {
            sb.append(abstractComponentCallbacksC1822o.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f21068y)));
            sb.append("}");
        } else {
            AbstractC10476cd0 abstractC10476cd0 = this.f21066w;
            if (abstractC10476cd0 != null) {
                sb.append(abstractC10476cd0.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f21066w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public final void m9893u(int i) {
        try {
            this.f21045b = true;
            for (C1802A c1802a : this.f21046c.f20937b.values()) {
                if (c1802a != null) {
                    c1802a.f20935e = i;
                }
            }
            m9856R(i, false);
            Iterator it = m9873e().iterator();
            while (it.hasNext()) {
                ((C1815h) it.next()).m9827i();
            }
            this.f21045b = false;
            m9898z(true);
        } catch (Throwable th) {
            this.f21045b = false;
            throw th;
        }
    }

    /* renamed from: v */
    public final void m9894v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String m4593j = AbstractC0804Lz.m4593j(str, "    ");
        C1803B c1803b = this.f21046c;
        ArrayList arrayList = c1803b.f20936a;
        String m4593j2 = AbstractC0804Lz.m4593j(str, "    ");
        HashMap hashMap = c1803b.f20937b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C1802A c1802a : hashMap.values()) {
                printWriter.print(str);
                if (c1802a != null) {
                    AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
                    printWriter.println(abstractComponentCallbacksC1822o);
                    abstractComponentCallbacksC1822o.dump(m4593j2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = (AbstractComponentCallbacksC1822o) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1822o2.toString());
            }
        }
        ArrayList arrayList2 = this.f21048e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o3 = (AbstractComponentCallbacksC1822o) this.f21048e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1822o3.toString());
            }
        }
        int size3 = this.f21047d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                C1808a c1808a = (C1808a) this.f21047d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(c1808a.toString());
                c1808a.m9808j(m4593j, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f21054k.get());
        synchronized (this.f21044a) {
            try {
                int size4 = this.f21044a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (InterfaceC11944ld0) this.f21044a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f21066w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f21067x);
        if (this.f21068y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f21068y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f21065v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f21035H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f21036I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f21037J);
        if (this.f21034G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f21034G);
        }
    }

    /* renamed from: w */
    public final void m9895w() {
        Iterator it = m9873e().iterator();
        while (it.hasNext()) {
            ((C1815h) it.next()).m9827i();
        }
    }

    /* renamed from: x */
    public final void m9896x(InterfaceC11944ld0 interfaceC11944ld0, boolean z) {
        if (!z) {
            if (this.f21066w == null) {
                if (!this.f21037J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (m9855Q()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f21044a) {
            try {
                if (this.f21066w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f21044a.add(interfaceC11944ld0);
                    m9868b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: y */
    public final void m9897y(boolean z) {
        if (this.f21045b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f21066w == null) {
            if (!this.f21037J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f21066w.f22652c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && m9855Q()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f21039L == null) {
            this.f21039L = new ArrayList();
            this.f21040M = new ArrayList();
        }
    }

    /* renamed from: z */
    public final boolean m9898z(boolean z) {
        boolean z2;
        C1808a c1808a;
        m9897y(z);
        if (!this.f21052i && (c1808a = this.f21051h) != null) {
            c1808a.f20965s = false;
            c1808a.m9805g();
            if (m9841M(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f21051h + " as part of execPendingActions for actions " + this.f21044a);
            }
            this.f21051h.m9806h(false, false);
            this.f21044a.add(0, this.f21051h);
            Iterator it = this.f21051h.f60475a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = ((C13740wd0) it.next()).f59827b;
                if (abstractComponentCallbacksC1822o != null) {
                    abstractComponentCallbacksC1822o.mTransitioning = false;
                }
            }
            this.f21051h = null;
        }
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.f21039L;
            ArrayList arrayList2 = this.f21040M;
            synchronized (this.f21044a) {
                if (this.f21044a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.f21044a.size();
                        z2 = false;
                        for (int i = 0; i < size; i++) {
                            z2 |= ((InterfaceC11944ld0) this.f21044a.get(i)).mo9802a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z2) {
                break;
            }
            this.f21045b = true;
            try {
                m9863Y(this.f21039L, this.f21040M);
                m9871d();
                z3 = true;
            } catch (Throwable th) {
                m9871d();
                throw th;
            }
        }
        m9881i0();
        if (this.f21038K) {
            this.f21038K = false;
            Iterator it2 = this.f21046c.m9785d().iterator();
            while (it2.hasNext()) {
                C1802A c1802a = (C1802A) it2.next();
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1802a.f20933c;
                if (abstractComponentCallbacksC1822o2.mDeferStart) {
                    if (this.f21045b) {
                        this.f21038K = true;
                    } else {
                        abstractComponentCallbacksC1822o2.mDeferStart = false;
                        c1802a.m9777k();
                    }
                }
            }
        }
        this.f21046c.f20937b.values().removeAll(Collections.singleton(null));
        return z3;
    }
}
