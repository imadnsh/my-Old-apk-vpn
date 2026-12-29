package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: VY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1426VY {

    /* renamed from: e */
    public static final C1426VY f16314e = new C1426VY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: a */
    public final float f16315a;

    /* renamed from: b */
    public final float f16316b;

    /* renamed from: c */
    public final float f16317c;

    /* renamed from: d */
    public final float f16318d;

    public C1426VY(float f, float f2, float f3, float f4) {
        this.f16315a = f;
        this.f16316b = f2;
        this.f16317c = f3;
        this.f16318d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1426VY)) {
            return false;
        }
        C1426VY c1426vy = (C1426VY) obj;
        return Float.compare(this.f16315a, c1426vy.f16315a) == 0 && Float.compare(this.f16316b, c1426vy.f16316b) == 0 && Float.compare(this.f16317c, c1426vy.f16317c) == 0 && Float.compare(this.f16318d, c1426vy.f16318d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f16318d) + AbstractC8432xM.m35716b(this.f16317c, AbstractC8432xM.m35716b(this.f16316b, Float.hashCode(this.f16315a) * 31, 31), 31);
    }

    public final String toString() {
        return "EdgeInsets(left=" + this.f16315a + ", top=" + this.f16316b + ", right=" + this.f16317c + ", bottom=" + this.f16318d + ")";
    }
}
