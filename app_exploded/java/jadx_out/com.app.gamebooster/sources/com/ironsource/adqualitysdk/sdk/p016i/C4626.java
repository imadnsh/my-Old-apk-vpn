package com.ironsource.adqualitysdk.sdk.p016i;

import com.mintegral.msdk.out.BannerAdListener;
import com.mintegral.msdk.out.MTGBannerView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ἰ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4626 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4409 f33611;

    public C4626(C4409 c4409) {
        this.f33611 = c4409;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4409 c4409 = this.f33611;
        MTGBannerView mTGBannerView = (MTGBannerView) arrayList.get(0);
        BannerAdListener bannerAdListener = (BannerAdListener) arrayList.get(1);
        c4409.getClass();
        mTGBannerView.setBannerAdListener(bannerAdListener);
        return null;
    }
}
