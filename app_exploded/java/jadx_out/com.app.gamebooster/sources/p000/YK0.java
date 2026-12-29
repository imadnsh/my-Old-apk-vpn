package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YK0 extends AbstractC11905lL0 {

    /* renamed from: v */
    public static final /* synthetic */ int f18484v = 0;

    /* renamed from: n */
    public final InterfaceC6464dx f18485n;

    /* renamed from: o */
    public final C12220nF1 f18486o;

    /* renamed from: p */
    public final boolean f18487p;

    /* renamed from: q */
    public final C13550vR0 f18488q;

    /* renamed from: r */
    public final C13550vR0 f18489r;

    /* renamed from: s */
    public final C13550vR0 f18490s;

    /* renamed from: t */
    public final C13550vR0 f18491t;

    /* renamed from: u */
    public final C13713wR0 f18492u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YK0(C1320Ts c1320Ts, InterfaceC6464dx interfaceC6464dx, C12220nF1 c12220nF1, boolean z, YK0 yk0) {
        super(c1320Ts, yk0);
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        AbstractC10379bz0.m10865q(c12220nF1, "jClass");
        this.f18485n = interfaceC6464dx;
        this.f18486o = c12220nF1;
        this.f18487p = z;
        V02 v02 = ((C13024sA0) c1320Ts.f15038b).f56756a;
        VK0 vk0 = new VK0(this, c1320Ts);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f18488q = new C13550vR0(c14038yR0, vk0);
        WK0 wk0 = new WK0(this, 0);
        C14038yR0 c14038yR02 = (C14038yR0) v02;
        c14038yR02.getClass();
        this.f18489r = new C13550vR0(c14038yR02, wk0);
        VK0 vk02 = new VK0(c1320Ts, this);
        C14038yR0 c14038yR03 = (C14038yR0) v02;
        c14038yR03.getClass();
        this.f18490s = new C13550vR0(c14038yR03, vk02);
        WK0 wk02 = new WK0(this, 1);
        C14038yR0 c14038yR04 = (C14038yR0) v02;
        c14038yR04.getClass();
        this.f18491t = new C13550vR0(c14038yR04, wk02);
        this.f18492u = ((C14038yR0) v02).m36094c(new C6405d2(8, this, c1320Ts));
    }

    /* renamed from: A */
    public static AU1 m8560A(AU1 au1, InterfaceC9850We0 interfaceC9850We0, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return au1;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            AU1 au12 = (AU1) it.next();
            if (!au1.equals(au12) && au12.f18714C == null && m8562D(au12, interfaceC9850We0)) {
                InterfaceC9850We0 build = au1.mo192m0().mo7705s().build();
                AbstractC10379bz0.m10862n(build);
                return (AU1) build;
            }
        }
        return au1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.AU1 m8561B(p000.AU1 r5) {
        /*
            java.util.List r0 = r5.mo1413z()
            java.lang.String r1 = "getValueParameters(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.Object r0 = p000.AbstractC8207tz.m34806b1(r0)
            Ml2 r0 = (p000.Ml2) r0
            r2 = 0
            if (r0 == 0) goto L7c
            r3 = r0
            Ql2 r3 = (p000.Ql2) r3
            tI0 r3 = r3.getType()
            ig2 r3 = r3.mo362r0()
            zx r3 = r3.mo1043c()
            if (r3 == 0) goto L36
            Sc0 r3 = p000.AbstractC0557IR.m3547h(r3)
            boolean r4 = r3.m6761d()
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto L36
            Rc0 r3 = r3.m6763g()
            goto L37
        L36:
            r3 = r2
        L37:
            Rc0 r4 = p000.GZ1.f5077g
            boolean r3 = p000.AbstractC10379bz0.m10859k(r3, r4)
            if (r3 == 0) goto L40
            goto L41
        L40:
            r0 = r2
        L41:
            if (r0 != 0) goto L44
            goto L7c
        L44:
            Ve0 r2 = r5.mo192m0()
            java.util.List r5 = r5.mo1413z()
            p000.AbstractC10379bz0.m10864p(r5, r1)
            r1 = 1
            java.util.List r5 = p000.AbstractC8207tz.m34793O0(r1, r5)
            Ve0 r5 = r2.mo7697b(r5)
            Ql2 r0 = (p000.Ql2) r0
            tI0 r0 = r0.getType()
            java.util.List r0 = r0.mo360l0()
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            Ig2 r0 = (p000.Ig2) r0
            tI0 r0 = r0.mo3231b()
            Ve0 r5 = r5.mo7694F(r0)
            We0 r5 = r5.build()
            AU1 r5 = (p000.AU1) r5
            if (r5 == 0) goto L7b
            r5.f18732v = r1
        L7b:
            return r5
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YK0.m8561B(AU1):AU1");
    }

    /* renamed from: D */
    public static boolean m8562D(InterfaceC9850We0 interfaceC9850We0, InterfaceC9850We0 interfaceC9850We02) {
        int m36350b = C8673Aj1.f475c.m293n(interfaceC9850We02, interfaceC9850We0, true).m36350b();
        AbstractC8432xM.m35737w(m36350b, "getResult(...)");
        return m36350b == 1 && !AbstractC11621je0.m31694w(interfaceC9850We02, interfaceC9850We0);
    }

    /* renamed from: E */
    public static boolean m8563E(AU1 au1, AU1 au12) {
        int i = AbstractC0188Cr.f2242l;
        AbstractC10379bz0.m10865q(au1, "<this>");
        if (AbstractC10379bz0.m10859k(au1.getName().m32911b(), "removeAt") && AbstractC10379bz0.m10859k(AbstractC10075a61.m9211y(au1), AbstractC10628dY1.f43436g.f19399e)) {
            au12 = au12.mo191a();
        }
        AbstractC10379bz0.m10862n(au12);
        return m8562D(au12, au1);
    }

    /* renamed from: F */
    public static AU1 m8564F(InterfaceC14276zt1 interfaceC14276zt1, String str, Function1 function1) {
        AU1 au1;
        Iterator it = ((Iterable) function1.invoke(C12352o41.m32908e(str))).iterator();
        do {
            au1 = null;
            if (!it.hasNext()) {
                break;
            }
            AU1 au12 = (AU1) it.next();
            if (au12.mo1413z().size() == 0) {
                L81 l81 = InterfaceC13532vI0.f58956a;
                AbstractC13206tI0 abstractC13206tI0 = au12.f18718h;
                if (abstractC13206tI0 == null ? false : l81.m4284b(abstractC13206tI0, interfaceC14276zt1.getType())) {
                    au1 = au12;
                }
            }
        } while (au1 == null);
        return au1;
    }

    /* renamed from: H */
    public static AU1 m8565H(InterfaceC14276zt1 interfaceC14276zt1, Function1 function1) {
        AU1 au1;
        AbstractC13206tI0 abstractC13206tI0;
        String m32911b = interfaceC14276zt1.getName().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        Iterator it = ((Iterable) function1.invoke(C12352o41.m32908e(JC0.m3755b(m32911b)))).iterator();
        do {
            au1 = null;
            if (!it.hasNext()) {
                break;
            }
            AU1 au12 = (AU1) it.next();
            if (au12.mo1413z().size() == 1 && (abstractC13206tI0 = au12.f18718h) != null) {
                C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
                if (AbstractC11247hI0.m29996E(abstractC13206tI0, FZ1.f4345d)) {
                    L81 l81 = InterfaceC13532vI0.f58956a;
                    List mo1413z = au12.mo1413z();
                    AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                    if (l81.m4283a(((Ml2) AbstractC8207tz.m34814j1(mo1413z)).getType(), interfaceC14276zt1.getType())) {
                        au1 = au12;
                    }
                }
            }
        } while (au1 == null);
        return au1;
    }

    /* renamed from: K */
    public static boolean m8566K(AU1 au1, InterfaceC9850We0 interfaceC9850We0) {
        String m9209x = AbstractC10075a61.m9209x(au1, 2);
        InterfaceC9850We0 mo191a = interfaceC9850We0.mo191a();
        AbstractC10379bz0.m10864p(mo191a, "getOriginal(...)");
        return AbstractC10379bz0.m10859k(m9209x, AbstractC10075a61.m9209x(mo191a, 2)) && !m8562D(au1, interfaceC9850We0);
    }

    /* renamed from: C */
    public final boolean m8567C(InterfaceC14276zt1 interfaceC14276zt1, Function1 function1) {
        if (C90.m1065Q(interfaceC14276zt1)) {
            return false;
        }
        AU1 m8568G = m8568G(interfaceC14276zt1, function1);
        AU1 m8565H = m8565H(interfaceC14276zt1, function1);
        if (m8568G == null) {
            return false;
        }
        if (interfaceC14276zt1.mo897H()) {
            return m8565H != null && m8565H.mo916k() == m8568G.mo916k();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: G */
    public final AU1 m8568G(InterfaceC14276zt1 interfaceC14276zt1, Function1 function1) {
        C12352o41 c12352o41;
        C8801Ct1 getter = interfaceC14276zt1.getGetter();
        String str = null;
        C8801Ct1 c8801Ct1 = getter != null ? (C8801Ct1) AbstractC12586pY0.m33288p(getter) : null;
        if (c8801Ct1 != null) {
            AbstractC11247hI0.m29992A(c8801Ct1);
            InterfaceC7703mt m3541b = AbstractC0557IR.m3541b(AbstractC0557IR.m3550k(c8801Ct1), C0506Hd.f5898n);
            if (m3541b != null && (c12352o41 = (C12352o41) AbstractC0318Er.f3763a.get(AbstractC0557IR.m3546g(m3541b))) != null) {
                str = c12352o41.m32911b();
            }
        }
        if (str != null && !AbstractC12586pY0.m33293u(this.f18485n, c8801Ct1)) {
            return m8564F(interfaceC14276zt1, str, function1);
        }
        String m32911b = interfaceC14276zt1.getName().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return m8564F(interfaceC14276zt1, JC0.m3754a(m32911b), function1);
    }

    /* renamed from: I */
    public final LinkedHashSet m8569I(C12352o41 c12352o41) {
        Collection m8590z = m8590z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = m8590z.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((AbstractC13206tI0) it.next()).mo367y().mo1497c(c12352o41, T81.f14495e), linkedHashSet);
        }
        return linkedHashSet;
    }

    /* renamed from: J */
    public final Set m8570J(C12352o41 c12352o41) {
        Collection m8590z = m8590z();
        ArrayList arrayList = new ArrayList();
        Iterator it = m8590z.iterator();
        while (it.hasNext()) {
            Collection mo1496b = ((AbstractC13206tI0) it.next()).mo367y().mo1496b(c12352o41, T81.f14495e);
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(mo1496b, 10));
            Iterator it2 = mo1496b.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC14276zt1) it2.next());
            }
            AbstractC8539yz.m36252x0(arrayList2, arrayList);
        }
        return AbstractC8207tz.m34829y1(arrayList);
    }

    /* renamed from: L */
    public final boolean m8571L(AU1 au1) {
        Iterable m7485T;
        C12352o41 name = au1.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        String m32911b = name.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        C9576Rc0 c9576Rc0 = JC0.f6954a;
        if (E12.m1735v0(m32911b, "get", false) || E12.m1735v0(m32911b, "is", false)) {
            C12352o41 m3109M = AbstractC0492HP.m3109M(name, "get", null, 12);
            if (m3109M == null) {
                m3109M = AbstractC0492HP.m3109M(name, "is", null, 8);
            }
            m7485T = Uv2.m7485T(m3109M);
        } else if (E12.m1735v0(m32911b, "set", false)) {
            m7485T = AbstractC7626li.m32302u0(new C12352o41[]{AbstractC0492HP.m3109M(name, "set", null, 4), AbstractC0492HP.m3109M(name, "set", "is", 4)});
        } else {
            m7485T = (List) AbstractC0318Er.f3764b.get(name);
            if (m7485T == null) {
                m7485T = C12994s00.f56619a;
            }
        }
        Iterable iterable = m7485T;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            loop5: while (it.hasNext()) {
                Set<InterfaceC14276zt1> m8570J = m8570J((C12352o41) it.next());
                if (!(m8570J instanceof Collection) || !m8570J.isEmpty()) {
                    for (InterfaceC14276zt1 interfaceC14276zt1 : m8570J) {
                        if (m8567C(interfaceC14276zt1, new C6405d2(9, au1, this))) {
                            if (interfaceC14276zt1.mo897H()) {
                                break loop5;
                            }
                            String m32911b2 = au1.getName().m32911b();
                            AbstractC10379bz0.m10864p(m32911b2, "asString(...)");
                            if (!E12.m1735v0(m32911b2, "set", false)) {
                                break loop5;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = AbstractC10628dY1.f43430a;
        C12352o41 name2 = au1.getName();
        AbstractC10379bz0.m10864p(name2, "getName(...)");
        C12352o41 c12352o41 = (C12352o41) AbstractC10628dY1.f43440k.get(name2);
        if (c12352o41 != null) {
            LinkedHashSet m8569I = m8569I(c12352o41);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : m8569I) {
                AU1 au12 = (AU1) obj;
                AbstractC10379bz0.m10865q(au12, "<this>");
                if (AbstractC12586pY0.m33288p(au12) != null) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC9796Ve0 mo192m0 = au1.mo192m0();
                mo192m0.mo7695K(c12352o41);
                mo192m0.mo7696O();
                mo192m0.mo7708z();
                InterfaceC9850We0 build = mo192m0.build();
                AbstractC10379bz0.m10862n(build);
                AU1 au13 = (AU1) build;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (m8563E((AU1) it2.next(), au13)) {
                            break;
                        }
                    }
                }
            }
        }
        int i = AbstractC0254Dr.f2963l;
        C12352o41 name3 = au1.getName();
        AbstractC10379bz0.m10864p(name3, "getName(...)");
        if (AbstractC0254Dr.m1648b(name3)) {
            C12352o41 name4 = au1.getName();
            AbstractC10379bz0.m10864p(name4, "getName(...)");
            LinkedHashSet m8569I2 = m8569I(name4);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = m8569I2.iterator();
            while (it3.hasNext()) {
                InterfaceC9850We0 m1647a = AbstractC0254Dr.m1647a((AU1) it3.next());
                if (m1647a != null) {
                    arrayList3.add(m1647a);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (m8566K(au1, (InterfaceC9850We0) it4.next())) {
                        break;
                    }
                }
            }
        }
        AU1 m8561B = m8561B(au1);
        if (m8561B == null) {
            return true;
        }
        C12352o41 name5 = au1.getName();
        AbstractC10379bz0.m10864p(name5, "getName(...)");
        LinkedHashSet<AU1> m8569I3 = m8569I(name5);
        if (m8569I3.isEmpty()) {
            return true;
        }
        for (AU1 au14 : m8569I3) {
            if (au14.isSuspend() && m8562D(m8561B, au14)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: M */
    public final void m8572M(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        AbstractC10379bz0.m10865q(((C13024sA0) this.f51489b.f15038b).f56769n, "<this>");
        AbstractC10379bz0.m10865q(this.f18485n, "scopeOwner");
    }

    /* renamed from: N */
    public final ArrayList m8573N(C12352o41 c12352o41) {
        Collection mo10813f = ((InterfaceC8096sM) this.f51492e.invoke()).mo10813f(c12352o41);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo10813f, 10));
        Iterator it = mo10813f.iterator();
        while (it.hasNext()) {
            arrayList.add(m32199t((C13690wF1) it.next()));
        }
        return arrayList;
    }

    /* renamed from: O */
    public final ArrayList m8574O(C12352o41 c12352o41) {
        LinkedHashSet m8569I = m8569I(c12352o41);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m8569I) {
            AU1 au1 = (AU1) obj;
            AbstractC10379bz0.m10865q(au1, "<this>");
            if (AbstractC12586pY0.m33288p(au1) == null && AbstractC0254Dr.m1647a(au1) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p000.AbstractC11905lL0, p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m8572M(c12352o41, t81);
        return super.mo1496b(c12352o41, t81);
    }

    @Override // p000.AbstractC11905lL0, p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m8572M(c12352o41, interfaceC10945fU0);
        return super.mo1497c(c12352o41, interfaceC10945fU0);
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        C13713wR0 c13713wR0;
        InterfaceC6464dx interfaceC6464dx;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        m8572M(c12352o41, interfaceC10945fU0);
        YK0 yk0 = (YK0) this.f51490c;
        return (yk0 == null || (c13713wR0 = yk0.f18492u) == null || (interfaceC6464dx = (InterfaceC6464dx) c13713wR0.invoke(c12352o41)) == null) ? (InterfaceC8602zx) this.f18492u.invoke(c12352o41) : interfaceC6464dx;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: h */
    public final Set mo8575h(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return AbstractC11920lS1.m32220t0((Set) this.f18489r.invoke(), ((Map) this.f18491t.invoke()).keySet());
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: i */
    public final Set mo8576i(C8501yR c8501yR, C10 c10) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        InterfaceC6464dx interfaceC6464dx = this.f18485n;
        Collection mo1042b = interfaceC6464dx.mo2811o().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((AbstractC13206tI0) it.next()).mo367y().mo386a(), linkedHashSet);
        }
        C13550vR0 c13550vR0 = this.f51492e;
        linkedHashSet.addAll(((InterfaceC8096sM) c13550vR0.invoke()).mo10808a());
        linkedHashSet.addAll(((InterfaceC8096sM) c13550vR0.invoke()).mo10810c());
        linkedHashSet.addAll(mo8575h(c8501yR, c10));
        C1320Ts c1320Ts = this.f51489b;
        linkedHashSet.addAll(((C8086sC) ((C13024sA0) c1320Ts.f15038b).f56779x).m34143e(interfaceC6464dx, c1320Ts));
        return linkedHashSet;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: j */
    public final void mo8577j(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        boolean m32663g = this.f18486o.m32663g();
        InterfaceC6464dx interfaceC6464dx = this.f18485n;
        C1320Ts c1320Ts = this.f51489b;
        if (m32663g) {
            C13550vR0 c13550vR0 = this.f51492e;
            if (((InterfaceC8096sM) c13550vR0.invoke()).mo10812e(c12352o41) != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((AU1) it.next()).mo1413z().isEmpty()) {
                            break;
                        }
                    }
                }
                C14177zF1 mo10812e = ((InterfaceC8096sM) c13550vR0.invoke()).mo10812e(c12352o41);
                AbstractC10379bz0.m10862n(mo10812e);
                SK0 m8406M = Y51.m8406M(c1320Ts, mo10812e);
                C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
                C12369oA0 m32948W0 = C12369oA0.m32948W0(interfaceC6464dx, m8406M, mo10812e.m35104c(), c13024sA0.f56765j.m7278m(mo10812e), true);
                AbstractC13206tI0 m31538y = ((C7473jU) c1320Ts.f15041e).m31538y(mo10812e.m36300f(), AbstractC12937rh0.m33906O(Sg2.f14064b, false, null, 6));
                C11251hK0 mo8582p = mo8582p();
                N01.f9824a.getClass();
                N01 n01 = N01.f9827d;
                C0621JR c0621jr = AbstractC0696KR.f7910e;
                C12994s00 c12994s00 = C12994s00.f56619a;
                m32948W0.mo190V0(null, mo8582p, c12994s00, c12994s00, c12994s00, m31538y, n01, c0621jr, null);
                m32948W0.f53793E = 1;
                c13024sA0.f56762g.getClass();
                arrayList.add(m32948W0);
            }
        }
        ((C8086sC) ((C13024sA0) c1320Ts.f15038b).f56779x).m34140b(interfaceC6464dx, c12352o41, arrayList, c1320Ts);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: k */
    public final InterfaceC8096sM mo8578k() {
        return new C1985bx(this.f18486o, C10.f1525o);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: m */
    public final void mo8579m(LinkedHashSet linkedHashSet, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        LinkedHashSet m8569I = m8569I(c12352o41);
        ArrayList arrayList = AbstractC10628dY1.f43430a;
        if (!AbstractC10628dY1.f43439j.contains(c12352o41) && !AbstractC0254Dr.m1648b(c12352o41)) {
            if (!m8569I.isEmpty()) {
                Iterator it = m8569I.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC9850We0) it.next()).isSuspend()) {
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : m8569I) {
                if (m8571L((AU1) obj)) {
                    arrayList2.add(obj);
                }
            }
            m8587w(linkedHashSet, c12352o41, arrayList2, false);
            return;
        }
        int i = C14049yW1.f61227c;
        C14049yW1 m8935n = AbstractC1676ZI.m8935n();
        LinkedHashSet m7505g0 = Uv2.m7505g0(c12352o41, m8569I, C12994s00.f56619a, this.f18485n, O10.f10599V8, ((L81) ((C13024sA0) this.f51489b.f15038b).f56776u).f8450d);
        m8588x(c12352o41, linkedHashSet, m7505g0, linkedHashSet, new C1391V(1, this, YK0.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 9));
        m8588x(c12352o41, linkedHashSet, m7505g0, m8935n, new C1391V(1, this, YK0.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 10));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m8569I) {
            if (m8571L((AU1) obj2)) {
                arrayList3.add(obj2);
            }
        }
        m8587w(linkedHashSet, c12352o41, AbstractC8207tz.m34810f1(m8935n, arrayList3), true);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC11905lL0
    /* renamed from: n */
    public final void mo8580n(C12352o41 c12352o41, ArrayList arrayList) {
        C13690wF1 c13690wF1;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        boolean isAnnotation = this.f18486o.f53079a.isAnnotation();
        C1320Ts c1320Ts = this.f51489b;
        if (isAnnotation && (c13690wF1 = (C13690wF1) AbstractC8207tz.m34815k1(((InterfaceC8096sM) this.f51492e.invoke()).mo10813f(c12352o41))) != null) {
            Z81 z81 = N01.f9824a;
            C12861rA0 m33772P0 = C12861rA0.m33772P0(this.f18485n, Y51.m8406M(c1320Ts, c13690wF1), AbstractC12586pY0.m33268K(c13690wF1.m35106e()), false, c13690wF1.m35104c(), ((C13024sA0) c1320Ts.f15038b).f56765j.m7278m(c13690wF1), false);
            C8801Ct1 m33663v = AbstractC12776qh2.m33663v(m33772P0, W81.f16751c);
            m33772P0.m902L0(m33663v, null, null, null);
            AbstractC10379bz0.m10865q(c1320Ts, "<this>");
            AbstractC13206tI0 m32197l = AbstractC11905lL0.m32197l(c13690wF1, new C1320Ts((C13024sA0) c1320Ts.f15038b, new CK0(c1320Ts, m33772P0, c13690wF1, 0), (Lazy) c1320Ts.f15040d));
            C11251hK0 mo8582p = mo8582p();
            C12994s00 c12994s00 = C12994s00.f56619a;
            m33772P0.m905O0(m32197l, c12994s00, mo8582p, null, c12994s00);
            m33663v.f2266n = m32197l;
            arrayList.add(m33772P0);
        }
        Set m8570J = m8570J(c12352o41);
        if (m8570J.isEmpty()) {
            return;
        }
        int i = C14049yW1.f61227c;
        C14049yW1 m8935n = AbstractC1676ZI.m8935n();
        C14049yW1 m8935n2 = AbstractC1676ZI.m8935n();
        m8589y(m8570J, arrayList, m8935n, new XK0(this, 0));
        m8589y(AbstractC11920lS1.m32219s0(m8570J, m8935n), m8935n2, null, new XK0(this, 1));
        LinkedHashSet m32220t0 = AbstractC11920lS1.m32220t0(m8570J, m8935n2);
        C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
        arrayList.addAll(Uv2.m7505g0(c12352o41, m32220t0, arrayList, this.f18485n, c13024sA0.f56761f, ((L81) c13024sA0.f56776u).f8450d));
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: o */
    public final Set mo8581o(C8501yR c8501yR) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        if (this.f18486o.f53079a.isAnnotation()) {
            return mo386a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC8096sM) this.f51492e.invoke()).mo10811d());
        Collection mo1042b = this.f18485n.mo2811o().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((AbstractC13206tI0) it.next()).mo367y().mo390g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: p */
    public final C11251hK0 mo8582p() {
        InterfaceC6464dx interfaceC6464dx = this.f18485n;
        if (interfaceC6464dx != null) {
            int i = AbstractC0420GR.f4973a;
            return interfaceC6464dx.mo4961s0();
        }
        AbstractC0420GR.m2599a(0);
        throw null;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: q */
    public final InterfaceC7602lM mo8583q() {
        return this.f18485n;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: r */
    public final boolean mo8584r(C12369oA0 c12369oA0) {
        if (this.f18486o.f53079a.isAnnotation()) {
            return false;
        }
        return m8571L(c12369oA0);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: s */
    public final C11742kL0 mo8585s(C13690wF1 c13690wF1, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI0, List list) {
        AbstractC10379bz0.m10865q(c13690wF1, "method");
        ((C13024sA0) this.f51489b.f15038b).f56760e.getClass();
        if (this.f18485n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new C11742kL0(abstractC13206tI0, list, arrayList, list2);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p000.AbstractC11905lL0
    public final String toString() {
        return "Lazy Java member scope for " + this.f18486o.m32659c();
    }

    /* renamed from: v */
    public final void m8586v(ArrayList arrayList, C10739eA0 c10739eA0, int i, C13690wF1 c13690wF1, AbstractC13206tI0 abstractC13206tI0, AbstractC13206tI0 abstractC13206tI02) {
        AbstractC10753eF1 abstractC10753eF1;
        C1305Td c1305Td = W81.f16751c;
        C12352o41 m35104c = c13690wF1.m35104c();
        if (abstractC13206tI0 == null) {
            Ug2.m7388a(2);
            throw null;
        }
        AbstractC11967lk2 m7394g = Ug2.m7394g(abstractC13206tI0, false);
        Object defaultValue = c13690wF1.f59616a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = AbstractC10426cF1.f22345a;
            abstractC10753eF1 = Enum.class.isAssignableFrom(cls) ? new C13038sF1(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new C10916fF1(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new C11079gF1(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new C12385oF1(null, (Class) defaultValue) : new C13364uF1(null, defaultValue);
        } else {
            abstractC10753eF1 = null;
        }
        arrayList.add(new Ml2(c10739eA0, null, i, c1305Td, m35104c, m7394g, abstractC10753eF1 != null, false, false, abstractC13206tI02 != null ? Ug2.m7394g(abstractC13206tI02, false) : null, ((C13024sA0) this.f51489b.f15038b).f56765j.m7278m(c13690wF1)));
    }

    /* renamed from: w */
    public final void m8587w(LinkedHashSet linkedHashSet, C12352o41 c12352o41, ArrayList arrayList, boolean z) {
        C13024sA0 c13024sA0 = (C13024sA0) this.f51489b.f15038b;
        LinkedHashSet<AU1> m7505g0 = Uv2.m7505g0(c12352o41, arrayList, linkedHashSet, this.f18485n, c13024sA0.f56761f, ((L81) c13024sA0.f56776u).f8450d);
        if (!z) {
            linkedHashSet.addAll(m7505g0);
            return;
        }
        ArrayList m34810f1 = AbstractC8207tz.m34810f1(m7505g0, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m7505g0, 10));
        for (AU1 au1 : m7505g0) {
            AU1 au12 = (AU1) AbstractC12586pY0.m33289q(au1);
            if (au12 != null) {
                au1 = m8560A(au1, au12, m34810f1);
            }
            arrayList2.add(au1);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0134 A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8588x(p000.C12352o41 r11, java.util.LinkedHashSet r12, java.util.LinkedHashSet r13, java.util.AbstractSet r14, kotlin.jvm.functions.Function1 r15) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YK0.m8588x(o41, java.util.LinkedHashSet, java.util.LinkedHashSet, java.util.AbstractSet, kotlin.jvm.functions.Function1):void");
    }

    /* renamed from: y */
    public final void m8589y(Set set, AbstractCollection abstractCollection, C14049yW1 c14049yW1, Function1 function1) {
        AU1 au1;
        C9125It1 c9125It1;
        C12043mA0 c12043mA0;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC14276zt1 interfaceC14276zt1 = (InterfaceC14276zt1) it.next();
            if (m8567C(interfaceC14276zt1, function1)) {
                AU1 m8568G = m8568G(interfaceC14276zt1, function1);
                AbstractC10379bz0.m10862n(m8568G);
                if (interfaceC14276zt1.mo897H()) {
                    au1 = m8565H(interfaceC14276zt1, function1);
                    AbstractC10379bz0.m10862n(au1);
                } else {
                    au1 = null;
                }
                if (au1 != null) {
                    au1.mo916k();
                    m8568G.mo916k();
                }
                InterfaceC6464dx interfaceC6464dx = this.f18485n;
                AbstractC10379bz0.m10865q(interfaceC6464dx, "ownerDescriptor");
                C12043mA0 c12043mA02 = new C12043mA0(interfaceC6464dx, W81.f16751c, m8568G.mo916k(), m8568G.getVisibility(), au1 != null, interfaceC14276zt1.getName(), m8568G.getSource(), null, 1, false, null);
                AbstractC13206tI0 abstractC13206tI0 = m8568G.f18718h;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                C11251hK0 mo8582p = mo8582p();
                C12994s00 c12994s00 = C12994s00.f56619a;
                c12043mA02.m905O0(abstractC13206tI0, c12994s00, mo8582p, null, c12994s00);
                C8801Ct1 m33609B = AbstractC12776qh2.m33609B(c12043mA02, m8568G.getAnnotations(), false, m8568G.getSource());
                m33609B.f58703m = m8568G;
                m33609B.m1412K0(c12043mA02.getType());
                if (au1 != null) {
                    List mo1413z = au1.mo1413z();
                    AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                    Ml2 ml2 = (Ml2) AbstractC8207tz.m34797S0(mo1413z);
                    if (ml2 == null) {
                        throw new AssertionError("No parameter found for " + au1);
                    }
                    c9125It1 = AbstractC12776qh2.m33611D(c12043mA02, au1.getAnnotations(), ml2.getAnnotations(), false, au1.getVisibility(), au1.getSource());
                    c9125It1.f58703m = au1;
                } else {
                    c9125It1 = null;
                }
                c12043mA02.m902L0(m33609B, c9125It1, null, null);
                c12043mA0 = c12043mA02;
            } else {
                c12043mA0 = null;
            }
            if (c12043mA0 != null) {
                abstractCollection.add(c12043mA0);
                if (c14049yW1 != null) {
                    c14049yW1.add(interfaceC14276zt1);
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: z */
    public final Collection m8590z() {
        boolean z = this.f18487p;
        InterfaceC6464dx interfaceC6464dx = this.f18485n;
        if (z) {
            Collection mo1042b = interfaceC6464dx.mo2811o().mo1042b();
            AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
            return mo1042b;
        }
        ((L81) ((C13024sA0) this.f51489b.f15038b).f56776u).getClass();
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        Collection mo1042b2 = interfaceC6464dx.mo2811o().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b2, "getSupertypes(...)");
        return mo1042b2;
    }
}
