package p000;

/* renamed from: Dn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0250Dn implements InterfaceC7869p7 {

    /* renamed from: a */
    public final float f2904a;

    /* renamed from: b */
    public final float f2905b;

    public C0250Dn(float f, float f2) {
        this.f2904a = f;
        this.f2905b = f2;
    }

    @Override // p000.InterfaceC7869p7
    /* renamed from: a */
    public final long mo312a(long j, long j2, EnumC10270bJ0 enumC10270bJ0) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21742a;
        float f3 = this.f2904a;
        if (enumC10270bJ0 != enumC10270bJ02) {
            f3 *= -1;
        }
        float f4 = 1;
        float f5 = (f3 + f4) * f;
        float f6 = (f4 + this.f2905b) * f2;
        return (Math.round(f6) & 4294967295L) | (Math.round(f5) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0250Dn)) {
            return false;
        }
        C0250Dn c0250Dn = (C0250Dn) obj;
        return Float.compare(this.f2904a, c0250Dn.f2904a) == 0 && Float.compare(this.f2905b, c0250Dn.f2905b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2905b) + (Float.hashCode(this.f2904a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f2904a);
        sb.append(", verticalBias=");
        return AbstractC0804Lz.m4596m(sb, this.f2905b, ')');
    }
}
