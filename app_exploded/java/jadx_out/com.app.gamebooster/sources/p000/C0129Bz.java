package p000;

/* renamed from: Bz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0129Bz {

    /* renamed from: a */
    public final int f1459a;

    /* renamed from: b */
    public final int f1460b;

    /* renamed from: c */
    public final int f1461c;

    /* renamed from: d */
    public final int f1462d;

    public C0129Bz(int i, int i2, int i3, int i4) {
        this.f1459a = i;
        this.f1460b = i2;
        this.f1461c = i3;
        this.f1462d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0129Bz)) {
            return false;
        }
        C0129Bz c0129Bz = (C0129Bz) obj;
        return this.f1459a == c0129Bz.f1459a && this.f1460b == c0129Bz.f1460b && this.f1461c == c0129Bz.f1461c && this.f1462d == c0129Bz.f1462d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1462d) + GD0.m2519a(this.f1461c, GD0.m2519a(this.f1460b, Integer.hashCode(this.f1459a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f1459a, "ColorEdges(left=", this.f1460b, ", top=", ", right=");
        m2533o.append(this.f1461c);
        m2533o.append(", bottom=");
        m2533o.append(this.f1462d);
        m2533o.append(")");
        return m2533o.toString();
    }
}
