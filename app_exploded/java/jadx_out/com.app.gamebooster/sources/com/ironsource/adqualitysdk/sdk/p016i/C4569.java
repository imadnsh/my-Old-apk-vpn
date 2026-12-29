package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.interstitial.InterstitialAdBase;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵢ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4569 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f33453;

    public C4569(C4525 c4525) {
        this.f33453 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f33453;
        InterstitialAdBase interstitialAdBase = (InterstitialAdBase) arrayList.get(0);
        c4525.getClass();
        return interstitialAdBase.getCreativeId();
    }
}
