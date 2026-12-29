.class public Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final COMMAND_LOAD_AD:I = 0x1

.field public static final NAME:Ljava/lang/String; = "AppLovinMAXNativeAdView"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXNativeAdView;
    .locals 1

    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-direct {v0, p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public static destroy(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->destroy()V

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

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "registrationName"

    const-string v2, "onAdLoadedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "onAdLoadFailedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "onAdClickedEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "onAdRevenuePaidEvent"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public static loadAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->loadAd()V

    return-void
.end method

.method public static onSetProps(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->onSetProps()V

    return-void
.end method

.method public static receiveCommand(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "loadAd"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->loadAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void

    :cond_0
    const-string v0, "updateAssetView"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p1

    const/4 v0, 0x1

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->updateAssetView(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;ILjava/lang/String;)V

    return-void

    :cond_1
    const-string p2, "renderNativeAd"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->renderNativeAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void

    :cond_2
    const-string p2, "destroyAd"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->destroy(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    :cond_3
    return-void
.end method

.method public static renderNativeAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAd()V

    return-void
.end method

.method public static setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setAdUnitId(Ljava/lang/String;)V

    return-void
.end method

.method public static setCustomData(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setCustomData(Ljava/lang/String;)V

    return-void
.end method

.method public static setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public static setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setLocalExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public static setPlacement(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setPlacement(Ljava/lang/String;)V

    return-void
.end method

.method public static updateAssetView(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;ILjava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->updateAssetView(ILjava/lang/String;)V

    return-void
.end method
