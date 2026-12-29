package p000;

/* renamed from: pK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12558pK0 implements EL0 {

    /* renamed from: a */
    public final HK0 f54726a;

    /* renamed from: b */
    public final C12394oK0 f54727b;

    /* renamed from: c */
    public final C0473H9 f54728c;

    public C12558pK0(HK0 hk0, C12394oK0 c12394oK0, C0473H9 c0473h9) {
        this.f54726a = hk0;
        this.f54727b = c12394oK0;
        this.f54728c = c0473h9;
    }

    @Override // p000.EL0
    /* renamed from: a */
    public final int mo1852a() {
        return this.f54727b.mo2191g0().f5503b;
    }

    @Override // p000.EL0
    /* renamed from: b */
    public final void mo1853b(int i, Object obj, InterfaceC1537XB interfaceC1537XB, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1493551140);
        int i3 = (c6548fC.m29345d(i) ? 4 : 2) | i2 | (c6548fC.m29353h(obj) ? 32 : 16) | (c6548fC.m29349f(this) ? 256 : 128);
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            AbstractC12776qh2.m33633c(obj, i, this.f54726a.f5647q, FB1.m2174x0(726189336, new C7667mJ(this, i, 1), c6548fC), c6548fC, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(this, i, obj, i2, 6);
        }
    }

    @Override // p000.EL0
    /* renamed from: c */
    public final Object mo1854c(int i) {
        return this.f54727b.m2189e0(i);
    }

    @Override // p000.EL0
    /* renamed from: d */
    public final int mo1855d(Object obj) {
        return this.f54728c.m2993k(obj);
    }

    @Override // p000.EL0
    /* renamed from: e */
    public final Object mo1856e(int i) {
        Object m2994l = this.f54728c.m2994l(i);
        return m2994l == null ? this.f54727b.m2193h0(i) : m2994l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12558pK0)) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f54727b, ((C12558pK0) obj).f54727b);
    }

    public final int hashCode() {
        return this.f54727b.hashCode();
    }
}
