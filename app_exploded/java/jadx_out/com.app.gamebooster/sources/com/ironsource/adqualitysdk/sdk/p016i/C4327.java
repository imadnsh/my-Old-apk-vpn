package com.ironsource.adqualitysdk.sdk.p016i;

import com.smaato.sdk.ng.models.Ad;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐡ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4327 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4525 f32522;

    public C4327(C4525 c4525) {
        this.f32522 = c4525;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4525 c4525 = this.f32522;
        Ad ad = (Ad) arrayList.get(0);
        c4525.getClass();
        return ad.getFullScreenClickability();
    }
}
