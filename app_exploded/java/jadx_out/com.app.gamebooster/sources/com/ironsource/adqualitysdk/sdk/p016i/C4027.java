package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAInterface;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ˈ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4027 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4022 f31530;

    public C4027(C4022 c4022) {
        this.f31530 = c4022;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4022 c4022 = this.f31530;
        SABannerAd sABannerAd = (SABannerAd) arrayList.get(0);
        SAInterface sAInterface = (SAInterface) arrayList.get(1);
        c4022.getClass();
        sABannerAd.setListener(sAInterface);
        return null;
    }
}
