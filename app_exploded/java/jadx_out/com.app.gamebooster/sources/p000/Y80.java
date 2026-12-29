package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y80 extends W80 implements InterfaceC1347UI {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y80(KU1 ku1, KU1 ku12) {
        super(ku1, ku12);
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
    }

    @Override // p000.W80
    /* renamed from: A0 */
    public final String mo7853A0(C0095BR c0095br, C0095BR c0095br2) {
        boolean m1888n = c0095br2.f1061a.m1888n();
        KU1 ku1 = this.f16749c;
        KU1 ku12 = this.f16748b;
        if (!m1888n) {
            return c0095br.m549F(c0095br.m566X(ku12), c0095br.m566X(ku1), Uv2.m7473E(this));
        }
        return "(" + c0095br.m566X(ku12) + ".." + c0095br.m566X(ku1) + ')';
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: D */
    public final AbstractC11967lk2 mo1474D(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC11967lk2 m31696y;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "replacement");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            m31696y = mo6344v0;
        } else {
            if (!(mo6344v0 instanceof KU1)) {
                throw new NoWhenBranchMatchedException();
            }
            KU1 ku1 = (KU1) mo6344v0;
            m31696y = AbstractC11621je0.m31696y(ku1, ku1.mo365w0(true));
        }
        return AbstractC11188gw2.m29875H(m31696y, mo6344v0);
    }

    @Override // p000.InterfaceC1347UI
    /* renamed from: R */
    public final boolean mo1475R() {
        KU1 ku1 = this.f16748b;
        return (ku1.mo362r0().mo1043c() instanceof Eg2) && AbstractC10379bz0.m10859k(ku1.mo362r0(), this.f16749c.mo362r0());
    }

    @Override // p000.W80
    public final String toString() {
        return "(" + this.f16748b + ".." + this.f16749c + ')';
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f16748b;
        AbstractC10379bz0.m10865q(ku1, "type");
        KU1 ku12 = this.f16749c;
        AbstractC10379bz0.m10865q(ku12, "type");
        return new Y80(ku1, ku12);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: w0 */
    public final AbstractC11967lk2 mo365w0(boolean z) {
        return AbstractC11621je0.m31696y(this.f16748b.mo365w0(z), this.f16749c.mo365w0(z));
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f16748b;
        AbstractC10379bz0.m10865q(ku1, "type");
        KU1 ku12 = this.f16749c;
        AbstractC10379bz0.m10865q(ku12, "type");
        return new Y80(ku1, ku12);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: y0 */
    public final AbstractC11967lk2 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return AbstractC11621je0.m31696y(this.f16748b.mo1476y0(c10651dg2), this.f16749c.mo1476y0(c10651dg2));
    }

    @Override // p000.W80
    /* renamed from: z0 */
    public final KU1 mo7854z0() {
        return this.f16748b;
    }
}
