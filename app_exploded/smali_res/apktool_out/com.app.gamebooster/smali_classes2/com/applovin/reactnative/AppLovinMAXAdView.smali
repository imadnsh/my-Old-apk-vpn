.class public Lcom/applovin/reactnative/AppLovinMAXAdView;
.super LTC1;
.source "SourceFile"


# static fields
.field private static final preloadedUiComponentInstances:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;",
            ">;"
        }
    .end annotation
.end field

.field private static final uiComponentInstances:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private adFormat:Lcom/applovin/mediation/MaxAdFormat;

.field private adUnitId:Ljava/lang/String;

.field private adViewId:I

.field private adaptiveBannerEnabled:Z

.field private autoRefreshEnabled:Z

.field private customData:Ljava/lang/String;

.field private extraParameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private loadOnMount:Z

.field private localExtraParameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private placement:Ljava/lang/String;

.field private final reactContext:Lcom/facebook/react/bridge/ReactContext;

.field private uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponentInstances:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    return-void
.end method

.method public static destroyNativeUIComponentAdView(ILcom/facebook/react/bridge/Promise;)V
    .locals 3

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-nez v1, :cond_0

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "No preloaded AdView found to destroy"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-virtual {v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->hasContainerView()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot destroy - the preloaded AdView is currently in use"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->detachAdView()V

    invoke-virtual {v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->destroy()V

    const/4 p0, 0x0

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public static getInstance(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAdView;
    .locals 3

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->getAdUnitId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->getAdView()Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p0

    return-object p0

    :cond_1
    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponentInstances:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->getAdUnitId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->getAdView()Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p0

    return-object p0

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method

.method public static hasPreloadedAdView(I)Z
    .locals 1

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static synthetic i(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdView;->lambda$maybeAttachAdView$2(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public static synthetic k(Lcom/applovin/reactnative/AppLovinMAXAdView;)V
    .locals 0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->lambda$onDetachedFromWindow$1()V

    return-void
.end method

.method public static synthetic l(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->lambda$requestLayout$0(Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V

    return-void
.end method

.method private synthetic lambda$maybeAttachAdView$2(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 4

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getSdk()Lcom/applovin/sdk/AppLovinSdk;

    move-result-object v0

    if-nez v0, :cond_0

    const-string p1, "AppLovinMAXAdView.maybeAttachAdView"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "Attempting to attach a native UI component without Ad Unit ID"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    if-nez p2, :cond_2

    const-string p1, "Attempting to attach a native UI component without ad format"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    const-string v1, ") for Ad Unit ID "

    if-eqz v0, :cond_3

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Attempting to re-attach with existing AdView ("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_3
    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    iget v2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->hasContainerView()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->isAdViewAttached()Z

    move-result v0

    if-nez v0, :cond_4

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Mounting the preloaded AdView ("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-boolean p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->autoRefreshEnabled:Z

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {p1, p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->attachAdView(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void

    :cond_4
    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-boolean v2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adaptiveBannerEnabled:Z

    iget-object v3, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {v0, p1, p2, v2, v3}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;-><init>(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLcom/facebook/react/bridge/ReactContext;)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result p2

    iput p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponentInstances:Ljava/util/Map;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-interface {v0, p2, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Mounting a new AdView ("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->placement:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setPlacement(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->customData:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setCustomData(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->extraParameters:Ljava/util/Map;

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setExtraParameters(Ljava/util/Map;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->localExtraParameters:Ljava/util/Map;

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setLocalExtraParameters(Ljava/util/Map;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-boolean p2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->autoRefreshEnabled:Z

    invoke-virtual {p1, p2}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {p1, p0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->attachAdView(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    iget-boolean p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->loadOnMount:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->loadAd()V

    :cond_5
    return-void
.end method

.method private synthetic lambda$onDetachedFromWindow$1()V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->destroy()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->autoRefreshEnabled:Z

    invoke-virtual {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    :cond_1
    return-void
.end method

.method private synthetic lambda$requestLayout$0(Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p1, v2, v2, v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->measureAndLayout(IIII)V

    return-void
.end method

.method private maybeAttachAdView()V
    .locals 5

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adFormat:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    new-instance v3, LG7;

    const/4 v4, 0x4

    invoke-direct {v3, p0, v0, v1, v4}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static preloadNativeUIComponentAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/MaxAdFormat;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/facebook/react/bridge/Promise;",
            "Lcom/facebook/react/bridge/ReactContext;",
            ")V"
        }
    .end annotation

    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-direct {v0, p0, p1, p2, p8}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;-><init>(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLcom/facebook/react/bridge/ReactContext;)V

    sget-object p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, p3}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setPlacement(Ljava/lang/String;)V

    invoke-virtual {v0, p4}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setCustomData(Ljava/lang/String;)V

    invoke-virtual {v0, p5}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setExtraParameters(Ljava/util/Map;)V

    invoke-virtual {v0, p6}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setLocalExtraParameters(Ljava/util/Map;)V

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->loadAd()V

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p7, p0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public destroy()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->detachAdView()V

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadedUiComponentInstances:Ljava/util/Map;

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-ne v1, v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unmounting the preloaded AdView ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") for Ad Unit ID "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unmounting the AdView ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") to destroy for Ad Unit ID "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponentInstances:Ljava/util/Map;

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->destroy()V

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    :cond_1
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "com.applovin"

    invoke-static {v0, p0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->viewOnTouch(Ljava/lang/String;Landroid/view/View;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, LTC1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public loadAd()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Attempting to load uninitialized native UI component for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->loadAd()V

    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->autoRefreshEnabled:Z

    invoke-virtual {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    :cond_0
    new-instance v0, Lk5;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method protected onMeasure(II)V
    .locals 1
    .param p1, "widthMeasureSpec"    # I
    .param p2, "heightMeasureSpec"    # I

    const-string v0, "com.applovin"

    const/4 v0, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, LTC1;->onMeasure(II)V

    return-void
.end method

.method public onSetProps()V
    .locals 0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->maybeAttachAdView()V

    return-void
.end method

.method public requestLayout()V
    .locals 4

    invoke-super {p0}, LTC1;->requestLayout()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/applovin/reactnative/a;

    invoke-direct {v1, p0, v0}, Lcom/applovin/reactnative/a;-><init>(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V

    const-wide/16 v2, 0x1f4

    invoke-virtual {p0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public setAdFormat(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Attempting to set ad format "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " after the native UI component is created"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v0, "BANNER"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat(Landroid/content/Context;)Lcom/applovin/mediation/MaxAdFormat;

    move-result-object p1

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adFormat:Lcom/applovin/mediation/MaxAdFormat;

    return-void

    :cond_1
    const-string v0, "MREC"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adFormat:Lcom/applovin/mediation/MaxAdFormat;

    return-void

    :cond_2
    const-string v0, "Attempting to set an invalid ad format of \""

    const-string v1, "\" for "

    invoke-static {v0, p1, v1}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void
.end method

.method public setAdUnitId(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Attempting to set Ad Unit ID "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " after the native UI component is created"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adUnitId:Ljava/lang/String;

    return-void
.end method

.method public setAdViewId(I)V
    .locals 0

    iput p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adViewId:I

    return-void
.end method

.method public setAdaptiveBannerEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->adaptiveBannerEnabled:Z

    return-void
.end method

.method public setAutoRefreshEnabled(Z)V
    .locals 1

    iput-boolean p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->autoRefreshEnabled:Z

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setAutoRefreshEnabled(Z)V

    :cond_0
    return-void
.end method

.method public setCustomData(Ljava/lang/String;)V
    .locals 1

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->customData:Ljava/lang/String;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setCustomData(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXUtils;->convertReadbleArrayToHashMap(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->extraParameters:Ljava/util/Map;

    return-void
.end method

.method public setLoadOnMount(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->loadOnMount:Z

    return-void
.end method

.method public setLocalExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXUtils;->convertReadbleArrayToHashMap(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->localExtraParameters:Ljava/util/Map;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void

    :cond_1
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->localExtraParameters:Ljava/util/Map;

    return-void
.end method

.method public setPlacement(Ljava/lang/String;)V
    .locals 1

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->placement:Ljava/lang/String;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXAdView;->uiComponent:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;->setPlacement(Ljava/lang/String;)V

    :cond_0
    return-void
.end method
