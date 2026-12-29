package com.ironsource.adqualitysdk.sdk.p016i;

import com.yandex.mobile.ads.interstitial.InterstitialAd;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.v1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3891v1 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3778C1 f30963;

    public C3891v1(C3778C1 c3778c1) {
        this.f30963 = c3778c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3778C1 c3778c1 = this.f30963;
        InterstitialAd interstitialAd = (InterstitialAd) arrayList.get(0);
        c3778c1.getClass();
        return interstitialAd.getInfo();
    }
}
