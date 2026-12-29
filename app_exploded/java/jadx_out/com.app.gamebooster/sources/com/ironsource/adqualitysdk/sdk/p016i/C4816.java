package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺬ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4816 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4728 f34279;

    public C4816(C4728 c4728) {
        this.f34279 = c4728;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4728 c4728 = this.f34279;
        ImpressionDataListener impressionDataListener = (ImpressionDataListener) arrayList.get(0);
        c4728.getClass();
        IronSource.removeImpressionDataListener(impressionDataListener);
        return null;
    }
}
