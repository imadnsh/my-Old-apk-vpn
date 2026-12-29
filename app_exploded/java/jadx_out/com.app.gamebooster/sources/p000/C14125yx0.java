package p000;

/* renamed from: yx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14125yx0 {

    /* renamed from: a */
    public final long f61522a;

    public /* synthetic */ C14125yx0(long j) {
        this.f61522a = j;
    }

    /* renamed from: a */
    public static final boolean m36232a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static final long m36233b(long j, long j2) {
        return ((((int) (j >> 32)) - ((int) (j2 >> 32))) << 32) | ((((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) & 4294967295L);
    }

    /* renamed from: c */
    public static final long m36234c(long j, long j2) {
        return ((((int) (j >> 32)) + ((int) (j2 >> 32))) << 32) | ((((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))) & 4294967295L);
    }

    /* renamed from: d */
    public static String m36235d(long j) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return AbstractC8323vk.m35204o(sb, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C14125yx0) {
            return this.f61522a == ((C14125yx0) obj).f61522a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f61522a);
    }

    public final String toString() {
        return m36235d(this.f61522a);
    }
}
