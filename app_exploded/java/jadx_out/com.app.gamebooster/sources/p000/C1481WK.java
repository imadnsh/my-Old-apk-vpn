package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: WK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1481WK implements LW1 {

    /* renamed from: a */
    public final /* synthetic */ C13051sM0 f16849a;

    public C1481WK(C13051sM0 c13051sM0) {
        this.f16849a = c13051sM0;
    }

    @Override // p000.LW1
    /* renamed from: a */
    public final float mo4413a(float f) {
        return this.f16849a.mo4413a(f);
    }

    @Override // p000.LW1
    /* renamed from: b */
    public final float mo4414b(float f, float f2) {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }
}
