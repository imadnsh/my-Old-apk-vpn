package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.fairbid.internal.Constants;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓺ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4414 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4351 f32806;

    public C4414(C4351 c4351) {
        this.f32806 = c4351;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4351 c4351 = this.f32806;
        Constants.AdType adType = (Constants.AdType) arrayList.get(0);
        c4351.getClass();
        return adType.getPlacementType();
    }
}
