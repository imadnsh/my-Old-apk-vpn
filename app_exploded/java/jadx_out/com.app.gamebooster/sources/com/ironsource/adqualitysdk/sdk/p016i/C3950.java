package com.ironsource.adqualitysdk.sdk.p016i;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ƫ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3950 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3905 f31291;

    public C3950(C3905 c3905) {
        this.f31291 = c3905;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3905 c3905 = this.f31291;
        PAGRewardItem pAGRewardItem = (PAGRewardItem) arrayList.get(0);
        c3905.getClass();
        return Integer.valueOf(pAGRewardItem.getRewardAmount());
    }
}
