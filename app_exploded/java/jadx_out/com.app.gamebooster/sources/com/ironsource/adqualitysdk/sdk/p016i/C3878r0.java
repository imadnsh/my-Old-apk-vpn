package com.ironsource.adqualitysdk.sdk.p016i;

import com.vungle.warren.model.Placement;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3878r0 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3890v0 f30893;

    public C3878r0(C3890v0 c3890v0) {
        this.f30893 = c3890v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3890v0 c3890v0 = this.f30893;
        Placement placement = (Placement) arrayList.get(0);
        c3890v0.getClass();
        return Boolean.valueOf(placement.isIncentivized());
    }
}
