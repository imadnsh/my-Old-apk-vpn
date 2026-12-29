package p000;

/* renamed from: Hb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0504Hb implements InterfaceC11994lt2 {

    /* renamed from: a */
    public final int f5859a;

    /* renamed from: b */
    public final String f5860b;

    /* renamed from: c */
    public final C9433Ol1 f5861c = AbstractC11621je0.m31648I(C9670Sw0.f14251e);

    /* renamed from: d */
    public final C9433Ol1 f5862d = AbstractC11621je0.m31648I(Boolean.TRUE);

    public C0504Hb(int i, String str) {
        this.f5859a = i;
        this.f5860b = str;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: a */
    public final int mo2375a(InterfaceC2015cR interfaceC2015cR) {
        return m3235e().f14253b;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: b */
    public final int mo2376b(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return m3235e().f14254c;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: c */
    public final int mo2377c(InterfaceC2015cR interfaceC2015cR) {
        return m3235e().f14255d;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: d */
    public final int mo2378d(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return m3235e().f14252a;
    }

    /* renamed from: e */
    public final C9670Sw0 m3235e() {
        return (C9670Sw0) this.f5861c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0504Hb) {
            return this.f5859a == ((C0504Hb) obj).f5859a;
        }
        return false;
    }

    /* renamed from: f */
    public final void m3236f(boolean z) {
        this.f5862d.setValue(Boolean.valueOf(z));
    }

    /* renamed from: g */
    public final void m3237g(Qt2 qt2, int i) {
        int i2 = this.f5859a;
        if (i == 0 || (i & i2) != 0) {
            this.f5861c.setValue(qt2.f12764a.mo2445g(i2));
            m3236f(qt2.f12764a.mo2450q(i2));
        }
    }

    public final int hashCode() {
        return this.f5859a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5860b);
        sb.append('(');
        sb.append(m3235e().f14252a);
        sb.append(", ");
        sb.append(m3235e().f14253b);
        sb.append(", ");
        sb.append(m3235e().f14254c);
        sb.append(", ");
        return AbstractC8323vk.m35204o(sb, m3235e().f14255d, ')');
    }
}
