package com.ironsource.adqualitysdk.sdk.p016i;

import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｩ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4860 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4827 f34381;

    public C4860(C4827 c4827) {
        this.f34381 = c4827;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4827 c4827 = this.f34381;
        AdSet adSet = (AdSet) arrayList.get(0);
        c4827.getClass();
        return Boolean.valueOf(adSet.isRewarded());
    }
}
