package com.vungle.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.ironsource.C5216o9;
import com.ironsource.C5383v8;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C5943f1;
import com.vungle.ads.internal.C5976k0;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6256s1;
import com.vungle.ads.internal.EnumC5949h;
import com.vungle.ads.internal.InterfaceC5864c1;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.omsdk.C6189d;
import com.vungle.ads.internal.omsdk.C6190e;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.C6338y;
import com.vungle.ads.internal.p022ui.view.C6330j;
import com.vungle.ads.internal.p022ui.view.InterfaceC6326f;
import com.vungle.ads.internal.p022ui.view.InterfaceC6328h;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import com.vungle.ads.internal.presenter.C6204a;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6344c0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.C6366y;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0011J\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u000e\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\fR$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0013\u0010<\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010%R\u0013\u0010>\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010%R(\u0010B\u001a\u0004\u0018\u00010\u00052\b\u0010?\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u0010%\"\u0004\bA\u0010\u0011R(\u0010E\u001a\u0004\u0018\u00010\u00052\b\u0010?\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010%\"\u0004\bD\u0010\u0011R\u0014\u0010I\u001a\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006Q²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u00020M8\nX\u008a\u0084\u0002²\u0006\f\u0010P\u001a\u00020O8\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/vungle/ads/VungleBannerView;", "Landroid/widget/RelativeLayout;", "Lcom/vungle/ads/VungleAdType;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/VungleAdSize;", C5126m4.i.f35945R, "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/VungleAdSize;)V", "getAdViewSize", "()Lcom/vungle/ads/VungleAdSize;", "LTi2;", "load", "()V", "adMarkup", "(Ljava/lang/String;)V", "Lcom/vungle/ads/VungleCSBData;", "csbData", "(Lcom/vungle/ads/VungleCSBData;)V", "", "getWinningPrice", "()D", "minBidToWin", "sendWinURL", "(D)V", "settlementPrice", "sendLossURL", "finishAd", "", C5383v8.f38077k, "setAdVisibility", "(Z)V", "a", "Ljava/lang/String;", "getPlacementId", "()Ljava/lang/String;", FutureC5932b.f41786b, "Lcom/vungle/ads/VungleAdSize;", "getAdSize", "Lcom/vungle/ads/BannerAdListener;", "d", "Lcom/vungle/ads/BannerAdListener;", "getAdListener", "()Lcom/vungle/ads/BannerAdListener;", "setAdListener", "(Lcom/vungle/ads/BannerAdListener;)V", "adListener", "Lcom/vungle/ads/internal/f1;", "q", "Lkotlin/Lazy;", "getImpressionTracker", "()Lcom/vungle/ads/internal/f1;", "impressionTracker", "Lcom/vungle/ads/AdConfig;", "getAdConfig", "()Lcom/vungle/ads/AdConfig;", "adConfig", "getCreativeId", C5216o9.f36920s, "getEventId", "eventId", "value", "getAdapterAdFormat", "setAdapterAdFormat", "adapterAdFormat", "getMediationPartnerName", "setMediationPartnerName", "mediationPartnerName", "Lcom/vungle/ads/internal/util/u;", "getLogEntry$vungle_ads_release", "()Lcom/vungle/ads/internal/util/u;", "logEntry", "Companion", "Lcom/vungle/ads/internal/executor/a;", "executors", "Lcom/vungle/ads/internal/omsdk/d;", "omTrackerFactory", "Lcom/vungle/ads/internal/platform/f;", "platform", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VungleBannerView extends RelativeLayout implements VungleAdType {

    /* renamed from: a, reason: from kotlin metadata */
    public final String placementId;

    /* renamed from: b, reason: from kotlin metadata */
    public final VungleAdSize adSize;

    /* renamed from: c */
    public final C6366y f41531c;

    /* renamed from: d, reason: from kotlin metadata */
    public BannerAdListener adListener;

    /* renamed from: e */
    public final C5976k0 f41533e;

    /* renamed from: f */
    public int f41534f;

    /* renamed from: g */
    public int f41535g;

    /* renamed from: h */
    public C6330j f41536h;

    /* renamed from: i */
    public C6235u f41537i;

    /* renamed from: j */
    public C6338y f41538j;

    /* renamed from: k */
    public boolean f41539k;

    /* renamed from: l */
    public final AtomicBoolean f41540l;

    /* renamed from: m */
    public final AtomicBoolean f41541m;

    /* renamed from: n */
    public final AtomicBoolean f41542n;

    /* renamed from: o */
    public final AtomicBoolean f41543o;

    /* renamed from: p */
    public final AtomicBoolean f41544p;

    /* renamed from: q, reason: from kotlin metadata */
    public final Lazy impressionTracker;

    /* renamed from: r */
    public boolean f41546r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleBannerView(Context context, String str, VungleAdSize vungleAdSize) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(vungleAdSize, C5126m4.i.f35945R);
        this.placementId = str;
        this.adSize = vungleAdSize;
        this.f41531c = new C6366y();
        C5976k0 c5976k0 = new C5976k0(context, str, vungleAdSize, new AdConfig());
        this.f41533e = c5976k0;
        this.f41540l = new AtomicBoolean(false);
        this.f41541m = new AtomicBoolean(false);
        this.f41542n = new AtomicBoolean(false);
        this.f41543o = new AtomicBoolean(false);
        this.f41544p = new AtomicBoolean(false);
        this.impressionTracker = AbstractC13019s81.m34078U(VungleBannerView$impressionTracker$2.INSTANCE);
        c5976k0.setAdListener(new BannerAdListener() { // from class: com.vungle.ads.VungleBannerView.1
            @Override // com.vungle.ads.BaseAdListener
            public void onAdClicked(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdClicked(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdEnd(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdEnd(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToLoad(BaseAd baseAd, VungleError adError) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                AbstractC10379bz0.m10865q(adError, "adError");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToLoad(baseAd, adError);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToPlay(BaseAd baseAd, VungleError adError) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                AbstractC10379bz0.m10865q(adError, "adError");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToPlay(baseAd, adError);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdImpression(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdImpression(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLeftApplication(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdLeftApplication(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLoaded(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                VungleBannerView.access$onBannerAdLoaded(VungleBannerView.this, baseAd);
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdStart(BaseAd baseAd) {
                AbstractC10379bz0.m10865q(baseAd, "baseAd");
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdStart(baseAd);
                }
            }
        });
    }

    public static final void access$checkHardwareAcceleration(VungleBannerView vungleBannerView) {
        vungleBannerView.getClass();
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("hardwareAccelerated = ");
        m17298a.append(vungleBannerView.isHardwareAccelerated());
        AbstractC6363v.m28589c("VungleBannerView", m17298a.toString());
        if (vungleBannerView.isHardwareAccelerated()) {
            return;
        }
        AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, vungleBannerView.f41533e.getLogEntry(), null, 10);
    }

    public static final void access$finishAdInternal(VungleBannerView vungleBannerView, boolean z) {
        if (vungleBannerView.f41540l.get()) {
            return;
        }
        vungleBannerView.f41540l.set(true);
        int i = (z ? 4 : 0) | 2;
        C6235u c6235u = vungleBannerView.f41537i;
        if (c6235u != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MRAIDPresenter", "stop()");
            c6235u.f42440a.m28452b();
            c6235u.f42443d.m28487b(false);
        }
        C6235u c6235u2 = vungleBannerView.f41537i;
        if (c6235u2 != null) {
            c6235u2.m28261a(i);
        }
        vungleBannerView.getImpressionTracker().m27793a();
        try {
            ViewParent parent = vungleBannerView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(vungleBannerView);
            }
            vungleBannerView.removeAllViews();
        } catch (Exception e) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("VungleBannerView", "Removing webView error: " + e);
        }
    }

    public static final void access$logViewInvisibleOnPlay(VungleBannerView vungleBannerView) {
        if (vungleBannerView.f41544p.getAndSet(true)) {
            return;
        }
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("ImpressionTracker checked the banner view invisible on play, log AD_VISIBILITY_INVISIBLE. ");
        m17298a.append(vungleBannerView.hashCode());
        AbstractC6363v.m28583a("VungleBannerView", m17298a.toString());
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        c6003m2.f41936c = 1L;
        AnalyticsClient.m27563a(analyticsClient, c6003m2, vungleBannerView.f41533e.getLogEntry(), 4);
    }

    public static final void access$logViewVisibleOnPlay(VungleBannerView vungleBannerView) {
        long j = vungleBannerView.f41544p.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        c6003m2.f41936c = Long.valueOf(j);
        AnalyticsClient.m27563a(analyticsClient, c6003m2, vungleBannerView.f41533e.getLogEntry(), 4);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("VungleBannerView", "Log metric AD_VISIBILITY: " + j);
    }

    public static final void access$onBannerAdLoaded(VungleBannerView vungleBannerView, BaseAd baseAd) {
        vungleBannerView.getClass();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.m27563a(analyticsClient, new C6003m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), vungleBannerView.f41533e.getLogEntry(), 4);
        vungleBannerView.f41533e.getResponseToShowMetric().mo28076d();
        C6256s1 responseToShowMetric = vungleBannerView.f41533e.getResponseToShowMetric();
        analyticsClient.m27573a(responseToShowMetric, vungleBannerView.f41533e.getLogEntry(), responseToShowMetric.f41827b);
        vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42622k.mo28077e();
        vungleBannerView.f41533e.getShowToCloseMetric().mo28077e();
        vungleBannerView.f41533e.getShowToFailMetric().mo28077e();
        VungleError m28390a = vungleBannerView.f41533e.getAdInternal$vungle_ads_release().m28390a(true);
        if (m28390a != null) {
            if (vungleBannerView.f41533e.getAdInternal$vungle_ads_release().m28395a(m28390a.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String())) {
                vungleBannerView.f41533e.getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41823g);
            }
            BannerAdListener bannerAdListener = vungleBannerView.adListener;
            if (bannerAdListener != null) {
                bannerAdListener.onAdFailedToPlay(baseAd, m28390a);
                return;
            }
            return;
        }
        C6071m0 c6071m0 = vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42614c;
        C6124w3 c6124w3 = vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42615d;
        if (c6071m0 == null || c6124w3 == null) {
            BannerAdListener bannerAdListener2 = vungleBannerView.adListener;
            if (bannerAdListener2 != null) {
                bannerAdListener2.onAdFailedToPlay(baseAd, new AdNotLoadedCantPlay("Ad or Placement is null").setLogEntry$vungle_ads_release(vungleBannerView.f41533e.getLogEntry()).logError$vungle_ads_release());
                return;
            }
            return;
        }
        vungleBannerView.f41533e.getAdInternal$vungle_ads_release().m28391a();
        vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42622k.mo28076d();
        C6256s1 c6256s1 = vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42622k;
        analyticsClient.m27573a(c6256s1, vungleBannerView.f41533e.getLogEntry(), c6256s1.f41827b);
        vungleBannerView.f41533e.getAdInternal$vungle_ads_release().f42623l.mo28077e();
        try {
            vungleBannerView.m27558a(c6071m0, c6124w3, vungleBannerView.getAdViewSize());
            vungleBannerView.f41542n.set(true);
            BannerAdListener bannerAdListener3 = vungleBannerView.adListener;
            if (bannerAdListener3 != null) {
                bannerAdListener3.onAdLoaded(baseAd);
            }
            vungleBannerView.m27557a();
        } catch (InstantiationException unused) {
        }
    }

    private final C5943f1 getImpressionTracker() {
        return (C5943f1) this.impressionTracker.getValue();
    }

    public static /* synthetic */ void load$default(VungleBannerView vungleBannerView, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        vungleBannerView.load(str);
    }

    public static /* synthetic */ void sendLossURL$default(VungleBannerView vungleBannerView, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        vungleBannerView.sendLossURL(d);
    }

    public static /* synthetic */ void sendWinURL$default(VungleBannerView vungleBannerView, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        vungleBannerView.sendWinURL(d);
    }

    private final void setAdVisibility(boolean isVisible) {
        C6235u c6235u;
        if (!this.f41539k || this.f41540l.get() || (c6235u = this.f41537i) == null) {
            return;
        }
        c6235u.f42443d.m28487b(isVisible);
    }

    /* renamed from: a */
    public final void m27557a() {
        if (this.f41540l.get()) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("VungleBannerView", "renderAd() - destroyed");
            return;
        }
        if (!this.f41542n.get()) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("VungleBannerView", "renderAd() - not ready: not downloaded.");
            return;
        }
        if (!this.f41543o.get()) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("VungleBannerView", "renderAd() - not ready: not attached.");
            return;
        }
        if (!this.f41541m.getAndSet(true)) {
            C6235u c6235u = this.f41537i;
            if (c6235u != null) {
                c6235u.m28279i();
            }
            getImpressionTracker().m27795a(this, new InterfaceC5864c1() { // from class: com.vungle.ads.VungleBannerView$renderAd$1
                @Override // com.vungle.ads.internal.InterfaceC5864c1
                public void onImpression(View view) {
                    C6235u c6235u2;
                    boolean z4 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("VungleBannerView", "ImpressionTracker checked the banner view become visible.");
                    VungleBannerView.this.f41539k = true;
                    VungleBannerView.access$logViewVisibleOnPlay(VungleBannerView.this);
                    VungleBannerView.access$checkHardwareAcceleration(VungleBannerView.this);
                    c6235u2 = VungleBannerView.this.f41537i;
                    if (c6235u2 != null) {
                        AbstractC6363v.m28583a("MRAIDPresenter", "start()");
                        c6235u2.f42440a.m28454d();
                        c6235u2.f42443d.m28487b(true);
                    }
                }

                @Override // com.vungle.ads.internal.InterfaceC5864c1
                public void onViewInvisible(View view) {
                    VungleBannerView.access$logViewInvisibleOnPlay(VungleBannerView.this);
                }
            });
        }
        C6330j c6330j = this.f41536h;
        if (c6330j != null && !AbstractC10379bz0.m10859k(c6330j.getParent(), this)) {
            ViewParent parent = c6330j.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(c6330j);
            }
            addView(c6330j, this.f41534f, this.f41535g);
        }
        C6338y c6338y = this.f41538j;
        if (c6338y != null && !AbstractC10379bz0.m10859k(c6338y.getParent(), this)) {
            ViewParent parent2 = c6338y.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(c6338y);
            }
            addView(c6338y, this.f41534f, this.f41535g);
            c6338y.bringToFront();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.f41535g;
            layoutParams.width = this.f41534f;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void finishAd() {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new VungleBannerView$finishAd$1(this));
    }

    public final AdConfig getAdConfig() {
        return this.f41533e.getAdConfig();
    }

    public final BannerAdListener getAdListener() {
        return this.adListener;
    }

    public final VungleAdSize getAdSize() {
        return this.adSize;
    }

    public final VungleAdSize getAdViewSize() {
        return this.f41533e.getAdViewSize();
    }

    @Override // com.vungle.ads.VungleAdType
    public String getAdapterAdFormat() {
        return this.f41533e.getAdapterAdFormat();
    }

    public final String getCreativeId() {
        return this.f41533e.getCom.ironsource.o9.s java.lang.String();
    }

    public final String getEventId() {
        return this.f41533e.getEventId();
    }

    public final C6362u getLogEntry$vungle_ads_release() {
        return this.f41533e.getLogEntry();
    }

    @Override // com.vungle.ads.VungleAdType
    public String getMediationPartnerName() {
        return this.f41533e.getMediationPartnerName();
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final double getWinningPrice() {
        return this.f41533e.getWinningPrice();
    }

    public final void load() {
        this.f41533e.load();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("onAttachedToWindow(): ");
        m17298a.append(hashCode());
        AbstractC6363v.m28583a("VungleBannerView", m17298a.toString());
        this.f41543o.set(true);
        if (this.f41533e.getAdInternal$vungle_ads_release().f42615d != null) {
            try {
                if (!this.f41546r) {
                    getContext().registerReceiver(this.f41531c, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                    this.f41546r = true;
                    AbstractC6363v.m28583a("VungleBannerView", "registerReceiver(): " + this.f41531c.hashCode());
                }
            } catch (Exception e) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("registerReceiver error: ");
                m17298a2.append(e.getLocalizedMessage());
                AbstractC6363v.m28588b("VungleBannerView", m17298a2.toString());
            }
        }
        m27557a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("onDetachedFromWindow(): ");
        m17298a.append(hashCode());
        AbstractC6363v.m28583a("VungleBannerView", m17298a.toString());
        this.f41543o.set(false);
        if (this.f41533e.getAdInternal$vungle_ads_release().f42615d != null) {
            try {
                if (this.f41546r) {
                    getContext().unregisterReceiver(this.f41531c);
                    this.f41546r = false;
                }
            } catch (Exception e) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("unregisterReceiver error: ");
                m17298a2.append(e.getLocalizedMessage());
                AbstractC6363v.m28588b("VungleBannerView", m17298a2.toString());
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }

    public final void sendLossURL() {
        sendLossURL$default(this, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1, null);
    }

    public final void sendWinURL() {
        sendWinURL$default(this, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1, null);
    }

    public final void setAdListener(BannerAdListener bannerAdListener) {
        this.adListener = bannerAdListener;
    }

    @Override // com.vungle.ads.VungleAdType
    public void setAdapterAdFormat(String str) {
        this.f41533e.setAdapterAdFormat(str);
    }

    @Override // com.vungle.ads.VungleAdType
    public void setMediationPartnerName(String str) {
        this.f41533e.setMediationPartnerName(str);
    }

    public final void load(String adMarkup) {
        this.f41533e.load(adMarkup);
    }

    public final void sendLossURL(double settlementPrice) {
        this.f41533e.sendLossURL(settlementPrice);
    }

    public final void sendWinURL(double minBidToWin) {
        this.f41533e.sendWinURL(minBidToWin);
    }

    public final void load(VungleCSBData csbData) {
        AbstractC10379bz0.m10865q(csbData, "csbData");
        this.f41533e.load(csbData);
    }

    /* renamed from: a */
    public final void m27558a(C6071m0 c6071m0, C6124w3 c6124w3, VungleAdSize vungleAdSize) {
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "context");
        this.f41535g = AbstractC6344c0.m28510a(context, vungleAdSize.getHeight());
        Context context2 = getContext();
        AbstractC10379bz0.m10864p(context2, "context");
        this.f41534f = AbstractC6344c0.m28510a(context2, vungleAdSize.getWidth());
        C6204a c6204a = new C6204a(this.f41533e.m27824a(), this.f41533e.getAdInternal$vungle_ads_release().m28401f());
        try {
            Context context3 = getContext();
            AbstractC10379bz0.m10864p(context3, "context");
            C6330j c6330j = new C6330j(context3, c6071m0.m27955h());
            this.f41536h = c6330j;
            c6330j.setCloseDelegate(new InterfaceC6326f() { // from class: com.vungle.ads.VungleBannerView$willPresentAdView$1
                @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6326f
                public void close() {
                    VungleBannerView.access$finishAdInternal(VungleBannerView.this, false);
                }
            });
            c6330j.setOnViewTouchListener(new InterfaceC6328h() { // from class: com.vungle.ads.VungleBannerView$willPresentAdView$2
                @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6328h
                public boolean onTouch(MotionEvent event) {
                    C6235u c6235u;
                    c6235u = VungleBannerView.this.f41537i;
                    if (c6235u == null) {
                        return false;
                    }
                    c6235u.m28262a(event);
                    return false;
                }
            });
            Context context4 = getContext();
            AbstractC10379bz0.m10864p(context4, "context");
            OM0 om0 = OM0.f10861a;
            Lazy m34079V = AbstractC13019s81.m34079V(om0, new VungleBannerView$willPresentAdView$$inlined$inject$1(context4));
            Context context5 = getContext();
            AbstractC10379bz0.m10864p(context5, "context");
            C6189d c6189d = (C6189d) AbstractC13019s81.m34079V(om0, new VungleBannerView$willPresentAdView$$inlined$inject$2(context5)).getValue();
            boolean m27973z = c6071m0.m27973z();
            c6189d.getClass();
            C6190e m28180a = C6189d.m28180a(m27973z);
            Context context6 = getContext();
            AbstractC10379bz0.m10864p(context6, "context");
            Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new VungleBannerView$willPresentAdView$$inlined$inject$3(context6));
            C5940j m27776f = ((C5934d) ((InterfaceC5931a) m34079V.getValue())).m27776f();
            ReentrantLock reentrantLock = AbstractC6225k0.f42425a;
            C6337x m28248a = AbstractC6225k0.m28248a(c6071m0, c6124w3, m27776f, (InterfaceC6202f) m34079V2.getValue());
            this.f41531c.m28592a(m28248a);
            m28248a.m28479a(m28180a);
            C6235u c6235u = new C6235u(c6330j, c6071m0, c6124w3, m28248a, ((C5934d) ((InterfaceC5931a) m34079V.getValue())).m27774d(), m28180a, (InterfaceC6202f) m34079V2.getValue());
            c6235u.m28264a(c6204a);
            this.f41537i = c6235u;
            String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                Context context7 = getContext();
                AbstractC10379bz0.m10864p(context7, "context");
                this.f41538j = new C6338y(context7, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            c6204a.m28226a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.f41533e.getLogEntry()).logError$vungle_ads_release(), this.placementId);
            throw e;
        }
    }
}
