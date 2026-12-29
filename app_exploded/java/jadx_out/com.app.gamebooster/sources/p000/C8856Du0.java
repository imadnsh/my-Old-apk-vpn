package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: Du0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8856Du0 implements VO1 {

    /* renamed from: a */
    public final long[] f2985a;

    /* renamed from: b */
    public final long[] f2986b;

    /* renamed from: c */
    public final long f2987c;

    /* renamed from: d */
    public final boolean f2988d;

    public C8856Du0(long[] jArr, long[] jArr2, long j) {
        Assertions.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f2988d = z;
        if (!z || jArr2[0] <= 0) {
            this.f2985a = jArr;
            this.f2986b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f2985a = jArr3;
            long[] jArr4 = new long[i];
            this.f2986b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f2987c = j;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        if (!this.f2988d) {
            XO1 xo1 = XO1.f17638c;
            return new UO1(xo1, xo1);
        }
        long[] jArr = this.f2986b;
        int binarySearchFloor = Util.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[binarySearchFloor];
        long[] jArr2 = this.f2985a;
        XO1 xo12 = new XO1(j2, jArr2[binarySearchFloor]);
        if (j2 == j || binarySearchFloor == jArr.length - 1) {
            return new UO1(xo12, xo12);
        }
        int i = binarySearchFloor + 1;
        return new UO1(xo12, new XO1(jArr[i], jArr2[i]));
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return this.f2988d;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f2987c;
    }
}
