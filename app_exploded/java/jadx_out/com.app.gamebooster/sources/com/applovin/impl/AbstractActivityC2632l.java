package com.applovin.impl;

import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.C2642m;
import com.applovin.impl.C2838w;
import com.applovin.impl.mediation.debugger.p010ui.testmode.AdControlButton;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.ironsource.C5242pg;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.C5666h;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import p000.C0281EH;
import p000.DialogInterfaceOnDismissListenerC12329nw2;

/* renamed from: com.applovin.impl.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2632l extends AbstractActivityC2740r3 implements AdControlButton.InterfaceC2677a, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, C2838w.a {

    /* renamed from: a */
    private C2782l f24662a;

    /* renamed from: b */
    private C2689n f24663b;

    /* renamed from: c */
    private C2698n8 f24664c;

    /* renamed from: d */
    private C2642m f24665d;

    /* renamed from: e */
    private MaxAdView f24666e;

    /* renamed from: f */
    private MaxInterstitialAd f24667f;

    /* renamed from: g */
    private MaxAppOpenAd f24668g;

    /* renamed from: h */
    private MaxRewardedAd f24669h;

    /* renamed from: i */
    private MaxNativeAdView f24670i;

    /* renamed from: j */
    private MaxNativeAdLoader f24671j;

    /* renamed from: k */
    private MaxAd f24672k;

    /* renamed from: l */
    private DialogC2736r f24673l;

    /* renamed from: m */
    private List f24674m;

    /* renamed from: n */
    private ListView f24675n;

    /* renamed from: o */
    private View f24676o;

    /* renamed from: p */
    private AdControlButton f24677p;

    /* renamed from: q */
    private TextView f24678q;

    /* renamed from: r */
    private C2838w f24679r;

    /* renamed from: com.applovin.impl.l$a */
    public class a extends MaxNativeAdListener {
        public a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AbstractActivityC2632l.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AbstractActivityC2632l.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (AbstractActivityC2632l.this.f24672k != null) {
                AbstractActivityC2632l.this.f24671j.destroy(AbstractActivityC2632l.this.f24672k);
            }
            AbstractActivityC2632l.this.f24672k = maxAd;
            AbstractActivityC2632l.this.f24671j.render(AbstractActivityC2632l.this.f24670i, maxAd);
            AbstractActivityC2632l.this.onAdLoaded(maxAd);
        }
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24662a;
    }

    public void initialize(C2689n c2689n, C2699o c2699o, C2698n8 c2698n8, C2782l c2782l) {
        List m15123a;
        this.f24662a = c2782l;
        this.f24663b = c2689n;
        this.f24664c = c2698n8;
        this.f24674m = c2782l.m14710u0().m12940b();
        C2642m c2642m = new C2642m(c2689n, c2699o, c2698n8, this);
        this.f24665d = c2642m;
        c2642m.m15490a(new C0281EH(this, c2782l, c2689n, c2699o, 6));
        m12870b();
        if (c2689n.m13499f().m13541f()) {
            if ((c2698n8 != null && !c2698n8.m13531b().m15775d().m12576C()) || (m15123a = c2782l.m14645W().m15123a(c2689n.m13496c())) == null || m15123a.isEmpty()) {
                return;
            }
            this.f24679r = new C2838w(m15123a, c2689n.m13494a(), getApplicationContext(), this);
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd maxAd) {
        AbstractC2817t7.m15176a(C5242pg.f37031f, maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdCollapsed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.f24677p.setControlState(AdControlButton.EnumC2678b.LOAD);
        this.f24678q.setText("");
        AbstractC2817t7.m15178a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdExpanded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdHidden", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        this.f24677p.setControlState(AdControlButton.EnumC2678b.LOAD);
        this.f24678q.setText("");
        if (204 == maxError.getCode()) {
            AbstractC2817t7.m15178a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", this);
            return;
        }
        AbstractC2817t7.m15178a("", "Failed to load with error code: " + maxError.getCode(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        this.f24678q.setText(maxAd.getNetworkName() + " ad loaded");
        this.f24677p.setControlState(AdControlButton.EnumC2678b.SHOW);
        if (maxAd.getFormat().isAdViewAd()) {
            m12865a(this.f24666e, maxAd.getFormat().getSize());
        } else if (MaxAdFormat.NATIVE == this.f24663b.m13494a()) {
            m12865a(this.f24670i, MaxAdFormat.MREC.getSize());
        }
    }

    @Override // com.applovin.impl.C2838w.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.f24666e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f24667f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f24668g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f24669h.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f24671j.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        m12868a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.p010ui.testmode.AdControlButton.InterfaceC2677a
    public void onClick(AdControlButton adControlButton) {
        if (this.f24662a.m14710u0().m12941c()) {
            AbstractC2817t7.m15178a("Not Supported", "Ad loads are not supported while Test Mode is enabled. Please restart the app.", this);
            return;
        }
        if (this.f24665d.m12963j() != this.f24663b.m13499f()) {
            AbstractC2817t7.m15178a("Not Supported", "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", this);
            return;
        }
        MaxAdFormat m13494a = this.f24663b.m13494a();
        AdControlButton.EnumC2678b enumC2678b = AdControlButton.EnumC2678b.LOAD;
        if (enumC2678b == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.EnumC2678b.LOADING);
            C2838w c2838w = this.f24679r;
            if (c2838w != null) {
                c2838w.m15474a();
                return;
            } else {
                m12868a(m13494a);
                return;
            }
        }
        if (AdControlButton.EnumC2678b.SHOW == adControlButton.getControlState()) {
            if (!m13494a.isAdViewAd() && m13494a != MaxAdFormat.NATIVE) {
                adControlButton.setControlState(enumC2678b);
            }
            m12872b(m13494a);
        }
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.f24665d.m12964k());
        this.f24675n = (ListView) findViewById(C2912R.id.listView);
        this.f24676o = findViewById(C2912R.id.ad_presenter_view);
        this.f24677p = (AdControlButton) findViewById(C2912R.id.ad_control_button);
        this.f24678q = (TextView) findViewById(C2912R.id.status_textview);
        this.f24675n.setAdapter((ListAdapter) this.f24665d);
        this.f24678q.setText(m12863a());
        this.f24678q.setTypeface(Typeface.DEFAULT_BOLD);
        this.f24677p.setOnClickListener(this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer(10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -10, 855638016);
        shapeDrawable.setShape(new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.f24676o.setBackground(layerDrawable);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f24664c != null) {
            this.f24662a.m14710u0().m12938a(this.f24674m);
        }
        MaxAdView maxAdView = this.f24666e;
        if (maxAdView != null) {
            SpecialsBridge.maxAdViewDestroy(maxAdView);
        }
        MaxInterstitialAd maxInterstitialAd = this.f24667f;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxAppOpenAd maxAppOpenAd = this.f24668g;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f24669h;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f24671j;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f24672k;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f24671j.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        AbstractC2817t7.m15176a("onUserRewarded", maxAd, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12866a(C2782l c2782l, C2689n c2689n, C2699o c2699o, C2692n2 c2692n2, C2832v2 c2832v2) {
        if (c2832v2 instanceof C2642m.b) {
            AbstractC2552d.m12027a(this, MaxDebuggerAdUnitDetailActivity.class, c2782l.m14679e(), new C0281EH(c2832v2, c2689n, c2699o, c2782l, 5));
        }
    }

    /* renamed from: b */
    private void m12870b() {
        String m13496c = this.f24663b.m13496c();
        if (this.f24663b.m13494a().isAdViewAd()) {
            MaxAdView maxAdView = new MaxAdView(m13496c, this.f24663b.m13494a());
            this.f24666e = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.f24666e.setExtraParameter("disable_auto_retries", "true");
            this.f24666e.setExtraParameter("disable_precache", "true");
            this.f24666e.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f24666e.stopAutoRefresh();
            this.f24666e.setListener(this);
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f24663b.m13494a()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(m13496c);
            this.f24667f = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f24667f.setListener(this);
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f24663b.m13494a()) {
            MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(m13496c);
            this.f24668g = maxAppOpenAd;
            maxAppOpenAd.setExtraParameter("disable_auto_retries", "true");
            this.f24668g.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED == this.f24663b.m13494a()) {
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(m13496c);
            this.f24669h = maxRewardedAd;
            maxRewardedAd.setExtraParameter("disable_auto_retries", "true");
            this.f24669h.setListener(this);
            return;
        }
        if (MaxAdFormat.NATIVE == this.f24663b.m13494a()) {
            this.f24670i = new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(C2912R.layout.max_native_ad_template_1).setTitleTextViewId(C2912R.id.applovin_native_title_text_view).setAdvertiserTextViewId(C2912R.id.applovin_native_advertiser_text_view).setBodyTextViewId(C2912R.id.applovin_native_body_text_view).setCallToActionButtonId(C2912R.id.applovin_native_cta_button).setIconImageViewId(C2912R.id.applovin_native_icon_image_view).setOptionsContentViewGroupId(C2912R.id.applovin_native_options_view).setStarRatingContentViewGroupId(C2912R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(C2912R.id.applovin_native_media_content_view).build(), C2782l.m14609p());
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(m13496c);
            this.f24671j = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.f24671j.setNativeAdListener(new a());
            this.f24671j.setRevenueListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m12867a(C2832v2 c2832v2, C2689n c2689n, C2699o c2699o, C2782l c2782l, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c2689n, c2699o, ((C2642m.b) c2832v2).m12967v(), c2782l);
    }

    @Override // com.applovin.impl.C2838w.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.f24666e.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f24667f.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f24668g.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f24669h.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f24671j.setLocalExtraParameter("amazon_ad_error", adError);
        }
        m12868a(maxAdFormat);
    }

    /* renamed from: a */
    private void m12868a(MaxAdFormat maxAdFormat) {
        StringBuilder sb = new StringBuilder("Loading live ");
        sb.append(maxAdFormat.getDisplayName());
        sb.append(" Ad from ");
        C2698n8 c2698n8 = this.f24664c;
        sb.append(c2698n8 != null ? c2698n8.m13531b().m15772a() : this.f24665d.m12963j().m13538c());
        C2803p.m15045g("MaxDebuggerAdUnitDetailActivity", sb.toString());
        if (this.f24664c != null) {
            this.f24662a.m14710u0().m12938a(this.f24664c.m13531b().m15773b());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.f24666e.setPlacement("[Mediation Debugger Live Ad]");
            this.f24666e.loadAd();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f24663b.m13494a()) {
            this.f24667f.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f24663b.m13494a()) {
            this.f24668g.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == this.f24663b.m13494a()) {
            this.f24669h.loadAd();
        } else if (MaxAdFormat.NATIVE == this.f24663b.m13494a()) {
            this.f24671j.setPlacement("[Mediation Debugger Live Ad]");
            this.f24671j.loadAd();
        } else {
            AbstractC2817t7.m15174a("Live ads currently unavailable for ad format", this);
        }
    }

    /* renamed from: a */
    private void m12865a(ViewGroup viewGroup, AppLovinSdkUtils.Size size) {
        if (this.f24673l != null) {
            return;
        }
        DialogC2736r dialogC2736r = new DialogC2736r(viewGroup, size, this);
        this.f24673l = dialogC2736r;
        dialogC2736r.setOnDismissListener(new DialogInterfaceOnDismissListenerC12329nw2(this, 2));
        this.f24673l.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12864a(DialogInterface dialogInterface) {
        this.f24673l = null;
    }

    /* renamed from: a */
    private String m12863a() {
        if (this.f24662a.m14710u0().m12941c()) {
            return "Not supported while Test Mode is enabled";
        }
        if (this.f24665d.m12963j() != this.f24663b.m13499f()) {
            return "This waterfall is not targeted for the current device";
        }
        return "Tap to load an ad";
    }

    /* renamed from: b */
    private void m12872b(MaxAdFormat maxAdFormat) {
        StringBuilder sb = new StringBuilder("Showing live ");
        sb.append(maxAdFormat.getDisplayName());
        sb.append(" Ad from ");
        C2698n8 c2698n8 = this.f24664c;
        sb.append(c2698n8 != null ? c2698n8.m13531b().m15772a() : this.f24665d.m12963j().m13538c());
        C2803p.m15045g("MaxDebuggerAdUnitDetailActivity", sb.toString());
        if (maxAdFormat.isAdViewAd()) {
            m12865a(this.f24666e, maxAdFormat.getSize());
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f24663b.m13494a()) {
            this.f24667f.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f24663b.m13494a()) {
            this.f24668g.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.REWARDED == this.f24663b.m13494a()) {
            this.f24669h.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.NATIVE == this.f24663b.m13494a()) {
            m12865a(this.f24670i, MaxAdFormat.MREC.getSize());
        }
    }
}
