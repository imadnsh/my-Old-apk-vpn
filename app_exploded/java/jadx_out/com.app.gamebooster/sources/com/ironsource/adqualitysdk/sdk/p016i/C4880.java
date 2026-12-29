package com.ironsource.adqualitysdk.sdk.p016i;

import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾃ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4880 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4827 f34455;

    public C4880(C4827 c4827) {
        this.f34455 = c4827;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4827 c4827 = this.f34455;
        AdResponse adResponse = (AdResponse) arrayList.get(0);
        c4827.getClass();
        return Long.valueOf(adResponse.getPlacementId());
    }
}
