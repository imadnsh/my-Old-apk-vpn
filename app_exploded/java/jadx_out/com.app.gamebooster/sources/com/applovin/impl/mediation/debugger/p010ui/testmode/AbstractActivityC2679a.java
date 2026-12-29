package com.applovin.impl.mediation.debugger.p010ui.testmode;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.AbstractActivityC2740r3;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2838w;
import com.applovin.impl.C2847x;
import com.applovin.impl.mediation.debugger.p010ui.testmode.AbstractActivityC2679a;
import com.applovin.impl.mediation.debugger.p010ui.testmode.AdControlButton;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractActivityC2679a extends AbstractActivityC2740r3 implements MaxRewardedAdListener, MaxAdViewAdListener, AdControlButton.InterfaceC2677a, MaxAdRevenueListener, C2838w.a {

    /* renamed from: a */
    private C2606i3 f24982a;

    /* renamed from: b */
    private C2782l f24983b;

    /* renamed from: c */
    private MaxAdView f24984c;

    /* renamed from: d */
    private MaxAdView f24985d;

    /* renamed from: e */
    private MaxInterstitialAd f24986e;

    /* renamed from: f */
    private MaxAppOpenAd f24987f;

    /* renamed from: g */
    private MaxRewardedAd f24988g;

    /* renamed from: h */
    private MaxAd f24989h;

    /* renamed from: i */
    private MaxNativeAdLoader f24990i;

    /* renamed from: j */
    private List f24991j;

    /* renamed from: k */
    private String f24992k;

    /* renamed from: l */
    private AdControlButton f24993l;

    /* renamed from: m */
    private AdControlButton f24994m;

    /* renamed from: n */
    private AdControlButton f24995n;

    /* renamed from: o */
    private AdControlButton f24996o;

    /* renamed from: p */
    private AdControlButton f24997p;

    /* renamed from: q */
    private AdControlButton f24998q;

    /* renamed from: r */
    private Button f24999r;

    /* renamed from: s */
    private Button f25000s;

    /* renamed from: t */
    private FrameLayout f25001t;

    /* renamed from: u */
    private FrameLayout f25002u;

    /* renamed from: v */
    private Switch f25003v;

    /* renamed from: w */
    private Switch f25004w;

    /* renamed from: x */
    private Map f25005x;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a$a */
    public class a extends MaxNativeAdListener {

        /* renamed from: a */
        final /* synthetic */ MaxNativeAdView f25006a;

        public a(MaxNativeAdView maxNativeAdView) {
            this.f25006a = maxNativeAdView;
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AbstractActivityC2679a.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AbstractActivityC2679a.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (AbstractActivityC2679a.this.f24989h != null) {
                AbstractActivityC2679a.this.f24990i.destroy(AbstractActivityC2679a.this.f24989h);
            }
            AbstractActivityC2679a.this.f24989h = maxAd;
            AbstractActivityC2679a.this.f24990i.render(this.f25006a, maxAd);
            AbstractActivityC2679a.this.f25002u.removeAllViews();
            AbstractActivityC2679a.this.f25002u.addView(this.f25006a);
            AbstractActivityC2679a.this.onAdLoaded(maxAd);
        }
    }

    /* renamed from: e */
    private void m13323e() {
        List m12601r = this.f24982a.m12601r();
        MaxAdFormat maxAdFormat = MaxAdFormat.REWARDED;
        if (!m12601r.contains(maxAdFormat)) {
            findViewById(C2912R.id.rewarded_control_view).setVisibility(8);
            return;
        }
        String str = "test_mode_rewarded_" + this.f24982a.m12596m();
        this.f24992k = str;
        MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.f24983b.m14611A0(), this);
        this.f24988g = maxRewardedAd;
        maxRewardedAd.setExtraParameter("disable_auto_retries", "true");
        this.f24988g.setListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(C2912R.id.rewarded_control_button);
        this.f24997p = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f24997p.setFormat(maxAdFormat);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24983b;
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        return (this.f24982a.m12607x() == null || !this.f24982a.m12607x().containsKey(maxAdFormat)) ? this.f24982a.m12596m() : (String) this.f24982a.m12607x().get(maxAdFormat);
    }

    public void initialize(C2606i3 c2606i3) {
        this.f24982a = c2606i3;
        this.f24983b = c2606i3.m12598o();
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
        m13304a(maxAd.getAdUnitId()).setControlState(AdControlButton.EnumC2678b.LOAD);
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
        AdControlButton m13304a = m13304a(str);
        m13304a.setControlState(AdControlButton.EnumC2678b.LOAD);
        AbstractC2817t7.m15170a(maxError, m13304a.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        AdControlButton m13304a = m13304a(maxAd.getAdUnitId());
        if (maxAd.getFormat().isAdViewAd() || maxAd.getFormat().equals(MaxAdFormat.NATIVE)) {
            m13304a.setControlState(AdControlButton.EnumC2678b.LOAD);
        } else {
            m13304a.setControlState(AdControlButton.EnumC2678b.SHOW);
        }
    }

    @Override // com.applovin.impl.C2838w.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f24984c.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.f24985d.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f24986e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f24987f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f24988g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f24990i.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        m13310a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        AbstractC2817t7.m15176a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.p010ui.testmode.AdControlButton.InterfaceC2677a
    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat format = adControlButton.getFormat();
        AdControlButton.EnumC2678b enumC2678b = AdControlButton.EnumC2678b.LOAD;
        if (enumC2678b != adControlButton.getControlState()) {
            if (AdControlButton.EnumC2678b.SHOW == adControlButton.getControlState()) {
                adControlButton.setControlState(enumC2678b);
                m13315b(format);
                return;
            }
            return;
        }
        adControlButton.setControlState(AdControlButton.EnumC2678b.LOADING);
        Map map = this.f25005x;
        if (map == null || map.get(format) == null) {
            m13310a(format);
        } else {
            ((C2838w) this.f25005x.get(format)).m15474a();
        }
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f24982a == null) {
            C2803p.m15046h("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        setContentView(C2912R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.f24982a.m12590g() + " Test Ads");
        this.f24991j = this.f24983b.m14710u0().m12940b();
        m13307a();
        m13317c();
        m13312b();
        m13323e();
        m13320d();
        findViewById(C2912R.id.app_open_ad_control_view).setVisibility(8);
        this.f24999r = (Button) findViewById(C2912R.id.show_mrec_button);
        this.f25000s = (Button) findViewById(C2912R.id.show_native_button);
        if (this.f24982a.m12582I() && this.f24982a.m12601r().contains(MaxAdFormat.MREC)) {
            this.f25002u.setVisibility(8);
            this.f24999r.setBackgroundColor(-1);
            this.f25000s.setBackgroundColor(-3355444);
            final int i = 0;
            this.f24999r.setOnClickListener(new View.OnClickListener(this) { // from class: hw2

                /* renamed from: b */
                public final /* synthetic */ AbstractActivityC2679a f46716b;

                {
                    this.f46716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            this.f46716b.m13308a(view);
                            break;
                        case 1:
                            this.f46716b.m13313b(view);
                            break;
                        case 2:
                            this.f46716b.m13318c(view);
                            break;
                        default:
                            this.f46716b.m13321d(view);
                            break;
                    }
                }
            });
            final int i2 = 1;
            this.f25000s.setOnClickListener(new View.OnClickListener(this) { // from class: hw2

                /* renamed from: b */
                public final /* synthetic */ AbstractActivityC2679a f46716b;

                {
                    this.f46716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i2) {
                        case 0:
                            this.f46716b.m13308a(view);
                            break;
                        case 1:
                            this.f46716b.m13313b(view);
                            break;
                        case 2:
                            this.f46716b.m13318c(view);
                            break;
                        default:
                            this.f46716b.m13321d(view);
                            break;
                    }
                }
            });
        } else {
            this.f24999r.setVisibility(8);
            this.f25000s.setVisibility(8);
        }
        this.f25003v = (Switch) findViewById(C2912R.id.native_banner_switch);
        this.f25004w = (Switch) findViewById(C2912R.id.native_mrec_switch);
        if (this.f24982a.m12583J()) {
            final int i3 = 2;
            this.f25003v.setOnClickListener(new View.OnClickListener(this) { // from class: hw2

                /* renamed from: b */
                public final /* synthetic */ AbstractActivityC2679a f46716b;

                {
                    this.f46716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i3) {
                        case 0:
                            this.f46716b.m13308a(view);
                            break;
                        case 1:
                            this.f46716b.m13313b(view);
                            break;
                        case 2:
                            this.f46716b.m13318c(view);
                            break;
                        default:
                            this.f46716b.m13321d(view);
                            break;
                    }
                }
            });
            final int i4 = 3;
            this.f25004w.setOnClickListener(new View.OnClickListener(this) { // from class: hw2

                /* renamed from: b */
                public final /* synthetic */ AbstractActivityC2679a f46716b;

                {
                    this.f46716b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i4) {
                        case 0:
                            this.f46716b.m13308a(view);
                            break;
                        case 1:
                            this.f46716b.m13313b(view);
                            break;
                        case 2:
                            this.f46716b.m13318c(view);
                            break;
                        default:
                            this.f46716b.m13321d(view);
                            break;
                    }
                }
            });
        } else {
            this.f25003v.setVisibility(8);
            this.f25004w.setVisibility(8);
        }
        if (!StringUtils.isValidString(this.f24982a.m12588e()) || this.f24982a.m12587d() == null || this.f24982a.m12587d().size() <= 0) {
            return;
        }
        AdRegistration.getInstance(this.f24982a.m12588e(), this);
        AdRegistration.enableTesting(true);
        AdRegistration.enableLogging(true);
        HashMap hashMap = new HashMap(this.f24982a.m12587d().size());
        for (MaxAdFormat maxAdFormat : this.f24982a.m12587d().keySet()) {
            hashMap.put(maxAdFormat, new C2838w((C2847x) this.f24982a.m12587d().get(maxAdFormat), maxAdFormat, getApplicationContext(), this));
        }
        this.f25005x = hashMap;
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f24983b.m14710u0().m12938a(this.f24991j);
        MaxAdView maxAdView = this.f24984c;
        if (maxAdView != null) {
            SpecialsBridge.maxAdViewDestroy(maxAdView);
        }
        MaxAdView maxAdView2 = this.f24985d;
        if (maxAdView2 != null) {
            SpecialsBridge.maxAdViewDestroy(maxAdView2);
        }
        MaxInterstitialAd maxInterstitialAd = this.f24986e;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f24988g;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f24990i;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f24989h;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f24990i.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        AbstractC2817t7.m15176a("onUserRewarded", maxAd, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m13321d(View view) {
        this.f24985d.removeAllViews();
        this.f24994m.setControlState(AdControlButton.EnumC2678b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13313b(View view) {
        this.f25002u.setVisibility(0);
        this.f25001t.setVisibility(8);
        this.f25000s.setBackgroundColor(-1);
        this.f24999r.setBackgroundColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13318c(View view) {
        this.f24984c.removeAllViews();
        this.f24993l.setControlState(AdControlButton.EnumC2678b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13308a(View view) {
        this.f25001t.setVisibility(0);
        this.f25002u.setVisibility(8);
        this.f24999r.setBackgroundColor(-1);
        this.f25000s.setBackgroundColor(-3355444);
    }

    /* renamed from: d */
    private void m13320d() {
        this.f25002u = (FrameLayout) findViewById(C2912R.id.native_ad_view_container);
        if (this.f24982a.m12582I()) {
            MaxNativeAdView maxNativeAdView = new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(C2912R.layout.max_native_ad_template_1).setTitleTextViewId(C2912R.id.applovin_native_title_text_view).setAdvertiserTextViewId(C2912R.id.applovin_native_advertiser_text_view).setBodyTextViewId(C2912R.id.applovin_native_body_text_view).setCallToActionButtonId(C2912R.id.applovin_native_cta_button).setIconImageViewId(C2912R.id.applovin_native_icon_image_view).setOptionsContentViewGroupId(C2912R.id.applovin_native_options_view).setStarRatingContentViewGroupId(C2912R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(C2912R.id.applovin_native_media_content_view).build(), this);
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native");
            this.f24990i = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.f24990i.setNativeAdListener(new a(maxNativeAdView));
            this.f24990i.setRevenueListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(C2912R.id.native_control_button);
            this.f24998q = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f24998q.setFormat(MaxAdFormat.NATIVE);
            return;
        }
        findViewById(C2912R.id.native_control_view).setVisibility(8);
        this.f25002u.setVisibility(8);
    }

    @Override // com.applovin.impl.C2838w.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.f24985d.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.f24986e.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f24987f.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.f24988g.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.f24990i.setLocalExtraParameter("amazon_ad_error", adError);
            }
        } else {
            this.f24984c.setLocalExtraParameter("amazon_ad_error", adError);
        }
        m13310a(maxAdFormat);
    }

    /* renamed from: c */
    private void m13317c() {
        this.f25001t = (FrameLayout) findViewById(C2912R.id.mrec_ad_view_container);
        List m12601r = this.f24982a.m12601r();
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        if (m12601r.contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView("test_mode_mrec", maxAdFormat, this.f24983b.m14611A0(), this);
            this.f24985d = maxAdView;
            maxAdView.setExtraParameter("disable_auto_retries", "true");
            this.f24985d.setExtraParameter("disable_precache", "true");
            this.f24985d.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f24985d.stopAutoRefresh();
            this.f24985d.setListener(this);
            this.f25001t.addView(this.f24985d, new FrameLayout.LayoutParams(-1, -1));
            AdControlButton adControlButton = (AdControlButton) findViewById(C2912R.id.mrec_control_button);
            this.f24994m = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f24994m.setFormat(maxAdFormat);
            return;
        }
        findViewById(C2912R.id.mrec_control_view).setVisibility(8);
        this.f25001t.setVisibility(8);
    }

    /* renamed from: b */
    private void m13312b() {
        List m12601r = this.f24982a.m12601r();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (m12601r.contains(maxAdFormat)) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.f24983b.m14611A0(), this);
            this.f24986e = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f24986e.setListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(C2912R.id.interstitial_control_button);
            this.f24995n = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f24995n.setFormat(maxAdFormat);
            return;
        }
        findViewById(C2912R.id.interstitial_control_view).setVisibility(8);
    }

    /* renamed from: a */
    private void m13307a() {
        MaxAdFormat maxAdFormat;
        String str;
        boolean isTablet = AppLovinSdkUtils.isTablet(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(C2912R.id.banner_ad_view_container);
        if (isTablet) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView) findViewById(C2912R.id.banner_label)).setText("Leader");
            str = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            str = "test_mode_banner";
        }
        if (this.f24982a.m12601r().contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView(str, maxAdFormat, this.f24983b.m14611A0(), this);
            this.f24984c = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.f24984c.setExtraParameter("disable_auto_retries", "true");
            this.f24984c.setExtraParameter("disable_precache", "true");
            this.f24984c.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f24984c.stopAutoRefresh();
            this.f24984c.setListener(this);
            frameLayout.addView(this.f24984c, new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getWidth()), AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getHeight())));
            AdControlButton adControlButton = (AdControlButton) findViewById(C2912R.id.banner_control_button);
            this.f24993l = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f24993l.setFormat(maxAdFormat);
            return;
        }
        findViewById(C2912R.id.banner_control_view).setVisibility(8);
        frameLayout.setVisibility(8);
    }

    /* renamed from: b */
    private void m13315b(MaxAdFormat maxAdFormat) {
        C2803p.m15045g("MaxDebuggerMultiAdActivity", "Showing test " + maxAdFormat.getDisplayName() + " Ad from " + this.f24982a.m12590g());
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f24986e.showAd();
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f24987f.showAd();
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f24988g.showAd();
        }
    }

    /* renamed from: a */
    private void m13310a(MaxAdFormat maxAdFormat) {
        C2803p.m15045g("MaxDebuggerMultiAdActivity", "Loading test " + maxAdFormat.getDisplayName() + " Ad from " + this.f24982a.m12590g());
        MaxAdFormat maxAdFormat2 = MaxAdFormat.BANNER;
        boolean z = false;
        boolean z2 = (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) && this.f25003v.isChecked();
        MaxAdFormat maxAdFormat3 = MaxAdFormat.MREC;
        if (maxAdFormat3 == maxAdFormat && this.f25004w.isChecked()) {
            z = true;
        }
        if (!z2 && !z) {
            this.f24983b.m14710u0().m12937a(getTestModeNetwork(maxAdFormat));
        } else {
            this.f24983b.m14710u0().m12937a(this.f24982a.m12606w());
        }
        if (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f24984c.loadAd();
            return;
        }
        if (maxAdFormat3 == maxAdFormat) {
            this.f24985d.loadAd();
            this.f24999r.callOnClick();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f24986e.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f24987f.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f24988g.loadAd();
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f24990i.loadAd();
            this.f25000s.callOnClick();
        }
    }

    /* renamed from: a */
    private AdControlButton m13304a(String str) {
        if (!str.equals("test_mode_banner") && !str.equals("test_mode_leader")) {
            if (str.equals("test_mode_mrec")) {
                return this.f24994m;
            }
            if (str.equals("test_mode_interstitial")) {
                return this.f24995n;
            }
            if (str.equals("test_mode_app_open")) {
                return this.f24996o;
            }
            if (str.equals(this.f24992k)) {
                return this.f24997p;
            }
            if (str.equals("test_mode_native")) {
                return this.f24998q;
            }
            throw new IllegalArgumentException("Invalid test mode ad unit identifier provided ".concat(str));
        }
        return this.f24993l;
    }
}
