package p000;

/* renamed from: tn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8195tn {

    /* renamed from: a */
    public final int f57997a;

    /* renamed from: b */
    public final int f57998b;

    /* renamed from: c */
    public final float f57999c;

    public C8195tn(int i, int i2, float f) {
        this.f57997a = i;
        this.f57998b = i2;
        this.f57999c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8195tn)) {
            return false;
        }
        C8195tn c8195tn = (C8195tn) obj;
        return this.f57997a == c8195tn.f57997a && this.f57998b == c8195tn.f57998b && Float.compare(this.f57999c, c8195tn.f57999c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f57999c) + GD0.m2519a(this.f57998b, Integer.hashCode(this.f57997a) * 31, 31);
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f57997a, "BatteryInfo(level=", this.f57998b, ", scale=", ", temperature=");
        m2533o.append(this.f57999c);
        m2533o.append(")");
        return m2533o.toString();
    }
}
