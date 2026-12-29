package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.FairBid;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘤ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4488 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4351 f32995;

    public C4488(C4351 c4351) {
        this.f32995 = c4351;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4351 c4351 = this.f32995;
        FairBid.AdsConfig adsConfig = (FairBid.AdsConfig) arrayList.get(0);
        c4351.getClass();
        return adsConfig.store;
    }
}
