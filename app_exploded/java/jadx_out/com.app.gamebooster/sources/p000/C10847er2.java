package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Util;

/* renamed from: er2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10847er2 implements VO1 {

    /* renamed from: a */
    public final C1970bj f44430a;

    /* renamed from: b */
    public final int f44431b;

    /* renamed from: c */
    public final long f44432c;

    /* renamed from: d */
    public final long f44433d;

    /* renamed from: e */
    public final long f44434e;

    public C10847er2(C1970bj c1970bj, int i, long j, long j2) {
        this.f44430a = c1970bj;
        this.f44431b = i;
        this.f44432c = j;
        long j3 = (j2 - j) / c1970bj.f21965d;
        this.f44433d = j3;
        this.f44434e = Util.scaleLargeTimestamp(j3 * i, C1848C.MICROS_PER_SECOND, c1970bj.f21964c);
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        C1970bj c1970bj = this.f44430a;
        int i = this.f44431b;
        long j2 = (c1970bj.f21964c * j) / (i * C1848C.MICROS_PER_SECOND);
        long j3 = this.f44433d - 1;
        long constrainValue = Util.constrainValue(j2, 0L, j3);
        int i2 = c1970bj.f21965d;
        long j4 = this.f44432c;
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(constrainValue * i, C1848C.MICROS_PER_SECOND, c1970bj.f21964c);
        XO1 xo1 = new XO1(scaleLargeTimestamp, (i2 * constrainValue) + j4);
        if (scaleLargeTimestamp >= j || constrainValue == j3) {
            return new UO1(xo1, xo1);
        }
        long j5 = constrainValue + 1;
        return new UO1(xo1, new XO1(Util.scaleLargeTimestamp(j5 * i, C1848C.MICROS_PER_SECOND, c1970bj.f21964c), (i2 * j5) + j4));
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f44434e;
    }
}
