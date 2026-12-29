package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.response.AdParams;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐦ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4332 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4551 f32530;

    public C4332(C4551 c4551) {
        this.f32530 = c4551;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4551 c4551 = this.f32530;
        AdParams adParams = (AdParams) arrayList.get(0);
        c4551.getClass();
        return adParams.getEndCardUrlList();
    }
}
