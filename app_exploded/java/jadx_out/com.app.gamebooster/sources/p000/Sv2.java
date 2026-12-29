package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Sv2 implements ZO1 {

    /* renamed from: a */
    public final long f14235a;

    /* renamed from: b */
    public final int f14236b;

    /* renamed from: c */
    public final long f14237c;

    /* renamed from: d */
    public final int f14238d;

    /* renamed from: e */
    public final long f14239e;

    /* renamed from: f */
    public final long f14240f;

    /* renamed from: g */
    public final long[] f14241g;

    public Sv2(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.f14235a = j;
        this.f14236b = i;
        this.f14237c = j2;
        this.f14238d = i2;
        this.f14239e = j3;
        this.f14241g = jArr;
        this.f14240f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        double d;
        double d2;
        boolean mo384g = mo384g();
        int i = this.f14236b;
        long j2 = this.f14235a;
        if (!mo384g) {
            XO1 xo1 = new XO1(0L, j2 + i);
            return new UO1(xo1, xo1);
        }
        long constrainValue = Util.constrainValue(j, 0L, this.f14237c);
        double d3 = (constrainValue * 100.0d) / this.f14237c;
        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            d4 = 256.0d;
        } else {
            int i2 = (int) d3;
            long[] jArr = (long[]) Assertions.checkStateNotNull(this.f14241g);
            double d5 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d4 = ((d2 - d5) * (d3 - i2)) + d5;
        }
        long j3 = this.f14239e;
        XO1 xo12 = new XO1(constrainValue, j2 + Util.constrainValue(Math.round((d4 / d) * j3), i, j3 - 1));
        return new UO1(xo12, xo12);
    }

    @Override // p000.ZO1
    /* renamed from: f */
    public final long mo2059f() {
        return this.f14240f;
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return this.f14241g != null;
    }

    @Override // p000.ZO1
    /* renamed from: h */
    public final long mo2060h(long j) {
        long j2 = j - this.f14235a;
        if (!mo384g() || j2 <= this.f14236b) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.f14241g);
        double d = (j2 * 256.0d) / this.f14239e;
        int binarySearchFloor = Util.binarySearchFloor(jArr, (long) d, true, true);
        long j3 = this.f14237c;
        long j4 = (binarySearchFloor * j3) / 100;
        long j5 = jArr[binarySearchFloor];
        int i = binarySearchFloor + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (binarySearchFloor == 99 ? 256L : jArr[i]) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // p000.ZO1
    /* renamed from: j */
    public final int mo2061j() {
        return this.f14238d;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f14237c;
    }
}
