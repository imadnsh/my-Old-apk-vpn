package com.ironsource.adqualitysdk.sdk.p016i;

import io.bidmachine.protobuf.RequestExtension;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ٺ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4193 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4061 f32133;

    public C4193(C4061 c4061) {
        this.f32133 = c4061;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4061 c4061 = this.f32133;
        RequestExtension requestExtension = (RequestExtension) arrayList.get(0);
        c4061.getClass();
        return requestExtension.getSellerId();
    }
}
