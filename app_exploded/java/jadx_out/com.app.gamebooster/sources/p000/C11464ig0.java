package p000;

/* renamed from: ig0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11464ig0 {

    /* renamed from: a */
    public final int f47243a;

    /* renamed from: b */
    public float f47244b;

    /* renamed from: c */
    public float f47245c;

    /* renamed from: d */
    public float f47246d;

    /* renamed from: e */
    public float f47247e;

    public C11464ig0(float f, float f2, float f3, float f4, int i) {
        this.f47243a = i;
        this.f47244b = f;
        this.f47245c = f2;
        this.f47246d = f3;
        this.f47247e = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11464ig0)) {
            return false;
        }
        C11464ig0 c11464ig0 = (C11464ig0) obj;
        return this.f47243a == c11464ig0.f47243a && Float.compare(this.f47244b, c11464ig0.f47244b) == 0 && Float.compare(this.f47245c, c11464ig0.f47245c) == 0 && Float.compare(this.f47246d, c11464ig0.f47246d) == 0 && Float.compare(this.f47247e, c11464ig0.f47247e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f47247e) + AbstractC8432xM.m35716b(this.f47246d, AbstractC8432xM.m35716b(this.f47245c, AbstractC8432xM.m35716b(this.f47244b, Integer.hashCode(this.f47243a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PointerData(pointerId=" + this.f47243a + ", x=" + this.f47244b + ", y=" + this.f47245c + ", absoluteX=" + this.f47246d + ", absoluteY=" + this.f47247e + ")";
    }
}
