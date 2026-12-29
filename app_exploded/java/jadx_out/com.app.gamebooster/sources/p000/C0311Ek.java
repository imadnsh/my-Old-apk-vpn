package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Ek */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0311Ek {

    /* renamed from: a */
    public int f3613a;

    /* renamed from: b */
    public int f3614b;

    /* renamed from: c */
    public float f3615c;

    /* renamed from: d */
    public float f3616d;

    /* renamed from: e */
    public long f3617e;

    /* renamed from: f */
    public long f3618f;

    /* renamed from: g */
    public long f3619g;

    /* renamed from: h */
    public float f3620h;

    /* renamed from: i */
    public int f3621i;

    /* renamed from: a */
    public final float m1955a(long j) {
        if (j < this.f3617e) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        long j2 = this.f3619g;
        if (j2 < 0 || j < j2) {
            return ViewOnTouchListenerC13383uP0.m34883b((j - r0) / this.f3613a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * 0.5f;
        }
        float f = this.f3620h;
        return (ViewOnTouchListenerC13383uP0.m34883b((j - j2) / this.f3621i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * f) + (1.0f - f);
    }
}
