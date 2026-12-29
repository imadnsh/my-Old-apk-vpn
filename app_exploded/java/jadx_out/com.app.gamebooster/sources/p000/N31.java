package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N31 {

    /* renamed from: a */
    public float f9854a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: b */
    public float f9855b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: c */
    public float f9856c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: d */
    public float f9857d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: a */
    public final void m4884a(float f, float f2, float f3, float f4) {
        this.f9854a = Math.max(f, this.f9854a);
        this.f9855b = Math.max(f2, this.f9855b);
        this.f9856c = Math.min(f3, this.f9856c);
        this.f9857d = Math.min(f4, this.f9857d);
    }

    /* renamed from: b */
    public final boolean m4885b() {
        return (this.f9854a >= this.f9856c) | (this.f9855b >= this.f9857d);
    }

    /* renamed from: c */
    public final void m4886c(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.f9854a += intBitsToFloat;
        this.f9855b += intBitsToFloat2;
        this.f9856c += intBitsToFloat;
        this.f9857d += intBitsToFloat2;
    }

    public final String toString() {
        return "MutableRect(" + Uv2.m7529s0(this.f9854a) + ", " + Uv2.m7529s0(this.f9855b) + ", " + Uv2.m7529s0(this.f9856c) + ", " + Uv2.m7529s0(this.f9857d) + ')';
    }
}
