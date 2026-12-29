package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UJ1 extends Uv2 {
    @Override // p000.Uv2
    /* renamed from: F */
    public final void mo7299F(KU0 ku0, float f, float f2) {
        float f3 = f2 * f;
        ku0.m4137d(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        TS1 ts1 = new TS1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f4, f4);
        ts1.f14723f = 180.0f;
        ts1.f14724g = 90.0f;
        ((ArrayList) ku0.f7981f).add(ts1);
        RS1 rs1 = new RS1(ts1);
        ku0.m4134a(180.0f);
        ((ArrayList) ku0.f7982g).add(rs1);
        ku0.f7979d = 270.0f;
        float f5 = (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT + f4) * 0.5f;
        float f6 = (f4 - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) / 2.0f;
        double d = 270.0f;
        ku0.f7977b = (((float) Math.cos(Math.toRadians(d))) * f6) + f5;
        ku0.f7978c = (f6 * ((float) Math.sin(Math.toRadians(d)))) + f5;
    }
}
