package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ງ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4301 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4170 f32456;

    public C4301(C4170 c4170) {
        this.f32456 = c4170;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        this.f32456.getClass();
        AdManagerAdView adManagerAdView = (AdManagerAdView) AbstractC4639.m20936(arrayList, 0, AdManagerAdView.class);
        this.f32456.getClass();
        adManagerAdView.setAdListener((AdListener) AbstractC4639.m20936(arrayList, 1, AdListener.class));
        return null;
    }
}
