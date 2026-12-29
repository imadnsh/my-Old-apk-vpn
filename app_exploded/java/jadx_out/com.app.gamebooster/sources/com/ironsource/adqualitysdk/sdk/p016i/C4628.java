package com.ironsource.adqualitysdk.sdk.p016i;

import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ἲ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4628 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4512 f33613;

    public C4628(C4512 c4512) {
        this.f33613 = c4512;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4512 c4512 = this.f33613;
        AdView adView = (AdView) arrayList.get(0);
        AdListener adListener = (AdListener) arrayList.get(1);
        c4512.getClass();
        adView.setAdListener(adListener);
        return null;
    }
}
