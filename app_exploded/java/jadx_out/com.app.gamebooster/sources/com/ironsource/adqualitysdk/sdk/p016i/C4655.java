package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.interstitial.InterstitialAdBase;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ⁱ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4655 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f33678;

    public C4655(C4525 c4525) {
        this.f33678 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f33678;
        InterstitialAdBase interstitialAdBase = (InterstitialAdBase) arrayList.get(0);
        c4525.getClass();
        return interstitialAdBase.getSessionId();
    }
}
