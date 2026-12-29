package com.ironsource.adqualitysdk.sdk.p016i;

import com.unity3d.services.banners.BannerView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.D */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3779D implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3822Y f30562;

    public C3779D(C3822Y c3822y) {
        this.f30562 = c3822y;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3822Y c3822y = this.f30562;
        BannerView bannerView = (BannerView) arrayList.get(0);
        BannerView.IListener iListener = (BannerView.IListener) arrayList.get(1);
        c3822y.getClass();
        bannerView.setListener(iListener);
        return null;
    }
}
