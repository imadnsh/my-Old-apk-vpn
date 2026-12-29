package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.VideoAdController;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ว */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4288 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4551 f32431;

    public C4288(C4551 c4551) {
        this.f32431 = c4551;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4551 c4551 = this.f32431;
        VideoAdController videoAdController = (VideoAdController) arrayList.get(0);
        c4551.getClass();
        return videoAdController.getAdParams();
    }
}
