package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M92 {

    /* renamed from: b */
    public static final N92[] f9202b = {new N92(0), new N92(4294967296L), new N92(8589934592L)};

    /* renamed from: c */
    public static final long f9203c = AbstractC14007yB2.m36013Q(Float.NaN, 0);

    /* renamed from: a */
    public final long f9204a;

    public /* synthetic */ M92(long j) {
        this.f9204a = j;
    }

    /* renamed from: a */
    public static final boolean m4647a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static final long m4648b(long j) {
        return f9202b[(int) ((j & 1095216660480L) >>> 32)].f9949a;
    }

    /* renamed from: c */
    public static final float m4649c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: d */
    public static final boolean m4650d(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    /* renamed from: e */
    public static String m4651e(long j) {
        long m4648b = m4648b(j);
        if (N92.m4900a(m4648b, 0L)) {
            return "Unspecified";
        }
        if (N92.m4900a(m4648b, 4294967296L)) {
            return m4649c(j) + ".sp";
        }
        if (!N92.m4900a(m4648b, 8589934592L)) {
            return "Invalid";
        }
        return m4649c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof M92) {
            return this.f9204a == ((M92) obj).f9204a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9204a);
    }

    public final String toString() {
        return m4651e(this.f9204a);
    }
}
