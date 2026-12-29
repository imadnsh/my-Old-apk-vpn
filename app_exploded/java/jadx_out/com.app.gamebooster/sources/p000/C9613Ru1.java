package p000;

/* renamed from: Ru1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9613Ru1 extends AbstractC0392G {

    /* renamed from: e */
    public final C9773Ut1 f13451e;

    /* renamed from: f */
    public final C9613Ru1 f13452f;

    /* renamed from: g */
    public final C7576kx f13453g;

    /* renamed from: h */
    public final EnumC9719Tt1 f13454h;

    /* renamed from: i */
    public final boolean f13455i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9613Ru1(C9773Ut1 c9773Ut1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, IX1 ix1, C9613Ru1 c9613Ru1) {
        super(interfaceC12681q41, qu1, ix1);
        AbstractC10379bz0.m10865q(c9773Ut1, "classProto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        this.f13451e = c9773Ut1;
        this.f13452f = c9613Ru1;
        this.f13453g = AbstractC10369bv2.m10799u(interfaceC12681q41, c9773Ut1.f15804e);
        EnumC9719Tt1 enumC9719Tt1 = (EnumC9719Tt1) T80.f14470f.mo5911d(c9773Ut1.f15803d);
        this.f13454h = enumC9719Tt1 == null ? EnumC9719Tt1.CLASS : enumC9719Tt1;
        this.f13455i = T80.f14471g.mo5911d(c9773Ut1.f15803d).booleanValue();
        T80.f14472h.getClass();
    }

    @Override // p000.AbstractC0392G
    /* renamed from: j */
    public final C9576Rc0 mo2472j() {
        return this.f13453g.m32095a();
    }
}
