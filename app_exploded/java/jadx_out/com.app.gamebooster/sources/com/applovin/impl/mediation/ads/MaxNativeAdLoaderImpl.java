package com.applovin.impl.mediation.ads;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2596h3;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2854x6;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.sdk.C2768a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MaxNativeAdLoaderImpl extends AbstractC2671a implements C2768a.a, C2612j.b {
    public static final String KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE = "ad_request_type";

    /* renamed from: a */
    private final C2668c f24912a;

    /* renamed from: b */
    private String f24913b;

    /* renamed from: c */
    private String f24914c;

    /* renamed from: d */
    private EnumC2602i f24915d;

    /* renamed from: e */
    private final Object f24916e;

    /* renamed from: f */
    private MaxNativeAdListener f24917f;

    /* renamed from: g */
    private final Map f24918g;

    /* renamed from: h */
    private final Set f24919h;

    /* renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$a */
    public class RunnableC2666a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ MaxNativeAd f24920a;

        /* renamed from: b */
        final /* synthetic */ List f24921b;

        /* renamed from: c */
        final /* synthetic */ ViewGroup f24922c;

        public RunnableC2666a(MaxNativeAd maxNativeAd, List list, ViewGroup viewGroup) {
            this.f24920a = maxNativeAd;
            this.f24921b = list;
            this.f24922c = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f24920a.prepareForInteraction(this.f24921b, this.f24922c)) {
                return;
            }
            C2803p.m15046h(MaxNativeAdLoaderImpl.this.tag, "Failed to prepare native ad for interaction...");
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$b */
    public class RunnableC2667b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ MaxNativeAdView f24924a;

        /* renamed from: b */
        final /* synthetic */ C2596h3 f24925b;

        /* renamed from: c */
        final /* synthetic */ MaxNativeAd f24926c;

        public RunnableC2667b(MaxNativeAdView maxNativeAdView, C2596h3 c2596h3, MaxNativeAd maxNativeAd) {
            this.f24924a = maxNativeAdView;
            this.f24925b = c2596h3;
            this.f24926c = maxNativeAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "Rendering native ad view: " + this.f24924a);
            }
            MaxNativeAdLoaderImpl.this.sdk.m14719z().m12224d(this.f24925b);
            this.f24924a.render(this.f24925b, MaxNativeAdLoaderImpl.this.f24912a, MaxNativeAdLoaderImpl.this.sdk);
            this.f24926c.setNativeAdView(this.f24924a);
            if (this.f24926c.prepareForInteraction(this.f24924a.getClickableViews(), this.f24924a)) {
                return;
            }
            this.f24926c.prepareViewForInteraction(this.f24924a);
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$c */
    public class C2668c implements AbstractC2671a.a {
        private C2668c() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "MaxNativeAdListener.onNativeAdClicked(nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f24917f);
            }
            AbstractC2850x2.m15555a(MaxNativeAdLoaderImpl.this.f24917f, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxNativeAdLoaderImpl.this.m13234a(((MaxErrorImpl) maxError).getLoadTag());
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxNativeAdLoaderImpl.this.f24917f);
            }
            AbstractC2850x2.m15557a(MaxNativeAdLoaderImpl.this.f24917f, str, maxError, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(final MaxAd maxAd) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.ads.c
                @Override // java.lang.Runnable
                public final void run() {
                    MaxNativeAdLoaderImpl.C2668c.this.m13248a(maxAd);
                }
            });
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.revenueListener);
            }
            AbstractC2850x2.m15552a(MaxNativeAdLoaderImpl.this.revenueListener, maxAd, true);
        }

        public /* synthetic */ C2668c(MaxNativeAdLoaderImpl maxNativeAdLoaderImpl, RunnableC2666a runnableC2666a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13248a(MaxAd maxAd) {
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "Native ad loaded");
            }
            C2596h3 c2596h3 = (C2596h3) maxAd;
            c2596h3.m13584g(MaxNativeAdLoaderImpl.this.f24913b);
            c2596h3.m13582f(MaxNativeAdLoaderImpl.this.f24914c);
            synchronized (MaxNativeAdLoaderImpl.this.f24916e) {
                MaxNativeAdLoaderImpl.this.f24919h.add(c2596h3);
            }
            MaxNativeAdView m13234a = MaxNativeAdLoaderImpl.this.m13234a(c2596h3.m11928N());
            if (m13234a == null) {
                C2803p c2803p2 = MaxNativeAdLoaderImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl2 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl2.logger.m15050a(maxNativeAdLoaderImpl2.tag, "No native ad view to render. Returning the native ad to be rendered later.");
                }
                C2803p c2803p3 = MaxNativeAdLoaderImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl3 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl3.logger.m15050a(maxNativeAdLoaderImpl3.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f24917f);
                }
                AbstractC2850x2.m15556a(MaxNativeAdLoaderImpl.this.f24917f, (MaxNativeAdView) null, maxAd, true);
                MaxNativeAdLoaderImpl.this.m13235a(c2596h3);
                return;
            }
            m13249a(m13234a);
            MaxNativeAdLoaderImpl.this.m13240a(m13234a, c2596h3, c2596h3.getNativeAd());
            C2803p c2803p4 = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl4 = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl4.logger.m15050a(maxNativeAdLoaderImpl4.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=" + m13234a + ", nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f24917f);
            }
            AbstractC2850x2.m15556a(MaxNativeAdLoaderImpl.this.f24917f, m13234a, maxAd, true);
            MaxNativeAdLoaderImpl.this.m13235a(c2596h3);
            MaxNativeAdLoaderImpl.this.m13239a(m13234a);
        }

        /* renamed from: a */
        private void m13249a(MaxNativeAdView maxNativeAdView) {
            C2596h3 m13258b;
            C2672b adViewTracker = maxNativeAdView.getAdViewTracker();
            if (adViewTracker == null || (m13258b = adViewTracker.m13258b()) == null) {
                return;
            }
            C2803p c2803p = MaxNativeAdLoaderImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m15050a(maxNativeAdLoaderImpl.tag, "Destroying previous ad");
            }
            MaxNativeAdLoaderImpl.this.destroy(m13258b);
        }
    }

    public MaxNativeAdLoaderImpl(String str, C2782l c2782l) {
        super(str, MaxAdFormat.NATIVE, "MaxNativeAdLoader", c2782l);
        this.f24912a = new C2668c(this, null);
        this.f24915d = EnumC2602i.PUBLISHER_INITIATED;
        this.f24916e = new Object();
        this.f24918g = new HashMap();
        this.f24919h = new HashSet();
        c2782l.m14691k().m12679a(this);
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Created new MaxNativeAdLoader (" + this + ")");
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC2671a
    public void destroy() {
        this.f24917f = null;
        this.sdk.m14691k().m12680b(this);
        synchronized (this.f24916e) {
            this.f24918g.clear();
            this.f24919h.clear();
        }
        super.destroy();
    }

    public String getPlacement() {
        return this.f24913b;
    }

    public void handleNativeAdViewRendered(MaxAd maxAd) {
        MaxNativeAd nativeAd = ((C2596h3) maxAd).getNativeAd();
        if (nativeAd == null) {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        C2672b adViewTracker = nativeAd.getAdViewTracker();
        if (adViewTracker != null) {
            adViewTracker.m13259c();
        } else if (C2803p.m15039a()) {
            this.logger.m15053b(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
        }
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loading native ad for '" + this.adUnitId + "' into '" + maxNativeAdView + "' and notifying " + this.f24912a + "...");
        }
        this.extraParameters.put("integration_type", maxNativeAdView != null ? "custom_ad_view" : "no_ad_view");
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        m13241a(lowerCase, maxNativeAdView);
        this.sdk.m14650Z().loadAd(this.adUnitId, lowerCase, MaxAdFormat.NATIVE, this.f24915d, this.localExtraParameters, this.extraParameters, C2782l.m14609p(), this.f24912a);
    }

    @Override // com.applovin.impl.sdk.C2768a.a
    public void onAdExpired(InterfaceC2821u1 interfaceC2821u1) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Ad expired for ad unit id " + getAdUnitId());
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "MaxNativeAdListener.onNativeAdExpired(nativeAd=" + interfaceC2821u1 + "), listener=" + this.f24917f);
        }
        AbstractC2850x2.m15588b(this.f24917f, (MaxAd) interfaceC2821u1, true);
    }

    @Override // com.applovin.impl.C2612j.b
    public void onCreativeIdGenerated(String str, String str2) {
        C2596h3 c2596h3;
        Iterator it = this.f24919h.iterator();
        while (true) {
            if (!it.hasNext()) {
                c2596h3 = null;
                break;
            } else {
                c2596h3 = (C2596h3) it.next();
                if (c2596h3.m11934T().equalsIgnoreCase(str)) {
                    break;
                }
            }
        }
        if (c2596h3 != null) {
            c2596h3.m11953h(str2);
            AbstractC2850x2.m15587b(this.adReviewListener, str2, c2596h3);
            synchronized (this.f24916e) {
                this.f24919h.remove(c2596h3);
            }
        }
    }

    public void registerClickableViews(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        C2596h3 c2596h3 = (C2596h3) maxAd;
        MaxNativeAd nativeAd = c2596h3.getNativeAd();
        if (nativeAd == null) {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        c2596h3.m12488a(viewGroup);
        this.sdk.m14719z().m12224d(c2596h3);
        m13255a((AbstractC2546c3) c2596h3);
        nativeAd.setClickableViews(list);
        nativeAd.setAdViewTracker(new C2672b(c2596h3, viewGroup, this.f24912a, this.sdk));
        RunnableC2666a runnableC2666a = new RunnableC2666a(nativeAd, list, viewGroup);
        if (nativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnableC2666a);
        } else {
            this.sdk.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.sdk, "renderMaxNativeAd", runnableC2666a), C2609i6.b.MEDIATION);
        }
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!(maxAd instanceof C2596h3)) {
            C2803p.m15046h(this.tag, "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.");
            return false;
        }
        if (maxNativeAdView == null) {
            C2803p.m15046h(this.tag, "Failed to render native ad. `adView` to render cannot be null.");
            return false;
        }
        C2596h3 c2596h3 = (C2596h3) maxAd;
        MaxNativeAd nativeAd = c2596h3.getNativeAd();
        if (nativeAd == null) {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return false;
        }
        if (nativeAd.isExpired() && !((Boolean) this.sdk.m14652a(AbstractC2833v3.f26193f8)).booleanValue()) {
            C2803p.m15046h(this.tag, "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            return false;
        }
        m13240a(maxNativeAdView, c2596h3, nativeAd);
        m13239a(maxNativeAdView);
        return true;
    }

    public void setCustomData(String str) {
        AbstractC2817t7.m15202b(str, this.tag);
        this.f24914c = str;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC2671a
    public void setLocalExtraParameter(String str, Object obj) {
        super.setLocalExtraParameter(str, obj);
        if (KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE.equalsIgnoreCase(str) && (obj instanceof EnumC2602i)) {
            this.f24915d = (EnumC2602i) obj;
        }
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting native ad listener: " + maxNativeAdListener);
        }
        this.f24917f = maxNativeAdListener;
    }

    public void setPlacement(String str) {
        this.f24913b = str;
    }

    public String toString() {
        return "MaxNativeAdLoader{adUnitId='" + this.adUnitId + "', nativeAdListener=" + this.f24917f + ", revenueListener=" + this.revenueListener + '}';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13235a(C2596h3 c2596h3) {
        if (c2596h3.m12492x0().get()) {
            return;
        }
        this.sdk.m14681f().m14229a(c2596h3, this);
    }

    /* renamed from: a */
    private void m13241a(String str, MaxNativeAdView maxNativeAdView) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f24916e) {
            this.f24918g.put(str, maxNativeAdView);
        }
    }

    public void destroy(MaxAd maxAd) {
        C2672b adViewTracker;
        if (maxAd instanceof C2596h3) {
            C2596h3 c2596h3 = (C2596h3) maxAd;
            if (c2596h3.m12487A0()) {
                if (C2803p.m15039a()) {
                    this.logger.m15050a(this.tag, "Native ad (" + c2596h3 + ") has already been destroyed");
                    return;
                }
                return;
            }
            synchronized (this.f24916e) {
                this.f24919h.remove(c2596h3);
            }
            MaxNativeAdView m12490v0 = c2596h3.m12490v0();
            if (m12490v0 != null && (adViewTracker = m12490v0.getAdViewTracker()) != null && maxAd.equals(adViewTracker.m13258b())) {
                m12490v0.recycle();
            }
            MaxNativeAd nativeAd = c2596h3.getNativeAd();
            if (nativeAd != null && nativeAd.getAdViewTracker() != null) {
                nativeAd.getAdViewTracker().m13257a();
            }
            this.sdk.m14681f().m14228a(c2596h3);
            this.sdk.m14650Z().destroyAd(c2596h3);
            if (this.sdk.m14640T() != null) {
                this.sdk.m14640T().m13342c(this.adUnitId, c2596h3.m11928N());
                return;
            } else {
                this.sdk.m14638S().m13287c(this.adUnitId, c2596h3.m11928N());
                return;
            }
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Destroy failed on non-native ad(" + maxAd + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public MaxNativeAdView m13234a(String str) {
        MaxNativeAdView maxNativeAdView;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f24916e) {
            maxNativeAdView = (MaxNativeAdView) this.f24918g.remove(str);
        }
        return maxNativeAdView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13240a(MaxNativeAdView maxNativeAdView, C2596h3 c2596h3, MaxNativeAd maxNativeAd) {
        c2596h3.m12489a(maxNativeAdView);
        m13255a((AbstractC2546c3) c2596h3);
        RunnableC2667b runnableC2667b = new RunnableC2667b(maxNativeAdView, c2596h3, maxNativeAd);
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnableC2667b);
        } else {
            this.sdk.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.sdk, "renderMaxNativeAd", runnableC2667b), C2609i6.b.MEDIATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13239a(MaxNativeAdView maxNativeAdView) {
        C2672b adViewTracker = maxNativeAdView.getAdViewTracker();
        if (adViewTracker == null || !maxNativeAdView.isAttachedToWindow()) {
            return;
        }
        adViewTracker.m13259c();
    }
}
