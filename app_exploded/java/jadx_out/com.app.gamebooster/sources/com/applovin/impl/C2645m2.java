package com.applovin.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2645m2;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2771c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;
import p000.GD0;
import p000.HN0;

/* renamed from: com.applovin.impl.m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2645m2 {

    /* renamed from: b */
    protected final C2782l f24747b;

    /* renamed from: c */
    protected final AppLovinAdServiceImpl f24748c;

    /* renamed from: d */
    private AppLovinAd f24749d;

    /* renamed from: e */
    private String f24750e;

    /* renamed from: f */
    private SoftReference f24751f;

    /* renamed from: h */
    private volatile String f24753h;

    /* renamed from: j */
    private volatile double f24755j;

    /* renamed from: a */
    public final Map f24746a = AbstractC8432xM.m35727m();

    /* renamed from: g */
    private final Object f24752g = new Object();

    /* renamed from: i */
    private volatile boolean f24754i = false;

    /* renamed from: com.applovin.impl.m2$a */
    public class a implements AppLovinAdRewardListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "User over quota: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "Reward rejected: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Reward validated: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "Reward validation failed: " + i);
            }
        }
    }

    /* renamed from: com.applovin.impl.m2$b */
    public class b implements AppLovinAdLoadListener {

        /* renamed from: a */
        private final AppLovinAdLoadListener f24757a;

        public b(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.f24757a = appLovinAdLoadListener;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            C2645m2.this.f24749d = appLovinAd;
            if (this.f24757a != null) {
                AppLovinSdkUtils.runOnUiThread(new RunnableC2493B(2, this, appLovinAd));
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(final int i) {
            if (this.f24757a != null) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2645m2.b.this.m13004a(i);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13006a(AppLovinAd appLovinAd) {
            try {
                this.f24757a.adReceived(appLovinAd);
            } catch (Throwable th) {
                C2803p.m15043c("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", th);
                C2645m2.this.f24747b.m14617E().m14049a("IncentivizedAdController", C5607h.f39743ae, th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13004a(int i) {
            try {
                this.f24757a.failedToReceiveAd(i);
            } catch (Throwable th) {
                C2803p.m15043c("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", th);
                C2645m2.this.f24747b.m14617E().m14049a("IncentivizedAdController", "adLoadFailed", th);
            }
        }
    }

    /* renamed from: com.applovin.impl.m2$c */
    public class c implements InterfaceC2712p2, AppLovinAdVideoPlaybackListener, AppLovinAdRewardListener, AppLovinAdClickListener {

        /* renamed from: a */
        private final AppLovinAd f24759a;

        /* renamed from: b */
        private final AppLovinAdDisplayListener f24760b;

        /* renamed from: c */
        private final AppLovinAdClickListener f24761c;

        /* renamed from: d */
        private final AppLovinAdVideoPlaybackListener f24762d;

        /* renamed from: e */
        private final AppLovinAdRewardListener f24763e;

        public /* synthetic */ c(C2645m2 c2645m2, AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener, a aVar) {
            this(appLovinAd, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        }

        /* renamed from: a */
        private void m13009a(AbstractC2770b abstractC2770b, String str) {
            int i;
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Finishing direct ad...");
            }
            String m12994b = C2645m2.this.m12994b();
            if (!StringUtils.isValidString(m12994b) || !C2645m2.this.f24754i) {
                C2645m2.this.f24747b.m14635Q();
                if (C2803p.m15039a()) {
                    C2803p m14635Q = C2645m2.this.f24747b.m14635Q();
                    StringBuilder m4597n = AbstractC0804Lz.m4597n("Invalid reward state - result: ", m12994b, " and wasFullyEngaged: ");
                    m4597n.append(C2645m2.this.f24754i);
                    m14635Q.m15053b("IncentivizedAdController", m4597n.toString());
                }
                C2645m2.this.f24747b.m14635Q();
                if (C2803p.m15039a()) {
                    C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
                }
                abstractC2770b.m14366d();
                if (C2645m2.this.f24754i) {
                    C2645m2.this.f24747b.m14635Q();
                    if (C2803p.m15039a()) {
                        C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "User closed the ad after fully watching but reward validation task did not return on time");
                    }
                    str = "network_timeout";
                    i = AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT;
                } else {
                    if (str == null) {
                        str = "unknown_early_dismissal_source";
                    }
                    C2645m2.this.f24747b.m14635Q();
                    if (C2803p.m15039a()) {
                        C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "Ad closed prematurely from source: ".concat(str));
                    }
                    i = AppLovinErrorCodes.INCENTIVIZED_USER_CLOSED_VIDEO;
                }
                abstractC2770b.m14351a(C2814t4.m15131a(str));
                C2645m2.this.f24747b.m14635Q();
                if (C2803p.m15039a()) {
                    C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Notifying listener of reward validation failure");
                }
                AbstractC2850x2.m15561a(this.f24763e, abstractC2770b, i);
                HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, String.valueOf(C2645m2.this.f24755j));
                CollectionUtils.putStringIfValid("source", str, hashMap);
                C2645m2.this.f24747b.m14683g().m12183a(C2595h2.f24258M, abstractC2770b, hashMap);
            }
            if (abstractC2770b.m14301A0().getAndSet(true)) {
                return;
            }
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Scheduling report rewarded ad...");
            }
            C2645m2.this.f24747b.m14706s0().m12642a((AbstractRunnableC2695n5) new C2753s6(abstractC2770b, C2645m2.this.f24747b), C2609i6.b.OTHER);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            AbstractC2850x2.m15558a(this.f24761c, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            AbstractC2850x2.m15559a(this.f24760b, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            String str;
            AppLovinAd m14416f = appLovinAd instanceof C2771c ? ((C2771c) appLovinAd).m14416f() : appLovinAd;
            if (m14416f instanceof AbstractC2770b) {
                AbstractC2770b abstractC2770b = (AbstractC2770b) m14416f;
                m13009a(abstractC2770b, m13008a(abstractC2770b, false));
            } else {
                if (m14416f == null) {
                    str = "null/expired ad";
                } else {
                    str = "invalid ad of type: " + m14416f;
                }
                C2645m2.this.f24747b.m14635Q();
                if (C2803p.m15039a()) {
                    C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", "Received `adHidden` callback for " + str);
                }
            }
            C2645m2.this.m12986a(m14416f);
            C2645m2.this.f24747b.m14635Q();
            if (C2803p.m15039a()) {
                C2645m2.this.f24747b.m14635Q().m15050a("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
            }
            AbstractC2850x2.m15590b(this.f24760b, appLovinAd);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.sdk.AppLovinAd] */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.applovin.sdk.AppLovinAd] */
        @Override // com.applovin.impl.InterfaceC2712p2
        public void onAdDisplayFailed(String str) {
            String str2;
            ?? r0 = this.f24759a;
            boolean z = r0 instanceof C2771c;
            AbstractC2770b abstractC2770b = r0;
            if (z) {
                abstractC2770b = ((C2771c) r0).m14416f();
            }
            boolean z2 = this.f24760b instanceof InterfaceC2712p2;
            if (abstractC2770b instanceof AbstractC2770b) {
                AbstractC2770b abstractC2770b2 = abstractC2770b;
                m13009a(abstractC2770b2, m13008a(abstractC2770b2, StringUtils.isValidString(str)));
            } else {
                if (abstractC2770b == null) {
                    str2 = "null/expired ad";
                } else {
                    str2 = "invalid ad of type: " + abstractC2770b;
                }
                C2645m2.this.f24747b.m14635Q();
                if (C2803p.m15039a()) {
                    C2645m2.this.f24747b.m14635Q().m15053b("IncentivizedAdController", GD0.m2530l(z2 ? "adDisplayFailed" : "adHidden", "` callback for ", new StringBuilder("Received `"), str2));
                }
            }
            C2645m2.this.m12986a(abstractC2770b);
            if (z2) {
                AbstractC2850x2.m15560a(this.f24760b, str);
            } else {
                AbstractC2850x2.m15590b(this.f24760b, this.f24759a);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.m12991a("quota_exceeded");
            AbstractC2850x2.m15593b(this.f24763e, appLovinAd, map);
            C2645m2.this.f24747b.m14683g().m12183a(C2595h2.f24256L, (AbstractC2770b) appLovinAd, CollectionUtils.hashMap("error_message", "quota_exceeded"));
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.m12991a("rejected");
            AbstractC2850x2.m15562a(this.f24763e, appLovinAd, map);
            C2645m2.this.f24747b.m14683g().m12183a(C2595h2.f24256L, (AbstractC2770b) appLovinAd, CollectionUtils.hashMap("error_message", "rejected"));
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            C2645m2.this.m12991a("accepted");
            AbstractC2850x2.m15609c(this.f24763e, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            C2645m2.this.m12991a("network_timeout");
            AbstractC2850x2.m15561a(this.f24763e, appLovinAd, i);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", "network_timeout");
            hashMap.put(BackendInternalErrorDeserializer.CODE, String.valueOf(i));
            C2645m2.this.f24747b.m14683g().m12183a(C2595h2.f24256L, (AbstractC2770b) appLovinAd, hashMap);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            AbstractC2850x2.m15563a(this.f24762d, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
            AppLovinAd m14416f = appLovinAd instanceof C2771c ? ((C2771c) appLovinAd).m14416f() : appLovinAd;
            boolean z2 = (m14416f instanceof AbstractC2770b) && ((AbstractC2770b) m14416f).m14314I0();
            C2645m2 c2645m2 = C2645m2.this;
            if (z2) {
                d = 100.0d;
            }
            c2645m2.f24755j = d;
            C2645m2.this.f24754i = z || z2;
            AbstractC2850x2.m15564a(this.f24762d, appLovinAd, C2645m2.this.f24755j, C2645m2.this.f24754i);
        }

        private c(AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
            this.f24759a = appLovinAd;
            this.f24760b = appLovinAdDisplayListener;
            this.f24761c = appLovinAdClickListener;
            this.f24762d = appLovinAdVideoPlaybackListener;
            this.f24763e = appLovinAdRewardListener;
        }

        /* renamed from: a */
        private String m13008a(AbstractC2770b abstractC2770b, boolean z) {
            if (StringUtils.isValidString(abstractC2770b.m14402w())) {
                return abstractC2770b.m14402w();
            }
            if (z) {
                return "ad_display_failure";
            }
            return null;
        }
    }

    public C2645m2(String str, AppLovinSdk appLovinSdk) {
        this.f24747b = appLovinSdk.m15979a();
        this.f24748c = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.f24750e = str;
    }

    /* renamed from: e */
    private void m12997e() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        SoftReference softReference = this.f24751f;
        if (softReference == null || (appLovinAdLoadListener = (AppLovinAdLoadListener) softReference.get()) == null) {
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.INCENTIVIZED_NO_AD_PRELOADED);
    }

    /* renamed from: d */
    public boolean m13003d() {
        return this.f24749d != null;
    }

    /* renamed from: c */
    public String m13002c() {
        return this.f24750e;
    }

    /* renamed from: b */
    public void m13001b(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f24747b.m14635Q();
        if (C2803p.m15039a()) {
            this.f24747b.m14635Q().m15050a("IncentivizedAdController", "User requested preload of incentivized ad...");
        }
        this.f24751f = new SoftReference(appLovinAdLoadListener);
        if (m13003d()) {
            C2803p.m15046h("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.f24749d);
                return;
            }
            return;
        }
        m12990a(new b(appLovinAdLoadListener));
    }

    /* renamed from: a */
    private void m12990a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f24748c.loadNextIncentivizedAd(this.f24750e, appLovinAdLoadListener);
    }

    /* renamed from: a */
    private void m12987a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.f24749d;
        }
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        if (appLovinAdImpl2 != null) {
            m12983a(appLovinAdImpl2, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C2803p.m15046h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m12997e();
        }
    }

    /* renamed from: b */
    public void m12999b(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = m12978a();
        }
        m12987a(appLovinAd, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    /* renamed from: b */
    public void m13000b(AppLovinAd appLovinAd, ViewGroup viewGroup, HN0 hn0, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = m12978a();
        }
        m12988a(appLovinAd, viewGroup, hn0, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    /* renamed from: a */
    private void m12988a(AppLovinAd appLovinAd, ViewGroup viewGroup, HN0 hn0, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.f24749d;
        }
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        if (appLovinAdImpl2 != null) {
            m12984a(appLovinAdImpl2, viewGroup, hn0, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C2803p.m15046h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m12997e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m12994b() {
        String str;
        synchronized (this.f24752g) {
            str = this.f24753h;
        }
        return str;
    }

    /* renamed from: a */
    private void m12985a(AbstractC2770b abstractC2770b, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.f24747b.m14706s0().m12642a((AbstractRunnableC2695n5) new C2872z6(abstractC2770b, appLovinAdRewardListener, this.f24747b), C2609i6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12991a(String str) {
        synchronized (this.f24752g) {
            this.f24753h = str;
        }
    }

    /* renamed from: a */
    public void m12998a(String str, Object obj) {
        this.f24746a.put(str, obj);
    }

    /* renamed from: a */
    private void m12983a(AppLovinAdImpl appLovinAdImpl, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        Map m12719a = AbstractC2615j2.m12719a(appLovinAdImpl);
        CollectionUtils.putStringIfValid("source", "showRewardedAd", m12719a);
        this.f24747b.m14683g().m12568d(C2595h2.f24244F, m12719a);
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, null);
        AppLovinAd m15147a = AbstractC2817t7.m15147a(appLovinAdImpl, this.f24747b);
        String m12980a = m12980a(m15147a, appLovinAdImpl);
        if (StringUtils.isValidString(m12980a)) {
            m12989a(appLovinAdImpl, m12980a, cVar, cVar);
            return;
        }
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.f24747b.m14611A0(), context);
        for (String str : this.f24746a.keySet()) {
            create.setExtraInfo(str, this.f24746a.get(str));
        }
        create.setAdDisplayListener(cVar);
        create.setAdVideoPlaybackListener(cVar);
        create.setAdClickListener(cVar);
        create.showAndRender(m15147a);
        m12985a((AbstractC2770b) m15147a, cVar);
    }

    /* renamed from: a */
    private void m12984a(AppLovinAdImpl appLovinAdImpl, ViewGroup viewGroup, HN0 hn0, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        Map m12719a = AbstractC2615j2.m12719a(appLovinAdImpl);
        CollectionUtils.putStringIfValid("source", "showRewardedAdView", m12719a);
        this.f24747b.m14683g().m12568d(C2595h2.f24244F, m12719a);
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, null);
        AppLovinAd m15147a = AbstractC2817t7.m15147a(appLovinAdImpl, this.f24747b);
        String m12980a = m12980a(m15147a, appLovinAdImpl);
        if (StringUtils.isValidString(m12980a)) {
            m12989a(appLovinAdImpl, m12980a, cVar, cVar);
            return;
        }
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.f24747b.m14611A0(), context);
        for (String str : this.f24746a.keySet()) {
            create.setExtraInfo(str, this.f24746a.get(str));
        }
        create.setAdDisplayListener(cVar);
        create.setAdVideoPlaybackListener(cVar);
        create.setAdClickListener(cVar);
        create.showAndRender(m15147a, viewGroup, hn0);
        m12985a((AbstractC2770b) m15147a, cVar);
    }

    /* renamed from: a */
    private String m12980a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2) {
        if (appLovinAd == null) {
            C2803p.m15046h("IncentivizedAdController", "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.: " + appLovinAd2);
            return "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.";
        }
        if (appLovinAd2.getType() == AppLovinAdType.INCENTIVIZED) {
            return null;
        }
        C2803p.m15046h("IncentivizedAdController", "Attempting to display ad with invalid ad type: " + appLovinAd2.getType());
        return "Attempting to display ad with invalid ad type";
    }

    /* renamed from: a */
    private void m12989a(AppLovinAd appLovinAd, String str, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, InterfaceC2712p2 interfaceC2712p2) {
        AbstractC2850x2.m15564a(appLovinAdVideoPlaybackListener, appLovinAd, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false);
        AbstractC2850x2.m15560a(interfaceC2712p2, str);
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
        CollectionUtils.putStringIfValid("source", "rewardedAdShowFailed", m12719a);
        CollectionUtils.putStringIfValid("error_message", str, m12719a);
        this.f24747b.m14683g().m12568d(C2595h2.f24250I, m12719a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12986a(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAd2 = this.f24749d;
        if (appLovinAd2 == null) {
            return;
        }
        if (!(appLovinAd2 instanceof C2771c)) {
            if (appLovinAd == appLovinAd2) {
                this.f24749d = null;
            }
        } else {
            C2771c c2771c = (C2771c) appLovinAd2;
            if (c2771c.m14416f() == null || appLovinAd == c2771c.m14416f()) {
                this.f24749d = null;
            }
        }
    }

    /* renamed from: a */
    private AppLovinAdRewardListener m12978a() {
        return new a();
    }
}
