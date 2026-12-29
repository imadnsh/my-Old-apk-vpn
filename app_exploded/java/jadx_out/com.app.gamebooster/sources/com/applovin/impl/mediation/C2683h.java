package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2608i5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2852x4;
import com.applovin.impl.C2854x6;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0804Lz;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.HN0;
import p000.RunnableC11336hr2;
import p000.RunnableC12808qs1;
import p000.RunnableC1397V5;
import p000.RunnableC7631ln;
import p000.Zn2;

/* renamed from: com.applovin.impl.mediation.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2683h {

    /* renamed from: b */
    private final C2782l f25063b;

    /* renamed from: c */
    private final C2803p f25064c;

    /* renamed from: d */
    private final String f25065d;

    /* renamed from: e */
    private final C2703o3 f25066e;

    /* renamed from: f */
    private final String f25067f;

    /* renamed from: g */
    private MaxAdapter f25068g;

    /* renamed from: h */
    private String f25069h;

    /* renamed from: i */
    private AbstractC2546c3 f25070i;

    /* renamed from: j */
    private View f25071j;

    /* renamed from: k */
    private MaxNativeAd f25072k;

    /* renamed from: l */
    private MaxNativeAdView f25073l;

    /* renamed from: m */
    private ViewGroup f25074m;

    /* renamed from: o */
    private MaxAdapterResponseParameters f25076o;

    /* renamed from: s */
    private final boolean f25080s;

    /* renamed from: a */
    private final Handler f25062a = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    private final b f25075n = new b(this, null);

    /* renamed from: p */
    private final AtomicBoolean f25077p = new AtomicBoolean(true);

    /* renamed from: q */
    private final AtomicBoolean f25078q = new AtomicBoolean(false);

    /* renamed from: r */
    private final AtomicBoolean f25079r = new AtomicBoolean(false);

    /* renamed from: com.applovin.impl.mediation.h$a */
    public class a implements MaxSignalCollectionListener {

        /* renamed from: a */
        final /* synthetic */ C2608i5 f25081a;

        /* renamed from: b */
        final /* synthetic */ C2852x4 f25082b;

        public a(C2608i5 c2608i5, C2852x4 c2852x4) {
            this.f25081a = c2608i5;
            this.f25082b = c2852x4;
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollected(String str) {
            if (this.f25081a.m12625y() && TextUtils.isEmpty(str)) {
                this.f25082b.m15671a(new MaxErrorImpl("Signal is not a valid string"));
            } else {
                this.f25082b.m15676b(str);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollectionFailed(String str) {
            this.f25082b.m15671a(new MaxErrorImpl(str));
        }
    }

    /* renamed from: com.applovin.impl.mediation.h$b */
    public class b implements MaxInterstitialAdapterListener, MaxAppOpenAdapterListener, MaxRewardedAdapterListener, MaxAdViewAdapterListener, MaxNativeAdAdapterListener {

        /* renamed from: a */
        private MediationServiceImpl.C2656b f25084a;

        private b() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked() {
            onAdViewAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAdViewAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded() {
            onAdViewAdExpanded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden() {
            onAdViewAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad ad failed to load with error: " + maxAdapterError);
            }
            m13463a("onAdViewAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view) {
            onAdViewAdLoaded(view, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked() {
            onAppOpenAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAppOpenAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden() {
            onAppOpenAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad failed to load with error: " + maxAdapterError);
            }
            m13463a("onAppOpenAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded() {
            onAppOpenAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked() {
            onInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden() {
            onInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad failed to load with error " + maxAdapterError);
            }
            m13463a("onInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded() {
            onInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked() {
            onNativeAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdDisplayed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": native ad displayed with extra info: " + bundle);
            }
            m13461a("onNativeAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": native ad ad failed to load with error: " + maxAdapterError);
            }
            m13463a("onNativeAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": native ad loaded with extra info: " + bundle);
            }
            C2683h.this.f25072k = maxNativeAd;
            m13470c("onNativeAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked() {
            onRewardedAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden() {
            onRewardedAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            m13463a("onRewardedAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded() {
            onRewardedAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onUserRewarded(MaxReward maxReward) {
            onUserRewarded(maxReward, null);
        }

        public /* synthetic */ b(C2683h c2683h, a aVar) {
            this();
        }

        /* renamed from: b */
        private void m13467b(String str, Bundle bundle) {
            if (C2683h.this.f25070i.m11964x().compareAndSet(false, true)) {
                m13462a(str, this.f25084a, new RunnableC2685j(this, bundle, 2));
            }
        }

        /* renamed from: c */
        private void m13470c(String str, Bundle bundle) {
            if (!C2683h.this.f25070i.m11964x().get()) {
                C2683h.this.f25079r.set(true);
                m13462a(str, this.f25084a, new RunnableC2685j(this, bundle, 0));
                return;
            }
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15053b("MediationAdapterWrapper", C2683h.this.f25067f + ": blocking ad loaded callback for " + C2683h.this.f25070i + " since onAdHidden() has been called");
            }
            C2683h.this.f25063b.m14709u().m14548a(C2683h.this.f25070i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m13471d(Bundle bundle) {
            this.f25084a.m13109a(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public /* synthetic */ void m13473e(Bundle bundle) {
            this.f25084a.m13109a(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public /* synthetic */ void m13475f(Bundle bundle) {
            this.f25084a.m13109a(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public /* synthetic */ void m13477g(Bundle bundle) {
            this.f25084a.m13113c(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public /* synthetic */ void m13479h(Bundle bundle) {
            this.f25084a.m13113c(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public /* synthetic */ void m13481i(Bundle bundle) {
            this.f25084a.m13115e(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public /* synthetic */ void m13483j(Bundle bundle) {
            if (C2683h.this.f25078q.compareAndSet(false, true)) {
                this.f25084a.m13116f(C2683h.this.f25070i, bundle);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad clicked with extra info: " + bundle);
            }
            m13462a("onAdViewAdClicked", this.f25084a, new RunnableC2685j(this, bundle, 3));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad collapsed");
            }
            m13462a("onAdViewAdCollapsed", this.f25084a, new Runnable() { // from class: com.applovin.impl.mediation.l
                @Override // java.lang.Runnable
                public final void run() {
                    C2683h.b.this.m13450a();
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad failed to display with error: " + maxAdapterError);
            }
            m13464a("onAdViewAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad displayed with extra info: " + bundle);
            }
            m13461a("onAdViewAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad expanded");
            }
            m13462a("onAdViewAdExpanded", this.f25084a, new RunnableC2685j(this, bundle, 9));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad hidden with extra info: " + bundle);
            }
            m13467b("onAdViewAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": adview ad loaded with extra info: " + bundle);
            }
            C2683h.this.f25071j = view;
            m13470c("onAdViewAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad clicked with extra info: " + bundle);
            }
            m13462a("onAppOpenAdClicked", this.f25084a, new RunnableC2685j(this, bundle, 8));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad display failed with error: " + maxAdapterError);
            }
            m13464a("onAppOpenAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad displayed with extra info: " + bundle);
            }
            m13461a("onAppOpenAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad hidden with extra info: " + bundle);
            }
            m13467b("onAppOpenAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": app open ad loaded with extra info: " + bundle);
            }
            m13470c("onAppOpenAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad clicked with extra info: " + bundle);
            }
            m13462a("onInterstitialAdClicked", this.f25084a, new RunnableC2685j(this, bundle, 7));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad failed to display with error " + maxAdapterError);
            }
            m13464a("onInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad displayed with extra info: " + bundle);
            }
            m13461a("onInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad hidden with extra info " + bundle);
            }
            m13467b("onInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": interstitial ad loaded with extra info: " + bundle);
            }
            m13470c("onInterstitialAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": native ad clicked");
            }
            m13462a("onNativeAdClicked", this.f25084a, new RunnableC2685j(this, bundle, 1));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad clicked with extra info: " + bundle);
            }
            m13462a("onRewardedAdClicked", this.f25084a, new RunnableC2685j(this, bundle, 4));
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15057k("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad display failed with error: " + maxAdapterError);
            }
            m13464a("onRewardedAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad displayed with extra info: " + bundle);
            }
            m13461a("onRewardedAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad hidden with extra info: " + bundle);
            }
            m13467b("onRewardedAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded(Bundle bundle) {
            C2803p unused = C2683h.this.f25064c;
            if (C2803p.m15039a()) {
                C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": rewarded ad loaded with extra info: " + bundle);
            }
            m13470c("onRewardedAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onUserRewarded(MaxReward maxReward, Bundle bundle) {
            if (C2683h.this.f25070i instanceof C2586g3) {
                C2586g3 c2586g3 = (C2586g3) C2683h.this.f25070i;
                if (c2586g3.m12360w0().compareAndSet(false, true)) {
                    C2803p unused = C2683h.this.f25064c;
                    if (C2803p.m15039a()) {
                        C2683h.this.f25064c.m15054d("MediationAdapterWrapper", C2683h.this.f25067f + ": user was rewarded: " + maxReward);
                    }
                    m13462a("onUserRewarded", this.f25084a, new RunnableC2688m(this, c2586g3, maxReward, bundle, 0));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m13465b(Bundle bundle) {
            this.f25084a.m13114d(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13453a(MediationServiceImpl.C2656b c2656b) {
            if (c2656b != null) {
                this.f25084a = c2656b;
                return;
            }
            throw new IllegalArgumentException("No listener specified");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m13468c(Bundle bundle) {
            this.f25084a.m13109a(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13463a(String str, MaxError maxError) {
            if (C2683h.this.f25070i.m11964x().get()) {
                C2803p unused = C2683h.this.f25064c;
                if (C2803p.m15039a()) {
                    C2683h.this.f25064c.m15053b("MediationAdapterWrapper", C2683h.this.f25067f + ": blocking ad load failed callback for " + C2683h.this.f25070i + " since onAdHidden() has been called");
                }
                C2683h.this.f25063b.m14709u().m14548a(C2683h.this.f25070i, str);
                return;
            }
            m13462a(str, this.f25084a, new RunnableC2685j(this, maxError, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13458a(MaxError maxError) {
            if (C2683h.this.f25078q.compareAndSet(false, true)) {
                this.f25084a.onAdLoadFailed(C2683h.this.f25069h, maxError);
            }
        }

        /* renamed from: a */
        private void m13461a(String str, Bundle bundle) {
            if (C2683h.this.f25070i.m11964x().get()) {
                C2803p unused = C2683h.this.f25064c;
                if (C2803p.m15039a()) {
                    C2683h.this.f25064c.m15053b("MediationAdapterWrapper", C2683h.this.f25067f + ": blocking ad displayed callback for " + C2683h.this.f25070i + " since onAdHidden() has been called");
                }
                C2683h.this.f25063b.m14709u().m14548a(C2683h.this.f25070i, str);
                return;
            }
            if (!((Boolean) C2683h.this.f25063b.m14652a(AbstractC2833v3.f26162I8)).booleanValue()) {
                if (C2683h.this.f25070i.m11961u().compareAndSet(false, true)) {
                    m13462a(str, this.f25084a, new RunnableC2685j(this, bundle, 6));
                    return;
                }
                return;
            }
            m13462a(str, this.f25084a, new RunnableC2685j(this, bundle, 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13464a(String str, MaxError maxError, Bundle bundle) {
            if (C2683h.this.f25070i.m11964x().get()) {
                C2803p unused = C2683h.this.f25064c;
                if (C2803p.m15039a()) {
                    C2683h.this.f25064c.m15053b("MediationAdapterWrapper", C2683h.this.f25067f + ": blocking ad display failed callback for " + C2683h.this.f25070i + " since onAdHidden() has been called");
                }
                C2683h.this.f25063b.m14709u().m14548a(C2683h.this.f25070i, str);
                return;
            }
            m13462a(str, this.f25084a, new RunnableC2686k(this, maxError, bundle, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13459a(MaxError maxError, Bundle bundle) {
            this.f25084a.m13110a(C2683h.this.f25070i, maxError, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13452a(C2586g3 c2586g3, MaxReward maxReward, Bundle bundle) {
            this.f25084a.m13111a(c2586g3, maxReward, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13451a(Bundle bundle) {
            this.f25084a.m13109a(C2683h.this.f25070i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13450a() {
            this.f25084a.onAdCollapsed(C2683h.this.f25070i);
        }

        /* renamed from: a */
        private void m13462a(String str, MaxAdListener maxAdListener, Runnable runnable) {
            C2683h.this.f25062a.post(new RunnableC2688m(this, runnable, maxAdListener, str, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13460a(Runnable runnable, MaxAdListener maxAdListener, String str) {
            try {
                runnable.run();
            } catch (Throwable th) {
                C2803p.m15043c("MediationAdapterWrapper", AbstractC9327Mm1.m4812s("Failed to forward call (", str, ") to ", maxAdListener != null ? maxAdListener.getClass().getName() : null), th);
                C2683h.this.f25063b.m14617E().m14053a("MediationAdapterWrapper", str, th, CollectionUtils.hashMap("adapter_class", C2683h.this.f25066e.m13568b()));
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.h$c */
    public static class c implements MaxAdapter.OnCompletionListener {

        /* renamed from: a */
        private final C2782l f25086a;

        /* renamed from: b */
        private final C2703o3 f25087b;

        /* renamed from: c */
        private final long f25088c;

        /* renamed from: d */
        private final MaxAdapter.OnCompletionListener f25089d;

        public c(C2782l c2782l, C2703o3 c2703o3, long j, MaxAdapter.OnCompletionListener onCompletionListener) {
            this.f25086a = c2782l;
            this.f25087b = c2703o3;
            this.f25088c = j;
            this.f25089d = onCompletionListener;
        }

        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
        public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC2686k(this, initializationStatus, str, 1), this.f25087b.m13585h());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13491a(MaxAdapter.InitializationStatus initializationStatus, String str) {
            this.f25086a.m14642U().m13364a(this.f25087b, SystemClock.elapsedRealtime() - this.f25088c, initializationStatus, str);
            MaxAdapter.OnCompletionListener onCompletionListener = this.f25089d;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(initializationStatus, str);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.h$d */
    public class d extends AbstractRunnableC2695n5 {

        /* renamed from: g */
        private final WeakReference f25090g;

        public /* synthetic */ d(C2683h c2683h, a aVar) {
            this();
        }

        /* renamed from: b */
        private void m13492b(AbstractC2546c3 abstractC2546c3) {
            if (abstractC2546c3 != null) {
                this.f25138a.m14673b0().m15849a(abstractC2546c3);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2683h.this.f25078q.get()) {
                return;
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, C2683h.this.f25067f + " is timing out " + C2683h.this.f25070i + "...");
            }
            m13492b(C2683h.this.f25070i);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5101, "Adapter timed out");
            b bVar = (b) this.f25090g.get();
            if (bVar != null) {
                bVar.m13463a(this.f25139b, maxErrorImpl);
            }
        }

        private d() {
            super("TaskTimeoutMediatedAd", C2683h.this.f25063b);
            this.f25090g = new WeakReference(C2683h.this.f25075n);
        }
    }

    public C2683h(C2703o3 c2703o3, MaxAdapter maxAdapter, boolean z, C2782l c2782l) {
        if (c2703o3 == null) {
            throw new IllegalArgumentException("No adapter name specified");
        }
        if (maxAdapter == null) {
            throw new IllegalArgumentException("No adapter specified");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f25065d = c2703o3.m13572c();
        this.f25068g = maxAdapter;
        this.f25063b = c2782l;
        this.f25064c = c2782l.m14635Q();
        this.f25066e = c2703o3;
        this.f25067f = maxAdapter.getClass().getSimpleName();
        this.f25080s = z;
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.f25067f, "'}", new StringBuilder("MediationAdapterWrapper{adapterTag='"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public /* synthetic */ void m13421l() {
        m13393a("destroy");
        MaxAdapter maxAdapter = this.f25068g;
        if (maxAdapter != null) {
            this.f25068g = null;
            maxAdapter.onDestroy();
        } else if (C2803p.m15039a()) {
            this.f25064c.m15057k("MediationAdapterWrapper", "Mediation adapter '" + this.f25067f + "' is already destroyed");
        }
        this.f25071j = null;
        this.f25072k = null;
        this.f25073l = null;
        this.f25074m = null;
    }

    /* renamed from: h */
    public ViewGroup m13445h() {
        return this.f25074m;
    }

    /* renamed from: i */
    public String m13446i() {
        MaxAdapter maxAdapter = this.f25068g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getSdkVersion();
        } catch (Throwable th) {
            C2803p.m15043c("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.f25065d, th);
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", "sdk_version", th, CollectionUtils.hashMap("adapter_class", this.f25066e.m13568b()));
            m13393a("sdk_version");
            this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), "sdk_version", this.f25070i);
            return null;
        }
    }

    /* renamed from: j */
    public boolean m13447j() {
        return this.f25078q.get() && this.f25079r.get();
    }

    /* renamed from: k */
    public boolean m13448k() {
        return this.f25077p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13402b(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxAppOpenAdapter) this.f25068g).loadAppOpenAd(maxAdapterResponseParameters, activity, this.f25075n);
    }

    /* renamed from: c */
    public MediationServiceImpl.C2656b m13440c() {
        return this.f25075n.f25084a;
    }

    /* renamed from: d */
    public View m13441d() {
        return this.f25071j;
    }

    /* renamed from: e */
    public MaxNativeAd m13442e() {
        return this.f25072k;
    }

    /* renamed from: f */
    public MaxNativeAdView m13443f() {
        return this.f25073l;
    }

    /* renamed from: g */
    public String m13444g() {
        return this.f25065d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13407c(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedAdapter) this.f25068g).loadRewardedAd(maxAdapterResponseParameters, activity, this.f25075n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m13410d(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MediationAdapterBase) this.f25068g).loadNativeAd(maxAdapterResponseParameters, activity, this.f25075n);
    }

    /* renamed from: a */
    public void m13433a(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        m13403b("initialize", new RunnableC1397V5((Object) this, (Object) onCompletionListener, (Object) maxAdapterInitializationParameters, activity, 27));
    }

    /* renamed from: b */
    public void m13439b(AbstractC2546c3 abstractC2546c3, final Activity activity) {
        Runnable runnable;
        if (m13396a(abstractC2546c3, activity)) {
            if (abstractC2546c3.getFormat() == MaxAdFormat.INTERSTITIAL) {
                final int i = 0;
                runnable = new Runnable(this) { // from class: Gz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f5415b;

                    {
                        this.f5415b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                this.f5415b.m13381a(activity);
                                break;
                            case 1:
                                this.f5415b.m13399b(activity);
                                break;
                            default:
                                this.f5415b.m13405c(activity);
                                break;
                        }
                    }
                };
            } else if (abstractC2546c3.getFormat() == MaxAdFormat.APP_OPEN) {
                final int i2 = 1;
                runnable = new Runnable(this) { // from class: Gz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f5415b;

                    {
                        this.f5415b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                this.f5415b.m13381a(activity);
                                break;
                            case 1:
                                this.f5415b.m13399b(activity);
                                break;
                            default:
                                this.f5415b.m13405c(activity);
                                break;
                        }
                    }
                };
            } else if (abstractC2546c3.getFormat() == MaxAdFormat.REWARDED) {
                final int i3 = 2;
                runnable = new Runnable(this) { // from class: Gz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f5415b;

                    {
                        this.f5415b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                this.f5415b.m13381a(activity);
                                break;
                            case 1:
                                this.f5415b.m13399b(activity);
                                break;
                            default:
                                this.f5415b.m13405c(activity);
                                break;
                        }
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + abstractC2546c3 + ": " + abstractC2546c3.getFormat() + " is not a supported ad format");
            }
            m13392a(runnable, abstractC2546c3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13387a(MaxAdapter.OnCompletionListener onCompletionListener, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (C2803p.m15039a()) {
            this.f25064c.m15050a("MediationAdapterWrapper", "Initializing " + this.f25067f + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.f25066e.m13594r());
        }
        this.f25068g.initialize(maxAdapterInitializationParameters, activity, new c(this.f25063b, this.f25066e, elapsedRealtime, onCompletionListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13405c(Activity activity) {
        ((MaxRewardedAdapter) this.f25068g).showRewardedAd(this.f25076o, activity, this.f25075n);
    }

    /* renamed from: a */
    public void m13436a(String str, AbstractC2546c3 abstractC2546c3) {
        this.f25069h = str;
        this.f25070i = abstractC2546c3;
    }

    /* renamed from: a */
    public void m13435a(MaxNativeAdView maxNativeAdView) {
        this.f25073l = maxNativeAdView;
    }

    /* renamed from: a */
    public void m13431a(ViewGroup viewGroup) {
        this.f25074m = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13399b(Activity activity) {
        ((MaxAppOpenAdapter) this.f25068g).showAppOpenAd(this.f25076o, activity, this.f25075n);
    }

    /* renamed from: a */
    public void m13437a(String str, final MaxAdapterResponseParameters maxAdapterResponseParameters, AbstractC2546c3 abstractC2546c3, final Activity activity, MediationServiceImpl.C2656b c2656b) {
        Runnable runnableC1397V5;
        if (abstractC2546c3 != null) {
            if (!this.f25077p.get()) {
                String str2 = "Mediation adapter '" + this.f25067f + "' was disabled due to earlier failures. Loading ads with this adapter is disabled.";
                C2803p.m15046h("MediationAdapterWrapper", str2);
                c2656b.onAdLoadFailed(str, new MaxErrorImpl(-1, str2));
                return;
            }
            this.f25076o = maxAdapterResponseParameters;
            this.f25075n.m13453a(c2656b);
            MaxAdFormat format = abstractC2546c3.getFormat();
            if (format == MaxAdFormat.INTERSTITIAL) {
                final int i = 0;
                runnableC1397V5 = new Runnable(this) { // from class: Hz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f6125b;

                    {
                        this.f6125b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                this.f6125b.m13389a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f6125b.m13402b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f6125b.m13407c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f6125b.m13410d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.APP_OPEN) {
                final int i2 = 1;
                runnableC1397V5 = new Runnable(this) { // from class: Hz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f6125b;

                    {
                        this.f6125b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                this.f6125b.m13389a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f6125b.m13402b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f6125b.m13407c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f6125b.m13410d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.REWARDED) {
                final int i3 = 2;
                runnableC1397V5 = new Runnable(this) { // from class: Hz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f6125b;

                    {
                        this.f6125b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                this.f6125b.m13389a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f6125b.m13402b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f6125b.m13407c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f6125b.m13410d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else if (format == MaxAdFormat.NATIVE) {
                final int i4 = 3;
                runnableC1397V5 = new Runnable(this) { // from class: Hz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f6125b;

                    {
                        this.f6125b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                this.f6125b.m13389a(maxAdapterResponseParameters, activity);
                                break;
                            case 1:
                                this.f6125b.m13402b(maxAdapterResponseParameters, activity);
                                break;
                            case 2:
                                this.f6125b.m13407c(maxAdapterResponseParameters, activity);
                                break;
                            default:
                                this.f6125b.m13410d(maxAdapterResponseParameters, activity);
                                break;
                        }
                    }
                };
            } else {
                if (format.isAdViewAd()) {
                    runnableC1397V5 = new RunnableC1397V5((Object) this, (Object) maxAdapterResponseParameters, (Object) format, activity, 28);
                    m13394a("load_ad", format, new RunnableC12808qs1(this, abstractC2546c3, runnableC1397V5, 19));
                    return;
                }
                throw new IllegalStateException("Failed to load " + abstractC2546c3 + ": " + abstractC2546c3.getFormat() + " is not a supported ad format");
            }
            m13394a("load_ad", format, new RunnableC12808qs1(this, abstractC2546c3, runnableC1397V5, 19));
            return;
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13400b(ViewGroup viewGroup, HN0 hn0, Activity activity) {
        ((MaxRewardedAdViewAdapter) this.f25068g).showRewardedAd(this.f25076o, viewGroup, hn0, activity, this.f25075n);
    }

    /* renamed from: b */
    public String m13438b() {
        MaxAdapter maxAdapter = this.f25068g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getAdapterVersion();
        } catch (Throwable th) {
            C2803p.m15043c("MediationAdapterWrapper", "Failed to get adapter version for " + this.f25065d, th);
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", "adapter_version", th, CollectionUtils.hashMap("adapter_class", this.f25066e.m13568b()));
            m13393a("adapter_version");
            this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), "adapter_version", this.f25070i);
            return null;
        }
    }

    /* renamed from: b */
    private void m13403b(String str, Runnable runnable) {
        m13394a(str, (MaxAdFormat) null, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13389a(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxInterstitialAdapter) this.f25068g).loadInterstitialAd(maxAdapterResponseParameters, activity, this.f25075n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13390a(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        ((MaxAdViewAdapter) this.f25068g).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, this.f25075n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13383a(AbstractC2546c3 abstractC2546c3, Runnable runnable) {
        m13386a(this.f25066e, abstractC2546c3);
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start loading ad for " + this.f25065d + " due to: " + th;
            C2803p.m15046h("MediationAdapterWrapper", str);
            this.f25075n.m13463a("load_ad", new MaxErrorImpl(-1, str));
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", "load_ad", th, CollectionUtils.hashMap("adapter_class", this.f25066e.m13568b()));
            m13393a("load_ad");
            this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), "load_ad", this.f25070i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13381a(Activity activity) {
        ((MaxInterstitialAdapter) this.f25068g).showInterstitialAd(this.f25076o, activity, this.f25075n);
    }

    /* renamed from: a */
    public void m13432a(AbstractC2546c3 abstractC2546c3, final ViewGroup viewGroup, final HN0 hn0, final Activity activity) {
        Runnable runnable;
        if (m13396a(abstractC2546c3, activity)) {
            if (abstractC2546c3.getFormat() == MaxAdFormat.INTERSTITIAL) {
                final int i = 1;
                runnable = new Runnable(this) { // from class: Fz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f4712b;

                    {
                        this.f4712b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                this.f4712b.m13400b(viewGroup, hn0, activity);
                                break;
                            default:
                                this.f4712b.m13382a(viewGroup, hn0, activity);
                                break;
                        }
                    }
                };
            } else if (abstractC2546c3.getFormat() == MaxAdFormat.REWARDED) {
                final int i2 = 0;
                runnable = new Runnable(this) { // from class: Fz2

                    /* renamed from: b */
                    public final /* synthetic */ C2683h f4712b;

                    {
                        this.f4712b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                this.f4712b.m13400b(viewGroup, hn0, activity);
                                break;
                            default:
                                this.f4712b.m13382a(viewGroup, hn0, activity);
                                break;
                        }
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + abstractC2546c3 + ": " + abstractC2546c3.getFormat() + " is not a supported ad format");
            }
            m13392a(runnable, abstractC2546c3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13382a(ViewGroup viewGroup, HN0 hn0, Activity activity) {
        ((MaxInterstitialAdViewAdapter) this.f25068g).showInterstitialAd(this.f25076o, viewGroup, hn0, activity, this.f25075n);
    }

    /* renamed from: a */
    private boolean m13396a(AbstractC2546c3 abstractC2546c3, Activity activity) {
        if (abstractC2546c3 != null) {
            if (abstractC2546c3.m11917B() == null) {
                C2803p.m15046h("MediationAdapterWrapper", "Adapter has been garbage collected");
                this.f25075n.m13464a("ad_show", new MaxErrorImpl(-1, "Adapter has been garbage collected"), (Bundle) null);
                return false;
            }
            if (abstractC2546c3.m11917B() == this) {
                if (activity == null && MaxAdFormat.APP_OPEN != abstractC2546c3.getFormat()) {
                    throw new IllegalArgumentException("No activity specified");
                }
                if (!this.f25077p.get()) {
                    String str = "Mediation adapter '" + this.f25067f + "' is disabled. Showing ads with this adapter is disabled.";
                    C2803p.m15046h("MediationAdapterWrapper", str);
                    this.f25075n.m13464a("ad_show", new MaxErrorImpl(-1, str), (Bundle) null);
                    return false;
                }
                if (m13447j()) {
                    return true;
                }
                throw new IllegalStateException(AbstractC0804Lz.m4595l(this.f25067f, "' does not have an ad loaded. Please load an ad first", new StringBuilder("Mediation adapter '")));
            }
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    /* renamed from: a */
    private void m13392a(Runnable runnable, AbstractC2546c3 abstractC2546c3) {
        abstractC2546c3.m11952g0();
        m13394a("show_ad", abstractC2546c3.getFormat(), new RunnableC11336hr2(20, this, runnable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13391a(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start displaying ad for " + this.f25065d + " due to: " + th;
            C2803p.m15046h("MediationAdapterWrapper", str);
            this.f25075n.m13464a("show_ad", new MaxErrorImpl(-1, str), (Bundle) null);
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", "show_ad", th, CollectionUtils.hashMap("adapter_class", this.f25066e.m13568b()));
            m13393a("show_ad");
            this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), "show_ad", this.f25070i);
        }
    }

    /* renamed from: a */
    public void m13434a(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, C2608i5 c2608i5, Activity activity, C2852x4 c2852x4) {
        if (c2852x4 != null) {
            if (!this.f25077p.get()) {
                C2803p.m15046h("MediationAdapterWrapper", "Mediation adapter '" + this.f25067f + "' is disabled. Signal collection ads with this adapter is disabled.");
                c2852x4.m15671a(new MaxErrorImpl(AbstractC0804Lz.m4595l(this.f25067f, ") is disabled", new StringBuilder("The adapter ("))));
                return;
            }
            MaxAdapter maxAdapter = this.f25068g;
            if (maxAdapter instanceof MaxSignalProvider) {
                m13403b("collect_signal", new RunnableC7631ln(this, (MaxSignalProvider) maxAdapter, maxAdapterSignalCollectionParameters, activity, c2608i5, c2852x4, 5));
                return;
            } else {
                c2852x4.m15671a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_NOT_SUPPORTED, AbstractC0804Lz.m4595l(this.f25067f, ") does not support signal collection", new StringBuilder("The adapter ("))));
                return;
            }
        }
        throw new IllegalArgumentException("No callback specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13388a(MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, C2608i5 c2608i5, C2852x4 c2852x4) {
        try {
            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new a(c2608i5, c2852x4));
        } catch (Throwable th) {
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl("Failed signal collection for " + this.f25065d + " due to: " + th);
            C2803p.m15046h("MediationAdapterWrapper", maxErrorImpl.getMessage());
            c2852x4.m15671a(maxErrorImpl);
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", "collect_signal", th, CollectionUtils.hashMap("adapter_class", this.f25066e.m13568b()));
            m13393a("collect_signal");
            this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), "collect_signal", this.f25070i);
        }
        if (!c2852x4.m15680d() && c2608i5.m13589m() == 0) {
            if (C2803p.m15039a()) {
                this.f25064c.m15050a("MediationAdapterWrapper", "Failing signal collection " + c2608i5 + " since it has 0 timeout");
            }
            c2852x4.m15671a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, AbstractC0804Lz.m4595l(this.f25067f, ") has 0 timeout", new StringBuilder("The adapter ("))));
        }
    }

    /* renamed from: a */
    public void m13430a() {
        if (this.f25080s) {
            return;
        }
        m13403b("destroy", new Zn2(this, 23));
    }

    /* renamed from: a */
    private void m13386a(C2703o3 c2703o3, AbstractC2546c3 abstractC2546c3) {
        m13385a(new d(this, null), c2703o3, abstractC2546c3);
    }

    /* renamed from: a */
    private void m13385a(AbstractRunnableC2695n5 abstractRunnableC2695n5, C2703o3 c2703o3, AbstractC2546c3 abstractC2546c3) {
        long m13589m = c2703o3.m13589m();
        if (m13589m <= 0) {
            if (C2803p.m15039a()) {
                C2803p c2803p = this.f25064c;
                StringBuilder sb = new StringBuilder("Non-positive timeout set for ");
                if (abstractC2546c3 != null) {
                    c2703o3 = abstractC2546c3;
                }
                sb.append(c2703o3);
                sb.append(", not scheduling a timeout");
                c2803p.m15050a("MediationAdapterWrapper", sb.toString());
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            C2803p c2803p2 = this.f25064c;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(m13589m, "Setting timeout ", "ms for ");
            if (abstractC2546c3 != null) {
                c2703o3 = abstractC2546c3;
            }
            m4815v.append(c2703o3);
            c2803p2.m15050a("MediationAdapterWrapper", m4815v.toString());
        }
        this.f25063b.m14706s0().m12643a(abstractRunnableC2695n5, C2609i6.b.TIMEOUT, m13589m);
    }

    /* renamed from: a */
    private void m13393a(String str) {
        if (C2803p.m15039a()) {
            this.f25064c.m15054d("MediationAdapterWrapper", GD0.m2530l(this.f25067f, " as disabled due to: ", new StringBuilder("Marking "), str));
        }
        this.f25077p.set(false);
    }

    /* renamed from: a */
    private void m13394a(String str, MaxAdFormat maxAdFormat, Runnable runnable) {
        RunnableC12808qs1 runnableC12808qs1 = new RunnableC12808qs1(this, str, runnable, 18);
        if (m13397a(str, maxAdFormat)) {
            this.f25062a.post(runnableC12808qs1);
            return;
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ":");
        m4816w.append(this.f25066e.m13572c());
        C2854x6 c2854x6 = new C2854x6(this.f25063b, m4816w.toString(), runnableC12808qs1);
        if (((Boolean) this.f25063b.m14652a(C2548c5.f23622Z)).booleanValue()) {
            this.f25063b.m14706s0().m12645a(c2854x6, this.f25066e);
        } else {
            this.f25063b.m14706s0().m12641a(c2854x6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13395a(String str, Runnable runnable) {
        try {
            if (C2803p.m15039a()) {
                this.f25064c.m15050a("MediationAdapterWrapper", this.f25067f + ": running " + str + "...");
            }
            runnable.run();
            if (C2803p.m15039a()) {
                this.f25064c.m15050a("MediationAdapterWrapper", this.f25067f + ": finished " + str + "");
            }
        } catch (Throwable th) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed operation ", str, " for ");
            m4597n.append(this.f25065d);
            C2803p.m15043c("MediationAdapterWrapper", m4597n.toString(), th);
            m13393a("fail_" + str);
            if (!str.equals("destroy")) {
                this.f25063b.m14643V().m13374a(this.f25066e.m13568b(), str, this.f25070i);
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("is_wrapper", "true");
            CollectionUtils.putStringIfValid("adapter_class", this.f25066e.m13568b(), hashMap);
            this.f25063b.m14617E().m14053a("MediationAdapterWrapper", str, th, hashMap);
        }
    }

    /* renamed from: a */
    private boolean m13397a(String str, MaxAdFormat maxAdFormat) {
        Boolean m11957j0;
        Boolean m11959l0;
        Boolean m11958k0;
        MaxAdapter maxAdapter = this.f25068g;
        if (maxAdapter == null) {
            return this.f25066e.m13594r();
        }
        if ("initialize".equals(str)) {
            Boolean shouldInitializeOnUiThread = maxAdapter.shouldInitializeOnUiThread();
            if (shouldInitializeOnUiThread != null) {
                return shouldInitializeOnUiThread.booleanValue();
            }
        } else if ("collect_signal".equals(str)) {
            Boolean shouldCollectSignalsOnUiThread = maxAdapter.shouldCollectSignalsOnUiThread();
            if (shouldCollectSignalsOnUiThread != null) {
                return shouldCollectSignalsOnUiThread.booleanValue();
            }
        } else if ("load_ad".equals(str) && maxAdFormat != null) {
            AbstractC2546c3 abstractC2546c3 = this.f25070i;
            if (abstractC2546c3 != null && (m11958k0 = abstractC2546c3.m11958k0()) != null) {
                return m11958k0.booleanValue();
            }
            Boolean shouldLoadAdsOnUiThread = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (shouldLoadAdsOnUiThread != null) {
                return shouldLoadAdsOnUiThread.booleanValue();
            }
        } else if ("show_ad".equals(str) && maxAdFormat != null) {
            AbstractC2546c3 abstractC2546c32 = this.f25070i;
            if (abstractC2546c32 != null && (m11959l0 = abstractC2546c32.m11959l0()) != null) {
                return m11959l0.booleanValue();
            }
            Boolean shouldShowAdsOnUiThread = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat);
            if (shouldShowAdsOnUiThread != null) {
                return shouldShowAdsOnUiThread.booleanValue();
            }
        } else if ("destroy".equals(str)) {
            AbstractC2546c3 abstractC2546c33 = this.f25070i;
            if (abstractC2546c33 != null && (m11957j0 = abstractC2546c33.m11957j0()) != null) {
                return m11957j0.booleanValue();
            }
            Boolean shouldDestroyOnUiThread = maxAdapter.shouldDestroyOnUiThread();
            if (shouldDestroyOnUiThread != null) {
                return shouldDestroyOnUiThread.booleanValue();
            }
            return true;
        }
        return this.f25066e.m13594r();
    }
}
