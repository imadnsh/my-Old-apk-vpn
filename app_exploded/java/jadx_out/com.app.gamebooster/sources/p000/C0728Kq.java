package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Kq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0728Kq implements InterfaceC0657Jq {
    @Override // p000.InterfaceC0657Jq
    /* renamed from: a */
    public final float mo3910a(float f, float f2, float f3) {
        float abs = Math.abs((f2 + f) - f);
        boolean z = abs <= f3;
        float f4 = (0.3f * f3) - (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * abs);
        float f5 = f3 - f4;
        if (z && f5 < abs) {
            f4 = f3 - abs;
        }
        return f - f4;
    }
}
