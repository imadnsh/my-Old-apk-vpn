package com.ironsource.adqualitysdk.sdk.p016i;

import com.explorestack.protobuf.adcom.Ad;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ӭ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4128 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f31897;

    public C4128(C4061 c4061) {
        this.f31897 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f31897;
        Ad ad = (Ad) arrayList.get(0);
        int intValue = ((Integer) arrayList.get(1)).intValue();
        c4061.getClass();
        return ad.getBundle(intValue);
    }
}
