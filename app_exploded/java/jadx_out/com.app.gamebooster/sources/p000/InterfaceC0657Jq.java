package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Jq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC0657Jq {

    /* renamed from: a */
    public static final C0582Iq f7452a = C0582Iq.f6624a;

    /* renamed from: a */
    default float mo3910a(float f, float f2, float f3) {
        f7452a.getClass();
        float f4 = f2 + f;
        if ((f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 <= f3) || (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 > f3)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f5 = f4 - f3;
        return Math.abs(f) < Math.abs(f5) ? f : f5;
    }
}
