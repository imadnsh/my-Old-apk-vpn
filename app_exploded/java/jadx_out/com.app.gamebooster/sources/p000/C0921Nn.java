package p000;

import androidx.media3.common.util.Util;

/* renamed from: Nn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0921Nn {

    /* renamed from: a */
    public final long f10424a;

    /* renamed from: b */
    public final long f10425b;

    /* renamed from: c */
    public final long f10426c;

    /* renamed from: d */
    public long f10427d = 0;

    /* renamed from: e */
    public long f10428e;

    /* renamed from: f */
    public long f10429f;

    /* renamed from: g */
    public long f10430g;

    /* renamed from: h */
    public long f10431h;

    public C0921Nn(long j, long j2, long j3, long j4, long j5, long j6) {
        this.f10424a = j;
        this.f10425b = j2;
        this.f10428e = j3;
        this.f10429f = j4;
        this.f10430g = j5;
        this.f10426c = j6;
        this.f10431h = m5031a(j2, 0L, j3, j4, j5, j6);
    }

    /* renamed from: a */
    public static long m5031a(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
        return Util.constrainValue(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }
}
