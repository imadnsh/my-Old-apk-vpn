package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C5980l0;
import com.vungle.ads.internal.C6001m0;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6256s1;
import com.vungle.ads.internal.EnumC5949h;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/vungle/ads/BannerAd;", "Lcom/vungle/ads/BaseAd;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/VungleAdSize;", C5126m4.i.f35945R, "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/VungleAdSize;)V", "Lcom/vungle/ads/BannerAdSize;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/BannerAdSize;)V", "getAdViewSize", "()Lcom/vungle/ads/VungleAdSize;", "Lcom/vungle/ads/internal/m0;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/m0;", "constructAdInternal", "LTi2;", "finishAd", "()V", "Lcom/vungle/ads/BannerView;", "getBannerView", "()Lcom/vungle/ads/BannerView;", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BannerAd extends BaseAd {

    /* renamed from: t */
    public final VungleAdSize f41414t;

    /* renamed from: u */
    public BannerView f41415u;

    /* renamed from: v */
    public final C5980l0 f41416v;

    @Metadata(m32051k = 3, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerAdSize.values().length];
            iArr[BannerAdSize.BANNER.ordinal()] = 1;
            iArr[BannerAdSize.BANNER_SHORT.ordinal()] = 2;
            iArr[BannerAdSize.BANNER_LEADERBOARD.ordinal()] = 3;
            iArr[BannerAdSize.VUNGLE_MREC.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BannerAd(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) {
        super(context, str, adConfig);
        this.f41414t = vungleAdSize;
        AnalyticsClient.INSTANCE.m27570a(new C6003m2(Sdk.SDKMetric.SDKMetricType.DEPRECATED_API_USED), getLogEntry(), "BannerAd is deprecated");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.f41416v = ((C6001m0) adInternal$vungle_ads_release).m27868a(new InterfaceC6206b() { // from class: com.vungle.ads.BannerAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdClick(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onAdClick$1(BannerAd.this));
                BannerAd.this.getDisplayToClickMetric().mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 displayToClickMetric = BannerAd.this.getDisplayToClickMetric();
                analyticsClient.m27573a(displayToClickMetric, BannerAd.this.getLogEntry(), displayToClickMetric.f41827b);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdEnd(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onAdEnd$1(BannerAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdImpression(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onAdImpression$1(BannerAd.this));
                BannerAd.this.getPresentToDisplayMetric().mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 presentToDisplayMetric = BannerAd.this.getPresentToDisplayMetric();
                analyticsClient.m27573a(presentToDisplayMetric, BannerAd.this.getLogEntry(), presentToDisplayMetric.f41827b);
                BannerAd.this.getDisplayToClickMetric().mo28077e();
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdLeftApplication(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onAdLeftApplication$1(BannerAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdRewarded(String id) {
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdStart(String id) {
                C6269j signalManager$vungle_ads_release = BannerAd.this.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.f42560h.f42540f++;
                }
                BannerAd.this.getAdInternal$vungle_ads_release().f42623l.mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 c6256s1 = BannerAd.this.getAdInternal$vungle_ads_release().f42623l;
                analyticsClient.m27573a(c6256s1, BannerAd.this.getLogEntry(), c6256s1.f41827b);
                BannerAd.this.getPresentToDisplayMetric().mo28077e();
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onAdStart$1(BannerAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onFailure(VungleError error) {
                AbstractC10379bz0.m10865q(error, "error");
                BannerAd.this.getShowToFailMetric().mo28076d();
                AnalyticsClient.INSTANCE.m27573a(BannerAd.this.getShowToFailMetric(), BannerAd.this.getLogEntry(), String.valueOf(error.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String()));
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BannerAd$adPlayCallback$1$onFailure$1(BannerAd.this, error));
            }
        });
    }

    public final void finishAd() {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new BannerAd$finishAd$1(this));
    }

    public final VungleAdSize getAdViewSize() {
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        return ((C6001m0) adInternal$vungle_ads_release).m27870k();
    }

    public final BannerView getBannerView() {
        C6124w3 c6124w3;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.m27563a(analyticsClient, new C6003m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        BannerView bannerView = this.f41415u;
        if (bannerView != null) {
            return bannerView;
        }
        getAdInternal$vungle_ads_release().f42622k.mo28077e();
        VungleError m28390a = getAdInternal$vungle_ads_release().m28390a(true);
        if (m28390a != null) {
            if (getAdInternal$vungle_ads_release().m28395a(m28390a.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String())) {
                getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41823g);
            }
            Handler handler = AbstractC6340a0.f42746a;
            AbstractC6340a0.m28500a(new BannerAd$getBannerView$1(this, m28390a));
            return null;
        }
        C6071m0 c6071m0 = getAdInternal$vungle_ads_release().f42614c;
        if (c6071m0 == null || (c6124w3 = getAdInternal$vungle_ads_release().f42615d) == null) {
            return null;
        }
        getAdInternal$vungle_ads_release().m28391a();
        try {
            try {
                this.f41415u = new BannerView(getContext(), c6124w3, c6071m0, getAdViewSize(), getAdConfig(), this.f41416v);
                getResponseToShowMetric().mo28076d();
                C6256s1 responseToShowMetric = getResponseToShowMetric();
                analyticsClient.m27573a(responseToShowMetric, getLogEntry(), responseToShowMetric.f41827b);
                getAdInternal$vungle_ads_release().f42622k.mo28076d();
                C6256s1 c6256s1 = getAdInternal$vungle_ads_release().f42622k;
                analyticsClient.m27573a(c6256s1, getLogEntry(), c6256s1.f41827b);
                getAdInternal$vungle_ads_release().f42623l.mo28077e();
                return this.f41415u;
            } catch (InstantiationException e) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("BannerAd", "Can not create banner view: " + e.getMessage(), e);
                getResponseToShowMetric().mo28076d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                C6256s1 responseToShowMetric2 = getResponseToShowMetric();
                analyticsClient2.m27573a(responseToShowMetric2, getLogEntry(), responseToShowMetric2.f41827b);
                return null;
            }
        } catch (Throwable th) {
            getResponseToShowMetric().mo28076d();
            AnalyticsClient analyticsClient3 = AnalyticsClient.INSTANCE;
            C6256s1 responseToShowMetric3 = getResponseToShowMetric();
            analyticsClient3.m27573a(responseToShowMetric3, getLogEntry(), responseToShowMetric3.f41827b);
            throw th;
        }
    }

    @Override // com.vungle.ads.BaseAd
    public C6001m0 constructAdInternal$vungle_ads_release(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C6001m0(context, this.f41414t);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerAd(Context context, String str, VungleAdSize vungleAdSize) {
        this(context, str, vungleAdSize, new AdConfig());
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(vungleAdSize, C5126m4.i.f35945R);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @p000.InterfaceC7607lR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BannerAd(android.content.Context r2, java.lang.String r3, com.vungle.ads.BannerAdSize r4) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            java.lang.String r0 = "placementId"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            java.lang.String r0 = "adSize"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            com.vungle.ads.VungleAdSize$Companion r0 = com.vungle.ads.VungleAdSize.INSTANCE
            int[] r0 = com.vungle.ads.BannerAd.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L34
            r0 = 2
            if (r4 == r0) goto L31
            r0 = 3
            if (r4 == r0) goto L2e
            r0 = 4
            if (r4 != r0) goto L28
            com.vungle.ads.VungleAdSize r4 = com.vungle.ads.VungleAdSize.MREC
            goto L36
        L28:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L2e:
            com.vungle.ads.VungleAdSize r4 = com.vungle.ads.VungleAdSize.BANNER_LEADERBOARD
            goto L36
        L31:
            com.vungle.ads.VungleAdSize r4 = com.vungle.ads.VungleAdSize.BANNER_SHORT
            goto L36
        L34:
            com.vungle.ads.VungleAdSize r4 = com.vungle.ads.VungleAdSize.BANNER
        L36:
            com.vungle.ads.AdConfig r0 = new com.vungle.ads.AdConfig
            r0.<init>()
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.BannerAd.<init>(android.content.Context, java.lang.String, com.vungle.ads.BannerAdSize):void");
    }
}
