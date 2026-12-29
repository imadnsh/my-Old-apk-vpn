package p000;

/* renamed from: Gq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0453Gq extends AbstractC11039g11 implements InterfaceC8262uq, TI0 {

    /* renamed from: a */
    public C1083QE f5296a;

    /* renamed from: b */
    public boolean f5297b;

    /* renamed from: r0 */
    public static final C11403iE1 m2797r0(C0453Gq c0453Gq, AbstractC11715k91 abstractC11715k91, C6539f3 c6539f3) {
        C11403iE1 c11403iE1;
        if (c0453Gq.isAttached() && c0453Gq.f5297b) {
            AbstractC11715k91 m3493r0 = IK1.m3493r0(c0453Gq);
            if (!abstractC11715k91.mo8553k()) {
                abstractC11715k91 = null;
            }
            if (abstractC11715k91 != null && (c11403iE1 = (C11403iE1) c6539f3.invoke()) != null) {
                return c11403iE1.m30274i(m3493r0.mo8546C(abstractC11715k91, false).m30269d());
            }
        }
        return null;
    }

    @Override // p000.TI0
    /* renamed from: N */
    public final void mo2798N(YI0 yi0) {
        this.f5297b = true;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC8262uq
    /* renamed from: i0 */
    public final Object mo2799i0(AbstractC11715k91 abstractC11715k91, C6539f3 c6539f3, AbstractC0017AF abstractC0017AF) {
        Object m8934m = AbstractC1676ZI.m8934m(new C0382Fq(this, abstractC11715k91, c6539f3, new C8058rl(this, abstractC11715k91, c6539f3, 1), null), abstractC0017AF);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }
}
