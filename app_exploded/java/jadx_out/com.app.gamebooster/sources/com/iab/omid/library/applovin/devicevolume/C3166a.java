package com.iab.omid.library.applovin.devicevolume;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: com.iab.omid.library.applovin.devicevolume.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3166a {
    /* renamed from: a */
    public float m16898a(int i, int i2) {
        if (i2 <= 0 || i <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = i / i2;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }
}
