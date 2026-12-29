package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.models.AdData;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵁ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4537 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4551 f33286;

    public C4537(C4551 c4551) {
        this.f33286 = c4551;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4551 c4551 = this.f33286;
        AdData adData = (AdData) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c4551.getClass();
        return adData.getStringField(str);
    }
}
