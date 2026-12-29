package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Si2 implements InterfaceC11994lt2 {

    /* renamed from: a */
    public final InterfaceC11994lt2 f14087a;

    /* renamed from: b */
    public final InterfaceC11994lt2 f14088b;

    public Si2(InterfaceC11994lt2 interfaceC11994lt2, InterfaceC11994lt2 interfaceC11994lt22) {
        this.f14087a = interfaceC11994lt2;
        this.f14088b = interfaceC11994lt22;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: a */
    public final int mo2375a(InterfaceC2015cR interfaceC2015cR) {
        return Math.max(this.f14087a.mo2375a(interfaceC2015cR), this.f14088b.mo2375a(interfaceC2015cR));
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: b */
    public final int mo2376b(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return Math.max(this.f14087a.mo2376b(interfaceC2015cR, enumC10270bJ0), this.f14088b.mo2376b(interfaceC2015cR, enumC10270bJ0));
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: c */
    public final int mo2377c(InterfaceC2015cR interfaceC2015cR) {
        return Math.max(this.f14087a.mo2377c(interfaceC2015cR), this.f14088b.mo2377c(interfaceC2015cR));
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: d */
    public final int mo2378d(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return Math.max(this.f14087a.mo2378d(interfaceC2015cR, enumC10270bJ0), this.f14088b.mo2378d(interfaceC2015cR, enumC10270bJ0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Si2)) {
            return false;
        }
        Si2 si2 = (Si2) obj;
        return AbstractC10379bz0.m10859k(si2.f14087a, this.f14087a) && AbstractC10379bz0.m10859k(si2.f14088b, this.f14088b);
    }

    public final int hashCode() {
        return (this.f14088b.hashCode() * 31) + this.f14087a.hashCode();
    }

    public final String toString() {
        return "(" + this.f14087a + " ∪ " + this.f14088b + ')';
    }
}
