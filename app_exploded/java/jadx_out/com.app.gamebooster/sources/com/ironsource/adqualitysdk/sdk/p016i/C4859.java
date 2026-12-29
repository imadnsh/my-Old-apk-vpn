package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.Ad;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4859 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4551 f34380;

    public C4859(C4551 c4551) {
        this.f34380 = c4551;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4551 c4551 = this.f34380;
        Ad ad = (Ad) arrayList.get(0);
        c4551.getClass();
        try {
            return ad.toJson();
        } catch (Exception unused) {
            return null;
        }
    }
}
