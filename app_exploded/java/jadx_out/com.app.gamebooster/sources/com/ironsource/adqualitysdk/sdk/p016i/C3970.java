package com.ironsource.adqualitysdk.sdk.p016i;

import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.MBBannerView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ɔ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3970 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3926 f31332;

    public C3970(C3926 c3926) {
        this.f31332 = c3926;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3926 c3926 = this.f31332;
        MBBannerView mBBannerView = (MBBannerView) arrayList.get(0);
        BannerAdListener bannerAdListener = (BannerAdListener) arrayList.get(1);
        c3926.getClass();
        mBBannerView.setBannerAdListener(bannerAdListener);
        return null;
    }
}
