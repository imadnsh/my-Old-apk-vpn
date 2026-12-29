package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.mediationsdk.model.Placement;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ｌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4842 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4728 f34346;

    public C4842(C4728 c4728) {
        this.f34346 = c4728;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4728 c4728 = this.f34346;
        Placement placement = (Placement) arrayList.get(0);
        c4728.getClass();
        if (placement != null) {
            return placement.getPlacementName();
        }
        return null;
    }
}
