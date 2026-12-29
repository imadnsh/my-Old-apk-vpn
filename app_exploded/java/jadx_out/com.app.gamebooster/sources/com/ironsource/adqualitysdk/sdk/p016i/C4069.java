package com.ironsource.adqualitysdk.sdk.p016i;

import com.explorestack.protobuf.adcom.Ad;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ϒ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4069 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f31727;

    public C4069(C4061 c4061) {
        this.f31727 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f31727;
        Ad ad = (Ad) arrayList.get(0);
        int intValue = ((Integer) arrayList.get(1)).intValue();
        c4061.getClass();
        return ad.getAdomain(intValue);
    }
}
