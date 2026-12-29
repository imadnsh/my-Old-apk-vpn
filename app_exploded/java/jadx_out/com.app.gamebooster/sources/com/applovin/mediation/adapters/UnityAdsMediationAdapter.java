package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.applovin.mediation.MaxAdFormat;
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
import com.applovin.mediation.adapters.unityads.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.C5651d;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.BannerAd;
import com.unity3d.ads.BannerConfiguration;
import com.unity3d.ads.BannerShowListener;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.InterstitialShowListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedShowListener;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC8432xM;
import p000.C8585zg;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class UnityAdsMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private static MaxAdapter.InitializationStatus initializationStatus;
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private BannerAd bannerAd;
    private InterstitialAd interstitialAd;
    private RewardedAd rewardedAd;

    public UnityAdsMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    private LoadConfiguration createLoadConfiguration(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        LoadConfiguration.Builder withMediationInfo = new LoadConfiguration.Builder(maxAdapterResponseParameters.getThirdPartyAdPlacementId()).withMediationInfo(createMediationInfo());
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        if (AppLovinSdkUtils.isValidString(bidResponse)) {
            withMediationInfo.withAdMarkup(bidResponse);
        }
        return withMediationInfo.build();
    }

    private MediationInfo createMediationInfo() {
        return new MediationInfo("MAX", AppLovinSdk.VERSION, getAdapterVersion());
    }

    private BannerSize getAdaptiveAdSize(MaxAdapterParameters maxAdapterParameters, Context context) {
        int inlineAdaptiveAdViewMaximumHeight;
        int adaptiveAdViewWidth = getAdaptiveAdViewWidth(maxAdapterParameters, context);
        return (!isInlineAdaptiveAdView(maxAdapterParameters) || (inlineAdaptiveAdViewMaximumHeight = getInlineAdaptiveAdViewMaximumHeight(maxAdapterParameters)) <= 0) ? new BannerSize(adaptiveAdViewWidth, MaxAdFormat.BANNER.getAdaptiveSize(adaptiveAdViewWidth, context).getHeight()) : new BannerSize(adaptiveAdViewWidth, inlineAdaptiveAdViewMaximumHeight);
    }

    private Context getContext(Activity activity) {
        return activity != null ? activity.getApplicationContext() : getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collectSignal$0(MaxSignalCollectionListener maxSignalCollectionListener, String str) {
        log("Collected signal");
        maxSignalCollectionListener.onSignalCollected(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MaxAdapterError toMaxError(UnityAdsError unityAdsError) {
        int code = unityAdsError.getCode();
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        if (code != 2) {
            if (code != 52104) {
                switch (code) {
                    case 52100:
                        maxAdapterError = MaxAdapterError.NO_FILL;
                        break;
                    case 52101:
                        maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
                        break;
                }
            }
            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
        } else {
            maxAdapterError = MaxAdapterError.TIMEOUT;
        }
        return new MaxAdapterError(maxAdapterError, code, unityAdsError.getMessage());
    }

    private AdFormat toUnityAdFormat(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters) {
        MaxAdFormat adFormat = maxAdapterSignalCollectionParameters.getAdFormat();
        if (adFormat.isAdViewAd()) {
            return AdFormat.BANNER;
        }
        if (adFormat == MaxAdFormat.INTERSTITIAL) {
            return AdFormat.INTERSTITIAL;
        }
        if (adFormat == MaxAdFormat.REWARDED) {
            return AdFormat.REWARDED;
        }
        throw new IllegalArgumentException("Unsupported ad format: " + adFormat);
    }

    private BannerSize toUnityBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return new BannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return new BannerSize(728, 90);
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return new BannerSize(C5651d.f40912a, 250);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    private void updatePrivacyConsent(MaxAdapterParameters maxAdapterParameters) {
        Boolean hasUserConsent = maxAdapterParameters.hasUserConsent();
        if (hasUserConsent != null) {
            UnityAds.setUserConsent(hasUserConsent);
        }
        Boolean isDoNotSell = maxAdapterParameters.isDoNotSell();
        if (isDoNotSell != null) {
            UnityAds.setUserOptOut(isDoNotSell);
        }
        UnityAds.setNonBehavioral(Boolean.FALSE);
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        log("Collecting signal...");
        updatePrivacyConsent(maxAdapterSignalCollectionParameters);
        MaxAdFormat adFormat = maxAdapterSignalCollectionParameters.getAdFormat();
        TokenConfiguration.Builder withMediationInfo = new TokenConfiguration.Builder(toUnityAdFormat(maxAdapterSignalCollectionParameters)).withMediationInfo(createMediationInfo());
        if (adFormat.isAdViewAd()) {
            Object obj = maxAdapterSignalCollectionParameters.getLocalExtraParameters().get("adaptive_banner");
            withMediationInfo.withBannerSize(toUnityBannerSize(adFormat, (obj instanceof String) && "true".equalsIgnoreCase((String) obj), maxAdapterSignalCollectionParameters, getContext(activity)));
        }
        UnityAds.getToken(withMediationInfo.build(), new C8585zg(22, this, maxSignalCollectionListener));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return UnityAds.getVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        updatePrivacyConsent(maxAdapterInitializationParameters);
        if (!initialized.compareAndSet(false, true)) {
            onCompletionListener.onCompletion(initializationStatus, null);
            return;
        }
        String string = maxAdapterInitializationParameters.getServerParameters().getString("game_id", null);
        log("Initializing UnityAds SDK with game id: " + string + "...");
        initializationStatus = MaxAdapter.InitializationStatus.INITIALIZING;
        UnityAds.initialize(new InitializationConfiguration.Builder(string).withTestMode(maxAdapterInitializationParameters.isTesting()).withMediationInfo(createMediationInfo()).build(), new InitializationListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.1
            @Override // com.unity3d.ads.InitializationListener
            public void onInitializationComplete(UnityAdsError unityAdsError) {
                if (unityAdsError == null) {
                    UnityAdsMediationAdapter.this.log("UnityAds SDK initialized");
                    MaxAdapter.InitializationStatus initializationStatus2 = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    MaxAdapter.InitializationStatus unused = UnityAdsMediationAdapter.initializationStatus = initializationStatus2;
                    onCompletionListener.onCompletion(initializationStatus2, null);
                    return;
                }
                UnityAdsMediationAdapter.this.log("UnityAds SDK failed to initialize with error: " + unityAdsError.getMessage());
                MaxAdapter.InitializationStatus initializationStatus3 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                MaxAdapter.InitializationStatus unused2 = UnityAdsMediationAdapter.initializationStatus = initializationStatus3;
                onCompletionListener.onCompletion(initializationStatus3, unityAdsError.getMessage());
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdFormat maxAdFormat, Activity activity, final MaxAdViewAdapterListener maxAdViewAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ");
        sb.append(AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "");
        sb.append(maxAdFormat.getLabel());
        sb.append(" ad for placement \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        updatePrivacyConsent(maxAdapterResponseParameters);
        BannerShowListener bannerShowListener = new BannerShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.6
            @Override // com.unity3d.ads.BannerShowListener
            public void onClicked(BannerAd bannerAd) {
                UnityAdsMediationAdapter.this.log(maxAdFormat.getLabel() + " ad placement \"" + thirdPartyAdPlacementId + "\" clicked");
                maxAdViewAdapterListener.onAdViewAdClicked();
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onFailedToShow(BannerAd bannerAd, UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter.this.log(maxAdFormat.getLabel() + " ad placement \"" + thirdPartyAdPlacementId + "\" failed to show with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                maxAdViewAdapterListener.onAdViewAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onImpression(BannerAd bannerAd) {
                UnityAdsMediationAdapter.this.log(maxAdFormat.getLabel() + " ad placement \"" + thirdPartyAdPlacementId + "\" shown");
                maxAdViewAdapterListener.onAdViewAdDisplayed();
            }
        };
        final BannerSize unityBannerSize = toUnityBannerSize(maxAdFormat, maxAdapterResponseParameters.getServerParameters().getBoolean("adaptive_banner", false), maxAdapterResponseParameters, getContext(activity));
        BannerConfiguration.Builder withMediationInfo = new BannerConfiguration.Builder(thirdPartyAdPlacementId, unityBannerSize, bannerShowListener).withMediationInfo(createMediationInfo());
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        if (AppLovinSdkUtils.isValidString(bidResponse)) {
            withMediationInfo.withAdMarkup(bidResponse);
        }
        BannerAd.load(withMediationInfo.build(), new LoadListener<BannerAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.7
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(BannerAd bannerAd, UnityAdsError unityAdsError) {
                if (unityAdsError != null) {
                    UnityAdsMediationAdapter.this.log(maxAdFormat.getLabel() + " ad placement \"" + thirdPartyAdPlacementId + "\" failed to load with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                    maxAdViewAdapterListener.onAdViewAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
                    return;
                }
                UnityAdsMediationAdapter.this.log(maxAdFormat.getLabel() + " ad placement \"" + thirdPartyAdPlacementId + "\" loaded");
                UnityAdsMediationAdapter.this.bannerAd = bannerAd;
                Bundle bundle = new Bundle(2);
                bundle.putInt("ad_width", unityBannerSize.getWidth());
                bundle.putInt("ad_height", unityBannerSize.getHeight());
                maxAdViewAdapterListener.onAdViewAdLoaded(bannerAd != null ? bannerAd.getView() : null, bundle);
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log(AbstractC8432xM.m35722h(new StringBuilder("Loading "), AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "", "interstitial ad for placement \"", thirdPartyAdPlacementId, "\"..."));
        updatePrivacyConsent(maxAdapterResponseParameters);
        InterstitialAd.load(createLoadConfiguration(maxAdapterResponseParameters), new LoadListener<InterstitialAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.2
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(InterstitialAd interstitialAd, UnityAdsError unityAdsError) {
                if (unityAdsError == null) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" loaded");
                    UnityAdsMediationAdapter.this.interstitialAd = interstitialAd;
                    maxInterstitialAdapterListener.onInterstitialAdLoaded();
                    return;
                }
                UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" failed to load with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                maxInterstitialAdapterListener.onInterstitialAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log(AbstractC8432xM.m35722h(new StringBuilder("Loading "), AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "", "rewarded ad for placement \"", thirdPartyAdPlacementId, "\"..."));
        updatePrivacyConsent(maxAdapterResponseParameters);
        RewardedAd.load(createLoadConfiguration(maxAdapterResponseParameters), new LoadListener<RewardedAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.4
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(RewardedAd rewardedAd, UnityAdsError unityAdsError) {
                if (unityAdsError == null) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" loaded");
                    UnityAdsMediationAdapter.this.rewardedAd = rewardedAd;
                    maxRewardedAdapterListener.onRewardedAdLoaded();
                    return;
                }
                UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" failed to load with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                maxRewardedAdapterListener.onRewardedAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        this.interstitialAd = null;
        this.rewardedAd = null;
        if (this.bannerAd != null) {
            this.bannerAd = null;
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing interstitial ad for placement \"" + thirdPartyAdPlacementId + "\"...");
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(activity, new ShowConfiguration.Builder().build(), new InterstitialShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.3
                @Override // com.unity3d.ads.ShowListener
                public void onClicked(InterstitialAd interstitialAd2) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" clicked");
                    maxInterstitialAdapterListener.onInterstitialAdClicked();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(InterstitialAd interstitialAd2, ShowFinishState showFinishState) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" hidden with completion state: " + showFinishState);
                    maxInterstitialAdapterListener.onInterstitialAdHidden();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(InterstitialAd interstitialAd2, UnityAdsError unityAdsError) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" failed to display with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                    maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(InterstitialAd interstitialAd2) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" displayed");
                    maxInterstitialAdapterListener.onInterstitialAdDisplayed();
                }
            });
            return;
        }
        log("Interstitial ad failed to display for placement \"" + thirdPartyAdPlacementId + "\" - ad not ready");
        MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing rewarded ad for placement \"" + thirdPartyAdPlacementId + "\"...");
        configureReward(maxAdapterResponseParameters);
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null) {
            rewardedAd.show(activity, new ShowConfiguration.Builder().build(), new RewardedShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.5
                @Override // com.unity3d.ads.RewardedShowListener
                public void onRewarded(RewardedAd rewardedAd2) {
                    if (UnityAdsMediationAdapter.this.shouldAlwaysRewardUser()) {
                        return;
                    }
                    maxRewardedAdapterListener.onUserRewarded(UnityAdsMediationAdapter.this.getReward());
                }

                @Override // com.unity3d.ads.ShowListener
                public void onClicked(RewardedAd rewardedAd2) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" clicked");
                    maxRewardedAdapterListener.onRewardedAdClicked();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(RewardedAd rewardedAd2, ShowFinishState showFinishState) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" hidden with completion state: " + showFinishState);
                    if (UnityAdsMediationAdapter.this.shouldAlwaysRewardUser()) {
                        maxRewardedAdapterListener.onUserRewarded(UnityAdsMediationAdapter.this.getReward());
                    }
                    maxRewardedAdapterListener.onRewardedAdHidden();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(RewardedAd rewardedAd2, UnityAdsError unityAdsError) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" failed to display with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                    maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(RewardedAd rewardedAd2) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" displayed");
                    maxRewardedAdapterListener.onRewardedAdDisplayed();
                }
            });
            return;
        }
        log("Rewarded ad failed to display for placement \"" + thirdPartyAdPlacementId + "\" - ad not ready");
        MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
    }

    private BannerSize toUnityBannerSize(MaxAdFormat maxAdFormat, boolean z, MaxAdapterParameters maxAdapterParameters, Context context) {
        if (z && AppLovinSdk.VERSION_CODE < 13020099) {
            userError("Please update AppLovin MAX SDK to version 13.2.0 or higher in order to use Unity Ads adaptive ads");
            z = false;
        }
        if (z && maxAdFormat != MaxAdFormat.MREC && isAdaptiveAdViewFormat(maxAdFormat, maxAdapterParameters)) {
            return getAdaptiveAdSize(maxAdapterParameters, context);
        }
        return toUnityBannerSize(maxAdFormat);
    }
}
