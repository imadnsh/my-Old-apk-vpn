package p000;

import java.util.Arrays;

/* renamed from: cE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2002cE {

    /* renamed from: a */
    public int[] f22316a;

    /* renamed from: b */
    public int[] f22317b;

    /* renamed from: c */
    public int f22318c;

    /* renamed from: d */
    public int[] f22319d;

    /* renamed from: e */
    public float[] f22320e;

    /* renamed from: f */
    public int f22321f;

    /* renamed from: g */
    public int[] f22322g;

    /* renamed from: h */
    public String[] f22323h;

    /* renamed from: i */
    public int f22324i;

    /* renamed from: j */
    public int[] f22325j;

    /* renamed from: k */
    public boolean[] f22326k;

    /* renamed from: l */
    public int f22327l;

    /* renamed from: a */
    public final void m11005a(float f, int i) {
        int i2 = this.f22321f;
        int[] iArr = this.f22319d;
        if (i2 >= iArr.length) {
            this.f22319d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f22320e;
            this.f22320e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f22319d;
        int i3 = this.f22321f;
        iArr2[i3] = i;
        float[] fArr2 = this.f22320e;
        this.f22321f = i3 + 1;
        fArr2[i3] = f;
    }

    /* renamed from: b */
    public final void m11006b(int i, int i2) {
        int i3 = this.f22318c;
        int[] iArr = this.f22316a;
        if (i3 >= iArr.length) {
            this.f22316a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f22317b;
            this.f22317b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f22316a;
        int i4 = this.f22318c;
        iArr3[i4] = i;
        int[] iArr4 = this.f22317b;
        this.f22318c = i4 + 1;
        iArr4[i4] = i2;
    }

    /* renamed from: c */
    public final void m11007c(int i, String str) {
        int i2 = this.f22324i;
        int[] iArr = this.f22322g;
        if (i2 >= iArr.length) {
            this.f22322g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f22323h;
            this.f22323h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f22322g;
        int i3 = this.f22324i;
        iArr2[i3] = i;
        String[] strArr2 = this.f22323h;
        this.f22324i = i3 + 1;
        strArr2[i3] = str;
    }

    /* renamed from: d */
    public final void m11008d(int i, boolean z) {
        int i2 = this.f22327l;
        int[] iArr = this.f22325j;
        if (i2 >= iArr.length) {
            this.f22325j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f22326k;
            this.f22326k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f22325j;
        int i3 = this.f22327l;
        iArr2[i3] = i;
        boolean[] zArr2 = this.f22326k;
        this.f22327l = i3 + 1;
        zArr2[i3] = z;
    }
}
