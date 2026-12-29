package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Gd2 {

    /* renamed from: b */
    public static final long f5153b = AbstractC13426uh0.m34964e(0.5f, 0.5f);

    /* renamed from: c */
    public static final /* synthetic */ int f5154c = 0;

    /* renamed from: a */
    public final long f5155a;

    /* renamed from: a */
    public static final boolean m2741a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static final float m2742b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: c */
    public static final float m2743c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: d */
    public static String m2744d(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Gd2) {
            return this.f5155a == ((Gd2) obj).f5155a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5155a);
    }

    public final String toString() {
        return m2744d(this.f5155a);
    }
}
