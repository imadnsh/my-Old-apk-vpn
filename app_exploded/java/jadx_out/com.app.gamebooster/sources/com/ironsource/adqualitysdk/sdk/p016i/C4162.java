package com.ironsource.adqualitysdk.sdk.p016i;

import io.bidmachine.banner.BannerListener;
import io.bidmachine.banner.BannerView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ס */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4162 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f31974;

    public C4162(C4061 c4061) {
        this.f31974 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f31974;
        BannerView bannerView = (BannerView) arrayList.get(0);
        BannerListener bannerListener = (BannerListener) arrayList.get(1);
        c4061.getClass();
        bannerView.setListener(bannerListener);
        return null;
    }
}
