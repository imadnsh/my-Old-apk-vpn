package com.ironsource.adqualitysdk.sdk.p016i;

import com.amazon.device.ads.DTBAdResponse;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4810 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4709 f34271;

    public C4810(C4709 c4709) {
        this.f34271 = c4709;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4709 c4709 = this.f34271;
        DTBAdResponse dTBAdResponse = (DTBAdResponse) arrayList.get(0);
        c4709.getClass();
        return dTBAdResponse.getImpressionUrl();
    }
}
