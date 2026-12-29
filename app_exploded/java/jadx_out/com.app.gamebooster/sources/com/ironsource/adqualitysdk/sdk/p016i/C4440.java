package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.fairbid.mediation.config.MediationConfig;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔮ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4440 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4351 f32849;

    public C4440(C4351 c4351) {
        this.f32849 = c4351;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4351 c4351 = this.f32849;
        MediationConfig mediationConfig = (MediationConfig) arrayList.get(0);
        c4351.getClass();
        return mediationConfig.getAdapterConfigurations();
    }
}
