.class public Lcom/applovin/reactnative/AppLovinMAXNativeAdView;
.super LTC1;
.source "SourceFile"

# interfaces
.implements Lcom/applovin/mediation/MaxAdRevenueListener;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Landroid/view/ViewGroup$OnHierarchyChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;,
        Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;
    }
.end annotation


# static fields
.field private static final ADVERTISER_VIEW_TAG:I = 0x8

.field private static final BODY_VIEW_TAG:I = 0x4

.field private static final CALL_TO_ACTION_VIEW_TAG:I = 0x5

.field private static final ICON_VIEW_TAG:I = 0x3

.field private static final MEDIA_VIEW_CONTAINER_TAG:I = 0x2

.field private static final TITLE_LABEL_TAG:I = 0x1


# instance fields
.field private adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

.field private adUnitId:Ljava/lang/String;

.field private final clickableViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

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

.field private final isAdUnitIdSet:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final isLoading:Ljava/util/concurrent/atomic/AtomicBoolean;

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

.field private mediaView:Landroid/view/View;

.field private nativeAd:Lcom/applovin/mediation/MaxAd;

.field private optionsView:Landroid/view/View;

.field private placement:Ljava/lang/String;

.field private final reactContext:Lcom/facebook/react/bridge/ReactContext;

.field private final renderNativeAdHandler:Landroid/os/Handler;

.field private final renderNativeAdTask:Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;

.field private final surfaceId:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    const-string v0, "AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    const-string v0, "com.applovin"

    move-object/16 v0, p0

    move-object/16 v1, p1

    const/4 v2, 0x0

    invoke-direct/range {v0 .. v2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;Lcom/safedk/android/analytics/events/base/StatsEvent;)V

    const-string v0, "Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V"

    invoke-static {p0}, Lcom/safedk/android/analytics/brandsafety/creatives/CreativeInfoManager;->onMaxNativeAdCreated(Landroid/view/ViewGroup;)V

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/safedk/android/analytics/events/base/StatsEvent;)V
    .locals 2
    .param p1, "p1"    # Landroid/content/Context;
    .param p2, "p2"    # Lcom/safedk/android/analytics/events/base/StatsEvent;

    const-string v0, "AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez v0, :cond_0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    return-void

    :cond_0
    nop

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isLoading:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isAdUnitIdSet:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdHandler:Landroid/os/Handler;

    new-instance v0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;

    invoke-direct {v0, p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;-><init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdTask:Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    move-object v0, p1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {p1}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->surfaceId:I

    return-void
.end method

.method public static synthetic i(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->lambda$onDetachedFromWindow$0()V

    return-void
.end method

.method public static synthetic k(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->lambda$onChildViewAdded$1(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method

.method public static bridge synthetic l(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    return-object p0
.end method

.method private static synthetic lambda$onChildViewAdded$1(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$onDetachedFromWindow$0()V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->destroy()V

    :cond_0
    return-void
.end method

.method public static bridge synthetic m(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    return-object p0
.end method

.method private maybeDestroyCurrentAd()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->destroy(Lcom/applovin/mediation/MaxAd;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    :cond_2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public static bridge synthetic n(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isLoading:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object p0
.end method

.method public static bridge synthetic p(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    return-object p0
.end method

.method public static bridge synthetic q(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/applovin/mediation/MaxAd;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    return-object p0
.end method

.method public static bridge synthetic r(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Lcom/facebook/react/bridge/ReactContext;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    return-object p0
.end method

.method public static bridge synthetic s(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)Landroid/os/Handler;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdHandler:Landroid/os/Handler;

    return-object p0
.end method

.method private sendAdLoadedReactNativeEventForAd(Lcom/applovin/mediation/nativeAds/MaxNativeAd;)V
    .locals 12

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getTitle()Ljava/lang/String;

    move-result-object v1

    const-string v2, "title"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getAdvertiser()Ljava/lang/String;

    move-result-object v1

    const-string v3, "advertiser"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getBody()Ljava/lang/String;

    move-result-object v1

    const-string v4, "body"

    invoke-interface {v0, v4, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getCallToAction()Ljava/lang/String;

    move-result-object v1

    const-string v5, "callToAction"

    invoke-interface {v0, v5, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object v1

    const-string v6, "starRating"

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    invoke-interface {v0, v6, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    :cond_0
    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getMediaContentAspectRatio()F

    move-result v1

    const/4 v7, 0x0

    cmpl-float v7, v1, v7

    if-lez v7, :cond_1

    const-string v7, "mediaContentAspectRatio"

    float-to-double v8, v1

    invoke-interface {v0, v7, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    :cond_1
    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getIcon()Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;

    move-result-object v1

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-nez v1, :cond_3

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getIconView()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    move v1, v7

    goto :goto_1

    :cond_3
    :goto_0
    move v1, v8

    :goto_1
    const-string v9, "isIconImageAvailable"

    invoke-interface {v0, v9, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getOptionsView()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_4

    move v1, v8

    goto :goto_2

    :cond_4
    move v1, v7

    :goto_2
    const-string v9, "isOptionsViewAvailable"

    invoke-interface {v0, v9, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getMediaView()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_5

    move v1, v8

    goto :goto_3

    :cond_5
    move v1, v7

    :goto_3
    const-string v10, "isMediaViewAvailable"

    invoke-interface {v0, v10, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getTitle()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v1, v2, v11}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getAdvertiser()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getBody()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getCallToAction()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v5, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getStarRating()Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-interface {v1, v6, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    :cond_6
    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getIcon()Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getUri()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v2}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getUri()Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "url"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v2}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_8

    const-string v2, "image"

    invoke-interface {v1, v2, v8}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_8
    :goto_4
    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getOptionsView()Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_9

    move v2, v8

    goto :goto_5

    :cond_9
    move v2, v7

    :goto_5
    invoke-interface {v1, v9, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getMediaView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_a

    move v7, v8

    :cond_a
    invoke-interface {v1, v10, v7}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object p1

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-virtual {p1, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v2, "nativeAd"

    invoke-interface {p1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "nativeAdImpl"

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->surfaceId:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    const-string v3, "onAdLoadedEvent"

    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private static sizeToFit(Landroid/view/View;Landroid/view/View;)V
    .locals 3

    if-eqz p0, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-static {v2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->measure(II)V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v1, v0, p1}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method public static bridge synthetic t(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)I
    .locals 0

    iget p0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->surfaceId:I

    return p0
.end method

.method public static bridge synthetic u(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/applovin/mediation/MaxAd;)V
    .locals 0

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    return-void
.end method

.method public static bridge synthetic v(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V
    .locals 0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->maybeDestroyCurrentAd()V

    return-void
.end method

.method public static bridge synthetic w(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;Lcom/applovin/mediation/nativeAds/MaxNativeAd;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sendAdLoadedReactNativeEventForAd(Lcom/applovin/mediation/nativeAds/MaxNativeAd;)V

    return-void
.end method

.method public static bridge synthetic x(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public destroy()V
    .locals 1

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->maybeDestroyCurrentAd()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->destroy()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    :cond_0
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
    .locals 5

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getSdk()Lcom/applovin/sdk/AppLovinSdk;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "AppLovinMAXNativeAdView.loadAd"

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isLoading:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Loading a native ad for Ad Unit ID: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "..."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->getAdUnitId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v3

    invoke-virtual {v3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getSdk()Lcom/applovin/sdk/AppLovinSdk;

    move-result-object v3

    iget-object v4, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {v0, v1, v3, v4}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;-><init>(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    invoke-virtual {v0, p0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    new-instance v1, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;

    invoke-direct {v1, p0, v2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView$NativeAdListener;-><init>(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;I)V

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setNativeAdListener(Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;)V

    :cond_2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->placement:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setPlacement(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->customData:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setCustomData(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->extraParameters:Ljava/util/Map;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v2, v3, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->localExtraParameters:Ljava/util/Map;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v2, v3, v1}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adLoader:Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->loadAd()V

    return-void

    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Ignoring request to load native ad for Ad Unit ID "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", another ad load in progress"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void
.end method

.method public onAdRevenuePaid(Lcom/applovin/mediation/MaxAd;)V
    .locals 4

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    move-result-object v0

    iget v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->surfaceId:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    const-string v3, "onAdRevenuePaidEvent"

    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onChildViewAdded(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    new-instance v0, Ll;

    const/16 v1, 0xf

    invoke-direct {v0, v1, p2, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onChildViewRemoved(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    new-instance v0, Lk5;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    if-ne p1, p2, :cond_0

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-static {p2, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    return-void

    :cond_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    if-ne p1, p2, :cond_1

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-static {p2, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    :cond_1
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

    invoke-virtual {p0, v0, v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, LTC1;->onMeasure(II)V

    return-void
.end method

.method public onSetProps()V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isAdUnitIdSet:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->loadAd()V

    :cond_0
    return-void
.end method

.method public renderNativeAd()V
    .locals 4

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdHandler:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->renderNativeAdTask:Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;

    const-wide/16 v2, 0x32

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public setAdUnitId(Ljava/lang/String;)V
    .locals 1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->isAdUnitIdSet:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method

.method public setAdvertiserView(I)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getAdvertiser()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "Cannot find an advertiser view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    const/16 p1, 0x8

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public setBodyView(I)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getBody()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "Cannot find a body view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    const/4 p1, 0x4

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public setCallToActionView(I)V
    .locals 3

    const/4 v0, 0x5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v2}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v2

    invoke-virtual {v2}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getCallToAction()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    if-nez v2, :cond_1

    const-string v0, "Cannot find a callToAction view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    const/4 p1, 0x1

    invoke-virtual {v2, p1}, Landroid/view/View;->setClickable(Z)V

    instance-of p1, v2, Landroid/view/ViewGroup;

    if-eqz p1, :cond_3

    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-nez p1, :cond_2

    new-instance p1, Landroid/widget/Button;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {p1, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    move-object v0, v2

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-static {p1, v2}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public setCustomData(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->customData:Ljava/lang/String;

    return-void
.end method

.method public setExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXUtils;->convertReadbleArrayToHashMap(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->extraParameters:Ljava/util/Map;

    return-void
.end method

.method public setIconView(I)V
    .locals 2

    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    if-nez v0, :cond_0

    const-string v0, "Cannot find an icon image with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    const/4 p1, 0x3

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getIcon()Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getUri()Landroid/net/Uri;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lcom/applovin/mediation/nativeAds/MaxNativeAd$MaxNativeAdImage;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    return-void
.end method

.method public setLocalExtraParameters(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXUtils;->convertReadbleArrayToHashMap(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->localExtraParameters:Ljava/util/Map;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void

    :cond_1
    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->localExtraParameters:Ljava/util/Map;

    return-void
.end method

.method public setMediaView(I)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getMediaView()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-nez v0, :cond_1

    const-string v0, "Cannot find a media view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_0

    :cond_2
    if-eq p1, v0, :cond_3

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    invoke-static {p1, v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->mediaView:Landroid/view/View;

    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_4

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    :cond_4
    :goto_1
    return-void
.end method

.method public setOptionsView(I)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getOptionsView()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-nez v0, :cond_1

    const-string v0, "Cannot find an options view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_0

    :cond_2
    if-eq p1, v0, :cond_3

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->optionsView:Landroid/view/View;

    invoke-static {p1, v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->sizeToFit(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method

.method public setPlacement(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->placement:Ljava/lang/String;

    return-void
.end method

.method public setTitleView(I)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->nativeAd:Lcom/applovin/mediation/MaxAd;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAd;->getNativeAd()Lcom/applovin/mediation/nativeAds/MaxNativeAd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAd;->getTitle()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "Cannot find a title view with tag \""

    const-string v1, "\" for "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->adUnitId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->clickableViews:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public updateAssetView(ILjava/lang/String;)V
    .locals 1

    const-string v0, "TitleView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setTitleView(I)V

    return-void

    :cond_0
    const-string v0, "AdvertiserView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setAdvertiserView(I)V

    return-void

    :cond_1
    const-string v0, "BodyView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setBodyView(I)V

    return-void

    :cond_2
    const-string v0, "CallToActionView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setCallToActionView(I)V

    return-void

    :cond_3
    const-string v0, "IconView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setIconView(I)V

    return-void

    :cond_4
    const-string v0, "OptionsView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setOptionsView(I)V

    return-void

    :cond_5
    const-string v0, "MediaView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->setMediaView(I)V

    :cond_6
    return-void
.end method
