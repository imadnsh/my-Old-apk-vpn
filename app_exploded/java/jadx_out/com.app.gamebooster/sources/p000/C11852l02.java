package p000;

import android.util.StateSet;

/* renamed from: l02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11852l02 {

    /* renamed from: a */
    public int f51311a;

    /* renamed from: b */
    public DS1 f51312b;

    /* renamed from: c */
    public int[][] f51313c;

    /* renamed from: d */
    public DS1[] f51314d;

    /* renamed from: e */
    public C11689k02 f51315e;

    /* renamed from: f */
    public C11689k02 f51316f;

    /* renamed from: g */
    public C11689k02 f51317g;

    /* renamed from: h */
    public C11689k02 f51318h;

    public C11852l02(DS1 ds1) {
        m32121b();
        m32120a(StateSet.WILD_CARD, ds1);
    }

    /* renamed from: a */
    public final void m32120a(int[] iArr, DS1 ds1) {
        int i = this.f51311a;
        if (i == 0 || iArr.length == 0) {
            this.f51312b = ds1;
        }
        int[][] iArr2 = this.f51313c;
        if (i >= iArr2.length) {
            int i2 = i + 10;
            int[][] iArr3 = new int[i2][];
            System.arraycopy(iArr2, 0, iArr3, 0, i);
            this.f51313c = iArr3;
            DS1[] ds1Arr = new DS1[i2];
            System.arraycopy(this.f51314d, 0, ds1Arr, 0, i);
            this.f51314d = ds1Arr;
        }
        int[][] iArr4 = this.f51313c;
        int i3 = this.f51311a;
        iArr4[i3] = iArr;
        this.f51314d[i3] = ds1;
        this.f51311a = i3 + 1;
    }

    /* renamed from: b */
    public final void m32121b() {
        this.f51312b = new DS1();
        this.f51313c = new int[10][];
        this.f51314d = new DS1[10];
    }
}
