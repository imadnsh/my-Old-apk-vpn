package p000;

/* renamed from: lq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7634lq extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC13623vs1 f51863c;

    /* renamed from: d */
    public final /* synthetic */ W92 f51864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7634lq(W92 w92, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        super(abstractC7491jm);
        this.f51864d = w92;
        this.f51863c = interfaceC13623vs1;
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        ((C12755qa2) this.f51864d.f16775c).mo1850b(this.f7904b, this.f51863c);
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        F00 f00 = (F00) obj;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f51863c;
        C9120Ir0 c9120Ir0 = ((C0249Dm) interfaceC13623vs1).f2887a;
        boolean m31763a = AbstractC7491jm.m31763a(i);
        boolean m29052V = AbstractC6490eM.m29052V(f00, c9120Ir0.f6642h);
        AbstractC7491jm abstractC7491jm = this.f7904b;
        if (f00 != null && m29052V) {
            if (m31763a && m29052V) {
                abstractC7491jm.m31768g(i, f00);
            } else {
                abstractC7491jm.m31768g(i & (-2), f00);
            }
        }
        if (!m31763a || m29052V || c9120Ir0.m3682a()) {
            return;
        }
        F00.m2050e(f00);
        ((C12755qa2) this.f51864d.f16775c).mo1850b(abstractC7491jm, interfaceC13623vs1);
    }
}
