package com.ironsource.adqualitysdk.sdk.p016i;

import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.Repository;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3875q0 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3890v0 f30889;

    public C3875q0(C3890v0 c3890v0) {
        this.f30889 = c3890v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3890v0 c3890v0 = this.f30889;
        Repository repository = (Repository) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c3890v0.getClass();
        return (Placement) repository.load(str, Placement.class).get();
    }
}
