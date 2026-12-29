package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2746s;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2576f3;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2631k8;
import com.applovin.impl.C2641l8;
import com.applovin.impl.C2854x6;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2777g;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.RunnableC0400G7;
import p000.RunnableC10135aX0;
import p000.RunnableC10298bX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxAdViewImpl extends AbstractC2671a implements C2777g.a, C2641l8.a, C2612j.b {

    /* renamed from: E */
    private static final Map f24846E = new HashMap();

    /* renamed from: F */
    private static final Object f24847F = new Object();

    /* renamed from: A */
    private boolean f24848A;

    /* renamed from: B */
    private boolean f24849B;

    /* renamed from: C */
    private boolean f24850C;

    /* renamed from: D */
    private boolean f24851D;

    /* renamed from: a */
    private final Context f24852a;

    /* renamed from: b */
    private final MaxAdView f24853b;

    /* renamed from: c */
    private final String f24854c;

    /* renamed from: d */
    private final View f24855d;

    /* renamed from: e */
    private long f24856e;

    /* renamed from: f */
    private C2576f3 f24857f;

    /* renamed from: g */
    private String f24858g;

    /* renamed from: h */
    private String f24859h;

    /* renamed from: i */
    private final MaxAdViewConfiguration f24860i;

    /* renamed from: j */
    private final C2659b f24861j;

    /* renamed from: k */
    private final C2661d f24862k;

    /* renamed from: l */
    private final C2777g f24863l;

    /* renamed from: m */
    private final C2631k8 f24864m;

    /* renamed from: n */
    private final C2641l8 f24865n;

    /* renamed from: o */
    private final Object f24866o;

    /* renamed from: p */
    private final Object f24867p;

    /* renamed from: q */
    private C2576f3 f24868q;

    /* renamed from: r */
    private MaxAd f24869r;

    /* renamed from: s */
    private boolean f24870s;

    /* renamed from: t */
    private boolean f24871t;

    /* renamed from: u */
    private boolean f24872u;

    /* renamed from: v */
    private final AtomicBoolean f24873v;

    /* renamed from: w */
    private boolean f24874w;

    /* renamed from: x */
    private boolean f24875x;

    /* renamed from: y */
    private boolean f24876y;

    /* renamed from: z */
    private boolean f24877z;

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$b */
    public class C2659b extends AbstractC2660c {
        private C2659b() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C2803p c2803p = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                C2803p c2803p2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoadFailed(adUnitId=");
                sb.append(str);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str2);
            }
            AbstractC2850x2.m15548a(MaxAdViewImpl.this.adListener, str, maxError, true);
            MaxAdViewImpl.this.m13131a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.m13134a()) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m15050a(maxAdViewImpl.tag, "Precache ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.m14650Z().destroyAd(maxAd);
                return;
            }
            C2576f3 c2576f3 = (C2576f3) maxAd;
            c2576f3.m13584g(MaxAdViewImpl.this.f24858g);
            c2576f3.m13582f(MaxAdViewImpl.this.f24859h);
            if (c2576f3.m11966z() == null) {
                MaxAdViewImpl.this.sdk.m14650Z().destroyAd(c2576f3);
                onAdLoadFailed(c2576f3.getAdUnitId(), new MaxErrorImpl(-5001, "Ad view not fully loaded"));
                return;
            }
            if (c2576f3.m12265z0()) {
                long m12260u0 = c2576f3.m12260u0();
                MaxAdViewImpl.this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    C2803p m14635Q = MaxAdViewImpl.this.sdk.m14635Q();
                    String str = MaxAdViewImpl.this.tag;
                    StringBuilder m4815v = AbstractC9327Mm1.m4815v(m12260u0, "Scheduling banner ad refresh ", " milliseconds from now for '");
                    m4815v.append(MaxAdViewImpl.this.adUnitId);
                    m4815v.append("'...");
                    m14635Q.m15050a(str, m4815v.toString());
                }
                MaxAdViewImpl.this.f24863l.m14497a(m12260u0);
                if (MaxAdViewImpl.this.f24863l.m14501g() || MaxAdViewImpl.this.f24872u) {
                    C2803p c2803p2 = MaxAdViewImpl.this.logger;
                    if (C2803p.m15039a()) {
                        MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                        maxAdViewImpl2.logger.m15050a(maxAdViewImpl2.tag, "Pausing ad refresh for publisher");
                    }
                    MaxAdViewImpl.this.f24863l.m14503j();
                }
            }
            C2803p c2803p3 = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl3 = MaxAdViewImpl.this;
                C2803p c2803p4 = maxAdViewImpl3.logger;
                String str2 = maxAdViewImpl3.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p4, str2);
            }
            AbstractC2850x2.m15630f(MaxAdViewImpl.this.adListener, maxAd, true);
            MaxAdViewImpl.this.m13147d(c2576f3);
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$c */
    public abstract class AbstractC2660c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, AbstractC2671a.a {
        private AbstractC2660c() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f24868q)) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdClicked(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15546a(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f24869r)) {
                MaxAdViewImpl.this.f24869r = null;
                if ((MaxAdViewImpl.this.f24868q.m12259A0() || MaxAdViewImpl.this.f24849B) && MaxAdViewImpl.this.f24870s) {
                    MaxAdViewImpl.this.f24870s = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdViewAdListener.onAdCollapsed(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15586b(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.f24868q)) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                    sb.append(maxAd);
                    sb.append(", error=");
                    sb.append(maxError);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15543a(MaxAdViewImpl.this.adListener, maxAd, maxError, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f24868q)) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayed(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15606c(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f24868q)) {
                MaxAdViewImpl.this.f24869r = maxAd;
                if ((MaxAdViewImpl.this.f24868q.m12259A0() || MaxAdViewImpl.this.f24849B) && !MaxAdViewImpl.this.f24863l.m14501g()) {
                    MaxAdViewImpl.this.f24870s = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdViewAdListener.onAdExpanded(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15616d(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f24868q)) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    C2803p c2803p2 = maxAdViewImpl.logger;
                    String str = maxAdViewImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdHidden(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxAdViewImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15625e(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C2803p c2803p = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                C2803p c2803p2 = maxAdViewImpl.logger;
                String str2 = maxAdViewImpl.tag;
                StringBuilder m4597n = AbstractC0804Lz.m4597n("MaxAdRequestListener.onAdRequestStarted(adUnitId=", str, "), listener=");
                m4597n.append(MaxAdViewImpl.this.requestListener);
                c2803p2.m15050a(str2, m4597n.toString());
            }
            AbstractC2850x2.m15550a(MaxAdViewImpl.this.requestListener, str, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C2803p c2803p = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m15050a(maxAdViewImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.revenueListener);
            }
            AbstractC2850x2.m15552a(MaxAdViewImpl.this.revenueListener, maxAd, true);
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$d */
    public class C2661d extends AbstractC2660c {
        private C2661d() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C2803p c2803p = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m15050a(maxAdViewImpl.tag, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.m13131a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (!MaxAdViewImpl.this.f24875x) {
                C2803p c2803p = MaxAdViewImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m15050a(maxAdViewImpl.tag, "Successfully precached ad for refresh");
                }
                if (((Boolean) MaxAdViewImpl.this.sdk.m14652a(AbstractC2833v3.f26181T7)).booleanValue()) {
                    MaxAdViewImpl.this.m13138b(maxAd);
                    return;
                } else {
                    MaxAdViewImpl.this.m13130a(maxAd);
                    return;
                }
            }
            C2803p c2803p2 = MaxAdViewImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxAdViewImpl maxAdViewImpl2 = MaxAdViewImpl.this;
                maxAdViewImpl2.logger.m15050a(maxAdViewImpl2.tag, "Ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
            }
            MaxAdViewImpl.this.sdk.m14650Z().destroyAd(maxAd);
        }
    }

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration, MaxAdView maxAdView, View view, Context context) {
        super(str, maxAdFormat, "MaxAdView", AppLovinSdk.getInstance(context).m15979a());
        this.f24854c = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.f24856e = Long.MAX_VALUE;
        this.f24866o = new Object();
        this.f24867p = new Object();
        this.f24868q = null;
        this.f24869r = null;
        this.f24873v = new AtomicBoolean();
        this.f24875x = false;
        this.f24852a = context.getApplicationContext();
        this.f24853b = maxAdView;
        this.f24855d = view;
        this.f24861j = new C2659b();
        this.f24862k = new C2661d();
        this.f24863l = new C2777g(this.sdk, this);
        this.f24864m = new C2631k8(maxAdView, this.sdk);
        this.f24865n = new C2641l8(maxAdView, this.sdk, this);
        this.f24860i = maxAdViewConfiguration;
        this.sdk.m14691k().m12679a(this);
        if (maxAdViewConfiguration != null && maxAdViewConfiguration.getAdaptiveType() != MaxAdViewConfiguration.AdaptiveType.NONE) {
            setExtraParameter("adaptive_banner", Boolean.toString(true));
            setLocalExtraParameter("adaptive_banner_type", maxAdViewConfiguration.getAdaptiveType().toString());
            int adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth();
            if (adaptiveWidth > 0) {
                setLocalExtraParameter("adaptive_banner_width", Integer.valueOf(adaptiveWidth));
            }
            int inlineMaximumHeight = maxAdViewConfiguration.getInlineMaximumHeight();
            if (inlineMaximumHeight > 0) {
                setLocalExtraParameter("inline_adaptive_banner_max_height", Integer.valueOf(inlineMaximumHeight));
            }
        }
        m13132a(str);
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Created new MaxAdView (" + this + ")");
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC2671a
    public void destroy() {
        if (((Boolean) this.sdk.m14652a(AbstractC2833v3.f26182U7)).booleanValue()) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC10135aX0(this, 0));
        } else {
            m13153g();
        }
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.f24858g;
    }

    public void loadAd() {
        loadAd(EnumC2602i.PUBLISHER_INITIATED);
    }

    @Override // com.applovin.impl.sdk.C2777g.a
    public void onAdRefresh() {
        if (((Boolean) this.sdk.m14652a(AbstractC2833v3.f26181T7)).booleanValue()) {
            m13150f();
        } else {
            m13149e();
        }
    }

    @Override // com.applovin.impl.C2612j.b
    public void onCreativeIdGenerated(String str, String str2) {
        C2576f3 c2576f3 = this.f24868q;
        if (c2576f3 != null && c2576f3.m11934T().equalsIgnoreCase(str)) {
            this.f24868q.m11953h(str2);
            AbstractC2850x2.m15587b(this.adReviewListener, str2, this.f24868q);
            return;
        }
        C2576f3 c2576f32 = this.f24857f;
        if (c2576f32 == null || !c2576f32.m11934T().equalsIgnoreCase(str)) {
            return;
        }
        this.f24857f.m11953h(str2);
    }

    @Override // com.applovin.impl.C2641l8.a
    public void onLogVisibilityImpression() {
        m13124a(this.f24868q, this.f24864m.m12860a(this.f24868q));
    }

    public void onWindowVisibilityChanged(int i) {
        if (((Boolean) this.sdk.m14652a(AbstractC2833v3.f26177Q7)).booleanValue() && this.f24863l.m14502h()) {
            if (AbstractC2621j8.m12761b(i)) {
                if (C2803p.m15039a()) {
                    this.logger.m15050a(this.tag, "Ad view visible");
                }
                this.f24863l.m14500d();
            } else {
                if (C2803p.m15039a()) {
                    this.logger.m15050a(this.tag, "Ad view hidden");
                }
                this.f24863l.m14499c();
            }
        }
    }

    public void setCustomData(String str) {
        if (this.f24868q != null && C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str2 = this.tag;
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Setting custom data (", str, ") for Ad Unit ID (");
            m4597n.append(this.adUnitId);
            m4597n.append(") after an ad has been loaded already.");
            c2803p.m15057k(str2, m4597n.toString());
        }
        AbstractC2817t7.m15202b(str, this.tag);
        this.f24859h = str;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC2671a
    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        m13133a(str, str2);
    }

    public void setPlacement(String str) {
        if (this.f24868q != null && C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str2 = this.tag;
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Setting placement (", str, ") for Ad Unit ID (");
            m4597n.append(this.adUnitId);
            m4597n.append(") after an ad has been loaded already.");
            c2803p.m15057k(str2, m4597n.toString());
        }
        this.f24858g = str;
    }

    public void setPublisherBackgroundColor(int i) {
        this.f24856e = i;
    }

    public void startAutoRefresh() {
        this.f24872u = false;
        if (!this.f24863l.m14501g()) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
                return;
            }
            return;
        }
        this.f24863l.m14504m();
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Resumed auto-refresh with remaining time: " + this.f24863l.m14498b() + "ms");
        }
    }

    public void stopAutoRefresh() {
        if (this.f24868q == null) {
            if (this.f24876y || ((Boolean) this.sdk.m14652a(AbstractC2833v3.f26180S7)).booleanValue()) {
                this.f24872u = true;
                return;
            } else {
                C2803p.m15048j(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
                return;
            }
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Pausing auto-refresh with remaining time: " + this.f24863l.m14498b() + "ms");
        }
        this.f24863l.m14503j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdView{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        Object obj = this.adListener;
        if (obj == this.f24853b) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", isDestroyed=");
        return GD0.m2532n(sb, m13134a(), '}');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m13147d(C2576f3 c2576f3) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC10298bX0(this, c2576f3, 0));
    }

    /* renamed from: e */
    private void m13149e() {
        this.f24873v.set(false);
        if (this.f24857f != null) {
            m13156i();
            return;
        }
        if (!m13139b()) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Refreshing ad from network...");
            }
            loadAd(EnumC2602i.REFRESH);
        } else if (this.f24871t) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
            }
            loadAd(EnumC2602i.REFRESH);
        } else {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.f24873v.set(true);
        }
    }

    /* renamed from: f */
    private void m13150f() {
        boolean z;
        boolean z2;
        synchronized (this.f24867p) {
            try {
                z = false;
                this.f24873v.set(false);
                z2 = this.f24857f != null;
                if (!z2) {
                    if (m13139b()) {
                        if (!this.f24871t) {
                            if (C2803p.m15039a()) {
                                this.logger.m15053b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
                            }
                            this.f24873v.set(true);
                        } else if (C2803p.m15039a()) {
                            this.logger.m15050a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                        }
                    } else if (C2803p.m15039a()) {
                        this.logger.m15050a(this.tag, "Refreshing ad from network...");
                    }
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m13156i();
        } else if (z) {
            loadAd(EnumC2602i.REFRESH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m13153g() {
        m13154h();
        if (this.f24857f != null) {
            this.sdk.m14650Z().destroyAd(this.f24857f);
        }
        synchronized (this.f24866o) {
            this.f24875x = true;
        }
        this.f24863l.m14496a();
        this.sdk.m14691k().m12680b(this);
        if (this.sdk.m14640T() != null) {
            this.sdk.m14640T().m13342c(this.adUnitId, this.f24854c);
        } else {
            this.sdk.m14638S().m13287c(this.adUnitId, this.f24854c);
        }
        super.destroy();
    }

    /* renamed from: h */
    private void m13154h() {
        C2576f3 c2576f3;
        if (this.f24853b != null) {
            if (((Boolean) this.sdk.m14652a(C2548c5.f23637a7)).booleanValue()) {
                AbstractC2746s.m14026b(this.f24853b, this.f24855d);
            } else {
                AbstractC2746s.m14024a(this.f24853b, this.f24855d);
            }
        }
        this.f24865n.m12954b();
        synchronized (this.f24866o) {
            c2576f3 = this.f24868q;
        }
        MaxAd maxAd = this.f24869r;
        if (maxAd != null && maxAd.equals(c2576f3)) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Collapsing ad manually for removed ad.");
            }
            AbstractC2850x2.m15585b(this.f24861j, maxAd);
        }
        if (c2576f3 != null) {
            this.sdk.m14650Z().destroyAd(c2576f3);
        }
    }

    /* renamed from: i */
    private void m13156i() {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Rendering for cached ad: " + this.f24857f + "...");
        }
        this.f24861j.onAdLoaded(this.f24857f);
        this.f24857f = null;
    }

    public void loadAd(EnumC2602i enumC2602i) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "" + this + " Loading ad for " + this.adUnitId + "...");
        }
        boolean z = this.f24876y || ((Boolean) this.sdk.m14652a(AbstractC2833v3.f26180S7)).booleanValue();
        if (z && !this.f24863l.m14501g() && this.f24863l.m14502h()) {
            C2803p.m15046h(this.tag, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.f24863l.m14498b()) + " seconds.");
            return;
        }
        if (!z) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Loading ad...");
            }
            m13125a(enumC2602i, this.f24861j);
        } else if (this.f24857f != null) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Rendering cached ad");
            }
            m13156i();
        } else if (this.f24874w) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Waiting for precache ad to load to render");
            }
            this.f24873v.set(true);
        } else {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Loading ad...");
            }
            m13125a(enumC2602i, this.f24861j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13136b(C2576f3 c2576f3) {
        View m11966z = c2576f3.m11966z();
        String str = m11966z == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.f24853b;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            if (C2803p.m15039a()) {
                C2803p c2803p = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(c2576f3);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                GD0.m2538t(sb, this.adListener, c2803p, str2);
            }
            AbstractC2850x2.m15543a(this.adListener, (MaxAd) c2576f3, (MaxError) maxErrorImpl, true);
            this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c2576f3);
            return;
        }
        m13154h();
        m13255a((AbstractC2546c3) c2576f3);
        if (c2576f3.m12888t0()) {
            this.f24865n.m12953a(c2576f3);
        }
        maxAdView.setDescendantFocusability(393216);
        if (c2576f3.m12261v0() != Long.MAX_VALUE) {
            this.f24855d.setBackgroundColor((int) c2576f3.m12261v0());
        } else {
            long j = this.f24856e;
            if (j != Long.MAX_VALUE) {
                this.f24855d.setBackgroundColor((int) j);
            } else {
                this.f24855d.setBackgroundColor(0);
            }
        }
        maxAdView.addView(m11966z);
        m13122a(m11966z, c2576f3);
        this.sdk.m14719z().m12224d(c2576f3);
        m13143c(c2576f3);
        synchronized (this.f24866o) {
            this.f24868q = c2576f3;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Scheduling impression for ad manually...");
        }
        this.sdk.m14650Z().processRawAdImpression(c2576f3, this.f24861j);
        if (StringUtils.isValidString(this.f24868q.getAdReviewCreativeId())) {
            AbstractC2850x2.m15554a(this.adReviewListener, this.f24868q.getAdReviewCreativeId(), (MaxAd) this.f24868q, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC10298bX0(this, c2576f3, 1), c2576f3.m12263x0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13142c() {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loading ad for precache request...");
        }
        m13125a(EnumC2602i.SEQUENTIAL_OR_PRECACHE, this.f24862k);
    }

    /* renamed from: d */
    private void m13146d() {
        if (m13139b()) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Scheduling refresh precache request now");
            }
            this.f24874w = true;
            this.sdk.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.sdk, "loadMaxAdForPrecacheRequest", new RunnableC10135aX0(this, 1)), C2609i6.b.MEDIATION);
        }
    }

    /* renamed from: c */
    private void m13143c(C2576f3 c2576f3) {
        int height = this.f24853b.getHeight();
        int width = this.f24853b.getWidth();
        if (height > 0 || width > 0) {
            int pxToDp = AppLovinSdkUtils.pxToDp(this.f24852a, height);
            int pxToDp2 = AppLovinSdkUtils.pxToDp(this.f24852a, width);
            MaxAdFormat format = c2576f3.getFormat();
            int height2 = (this.f24851D ? format.getAdaptiveSize(pxToDp2, this.f24853b.getContext()) : format.getSize()).getHeight();
            int min = Math.min(format.getSize().getWidth(), AbstractC2710p0.m13652b(this.f24852a).x);
            if (pxToDp < height2 || pxToDp2 < min) {
                StringBuilder m2533o = GD0.m2533o(pxToDp2, "\n**************************************************\n`MaxAdView` size ", pxToDp, "x", " dp smaller than required ");
                AbstractC8323vk.m35208s(min, this.f24851D ? "adaptive " : "", "size: ", "x", m2533o);
                String m4590g = AbstractC0804Lz.m4590g(height2, " dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n", m2533o);
                if (C2803p.m15039a()) {
                    this.logger.m15053b("AppLovinSdk", m4590g);
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "container_width_dp", pxToDp2);
                JsonUtils.putInt(jSONObject, "container_height_dp", pxToDp);
                JsonUtils.putInt(jSONObject, "required_width_dp", min);
                JsonUtils.putInt(jSONObject, "required_height_dp", height2);
                JsonUtils.putBoolean(jSONObject, "is_adaptive", this.f24851D);
                this.sdk.m14617E().m12565a(C2595h2.f24298e1, "adViewContainerUndersized", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject.toString()), this.f24854c);
            }
        }
    }

    /* renamed from: a */
    private void m13125a(EnumC2602i enumC2602i, AbstractC2671a.a aVar) {
        if (m13134a()) {
            boolean m15214c = AbstractC2817t7.m15214c(this.sdk);
            this.sdk.m14617E().m12564a(C2595h2.f24298e1, "attemptingToLoadDestroyedAdView", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "debug=" + m15214c));
            if (!m15214c) {
                C2803p.m15046h(this.tag, "Failed to load new ad - this instance is already destroyed");
                return;
            } else {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        AppLovinSdkUtils.runOnUiThread(true, new RunnableC0400G7(this, aVar, enumC2602i, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13129a(AbstractC2671a.a aVar, EnumC2602i enumC2602i) {
        int adaptiveWidth;
        C2576f3 c2576f3 = this.f24868q;
        if (c2576f3 != null) {
            long m12860a = this.f24864m.m12860a(c2576f3);
            this.extraParameters.put("visible_ad_ad_unit_id", this.f24868q.getAdUnitId());
            this.extraParameters.put("viewability_flags", Long.valueOf(m12860a));
        } else {
            this.extraParameters.remove("visible_ad_ad_unit_id");
            this.extraParameters.remove("viewability_flags");
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.f24853b.getContext(), this.f24853b.getWidth());
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.f24853b.getContext(), this.f24853b.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(pxToDp));
        this.extraParameters.put("viewport_height", Integer.valueOf(pxToDp2));
        this.extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.f24863l.m14501g() || this.f24872u));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.f24877z));
        MaxAdViewConfiguration maxAdViewConfiguration = this.f24860i;
        if (maxAdViewConfiguration != null && (adaptiveWidth = maxAdViewConfiguration.getAdaptiveWidth()) > 0 && pxToDp != adaptiveWidth) {
            C2803p.m15048j(this.tag, GD0.m2525g(adaptiveWidth, "The requested adaptive ad view width (", pxToDp, " dp) is different from the MaxAdView width (", " dp)."));
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + aVar + "...");
        }
        this.sdk.m14650Z().loadAd(this.adUnitId, this.f24854c, this.adFormat, enumC2602i, this.localExtraParameters, this.extraParameters, this.f24852a, aVar);
    }

    /* renamed from: a */
    private void m13133a(String str, String str2) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated allow immediate auto-refresh pause and ad load to: ", str2, this.logger, this.tag);
            }
            this.f24876y = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_auto_retries".equalsIgnoreCase(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated disable auto-retries to: ", str2, this.logger, this.tag);
            }
            this.f24877z = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_precache".equalsIgnoreCase(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated precached disabled to: ", str2, this.logger, this.tag);
            }
            this.f24848A = Boolean.parseBoolean(str2);
            return;
        }
        if ("should_stop_auto_refresh_on_ad_expand".equals(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated should stop auto-refresh on ad expand to: ", str2, this.logger, this.tag);
            }
            this.f24849B = Boolean.parseBoolean(str2);
        } else if ("force_precache".equals(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated force precache to: ", str2, this.logger, this.tag);
            }
            this.f24850C = Boolean.parseBoolean(str2);
        } else if ("adaptive_banner".equalsIgnoreCase(str)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Updated is adaptive banner to: ", str2, this.logger, this.tag);
            }
            if (this.f24860i == null) {
                C2803p.m15046h(this.tag, "You configured adaptive banners incorrectly by setting extra parameters to the MaxAdView! Please configure adaptive banners via MaxAdViewConfiguration instead. Learn more: https://support.axon.ai/en/max/android/ad-formats/banner-and-mrec-ads#adaptive-banners");
            }
            this.f24851D = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13138b(MaxAd maxAd) {
        boolean compareAndSet;
        this.f24874w = false;
        synchronized (this.f24867p) {
            try {
                compareAndSet = this.f24873v.compareAndSet(true, false);
                if (!compareAndSet) {
                    if (C2803p.m15039a()) {
                        this.logger.m15050a(this.tag, "Saving precache ad...");
                    }
                    C2576f3 c2576f3 = (C2576f3) maxAd;
                    this.f24857f = c2576f3;
                    c2576f3.m13584g(this.f24858g);
                    this.f24857f.m13582f(this.f24859h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (compareAndSet) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.f24861j.onAdLoaded(maxAd);
        }
    }

    /* renamed from: b */
    private boolean m13139b() {
        if (this.f24848A) {
            return false;
        }
        return ((Boolean) this.sdk.m14652a(AbstractC2833v3.f26187Z7)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13123a(C2576f3 c2576f3) {
        long m12860a = this.f24864m.m12860a(c2576f3);
        if (!c2576f3.m12888t0()) {
            m13124a(c2576f3, m12860a);
        }
        m13121a(m12860a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13131a(MaxError maxError) {
        if (m13134a()) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
                return;
            }
            return;
        }
        if (this.sdk.m14674c(AbstractC2833v3.f26169M7).contains(String.valueOf(maxError.getCode()))) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15050a(this.tag, "Ignoring banner ad refresh for error code " + maxError.getCode());
                return;
            }
            return;
        }
        if (!this.f24872u && !this.f24863l.m14501g()) {
            this.f24871t = true;
            this.f24874w = false;
            long longValue = ((Long) this.sdk.m14652a(AbstractC2833v3.f26167L7)).longValue();
            if (longValue >= 0) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    C2803p m14635Q = this.sdk.m14635Q();
                    String str = this.tag;
                    StringBuilder m4815v = AbstractC9327Mm1.m4815v(longValue, "Scheduling failed banner ad refresh ", " milliseconds from now for '");
                    m4815v.append(this.adUnitId);
                    m4815v.append("'...");
                    m14635Q.m15050a(str, m4815v.toString());
                }
                this.f24863l.m14497a(longValue);
                return;
            }
            return;
        }
        if (this.f24874w) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Refresh precache failed when auto-refresh is stopped");
            }
            this.f24874w = false;
        }
        if (this.f24873v.get()) {
            if (C2803p.m15039a()) {
                C2803p c2803p = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("Refresh precache failed - MaxAdListener.onAdLoadFailed(adUnitId=");
                sb.append(this.adUnitId);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                GD0.m2538t(sb, this.adListener, c2803p, str2);
            }
            AbstractC2850x2.m15548a(this.adListener, this.adUnitId, maxError, true);
        }
    }

    /* renamed from: a */
    private void m13132a(String str) {
        int intValue;
        synchronized (f24847F) {
            try {
                Map map = f24846E;
                Integer num = (Integer) map.get(str);
                intValue = num != null ? 1 + num.intValue() : 1;
                map.put(str, Integer.valueOf(intValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (intValue == ((Integer) this.sdk.m14652a(AbstractC2833v3.f26156F8)).intValue()) {
            C2803p.m15048j(this.tag, "You are creating multiple MaxAdView instances for ad unit (" + str + ")! For best ad performance, please use a single MaxAdView instance and call loadAd() to refresh.");
            this.sdk.m14617E().m12564a(C2595h2.f24298e1, "excessiveAdViewAllocations", CollectionUtils.hashMap("ad_unit_id", str));
        }
    }

    /* renamed from: a */
    private void m13122a(View view, C2576f3 c2576f3) {
        int m12264y0 = c2576f3.m12264y0();
        int m12262w0 = c2576f3.m12262w0();
        int dpToPx = m12264y0 == -1 ? -1 : AppLovinSdkUtils.dpToPx(view.getContext(), m12264y0);
        int dpToPx2 = m12262w0 != -1 ? AppLovinSdkUtils.dpToPx(view.getContext(), m12262w0) : -1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(dpToPx, dpToPx2);
        } else {
            layoutParams.width = dpToPx;
            layoutParams.height = dpToPx2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, GD0.m2525g(dpToPx, "Pinning ad view to MAX ad view with width: ", dpToPx2, " and height: ", "."));
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int i : AbstractC2621j8.m12756a(this.f24853b.getGravity(), 10, 14)) {
                layoutParams2.addRule(i);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    private void m13124a(C2576f3 c2576f3, long j) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.m14650Z().processViewabilityAdImpressionPostback(c2576f3, j, this.f24861j);
    }

    /* renamed from: a */
    private void m13121a(long j) {
        if (AbstractC2817t7.m15183a(j, ((Long) this.sdk.m14652a(AbstractC2833v3.f26186Y7)).longValue()) && !this.f24850C) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Undesired flags matched - current: " + Long.toBinaryString(j) + ", undesired: " + Long.toBinaryString(j));
            }
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Waiting for refresh timer to manually fire request");
            }
            this.f24871t = true;
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "No undesired viewability flags matched or forcing precache - scheduling viewability");
        }
        this.f24871t = false;
        m13146d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13130a(MaxAd maxAd) {
        this.f24874w = false;
        if (this.f24873v.compareAndSet(true, false)) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.f24861j.onAdLoaded(maxAd);
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Saving precache ad...");
        }
        C2576f3 c2576f3 = (C2576f3) maxAd;
        this.f24857f = c2576f3;
        c2576f3.m13584g(this.f24858g);
        this.f24857f.m13582f(this.f24859h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m13134a() {
        boolean z;
        synchronized (this.f24866o) {
            z = this.f24875x;
        }
        return z;
    }
}
