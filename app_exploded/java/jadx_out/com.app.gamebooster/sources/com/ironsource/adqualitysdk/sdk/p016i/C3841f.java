package com.ironsource.adqualitysdk.sdk.p016i;

import com.qq.e.ads.rewardvideo.RewardVideoAD;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3841f implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3850i f30771;

    public C3841f(C3850i c3850i) {
        this.f30771 = c3850i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3850i c3850i = this.f30771;
        RewardVideoAD rewardVideoAD = (RewardVideoAD) arrayList.get(0);
        c3850i.getClass();
        return Integer.valueOf(rewardVideoAD.getRewardAdType());
    }
}
