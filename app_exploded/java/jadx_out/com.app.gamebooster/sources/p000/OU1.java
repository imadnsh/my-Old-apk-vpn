package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OU1 extends AbstractC0897NQ implements Xg2 {

    /* renamed from: b */
    public final KU1 f10914b;

    /* renamed from: c */
    public final AbstractC13206tI0 f10915c;

    public OU1(KU1 ku1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(ku1, "delegate");
        AbstractC10379bz0.m10865q(abstractC13206tI0, "enhancement");
        this.f10914b = ku1;
        this.f10915c = abstractC13206tI0;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        AbstractC11967lk2 m29907i0 = AbstractC11188gw2.m29907i0(this.f10914b.mo1476y0(c10651dg2), this.f10915c);
        AbstractC10379bz0.m10863o(m29907i0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KU1) m29907i0;
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: B0 */
    public final KU1 mo1473B0() {
        return this.f10914b;
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: D0 */
    public final AbstractC0897NQ mo1114D0(KU1 ku1) {
        return new OU1(ku1, this.f10915c);
    }

    @Override // p000.AbstractC0897NQ, p000.AbstractC11967lk2
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final OU1 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f10914b;
        AbstractC10379bz0.m10865q(ku1, "type");
        AbstractC13206tI0 abstractC13206tI0 = this.f10915c;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        return new OU1(ku1, abstractC13206tI0);
    }

    @Override // p000.Xg2
    /* renamed from: G */
    public final AbstractC13206tI0 mo5211G() {
        return this.f10915c;
    }

    @Override // p000.Xg2
    /* renamed from: Y */
    public final AbstractC11967lk2 mo5212Y() {
        return this.f10914b;
    }

    @Override // p000.KU1
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f10915c + ")] " + this.f10914b;
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        AbstractC11967lk2 m29907i0 = AbstractC11188gw2.m29907i0(this.f10914b.mo365w0(z), this.f10915c.mo6344v0().mo365w0(z));
        AbstractC10379bz0.m10863o(m29907i0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KU1) m29907i0;
    }
}
