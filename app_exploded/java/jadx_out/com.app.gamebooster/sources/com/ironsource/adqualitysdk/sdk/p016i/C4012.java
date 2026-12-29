package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.core.api.ApiAdResponse;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4012 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f31476;

    public C4012(C4525 c4525) {
        this.f31476 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f31476;
        ApiAdResponse apiAdResponse = (ApiAdResponse) arrayList.get(0);
        c4525.getClass();
        return apiAdResponse.getBody();
    }
}
