package p000;

/* renamed from: cy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10541cy1 {

    /* renamed from: a */
    public static final AbstractC0740L1 f42956a;

    static {
        Integer num = AbstractC8920Ez0.f3889a;
        f42956a = (num == null || num.intValue() >= 34) ? new C9871Wo1() : new N50();
    }

    /* renamed from: a */
    public abstract int mo4226a(int i);

    /* renamed from: b */
    public abstract int mo4227b();

    /* renamed from: c */
    public abstract int mo4228c(int i);

    /* renamed from: d */
    public abstract long mo4229d();

    /* renamed from: e */
    public long mo8015e(long j) {
        return mo8016f(0L, j);
    }

    /* renamed from: f */
    public long mo8016f(long j, long j2) {
        long mo4229d;
        long j3;
        long j4;
        int mo4227b;
        if (j2 <= j) {
            throw new IllegalArgumentException(("Random range is empty: [" + Long.valueOf(j) + ", " + Long.valueOf(j2) + ").").toString());
        }
        long j5 = j2 - j;
        if (j5 > 0) {
            if (((-j5) & j5) == j5) {
                int i = (int) j5;
                int i2 = (int) (j5 >>> 32);
                if (i != 0) {
                    mo4227b = mo4226a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    mo4227b = mo4227b();
                } else {
                    j4 = (mo4226a(31 - Integer.numberOfLeadingZeros(i2)) << 32) + (mo4227b() & 4294967295L);
                }
                j4 = mo4227b & 4294967295L;
            } else {
                do {
                    mo4229d = mo4229d() >>> 1;
                    j3 = mo4229d % j5;
                } while ((j5 - 1) + (mo4229d - j3) < 0);
                j4 = j3;
            }
            return j + j4;
        }
        while (true) {
            long mo4229d2 = mo4229d();
            if (j <= mo4229d2 && mo4229d2 < j2) {
                return mo4229d2;
            }
        }
    }
}
