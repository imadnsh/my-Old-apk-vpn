package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.fairbid.ads.ImpressionData;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒍ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4354 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4351 f32618;

    public C4354(C4351 c4351) {
        this.f32618 = c4351;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4351 c4351 = this.f32618;
        ImpressionData impressionData = (ImpressionData) arrayList.get(0);
        c4351.getClass();
        return Double.valueOf(impressionData.getNetPayout());
    }
}
