package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: ld */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7621ld extends AbstractC7902pd {

    /* renamed from: a */
    public float f51675a;

    public C7621ld(float f) {
        this.f51675a = f;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: a */
    public final float mo32238a(int i) {
        return i == 0 ? this.f51675a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: b */
    public final int mo32239b() {
        return 1;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: c */
    public final AbstractC7902pd mo32240c() {
        return new C7621ld(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: d */
    public final void mo32241d() {
        this.f51675a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.AbstractC7902pd
    /* renamed from: e */
    public final void mo32242e(float f, int i) {
        if (i == 0) {
            this.f51675a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7621ld) && ((C7621ld) obj).f51675a == this.f51675a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f51675a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f51675a;
    }
}
