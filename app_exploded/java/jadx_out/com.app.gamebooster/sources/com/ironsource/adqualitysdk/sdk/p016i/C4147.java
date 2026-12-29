package com.ironsource.adqualitysdk.sdk.p016i;

import com.five_corp.ad.FiveAdInterface;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.א */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4147 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4106 f31938;

    public C4147(C4106 c4106) {
        this.f31938 = c4106;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4106 c4106 = this.f31938;
        FiveAdInterface fiveAdInterface = (FiveAdInterface) arrayList.get(0);
        c4106.getClass();
        return fiveAdInterface.getListener();
    }
}
