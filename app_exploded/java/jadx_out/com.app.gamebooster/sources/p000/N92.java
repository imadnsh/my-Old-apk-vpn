package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class N92 {

    /* renamed from: a */
    public final long f9949a;

    /* renamed from: a */
    public static final boolean m4900a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static String m4901b(long j) {
        return m4900a(j, 0L) ? "Unspecified" : m4900a(j, 4294967296L) ? "Sp" : m4900a(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof N92) {
            return this.f9949a == ((N92) obj).f9949a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9949a);
    }

    public final String toString() {
        return m4901b(this.f9949a);
    }
}
