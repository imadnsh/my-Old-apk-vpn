package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: od */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7821od extends AbstractC7902pd {

    /* renamed from: a */
    public float f54104a;

    /* renamed from: b */
    public float f54105b;

    /* renamed from: c */
    public float f54106c;

    /* renamed from: d */
    public float f54107d;

    public C7821od(float f, float f2, float f3, float f4) {
        this.f54104a = f;
        this.f54105b = f2;
        this.f54106c = f3;
        this.f54107d = f4;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: a */
    public final float mo32238a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f54107d : this.f54106c : this.f54105b : this.f54104a;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: b */
    public final int mo32239b() {
        return 4;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: c */
    public final AbstractC7902pd mo32240c() {
        return new C7821od(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: d */
    public final void mo32241d() {
        this.f54104a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f54105b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f54106c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f54107d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: e */
    public final void mo32242e(float f, int i) {
        if (i == 0) {
            this.f54104a = f;
            return;
        }
        if (i == 1) {
            this.f54105b = f;
        } else if (i == 2) {
            this.f54106c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.f54107d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7821od)) {
            return false;
        }
        C7821od c7821od = (C7821od) obj;
        return c7821od.f54104a == this.f54104a && c7821od.f54105b == this.f54105b && c7821od.f54106c == this.f54106c && c7821od.f54107d == this.f54107d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54107d) + AbstractC8432xM.m35716b(this.f54106c, AbstractC8432xM.m35716b(this.f54105b, Float.hashCode(this.f54104a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f54104a + ", v2 = " + this.f54105b + ", v3 = " + this.f54106c + ", v4 = " + this.f54107d;
    }
}
