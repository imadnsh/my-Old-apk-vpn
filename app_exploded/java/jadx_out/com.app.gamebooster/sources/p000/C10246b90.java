package p000;

/* renamed from: b90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10246b90 {

    /* renamed from: a */
    public final float f21679a;

    /* renamed from: b */
    public final float f21680b;

    /* renamed from: c */
    public final long f21681c;

    public C10246b90(float f, float f2, long j) {
        this.f21679a = f;
        this.f21680b = f2;
        this.f21681c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10246b90)) {
            return false;
        }
        C10246b90 c10246b90 = (C10246b90) obj;
        return Float.compare(this.f21679a, c10246b90.f21679a) == 0 && Float.compare(this.f21680b, c10246b90.f21680b) == 0 && this.f21681c == c10246b90.f21681c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21681c) + AbstractC8432xM.m35716b(this.f21680b, Float.hashCode(this.f21679a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingInfo(initialVelocity=");
        sb.append(this.f21679a);
        sb.append(", distance=");
        sb.append(this.f21680b);
        sb.append(", duration=");
        return AbstractC8432xM.m35721g(sb, this.f21681c, ')');
    }
}
