package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.ironsource.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C3371Ec;
import com.ironsource.C3655U9;
import com.ironsource.C5034ha;
import com.ironsource.C5359u3;
import com.ironsource.C5389ve;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.safedk.android.internal.C5651d;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC1573Xl;
import p000.AbstractC9350My0;
import p000.C0599J5;
import p000.C12979rv0;
import p000.C1706Zl;
import p000.C9188Jy0;
import p000.C9458Oy0;
import p000.EnumC11104gS0;
import p000.EnumC12828qz0;
import p000.InterfaceC12816qv0;
import p000.InterfaceC1640Yl;
import p000.InterfaceC1777am;
import p000.InterfaceC9296Ly0;
import p000.InterfaceC9404Ny0;
import p000.KI1;
import p000.MI1;
import p000.NI1;
import p000.OI1;
import p000.PI1;
import p000.RunnableC1509Wl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class IronSourceMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private static MaxAdapter.InitializationStatus status;
    private ISDemandOnlyBannerLayout adView;
    private String adViewPlacementIdentifier;
    private BannerAdView biddingAdView;
    private C9188Jy0 biddingInterstitialAd;
    private BiddingInterstitialListener biddingInterstitialListener;
    private KI1 biddingRewardedAd;
    private BiddingRewardedListener biddingRewardedListener;
    private String mRouterPlacementIdentifier;
    private static final IronSourceRouter ROUTER = new IronSourceRouter();
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean();
    private static final List<String> loadedAdViewPlacementIdentifiers = Collections.synchronizedList(new ArrayList());

    public class AdViewListener implements ISDemandOnlyBannerListener {
        private final MaxAdViewAdapterListener listener;

        public AdViewListener(MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.listener = maxAdViewAdapterListener;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdClicked(String str) {
            IronSourceMediationAdapter.this.log("AdView ad clicked for instance ID: " + str);
            this.listener.onAdViewAdClicked();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLeftApplication(String str) {
            IronSourceMediationAdapter.this.log("AdView ad left application for instance ID: " + str);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLoadFailed(String str, IronSourceError ironSourceError) {
            MaxAdapterError maxError = IronSourceMediationAdapter.toMaxError(ironSourceError);
            IronSourceMediationAdapter.this.log("AdView ad failed to load for instance ID: " + str + " with error: " + maxError);
            this.listener.onAdViewAdLoadFailed(maxError);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLoaded(String str) {
            IronSourceMediationAdapter.this.log("AdView loaded for instance ID: " + str);
            this.listener.onAdViewAdLoaded(IronSourceMediationAdapter.this.adView);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdShown(String str) {
            IronSourceMediationAdapter.loadedAdViewPlacementIdentifiers.add(str);
            IronSourceMediationAdapter.this.log("AdView ad displayed for instance ID: " + str);
            this.listener.onAdViewAdDisplayed();
        }
    }

    public class BiddingAdViewListener implements InterfaceC1640Yl, InterfaceC1777am {
        private final MaxAdViewAdapterListener listener;

        public BiddingAdViewListener(MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.listener = maxAdViewAdapterListener;
        }

        private Bundle createExtraInfo(BannerAdView bannerAdView) {
            String str = bannerAdView.getAdInfo().f16466b;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle = new Bundle(1);
            bundle.putString("creative_id", str);
            return bundle;
        }

        @Override // p000.InterfaceC1777am
        public void onBannerAdClicked(BannerAdView bannerAdView) {
            IronSourceMediationAdapter.this.log("AdView ad clicked");
            this.listener.onAdViewAdClicked(createExtraInfo(bannerAdView));
        }

        @Override // p000.InterfaceC1640Yl
        public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
            MaxAdapterError maxError = IronSourceMediationAdapter.toMaxError(ironSourceError);
            IronSourceMediationAdapter.this.log("AdView ad failed to load for bidding instance with error: " + maxError);
            this.listener.onAdViewAdLoadFailed(maxError);
        }

        @Override // p000.InterfaceC1640Yl
        public void onBannerAdLoaded(BannerAdView bannerAdView) {
            IronSourceMediationAdapter.this.log("AdView loaded for instance ID: " + bannerAdView.getAdInfo().f16465a);
            IronSourceMediationAdapter.this.biddingAdView = bannerAdView;
            IronSourceMediationAdapter.this.biddingAdView.setListener(this);
            this.listener.onAdViewAdLoaded(IronSourceMediationAdapter.this.biddingAdView, createExtraInfo(bannerAdView));
        }

        @Override // p000.InterfaceC1777am
        public void onBannerAdShown(BannerAdView bannerAdView) {
            IronSourceMediationAdapter.this.log("AdView ad displayed");
            this.listener.onAdViewAdDisplayed(createExtraInfo(bannerAdView));
        }
    }

    public class BiddingInterstitialListener implements InterfaceC9404Ny0, InterfaceC9296Ly0 {
        private final MaxInterstitialAdapterListener listener;

        public BiddingInterstitialListener(MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.listener = maxInterstitialAdapterListener;
        }

        private Bundle createExtraInfo(C9188Jy0 c9188Jy0) {
            String str = c9188Jy0.f7536a.m19334b().f8302b;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle = new Bundle(1);
            bundle.putString("creative_id", str);
            return bundle;
        }

        @Override // p000.InterfaceC9296Ly0
        public void onInterstitialAdClicked(C9188Jy0 c9188Jy0) {
            IronSourceMediationAdapter.this.log("Interstitial ad clicked for bidding instance ID: " + c9188Jy0.f7536a.m19334b().f8301a);
            this.listener.onInterstitialAdClicked(createExtraInfo(c9188Jy0));
        }

        @Override // p000.InterfaceC9296Ly0
        public void onInterstitialAdDismissed(C9188Jy0 c9188Jy0) {
            IronSourceMediationAdapter.this.log("Interstitial ad closed for bidding instance ID: " + c9188Jy0.f7536a.m19334b().f8301a);
            this.listener.onInterstitialAdHidden(createExtraInfo(c9188Jy0));
        }

        @Override // p000.InterfaceC9296Ly0
        public void onInterstitialAdFailedToShow(C9188Jy0 c9188Jy0, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            IronSourceMediationAdapter.this.log("Interstitial ad failed to show for bidding instance ID: " + c9188Jy0.f7536a.m19334b().f8301a + " with error: " + maxAdapterError);
            this.listener.onInterstitialAdDisplayFailed(maxAdapterError, createExtraInfo(c9188Jy0));
        }

        @Override // p000.InterfaceC9404Ny0
        public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
            IronSourceMediationAdapter.this.log("Interstitial ad failed to load for bidding instance with error: " + ironSourceError);
            this.listener.onInterstitialAdLoadFailed(IronSourceMediationAdapter.toMaxError(ironSourceError));
        }

        @Override // p000.InterfaceC9404Ny0
        public void onInterstitialAdLoaded(C9188Jy0 c9188Jy0) {
            IronSourceMediationAdapter.this.log("Interstitial loaded for bidding instance ID: " + c9188Jy0.f7536a.m19334b().f8301a);
            IronSourceMediationAdapter.this.biddingInterstitialAd = c9188Jy0;
            this.listener.onInterstitialAdLoaded(createExtraInfo(c9188Jy0));
        }

        @Override // p000.InterfaceC9296Ly0
        public void onInterstitialAdShown(C9188Jy0 c9188Jy0) {
            IronSourceMediationAdapter.this.log("Interstitial ad displayed for bidding instance ID: " + c9188Jy0.f7536a.m19334b().f8301a);
            this.listener.onInterstitialAdDisplayed(createExtraInfo(c9188Jy0));
        }
    }

    public class BiddingRewardedListener implements OI1, MI1 {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        public BiddingRewardedListener(MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.listener = maxRewardedAdapterListener;
        }

        private Bundle createExtraInfo(KI1 ki1) {
            String str = ki1.f7844a.m23486b().f8611b;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle = new Bundle(1);
            bundle.putString("creative_id", str);
            return bundle;
        }

        @Override // p000.MI1
        public void onRewardedAdClicked(KI1 ki1) {
            IronSourceMediationAdapter.this.log("Rewarded ad clicked for instance ID: " + ki1.f7844a.m23486b().f8610a);
            this.listener.onRewardedAdClicked(createExtraInfo(ki1));
        }

        @Override // p000.MI1
        public void onRewardedAdDismissed(KI1 ki1) {
            if (this.hasGrantedReward || IronSourceMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward reward = IronSourceMediationAdapter.this.getReward();
                IronSourceMediationAdapter.this.log("Rewarded ad rewarded user with reward: " + reward + " for instance ID: " + ki1.f7844a.m23486b().f8610a);
                this.listener.onUserRewarded(reward);
            }
            IronSourceMediationAdapter.this.log("Rewarded ad hidden for instance ID: " + ki1.f7844a.m23486b().f8610a);
            this.listener.onRewardedAdHidden(createExtraInfo(ki1));
        }

        @Override // p000.MI1
        public void onRewardedAdFailedToShow(KI1 ki1, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            IronSourceMediationAdapter.this.log("Rewarded ad failed to show for bidding instance ID: " + ki1.f7844a.m23486b().f8610a + " with error: " + maxAdapterError);
            this.listener.onRewardedAdDisplayFailed(maxAdapterError, createExtraInfo(ki1));
        }

        @Override // p000.OI1
        public void onRewardedAdLoadFailed(IronSourceError ironSourceError) {
            IronSourceMediationAdapter.this.log("Rewarded ad failed to load for bidding instance with error: " + ironSourceError);
            this.listener.onRewardedAdLoadFailed(IronSourceMediationAdapter.toMaxError(ironSourceError));
        }

        @Override // p000.OI1
        public void onRewardedAdLoaded(KI1 ki1) {
            IronSourceMediationAdapter.this.log("Rewarded ad loaded for bidding instance ID: " + ki1.f7844a.m23486b().f8610a);
            IronSourceMediationAdapter.this.biddingRewardedAd = ki1;
            this.listener.onRewardedAdLoaded(createExtraInfo(ki1));
        }

        @Override // p000.MI1
        public void onRewardedAdShown(KI1 ki1) {
            IronSourceMediationAdapter.this.log("Rewarded ad shown for bidding instance ID: " + ki1.f7844a.m23486b().f8610a);
            this.listener.onRewardedAdDisplayed(createExtraInfo(ki1));
        }

        @Override // p000.MI1
        public void onUserEarnedReward(KI1 ki1) {
            IronSourceMediationAdapter.this.log("Rewarded ad granted reward for instance ID: " + ki1.f7844a.m23486b().f8610a);
            this.hasGrantedReward = true;
        }
    }

    public static class IronSourceRouter extends MediationAdapterRouter implements ISDemandOnlyInterstitialListener, ISDemandOnlyRewardedVideoListener {
        private boolean hasGrantedReward;

        private IronSourceRouter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getInterstitialRouterIdentifier(String str) {
            return str + '-' + EnumC12828qz0.f55879b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getRewardedVideoRouterIdentifier(String str) {
            return str + '-' + EnumC12828qz0.f55880c;
        }

        @Override // com.applovin.mediation.adapters.MediationAdapterRouter
        public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClicked(String str) {
            log("Interstitial ad clicked for instance ID: " + str);
            onAdClicked(getInterstitialRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClosed(String str) {
            log("Interstitial ad closed for instance ID: " + str);
            onAdHidden(getInterstitialRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
            log("Interstitial ad failed to load for instance ID: " + str + " with error: " + ironSourceError);
            onAdLoadFailed(getInterstitialRouterIdentifier(str), IronSourceMediationAdapter.toMaxError(ironSourceError));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdOpened(String str) {
            log("Interstitial ad displayed for instance ID: " + str);
            onAdDisplayed(getInterstitialRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdReady(String str) {
            log("Interstitial loaded for instance ID: " + str);
            onAdLoaded(getInterstitialRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            log("Interstitial ad failed to show for instance ID: " + str + " with error: " + maxAdapterError);
            onAdDisplayFailed(getInterstitialRouterIdentifier(str), maxAdapterError);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClicked(String str) {
            log("Rewarded ad clicked for instance ID: " + str);
            onAdClicked(getRewardedVideoRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClosed(String str) {
            String rewardedVideoRouterIdentifier = getRewardedVideoRouterIdentifier(str);
            if (this.hasGrantedReward || shouldAlwaysRewardUser(rewardedVideoRouterIdentifier)) {
                MaxReward reward = getReward(rewardedVideoRouterIdentifier);
                log("Rewarded  ad rewarded user with reward: " + reward + " for instance ID: " + str);
                onUserRewarded(rewardedVideoRouterIdentifier, reward);
            }
            log("Rewarded ad hidden for instance ID: " + str);
            onAdHidden(rewardedVideoRouterIdentifier);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
            log("Rewarded ad failed to load for instance ID: " + str);
            onAdLoadFailed(getRewardedVideoRouterIdentifier(str), IronSourceMediationAdapter.toMaxError(ironSourceError));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadSuccess(String str) {
            log("Rewarded ad loaded for instance ID: " + str);
            onAdLoaded(getRewardedVideoRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdOpened(String str) {
            log("Rewarded ad shown for instance ID: " + str);
            onAdDisplayed(getRewardedVideoRouterIdentifier(str));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdRewarded(String str) {
            log("Rewarded ad granted reward for instance ID: " + str);
            this.hasGrantedReward = true;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            log("Rewarded ad failed to show for instance ID: " + str + " with error: " + maxAdapterError);
            onAdDisplayFailed(getRewardedVideoRouterIdentifier(str), maxAdapterError);
        }
    }

    public IronSourceMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    private List<EnumC12828qz0> getAdFormatsToInitialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters) {
        ArrayList<String> stringArrayList = maxAdapterInitializationParameters.getServerParameters().getStringArrayList("init_ad_formats");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return Arrays.asList(EnumC12828qz0.f55879b, EnumC12828qz0.f55880c, EnumC12828qz0.f55878a);
        }
        ArrayList arrayList = new ArrayList();
        if (stringArrayList.contains("inter")) {
            arrayList.add(EnumC12828qz0.f55879b);
        }
        if (stringArrayList.contains("rewarded")) {
            arrayList.add(EnumC12828qz0.f55880c);
        }
        if (stringArrayList.contains("banner")) {
            arrayList.add(EnumC12828qz0.f55878a);
        }
        return arrayList;
    }

    private long getAdapterVersionCode() {
        int parseInt;
        long j;
        long j2 = 0;
        for (String str : getAdapterVersion().replaceAll("[^0-9.]", "").split("\\.")) {
            long j3 = j2 * 100;
            if (j3 != 0 && str.length() > 2) {
                parseInt = Integer.parseInt(str.substring(0, 2));
            } else if (str.isEmpty()) {
                j = 0;
                j2 = j3 + j;
            } else {
                parseInt = Integer.parseInt(str);
            }
            j = parseInt;
            j2 = j3 + j;
        }
        return j2;
    }

    private void setPrivacySettings(MaxAdapterParameters maxAdapterParameters) {
        Boolean hasUserConsent = maxAdapterParameters.hasUserConsent();
        if (hasUserConsent != null) {
            boolean booleanValue = hasUserConsent.booleanValue();
            IronLog.API.info("consent: " + booleanValue);
            C5034ha.f35177a.m21925b(booleanValue);
        }
    }

    private C0599J5 toISAdSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return new C0599J5(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, "BANNER");
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return new C0599J5(728, 90, C5166j.f36415d);
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return new C0599J5(C5651d.f40912a, 250, "MEDIUM_RECTANGLE");
        }
        throw new IllegalArgumentException("Invalid ad format: " + maxAdFormat);
    }

    private ISBannerSize toISBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return ISBannerSize.BANNER;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return ISBannerSize.LARGE;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return ISBannerSize.RECTANGLE;
        }
        throw new IllegalArgumentException("Invalid ad format: " + maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.applovin.mediation.adapter.MaxAdapterError toMaxError(com.ironsource.mediationsdk.logger.IronSourceError r3) {
        /*
            int r0 = r3.getErrorCode()
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.UNSPECIFIED
            r2 = 501(0x1f5, float:7.02E-43)
            if (r0 == r2) goto L57
            r2 = 502(0x1f6, float:7.03E-43)
            if (r0 == r2) goto L57
            r2 = 505(0x1f9, float:7.08E-43)
            if (r0 == r2) goto L57
            r2 = 506(0x1fa, float:7.09E-43)
            if (r0 == r2) goto L57
            r2 = 526(0x20e, float:7.37E-43)
            if (r0 == r2) goto L54
            r2 = 527(0x20f, float:7.38E-43)
            if (r0 == r2) goto L51
            r2 = 1060(0x424, float:1.485E-42)
            if (r0 == r2) goto L51
            r2 = 1061(0x425, float:1.487E-42)
            if (r0 == r2) goto L51
            switch(r0) {
                case 1: goto L51;
                case 520: goto L4e;
                case 600: goto L4b;
                case 601: goto L4b;
                case 602: goto L4b;
                case 603: goto L4b;
                case 604: goto L54;
                case 605: goto L51;
                case 606: goto L48;
                case 607: goto L4b;
                case 608: goto L45;
                case 609: goto L45;
                case 610: goto L51;
                case 611: goto L51;
                case 612: goto L4b;
                case 613: goto L51;
                case 614: goto L51;
                case 615: goto L57;
                case 616: goto L57;
                case 621: goto L48;
                case 1010: goto L4b;
                case 1158: goto L48;
                case 7001: goto L4b;
                case 7002: goto L4b;
                case 7003: goto L4b;
                case 7004: goto L4b;
                case 7101: goto L51;
                case 7102: goto L51;
                case 7103: goto L51;
                case 7104: goto L51;
                case 7105: goto L57;
                case 7106: goto L57;
                case 7107: goto L57;
                case 7108: goto L57;
                case 7109: goto L57;
                case 7110: goto L57;
                case 7111: goto L57;
                case 7112: goto L57;
                case 7113: goto L45;
                case 7115: goto L4b;
                case 7116: goto L57;
                case 7117: goto L57;
                case 7118: goto L57;
                case 7201: goto L51;
                case 7202: goto L42;
                default: goto L29;
            }
        L29:
            switch(r0) {
                case 508: goto L4b;
                case 509: goto L48;
                case 510: goto L59;
                default: goto L2c;
            }
        L2c:
            switch(r0) {
                case 1000: goto L51;
                case 1001: goto L51;
                case 1002: goto L51;
                case 1003: goto L51;
                case 1004: goto L51;
                case 1005: goto L51;
                case 1006: goto L3f;
                case 1007: goto L51;
                case 1008: goto L51;
                default: goto L2f;
            }
        L2f:
            switch(r0) {
                case 1020: goto L57;
                case 1021: goto L57;
                case 1022: goto L3c;
                case 1023: goto L3c;
                case 1024: goto L48;
                default: goto L32;
            }
        L32:
            switch(r0) {
                case 1026: goto L3c;
                case 1027: goto L3c;
                case 1028: goto L51;
                case 1029: goto L57;
                case 1030: goto L51;
                case 1031: goto L57;
                case 1032: goto L45;
                case 1033: goto L45;
                case 1034: goto L51;
                case 1035: goto L48;
                case 1036: goto L3c;
                case 1037: goto L3c;
                case 1038: goto L51;
                case 1039: goto L51;
                case 1040: goto L51;
                case 1041: goto L51;
                default: goto L35;
            }
        L35:
            switch(r0) {
                case 1050: goto L3c;
                case 1051: goto L42;
                case 1052: goto L45;
                case 1053: goto L3c;
                case 1054: goto L42;
                case 1055: goto L45;
                case 1056: goto L3c;
                case 1057: goto L39;
                case 1058: goto L48;
                default: goto L38;
            }
        L38:
            goto L59
        L39:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_EXPIRED
            goto L59
        L3c:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INVALID_LOAD_STATE
            goto L59
        L3f:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.SIGNAL_COLLECTION_TIMEOUT
            goto L59
        L42:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_NOT_READY
            goto L59
        L45:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.TIMEOUT
            goto L59
        L48:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NO_FILL
            goto L59
        L4b:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NOT_INITIALIZED
            goto L59
        L4e:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NO_CONNECTION
            goto L59
        L51:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INTERNAL_ERROR
            goto L59
        L54:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_FREQUENCY_CAPPED
            goto L59
        L57:
            com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INVALID_CONFIGURATION
        L59:
            com.applovin.mediation.adapter.MaxAdapterError r2 = new com.applovin.mediation.adapter.MaxAdapterError
            java.lang.String r3 = r3.getErrorMessage()
            r2.<init>(r1, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.mediation.adapters.IronSourceMediationAdapter.toMaxError(com.ironsource.mediationsdk.logger.IronSourceError):com.applovin.mediation.adapter.MaxAdapterError");
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        log("Collecting signal...");
        setPrivacySettings(maxAdapterSignalCollectionParameters);
        maxSignalCollectionListener.onSignalCollected(IronSource.getISDemandOnlyBiddingData(getApplicationContext()));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        IronLog.API.info("");
        return "9.8.0";
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (!INITIALIZED.compareAndSet(false, true)) {
            onCompletionListener.onCompletion(status, null);
            return;
        }
        status = MaxAdapter.InitializationStatus.INITIALIZING;
        String string = maxAdapterInitializationParameters.getServerParameters().getString("app_key");
        log("Initializing IronSource SDK with app key: " + string + "...");
        IronSource.setMediationType("MAX" + getAdapterVersionCode() + "SDK" + AppLovinSdk.VERSION_CODE);
        setPrivacySettings(maxAdapterInitializationParameters);
        Boolean isDoNotSell = maxAdapterInitializationParameters.isDoNotSell();
        if (isDoNotSell != null) {
            String bool = Boolean.toString(isDoNotSell.booleanValue());
            AbstractC10379bz0.m10865q(bool, "value");
            IronLog.API.info("key = do_not_sell, value = ".concat(bool));
            C5034ha.f35177a.m21924a(C5173a.f36464a, bool);
        }
        boolean isTesting = maxAdapterInitializationParameters.isTesting();
        IronLog.API.info("enabled: " + isTesting);
        C5176p.m22887g().mo22415a(isTesting);
        IronSourceRouter ironSourceRouter = ROUTER;
        IronSource.setISDemandOnlyInterstitialListener(ironSourceRouter);
        IronSource.setISDemandOnlyRewardedVideoListener(ironSourceRouter);
        AbstractC10379bz0.m10865q(string, "appKey");
        List<EnumC12828qz0> adFormatsToInitialize = getAdFormatsToInitialize(maxAdapterInitializationParameters);
        AbstractC10379bz0.m10865q(adFormatsToInitialize, "legacyAdFormats");
        EnumC11104gS0[] enumC11104gS0Arr = EnumC11104gS0.f45610a;
        C12979rv0 c12979rv0 = new C12979rv0(string, adFormatsToInitialize);
        Context applicationContext = getApplicationContext();
        InterfaceC12816qv0 interfaceC12816qv0 = new InterfaceC12816qv0() { // from class: com.applovin.mediation.adapters.IronSourceMediationAdapter.1
            @Override // p000.InterfaceC12816qv0
            public void onInitFailed(IronSourceError ironSourceError) {
                IronSourceMediationAdapter.this.log("Failed to initialize IronSource SDK with error: " + ironSourceError);
                MaxAdapter.InitializationStatus unused = IronSourceMediationAdapter.status = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                onCompletionListener.onCompletion(IronSourceMediationAdapter.status, ironSourceError.getErrorMessage());
            }

            @Override // p000.InterfaceC12816qv0
            public void onInitSuccess() {
                IronSourceMediationAdapter.this.log("IronSource SDK initialized.");
                MaxAdapter.InitializationStatus unused = IronSourceMediationAdapter.status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                onCompletionListener.onCompletion(IronSourceMediationAdapter.status, null);
            }
        };
        AbstractC10379bz0.m10865q(applicationContext, "context");
        C5034ha.f35177a.m21923a(applicationContext, c12979rv0, interfaceC12816qv0);
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        setPrivacySettings(maxAdapterResponseParameters);
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        StringBuilder sb = new StringBuilder("Loading ");
        sb.append(isValidString ? "bidding " : "");
        sb.append(maxAdFormat.getLabel());
        sb.append(" ad for instance ID: ");
        sb.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        log(sb.toString());
        if (!isValidString) {
            if (activity == null) {
                log(maxAdFormat.getLabel() + " ad load failed: Activity is null");
                maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.MISSING_ACTIVITY);
                return;
            }
            if (!loadedAdViewPlacementIdentifiers.contains(maxAdapterResponseParameters.getThirdPartyAdPlacementId())) {
                this.adViewPlacementIdentifier = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
                ISDemandOnlyBannerLayout createBannerForDemandOnly = IronSource.createBannerForDemandOnly(activity, toISBannerSize(maxAdFormat));
                this.adView = createBannerForDemandOnly;
                createBannerForDemandOnly.setBannerDemandOnlyListener(new AdViewListener(maxAdViewAdapterListener));
                IronSource.loadISDemandOnlyBanner(activity, this.adView, this.adViewPlacementIdentifier);
                return;
            }
            log("AdView ad failed to load for instance ID: " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + ". An ad with the same instance ID is already loaded");
            MaxAdapterError maxAdapterError = MaxAdapterError.INTERNAL_ERROR;
            maxAdViewAdapterListener.onAdViewAdLoadFailed(new MaxAdapterError(maxAdapterError.getCode(), maxAdapterError.getMessage(), 0, "An ad with the same instance ID is already loaded"));
            return;
        }
        C0599J5 iSAdSize = toISAdSize(maxAdFormat);
        Context applicationContext = getApplicationContext();
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        AbstractC10379bz0.m10865q(applicationContext, "context");
        AbstractC10379bz0.m10865q(thirdPartyAdPlacementId, "instanceId");
        AbstractC10379bz0.m10865q(bidResponse, "adm");
        AbstractC10379bz0.m10865q(iSAdSize, "size");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: " + thirdPartyAdPlacementId + ", size: " + iSAdSize.f6833c);
        C1706Zl c1706Zl = new C1706Zl(thirdPartyAdPlacementId, bidResponse, iSAdSize);
        BiddingAdViewListener biddingAdViewListener = new BiddingAdViewListener(maxAdViewAdapterListener);
        ThreadPoolExecutor threadPoolExecutor = AbstractC1573Xl.f17975a;
        ironLog.info("instanceId: ".concat(thirdPartyAdPlacementId));
        C5359u3 c5359u3 = new C5359u3(c1706Zl, biddingAdViewListener, C3371Ec.f28340e.m18228a(IronSource.EnumC5137a.BANNER), null, 8, null);
        ThreadPoolExecutor threadPoolExecutor2 = AbstractC1573Xl.f17975a;
        AbstractC10379bz0.m10865q(threadPoolExecutor2, "executor");
        threadPoolExecutor2.execute(new RunnableC1509Wl(c5359u3.mo19848a(), 0));
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        setPrivacySettings(maxAdapterResponseParameters);
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ironSource ");
        sb.append(isValidString ? "bidding " : "");
        sb.append("interstitial for instance ID: ");
        sb.append(thirdPartyAdPlacementId);
        log(sb.toString());
        if (!isValidString) {
            String interstitialRouterIdentifier = IronSourceRouter.getInterstitialRouterIdentifier(thirdPartyAdPlacementId);
            this.mRouterPlacementIdentifier = interstitialRouterIdentifier;
            IronSourceRouter ironSourceRouter = ROUTER;
            ironSourceRouter.addInterstitialAdapter(this, maxInterstitialAdapterListener, interstitialRouterIdentifier);
            if (!IronSource.isISDemandOnlyInterstitialReady(thirdPartyAdPlacementId)) {
                IronSource.loadISDemandOnlyInterstitial(activity, thirdPartyAdPlacementId);
                return;
            }
            log("Ad is available already for instance ID: " + thirdPartyAdPlacementId);
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        AbstractC10379bz0.m10865q(thirdPartyAdPlacementId, "instanceId");
        AbstractC10379bz0.m10865q(bidResponse, "adm");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: ".concat(thirdPartyAdPlacementId));
        C9458Oy0 c9458Oy0 = new C9458Oy0(thirdPartyAdPlacementId, bidResponse);
        BiddingInterstitialListener biddingInterstitialListener = new BiddingInterstitialListener(maxInterstitialAdapterListener);
        this.biddingInterstitialListener = biddingInterstitialListener;
        ThreadPoolExecutor threadPoolExecutor = AbstractC9350My0.f9775a;
        ironLog.info("instanceId: ".concat(thirdPartyAdPlacementId));
        C3655U9 c3655u9 = new C3655U9(c9458Oy0, biddingInterstitialListener, C3371Ec.f28340e.m18228a(IronSource.EnumC5137a.INTERSTITIAL), null, 8, null);
        ThreadPoolExecutor threadPoolExecutor2 = AbstractC9350My0.f9775a;
        AbstractC10379bz0.m10865q(threadPoolExecutor2, "executor");
        threadPoolExecutor2.execute(new RunnableC1509Wl(c3655u9.mo19848a(), 1));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        setPrivacySettings(maxAdapterResponseParameters);
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ironSource ");
        sb.append(isValidString ? "bidding " : "");
        sb.append("rewarded for instance ID: ");
        sb.append(thirdPartyAdPlacementId);
        log(sb.toString());
        if (!isValidString) {
            String rewardedVideoRouterIdentifier = IronSourceRouter.getRewardedVideoRouterIdentifier(thirdPartyAdPlacementId);
            this.mRouterPlacementIdentifier = rewardedVideoRouterIdentifier;
            IronSourceRouter ironSourceRouter = ROUTER;
            ironSourceRouter.addRewardedAdapter(this, maxRewardedAdapterListener, rewardedVideoRouterIdentifier);
            if (!IronSource.isISDemandOnlyRewardedVideoAvailable(thirdPartyAdPlacementId)) {
                IronSource.loadISDemandOnlyRewardedVideo(activity, thirdPartyAdPlacementId);
                return;
            }
            log("Ad is available already for instance ID: " + thirdPartyAdPlacementId);
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        AbstractC10379bz0.m10865q(thirdPartyAdPlacementId, "instanceId");
        AbstractC10379bz0.m10865q(bidResponse, "adm");
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId: ".concat(thirdPartyAdPlacementId));
        PI1 pi1 = new PI1(thirdPartyAdPlacementId, bidResponse);
        BiddingRewardedListener biddingRewardedListener = new BiddingRewardedListener(maxRewardedAdapterListener);
        this.biddingRewardedListener = biddingRewardedListener;
        ThreadPoolExecutor threadPoolExecutor = NI1.f10049a;
        ironLog.info("instanceId: ".concat(thirdPartyAdPlacementId));
        C5389ve c5389ve = new C5389ve(pi1, biddingRewardedListener, C3371Ec.f28340e.m18228a(IronSource.EnumC5137a.REWARDED_VIDEO), null, 8, null);
        ThreadPoolExecutor threadPoolExecutor2 = NI1.f10049a;
        AbstractC10379bz0.m10865q(threadPoolExecutor2, "executor");
        threadPoolExecutor2.execute(new RunnableC1509Wl(c5389ve.mo19848a(), 2));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        if (this.adViewPlacementIdentifier != null) {
            log("Destroying adview with instance ID: " + this.adViewPlacementIdentifier);
            IronSource.destroyISDemandOnlyBanner(this.adViewPlacementIdentifier);
            loadedAdViewPlacementIdentifiers.remove(this.adViewPlacementIdentifier);
        }
        ROUTER.removeAdapter(this, this.mRouterPlacementIdentifier);
        BannerAdView bannerAdView = this.biddingAdView;
        if (bannerAdView != null) {
            bannerAdView.setListener(null);
            this.biddingAdView = null;
        }
        C9188Jy0 c9188Jy0 = this.biddingInterstitialAd;
        if (c9188Jy0 != null) {
            c9188Jy0.f7537b = null;
            this.biddingInterstitialAd = null;
        }
        KI1 ki1 = this.biddingRewardedAd;
        if (ki1 != null) {
            ki1.f7845b = null;
            this.biddingRewardedAd = null;
        }
        this.biddingInterstitialListener = null;
        this.biddingRewardedListener = null;
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        boolean isValidString = AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse());
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing ironSource interstitial for instance ID: " + thirdPartyAdPlacementId);
        if (!isValidString) {
            IronSourceRouter ironSourceRouter = ROUTER;
            ironSourceRouter.addShowingAdapter(this);
            if (IronSource.isISDemandOnlyInterstitialReady(thirdPartyAdPlacementId)) {
                IronSource.showISDemandOnlyInterstitial(thirdPartyAdPlacementId);
                return;
            }
            log("Unable to show ironSource interstitial - no ad loaded for instance ID: " + thirdPartyAdPlacementId);
            String interstitialRouterIdentifier = IronSourceRouter.getInterstitialRouterIdentifier(thirdPartyAdPlacementId);
            MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
            MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
            ironSourceRouter.onAdDisplayFailed(interstitialRouterIdentifier, new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
            return;
        }
        C9188Jy0 c9188Jy0 = this.biddingInterstitialAd;
        if (c9188Jy0 != null) {
            c9188Jy0.getClass();
            IronLog ironLog = IronLog.API;
            ironLog.info();
            if (c9188Jy0.f7536a.m19336d()) {
                if (activity == null) {
                    log("Interstitial ad display failed: Activity is null");
                    maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(MaxAdapterError.MISSING_ACTIVITY);
                    return;
                }
                C9188Jy0 c9188Jy02 = this.biddingInterstitialAd;
                c9188Jy02.f7537b = this.biddingInterstitialListener;
                c9188Jy02.getClass();
                ironLog.info();
                c9188Jy02.f7536a.m19331a(activity);
                return;
            }
        }
        log("Unable to show ironSource interstitial - ad is not ready for instance ID: " + thirdPartyAdPlacementId);
        MaxAdapterError maxAdapterError3 = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError4 = MaxAdapterError.AD_NOT_READY;
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(maxAdapterError3, maxAdapterError4.getCode(), maxAdapterError4.getMessage()));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        boolean isValidString = AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse());
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing ironSource rewarded for instance ID: " + thirdPartyAdPlacementId);
        if (!isValidString) {
            IronSourceRouter ironSourceRouter = ROUTER;
            ironSourceRouter.addShowingAdapter(this);
            if (IronSource.isISDemandOnlyRewardedVideoAvailable(thirdPartyAdPlacementId)) {
                configureReward(maxAdapterResponseParameters);
                IronSource.showISDemandOnlyRewardedVideo(thirdPartyAdPlacementId);
                return;
            }
            log("Unable to show ironSource rewarded - no ad loaded...");
            String rewardedVideoRouterIdentifier = IronSourceRouter.getRewardedVideoRouterIdentifier(thirdPartyAdPlacementId);
            MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
            MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
            ironSourceRouter.onAdDisplayFailed(rewardedVideoRouterIdentifier, new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
            return;
        }
        KI1 ki1 = this.biddingRewardedAd;
        if (ki1 != null) {
            ki1.getClass();
            IronLog ironLog = IronLog.API;
            ironLog.info();
            if (ki1.f7844a.m23488d()) {
                if (activity == null) {
                    log("Rewarded ad display failed: Activity is null");
                    maxRewardedAdapterListener.onRewardedAdDisplayFailed(MaxAdapterError.MISSING_ACTIVITY);
                    return;
                }
                configureReward(maxAdapterResponseParameters);
                KI1 ki12 = this.biddingRewardedAd;
                ki12.f7845b = this.biddingRewardedListener;
                ki12.getClass();
                ironLog.info();
                ki12.f7844a.m23484a(activity);
                return;
            }
        }
        log("Unable to show ironSource rewarded - ad is not ready for instance ID: " + thirdPartyAdPlacementId);
        MaxAdapterError maxAdapterError3 = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError4 = MaxAdapterError.AD_NOT_READY;
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(maxAdapterError3, maxAdapterError4.getCode(), maxAdapterError4.getMessage()));
    }
}
