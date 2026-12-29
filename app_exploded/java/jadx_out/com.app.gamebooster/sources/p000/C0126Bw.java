package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: Bw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0126Bw {

    /* renamed from: a */
    public final Yc2 f1422a;

    /* renamed from: b */
    public final int f1423b;

    /* renamed from: c */
    public final int f1424c;

    /* renamed from: d */
    public final long f1425d;

    /* renamed from: e */
    public final int f1426e;

    /* renamed from: f */
    public int f1427f;

    /* renamed from: g */
    public int f1428g;

    /* renamed from: h */
    public int f1429h;

    /* renamed from: i */
    public int f1430i;

    /* renamed from: j */
    public int f1431j;

    /* renamed from: k */
    public long[] f1432k;

    /* renamed from: l */
    public int[] f1433l;

    public C0126Bw(int i, int i2, long j, int i3, Yc2 yc2) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        Assertions.checkArgument(z);
        this.f1425d = j;
        this.f1426e = i3;
        this.f1422a = yc2;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.f1423b = (i2 == 2 ? 1667497984 : 1651965952) | i4;
        this.f1424c = i2 == 2 ? i4 | 1650720768 : -1;
        this.f1432k = new long[512];
        this.f1433l = new int[512];
    }

    /* renamed from: a */
    public final XO1 m930a(int i) {
        return new XO1(((this.f1425d * 1) / this.f1426e) * this.f1433l[i], this.f1432k[i]);
    }

    /* renamed from: b */
    public final UO1 m931b(long j) {
        int i = (int) (j / ((this.f1425d * 1) / this.f1426e));
        int binarySearchFloor = Util.binarySearchFloor(this.f1433l, i, true, true);
        if (this.f1433l[binarySearchFloor] == i) {
            XO1 m930a = m930a(binarySearchFloor);
            return new UO1(m930a, m930a);
        }
        XO1 m930a2 = m930a(binarySearchFloor);
        int i2 = binarySearchFloor + 1;
        return i2 < this.f1432k.length ? new UO1(m930a2, m930a(i2)) : new UO1(m930a2, m930a2);
    }
}
