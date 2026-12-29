package com.ironsource.adqualitysdk.sdk.p016i;

import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭙ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4744 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4712 f34086;

    public C4744(C4712 c4712) {
        this.f34086 = c4712;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4712 c4712 = this.f34086;
        Banner banner = (Banner) arrayList.get(0);
        BannerAdShowListener bannerAdShowListener = (BannerAdShowListener) arrayList.get(1);
        c4712.getClass();
        banner.setAdShowListener(bannerAdShowListener);
        return null;
    }
}
