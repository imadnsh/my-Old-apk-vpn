package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.f6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2579f6 extends C2559d6 {

    /* renamed from: k */
    private final C2622k f24132k;

    public C2579f6(C2622k c2622k, long j, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super(C2819u.m15254a("adtoken_zone"), j, appLovinAdLoadListener, "TaskFetchTokenAd", c2782l);
        this.f24132k = c2622k;
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: h */
    public Map mo11999h() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("adtoken", this.f24132k.m12765b());
        hashMap.put("adtoken_prefix", this.f24132k.m12767d());
        return hashMap;
    }
}
