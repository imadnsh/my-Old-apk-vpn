package com.ironsource.adqualitysdk.sdk.p016i;

import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ℓ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4658 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4596 f33688;

    public C4658(C4596 c4596) {
        this.f33688 = c4596;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4596 c4596 = this.f33688;
        ChartboostDelegate chartboostDelegate = (ChartboostDelegate) arrayList.get(0);
        c4596.getClass();
        Chartboost.setDelegate(chartboostDelegate);
        return null;
    }
}
