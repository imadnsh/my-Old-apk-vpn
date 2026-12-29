package com.ironsource.adqualitysdk.sdk.p016i;

import io.bidmachine.AdRequestParameters;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ٻ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4194 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f32134;

    public C4194(C4061 c4061) {
        this.f32134 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f32134;
        AdRequestParameters adRequestParameters = (AdRequestParameters) arrayList.get(0);
        c4061.getClass();
        return adRequestParameters.getAdsType().getName();
    }
}
