package com.ironsource.adqualitysdk.sdk.p016i;

import com.vungle.warren.model.Advertisement;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3887u0 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3890v0 f30918;

    public C3887u0(C3890v0 c3890v0) {
        this.f30918 = c3890v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3890v0 c3890v0 = this.f30918;
        Advertisement advertisement = (Advertisement) arrayList.get(0);
        c3890v0.getClass();
        return advertisement.getDownloadableUrls();
    }
}
