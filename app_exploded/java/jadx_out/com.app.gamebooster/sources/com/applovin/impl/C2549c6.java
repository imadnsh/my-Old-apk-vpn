package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.c6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2549c6 extends AbstractC2569e6 {

    /* renamed from: j */
    private final C2622k f23862j;

    public C2549c6(C2622k c2622k, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C2782l c2782l) {
        super(C2819u.m15254a("adtoken_zone"), "TaskFetchNativeTokenAd", appLovinNativeAdLoadListener, c2782l);
        this.f23862j = c2622k;
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: h */
    public Map mo11999h() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("adtoken", this.f23862j.m12765b());
        hashMap.put("adtoken_prefix", this.f23862j.m12767d());
        return hashMap;
    }
}
