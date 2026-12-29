package p000;

import androidx.media3.common.Timeline;
import java.util.Arrays;

/* renamed from: N7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0877N7 {

    /* renamed from: a */
    public final long f9911a;

    /* renamed from: b */
    public final Timeline f9912b;

    /* renamed from: c */
    public final int f9913c;

    /* renamed from: d */
    public final C12912rY0 f9914d;

    /* renamed from: e */
    public final long f9915e;

    /* renamed from: f */
    public final Timeline f9916f;

    /* renamed from: g */
    public final int f9917g;

    /* renamed from: h */
    public final C12912rY0 f9918h;

    /* renamed from: i */
    public final long f9919i;

    /* renamed from: j */
    public final long f9920j;

    public C0877N7(long j, Timeline timeline, int i, C12912rY0 c12912rY0, long j2, Timeline timeline2, int i2, C12912rY0 c12912rY02, long j3, long j4) {
        this.f9911a = j;
        this.f9912b = timeline;
        this.f9913c = i;
        this.f9914d = c12912rY0;
        this.f9915e = j2;
        this.f9916f = timeline2;
        this.f9917g = i2;
        this.f9918h = c12912rY02;
        this.f9919i = j3;
        this.f9920j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0877N7.class == obj.getClass()) {
            C0877N7 c0877n7 = (C0877N7) obj;
            if (this.f9911a == c0877n7.f9911a && this.f9913c == c0877n7.f9913c && this.f9915e == c0877n7.f9915e && this.f9917g == c0877n7.f9917g && this.f9919i == c0877n7.f9919i && this.f9920j == c0877n7.f9920j && AbstractC0492HP.m3139w(this.f9912b, c0877n7.f9912b) && AbstractC0492HP.m3139w(this.f9914d, c0877n7.f9914d) && AbstractC0492HP.m3139w(this.f9916f, c0877n7.f9916f) && AbstractC0492HP.m3139w(this.f9918h, c0877n7.f9918h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f9911a), this.f9912b, Integer.valueOf(this.f9913c), this.f9914d, Long.valueOf(this.f9915e), this.f9916f, Integer.valueOf(this.f9917g), this.f9918h, Long.valueOf(this.f9919i), Long.valueOf(this.f9920j)});
    }
}
