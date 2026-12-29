package com.ironsource.adqualitysdk.sdk.p016i;

import com.facebook.ads.Ad;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ἳ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4629 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4512 f33614;

    public C4629(C4512 c4512) {
        this.f33614 = c4512;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4512 c4512 = this.f33614;
        Ad ad = (Ad) arrayList.get(0);
        c4512.getClass();
        return ad.getPlacementId();
    }
}
