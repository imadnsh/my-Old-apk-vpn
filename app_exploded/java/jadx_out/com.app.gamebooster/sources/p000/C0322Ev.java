package p000;

/* renamed from: Ev */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0322Ev extends AbstractC0258Dv {
    public C0322Ev(InterfaceC13999y90 interfaceC13999y90, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr, int i2) {
        super((i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? EnumC6392cr.f42842a : enumC6392cr, (i2 & 2) != 0 ? C12505p00.f54523a : interfaceC0481HG, interfaceC13999y90);
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: f */
    public final AbstractC8398wv mo928f(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return new C0322Ev(i, enumC6392cr, interfaceC0481HG, this.f3011d);
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: g */
    public final InterfaceC13999y90 mo2030g() {
        return this.f3011d;
    }

    @Override // p000.AbstractC0258Dv
    /* renamed from: i */
    public final Object mo1672i(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        Object collect = this.f3011d.collect(a90, interfaceC8489yF);
        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
    }
}
