package p000;

/* renamed from: xb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13897xb0 {

    /* renamed from: a */
    public final int f60455a;

    /* renamed from: b */
    public final double f60456b;

    /* renamed from: c */
    public final double f60457c;

    /* renamed from: d */
    public final double f60458d;

    /* renamed from: e */
    public final double f60459e;

    /* renamed from: f */
    public final int f60460f;

    /* renamed from: g */
    public final int f60461g;

    public C13897xb0(int i, double d, double d2, double d3, double d4, int i2, int i3) {
        this.f60455a = i;
        this.f60456b = d;
        this.f60457c = d2;
        this.f60458d = d3;
        this.f60459e = d4;
        this.f60460f = i2;
        this.f60461g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13897xb0)) {
            return false;
        }
        C13897xb0 c13897xb0 = (C13897xb0) obj;
        return this.f60455a == c13897xb0.f60455a && Double.compare(this.f60456b, c13897xb0.f60456b) == 0 && Double.compare(this.f60457c, c13897xb0.f60457c) == 0 && Double.compare(this.f60458d, c13897xb0.f60458d) == 0 && Double.compare(this.f60459e, c13897xb0.f60459e) == 0 && this.f60460f == c13897xb0.f60460f && this.f60461g == c13897xb0.f60461g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60461g) + GD0.m2519a(this.f60460f, AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(Integer.hashCode(this.f60455a) * 31, 31, this.f60456b), 31, this.f60457c), 31, this.f60458d), 31, this.f60459e), 31);
    }

    public final String toString() {
        return "FocusedInputSelectionChangedEventData(target=" + this.f60455a + ", startX=" + this.f60456b + ", startY=" + this.f60457c + ", endX=" + this.f60458d + ", endY=" + this.f60459e + ", start=" + this.f60460f + ", end=" + this.f60461g + ")";
    }
}
