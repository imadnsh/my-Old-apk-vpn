package p000;

/* renamed from: mZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7683mZ {

    /* renamed from: e */
    public static final long[] f52559e = new long[0];

    /* renamed from: a */
    public final AQ1 f52560a;

    /* renamed from: b */
    public final C0443Gg f52561b;

    /* renamed from: c */
    public long f52562c;

    /* renamed from: d */
    public final long[] f52563d;

    public C7683mZ(AQ1 aq1, C0443Gg c0443Gg) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        this.f52560a = aq1;
        this.f52561b = c0443Gg;
        int mo109e = aq1.mo109e();
        if (mo109e <= 64) {
            this.f52562c = mo109e != 64 ? (-1) << mo109e : 0L;
            this.f52563d = f52559e;
            return;
        }
        this.f52562c = 0L;
        int i = (mo109e - 1) >>> 6;
        long[] jArr = new long[i];
        if ((mo109e & 63) != 0) {
            jArr[i - 1] = (-1) << mo109e;
        }
        this.f52563d = jArr;
    }
}
