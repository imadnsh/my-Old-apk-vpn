package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: md */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7687md extends AbstractC7902pd {

    /* renamed from: a */
    public float f52609a;

    /* renamed from: b */
    public float f52610b;

    public C7687md(float f, float f2) {
        this.f52609a = f;
        this.f52610b = f2;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: a */
    public final float mo32238a(int i) {
        return i != 0 ? i != 1 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f52610b : this.f52609a;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: b */
    public final int mo32239b() {
        return 2;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: c */
    public final AbstractC7902pd mo32240c() {
        return new C7687md(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: d */
    public final void mo32241d() {
        this.f52609a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f52610b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: e */
    public final void mo32242e(float f, int i) {
        if (i == 0) {
            this.f52609a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.f52610b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7687md)) {
            return false;
        }
        C7687md c7687md = (C7687md) obj;
        return c7687md.f52609a == this.f52609a && c7687md.f52610b == this.f52610b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f52610b) + (Float.hashCode(this.f52609a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f52609a + ", v2 = " + this.f52610b;
    }
}
