package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.banner.widget.BannerView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ˀ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4023 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f31526;

    public C4023(C4525 c4525) {
        this.f31526 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f31526;
        BannerView bannerView = (BannerView) arrayList.get(0);
        BannerView.EventListener eventListener = (BannerView.EventListener) arrayList.get(1);
        c4525.getClass();
        bannerView.setEventListener(eventListener);
        return null;
    }
}
