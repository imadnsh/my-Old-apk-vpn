package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D91 extends AbstractC0897NQ implements InterfaceC1347UI {

    /* renamed from: b */
    public final KU1 f2477b;

    public D91(KU1 ku1) {
        AbstractC10379bz0.m10865q(ku1, "delegate");
        this.f2477b = ku1;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new D91(this.f2477b.mo1476y0(c10651dg2));
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: B0 */
    public final KU1 mo1473B0() {
        return this.f2477b;
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: D */
    public final AbstractC11967lk2 mo1474D(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "replacement");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (!Ug2.m7393f(mo6344v0) && !Ug2.m7392e(mo6344v0)) {
            return mo6344v0;
        }
        if (mo6344v0 instanceof KU1) {
            KU1 ku1 = (KU1) mo6344v0;
            KU1 mo365w0 = ku1.mo365w0(false);
            return !Ug2.m7393f(ku1) ? mo365w0 : new D91(mo365w0);
        }
        if (!(mo6344v0 instanceof W80)) {
            throw new NoWhenBranchMatchedException();
        }
        W80 w80 = (W80) mo6344v0;
        KU1 ku12 = w80.f16748b;
        KU1 mo365w02 = ku12.mo365w0(false);
        if (Ug2.m7393f(ku12)) {
            mo365w02 = new D91(mo365w02);
        }
        KU1 ku13 = w80.f16749c;
        KU1 mo365w03 = ku13.mo365w0(false);
        if (Ug2.m7393f(ku13)) {
            mo365w03 = new D91(mo365w03);
        }
        return AbstractC11188gw2.m29907i0(AbstractC11621je0.m31696y(mo365w02, mo365w03), AbstractC11188gw2.m29920x(mo6344v0));
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: D0 */
    public final AbstractC0897NQ mo1114D0(KU1 ku1) {
        return new D91(ku1);
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: R */
    public final boolean mo1475R() {
        return true;
    }

    @Override // p000.AbstractC0897NQ, p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return false;
    }

    @Override // p000.KU1, p000.AbstractC11967lk2
    /* renamed from: y0 */
    public final AbstractC11967lk2 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new D91(this.f2477b.mo1476y0(c10651dg2));
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        return z ? this.f2477b.mo365w0(true) : this;
    }
}
