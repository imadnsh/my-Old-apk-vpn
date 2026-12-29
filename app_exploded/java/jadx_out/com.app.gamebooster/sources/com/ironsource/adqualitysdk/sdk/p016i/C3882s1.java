package com.ironsource.adqualitysdk.sdk.p016i;

import com.yandex.mobile.ads.common.AdInfo;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.s1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3882s1 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C3778C1 f30908;

    public C3882s1(C3778C1 c3778c1) {
        this.f30908 = c3778c1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C3778C1 c3778c1 = this.f30908;
        AdInfo adInfo = (AdInfo) arrayList.get(0);
        c3778c1.getClass();
        return adInfo.getAdUnitId();
    }
}
