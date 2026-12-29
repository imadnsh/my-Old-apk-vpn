package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* renamed from: Dh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0244Dh {

    /* renamed from: a */
    public final float f2827a;

    /* renamed from: b */
    public final float f2828b;

    /* renamed from: c */
    public final float f2829c;

    /* renamed from: d */
    public final float f2830d;

    /* renamed from: e */
    public final float f2831e;

    /* renamed from: f */
    public final float f2832f;

    /* renamed from: g */
    public final float f2833g;

    /* renamed from: h */
    public float f2834h;

    /* renamed from: i */
    public float f2835i;

    /* renamed from: j */
    public final float[] f2836j;

    /* renamed from: k */
    public final float f2837k;

    /* renamed from: l */
    public final float f2838l;

    /* renamed from: m */
    public final float f2839m;

    /* renamed from: n */
    public final float f2840n;

    /* renamed from: o */
    public final float f2841o;

    /* renamed from: p */
    public final boolean f2842p;

    /* renamed from: q */
    public final float f2843q;

    /* renamed from: r */
    public final float f2844r;

    public C0244Dh(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        int i2;
        float f7;
        float f8;
        this.f2827a = f;
        this.f2828b = f2;
        this.f2829c = f3;
        this.f2830d = f4;
        this.f2831e = f5;
        this.f2832f = f6;
        float f9 = f5 - f3;
        float f10 = f6 - f4;
        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i3 = 1;
        boolean z2 = i == 1 || (i == 4 ? f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : !(i != 5 || f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        float f12 = z2 ? -1.0f : 1.0f;
        this.f2839m = f12;
        float f13 = 1 / (f2 - f);
        this.f2837k = f13;
        float[] fArr = new float[101];
        this.f2836j = fArr;
        boolean z3 = i == 3;
        if (z3 || Math.abs(f9) < 0.001f || Math.abs(f10) < 0.001f) {
            float hypot = (float) Math.hypot(f10, f9);
            this.f2833g = hypot;
            this.f2838l = hypot * f13;
            this.f2843q = f9 * f13;
            this.f2844r = f10 * f13;
            this.f2840n = Float.NaN;
            this.f2841o = Float.NaN;
            z = true;
        } else {
            this.f2840n = f9 * f12;
            this.f2841o = f10 * (-f12);
            this.f2843q = z2 ? f5 : f3;
            this.f2844r = z2 ? f4 : f6;
            float f14 = f5 - f3;
            float f15 = f4 - f6;
            float[] fArr2 = AbstractC13426uh0.f58587a;
            int i4 = 90;
            float f16 = 90;
            float f17 = f15;
            float f18 = 0.0f;
            float f19 = 0.0f;
            int i5 = 1;
            while (true) {
                i2 = i3;
                f7 = f11;
                double radians = (float) Math.toRadians((i5 * 90.0d) / i4);
                float sin = ((float) Math.sin(radians)) * f14;
                float cos = ((float) Math.cos(radians)) * f15;
                float f20 = sin - f19;
                f8 = f16;
                f18 += (float) Math.hypot(f20, cos - f17);
                fArr2[i5] = f18;
                i4 = 90;
                if (i5 == 90) {
                    break;
                }
                i5++;
                f17 = cos;
                f16 = f8;
                f11 = f7;
                f19 = sin;
                i3 = i2;
            }
            this.f2833g = f18;
            int i6 = i2;
            while (true) {
                fArr2[i6] = fArr2[i6] / f18;
                if (i6 == 90) {
                    break;
                } else {
                    i6++;
                }
            }
            int length = fArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                float f21 = i7 / 100.0f;
                int binarySearch = Arrays.binarySearch(fArr2, 0, 91, f21);
                if (binarySearch >= 0) {
                    fArr[i7] = binarySearch / f8;
                } else if (binarySearch == -1) {
                    fArr[i7] = f7;
                } else {
                    int i8 = -binarySearch;
                    int i9 = i8 - 2;
                    float f22 = i9;
                    float f23 = fArr2[i9];
                    fArr[i7] = (((f21 - f23) / (fArr2[i8 - 1] - f23)) + f22) / f8;
                }
            }
            this.f2838l = this.f2833g * this.f2837k;
            z = z3;
        }
        this.f2842p = z;
    }

    /* renamed from: a */
    public final float m1575a() {
        float f = this.f2840n * this.f2835i;
        return f * this.f2839m * (this.f2838l / ((float) Math.hypot(f, (-this.f2841o) * this.f2834h)));
    }

    /* renamed from: b */
    public final float m1576b() {
        float f = this.f2840n * this.f2835i;
        float f2 = (-this.f2841o) * this.f2834h;
        return f2 * this.f2839m * (this.f2838l / ((float) Math.hypot(f, f2)));
    }

    /* renamed from: c */
    public final void m1577c(float f) {
        float f2 = (this.f2839m == -1.0f ? this.f2828b - f : f - this.f2827a) * this.f2837k;
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f3 = 1.0f;
            if (f2 < 1.0f) {
                float f4 = f2 * 100;
                int i = (int) f4;
                float[] fArr = this.f2836j;
                float f5 = fArr[i];
                f3 = AbstractC0804Lz.m4586c(fArr[i + 1], f5, f4 - i, f5);
            }
        }
        double d = f3 * 1.5707964f;
        this.f2834h = (float) Math.sin(d);
        this.f2835i = (float) Math.cos(d);
    }
}
