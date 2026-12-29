package com.ironsource.adqualitysdk.sdk.p016i;

import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ძ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4310 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4266 f32481;

    public C4310(C4266 c4266) {
        this.f32481 = c4266;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4266 c4266 = this.f32481;
        AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl) arrayList.get(0);
        c4266.getClass();
        return appLovinNativeAdImpl.getMainImageUri();
    }
}
