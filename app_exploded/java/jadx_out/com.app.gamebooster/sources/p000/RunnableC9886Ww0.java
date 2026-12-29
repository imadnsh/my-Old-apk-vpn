package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import com.ironsource.mediationsdk.C5142d;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: Ww0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC9886Ww0 extends AbstractC12320nt2 implements Runnable, InterfaceC9255Ld1, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public boolean f17295a;

    /* renamed from: b */
    public int f17296b;

    /* renamed from: c */
    public Qt2 f17297c;

    /* renamed from: d */
    public final O31 f17298d;

    /* renamed from: e */
    public final C9271Ll1 f17299e;

    /* renamed from: f */
    public final E31 f17300f;

    /* renamed from: g */
    public final C11930lX1 f17301g;

    public RunnableC9886Ww0() {
        super(1);
        O31 o31 = new O31(9);
        InterfaceC10203au2.f21572a.getClass();
        o31.m5141m(Zt2.f19671b, new C12323nu2("caption bar"));
        o31.m5141m(Zt2.f19672c, new C12323nu2("display cutout"));
        o31.m5141m(Zt2.f19673d, new C12323nu2("ime"));
        o31.m5141m(Zt2.f19674e, new C12323nu2("mandatory system gestures"));
        o31.m5141m(Zt2.f19675f, new C12323nu2("navigation bars"));
        o31.m5141m(Zt2.f19676g, new C12323nu2("status bars"));
        o31.m5141m(Zt2.f19677h, new C12323nu2("system gestures"));
        o31.m5141m(Zt2.f19678i, new C12323nu2("tappable element"));
        o31.m5141m(Zt2.f19679j, new C12323nu2(C5142d.f36190h));
        this.f17298d = o31;
        this.f17299e = new C9271Ll1(0);
        this.f17300f = new E31(4);
        this.f17301g = new C11930lX1();
    }

    /* renamed from: a */
    public final void m8083a(Qt2 qt2) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        Object[] objArr2;
        long j2;
        int i;
        C12515p31 c12515p31 = AbstractC10530cu2.f42883a;
        int[] iArr3 = c12515p31.f60032b;
        Object[] objArr3 = c12515p31.f60033c;
        long[] jArr3 = c12515p31.f60031a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j3 = jArr3[i2];
                z = true;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j3 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            InterfaceC10203au2 interfaceC10203au2 = (InterfaceC10203au2) objArr3[i6];
                            C9670Sw0 mo2445g = qt2.f12764a.mo2445g(i7);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long j4 = (mo2445g.f14252a << 48) | (mo2445g.f14253b << 32) | (mo2445g.f14254c << 16) | mo2445g.f14255d;
                            Object m5135g = this.f17298d.m5135g(interfaceC10203au2);
                            AbstractC10379bz0.m10862n(m5135g);
                            C12323nu2 c12323nu2 = (C12323nu2) m5135g;
                            j2 = j3;
                            if (!R81.m6246w(j4, c12323nu2.f53619h)) {
                                c12323nu2.f53619h = j4;
                                z2 = true;
                                if (!R81.m6246w(j4, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                C9670Sw0 mo2446h = qt2.f12764a.mo2446h(i7);
                                objArr2 = objArr3;
                                long j5 = (mo2446h.f14253b << 32) | (mo2446h.f14252a << 48) | (mo2446h.f14254c << 16) | mo2446h.f14255d;
                                if (!R81.m6246w(c12323nu2.f53620i, j5)) {
                                    c12323nu2.f53620i = j5;
                                    z2 = true;
                                    if (!R81.m6246w(j5, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            c12323nu2.f53612a.setValue(Boolean.valueOf(qt2.f12764a.mo2450q(i7)));
                            i = 8;
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            j2 = j3;
                            i = i3;
                        }
                        j3 = j2 >> i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        C0706KU mo3332f = qt2.f12764a.mo3332f();
        if (mo3332f == null) {
            j = 0;
        } else {
            C9670Sw0 m4133a = mo3332f.m4133a();
            j = (m4133a.f14252a << c3) | (m4133a.f14253b << c2) | (m4133a.f14254c << c) | m4133a.f14255d;
        }
        O31 o31 = this.f17298d;
        InterfaceC10203au2.f21572a.getClass();
        Object m5135g2 = o31.m5135g(Zt2.f19679j);
        AbstractC10379bz0.m10862n(m5135g2);
        C12323nu2 c12323nu22 = (C12323nu2) m5135g2;
        c12323nu22.f53612a.setValue(Boolean.valueOf(!R81.m6246w(j, 0L)));
        if (!R81.m6246w(c12323nu22.f53619h, j)) {
            c12323nu22.f53619h = j;
            c12323nu22.f53620i = j;
            z2 = z;
            if (!R81.m6246w(j, 0L)) {
                z3 = z2;
            }
        }
        if (mo3332f == null) {
            E31 e31 = this.f17300f;
            if (e31.f3112b > 0) {
                e31.m1771d();
                this.f17301g.clear();
                z2 = z;
            }
        } else {
            List m32168d = Build.VERSION.SDK_INT >= 28 ? AbstractC7595lF.m32168d(mo3332f.f7975a) : Collections.EMPTY_LIST;
            int size = m32168d.size();
            E31 e312 = this.f17300f;
            if (size < e312.f3112b) {
                e312.m1779l(m32168d.size(), this.f17300f.f3112b);
                this.f17301g.m32230a(m32168d.size(), this.f17301g.size());
                z2 = z;
            } else {
                int size2 = m32168d.size() - this.f17300f.f3112b;
                int i8 = 0;
                while (i8 < size2) {
                    E31 e313 = this.f17300f;
                    e313.m1768a(AbstractC11621je0.m31648I(m32168d.get(e313.f3112b)));
                    this.f17301g.add(new C8860Dw0("display cutout rect " + this.f17300f.f3112b));
                    i8++;
                    z2 = z;
                }
            }
            List list = m32168d;
            int size3 = list.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) m32168d.get(i9);
                V31 v31 = (V31) this.f17300f.m1773f(i9);
                if (!AbstractC10379bz0.m10859k(v31.getValue(), rect)) {
                    v31.setValue(rect);
                    z2 = z;
                }
            }
            if (!list.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.f17299e.m4510h() != 0) && z2) {
            C9271Ll1 c9271Ll1 = this.f17299e;
            c9271Ll1.m4511i(c9271Ll1.m4510h() + 1);
            synchronized (VW1.f16303c) {
                P31 p31 = VW1.f16310j.f14365h;
                if (p31 != null) {
                    boolean z5 = z;
                    z4 = p31.m5526h() == z5 ? z5 : false;
                }
            }
            if (z4) {
                VW1.m7641a();
            }
        }
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        if (this.f17295a) {
            this.f17297c = qt2;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return qt2;
            }
        } else if (this.f17296b == 0) {
            m8083a(qt2);
        }
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final void onEnd(C13464ut2 c13464ut2) {
        boolean z = false;
        this.f17295a = false;
        int mo34464d = c13464ut2.f58704a.mo34464d();
        this.f17296b &= ~mo34464d;
        this.f17297c = null;
        InterfaceC10203au2 interfaceC10203au2 = (InterfaceC10203au2) AbstractC10530cu2.f42883a.m35548b(mo34464d);
        if (interfaceC10203au2 != null) {
            Object m5135g = this.f17298d.m5135g(interfaceC10203au2);
            AbstractC10379bz0.m10862n(m5135g);
            C12323nu2 c12323nu2 = (C12323nu2) m5135g;
            c12323nu2.f53614c.m4182i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            c12323nu2.f53616e.m4182i(1.0f);
            c12323nu2.f53615d.m4779i(0L);
            c12323nu2.f53614c.m4182i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            c12323nu2.f53613b.setValue(Boolean.FALSE);
            c12323nu2.f53621j = -1L;
            c12323nu2.f53622k = -1L;
            C9271Ll1 c9271Ll1 = this.f17299e;
            c9271Ll1.m4511i(c9271Ll1.m4510h() + 1);
            synchronized (VW1.f16303c) {
                P31 p31 = VW1.f16310j.f14365h;
                if (p31 != null) {
                    if (p31.m5526h()) {
                        z = true;
                    }
                }
            }
            if (z) {
                VW1.m7641a();
            }
        }
    }

    @Override // p000.AbstractC12320nt2
    public final void onPrepare(C13464ut2 c13464ut2) {
        this.f17295a = true;
        super.onPrepare(c13464ut2);
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C13464ut2 c13464ut2 = (C13464ut2) list.get(i);
            InterfaceC10203au2 interfaceC10203au2 = (InterfaceC10203au2) AbstractC10530cu2.f42883a.m35548b(c13464ut2.f58704a.mo34464d());
            if (interfaceC10203au2 != null) {
                Object m5135g = this.f17298d.m5135g(interfaceC10203au2);
                AbstractC10379bz0.m10862n(m5135g);
                C12323nu2 c12323nu2 = (C12323nu2) m5135g;
                if (((Boolean) c12323nu2.f53613b.getValue()).booleanValue()) {
                    c12323nu2.f53614c.m4182i(c13464ut2.f58704a.mo34463c());
                    AbstractC13301tt2 abstractC13301tt2 = c13464ut2.f58704a;
                    c12323nu2.f53616e.m4182i(abstractC13301tt2.mo34461a());
                    c12323nu2.f53615d.m4779i(abstractC13301tt2.mo34462b());
                }
            }
        }
        m8083a(qt2);
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        Qt2 qt2 = this.f17297c;
        boolean z = false;
        this.f17295a = false;
        this.f17297c = null;
        if (c13464ut2.f58704a.mo34462b() > 0 && qt2 != null) {
            int mo34464d = c13464ut2.f58704a.mo34464d();
            this.f17296b |= mo34464d;
            InterfaceC10203au2 interfaceC10203au2 = (InterfaceC10203au2) AbstractC10530cu2.f42883a.m35548b(mo34464d);
            if (interfaceC10203au2 != null) {
                Object m5135g = this.f17298d.m5135g(interfaceC10203au2);
                AbstractC10379bz0.m10862n(m5135g);
                C12323nu2 c12323nu2 = (C12323nu2) m5135g;
                C9670Sw0 mo2445g = qt2.f12764a.mo2445g(mo34464d);
                long j = (mo2445g.f14252a << 48) | (mo2445g.f14253b << 32) | (mo2445g.f14254c << 16) | mo2445g.f14255d;
                long j2 = c12323nu2.f53619h;
                if (!R81.m6246w(j, j2)) {
                    c12323nu2.f53621j = j2;
                    c12323nu2.f53622k = j;
                    c12323nu2.f53613b.setValue(Boolean.TRUE);
                    c12323nu2.f53614c.m4182i(c13464ut2.f58704a.mo34463c());
                    AbstractC13301tt2 abstractC13301tt2 = c13464ut2.f58704a;
                    c12323nu2.f53616e.m4182i(abstractC13301tt2.mo34461a());
                    c12323nu2.f53615d.m4779i(abstractC13301tt2.mo34462b());
                    C9271Ll1 c9271Ll1 = this.f17299e;
                    c9271Ll1.m4511i(c9271Ll1.m4510h() + 1);
                    synchronized (VW1.f16303c) {
                        P31 p31 = VW1.f16310j.f14365h;
                        if (p31 != null) {
                            if (p31.m5526h()) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        VW1.m7641a();
                        return c12157mt2;
                    }
                }
            }
        }
        return c12157mt2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(view, this);
        AbstractC13935xn2.m35859s(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(view, null);
        AbstractC13935xn2.m35859s(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f17295a) {
            this.f17296b = 0;
            this.f17295a = false;
            Qt2 qt2 = this.f17297c;
            if (qt2 != null) {
                m8083a(qt2);
                this.f17297c = null;
            }
        }
    }
}
