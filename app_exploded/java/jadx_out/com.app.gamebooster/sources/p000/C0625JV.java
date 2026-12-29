package p000;

/* renamed from: JV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0625JV {

    /* renamed from: a */
    public final long f7193a;

    /* renamed from: a */
    public static final float m3801a(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: b */
    public static final float m3802b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: c */
    public static String m3803c(long j) {
        if (j == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) C0432GV.m2637c(m3802b(j))) + " x " + ((Object) C0432GV.m2637c(m3801a(j)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0625JV) {
            return this.f7193a == ((C0625JV) obj).f7193a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7193a);
    }

    public final String toString() {
        return m3803c(this.f7193a);
    }
}
