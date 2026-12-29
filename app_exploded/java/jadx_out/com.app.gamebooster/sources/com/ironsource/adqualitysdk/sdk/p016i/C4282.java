package com.ironsource.adqualitysdk.sdk.p016i;

import com.applovin.adview.AppLovinAdView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ผ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4282 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4266 f32383;

    public C4282(C4266 c4266) {
        this.f32383 = c4266;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4266 c4266 = this.f32383;
        AppLovinAdView appLovinAdView = (AppLovinAdView) arrayList.get(0);
        c4266.getClass();
        return appLovinAdView.getAdViewController();
    }
}
