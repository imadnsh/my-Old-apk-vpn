package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: nd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7750nd extends AbstractC7902pd {

    /* renamed from: a */
    public float f53347a;

    /* renamed from: b */
    public float f53348b;

    /* renamed from: c */
    public float f53349c;

    public C7750nd(float f, float f2, float f3) {
        this.f53347a = f;
        this.f53348b = f2;
        this.f53349c = f3;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: a */
    public final float mo32238a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f53349c : this.f53348b : this.f53347a;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: b */
    public final int mo32239b() {
        return 3;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: c */
    public final AbstractC7902pd mo32240c() {
        return new C7750nd(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: d */
    public final void mo32241d() {
        this.f53347a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f53348b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f53349c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: e */
    public final void mo32242e(float f, int i) {
        if (i == 0) {
            this.f53347a = f;
        } else if (i == 1) {
            this.f53348b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.f53349c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7750nd)) {
            return false;
        }
        C7750nd c7750nd = (C7750nd) obj;
        return c7750nd.f53347a == this.f53347a && c7750nd.f53348b == this.f53348b && c7750nd.f53349c == this.f53349c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53349c) + AbstractC8432xM.m35716b(this.f53348b, Float.hashCode(this.f53347a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f53347a + ", v2 = " + this.f53348b + ", v3 = " + this.f53349c;
    }
}
