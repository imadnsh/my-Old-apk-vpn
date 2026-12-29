package p000;

import java.util.Arrays;

/* renamed from: gi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11144gi0 {

    /* renamed from: a */
    public final float[] f45773a;

    /* renamed from: b */
    public final int[] f45774b;

    public C11144gi0(float[] fArr, int[] iArr) {
        this.f45773a = fArr;
        this.f45774b = iArr;
    }

    /* renamed from: a */
    public final void m29812a(C11144gi0 c11144gi0) {
        int i = 0;
        while (true) {
            int[] iArr = c11144gi0.f45774b;
            if (i >= iArr.length) {
                return;
            }
            this.f45773a[i] = c11144gi0.f45773a[i];
            this.f45774b[i] = iArr[i];
            i++;
        }
    }

    /* renamed from: b */
    public final C11144gi0 m29813b(float[] fArr) {
        int m33613G;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.f45773a;
            int binarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.f45774b;
            if (binarySearch >= 0) {
                m33613G = iArr2[binarySearch];
            } else {
                int i2 = -(binarySearch + 1);
                if (i2 == 0) {
                    m33613G = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    m33613G = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    m33613G = AbstractC12776qh2.m33613G((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                }
            }
            iArr[i] = m33613G;
        }
        return new C11144gi0(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11144gi0.class == obj.getClass()) {
            C11144gi0 c11144gi0 = (C11144gi0) obj;
            if (Arrays.equals(this.f45773a, c11144gi0.f45773a) && Arrays.equals(this.f45774b, c11144gi0.f45774b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f45774b) + (Arrays.hashCode(this.f45773a) * 31);
    }
}
