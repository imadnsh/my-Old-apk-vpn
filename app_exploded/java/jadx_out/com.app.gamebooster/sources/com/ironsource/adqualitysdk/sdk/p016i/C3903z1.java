package com.ironsource.adqualitysdk.sdk.p016i;

import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3903z1 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3778C1 f30983;

    public C3903z1(C3778C1 c3778c1) {
        this.f30983 = c3778c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3778C1 c3778c1 = this.f30983;
        RewardedAd rewardedAd = (RewardedAd) arrayList.get(0);
        RewardedAdEventListener rewardedAdEventListener = (RewardedAdEventListener) arrayList.get(1);
        c3778c1.getClass();
        rewardedAd.setAdEventListener(rewardedAdEventListener);
        return null;
    }
}
