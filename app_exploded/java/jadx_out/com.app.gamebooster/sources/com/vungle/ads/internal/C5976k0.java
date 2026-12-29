package com.vungle.ads.internal;

import android.content.Context;
import com.ironsource.C5126m4;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleAdSize;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5976k0 extends BaseAd {

    /* renamed from: t */
    public final VungleAdSize f41874t;

    /* renamed from: u */
    public final C5980l0 f41875u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5976k0(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) {
        super(context, str, adConfig);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(vungleAdSize, C5126m4.i.f35945R);
        AbstractC10379bz0.m10865q(adConfig, "adConfig");
        this.f41874t = vungleAdSize;
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.f41875u = ((C6001m0) adInternal$vungle_ads_release).m27868a(new C5972j0(this));
    }

    /* renamed from: a */
    public final C5980l0 m27824a() {
        return this.f41875u;
    }

    @Override // com.vungle.ads.BaseAd
    public final AbstractC6295u constructAdInternal$vungle_ads_release(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C6001m0(context, this.f41874t);
    }

    public final VungleAdSize getAdViewSize() {
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        return ((C6001m0) adInternal$vungle_ads_release).m27870k();
    }
}
