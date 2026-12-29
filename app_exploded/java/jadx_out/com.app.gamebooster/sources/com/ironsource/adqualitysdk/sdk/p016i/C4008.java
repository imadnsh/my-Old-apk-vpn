package com.ironsource.adqualitysdk.sdk.p016i;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʱ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4008 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3926 f31472;

    public C4008(C3926 c3926) {
        this.f31472 = c3926;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3926 c3926 = this.f31472;
        CampaignEx campaignEx = (CampaignEx) arrayList.get(0);
        c3926.getClass();
        return Integer.valueOf(campaignEx.getLinkType());
    }
}
