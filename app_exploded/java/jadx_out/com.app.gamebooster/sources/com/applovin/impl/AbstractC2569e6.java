package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.e6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2569e6 extends AbstractC2844w5 {

    /* renamed from: i */
    private final AppLovinNativeAdLoadListener f24035i;

    public AbstractC2569e6(C2819u c2819u, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C2782l c2782l) {
        super(c2819u, str, c2782l);
        this.f24035i = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: a */
    public AbstractRunnableC2695n5 mo12113a(JSONObject jSONObject) {
        return new C2649m6(jSONObject, this.f24035i, this.f25138a);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: e */
    public String mo12115e() {
        return AbstractC2747s0.m14044d(this.f25138a);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: f */
    public String mo12116f() {
        return AbstractC2747s0.m14045e(this.f25138a);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: a */
    public void mo12114a(int i, String str) {
        super.mo12114a(i, str);
        this.f24035i.onNativeAdLoadFailed(new AppLovinError(i, str));
    }
}
