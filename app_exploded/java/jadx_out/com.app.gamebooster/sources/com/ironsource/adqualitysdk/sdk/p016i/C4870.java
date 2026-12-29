package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｳ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4870 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4709 f34417;

    public C4870(C4709 c4709) {
        this.f34417 = c4709;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4709 c4709 = this.f34417;
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) arrayList.get(0);
        c4709.getClass();
        return new C4734(c4709, threadPoolExecutor, c4293);
    }
}
