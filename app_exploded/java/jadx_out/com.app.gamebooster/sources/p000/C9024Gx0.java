package p000;

/* renamed from: Gx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9024Gx0 {

    /* renamed from: a */
    public final long f5379a;

    /* renamed from: a */
    public static final boolean m2832a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static String m2833b(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9024Gx0) {
            return this.f5379a == ((C9024Gx0) obj).f5379a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5379a);
    }

    public final String toString() {
        return m2833b(this.f5379a);
    }
}
