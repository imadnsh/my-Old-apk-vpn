package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KN0 implements PN0, InterfaceC1218SG {

    /* renamed from: a */
    public final HN0 f7880a;

    /* renamed from: b */
    public final InterfaceC0481HG f7881b;

    public KN0(HN0 hn0, InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "coroutineContext");
        this.f7880a = hn0;
        this.f7881b = interfaceC0481HG;
        if (((ZN0) hn0).f19234d == FN0.f4188a) {
            AbstractC13426uh0.m34967j(interfaceC0481HG, null);
        }
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f7881b;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        HN0 hn0 = this.f7880a;
        if (((ZN0) hn0).f19234d.compareTo(FN0.f4188a) <= 0) {
            hn0.mo3079b(this);
            AbstractC13426uh0.m34967j(this.f7881b, null);
        }
    }
}
