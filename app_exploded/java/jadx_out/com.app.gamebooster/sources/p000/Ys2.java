package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ys2 {

    /* renamed from: a */
    public final int f18879a;

    /* renamed from: b */
    public final int f18880b;

    /* renamed from: c */
    public final int f18881c;

    public Ys2(int i, int i2, int i3) {
        this.f18879a = i;
        this.f18880b = i2;
        this.f18881c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ys2)) {
            return false;
        }
        Ys2 ys2 = (Ys2) obj;
        return this.f18879a == ys2.f18879a && this.f18880b == ys2.f18880b && this.f18881c == ys2.f18881c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18881c) + GD0.m2519a(this.f18880b, Integer.hashCode(this.f18879a) * 31, 31);
    }

    public final String toString() {
        return AbstractC0804Lz.m4590g(this.f18881c, ")", GD0.m2533o(this.f18879a, "WifiInfo(level=", this.f18880b, ", rssi=", ", percent="));
    }
}
