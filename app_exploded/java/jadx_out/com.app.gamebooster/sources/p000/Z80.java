package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Z80 extends W80 implements Xg2 {

    /* renamed from: d */
    public final W80 f19031d;

    /* renamed from: e */
    public final AbstractC13206tI0 f19032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z80(W80 w80, AbstractC13206tI0 abstractC13206tI0) {
        super(w80.f16748b, w80.f16749c);
        AbstractC10379bz0.m10865q(w80, "origin");
        AbstractC10379bz0.m10865q(abstractC13206tI0, "enhancement");
        this.f19031d = w80;
        this.f19032e = abstractC13206tI0;
    }

    @Override // p000.W80
    /* renamed from: A0 */
    public final String mo7853A0(C0095BR c0095br, C0095BR c0095br2) {
        C0291ER c0291er = c0095br2.f1061a;
        return ((Boolean) c0291er.f3386m.getValue(c0291er, C0291ER.f3349Y[11])).booleanValue() ? c0095br.m566X(this.f19032e) : this.f19031d.mo7853A0(c0095br, c0095br2);
    }

    @Override // p000.Xg2
    /* renamed from: G */
    public final AbstractC13206tI0 mo5211G() {
        return this.f19032e;
    }

    @Override // p000.Xg2
    /* renamed from: Y */
    public final AbstractC11967lk2 mo5212Y() {
        return this.f19031d;
    }

    @Override // p000.W80
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f19032e + ")] " + this.f19031d;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        W80 w80 = this.f19031d;
        AbstractC10379bz0.m10865q(w80, "type");
        AbstractC13206tI0 abstractC13206tI0 = this.f19032e;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        return new Z80(w80, abstractC13206tI0);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: w0 */
    public final AbstractC11967lk2 mo365w0(boolean z) {
        return AbstractC11188gw2.m29907i0(this.f19031d.mo365w0(z), this.f19032e.mo6344v0().mo365w0(z));
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        W80 w80 = this.f19031d;
        AbstractC10379bz0.m10865q(w80, "type");
        AbstractC13206tI0 abstractC13206tI0 = this.f19032e;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        return new Z80(w80, abstractC13206tI0);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: y0 */
    public final AbstractC11967lk2 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return AbstractC11188gw2.m29907i0(this.f19031d.mo1476y0(c10651dg2), this.f19032e);
    }

    @Override // p000.W80
    /* renamed from: z0 */
    public final KU1 mo7854z0() {
        return this.f19031d.mo7854z0();
    }
}
