.class public Lcom/applovin/reactnative/AppLovinMAXModule;
.super Lcom/applovin/reactnative/NativeAppLovinMAXModuleSpec;
.source "SourceFile"


# annotations
.annotation runtime LxA1;
    name = "AppLovinMAX"
.end annotation


# instance fields
.field private final impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/NativeAppLovinMAXModuleSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-direct {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    return-void
.end method


# virtual methods
.method public addListener(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public addSegment(DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {p1, p2}, Ljava/lang/Math;->round(D)J

    move-result-wide p1

    long-to-int p1, p1

    invoke-virtual {v0, p1, p3, p4}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->addSegment(ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public createBanner(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createBanner(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public createBannerWithOffsets(Ljava/lang/String;Ljava/lang/String;DDZ)V
    .locals 2

    move-wide v0, p3

    move-object p3, p2

    move-object p2, p1

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    double-to-float p4, v0

    double-to-float p5, p5

    move p6, p7

    invoke-virtual/range {p1 .. p6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createBannerWithOffsets(Ljava/lang/String;Ljava/lang/String;FFZ)V

    return-void
.end method

.method public createMRec(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createMRec(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public destroyBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyBanner(Ljava/lang/String;)V

    return-void
.end method

.method public destroyMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyMRec(Ljava/lang/String;)V

    return-void
.end method

.method public destroyNativeUIComponentAdView(DLcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {p1, p2}, Ljava/lang/Math;->round(D)J

    move-result-wide p1

    long-to-int p1, p1

    invoke-virtual {v0, p1, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyNativeUIComponentAdView(ILcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public getAdaptiveBannerHeightForWidth(DLcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    double-to-float p1, p1

    invoke-virtual {v0, p1, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdaptiveBannerHeightForWidth(FLcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AppLovinMAX"

    return-object v0
.end method

.method public getSegments(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getSegments(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public getTypedExportedConstants()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getConstants()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public hasSupportedCmp(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hasSupportedCmp(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public hasUserConsent(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hasUserConsent(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public hideBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hideBanner(Ljava/lang/String;)V

    return-void
.end method

.method public hideMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hideMRec(Ljava/lang/String;)V

    return-void
.end method

.method public initialize(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initialize(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isAppOpenAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isAppOpenAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isDoNotSell(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isDoNotSell(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isInitialized(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isInitialized(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isInterstitialReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isInterstitialReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isMuted(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isMuted(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isRewardedAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isRewardedAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public isTablet(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isTablet(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public loadAppOpenAd(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->loadAppOpenAd(Ljava/lang/String;)V

    return-void
.end method

.method public loadInterstitial(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->loadInterstitial(Ljava/lang/String;)V

    return-void
.end method

.method public loadRewardedAd(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->loadRewardedAd(Ljava/lang/String;)V

    return-void
.end method

.method public preloadNativeUIComponentAdView(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 9

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-virtual/range {v0 .. v8}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->preloadNativeUIComponentAdView(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public removeListeners(D)V
    .locals 0

    return-void
.end method

.method public setAppOpenAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAppOpenAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setAppOpenAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAppOpenAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setBannerBackgroundColor(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerBackgroundColor(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerCustomData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerCustomData(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setBannerPlacement(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerPlacement(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerWidth(Ljava/lang/String;D)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    move-result-wide p2

    long-to-int p2, p2

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setBannerWidth(Ljava/lang/String;I)V

    return-void
.end method

.method public setConsentFlowDebugUserGeography(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setConsentFlowDebugUserGeography(Ljava/lang/String;)V

    return-void
.end method

.method public setCreativeDebuggerEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setCreativeDebuggerEnabled(Z)V

    return-void
.end method

.method public setDoNotSell(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setDoNotSell(Z)V

    return-void
.end method

.method public setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setHasUserConsent(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setHasUserConsent(Z)V

    return-void
.end method

.method public setInitializationAdUnitIds(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setInitializationAdUnitIds(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setInterstitialExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setInterstitialExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setInterstitialLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setInterstitialLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setMRecCustomData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setMRecCustomData(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setMRecExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setMRecExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setMRecLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setMRecLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setMRecPlacement(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setMRecPlacement(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setMuted(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setMuted(Z)V

    return-void
.end method

.method public setPrivacyPolicyUrl(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setPrivacyPolicyUrl(Ljava/lang/String;)V

    return-void
.end method

.method public setRewardedAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setRewardedAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setRewardedAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setRewardedAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setTermsAndPrivacyPolicyFlowEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setTermsAndPrivacyPolicyFlowEnabled(Z)V

    return-void
.end method

.method public setTermsOfServiceUrl(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setTermsOfServiceUrl(Ljava/lang/String;)V

    return-void
.end method

.method public setTestDeviceAdvertisingIds(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setTestDeviceAdvertisingIds(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setUserId(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setUserId(Ljava/lang/String;)V

    return-void
.end method

.method public setVerboseLogging(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setVerboseLogging(Z)V

    return-void
.end method

.method public showAppOpenAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showAppOpenAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public showBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showBanner(Ljava/lang/String;)V

    return-void
.end method

.method public showCmpForExistingUser(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showCmpForExistingUser(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public showInterstitial(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showInterstitial(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public showMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showMRec(Ljava/lang/String;)V

    return-void
.end method

.method public showMediationDebugger()V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showMediationDebugger()V

    return-void
.end method

.method public showRewardedAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showRewardedAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public startBannerAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->startBannerAutoRefresh(Ljava/lang/String;)V

    return-void
.end method

.method public startMRecAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->startMRecAutoRefresh(Ljava/lang/String;)V

    return-void
.end method

.method public stopBannerAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->stopBannerAutoRefresh(Ljava/lang/String;)V

    return-void
.end method

.method public stopMRecAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->stopMRecAutoRefresh(Ljava/lang/String;)V

    return-void
.end method

.method public updateBannerOffsets(Ljava/lang/String;DD)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    double-to-float p2, p2

    double-to-float p3, p4

    invoke-virtual {v0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateBannerOffsets(Ljava/lang/String;FF)V

    return-void
.end method

.method public updateBannerPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateBannerPosition(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public updateMRecPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModule;->impl:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateMRecPosition(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
