package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ⅽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4667 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4170 f33715;

    public C4667(C4170 c4170) {
        this.f33715 = c4170;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        this.f33715.getClass();
        PublisherAdView publisherAdView = (PublisherAdView) AbstractC4639.m20936(arrayList, 0, PublisherAdView.class);
        this.f33715.getClass();
        publisherAdView.setAdListener((AdListener) AbstractC4639.m20936(arrayList, 1, AdListener.class));
        return null;
    }
}
