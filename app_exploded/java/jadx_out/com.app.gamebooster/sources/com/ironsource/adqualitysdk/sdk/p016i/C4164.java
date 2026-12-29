package com.ironsource.adqualitysdk.sdk.p016i;

import io.bidmachine.rewarded.RewardedAd;
import io.bidmachine.rewarded.RewardedListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ף */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4164 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f31976;

    public C4164(C4061 c4061) {
        this.f31976 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f31976;
        RewardedAd rewardedAd = (RewardedAd) arrayList.get(0);
        RewardedListener rewardedListener = (RewardedListener) arrayList.get(1);
        c4061.getClass();
        rewardedAd.setListener(rewardedListener);
        return null;
    }
}
