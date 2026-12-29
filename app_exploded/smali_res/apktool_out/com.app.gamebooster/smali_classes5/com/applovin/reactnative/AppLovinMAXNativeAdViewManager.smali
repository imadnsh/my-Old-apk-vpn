.class public Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements LBg;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lcom/applovin/reactnative/AppLovinMAXNativeAdView;",
        ">;",
        "LBg;"
    }
.end annotation

.annotation runtime LxA1;
    name = "AppLovinMAXNativeAdView"
.end annotation


# instance fields
.field private final mDelegate:LUn2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUn2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>()V

    new-instance v0, Ln9;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->mDelegate:LUn2;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXNativeAdView;
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic destroyAd(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->destroyAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public destroyAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->destroy(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->mDelegate:LUn2;

    return-object v0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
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

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AppLovinMAXNativeAdView"

    return-object v0
.end method

.method public bridge synthetic loadAd(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->loadAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public loadAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->loadAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->onSetProps(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->destroy(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    .line 3
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->receiveCommand(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/ViewManager;->receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 3
    invoke-static {p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->receiveCommand(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic renderNativeAd(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->renderNativeAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public renderNativeAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->renderNativeAd(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void
.end method

.method public bridge synthetic setAdUnitId(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setBoolLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setBoolLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setBoolLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setCustomData(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setCustomData(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomData(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setCustomData(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setPlacement(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setPlacement(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setPlacement(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setPlacement(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setStrLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->setStrLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setStrLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic updateAssetView(Landroid/view/View;DLjava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManager;->updateAssetView(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;DLjava/lang/String;)V

    return-void
.end method

.method public updateAssetView(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;DLjava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    move-result-wide p2

    long-to-int p2, p2

    invoke-static {p1, p2, p4}, Lcom/applovin/reactnative/AppLovinMAXNativeAdViewManagerImpl;->updateAssetView(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;ILjava/lang/String;)V

    return-void
.end method
