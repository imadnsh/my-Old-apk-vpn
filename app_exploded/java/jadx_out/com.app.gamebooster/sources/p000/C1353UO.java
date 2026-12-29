package p000;

import androidx.media3.common.C1848C;

/* renamed from: UO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1353UO implements TP0 {

    /* renamed from: a */
    public final long f15371a;

    /* renamed from: b */
    public final long f15372b;

    /* renamed from: c */
    public long f15373c = C1848C.TIME_UNSET;

    /* renamed from: d */
    public long f15374d = C1848C.TIME_UNSET;

    /* renamed from: f */
    public long f15376f = C1848C.TIME_UNSET;

    /* renamed from: g */
    public long f15377g = C1848C.TIME_UNSET;

    /* renamed from: j */
    public float f15380j = 0.97f;

    /* renamed from: i */
    public float f15379i = 1.03f;

    /* renamed from: k */
    public float f15381k = 1.0f;

    /* renamed from: l */
    public long f15382l = C1848C.TIME_UNSET;

    /* renamed from: e */
    public long f15375e = C1848C.TIME_UNSET;

    /* renamed from: h */
    public long f15378h = C1848C.TIME_UNSET;

    /* renamed from: m */
    public long f15383m = C1848C.TIME_UNSET;

    /* renamed from: n */
    public long f15384n = C1848C.TIME_UNSET;

    public C1353UO(long j, long j2) {
        this.f15371a = j;
        this.f15372b = j2;
    }

    /* renamed from: a */
    public final void m7304a() {
        long j;
        long j2 = this.f15373c;
        if (j2 != C1848C.TIME_UNSET) {
            j = this.f15374d;
            if (j == C1848C.TIME_UNSET) {
                long j3 = this.f15376f;
                if (j3 != C1848C.TIME_UNSET && j2 < j3) {
                    j2 = j3;
                }
                j = this.f15377g;
                if (j == C1848C.TIME_UNSET || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f15375e == j) {
            return;
        }
        this.f15375e = j;
        this.f15378h = j;
        this.f15383m = C1848C.TIME_UNSET;
        this.f15384n = C1848C.TIME_UNSET;
        this.f15382l = C1848C.TIME_UNSET;
    }
}
