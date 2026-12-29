.class Lcom/applovin/reactnative/AppLovinMAXAdViewManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "SourceFile"

# interfaces
.implements Lug;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lcom/applovin/reactnative/AppLovinMAXAdView;",
        ">;",
        "Lug;"
    }
.end annotation

.annotation runtime LxA1;
    name = "AppLovinMAXAdView"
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

    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    new-instance v0, Ln9;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->mDelegate:LUn2;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXAdView;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXAdView;
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->createViewInstance(LS92;)Lcom/applovin/reactnative/AppLovinMAXAdView;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic destroy(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->destroy(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public destroy(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->destroy(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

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

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->mDelegate:LUn2;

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

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AppLovinMAXAdView"

    return-object v0
.end method

.method public bridge synthetic loadAd(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->loadAd(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public loadAd(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->loadAd(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->onAfterUpdateTransaction(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void
.end method

.method public onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->onDropViewInstance(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    .line 3
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->receiveCommand(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/ViewManager;->receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 3
    invoke-static {p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->receiveCommand(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setAdFormat(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setAdFormat(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setAdFormat(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setAdFormat(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAdUnitId(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setAdUnitId(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAdViewId(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setAdViewId(Lcom/applovin/reactnative/AppLovinMAXAdView;D)V

    return-void
.end method

.method public setAdViewId(Lcom/applovin/reactnative/AppLovinMAXAdView;D)V
    .locals 0

    .line 2
    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    move-result-wide p2

    long-to-int p2, p2

    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setAdViewId(Lcom/applovin/reactnative/AppLovinMAXAdView;I)V

    return-void
.end method

.method public bridge synthetic setAdaptiveBannerEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setAdaptiveBannerEnabled(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public setAdaptiveBannerEnabled(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setAdaptiveBannerEnabled(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public bridge synthetic setAutoRefresh(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setAutoRefresh(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public setAutoRefresh(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setAutoRefresh(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public bridge synthetic setBoolLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setBoolLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setBoolLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setCustomData(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setCustomData(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomData(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setCustomData(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic setLoadOnMount(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setLoadOnMount(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public setLoadOnMount(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setLoadOnMount(Lcom/applovin/reactnative/AppLovinMAXAdView;Z)V

    return-void
.end method

.method public bridge synthetic setPlacement(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setPlacement(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public setPlacement(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setPlacement(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setStrLocalExtraParameters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManager;->setStrLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setStrLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    invoke-static {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewManagerImpl;->setLocalExtraParameters(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method
