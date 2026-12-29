package p000;

import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tl2 implements ZO1 {

    /* renamed from: a */
    public final long[] f14979a;

    /* renamed from: b */
    public final long[] f14980b;

    /* renamed from: c */
    public final long f14981c;

    /* renamed from: d */
    public final long f14982d;

    /* renamed from: e */
    public final int f14983e;

    public Tl2(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.f14979a = jArr;
        this.f14980b = jArr2;
        this.f14981c = j;
        this.f14982d = j2;
        this.f14983e = i;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        long[] jArr = this.f14979a;
        int binarySearchFloor = Util.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[binarySearchFloor];
        long[] jArr2 = this.f14980b;
        XO1 xo1 = new XO1(j2, jArr2[binarySearchFloor]);
        if (j2 >= j || binarySearchFloor == jArr.length - 1) {
            return new UO1(xo1, xo1);
        }
        int i = binarySearchFloor + 1;
        return new UO1(xo1, new XO1(jArr[i], jArr2[i]));
    }

    @Override // p000.ZO1
    /* renamed from: f */
    public final long mo2059f() {
        return this.f14982d;
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.ZO1
    /* renamed from: h */
    public final long mo2060h(long j) {
        return this.f14979a[Util.binarySearchFloor(this.f14980b, j, true, true)];
    }

    @Override // p000.ZO1
    /* renamed from: j */
    public final int mo2061j() {
        return this.f14983e;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f14981c;
    }
}
