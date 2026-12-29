package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: RH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1154RH implements InterfaceC0905NY {

    /* renamed from: a */
    public final float f13006a;

    /* renamed from: b */
    public final float f13007b;

    /* renamed from: c */
    public final float f13008c;

    /* renamed from: d */
    public final float f13009d;

    /* renamed from: e */
    public final float f13010e;

    /* renamed from: f */
    public final float f13011f;

    public C1154RH(float f, float f2, float f3, float f4) {
        int i;
        this.f13006a = f;
        this.f13007b = f2;
        this.f13008c = f3;
        this.f13009d = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            AbstractC9227Kq1.m4199a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", " + f4 + FilenameUtils.EXTENSION_SEPARATOR);
        }
        float[] fArr = new float[5];
        float f5 = (f2 - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            i = d2 == d3 ? 0 : AbstractC13032sC2.m34178c0((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int m34178c0 = AbstractC13032sC2.m34178c0((float) ((-(d6 + d7)) / d5), fArr, 0);
            int m34178c02 = AbstractC13032sC2.m34178c0((float) ((d6 - d7) / d5), fArr, m34178c0) + m34178c0;
            if (m34178c02 > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    i = m34178c02 - 1;
                }
            }
            i = m34178c02;
        }
        float f10 = (f6 - f5) * 2.0f;
        int m34178c03 = AbstractC13032sC2.m34178c0((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, i) + i;
        float min = Math.min(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        for (int i2 = 0; i2 < m34178c03; i2++) {
            float f11 = fArr[i2];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * f11) + (((f4 - (f2 * 2.0f)) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * 3.0f)) * f11) + f5) * f11) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            min = Math.min(min, f12);
            max = Math.max(max, f12);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.f13010e = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.f13011f = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0206, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0236, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        r15 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bb, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0261  */
    @Override // p000.InterfaceC0905NY
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float mo3196c(float r27) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1154RH.mo3196c(float):float");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1154RH)) {
            return false;
        }
        C1154RH c1154rh = (C1154RH) obj;
        return this.f13006a == c1154rh.f13006a && this.f13007b == c1154rh.f13007b && this.f13008c == c1154rh.f13008c && this.f13009d == c1154rh.f13009d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13009d) + AbstractC8432xM.m35716b(this.f13008c, AbstractC8432xM.m35716b(this.f13007b, Float.hashCode(this.f13006a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.f13006a);
        sb.append(", b=");
        sb.append(this.f13007b);
        sb.append(", c=");
        sb.append(this.f13008c);
        sb.append(", d=");
        return AbstractC0804Lz.m4596m(sb, this.f13009d, ')');
    }
}
