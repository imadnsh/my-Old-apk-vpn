package p000;

/* renamed from: Zy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10052Zy0 extends AbstractC9890Wy0 {

    /* renamed from: b */
    public EnumC9836Vy0 f19726b;

    /* renamed from: c */
    public boolean f19727c;

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return this.f19726b == EnumC9836Vy0.f16598a ? interfaceC9674Sy0.mo934L(i) : interfaceC9674Sy0.mo935N(i);
    }

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return this.f19726b == EnumC9836Vy0.f16598a ? interfaceC9674Sy0.mo934L(i) : interfaceC9674Sy0.mo935N(i);
    }

    @Override // p000.AbstractC9890Wy0
    /* renamed from: r0 */
    public final long mo6550r0(InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int mo934L = this.f19726b == EnumC9836Vy0.f16598a ? interfaceC11440iX0.mo934L(C7945qE.m33512g(j)) : interfaceC11440iX0.mo935N(C7945qE.m33512g(j));
        if (mo934L < 0) {
            mo934L = 0;
        }
        if (mo934L < 0) {
            AbstractC13471uw0.m35010a("width must be >= 0");
        }
        return AbstractC8158tE.m34618h(mo934L, mo934L, 0, Integer.MAX_VALUE);
    }

    @Override // p000.AbstractC9890Wy0
    /* renamed from: s0 */
    public final boolean mo6551s0() {
        return this.f19727c;
    }
}
