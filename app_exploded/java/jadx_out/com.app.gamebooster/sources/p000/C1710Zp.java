package p000;

/* renamed from: Zp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1710Zp {

    /* renamed from: a */
    public final EnumC10435cK0 f19600a;

    /* renamed from: b */
    public final int f19601b;

    /* renamed from: c */
    public final int f19602c;

    public C1710Zp(EnumC10435cK0 enumC10435cK0, int i, int i2) {
        this.f19600a = enumC10435cK0;
        this.f19601b = i;
        this.f19602c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710Zp)) {
            return false;
        }
        C1710Zp c1710Zp = (C1710Zp) obj;
        return this.f19600a == c1710Zp.f19600a && this.f19601b == c1710Zp.f19601b && this.f19602c == c1710Zp.f19602c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19602c) + GD0.m2519a(this.f19601b, this.f19600a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BoxChildSelector(type=" + this.f19600a + ", horizontalAlignment=" + ((Object) C7514k7.m31848b(this.f19601b)) + ", verticalAlignment=" + ((Object) C7655m7.m32389b(this.f19602c)) + ')';
    }
}
