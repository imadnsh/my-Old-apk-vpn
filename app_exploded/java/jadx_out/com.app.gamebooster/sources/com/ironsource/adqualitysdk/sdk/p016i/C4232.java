package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.models.vast.VideoClicks;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ܙ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4232 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4551 f32205;

    public C4232(C4551 c4551) {
        this.f32205 = c4551;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4551 c4551 = this.f32205;
        VideoClicks videoClicks = (VideoClicks) arrayList.get(0);
        c4551.getClass();
        return videoClicks.getClickTrackingList();
    }
}
