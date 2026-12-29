package com.ironsource.adqualitysdk.sdk.p016i;

import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.S */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3810S implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3822Y f30650;

    public C3810S(C3822Y c3822y) {
        this.f30650 = c3822y;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3822Y c3822y = this.f30650;
        IUnityAdsListener iUnityAdsListener = (IUnityAdsListener) arrayList.get(0);
        c3822y.getClass();
        UnityAds.setListener(iUnityAdsListener);
        return null;
    }
}
