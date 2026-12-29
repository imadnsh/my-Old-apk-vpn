package com.ironsource.adqualitysdk.sdk.p016i;

import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾊ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4886 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4709 f34461;

    public C4886(C4709 c4709) {
        this.f34461 = c4709;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4709 c4709 = this.f34461;
        DTBAdResponse dTBAdResponse = (DTBAdResponse) arrayList.get(0);
        DTBAdSize dTBAdSize = (DTBAdSize) arrayList.get(1);
        c4709.getClass();
        return dTBAdResponse.getPricePoints(dTBAdSize);
    }
}
