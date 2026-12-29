package p000;

/* renamed from: Cx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8808Cx0 {

    /* renamed from: e */
    public static final C8808Cx0 f2319e = new C8808Cx0(0, 0, 0, 0);

    /* renamed from: a */
    public final int f2320a;

    /* renamed from: b */
    public final int f2321b;

    /* renamed from: c */
    public final int f2322c;

    /* renamed from: d */
    public final int f2323d;

    public C8808Cx0(int i, int i2, int i3, int i4) {
        this.f2320a = i;
        this.f2321b = i2;
        this.f2322c = i3;
        this.f2323d = i4;
    }

    /* renamed from: a */
    public final long m1425a() {
        return (this.f2320a << 32) | (this.f2321b & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8808Cx0)) {
            return false;
        }
        C8808Cx0 c8808Cx0 = (C8808Cx0) obj;
        return this.f2320a == c8808Cx0.f2320a && this.f2321b == c8808Cx0.f2321b && this.f2322c == c8808Cx0.f2322c && this.f2323d == c8808Cx0.f2323d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2323d) + GD0.m2519a(this.f2322c, GD0.m2519a(this.f2321b, Integer.hashCode(this.f2320a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f2320a);
        sb.append(", ");
        sb.append(this.f2321b);
        sb.append(", ");
        sb.append(this.f2322c);
        sb.append(", ");
        return AbstractC8323vk.m35204o(sb, this.f2323d, ')');
    }
}
