package p000;

/* renamed from: UY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1363UY {

    /* renamed from: a */
    public final float f15550a;

    /* renamed from: b */
    public final float f15551b;

    /* renamed from: c */
    public final float f15552c;

    /* renamed from: d */
    public final float f15553d;

    public C1363UY(float f, float f2, float f3, float f4) {
        this.f15550a = f;
        this.f15551b = f2;
        this.f15552c = f3;
        this.f15553d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1363UY)) {
            return false;
        }
        C1363UY c1363uy = (C1363UY) obj;
        return Float.compare(this.f15550a, c1363uy.f15550a) == 0 && Float.compare(this.f15551b, c1363uy.f15551b) == 0 && Float.compare(this.f15552c, c1363uy.f15552c) == 0 && Float.compare(this.f15553d, c1363uy.f15553d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f15553d) + AbstractC8432xM.m35716b(this.f15552c, AbstractC8432xM.m35716b(this.f15551b, Float.hashCode(this.f15550a) * 31, 31), 31);
    }

    public final String toString() {
        return "EdgeInsets(top=" + this.f15550a + ", right=" + this.f15551b + ", bottom=" + this.f15552c + ", left=" + this.f15553d + ")";
    }
}
