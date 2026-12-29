package p000;

/* renamed from: zQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8568zQ extends AbstractC0897NQ implements InterfaceC1347UI, InterfaceC10108aJ1 {

    /* renamed from: b */
    public final KU1 f61821b;

    /* renamed from: c */
    public final boolean f61822c;

    public C8568zQ(KU1 ku1, boolean z) {
        this.f61821b = ku1;
        this.f61822c = z;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new C8568zQ(this.f61821b.mo1476y0(c10651dg2), this.f61822c);
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: B0 */
    public final KU1 mo1473B0() {
        return this.f61821b;
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: D */
    public final AbstractC11967lk2 mo1474D(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "replacement");
        return U51.m7265x(abstractC13206tI0.mo6344v0(), this.f61822c);
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: D0 */
    public final AbstractC0897NQ mo1114D0(KU1 ku1) {
        return new C8568zQ(ku1, this.f61822c);
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: R */
    public final boolean mo1475R() {
        KU1 ku1 = this.f61821b;
        ku1.mo362r0();
        return ku1.mo362r0().mo1043c() instanceof Eg2;
    }

    @Override // p000.AbstractC0897NQ, p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return false;
    }

    @Override // p000.KU1
    public final String toString() {
        return this.f61821b + " & Any";
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        return z ? this.f61821b.mo365w0(z) : this;
    }
}
