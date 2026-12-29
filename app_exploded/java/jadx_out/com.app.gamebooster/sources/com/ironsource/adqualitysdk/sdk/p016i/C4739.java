package com.ironsource.adqualitysdk.sdk.p016i;

import com.amazon.device.ads.DTBAdResponse;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭒ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4739 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4709 f34055;

    public C4739(C4709 c4709) {
        this.f34055 = c4709;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4709 c4709 = this.f34055;
        DTBAdResponse dTBAdResponse = (DTBAdResponse) arrayList.get(0);
        c4709.getClass();
        return dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
    }
}
