package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: iE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11403iE1 {

    /* renamed from: e */
    public static final C11403iE1 f47004e = new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: a */
    public final float f47005a;

    /* renamed from: b */
    public final float f47006b;

    /* renamed from: c */
    public final float f47007c;

    /* renamed from: d */
    public final float f47008d;

    public C11403iE1(float f, float f2, float f3, float f4) {
        this.f47005a = f;
        this.f47006b = f2;
        this.f47007c = f3;
        this.f47008d = f4;
    }

    /* renamed from: a */
    public final boolean m30266a(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (intBitsToFloat >= this.f47005a) & (intBitsToFloat < this.f47007c) & (intBitsToFloat2 >= this.f47006b) & (intBitsToFloat2 < this.f47008d);
    }

    /* renamed from: b */
    public final long m30267b() {
        float f = this.f47007c;
        float f2 = this.f47005a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.f47008d;
        float f5 = this.f47006b;
        return (Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    /* renamed from: c */
    public final long m30268c() {
        float f = this.f47007c - this.f47005a;
        float f2 = this.f47008d - this.f47006b;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: d */
    public final long m30269d() {
        return (Float.floatToRawIntBits(this.f47005a) << 32) | (Float.floatToRawIntBits(this.f47006b) & 4294967295L);
    }

    /* renamed from: e */
    public final C11403iE1 m30270e(C11403iE1 c11403iE1) {
        return new C11403iE1(Math.max(this.f47005a, c11403iE1.f47005a), Math.max(this.f47006b, c11403iE1.f47006b), Math.min(this.f47007c, c11403iE1.f47007c), Math.min(this.f47008d, c11403iE1.f47008d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11403iE1)) {
            return false;
        }
        C11403iE1 c11403iE1 = (C11403iE1) obj;
        return Float.compare(this.f47005a, c11403iE1.f47005a) == 0 && Float.compare(this.f47006b, c11403iE1.f47006b) == 0 && Float.compare(this.f47007c, c11403iE1.f47007c) == 0 && Float.compare(this.f47008d, c11403iE1.f47008d) == 0;
    }

    /* renamed from: f */
    public final boolean m30271f() {
        return (this.f47005a >= this.f47007c) | (this.f47006b >= this.f47008d);
    }

    /* renamed from: g */
    public final boolean m30272g(C11403iE1 c11403iE1) {
        return (this.f47005a < c11403iE1.f47007c) & (c11403iE1.f47005a < this.f47007c) & (this.f47006b < c11403iE1.f47008d) & (c11403iE1.f47006b < this.f47008d);
    }

    /* renamed from: h */
    public final C11403iE1 m30273h(float f, float f2) {
        return new C11403iE1(this.f47005a + f, this.f47006b + f2, this.f47007c + f, this.f47008d + f2);
    }

    public final int hashCode() {
        return Float.hashCode(this.f47008d) + AbstractC8432xM.m35716b(this.f47007c, AbstractC8432xM.m35716b(this.f47006b, Float.hashCode(this.f47005a) * 31, 31), 31);
    }

    /* renamed from: i */
    public final C11403iE1 m30274i(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new C11403iE1(Float.intBitsToFloat(i) + this.f47005a, Float.intBitsToFloat(i2) + this.f47006b, Float.intBitsToFloat(i) + this.f47007c, Float.intBitsToFloat(i2) + this.f47008d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + Uv2.m7529s0(this.f47005a) + ", " + Uv2.m7529s0(this.f47006b) + ", " + Uv2.m7529s0(this.f47007c) + ", " + Uv2.m7529s0(this.f47008d) + ')';
    }
}
