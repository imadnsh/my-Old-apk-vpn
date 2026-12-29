package com.iab.omid.library.vungle.devicevolume;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: com.iab.omid.library.vungle.devicevolume.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3235a {
    /* renamed from: a */
    public float m17211a(int i, int i2) {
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
