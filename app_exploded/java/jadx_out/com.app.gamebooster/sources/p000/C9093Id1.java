package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Id1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9093Id1 extends AbstractC0934Nz {

    /* renamed from: d */
    public static final float[] f6499d;

    /* renamed from: e */
    public static final float[] f6500e;

    /* renamed from: f */
    public static final float[] f6501f;

    /* renamed from: g */
    public static final float[] f6502g;

    static {
        float[] m34156J = AbstractC13032sC2.m34156J(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC13032sC2.m34186j((float[]) C0941O5.f10637c.f10640b, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f6499d = m34156J;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f6500e = fArr;
        f6501f = AbstractC13032sC2.m34152F(m34156J);
        f6502g = AbstractC13032sC2.m34152F(fArr);
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: a */
    public final float mo1485a(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: b */
    public final float mo1486b(int i) {
        if (i == 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return -0.5f;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: d */
    public final long mo1487d(float f, float f2, float f3) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = f6502g;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f6 * f6 * f6;
        float f9 = f7 * f7 * f7;
        float[] fArr2 = f6501f;
        float f10 = (fArr2[6] * f9) + (fArr2[3] * f8) + (fArr2[0] * f5 * f5 * f5);
        return (Float.floatToRawIntBits((fArr2[7] * f9) + (fArr2[4] * f8) + (fArr2[1] * r11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: e */
    public final float mo1488e(float f, float f2, float f3) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < -0.5f) {
            f2 = -0.5f;
        }
        if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        if (f3 < -0.5f) {
            f3 = -0.5f;
        }
        float f4 = f3 <= 0.5f ? f3 : 0.5f;
        float[] fArr = f6502g;
        float f5 = (fArr[6] * f4) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f4) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f4) + (fArr[5] * f2) + (fArr[2] * f);
        float f8 = f5 * f5 * f5;
        float f9 = f6 * f6 * f6;
        float f10 = f7 * f7 * f7;
        float[] fArr2 = f6501f;
        return (fArr2[8] * f10) + (fArr2[5] * f9) + (fArr2[2] * f8);
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: f */
    public final long mo1489f(float f, float f2, float f3, float f4, AbstractC0934Nz abstractC0934Nz) {
        float[] fArr = f6499d;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        float m29036C = AbstractC6490eM.m29036C(f5);
        float m29036C2 = AbstractC6490eM.m29036C(f6);
        float m29036C3 = AbstractC6490eM.m29036C(f7);
        float[] fArr2 = f6500e;
        return AbstractC14007yB2.m36026d((fArr2[6] * m29036C3) + (fArr2[3] * m29036C2) + (fArr2[0] * m29036C), (fArr2[7] * m29036C3) + (fArr2[4] * m29036C2) + (fArr2[1] * m29036C), (fArr2[8] * m29036C3) + (fArr2[5] * m29036C2) + (fArr2[2] * m29036C), f4, abstractC0934Nz);
    }
}
