package com.ironsource.adqualitysdk.sdk.p016i;

import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ſ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3942 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3933 f31284;

    public C3942(C3933 c3933) {
        this.f31284 = c3933;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3933 c3933 = this.f31284;
        OguryRewardedAd oguryRewardedAd = (OguryRewardedAd) arrayList.get(0);
        OguryRewardedAdListener oguryRewardedAdListener = (OguryRewardedAdListener) arrayList.get(1);
        c3933.getClass();
        oguryRewardedAd.setListener(oguryRewardedAdListener);
        return null;
    }
}
