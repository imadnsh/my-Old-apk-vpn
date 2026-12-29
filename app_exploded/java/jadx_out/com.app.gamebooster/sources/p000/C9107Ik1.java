package p000;

/* renamed from: Ik1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9107Ik1 implements EL0 {

    /* renamed from: a */
    public final AbstractC9917Xk1 f6567a;

    /* renamed from: b */
    public final FB1 f6568b;

    /* renamed from: c */
    public final C0473H9 f6569c;

    public C9107Ik1(AbstractC9917Xk1 abstractC9917Xk1, C9053Hk1 c9053Hk1, C0473H9 c0473h9) {
        this.f6567a = abstractC9917Xk1;
        this.f6568b = c9053Hk1;
        this.f6569c = c0473h9;
    }

    @Override // p000.EL0
    /* renamed from: a */
    public final int mo1852a() {
        return this.f6568b.mo2191g0().f5503b;
    }

    @Override // p000.EL0
    /* renamed from: b */
    public final void mo1853b(int i, Object obj, InterfaceC1537XB interfaceC1537XB, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1201380429);
        int i3 = (c6548fC.m29345d(i) ? 4 : 2) | i2 | (c6548fC.m29353h(obj) ? 32 : 16) | (c6548fC.m29349f(this) ? 256 : 128);
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            AbstractC12776qh2.m33633c(obj, i, this.f6567a.f17942B, FB1.m2174x0(1142237095, new C7667mJ(this, i, 3), c6548fC), c6548fC, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(this, i, obj, i2, 9);
        }
    }

    @Override // p000.EL0
    /* renamed from: d */
    public final int mo1855d(Object obj) {
        return this.f6569c.m2993k(obj);
    }

    @Override // p000.EL0
    /* renamed from: e */
    public final Object mo1856e(int i) {
        Object m2994l = this.f6569c.m2994l(i);
        return m2994l == null ? this.f6568b.m2193h0(i) : m2994l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9107Ik1)) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f6568b, ((C9107Ik1) obj).f6568b);
    }

    public final int hashCode() {
        return this.f6568b.hashCode();
    }
}
