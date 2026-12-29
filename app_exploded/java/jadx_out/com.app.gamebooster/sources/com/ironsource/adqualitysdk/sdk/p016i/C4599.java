package com.ironsource.adqualitysdk.sdk.p016i;

import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ṭ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4599 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4512 f33527;

    public C4599(C4512 c4512) {
        this.f33527 = c4512;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4512 c4512 = this.f33527;
        InterstitialAd interstitialAd = (InterstitialAd) arrayList.get(0);
        InterstitialAdListener interstitialAdListener = (InterstitialAdListener) arrayList.get(1);
        c4512.getClass();
        interstitialAd.setAdListener(interstitialAdListener);
        return null;
    }
}
