package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class W80 extends AbstractC11967lk2 implements InterfaceC13858xI0 {

    /* renamed from: b */
    public final KU1 f16748b;

    /* renamed from: c */
    public final KU1 f16749c;

    public W80(KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
        this.f16748b = ku1;
        this.f16749c = ku12;
    }

    /* renamed from: A0 */
    public abstract String mo7853A0(C0095BR c0095br, C0095BR c0095br2);

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return mo7854z0().mo360l0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        return mo7854z0().mo361o0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return mo7854z0().mo362r0();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return mo7854z0().mo363t0();
    }

    public String toString() {
        return C0095BR.f1060e.m566X(this);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public InterfaceC10139aZ0 mo367y() {
        return mo7854z0().mo367y();
    }

    /* renamed from: z0 */
    public abstract KU1 mo7854z0();
}
