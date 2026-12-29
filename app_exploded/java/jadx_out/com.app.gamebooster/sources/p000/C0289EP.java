package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: EP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0289EP implements FN1 {

    /* renamed from: a */
    public final /* synthetic */ C0354FP f3337a;

    public C0289EP(C0354FP c0354fp) {
        this.f3337a = c0354fp;
    }

    @Override // p000.FN1
    /* renamed from: a */
    public final float mo1881a(float f) {
        if (Float.isNaN(f)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        C0354FP c0354fp = this.f3337a;
        float floatValue = ((Number) c0354fp.f4201a.invoke(Float.valueOf(f))).floatValue();
        c0354fp.f4205e.setValue(Boolean.valueOf(floatValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        c0354fp.f4206f.setValue(Boolean.valueOf(floatValue < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        return floatValue;
    }
}
