package com.ironsource.adqualitysdk.sdk.p016i;

import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴛ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4508 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4409 f33038;

    public C4508(C4409 c4409) {
        this.f33038 = c4409;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4409 c4409 = this.f33038;
        CampaignEx campaignEx = (CampaignEx) arrayList.get(0);
        c4409.getClass();
        return Integer.valueOf(campaignEx.getLinkType());
    }
}
