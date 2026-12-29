package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: gl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6649gl implements VO1 {

    /* renamed from: a */
    public final /* synthetic */ int f45802a;

    /* renamed from: b */
    public final long f45803b;

    /* renamed from: c */
    public final Object f45804c;

    public /* synthetic */ C6649gl(Object obj, long j, int i) {
        this.f45802a = i;
        this.f45804c = obj;
        this.f45803b = j;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        switch (this.f45802a) {
            case 0:
                C6714hl c6714hl = (C6714hl) this.f45804c;
                UO1 m931b = c6714hl.f46567i[0].m931b(j);
                int i = 1;
                while (true) {
                    C0126Bw[] c0126BwArr = c6714hl.f46567i;
                    if (i >= c0126BwArr.length) {
                        return m931b;
                    }
                    UO1 m931b2 = c0126BwArr[i].m931b(j);
                    if (m931b2.f15387a.f17640b < m931b.f15387a.f17640b) {
                        m931b = m931b2;
                    }
                    i++;
                }
            case 1:
                H80 h80 = (H80) this.f45804c;
                Assertions.checkStateNotNull(h80.f5497k);
                C9568Qz0 c9568Qz0 = h80.f5497k;
                long[] jArr = (long[]) c9568Qz0.f12837a;
                long[] jArr2 = (long[]) c9568Qz0.f12838b;
                int binarySearchFloor = Util.binarySearchFloor(jArr, Util.constrainValue((h80.f5491e * j) / C1848C.MICROS_PER_SECOND, 0L, h80.f5496j - 1), true, false);
                long j2 = binarySearchFloor == -1 ? 0L : jArr[binarySearchFloor];
                long j3 = binarySearchFloor != -1 ? jArr2[binarySearchFloor] : 0L;
                long j4 = j2 * C1848C.MICROS_PER_SECOND;
                int i2 = h80.f5491e;
                long j5 = j4 / i2;
                long j6 = this.f45803b;
                XO1 xo1 = new XO1(j5, j3 + j6);
                if (j5 == j || binarySearchFloor == jArr.length - 1) {
                    return new UO1(xo1, xo1);
                }
                int i3 = binarySearchFloor + 1;
                return new UO1(xo1, new XO1((jArr[i3] * C1848C.MICROS_PER_SECOND) / i2, j6 + jArr2[i3]));
            default:
                return (UO1) this.f45804c;
        }
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        switch (this.f45802a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        switch (this.f45802a) {
            case 0:
                return this.f45803b;
            case 1:
                return ((H80) this.f45804c).m2981b();
            default:
                return this.f45803b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6649gl(long j) {
        this(j, 0L);
        this.f45802a = 2;
    }

    public C6649gl(long j, long j2) {
        this.f45802a = 2;
        this.f45803b = j;
        XO1 xo1 = j2 == 0 ? XO1.f17638c : new XO1(0L, j2);
        this.f45804c = new UO1(xo1, xo1);
    }
}
