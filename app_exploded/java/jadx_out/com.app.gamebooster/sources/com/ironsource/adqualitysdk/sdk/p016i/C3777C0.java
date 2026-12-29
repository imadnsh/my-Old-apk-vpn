package com.ironsource.adqualitysdk.sdk.p016i;

import com.vungle.ads.internal.model.AdPayload;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.C0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3777C0 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3788G0 f30526;

    public C3777C0(C3788G0 c3788g0) {
        this.f30526 = c3788g0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3788G0 c3788g0 = this.f30526;
        AdPayload.AdUnit adUnit = (AdPayload.AdUnit) arrayList.get(0);
        c3788g0.getClass();
        return adUnit.getCampaign();
    }
}
