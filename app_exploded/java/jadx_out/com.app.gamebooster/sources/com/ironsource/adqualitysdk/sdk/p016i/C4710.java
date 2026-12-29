package com.ironsource.adqualitysdk.sdk.p016i;

import com.chartboost.sdk.Chartboost;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.忄 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4710 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4596 f33891;

    public C4710(C4596 c4596) {
        this.f33891 = c4596;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4596 c4596 = this.f33891;
        c4596.getClass();
        Chartboost.setDelegate(new C4615(c4596, Chartboost.getDelegate(), c4293));
        return null;
    }
}
