package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Gs2 {

    /* renamed from: a */
    public final float f5331a;

    /* renamed from: b */
    public final float f5332b;

    public Gs2(float f, float f2) {
        this.f5331a = f;
        this.f5332b = f2;
    }

    /* renamed from: a */
    public final float[] m2804a() {
        float f = this.f5331a;
        float f2 = this.f5332b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gs2)) {
            return false;
        }
        Gs2 gs2 = (Gs2) obj;
        return Float.compare(this.f5331a, gs2.f5331a) == 0 && Float.compare(this.f5332b, gs2.f5332b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5332b) + (Float.hashCode(this.f5331a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f5331a);
        sb.append(", y=");
        return AbstractC0804Lz.m4596m(sb, this.f5332b, ')');
    }
}
