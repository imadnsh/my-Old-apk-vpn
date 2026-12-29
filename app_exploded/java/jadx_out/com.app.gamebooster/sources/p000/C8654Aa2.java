package p000;

/* renamed from: Aa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8654Aa2 extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC13623vs1 f303c;

    /* renamed from: d */
    public final int f304d;

    /* renamed from: e */
    public final FH1 f305e;

    /* renamed from: f */
    public final /* synthetic */ C6606g6 f306f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8654Aa2(C6606g6 c6606g6, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1, int i) {
        super(abstractC7491jm);
        this.f306f = c6606g6;
        this.f303c = interfaceC13623vs1;
        this.f304d = i;
        this.f305e = ((C0249Dm) interfaceC13623vs1).f2887a.f6642h;
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        int i = this.f304d + 1;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f303c;
        C6606g6 c6606g6 = this.f306f;
        AbstractC7491jm abstractC7491jm = this.f7904b;
        if (c6606g6.m29733c(i, abstractC7491jm, interfaceC13623vs1)) {
            return;
        }
        abstractC7491jm.m31767e(th);
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        F00 f00 = (F00) obj;
        AbstractC7491jm abstractC7491jm = this.f7904b;
        if (f00 != null && (AbstractC7491jm.m31764b(i) || AbstractC6490eM.m29052V(f00, this.f305e))) {
            abstractC7491jm.m31768g(i, f00);
            return;
        }
        if (AbstractC7491jm.m31763a(i)) {
            F00.m2050e(f00);
            if (this.f306f.m29733c(this.f304d + 1, abstractC7491jm, this.f303c)) {
                return;
            }
            abstractC7491jm.m31768g(1, null);
        }
    }
}
