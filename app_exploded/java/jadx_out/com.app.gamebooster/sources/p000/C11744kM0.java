package p000;

/* renamed from: kM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11744kM0 implements EL0 {

    /* renamed from: a */
    public final C13866xM0 f50785a;

    /* renamed from: b */
    public final C11581jM0 f50786b;

    /* renamed from: c */
    public final PK0 f50787c;

    /* renamed from: d */
    public final C0473H9 f50788d;

    public C11744kM0(C13866xM0 c13866xM0, C11581jM0 c11581jM0, PK0 pk0, C0473H9 c0473h9) {
        this.f50785a = c13866xM0;
        this.f50786b = c11581jM0;
        this.f50787c = pk0;
        this.f50788d = c0473h9;
    }

    @Override // p000.EL0
    /* renamed from: a */
    public final int mo1852a() {
        return this.f50786b.mo2191g0().f5503b;
    }

    @Override // p000.EL0
    /* renamed from: b */
    public final void mo1853b(int i, Object obj, InterfaceC1537XB interfaceC1537XB, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-462424778);
        int i3 = (c6548fC.m29345d(i) ? 4 : 2) | i2 | (c6548fC.m29353h(obj) ? 32 : 16) | (c6548fC.m29349f(this) ? 256 : 128);
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            AbstractC12776qh2.m33633c(obj, i, this.f50785a.f60317r, FB1.m2174x0(-824725566, new C7667mJ(this, i, 2), c6548fC), c6548fC, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(this, i, obj, i2, 8);
        }
    }

    @Override // p000.EL0
    /* renamed from: c */
    public final Object mo1854c(int i) {
        return this.f50786b.m2189e0(i);
    }

    @Override // p000.EL0
    /* renamed from: d */
    public final int mo1855d(Object obj) {
        return this.f50788d.m2993k(obj);
    }

    @Override // p000.EL0
    /* renamed from: e */
    public final Object mo1856e(int i) {
        Object m2994l = this.f50788d.m2994l(i);
        return m2994l == null ? this.f50786b.m2193h0(i) : m2994l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11744kM0)) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f50786b, ((C11744kM0) obj).f50786b);
    }

    public final int hashCode() {
        return this.f50786b.hashCode();
    }
}
