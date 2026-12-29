package p000;

/* renamed from: r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7996r extends AbstractC0897NQ {

    /* renamed from: b */
    public final KU1 f55884b;

    /* renamed from: c */
    public final KU1 f55885c;

    public C7996r(KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(ku1, "delegate");
        AbstractC10379bz0.m10865q(ku12, "abbreviation");
        this.f55884b = ku1;
        this.f55885c = ku12;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new C7996r(this.f55884b.mo1476y0(c10651dg2), this.f55885c);
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: B0 */
    public final KU1 mo1473B0() {
        return this.f55884b;
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: D0 */
    public final AbstractC0897NQ mo1114D0(KU1 ku1) {
        return new C7996r(ku1, this.f55885c);
    }

    @Override // p000.KU1
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final C7996r mo365w0(boolean z) {
        return new C7996r(this.f55884b.mo365w0(z), this.f55885c.mo365w0(z));
    }

    @Override // p000.AbstractC0897NQ, p000.AbstractC11967lk2
    /* renamed from: F0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C7996r mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f55884b;
        AbstractC10379bz0.m10865q(ku1, "type");
        KU1 ku12 = this.f55885c;
        AbstractC10379bz0.m10865q(ku12, "type");
        return new C7996r(ku1, ku12);
    }
}
