package p000;

/* renamed from: OQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC0962OQ extends AbstractC0897NQ {

    /* renamed from: b */
    public final KU1 f10884b;

    public AbstractC0962OQ(KU1 ku1) {
        this.f10884b = ku1;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return c10651dg2 != mo361o0() ? new NU1(this, c10651dg2) : this;
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: B0 */
    public final KU1 mo1473B0() {
        return this.f10884b;
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        return z == mo363t0() ? this : this.f10884b.mo365w0(z).mo1476y0(mo361o0());
    }
}
