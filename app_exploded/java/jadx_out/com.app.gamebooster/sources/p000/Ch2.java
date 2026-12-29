package p000;

import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseBooleanArray;
import android.view.View;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Ch2 {

    /* renamed from: a */
    public final Object f2155a;

    /* renamed from: b */
    public final EventDispatcher f2156b;

    /* renamed from: c */
    public final ReactApplicationContext f2157c;

    /* renamed from: d */
    public final C13390uS1 f2158d;

    /* renamed from: e */
    public final ComponentCallbacks2C10185ao2 f2159e;

    /* renamed from: f */
    public final C10820ei2 f2160f;

    /* renamed from: g */
    public final O61 f2161g;

    /* renamed from: h */
    public final int[] f2162h;

    /* renamed from: i */
    public long f2163i;

    /* renamed from: j */
    public volatile boolean f2164j;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public Ch2(ReactApplicationContext reactApplicationContext, ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2, C10878f20 c10878f20, int i) {
        this(reactApplicationContext, componentCallbacks2C10185ao2, new C10820ei2(reactApplicationContext, new N61(componentCallbacks2C10185ao2), i), c10878f20);
    }

    /* renamed from: a */
    public final void m1361a(InterfaceC10746eC1 interfaceC10746eC1, float f, float f2, ArrayList arrayList) {
        YogaNodeJNIBase yogaNodeJNIBase;
        YogaNodeJNIBase yogaNodeJNIBase2;
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        boolean z = true;
        boolean z2 = c10909fC1.f44798f || c10909fC1.m29393r() || ((yogaNodeJNIBase2 = c10909fC1.f44813u) != null && YogaNative.jni_YGNodeIsDirtyJNI(yogaNodeJNIBase2.f26898f));
        YogaNodeJNIBase yogaNodeJNIBase3 = c10909fC1.f44813u;
        if (z2) {
            if (c10909fC1.m29393r()) {
                float m16296e = yogaNodeJNIBase3.m16296e();
                float m16297f = yogaNodeJNIBase3.m16297f();
                float f3 = f + m16296e;
                int round = Math.round(f3);
                float f4 = f2 + m16297f;
                int round2 = Math.round(f4);
                int round3 = Math.round(yogaNodeJNIBase3.m16295d() + f3);
                int round4 = Math.round(yogaNodeJNIBase3.m16293b() + f4);
                int round5 = Math.round(m16296e);
                int round6 = Math.round(m16297f);
                int i = round3 - round;
                int i2 = round4 - round2;
                if ((round5 != c10909fC1.f44806n || round6 != c10909fC1.f44807o || i != c10909fC1.f44808p || i2 != c10909fC1.f44809q) && c10909fC1.f44797e) {
                    int i3 = c10909fC1.f44793a;
                    C13390uS1 c13390uS1 = this.f2158d;
                    c13390uS1.f58454c.m3989p();
                    if (!c13390uS1.f58453b.get(i3)) {
                        arrayList.add(c10909fC1);
                    }
                }
            }
            ArrayList mo1841d = c10909fC1.mo1841d();
            if (mo1841d != null) {
                Iterator it = mo1841d.iterator();
                while (it.hasNext()) {
                    m1361a((InterfaceC10746eC1) it.next(), yogaNodeJNIBase3.m16296e() + f, yogaNodeJNIBase3.m16297f() + f2, arrayList);
                }
            }
            boolean z3 = c10909fC1.f44798f;
            C10820ei2 c10820ei2 = this.f2160f;
            if (z3) {
                c10909fC1.mo120u(c10820ei2);
            }
            boolean m29393r = c10909fC1.m29393r();
            O61 o61 = this.f2161g;
            if (m29393r) {
                float m16296e2 = yogaNodeJNIBase3.m16296e();
                float m16297f2 = yogaNodeJNIBase3.m16297f();
                float f5 = f + m16296e2;
                int round7 = Math.round(f5);
                float f6 = f2 + m16297f2;
                int round8 = Math.round(f6);
                int round9 = Math.round(yogaNodeJNIBase3.m16295d() + f5);
                int round10 = Math.round(yogaNodeJNIBase3.m16293b() + f6);
                int round11 = Math.round(m16296e2);
                int round12 = Math.round(m16297f2);
                int i4 = round9 - round7;
                int i5 = round10 - round8;
                if (round11 == c10909fC1.f44806n && round12 == c10909fC1.f44807o && i4 == c10909fC1.f44808p && i5 == c10909fC1.f44809q) {
                    z = false;
                }
                c10909fC1.f44806n = round11;
                c10909fC1.f44807o = round12;
                c10909fC1.f44808p = i4;
                c10909fC1.f44809q = i5;
                if (z) {
                    if (o61 != null) {
                        o61.m5173d(c10909fC1);
                    } else {
                        c10820ei2.f44319h.add(new C10330bi2(c10820ei2, c10909fC1.f44800h.f44793a, c10909fC1.f44793a, round11, round12, i4, i5, yogaNodeJNIBase3.m16292a()));
                    }
                }
            }
            c10909fC1.f44798f = false;
            if (c10909fC1.m29393r() && (yogaNodeJNIBase = c10909fC1.f44813u) != null) {
                yogaNodeJNIBase.m16299h();
            }
            o61.f10655c.clear();
        }
    }

    /* renamed from: b */
    public final void m1362b(InterfaceC10746eC1 interfaceC10746eC1) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        String str = c10909fC1.f44794b;
        R81.m6236m(str);
        NativeModule m10469a = this.f2159e.m10469a(str);
        if (!(m10469a instanceof InterfaceC12961rp0)) {
            StringBuilder sb = new StringBuilder("Trying to use view ");
            String str2 = c10909fC1.f44794b;
            R81.m6236m(str2);
            sb.append(str2);
            sb.append(" as a parent, but its Manager doesn't extends ViewGroupManager");
            throw new IllegalViewOperationException(sb.toString());
        }
        if (((InterfaceC12961rp0) m10469a).needsCustomLayoutForChildren()) {
            StringBuilder sb2 = new StringBuilder("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (");
            String str3 = c10909fC1.f44794b;
            R81.m6236m(str3);
            sb2.append(str3);
            sb2.append("). Use measure instead.");
            throw new IllegalViewOperationException(sb2.toString());
        }
    }

    /* renamed from: c */
    public final void m1363c(InterfaceC10746eC1 interfaceC10746eC1) {
        new ArrayList().add("rootTag: " + String.valueOf(((C10909fC1) interfaceC10746eC1).f44793a));
        AbstractC11621je0.m31682i("cssRoot.calculateLayout".concat(""));
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            int intValue = ((C10909fC1) interfaceC10746eC1).f44814v.intValue();
            int intValue2 = ((C10909fC1) interfaceC10746eC1).f44815w.intValue();
            float f = Float.NaN;
            float size = View.MeasureSpec.getMode(intValue) == 0 ? Float.NaN : View.MeasureSpec.getSize(intValue);
            if (View.MeasureSpec.getMode(intValue2) != 0) {
                f = View.MeasureSpec.getSize(intValue2);
            }
            ((C10909fC1) interfaceC10746eC1).m29385j(size, f);
        } finally {
            Trace.endSection();
            this.f2163i = SystemClock.uptimeMillis() - uptimeMillis;
        }
    }

    /* renamed from: d */
    public final boolean m1364d(int i, String str) {
        if (this.f2158d.m34905a(i) != null) {
            return true;
        }
        AbstractC13498v50.m35073s("ReactNative", "Unable to execute operation " + str + " on view with tag: " + i + ", since the view does not exist");
        return false;
    }

    /* renamed from: e */
    public final void m1365e(int i) {
        new ArrayList().add("batchId: " + String.valueOf(i));
        AbstractC11621je0.m31682i("UIImplementation.dispatchViewUpdates".concat(""));
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            m1371k();
            this.f2161g.f10655c.clear();
            this.f2160f.m29178a(i, uptimeMillis, this.f2163i);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: f */
    public final void m1366f() {
        C10820ei2 c10820ei2 = this.f2160f;
        if (c10820ei2.f44319h.isEmpty() && c10820ei2.f44318g.isEmpty()) {
            m1365e(-1);
        }
    }

    /* renamed from: g */
    public final void m1367g(InterfaceC10746eC1 interfaceC10746eC1, C11398iC1 c11398iC1) {
        if (interfaceC10746eC1.mo7869e()) {
            return;
        }
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        S92 s92 = c10909fC1.f44796d;
        R81.m6236m(s92);
        O61 o61 = this.f2161g;
        o61.getClass();
        String str = c10909fC1.f44794b;
        R81.m6236m(str);
        c10909fC1.m29378A(str.equals(ReactViewManager.REACT_CLASS) && O61.m5169f(c11398iC1));
        if (c10909fC1.m29389n() != Z51.f18991c) {
            C10820ei2 c10820ei2 = o61.f10653a;
            int i = c10909fC1.f44793a;
            String str2 = c10909fC1.f44794b;
            R81.m6236m(str2);
            c10820ei2.m29179b(s92, i, str2, c11398iC1);
        }
    }

    /* renamed from: h */
    public final void m1368h(int i, int i2, int[] iArr) {
        int i3;
        int i4;
        C13390uS1 c13390uS1 = this.f2158d;
        InterfaceC10746eC1 m34905a = c13390uS1.m34905a(i);
        InterfaceC10746eC1 m34905a2 = c13390uS1.m34905a(i2);
        if (m34905a == null || m34905a2 == null) {
            StringBuilder sb = new StringBuilder("Tag ");
            if (m34905a != null) {
                i = i2;
            }
            throw new IllegalViewOperationException(AbstractC0804Lz.m4590g(i, " does not exist", sb));
        }
        if (m34905a != m34905a2) {
            for (C10909fC1 c10909fC1 = ((C10909fC1) m34905a).f44800h; c10909fC1 != m34905a2; c10909fC1 = c10909fC1.f44800h) {
                if (c10909fC1 == null) {
                    throw new IllegalViewOperationException(GD0.m2524f(i2, "Tag ", i, " is not an ancestor of tag "));
                }
            }
        }
        if (m34905a == m34905a2 || m34905a.mo7869e()) {
            i3 = 0;
            i4 = 0;
        } else {
            C10909fC1 c10909fC12 = (C10909fC1) m34905a;
            YogaNodeJNIBase yogaNodeJNIBase = c10909fC12.f44813u;
            i4 = Math.round(yogaNodeJNIBase.m16296e());
            i3 = Math.round(yogaNodeJNIBase.m16297f());
            for (C10909fC1 c10909fC13 = c10909fC12.f44800h; c10909fC13 != m34905a2; c10909fC13 = c10909fC13.f44800h) {
                R81.m6236m(c10909fC13);
                YogaNodeJNIBase yogaNodeJNIBase2 = c10909fC13.f44813u;
                m1362b(c10909fC13);
                i4 += Math.round(yogaNodeJNIBase2.m16296e());
                i3 += Math.round(yogaNodeJNIBase2.m16297f());
            }
            m1362b(m34905a2);
        }
        iArr[0] = i4;
        iArr[1] = i3;
        C10909fC1 c10909fC14 = (C10909fC1) m34905a;
        iArr[2] = c10909fC14.f44808p;
        iArr[3] = c10909fC14.f44809q;
    }

    /* renamed from: i */
    public final void m1369i(InterfaceC10746eC1 interfaceC10746eC1) {
        YogaNodeJNIBase yogaNodeJNIBase;
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        if (c10909fC1.f44798f || c10909fC1.m29393r() || ((yogaNodeJNIBase = c10909fC1.f44813u) != null && YogaNative.jni_YGNodeIsDirtyJNI(yogaNodeJNIBase.f26898f))) {
            for (int i = 0; i < c10909fC1.m29388m(); i++) {
                m1369i(c10909fC1.m29387l(i));
            }
            c10909fC1.mo1842f(this.f2161g);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: j */
    public final void m1370j(InterfaceC10746eC1 interfaceC10746eC1) {
        int i = O61.f10652d;
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        ArrayList arrayList = c10909fC1.f44805m;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C10909fC1) c10909fC1.f44805m.get(size)).f44804l = null;
            }
            c10909fC1.f44805m.clear();
        }
        int i2 = c10909fC1.f44793a;
        C13390uS1 c13390uS1 = this.f2158d;
        c13390uS1.f58454c.m3989p();
        if (c13390uS1.f58453b.get(i2)) {
            throw new IllegalViewOperationException(GD0.m2526h(i2, "Trying to remove root node ", " without using removeRootNode!"));
        }
        c13390uS1.f58452a.remove(i2);
        for (int m29388m = c10909fC1.m29388m() - 1; m29388m >= 0; m29388m--) {
            m1370j(c10909fC1.m29387l(m29388m));
        }
        YogaNodeJNIBase yogaNodeJNIBase = c10909fC1.f44813u;
        if (c10909fC1.m29388m() == 0) {
            return;
        }
        int i3 = 0;
        for (int m29388m2 = c10909fC1.m29388m() - 1; m29388m2 >= 0; m29388m2--) {
            if (yogaNodeJNIBase != null && !c10909fC1.mo119s()) {
                yogaNodeJNIBase.m16300i(m29388m2);
            }
            C10909fC1 m29387l = c10909fC1.m29387l(m29388m2);
            m29387l.f44800h = null;
            i3 += m29387l.m29392q();
            YogaNodeJNIBase yogaNodeJNIBase2 = m29387l.f44813u;
            if (yogaNodeJNIBase2 != null) {
                yogaNodeJNIBase2.m16301j();
                ((C0664Jx) AbstractC10699dw2.f43715a.getValue()).mo3939a(yogaNodeJNIBase2);
            }
        }
        ArrayList arrayList2 = c10909fC1.f44799g;
        R81.m6236m(arrayList2);
        arrayList2.clear();
        c10909fC1.mo1843t();
        c10909fC1.f44803k -= i3;
        c10909fC1.m29382E(-i3);
    }

    /* renamed from: k */
    public final void m1371k() {
        C13390uS1 c13390uS1 = this.f2158d;
        AbstractC13263th0.m34717h("UIImplementation.updateViewHierarchy");
        int i = 0;
        while (true) {
            try {
                K71 k71 = c13390uS1.f58454c;
                SparseBooleanArray sparseBooleanArray = c13390uS1.f58453b;
                k71.m3989p();
                if (i >= sparseBooleanArray.size()) {
                    return;
                }
                c13390uS1.f58454c.m3989p();
                InterfaceC10746eC1 m34905a = c13390uS1.m34905a(sparseBooleanArray.keyAt(i));
                if (((C10909fC1) m34905a).f44814v != null && ((C10909fC1) m34905a).f44815w != null) {
                    new ArrayList().add("rootTag: " + String.valueOf(((C10909fC1) m34905a).f44793a));
                    AbstractC11621je0.m31682i("UIImplementation.notifyOnBeforeLayoutRecursive".concat(""));
                    try {
                        m1369i(m34905a);
                        Trace.endSection();
                        m1363c(m34905a);
                        new ArrayList().add("rootTag: " + String.valueOf(((C10909fC1) m34905a).f44793a));
                        AbstractC11621je0.m31682i("UIImplementation.applyUpdatesRecursive".concat(""));
                        try {
                            ArrayList arrayList = new ArrayList();
                            m1361a(m34905a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, arrayList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                InterfaceC10746eC1 interfaceC10746eC1 = (InterfaceC10746eC1) it.next();
                                EventDispatcher eventDispatcher = this.f2156b;
                                int i2 = ((C10909fC1) interfaceC10746eC1).f44793a;
                                int i3 = ((C10909fC1) interfaceC10746eC1).f44806n;
                                int i4 = ((C10909fC1) interfaceC10746eC1).f44807o;
                                int i5 = ((C10909fC1) interfaceC10746eC1).f44808p;
                                int i6 = ((C10909fC1) interfaceC10746eC1).f44809q;
                                C10644de1 c10644de1 = (C10644de1) C10644de1.f43496e.mo3940b();
                                if (c10644de1 == null) {
                                    c10644de1 = new C10644de1();
                                }
                                c10644de1.init(-1, i2);
                                c10644de1.f43497a = i3;
                                c10644de1.f43498b = i4;
                                c10644de1.f43499c = i5;
                                c10644de1.f43500d = i6;
                                eventDispatcher.mo85g(c10644de1);
                            }
                            Trace.endSection();
                        } finally {
                        }
                    } finally {
                    }
                }
                i++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Ch2(ReactApplicationContext reactApplicationContext, ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2, C10820ei2 c10820ei2, EventDispatcher eventDispatcher) {
        this.f2155a = new Object();
        C13390uS1 c13390uS1 = new C13390uS1();
        this.f2158d = c13390uS1;
        this.f2162h = new int[4];
        this.f2163i = 0L;
        this.f2164j = true;
        this.f2157c = reactApplicationContext;
        this.f2159e = componentCallbacks2C10185ao2;
        this.f2160f = c10820ei2;
        this.f2161g = new O61(c10820ei2, c13390uS1);
        this.f2156b = eventDispatcher;
    }
}
