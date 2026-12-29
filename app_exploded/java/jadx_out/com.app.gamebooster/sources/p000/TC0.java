package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TC0 implements InterfaceC7654m6, InterfaceC12633po1 {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC12711qF0[] f14567h;

    /* renamed from: a */
    public final C13161t11 f14568a;

    /* renamed from: b */
    public final C13550vR0 f14569b;

    /* renamed from: c */
    public final KU1 f14570c;

    /* renamed from: d */
    public final C13550vR0 f14571d;

    /* renamed from: e */
    public final C13061sR0 f14572e;

    /* renamed from: f */
    public final C13550vR0 f14573f;

    /* renamed from: g */
    public final C13061sR0 f14574g;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(TC0.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        JF1 jf1 = IF1.f6249a;
        f14567h = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(TC0.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, jf1), GD0.m2521c(TC0.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, jf1)};
    }

    public TC0(C13161t11 c13161t11, C14038yR0 c14038yR0, C6733i2 c6733i2) {
        this.f14568a = c13161t11;
        this.f14569b = new C13550vR0(c14038yR0, c6733i2);
        C6662gx c6662gx = new C6662gx(new C13320u00(c13161t11, new C9576Rc0("java.io"), 1), C12352o41.m32908e("Serializable"), N01.f9828e, EnumC7707mx.f52834b, Uv2.m7483R(new RM0(c14038yR0, new RC0(this, 1))), c14038yR0);
        c6662gx.m29923l0(ZY0.f19402b, C13972y00.f60869a, null);
        this.f14570c = c6662gx.mo2810h();
        this.f14571d = new C13550vR0(c14038yR0, new C7713n2(9, this, c14038yR0));
        this.f14572e = new C13061sR0(c14038yR0, new ConcurrentHashMap(3, 1.0f, 2), new C0824MH(18), 0);
        this.f14573f = new C13550vR0(c14038yR0, new RC0(this, 0));
        this.f14574g = c14038yR0.m36093b(new C0463H(this, 16));
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: a */
    public final Collection mo6964a(InterfaceC6464dx interfaceC6464dx) {
        C9630Sc0 m3547h = AbstractC0557IR.m3547h(interfaceC6464dx);
        LinkedHashSet linkedHashSet = WC0.f16787a;
        C9630Sc0 c9630Sc0 = FZ1.f4351g;
        boolean equals = m3547h.equals(c9630Sc0);
        boolean z = false;
        KU1 ku1 = this.f14570c;
        if (!equals) {
            HashMap hashMap = FZ1.f4352g0;
            if (hashMap.get(m3547h) == null) {
                if (m3547h.equals(c9630Sc0) || hashMap.get(m3547h) != null) {
                    z = true;
                } else {
                    String str = JA0.f6870a;
                    C7576kx m3750f = JA0.m3750f(m3547h);
                    if (m3750f != null) {
                        try {
                            z = Serializable.class.isAssignableFrom(Class.forName(m3750f.m32095a().f13237a.f14001a));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return z ? Uv2.m7483R(ku1) : C12994s00.f56619a;
            }
        }
        return Uv2.m7484S((KU1) R81.m6211I(this.f14571d, f14567h[1]), ku1);
    }

    /* renamed from: b */
    public final UK0 m6965b(InterfaceC6464dx interfaceC6464dx) {
        C9576Rc0 m32095a;
        if (interfaceC6464dx == null) {
            AbstractC11247hI0.m30002a(108);
            throw null;
        }
        if (!AbstractC11247hI0.m30003b(interfaceC6464dx, FZ1.f4339a) && AbstractC11247hI0.m30001J(interfaceC6464dx)) {
            C9630Sc0 m3547h = AbstractC0557IR.m3547h(interfaceC6464dx);
            if (m3547h.m6761d()) {
                String str = JA0.f6870a;
                C7576kx m3750f = JA0.m3750f(m3547h);
                if (m3750f != null && (m32095a = m3750f.m32095a()) != null) {
                    C13161t11 c13161t11 = m6966c().f11409a;
                    T81 t81 = T81.f14491a;
                    InterfaceC6464dx m36020X = AbstractC14007yB2.m36020X(c13161t11, m32095a);
                    if (m36020X instanceof UK0) {
                        return (UK0) m36020X;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public final PC0 m6966c() {
        return (PC0) R81.m6211I(this.f14569b, f14567h[0]);
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: f */
    public final Collection mo6967f(InterfaceC6464dx interfaceC6464dx) {
        Set set;
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        m6966c().getClass();
        UK0 m6965b = m6965b(interfaceC6464dx);
        if (m6965b == null || (set = m6965b.m7300l0().mo386a()) == null) {
            set = C13972y00.f60869a;
        }
        return set;
    }

    @Override // p000.InterfaceC12633po1
    /* renamed from: h */
    public final boolean mo6968h(InterfaceC6464dx interfaceC6464dx, C7535kS c7535kS) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        UK0 m6965b = m6965b(interfaceC6464dx);
        if (m6965b == null || !c7535kS.getAnnotations().mo4981M(AbstractC12796qo1.f55779a)) {
            return true;
        }
        m6966c().getClass();
        String m9209x = AbstractC10075a61.m9209x(c7535kS, 3);
        YK0 m7300l0 = m6965b.m7300l0();
        C12352o41 name = c7535kS.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        Collection mo1497c = m7300l0.mo1497c(name, T81.f14491a);
        if ((mo1497c instanceof Collection) && mo1497c.isEmpty()) {
            return false;
        }
        Iterator it = mo1497c.iterator();
        while (it.hasNext()) {
            if (AbstractC10379bz0.m10859k(AbstractC10075a61.m9209x((AU1) it.next(), 3), m9209x)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x023c  */
    @Override // p000.InterfaceC7654m6
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection mo6969i(p000.C12352o41 r18, p000.InterfaceC6464dx r19) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.TC0.mo6969i(o41, dx):java.util.Collection");
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: j */
    public final Collection mo6970j(InterfaceC6464dx interfaceC6464dx) {
        InterfaceC6464dx m7275k;
        if (interfaceC6464dx.mo4957b() == EnumC7707mx.f52833a) {
            m6966c().getClass();
            UK0 m6965b = m6965b(interfaceC6464dx);
            if (m6965b != null && (m7275k = U81.m7275k(AbstractC0557IR.m3546g(m6965b), M50.f9165f)) != null) {
                Qg2 qg2 = new Qg2(AbstractC11188gw2.m29910n(m7275k, m6965b));
                List list = (List) m6965b.f15331q.f18488q.invoke();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C1652Yw c1652Yw = (C1652Yw) next;
                    C1652Yw c1652Yw2 = c1652Yw;
                    if (c1652Yw2.getVisibility().f7134a.f10610b) {
                        Collection mo4958d = m7275k.mo4958d();
                        AbstractC10379bz0.m10864p(mo4958d, "getConstructors(...)");
                        Collection<C1652Yw> collection = mo4958d;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            for (C1652Yw c1652Yw3 : collection) {
                                AbstractC10379bz0.m10862n(c1652Yw3);
                                if (C8673Aj1.m282j(c1652Yw3, c1652Yw.mo910c(qg2)) == 1) {
                                    break;
                                }
                            }
                        }
                        if (c1652Yw2.mo1413z().size() == 1) {
                            List mo1413z = c1652Yw2.mo1413z();
                            AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                            InterfaceC8602zx mo1043c = ((Ml2) AbstractC8207tz.m34814j1(mo1413z)).getType().mo362r0().mo1043c();
                            if (AbstractC10379bz0.m10859k(mo1043c != null ? AbstractC0557IR.m3547h(mo1043c) : null, AbstractC0557IR.m3547h(interfaceC6464dx))) {
                            }
                        }
                        if (!AbstractC11247hI0.m29995D(c1652Yw) && !WC0.f16792f.contains(Y51.m8409P(m6965b, AbstractC10075a61.m9209x(c1652Yw, 3)))) {
                            arrayList.add(next);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1652Yw c1652Yw4 = (C1652Yw) it2.next();
                    C1652Yw c1652Yw5 = c1652Yw4;
                    c1652Yw5.getClass();
                    C9904Xe0 m8661N0 = c1652Yw5.m8661N0(Qg2.f12593b);
                    m8661N0.f17806b = interfaceC6464dx;
                    m8661N0.mo7694F(interfaceC6464dx.mo2810h());
                    m8661N0.f17819o = true;
                    Og2 m6078f = qg2.m6078f();
                    if (m6078f == null) {
                        C9904Xe0.m8233a(37);
                        throw null;
                    }
                    m8661N0.f17805a = m6078f;
                    if (!WC0.f16793g.contains(Y51.m8409P(m6965b, AbstractC10075a61.m9209x(c1652Yw4, 3)))) {
                        m8661N0.mo7700h((InterfaceC1368Ud) R81.m6211I(this.f14573f, f14567h[2]));
                    }
                    AbstractC9958Ye0 mo8660K0 = m8661N0.f17828x.mo8660K0(m8661N0);
                    AbstractC10379bz0.m10863o(mo8660K0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                    arrayList2.add((C1652Yw) mo8660K0);
                }
                return arrayList2;
            }
        }
        return C12994s00.f56619a;
    }
}
