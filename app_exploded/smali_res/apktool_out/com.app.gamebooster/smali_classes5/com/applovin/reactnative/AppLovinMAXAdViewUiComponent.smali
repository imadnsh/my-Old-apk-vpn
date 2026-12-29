.class Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/applovin/mediation/MaxAdListener;
.implements Lcom/applovin/mediation/MaxAdViewAdListener;
.implements Lcom/applovin/mediation/MaxAdRevenueListener;


# instance fields
.field private final adView:Lcom/applovin/mediation/ads/MaxAdView;

.field private containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

.field private final reactContext:Lcom/facebook/react/bridge/ReactContext;

.field private final surfaceId:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {p4}, LLV1;->E(Landroid/content/Context;)I

    move-result p4

    iput p4, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->surfaceId:I

    invoke-static {}, Lcom/applovin/mediation/MaxAdViewConfiguration;->builder()Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    move-result-object p4

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->isBannerOrLeaderAd()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p3, :cond_0

    sget-object p3, Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;->ANCHORED:Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;

    invoke-interface {p4, p3}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->setAdaptiveType(Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;)Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    goto :goto_0

    :cond_0
    sget-object p3, Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;->NONE:Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;

    invoke-interface {p4, p3}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->setAdaptiveType(Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;)Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    :cond_1
    :goto_0
    new-instance p3, Lcom/applovin/mediation/ads/MaxAdView;

    invoke-interface {p4}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->build()Lcom/applovin/mediation/MaxAdViewConfiguration;

    move-result-object p4

    invoke-direct {p3, p1, p2, p4}, Lcom/applovin/mediation/ads/MaxAdView;-><init>(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/mediation/MaxAdViewConfiguration;)V

    iput-object p3, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {p3, p0}, Lcom/applovin/mediation/ads/MaxAdView;->setListener(Lcom/applovin/mediation/MaxAdViewAdListener;)V

    invoke-virtual {p3, p0}, Lcom/applovin/mediation/ads/MaxAdView;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    const-string p1, "allow_pause_auto_refresh_immediately"

    const-string p2, "true"

    invoke-virtual {p3, p1, p2}, Lcom/applovin/mediation/ads/MaxAdView;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p3}, Lcom/applovin/mediation/ads/MaxAdView;->stopAutoRefresh()V

    return-void
.end method

.method private sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->surfaceId:I

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v0, v1, v2, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public attachAdView(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 1

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->isAdViewAttached()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Cannot attach AdView because it already has an existing parent: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method public destroy()V
    .locals 2

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->detachAdView()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/ads/MaxAdView;->setListener(Lcom/applovin/mediation/MaxAdViewAdListener;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/ads/MaxAdView;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-static {v0}, Lcom/safedk/android/internal/special/SpecialsBridge;->maxAdViewDestroy(Lcom/applovin/mediation/ads/MaxAdView;)V

    return-void
.end method

.method public detachAdView()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    :cond_0
    return-void
.end method

.method public getAdUnitId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxAdView;->getAdUnitId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getAdView()Lcom/applovin/mediation/ads/MaxAdView;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    return-object v0
.end method

.method public hasContainerView()Z
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isAdViewAttached()Z
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public loadAd()V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxAdView;->loadAd()V

    return-void
.end method

.method public measureAndLayout(IIII)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-static {p3, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    invoke-static {p4, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    invoke-virtual {v0, v2, v1}, Landroid/view/View;->measure(II)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public onAdClicked(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "onAdClickedEvent"

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public onAdCollapsed(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "onAdCollapsedEvent"

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public onAdDisplayFailed(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdDisplayFailedInfo(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-interface {p1, p2, v0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p2, "onAdDisplayFailedEvent"

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public onAdDisplayed(Lcom/applovin/mediation/MaxAd;)V
    .locals 0

    return-void
.end method

.method public onAdExpanded(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "onAdExpandedEvent"

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public onAdHidden(Lcom/applovin/mediation/MaxAd;)V
    .locals 0

    return-void
.end method

.method public onAdLoadFailed(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V
    .locals 2

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdLoadFailedInfo(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-interface {p1, p2, v0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p2

    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXAdView;->hasPreloadedAdView(I)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object p2

    const-string v0, "OnNativeUIComponentAdViewAdLoadFailedEvent"

    invoke-interface {p1}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz p2, :cond_1

    const-string p2, "onAdLoadFailedEvent"

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_1
    return-void
.end method

.method public onAdLoaded(Lcom/applovin/mediation/MaxAd;)V
    .locals 3

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->hasPreloadedAdView(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    const-string v1, "OnNativeUIComponentAdViewAdLoadedEvent"

    invoke-interface {p1}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_1

    const-string v0, "onAdLoadedEvent"

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_1
    return-void
.end method

.method public onAdRevenuePaid(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->containerView:Lcom/applovin/reactnative/AppLovinMAXAdView;

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "adViewId"

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "onAdRevenuePaidEvent"

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->sendReactNativeCallbackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public setAutoRefreshEnabled(Z)V
    .locals 0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxAdView;->startAutoRefresh()V

    return-void

    :cond_0
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxAdView;->stopAutoRefresh()V

    return-void
.end method

.method public setCustomData(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setCustomData(Ljava/lang/String;)V

    return-void
.end method

.method public setExtraParameters(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v1, v2, v0}, Lcom/applovin/mediation/ads/MaxAdView;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public setLocalExtraParameters(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/applovin/mediation/ads/MaxAdView;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public setPlacement(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->adView:Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v0, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setPlacement(Ljava/lang/String;)V

    return-void
.end method
