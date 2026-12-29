package com.ironsource.adqualitysdk.sdk.p016i;

import com.unity3d.ads.core.data.model.AdObject;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.M */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3799M implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3822Y f30627;

    public C3799M(C3822Y c3822y) {
        this.f30627 = c3822y;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3822Y c3822y = this.f30627;
        AdObject adObject = (AdObject) arrayList.get(0);
        c3822y.getClass();
        return adObject.getTrackingToken().m35001r();
    }
}
