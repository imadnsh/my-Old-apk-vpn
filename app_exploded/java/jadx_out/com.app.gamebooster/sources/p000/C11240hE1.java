package p000;

/* renamed from: hE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11240hE1 {

    /* renamed from: a */
    public final float f46186a;

    /* renamed from: b */
    public final float f46187b;

    /* renamed from: c */
    public final float f46188c;

    /* renamed from: d */
    public final float f46189d;

    public C11240hE1(float f, float f2, float f3, float f4) {
        this.f46186a = f;
        this.f46187b = f2;
        this.f46188c = f3;
        this.f46189d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11240hE1)) {
            return false;
        }
        C11240hE1 c11240hE1 = (C11240hE1) obj;
        return Float.compare(this.f46186a, c11240hE1.f46186a) == 0 && Float.compare(this.f46187b, c11240hE1.f46187b) == 0 && Float.compare(this.f46188c, c11240hE1.f46188c) == 0 && Float.compare(this.f46189d, c11240hE1.f46189d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f46189d) + AbstractC8432xM.m35716b(this.f46188c, AbstractC8432xM.m35716b(this.f46187b, Float.hashCode(this.f46186a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect(x=" + this.f46186a + ", y=" + this.f46187b + ", width=" + this.f46188c + ", height=" + this.f46189d + ")";
    }
}
