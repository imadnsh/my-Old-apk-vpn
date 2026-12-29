package p000;

/* renamed from: Gz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0462Gz {

    /* renamed from: a */
    public static final long f5398a;

    /* renamed from: b */
    public static final long f5399b;

    /* renamed from: c */
    public static final long f5400c;

    /* renamed from: d */
    public static final long f5401d;

    /* renamed from: e */
    public static final /* synthetic */ int f5402e = 0;

    static {
        long j = 3;
        long j2 = j << 32;
        f5398a = (0 & 4294967295L) | j2;
        f5399b = (1 & 4294967295L) | j2;
        f5400c = j2 | (2 & 4294967295L);
        f5401d = (j & 4294967295L) | (4 << 32);
    }

    /* renamed from: a */
    public static final boolean m2841a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static String m2842b(long j) {
        return m2841a(j, f5398a) ? "Rgb" : m2841a(j, f5399b) ? "Xyz" : m2841a(j, f5400c) ? "Lab" : m2841a(j, f5401d) ? "Cmyk" : "Unknown";
    }
}
