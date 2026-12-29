package p000;

/* renamed from: Ry0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9620Ry0 extends AbstractC9890Wy0 {

    /* renamed from: b */
    public EnumC9836Vy0 f13549b;

    /* renamed from: c */
    public boolean f13550c;

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return this.f13549b == EnumC9836Vy0.f16598a ? interfaceC9674Sy0.mo932E(i) : interfaceC9674Sy0.mo937c(i);
    }

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return this.f13549b == EnumC9836Vy0.f16598a ? interfaceC9674Sy0.mo932E(i) : interfaceC9674Sy0.mo937c(i);
    }

    @Override // p000.AbstractC9890Wy0
    /* renamed from: r0 */
    public final long mo6550r0(InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int mo932E = this.f13549b == EnumC9836Vy0.f16598a ? interfaceC11440iX0.mo932E(C7945qE.m33513h(j)) : interfaceC11440iX0.mo937c(C7945qE.m33513h(j));
        if (mo932E < 0) {
            mo932E = 0;
        }
        if (mo932E < 0) {
            AbstractC13471uw0.m35010a("height must be >= 0");
        }
        return AbstractC8158tE.m34618h(0, Integer.MAX_VALUE, mo932E, mo932E);
    }

    @Override // p000.AbstractC9890Wy0
    /* renamed from: s0 */
    public final boolean mo6551s0() {
        return this.f13550c;
    }
}
