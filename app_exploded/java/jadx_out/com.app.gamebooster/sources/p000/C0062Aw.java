package p000;

import androidx.media3.common.util.Util;
import java.util.Arrays;

/* renamed from: Aw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0062Aw implements VO1 {

    /* renamed from: a */
    public final int f690a;

    /* renamed from: b */
    public final int[] f691b;

    /* renamed from: c */
    public final long[] f692c;

    /* renamed from: d */
    public final long[] f693d;

    /* renamed from: e */
    public final long[] f694e;

    /* renamed from: f */
    public final long f695f;

    public C0062Aw(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f691b = iArr;
        this.f692c = jArr;
        this.f693d = jArr2;
        this.f694e = jArr3;
        int length = iArr.length;
        this.f690a = length;
        if (length > 0) {
            this.f695f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f695f = 0L;
        }
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        long[] jArr = this.f694e;
        int binarySearchFloor = Util.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[binarySearchFloor];
        long[] jArr2 = this.f692c;
        XO1 xo1 = new XO1(j2, jArr2[binarySearchFloor]);
        if (j2 >= j || binarySearchFloor == this.f690a - 1) {
            return new UO1(xo1, xo1);
        }
        int i = binarySearchFloor + 1;
        return new UO1(xo1, new XO1(jArr[i], jArr2[i]));
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f695f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f690a + ", sizes=" + Arrays.toString(this.f691b) + ", offsets=" + Arrays.toString(this.f692c) + ", timeUs=" + Arrays.toString(this.f694e) + ", durationsUs=" + Arrays.toString(this.f693d) + ")";
    }
}
