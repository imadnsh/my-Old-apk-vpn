package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zf2 extends AbstractC9958Ye0 implements Yf2 {

    /* renamed from: H */
    public static final C9695Th1 f19480H;

    /* renamed from: E */
    public final V02 f19481E;

    /* renamed from: F */
    public final InterfaceC10161ag2 f19482F;

    /* renamed from: G */
    public C1652Yw f19483G;

    static {
        IF1.f6249a.mo3774h(new C8963Ft1(Zf2.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0));
        f19480H = new C9695Th1();
    }

    public Zf2(V02 v02, InterfaceC10161ag2 interfaceC10161ag2, C1652Yw c1652Yw, Yf2 yf2, InterfaceC1368Ud interfaceC1368Ud, int i, IX1 ix1) {
        super(i, interfaceC1368Ud, interfaceC10161ag2, yf2, AbstractC10954fY1.f45046e, ix1);
        this.f19481E = v02;
        this.f19482F = interfaceC10161ag2;
        C7713n2 c7713n2 = new C7713n2(17, this, c1652Yw);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        new C13387uR0(c14038yR0, c7713n2);
        this.f19483G = c1652Yw;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC7703mt
    /* renamed from: C */
    public final InterfaceC7703mt mo895C(InterfaceC6464dx interfaceC6464dx, N01 n01, C0621JR c0621jr) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "newOwner");
        AbstractC10379bz0.m10865q(c0621jr, "visibility");
        AbstractC8432xM.m35732r(2, "kind");
        C9904Xe0 m8661N0 = m8661N0(Qg2.f12593b);
        m8661N0.f17806b = interfaceC6464dx;
        m8661N0.f17807c = n01;
        m8661N0.f17808d = c0621jr;
        m8661N0.f17810f = 2;
        m8661N0.f17817m = false;
        InterfaceC7602lM mo8660K0 = m8661N0.f17828x.mo8660K0(m8661N0);
        AbstractC10379bz0.m10863o(mo8660K0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Yf2) mo8660K0;
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public final AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "newOwner");
        AbstractC8432xM.m35732r(i, "kind");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        if (i != 1) {
        }
        return new Zf2(this.f19481E, this.f19482F, this.f19483G, this, interfaceC1368Ud, 1, ix1);
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public final Yf2 mo191a() {
        InterfaceC9850We0 mo191a = super.mo191a();
        AbstractC10379bz0.m10863o(mo191a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Yf2) mo191a;
    }

    @Override // p000.InterfaceC8556zE
    /* renamed from: T */
    public final boolean mo8768T() {
        return this.f19483G.f18915E;
    }

    @Override // p000.AbstractC9958Ye0, p000.M22
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final Zf2 mo910c(Qg2 qg2) {
        AbstractC10379bz0.m10865q(qg2, "substitutor");
        InterfaceC9850We0 mo910c = super.mo910c(qg2);
        AbstractC10379bz0.m10863o(mo910c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        Zf2 zf2 = (Zf2) mo910c;
        AbstractC13206tI0 abstractC13206tI0 = zf2.f18718h;
        AbstractC10379bz0.m10862n(abstractC13206tI0);
        C1652Yw mo910c2 = this.f19483G.mo185G0().mo910c(Qg2.m6075d(abstractC13206tI0));
        if (mo910c2 == null) {
            return null;
        }
        zf2.f19483G = mo910c2;
        return zf2;
    }

    @Override // p000.InterfaceC8556zE
    /* renamed from: U */
    public final InterfaceC6464dx mo8770U() {
        InterfaceC6464dx mo8770U = this.f19483G.mo8770U();
        AbstractC10379bz0.m10864p(mo8770U, "getConstructedClass(...)");
        return mo8770U;
    }

    @Override // p000.AbstractC7800oM, p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC0063Ax mo521f() {
        return this.f19482F;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC7564kt
    public final AbstractC13206tI0 getReturnType() {
        AbstractC13206tI0 abstractC13206tI0 = this.f18718h;
        AbstractC10379bz0.m10862n(abstractC13206tI0);
        return abstractC13206tI0;
    }

    @Override // p000.AbstractC7800oM, p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        return this.f19482F;
    }
}
