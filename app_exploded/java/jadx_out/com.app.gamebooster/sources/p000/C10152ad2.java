package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: ad2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10152ad2 {

    /* renamed from: a */
    public final Pc2 f20188a;

    /* renamed from: b */
    public final int f20189b;

    /* renamed from: c */
    public final long[] f20190c;

    /* renamed from: d */
    public final int[] f20191d;

    /* renamed from: e */
    public final int f20192e;

    /* renamed from: f */
    public final long[] f20193f;

    /* renamed from: g */
    public final int[] f20194g;

    /* renamed from: h */
    public final long f20195h;

    public C10152ad2(Pc2 pc2, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        Assertions.checkArgument(iArr.length == jArr2.length);
        Assertions.checkArgument(jArr.length == jArr2.length);
        Assertions.checkArgument(iArr2.length == jArr2.length);
        this.f20188a = pc2;
        this.f20190c = jArr;
        this.f20191d = iArr;
        this.f20192e = i;
        this.f20193f = jArr2;
        this.f20194g = iArr2;
        this.f20195h = j;
        this.f20189b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | C1848C.BUFFER_FLAG_LAST_SAMPLE;
        }
    }

    /* renamed from: a */
    public final int m9304a(long j) {
        long[] jArr = this.f20193f;
        for (int binarySearchCeil = Util.binarySearchCeil(jArr, j, true, false); binarySearchCeil < jArr.length; binarySearchCeil++) {
            if ((this.f20194g[binarySearchCeil] & 1) != 0) {
                return binarySearchCeil;
            }
        }
        return -1;
    }
}
