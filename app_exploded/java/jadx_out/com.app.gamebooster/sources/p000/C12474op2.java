package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: op2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12474op2 {

    /* renamed from: k */
    public static final C12474op2 f54292k;

    /* renamed from: a */
    public final float f54293a;

    /* renamed from: b */
    public final float f54294b;

    /* renamed from: c */
    public final float f54295c;

    /* renamed from: d */
    public final float f54296d;

    /* renamed from: e */
    public final float f54297e;

    /* renamed from: f */
    public final float f54298f;

    /* renamed from: g */
    public final float[] f54299g;

    /* renamed from: h */
    public final float f54300h;

    /* renamed from: i */
    public final float f54301i;

    /* renamed from: j */
    public final float f54302j;

    static {
        float[] fArr = C10987fk0.f45161d;
        float m29600x0 = (float) ((C10987fk0.m29600x0() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = C10987fk0.f45159b;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float f9 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float exp = (1.0f - (((float) Math.exp(((-m29600x0) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = exp;
        if (d > 1.0d) {
            exp = 1.0f;
        } else if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            exp = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f10 = 1.0f / ((5.0f * m29600x0) + 1.0f);
        float f11 = f10 * f10 * f10 * f10;
        float f12 = 1.0f - f11;
        float cbrt = (0.1f * f12 * f12 * ((float) Math.cbrt(m29600x0 * 5.0d))) + (f11 * m29600x0);
        float m29600x02 = C10987fk0.m29600x0() / fArr[1];
        double d2 = m29600x02;
        float sqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r2[0] * cbrt) * f6) / 100.0d, 0.42d), (float) Math.pow(((r2[1] * cbrt) * f7) / 100.0d, 0.42d), (float) Math.pow(((r2[2] * cbrt) * f8) / 100.0d, 0.42d)};
        float f13 = fArr6[0];
        float f14 = (f13 * 400.0f) / (f13 + 27.13f);
        float f15 = fArr6[1];
        float f16 = (f15 * 400.0f) / (f15 + 27.13f);
        float f17 = fArr6[2];
        float[] fArr7 = {f14, f16, (400.0f * f17) / (f17 + 27.13f)};
        f54292k = new C12474op2(m29600x02, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * pow, pow, pow, f9, 1.0f, new float[]{(((100.0f / f6) * exp) + 1.0f) - exp, (((100.0f / f7) * exp) + 1.0f) - exp, (((100.0f / f8) * exp) + 1.0f) - exp}, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public C12474op2(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.f54298f = f;
        this.f54293a = f2;
        this.f54294b = f3;
        this.f54295c = f4;
        this.f54296d = f5;
        this.f54297e = f6;
        this.f54299g = fArr;
        this.f54300h = f7;
        this.f54301i = f8;
        this.f54302j = f9;
    }
}
