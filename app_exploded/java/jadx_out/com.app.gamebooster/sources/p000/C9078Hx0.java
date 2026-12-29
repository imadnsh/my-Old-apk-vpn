package p000;

import java.util.Arrays;

/* renamed from: Hx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9078Hx0 {

    /* renamed from: a */
    public int[] f6109a;

    /* renamed from: b */
    public int f6110b;

    public C9078Hx0() {
        this.f6109a = new int[10];
    }

    /* renamed from: a */
    public int m3382a(int i) {
        int i2 = this.f6110b - 1;
        return i2 >= 0 ? this.f6109a[i2] : i;
    }

    /* renamed from: b */
    public int m3383b() {
        int[] iArr = this.f6109a;
        int i = this.f6110b - 1;
        this.f6110b = i;
        return iArr[i];
    }

    /* renamed from: c */
    public void m3384c(int i) {
        int[] iArr = this.f6109a;
        if (this.f6110b >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC10379bz0.m10864p(iArr, "copyOf(...)");
            this.f6109a = iArr;
        }
        int i2 = this.f6110b;
        this.f6110b = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: d */
    public void m3385d(int i, int i2, int i3) {
        int i4 = this.f6110b;
        int[] iArr = this.f6109a;
        int i5 = i4 + 3;
        if (i5 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC10379bz0.m10864p(iArr, "copyOf(...)");
            this.f6109a = iArr;
        }
        iArr[i4] = i + i3;
        iArr[i4 + 1] = i2 + i3;
        iArr[i4 + 2] = i3;
        this.f6110b = i5;
    }

    /* renamed from: e */
    public void m3386e(int i, int i2, int i3, int i4) {
        int i5 = this.f6110b;
        int[] iArr = this.f6109a;
        int i6 = i5 + 4;
        if (i6 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC10379bz0.m10864p(iArr, "copyOf(...)");
            this.f6109a = iArr;
        }
        iArr[i5] = i;
        iArr[i5 + 1] = i2;
        iArr[i5 + 2] = i3;
        iArr[i5 + 3] = i4;
        this.f6110b = i6;
    }

    /* renamed from: f */
    public void m3387f(int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = this.f6109a;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    m3388g(i3, i4);
                }
            }
            m3388g(i3 + 3, i2);
            m3387f(i, i3);
            m3387f(i3 + 6, i2);
        }
    }

    /* renamed from: g */
    public void m3388g(int i, int i2) {
        int[] iArr = this.f6109a;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public C9078Hx0(int i) {
        this.f6109a = new int[i];
    }
}
