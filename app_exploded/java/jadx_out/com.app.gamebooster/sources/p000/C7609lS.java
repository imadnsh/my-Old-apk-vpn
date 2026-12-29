package p000;

import java.util.List;

/* renamed from: lS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7609lS extends AbstractC7800oM implements InterfaceC2017cS, InterfaceC10161ag2 {

    /* renamed from: f */
    public final V02 f51566f;

    /* renamed from: g */
    public final C0621JR f51567g;

    /* renamed from: h */
    public List f51568h;

    /* renamed from: i */
    public final C7444j2 f51569i;

    /* renamed from: j */
    public final C8911Eu1 f51570j;

    /* renamed from: k */
    public final InterfaceC12681q41 f51571k;

    /* renamed from: l */
    public final QU1 f51572l;

    /* renamed from: m */
    public final Bm2 f51573m;

    /* renamed from: n */
    public final InterfaceC1685ZR f51574n;

    /* renamed from: o */
    public KU1 f51575o;

    /* renamed from: p */
    public KU1 f51576p;

    /* renamed from: q */
    public List f51577q;

    /* renamed from: r */
    public KU1 f51578r;

    static {
        IF1.f6249a.mo3774h(new C8963Ft1(C7609lS.class, "constructors", "getConstructors()Ljava/util/Collection;", 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7609lS(V02 v02, InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, C0621JR c0621jr, C8911Eu1 c8911Eu1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, Bm2 bm2, InterfaceC1685ZR interfaceC1685ZR) {
        super(interfaceC7602lM, interfaceC1368Ud, c12352o41, IX1.f6443j9);
        AbstractC10379bz0.m10865q(v02, "storageManager");
        AbstractC10379bz0.m10865q(interfaceC7602lM, "containingDeclaration");
        AbstractC10379bz0.m10865q(c0621jr, "visibility");
        AbstractC10379bz0.m10865q(c8911Eu1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        AbstractC10379bz0.m10865q(bm2, "versionRequirementTable");
        AbstractC10379bz0.m10865q(v02, "storageManager");
        AbstractC10379bz0.m10865q(interfaceC7602lM, "containingDeclaration");
        AbstractC10379bz0.m10865q(c0621jr, "visibilityImpl");
        this.f51566f = v02;
        this.f51567g = c0621jr;
        ((C14038yR0) v02).m36092a(new C6733i2(this, 0));
        this.f51569i = new C7444j2(this);
        this.f51570j = c8911Eu1;
        this.f51571k = interfaceC12681q41;
        this.f51572l = qu1;
        this.f51573m = bm2;
        this.f51574n = interfaceC1685ZR;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: A */
    public final InterfaceC12681q41 mo5622A() {
        return this.f51571k;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: B */
    public final InterfaceC1685ZR mo5623B() {
        return this.f51574n;
    }

    @Override // p000.AbstractC7800oM
    /* renamed from: G0 */
    public final InterfaceC7733nM mo191a() {
        return this;
    }

    /* renamed from: H0 */
    public final InterfaceC6464dx m32214H0() {
        if (AbstractC12602pe0.m33328C(m32215I0())) {
            return null;
        }
        InterfaceC8602zx mo1043c = m32215I0().mo362r0().mo1043c();
        if (mo1043c instanceof InterfaceC6464dx) {
            return (InterfaceC6464dx) mo1043c;
        }
        return null;
    }

    /* renamed from: I0 */
    public final KU1 m32215I0() {
        KU1 ku1 = this.f51576p;
        if (ku1 != null) {
            return ku1;
        }
        AbstractC10379bz0.m10851d0("expandedType");
        throw null;
    }

    /* renamed from: J0 */
    public final KU1 m32216J0() {
        KU1 ku1 = this.f51575o;
        if (ku1 != null) {
            return ku1;
        }
        AbstractC10379bz0.m10851d0("underlyingType");
        throw null;
    }

    /* renamed from: K0 */
    public final void m32217K0(List list, KU1 ku1, KU1 ku12) {
        InterfaceC10139aZ0 interfaceC10139aZ0;
        KU1 m31658S;
        AbstractC10379bz0.m10865q(ku1, "underlyingType");
        AbstractC10379bz0.m10865q(ku12, "expandedType");
        this.f51568h = list;
        this.f51575o = ku1;
        this.f51576p = ku12;
        this.f51577q = AbstractC8978Ga2.m2714r(this);
        InterfaceC6464dx m32214H0 = m32214H0();
        if (m32214H0 == null || (interfaceC10139aZ0 = m32214H0.mo4951O()) == null) {
            interfaceC10139aZ0 = ZY0.f19402b;
        }
        InterfaceC10139aZ0 interfaceC10139aZ02 = interfaceC10139aZ0;
        OF1 of1 = new OF1(this, 24);
        T10 t10 = Ug2.f15641a;
        if (X10.m8104f(this)) {
            m31658S = X10.m8101c(W10.f16659k, toString());
        } else {
            InterfaceC11466ig2 mo2811o = mo2811o();
            if (mo2811o == null) {
                Ug2.m7388a(12);
                throw null;
            }
            List m7391d = Ug2.m7391d(((C7444j2) mo2811o).getParameters());
            C10651dg2.f43522b.getClass();
            m31658S = AbstractC11621je0.m31658S(C10651dg2.f43523c, mo2811o, m7391d, false, interfaceC10139aZ02, of1);
        }
        this.f51578r = m31658S;
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: W */
    public final AbstractC0200D1 mo5625W() {
        return this.f51570j;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return false;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC8602zx mo191a() {
        return this;
    }

    @Override // p000.M22
    /* renamed from: c */
    public final InterfaceC7733nM mo910c(Qg2 qg2) {
        AbstractC10379bz0.m10865q(qg2, "substitutor");
        if (qg2.f12594a.mo2027e()) {
            return this;
        }
        InterfaceC7602lM mo521f = mo521f();
        AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
        InterfaceC1368Ud annotations = getAnnotations();
        AbstractC10379bz0.m10864p(annotations, "<get-annotations>(...)");
        C12352o41 name = getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        C7609lS c7609lS = new C7609lS(this.f51566f, mo521f, annotations, name, this.f51567g, this.f51570j, this.f51571k, this.f51572l, this.f51573m, this.f51574n);
        List mo394i = mo394i();
        KU1 m32216J0 = m32216J0();
        Rl2 rl2 = Rl2.f13333c;
        c7609lS.m32217K0(mo394i, AbstractC12776qh2.m33645k(qg2.m6079g(m32216J0, rl2)), AbstractC12776qh2.m33645k(qg2.m6079g(m32215I0(), rl2)));
        return c7609lS;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5901l(this, obj);
    }

    @Override // p000.QY0
    public final C0621JR getVisibility() {
        return this.f51567g;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: h */
    public final KU1 mo2810h() {
        KU1 ku1 = this.f51578r;
        if (ku1 != null) {
            return ku1;
        }
        AbstractC10379bz0.m10851d0("defaultTypeImpl");
        throw null;
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        List list = this.f51568h;
        if (list != null) {
            return list;
        }
        AbstractC10379bz0.m10851d0("declaredTypeParametersImpl");
        throw null;
    }

    @Override // p000.QY0
    public final boolean isExternal() {
        return false;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        return this.f51569i;
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: r */
    public final boolean mo395r() {
        return Ug2.m7390c(m32216J0(), new C0463H(this, 4), null);
    }

    @Override // p000.AbstractC7670mM, p000.AbstractC0000A
    public final String toString() {
        return "typealias " + getName().m32911b();
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: w */
    public final QU1 mo5628w() {
        return this.f51572l;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7602lM mo191a() {
        return this;
    }
}
