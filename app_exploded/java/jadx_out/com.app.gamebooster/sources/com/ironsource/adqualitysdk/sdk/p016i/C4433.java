package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.fairbid.mediation.MediationManager;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔦ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4433 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4351 f32841;

    public C4433(C4351 c4351) {
        this.f32841 = c4351;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4351 c4351 = this.f32841;
        MediationManager mediationManager = (MediationManager) arrayList.get(0);
        c4351.getClass();
        return mediationManager.getPlacementsHandler();
    }
}
