package com.ironsource.adqualitysdk.sdk.p016i;

import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｪ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4861 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4827 f34382;

    public C4861(C4827 c4827) {
        this.f34382 = c4827;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4827 c4827 = this.f34382;
        AdResponse adResponse = (AdResponse) arrayList.get(0);
        c4827.getClass();
        return adResponse.getAdSets();
    }
}
