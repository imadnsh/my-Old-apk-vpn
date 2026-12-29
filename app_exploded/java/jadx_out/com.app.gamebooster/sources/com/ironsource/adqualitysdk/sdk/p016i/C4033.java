package com.ironsource.adqualitysdk.sdk.p016i;

import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementVideoListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ˎ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4033 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4029 f31569;

    public C4033(C4029 c4029) {
        this.f31569 = c4029;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4029 c4029 = this.f31569;
        TJPlacement tJPlacement = (TJPlacement) arrayList.get(0);
        TJPlacementVideoListener tJPlacementVideoListener = (TJPlacementVideoListener) arrayList.get(1);
        c4029.getClass();
        tJPlacement.setVideoListener(tJPlacementVideoListener);
        return null;
    }
}
