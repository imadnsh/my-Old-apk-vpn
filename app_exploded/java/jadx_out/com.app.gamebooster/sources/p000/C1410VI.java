package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: VI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1410VI extends Uv2 {
    @Override // p000.Uv2
    /* renamed from: F */
    public final void mo7299F(KU0 ku0, float f, float f2) {
        float f3 = f2 * f;
        ku0.m4137d(f3, 180.0f, 90.0f);
        double d = f3;
        ku0.m4136c((float) (Math.sin(Math.toRadians(90.0f)) * d), (float) (Math.sin(Math.toRadians(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) * d));
    }
}
