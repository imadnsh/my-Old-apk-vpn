package com.ironsource.adqualitysdk.sdk.p016i;

import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.A1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3772A1 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3778C1 f30521;

    public C3772A1(C3778C1 c3778c1) {
        this.f30521 = c3778c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3778C1 c3778c1 = this.f30521;
        InterstitialAd interstitialAd = (InterstitialAd) arrayList.get(0);
        InterstitialAdEventListener interstitialAdEventListener = (InterstitialAdEventListener) arrayList.get(1);
        c3778c1.getClass();
        interstitialAd.setAdEventListener(interstitialAdEventListener);
        return null;
    }
}
