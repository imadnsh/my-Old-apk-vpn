package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.ironsource.C5242pg;
import com.vungle.ads.internal.AbstractC5848a1;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6256s1;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.signals.C6272m;
import com.vungle.ads.internal.util.AbstractC6340a0;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/vungle/ads/BaseFullscreenAd;", "Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/FullscreenAd;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/AdConfig;", "adConfig", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "adMarkup", "LTi2;", "load", "(Ljava/lang/String;)V", "Lcom/vungle/ads/internal/model/m0;", "advertisement", "onAdLoaded$vungle_ads_release", "(Lcom/vungle/ads/internal/model/m0;)V", C5242pg.f37035j, "play", "(Landroid/content/Context;)V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class BaseFullscreenAd extends BaseAd implements FullscreenAd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFullscreenAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adConfig, "adConfig");
    }

    @Override // com.vungle.ads.BaseAd, com.vungle.ads.InterfaceC5841Ad
    public void load(String adMarkup) {
        setSignaledAd$vungle_ads_release(getSignalManager$vungle_ads_release().m28344a(getPlacementId()));
        super.load(adMarkup);
    }

    @Override // com.vungle.ads.BaseAd
    public void onAdLoaded$vungle_ads_release(C6071m0 advertisement) {
        AbstractC10379bz0.m10865q(advertisement, "advertisement");
        super.onAdLoaded$vungle_ads_release(advertisement);
        C6272m signaledAd = getSignaledAd();
        if (signaledAd == null) {
            return;
        }
        signaledAd.m28358a(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.vungle.ads.BaseFullscreenAd$play$2] */
    @Override // com.vungle.ads.FullscreenAd
    public void play(Context context) {
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.m27563a(analyticsClient, new C6003m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry(), 4);
        getResponseToShowMetric().mo28076d();
        AnalyticsClient.m27566a(analyticsClient, getResponseToShowMetric(), getLogEntry());
        getShowToFailMetric().mo28077e();
        getShowToCloseMetric().mo28077e();
        C6272m signaledAd = getSignaledAd();
        if (signaledAd != null) {
            signaledAd.f42574i = System.currentTimeMillis();
            signaledAd.f42571f = C6272m.m28355a(Long.valueOf(signaledAd.f42573h), signaledAd.f42574i);
            getSignalManager$vungle_ads_release().m28346a(context, signaledAd);
        }
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.FullscreenAdInternal");
        ((AbstractC5848a1) adInternal$vungle_ads_release).m27622a(context, new InterfaceC6206b() { // from class: com.vungle.ads.BaseFullscreenAd$play$2
            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdClick(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdClick$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getDisplayToClickMetric().mo28076d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                C6256s1 displayToClickMetric = BaseFullscreenAd.this.getDisplayToClickMetric();
                analyticsClient2.m27573a(displayToClickMetric, BaseFullscreenAd.this.getLogEntry(), displayToClickMetric.f41827b);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdEnd(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdEnd$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getShowToCloseMetric().mo28076d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                C6256s1 showToCloseMetric = BaseFullscreenAd.this.getShowToCloseMetric();
                analyticsClient2.m27573a(showToCloseMetric, BaseFullscreenAd.this.getLogEntry(), showToCloseMetric.f41827b);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdImpression(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdImpression$1(BaseFullscreenAd.this));
                BaseFullscreenAd.this.getPresentToDisplayMetric().mo28076d();
                AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
                C6256s1 presentToDisplayMetric = BaseFullscreenAd.this.getPresentToDisplayMetric();
                analyticsClient2.m27573a(presentToDisplayMetric, BaseFullscreenAd.this.getLogEntry(), presentToDisplayMetric.f41827b);
                BaseFullscreenAd.this.getDisplayToClickMetric().mo28077e();
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdLeftApplication(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdLeftApplication$1(BaseFullscreenAd.this));
                AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, BaseFullscreenAd.this.getLeaveApplicationMetric(), BaseFullscreenAd.this.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdRewarded(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdRewarded$1(BaseFullscreenAd.this));
                AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, BaseFullscreenAd.this.getRewardedMetric(), BaseFullscreenAd.this.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdStart(String id) {
                C6269j signalManager$vungle_ads_release = BaseFullscreenAd.this.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.f42560h.f42540f++;
                }
                BaseFullscreenAd.this.getPresentToDisplayMetric().mo28077e();
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onAdStart$1(BaseFullscreenAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onFailure(VungleError error) {
                AbstractC10379bz0.m10865q(error, "error");
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new BaseFullscreenAd$play$2$onFailure$1(BaseFullscreenAd.this, error));
                BaseFullscreenAd.this.getShowToFailMetric().mo28076d();
                AnalyticsClient.INSTANCE.m27573a(BaseFullscreenAd.this.getShowToFailMetric(), BaseFullscreenAd.this.getLogEntry(), error.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String() + '-' + error.getErrorMessage());
            }
        });
    }
}
