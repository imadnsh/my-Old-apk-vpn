package com.ironsource.adqualitysdk.sdk.p016i;

import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.օ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4146 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4106 f31937;

    public C4146(C4106 c4106) {
        this.f31937 = c4106;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4106 c4106 = this.f31937;
        FiveAdInterface fiveAdInterface = (FiveAdInterface) arrayList.get(0);
        FiveAdListener fiveAdListener = (FiveAdListener) arrayList.get(1);
        c4106.getClass();
        fiveAdInterface.setListener(fiveAdListener);
        return null;
    }
}
