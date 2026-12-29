.class Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final NAME:Ljava/lang/String; = "AppLovinMAXAdView"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXAdView;
    .locals 1

    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-direct {v0, p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public static destroy(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->destroy()V

    return-void
.end method

.method public static getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, LOp;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LOp;-><init>(I)V

    const-string v1, "registrationName"

    const-string v2, "onAdLoadedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdLoadFailedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdDisplayFailedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdClickedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdExpandedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdCollapsedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    const-string v2, "onAdRevenuePaidEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, LOp;->t(Ljava/util/HashMap;Ljava/lang/String;)V

    invoke-virtual {v0}, LOp;->a()Ljava/util/HashMap;

    move-result-object v0

    return-object v0
.end method

.method public static loadAd(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->loadAd()V

    return-void
.end method

.method public static onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->onSetProps()V

    return-void
.end method

.method public static onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->destroy()V

    return-void
.end method

.method public static receiveCommand(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    const-string p2, "loadAd"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->loadAd(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void

    :cond_0
    const-string p2, "destroyAd"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->destroy(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    :cond_1
    return-void
.end method

.method public static setAdFormat(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setAdFormat(Ljava/lang/String;)V

    return-void
.end method

.method public static setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setAdUnitId(Ljava/lang/String;)V

    return-void
.end method

.method public static setAdViewId(Lcom/applovin/reactnative/AppLovinMAXAdView;I)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setAdViewId(I)V

    return-void
.end method

.method public static setAdaptiveBannerEnabled(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setAdaptiveBannerEnabled(Z)V

    return-void
.end method

.method public static setAutoRefresh(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setAutoRefreshEnabled(Z)V

    return-void
.end method

.method public static setCustomData(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setCustomData(Ljava/lang/String;)V

    return-void
.end method

.method public static setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public static setLoadOnMount(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setLoadOnMount(Z)V

    return-void
.end method

.method public static setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setLocalExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public static setPlacement(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setPlacement(Ljava/lang/String;)V

    return-void
.end method
