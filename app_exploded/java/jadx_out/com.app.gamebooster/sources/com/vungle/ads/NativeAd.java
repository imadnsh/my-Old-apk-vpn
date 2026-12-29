package com.vungle.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.C6256s1;
import com.vungle.ads.internal.EnumC5949h;
import com.vungle.ads.internal.p022ui.view.C6331k;
import com.vungle.ads.internal.p022ui.view.MediaView;
import com.vungle.ads.internal.presenter.C6207b0;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.nativead.NativeVideoOptions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Ti2;
import p000.Uv2;
import p000.ViewOnClickListenerC7924pv;

@Metadata(m32049d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 B2\u00020\u0001:\u0002CBB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0017¢\u0006\u0004\b#\u0010\u0019J7\u0010,\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010'2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020 ¢\u0006\u0004\b.\u0010\"R(\u00107\u001a\u00020/8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\"\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0011\u0010A\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006D"}, m32050d2 = {"Lcom/vungle/ads/NativeAd;", "Lcom/vungle/ads/BaseAd;", "Landroid/content/Context;", "context", "", "placementId", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/vungle/ads/internal/r1;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/r1;", "constructAdInternal", "adOptionsPositionMeta$vungle_ads_release", "()Ljava/lang/String;", "adOptionsPositionMeta", "getAppIcon", "getAdTitle", "getAdBodyText", "getAdCallToActionText", "", "getAdStarRating", "()Ljava/lang/Double;", "getAdSponsoredText", "", "hasCallToAction", "()Z", "", "getMediaAspectRatio", "()F", "Lcom/vungle/ads/internal/ui/view/MediaView;", "getMediaView", "()Lcom/vungle/ads/internal/ui/view/MediaView;", "LTi2;", "unregisterView", "()V", "hasVideoContent", "Landroid/widget/FrameLayout;", "rootView", "mediaView", "Landroid/widget/ImageView;", "adIconView", "", "Landroid/view/View;", "clickableViews", "registerViewForInteraction", "(Landroid/widget/FrameLayout;Lcom/vungle/ads/internal/ui/view/MediaView;Landroid/widget/ImageView;Ljava/util/Collection;)V", "performCTA", "", "y", "I", "getAdOptionsPosition", "()I", "setAdOptionsPosition", "(I)V", "getAdOptionsPosition$annotations", "adOptionsPosition", "Lcom/vungle/ads/internal/n2;", "B", "Lcom/vungle/ads/internal/n2;", "getNativeDisplayDurationMetric$vungle_ads_release", "()Lcom/vungle/ads/internal/n2;", "nativeDisplayDurationMetric", "Lcom/vungle/ads/nativead/NativeVideoOptions;", "getVideoOptions", "()Lcom/vungle/ads/nativead/NativeVideoOptions;", "videoOptions", "Companion", "AdOptionsPosition", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NativeAd extends BaseAd {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;

    /* renamed from: A */
    public int f41486A;

    /* renamed from: B, reason: from kotlin metadata */
    public final C6143n2 nativeDisplayDurationMetric;

    /* renamed from: C */
    public final AtomicBoolean f41488C;

    /* renamed from: D */
    public final NativeAd$adPlayCallback$1 f41489D;

    /* renamed from: t */
    public ImageView f41490t;

    /* renamed from: u */
    public MediaView f41491u;

    /* renamed from: v */
    public FrameLayout f41492v;

    /* renamed from: w */
    public Collection f41493w;

    /* renamed from: x */
    public C6331k f41494x;

    /* renamed from: y, reason: from kotlin metadata */
    public int adOptionsPosition;

    /* renamed from: z */
    public final C6252r1 f41496z;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m32050d2 = {"Lcom/vungle/ads/NativeAd$AdOptionsPosition;", "", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public @interface AdOptionsPosition {
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.vungle.ads.NativeAd$adPlayCallback$1] */
    public NativeAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        this.adOptionsPosition = 1;
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.NativeAdInternal");
        this.f41496z = (C6252r1) adInternal$vungle_ads_release;
        this.nativeDisplayDurationMetric = new C6143n2(Sdk.SDKMetric.SDKMetricType.NATIVE_AD_DISPLAY_DURATION);
        this.f41488C = new AtomicBoolean(false);
        this.f41489D = new InterfaceC6206b() { // from class: com.vungle.ads.NativeAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdClick(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onAdClick$1(NativeAd.this));
                NativeAd.this.getDisplayToClickMetric().mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 displayToClickMetric = NativeAd.this.getDisplayToClickMetric();
                analyticsClient.m27573a(displayToClickMetric, NativeAd.this.getLogEntry(), displayToClickMetric.f41827b);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdEnd(String id) {
                if (NativeAd.this.getAdInternal$vungle_ads_release().m28404i()) {
                    NativeAd.this.getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41819c);
                }
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onAdEnd$1(NativeAd.this));
                NativeAd.this.getShowToCloseMetric().mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 showToCloseMetric = NativeAd.this.getShowToCloseMetric();
                analyticsClient.m27573a(showToCloseMetric, NativeAd.this.getLogEntry(), showToCloseMetric.f41827b);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdImpression(String id) {
                NativeAd.this.getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41821e);
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onAdImpression$1(NativeAd.this));
                NativeAd.this.getPresentToDisplayMetric().mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 presentToDisplayMetric = NativeAd.this.getPresentToDisplayMetric();
                analyticsClient.m27573a(presentToDisplayMetric, NativeAd.this.getLogEntry(), presentToDisplayMetric.f41827b);
                NativeAd.this.getDisplayToClickMetric().mo28077e();
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdLeftApplication(String id) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onAdLeftApplication$1(NativeAd.this));
                AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, NativeAd.this.getLeaveApplicationMetric(), NativeAd.this.getLogEntry(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdRewarded(String id) {
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onAdStart(String id) {
                NativeAd.this.getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41820d);
                C6269j signalManager$vungle_ads_release = NativeAd.this.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.f42560h.f42540f++;
                }
                NativeAd.this.getAdInternal$vungle_ads_release().f42623l.mo28076d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6256s1 c6256s1 = NativeAd.this.getAdInternal$vungle_ads_release().f42623l;
                analyticsClient.m27573a(c6256s1, NativeAd.this.getLogEntry(), c6256s1.f41827b);
                NativeAd.this.getPresentToDisplayMetric().mo28077e();
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onAdStart$1(NativeAd.this));
            }

            @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
            public void onFailure(VungleError error) {
                AbstractC10379bz0.m10865q(error, "error");
                NativeAd.this.getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41823g);
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new NativeAd$adPlayCallback$1$onFailure$1(NativeAd.this, error));
                NativeAd.this.getShowToFailMetric().mo28076d();
                AnalyticsClient.INSTANCE.m27573a(NativeAd.this.getShowToFailMetric(), NativeAd.this.getLogEntry(), error.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String() + '-' + error.getErrorMessage());
            }
        };
    }

    /* renamed from: a */
    public static final void m27556a(NativeAd nativeAd, View view) {
        AbstractC10379bz0.m10865q(nativeAd, "this$0");
        nativeAd.f41496z.m28320w();
    }

    @AdOptionsPosition
    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    public final String adOptionsPositionMeta$vungle_ads_release() {
        int i = this.adOptionsPosition;
        return i != 0 ? i != 2 ? i != 3 ? "top_right" : "bottom_right" : "bottom_left" : "top_left";
    }

    public final String getAdBodyText() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_DESCRIPTION")) == null) ? "" : str;
    }

    public final String getAdCallToActionText() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_TEXT")) == null) ? "" : str;
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    public final String getAdSponsoredText() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("SPONSORED_BY")) == null) ? "" : str;
    }

    public final Double getAdStarRating() {
        return this.f41496z.m28310m();
    }

    public final String getAdTitle() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_NAME")) == null) ? "" : str;
    }

    public final String getAppIcon() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_ICON")) == null) ? "" : str;
    }

    public final float getMediaAspectRatio() {
        return this.f41496z.f42516z;
    }

    /* renamed from: getMediaView, reason: from getter */
    public final MediaView getF41491u() {
        return this.f41491u;
    }

    /* renamed from: getNativeDisplayDurationMetric$vungle_ads_release, reason: from getter */
    public final C6143n2 getNativeDisplayDurationMetric() {
        return this.nativeDisplayDurationMetric;
    }

    public final NativeVideoOptions getVideoOptions() {
        return this.f41496z.m28314q();
    }

    public final boolean hasCallToAction() {
        String str;
        LinkedHashMap linkedHashMap = this.f41496z.f42511u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
            str = "";
        }
        return str.length() > 0;
    }

    public final boolean hasVideoContent() {
        return this.f41496z.m28315r();
    }

    public final void performCTA() {
        String str;
        C6252r1 c6252r1 = this.f41496z;
        C6207b0 c6207b0 = c6252r1.f42510t;
        if (c6207b0 != null) {
            LinkedHashMap linkedHashMap = c6252r1.f42511u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
                str = "";
            }
            c6207b0.m28236a("download", (String) null, str);
        }
    }

    public final void registerViewForInteraction(FrameLayout rootView, MediaView mediaView, ImageView adIconView, Collection<? extends View> clickableViews) {
        AbstractC10379bz0.m10865q(rootView, "rootView");
        AbstractC10379bz0.m10865q(mediaView, "mediaView");
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("registerViewForInteraction ");
        m17298a.append(hashCode());
        AbstractC6363v.m28589c("NativeAd", m17298a.toString());
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API);
        StringBuilder m17298a2 = AbstractC3251l.m17298a("ad_options_position: ");
        m17298a2.append(adOptionsPositionMeta$vungle_ads_release());
        c6003m2.m27801a(m17298a2.toString());
        AnalyticsClient.m27563a(analyticsClient, c6003m2, getLogEntry(), 4);
        this.f41486A++;
        this.nativeDisplayDurationMetric.mo28077e();
        getResponseToShowMetric().mo28076d();
        AnalyticsClient.m27566a(analyticsClient, getResponseToShowMetric(), getLogEntry());
        getAdInternal$vungle_ads_release().m28402g().mo28077e();
        getShowToFailMetric().mo28077e();
        getShowToCloseMetric().mo28077e();
        if (getAdInternal$vungle_ads_release().m28404i()) {
            if (AbstractC10379bz0.m10859k(this.f41492v, rootView)) {
                AbstractC6363v.m28583a("NativeAd", "no-op when re-play it on the same root view");
                return;
            }
            unregisterView();
        }
        this.f41488C.set(false);
        VungleError m28390a = getAdInternal$vungle_ads_release().m28390a(true);
        if (m28390a != null) {
            StringBuilder m17298a3 = AbstractC3251l.m17298a("registerViewForInteraction can NOT play. ");
            m17298a3.append(hashCode());
            m17298a3.append(' ');
            m17298a3.append(m28390a);
            AbstractC6363v.m28589c("NativeAd", m17298a3.toString());
            if (getAdInternal$vungle_ads_release().m28395a(m28390a.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String())) {
                getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41823g);
            }
            BaseAdListener adListener = getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(this, m28390a);
                return;
            }
            return;
        }
        if (!this.f41496z.m28308k()) {
            VungleError logError$vungle_ads_release = new NativeAssetError("privacy icon or AI label is required to display.").setLogEntry$vungle_ads_release(getLogEntry()).logError$vungle_ads_release();
            getAdInternal$vungle_ads_release().m28392a(EnumC5949h.f41823g);
            BaseAdListener adListener2 = getAdListener();
            if (adListener2 != null) {
                adListener2.onAdFailedToPlay(this, logError$vungle_ads_release);
                return;
            }
            return;
        }
        this.f41492v = rootView;
        this.f41491u = mediaView;
        this.f41490t = adIconView;
        this.f41493w = clickableViews;
        this.f41496z.m28297a(mediaView);
        this.f41496z.m28298a(rootView, this.f41489D);
        if (this.f41494x == null) {
            this.f41494x = new C6331k(getContext());
        }
        if (clickableViews == null) {
            clickableViews = Uv2.m7483R(mediaView);
        }
        Iterator<T> it = clickableViews.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new ViewOnClickListenerC7924pv(this, 9));
        }
        C6331k c6331k = this.f41494x;
        if (c6331k != null) {
            c6331k.m28457a(rootView, this.adOptionsPosition, this.f41496z);
        }
        this.f41496z.m28302b(mediaView);
        mediaView.m28421a(this.f41496z);
        this.f41496z.m28303b(adIconView);
        this.f41496z.m28299a(rootView, getAdConfig().getWatermark$vungle_ads_release());
        getAdInternal$vungle_ads_release().m28402g().mo28076d();
        AnalyticsClient.m27566a(AnalyticsClient.INSTANCE, getAdInternal$vungle_ads_release().m28402g(), getLogEntry());
        getAdInternal$vungle_ads_release().m28403h().mo28077e();
    }

    public final void setAdOptionsPosition(int i) {
        this.adOptionsPosition = i;
    }

    public final void unregisterView() {
        Object m34972o;
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("unregisterView  ");
        m17298a.append(hashCode());
        AbstractC6363v.m28589c("NativeAd", m17298a.toString());
        if (this.f41488C.getAndSet(true)) {
            return;
        }
        this.nativeDisplayDurationMetric.mo28076d();
        this.nativeDisplayDurationMetric.m27801a(String.valueOf(this.f41486A));
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.nativeDisplayDurationMetric, getLogEntry(), 4);
        Collection collection = this.f41493w;
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(null);
            }
        }
        this.f41493w = null;
        this.f41492v = null;
        MediaView mediaView = this.f41491u;
        if (mediaView != null) {
            mediaView.m28420a();
        }
        this.f41491u = null;
        C6331k c6331k = this.f41494x;
        if (c6331k != null) {
            c6331k.m28456a();
        }
        this.f41494x = null;
        this.f41496z.m28309l();
        try {
            ImageView imageView = this.f41490t;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a2 = AbstractC3251l.m17298a("error msg: ");
            m17298a2.append(m31478a.getLocalizedMessage());
            AbstractC6363v.m28589c("NativeAd", m17298a2.toString());
        }
        ImageView imageView2 = this.f41490t;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        this.f41490t = null;
    }

    @Override // com.vungle.ads.BaseAd
    public C6252r1 constructAdInternal$vungle_ads_release(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C6252r1(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeAd(Context context, String str) {
        this(context, str, new AdConfig());
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
    }
}
