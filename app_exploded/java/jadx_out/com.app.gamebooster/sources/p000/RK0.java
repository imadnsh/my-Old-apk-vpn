package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RK0 implements InterfaceC8795Cq1 {

    /* renamed from: h */
    public static final /* synthetic */ InterfaceC12711qF0[] f13045h;

    /* renamed from: a */
    public final C1320Ts f13046a;

    /* renamed from: b */
    public final C10590dF1 f13047b;

    /* renamed from: c */
    public final C13387uR0 f13048c;

    /* renamed from: d */
    public final C13550vR0 f13049d;

    /* renamed from: e */
    public final C13048sK1 f13050e;

    /* renamed from: f */
    public final C13550vR0 f13051f;

    /* renamed from: g */
    public final boolean f13052g;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(RK0.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        JF1 jf1 = IF1.f6249a;
        f13045h = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(RK0.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, jf1), GD0.m2521c(RK0.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, jf1)};
    }

    public RK0(C1320Ts c1320Ts, C10590dF1 c10590dF1, boolean z) {
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        AbstractC10379bz0.m10865q(c10590dF1, "javaAnnotation");
        this.f13046a = c1320Ts;
        this.f13047b = c10590dF1;
        C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
        V02 v02 = c13024sA0.f56756a;
        QK0 qk0 = new QK0(this, 0);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f13048c = new C13387uR0(c14038yR0, qk0);
        QK0 qk02 = new QK0(this, 1);
        C14038yR0 c14038yR02 = (C14038yR0) v02;
        c14038yR02.getClass();
        this.f13049d = new C13550vR0(c14038yR02, qk02);
        this.f13050e = c13024sA0.f56765j.m7278m(c10590dF1);
        QK0 qk03 = new QK0(this, 2);
        C14038yR0 c14038yR03 = (C14038yR0) v02;
        c14038yR03.getClass();
        this.f13051f = new C13550vR0(c14038yR03, qk03);
        this.f13052g = z;
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: a */
    public final Map mo2125a() {
        return (Map) R81.m6211I(this.f13051f, f13045h[2]);
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: b */
    public final C9576Rc0 mo3619b() {
        InterfaceC12711qF0 interfaceC12711qF0 = f13045h[0];
        C13387uR0 c13387uR0 = this.f13048c;
        AbstractC10379bz0.m10865q(c13387uR0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "p");
        return (C9576Rc0) c13387uR0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final AbstractC0682KD m6342c(InterfaceC10000Yz0 interfaceC10000Yz0) {
        AbstractC13206tI0 m30012h;
        if (interfaceC10000Yz0 instanceof C13364uF1) {
            return C6505eZ.m29150u(null, ((C13364uF1) interfaceC10000Yz0).f58310b);
        }
        if (interfaceC10000Yz0 instanceof C13038sF1) {
            C13038sF1 c13038sF1 = (C13038sF1) interfaceC10000Yz0;
            Class<?> cls = c13038sF1.f56833b.getClass();
            if (!cls.isEnum()) {
                cls = cls.getEnclosingClass();
            }
            AbstractC10379bz0.m10862n(cls);
            return new B10(AbstractC10426cF1.m11011a(cls), C12352o41.m32908e(c13038sF1.f56833b.name()));
        }
        boolean z = interfaceC10000Yz0 instanceof C11079gF1;
        C1320Ts c1320Ts = this.f13046a;
        if (z) {
            C11079gF1 c11079gF1 = (C11079gF1) interfaceC10000Yz0;
            C12352o41 c12352o41 = c11079gF1.f43963a;
            if (c12352o41 == null) {
                c12352o41 = KC0.f7770b;
            }
            AbstractC10379bz0.m10862n(c12352o41);
            ArrayList m29759a = c11079gF1.m29759a();
            if (!AbstractC12602pe0.m33328C((KU1) R81.m6211I(this.f13049d, f13045h[1]))) {
                InterfaceC6464dx m3543d = AbstractC0557IR.m3543d(this);
                AbstractC10379bz0.m10862n(m3543d);
                Ml2 m7471C = Uv2.m7471C(c12352o41, m3543d);
                if (m7471C == null || (m30012h = m7471C.getType()) == null) {
                    AbstractC11247hI0 mo3720e = ((C13024sA0) c1320Ts.f15038b).f56770o.mo3720e();
                    Rl2 rl2 = Rl2.f13333c;
                    m30012h = mo3720e.m30012h(X10.m8101c(W10.f16648D, new String[0]));
                }
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29759a, 10));
                Iterator it = m29759a.iterator();
                while (it.hasNext()) {
                    AbstractC0682KD m6342c = m6342c((InterfaceC10000Yz0) it.next());
                    if (m6342c == null) {
                        m6342c = new C13412uc1(null);
                    }
                    arrayList.add(m6342c);
                }
                return new C10327bh2(arrayList, m30012h);
            }
        } else {
            if (interfaceC10000Yz0 instanceof C10916fF1) {
                return new C1241Sd((Object) new RK0(c1320Ts, new C10590dF1(((C10916fF1) interfaceC10000Yz0).f44844b), false));
            }
            if (interfaceC10000Yz0 instanceof C12385oF1) {
                Class cls2 = ((C12385oF1) interfaceC10000Yz0).f53877b;
                AbstractC13206tI0 m31538y = ((C7473jU) c1320Ts.f15041e).m31538y(cls2.isPrimitive() ? new C14015yF1(cls2) : ((cls2 instanceof GenericArrayType) || cls2.isArray()) ? new C11242hF1(cls2) : cls2 instanceof WildcardType ? new DF1((WildcardType) cls2) : new C12549pF1(cls2), AbstractC12937rh0.m33906O(Sg2.f14064b, false, null, 7));
                if (!AbstractC12602pe0.m33328C(m31538y)) {
                    AbstractC13206tI0 abstractC13206tI0 = m31538y;
                    int i = 0;
                    while (AbstractC11247hI0.m30007z(abstractC13206tI0)) {
                        abstractC13206tI0 = ((Ig2) AbstractC8207tz.m34814j1(abstractC13206tI0.mo360l0())).mo3231b();
                        AbstractC10379bz0.m10864p(abstractC13206tI0, "getType(...)");
                        i++;
                    }
                    InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
                    if (mo1043c instanceof InterfaceC6464dx) {
                        C7576kx m3545f = AbstractC0557IR.m3545f(mo1043c);
                        return m3545f == null ? new C11565jE0(new C11076gE0(m31538y)) : new C11565jE0(m3545f, i);
                    }
                    if (mo1043c instanceof Eg2) {
                        C9576Rc0 m6763g = FZ1.f4339a.m6763g();
                        return new C11565jE0(new C7576kx(m6763g.m6439b(), m6763g.f13237a.m6762f()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // p000.InterfaceC0569Id
    public final IX1 getSource() {
        return this.f13050e;
    }

    @Override // p000.InterfaceC0569Id
    public final AbstractC13206tI0 getType() {
        return (KU1) R81.m6211I(this.f13049d, f13045h[1]);
    }

    public final String toString() {
        return C0095BR.f1058c.m598x(this, null);
    }
}
