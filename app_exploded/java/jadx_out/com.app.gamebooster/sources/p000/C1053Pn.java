package p000;

import androidx.media3.common.C1848C;

/* renamed from: Pn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1053Pn {

    /* renamed from: d */
    public static final C1053Pn f11882d = new C1053Pn(-3, C1848C.TIME_UNSET, -1);

    /* renamed from: e */
    public static C1053Pn f11883e;

    /* renamed from: a */
    public long f11884a;

    /* renamed from: b */
    public long f11885b;

    /* renamed from: c */
    public int f11886c;

    public C1053Pn(int i, long j, long j2) {
        this.f11886c = i;
        this.f11884a = j;
        this.f11885b = j2;
    }

    /* renamed from: a */
    public void m5694a(double d, double d2, long j) {
        double d3 = (0.01720197f * ((j - 946728000000L) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d3) * 0.03341960161924362d) + d3 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d3) * 0.0053d) + Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d2) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d4 = 0.01745329238474369d * d;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d4))) / (Math.cos(asin) * Math.cos(d4));
        if (sin3 >= 1.0d) {
            this.f11886c = 1;
            this.f11884a = -1L;
            this.f11885b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.f11886c = 0;
                this.f11884a = -1L;
                this.f11885b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.f11884a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f11885b = round;
            if (round >= j || this.f11884a <= j) {
                this.f11886c = 1;
            } else {
                this.f11886c = 0;
            }
        }
    }
}
