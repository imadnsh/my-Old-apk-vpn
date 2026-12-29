package p000;

import com.ironsource.C5126m4;

/* renamed from: gU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6631gU extends Og2 {

    /* renamed from: b */
    public final Og2 f45615b;

    /* renamed from: c */
    public final Og2 f45616c;

    public C6631gU(Og2 og2, Og2 og22) {
        this.f45615b = og2;
        this.f45616c = og22;
    }

    @Override // p000.Og2
    /* renamed from: a */
    public final boolean mo2023a() {
        return this.f45615b.mo2023a() || this.f45616c.mo2023a();
    }

    @Override // p000.Og2
    /* renamed from: b */
    public final boolean mo2024b() {
        return this.f45615b.mo2024b() || this.f45616c.mo2024b();
    }

    @Override // p000.Og2
    /* renamed from: c */
    public final InterfaceC1368Ud mo2025c(InterfaceC1368Ud interfaceC1368Ud) {
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        return this.f45616c.mo2025c(this.f45615b.mo2025c(interfaceC1368Ud));
    }

    @Override // p000.Og2
    /* renamed from: d */
    public final Ig2 mo2026d(AbstractC13206tI0 abstractC13206tI0) {
        Ig2 mo2026d = this.f45615b.mo2026d(abstractC13206tI0);
        return mo2026d == null ? this.f45616c.mo2026d(abstractC13206tI0) : mo2026d;
    }

    @Override // p000.Og2
    /* renamed from: f */
    public final AbstractC13206tI0 mo2028f(AbstractC13206tI0 abstractC13206tI0, Rl2 rl2) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "topLevelType");
        AbstractC10379bz0.m10865q(rl2, C5126m4.i.f35940O);
        return this.f45616c.mo2028f(this.f45615b.mo2028f(abstractC13206tI0, rl2), rl2);
    }
}
