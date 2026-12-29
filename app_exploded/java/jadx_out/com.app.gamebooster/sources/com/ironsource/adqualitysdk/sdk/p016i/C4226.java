package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.ng.models.Ad;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ۥ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4226 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f32198;

    public C4226(C4525 c4525) {
        this.f32198 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f32198;
        Ad ad = (Ad) arrayList.get(0);
        c4525.getClass();
        return Boolean.valueOf(ad.hasCustomCTA());
    }
}
