.class public Lcom/applovin/reactnative/AppLovinMAXModuleImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/LifecycleEventListener;
.implements Lcom/applovin/mediation/MaxAdListener;
.implements Lcom/applovin/mediation/MaxAdViewAdListener;
.implements Lcom/applovin/mediation/MaxRewardedAdListener;
.implements Lcom/applovin/mediation/MaxAdRevenueListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;
    }
.end annotation


# static fields
.field private static final ALCompatibleNativeSdkVersions:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final BOTTOM_CENTER:Ljava/lang/String; = "bottom_center"

.field private static final BOTTOM_LEFT:Ljava/lang/String; = "bottom_left"

.field private static final BOTTOM_RIGHT:Ljava/lang/String; = "bottom_right"

.field private static final CENTERED:Ljava/lang/String; = "centered"

.field private static final CENTER_LEFT:Ljava/lang/String; = "center_left"

.field private static final CENTER_RIGHT:Ljava/lang/String; = "center_right"

.field private static final DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

.field public static final NAME:Ljava/lang/String; = "AppLovinMAX"

.field private static final PLUGIN_VERSION:Ljava/lang/String; = "9.6.0"

.field private static final SDK_TAG:Ljava/lang/String; = "AppLovinSdk"

.field private static final TAG:Ljava/lang/String; = "AppLovinMAXModule"

.field private static final TOP_CENTER:Ljava/lang/String; = "top_center"

.field private static final TOP_LEFT:Ljava/lang/String; = "top_left"

.field private static final TOP_RIGHT:Ljava/lang/String; = "top_right"

.field private static final USER_GEOGRAPHY_GDPR:Ljava/lang/String; = "G"

.field private static final USER_GEOGRAPHY_OTHER:Ljava/lang/String; = "O"

.field private static final USER_GEOGRAPHY_UNKNOWN:Ljava/lang/String; = "U"

.field private static currentActivity:Landroid/app/Activity;

.field public static instance:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;


# instance fields
.field private final adUnitIdsToShowAfterCreate:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final adViewAdFormats:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/MaxAdFormat;",
            ">;"
        }
    .end annotation
.end field

.field private final adViewOffsets:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/graphics/Point;",
            ">;"
        }
    .end annotation
.end field

.field private final adViewPositions:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final adViewWidths:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final adViews:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/ads/MaxAdView;",
            ">;"
        }
    .end annotation
.end field

.field private final appOpenAds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/ads/MaxAppOpenAd;",
            ">;"
        }
    .end annotation
.end field

.field private final disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private initializationAdUnitIdsToSet:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final interstitials:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/ads/MaxInterstitialAd;",
            ">;"
        }
    .end annotation
.end field

.field private isPluginInitialized:Z

.field private isSdkInitialized:Z

.field private lastRotation:I

.field private final reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private final rewardedAds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/applovin/mediation/ads/MaxRewardedAd;",
            ">;"
        }
    .end annotation
.end field

.field private final sdk:Lcom/applovin/sdk/AppLovinSdk;

.field private sdkConfiguration:Lcom/applovin/sdk/AppLovinSdkConfiguration;

.field private final segmentCollectionBuilder:Lcom/applovin/mediation/MaxSegmentCollection$Builder;

.field private testDeviceAdvertisingIdsToSet:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private windowManager:Landroid/view/WindowManager;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Landroid/graphics/Point;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Landroid/graphics/Point;-><init>(II)V

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->ALCompatibleNativeSdkVersions:Ljava/util/Map;

    const-string v1, "9.6.0"

    const-string v2, "13.6.3"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.5.1"

    const-string v2, "13.6.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.5.0"

    const-string v2, "13.6.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.4.2"

    const-string v2, "13.5.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.4.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.4.0"

    const-string v2, "13.5.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.3.1"

    const-string v2, "13.4.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.3.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.2.1"

    const-string v2, "13.3.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.2.0"

    const-string v2, "13.3.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.1.0"

    const-string v2, "13.2.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "9.0.0"

    const-string v2, "13.0.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.2.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.1.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.1.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.5"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.4"

    const-string v2, "13.0.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.3"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.2"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "8.0.0"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lcom/applovin/mediation/MaxSegmentCollection;->builder()Lcom/applovin/mediation/MaxSegmentCollection$Builder;

    move-result-object v0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->segmentCollectionBuilder:Lcom/applovin/mediation/MaxSegmentCollection$Builder;

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->appOpenAds:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewOffsets:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewWidths:Ljava/util/Map;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adUnitIdsToShowAfterCreate:Ljava/util/List;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->ALCompatibleNativeSdkVersions:Ljava/util/Map;

    const-string v1, "9.6.0"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    sget-object v1, Lcom/applovin/sdk/AppLovinSdk;->VERSION:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-direct {p0, v1, v0, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isInclusiveVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    sput-object p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->instance:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->currentActivity:Landroid/app/Activity;

    invoke-static {p1}, Lcom/applovin/sdk/AppLovinSdk;->getInstance(Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdk;

    move-result-object v0

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {p1, p0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "Incompatible native SDK version "

    const-string v2, " found for plugin 9.6.0"

    invoke-static {v0, v1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static synthetic a(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$destroyAdView$11(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p2, p0, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewCustomData$6(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinSdkConfiguration;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$initialize$0(Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinSdkConfiguration;)V

    return-void
.end method

.method private createAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)V
    .locals 9

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lwg;

    const/4 v8, 0x0

    move-object v2, p0

    move-object v4, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v8}, Lwg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private createAdWaterfallInfo(Lcom/applovin/mediation/MaxAdWaterfallInfo;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    const-string v1, "name"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAdWaterfallInfo;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "testName"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAdWaterfallInfo;->getTestName()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAdWaterfallInfo;->getNetworkResponses()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/applovin/mediation/MaxNetworkResponseInfo;

    invoke-direct {p0, v3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createNetworkResponseInfo(Lcom/applovin/mediation/MaxNetworkResponseInfo;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_1
    const-string v2, "networkResponses"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAdWaterfallInfo;->getLatencyMillis()J

    move-result-wide v1

    long-to-double v1, v1

    const-string p1, "latencyMillis"

    invoke-interface {v0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method private createNetworkResponseInfo(Lcom/applovin/mediation/MaxNetworkResponseInfo;)Lcom/facebook/react/bridge/WritableMap;
    .locals 7

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p1}, Lcom/applovin/mediation/MaxNetworkResponseInfo;->getAdLoadState()Lcom/applovin/mediation/MaxNetworkResponseInfo$AdLoadState;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const-string v2, "adLoadState"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxNetworkResponseInfo;->getMediatedNetwork()Lcom/applovin/mediation/MaxMediatedNetworkInfo;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "name"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxMediatedNetworkInfo;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "adapterClassName"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxMediatedNetworkInfo;->getAdapterClassName()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "adapterVersion"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxMediatedNetworkInfo;->getAdapterVersion()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "sdkVersion"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxMediatedNetworkInfo;->getSdkVersion()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "mediatedNetwork"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    invoke-interface {p1}, Lcom/applovin/mediation/MaxNetworkResponseInfo;->getCredentials()Landroid/os/Bundle;

    move-result-object v1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/lang/String;

    if-eqz v6, :cond_1

    check-cast v5, Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    const-string v1, "credentials"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxNetworkResponseInfo;->getError()Lcom/applovin/mediation/MaxError;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "message"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "adLoadFailureInfo"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxError;->getAdLoadFailureInfo()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "code"

    invoke-interface {v1}, Lcom/applovin/mediation/MaxError;->getCode()I

    move-result v1

    invoke-interface {v2, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "error"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_3
    invoke-interface {p1}, Lcom/applovin/mediation/MaxNetworkResponseInfo;->getLatencyMillis()J

    move-result-wide v1

    long-to-double v1, v1

    const-string p1, "latencyMillis"

    invoke-interface {v0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method public static synthetic d(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p8}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$preloadNativeUIComponentAdView$2(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public static d(Ljava/lang/String;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[AppLovinMAXModule] "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 3
    const-string v0, "AppLovinSdk"

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private destroyAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lxg;

    const/4 v2, 0x4

    invoke-direct {v1, v2, p2, p0, p1}, Lxg;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic e(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewLocalExtraParameters$14(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public static e(Ljava/lang/String;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[AppLovinMAXModule] "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 3
    const-string v0, "AppLovinSdk"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static synthetic f(Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinCmpError;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$showCmpForExistingUser$1(Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinCmpError;)V

    return-void
.end method

.method public static synthetic g(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p2, p0, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewPlacement$5(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method private getAdUnitInfo(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "adUnitId"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method private static getAppLovinConsentFlowUserGeography(Ljava/lang/String;)Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;
    .locals 1

    const-string v0, "G"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;->GDPR:Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    return-object p0

    :cond_0
    const-string v0, "O"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object p0, Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;->OTHER:Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    return-object p0

    :cond_1
    sget-object p0, Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;->UNKNOWN:Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    return-object p0
.end method

.method private getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat(Landroid/content/Context;)Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    return-object v0
.end method

.method public static getDeviceSpecificBannerAdViewAdFormat(Landroid/content/Context;)Lcom/applovin/mediation/MaxAdFormat;
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/applovin/sdk/AppLovinSdkUtils;->isTablet(Landroid/content/Context;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, Lcom/applovin/mediation/MaxAdFormat;->LEADER:Lcom/applovin/mediation/MaxAdFormat;

    return-object p0

    :cond_0
    sget-object p0, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    return-object p0
.end method

.method private getInitializationMessage()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdkConfiguration:Lcom/applovin/sdk/AppLovinSdkConfiguration;

    if-eqz v1, :cond_0

    const-string v2, "countryCode"

    invoke-interface {v1}, Lcom/applovin/sdk/AppLovinSdkConfiguration;->getCountryCode()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdkConfiguration:Lcom/applovin/sdk/AppLovinSdkConfiguration;

    invoke-interface {v1}, Lcom/applovin/sdk/AppLovinSdkConfiguration;->getConsentFlowUserGeography()Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    move-result-object v1

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getRawAppLovinConsentFlowUserGeography(Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "consentFlowUserGeography"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdkConfiguration:Lcom/applovin/sdk/AppLovinSdkConfiguration;

    invoke-interface {v1}, Lcom/applovin/sdk/AppLovinSdkConfiguration;->isTestModeEnabled()Z

    move-result v1

    const-string v2, "isTestModeEnabled"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_0
    return-object v0
.end method

.method public static getInstance()Lcom/applovin/reactnative/AppLovinMAXModuleImpl;
    .locals 1

    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->instance:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    return-object v0
.end method

.method private getLocalExtraParameterKeyForAmazonResult(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DTBAdResponse"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "amazon_ad_response"

    return-object p1

    :cond_0
    const-string p1, "amazon_ad_error"

    return-object p1
.end method

.method private static getOffsetPixels(FFLandroid/content/Context;)Landroid/graphics/Point;
    .locals 1

    new-instance v0, Landroid/graphics/Point;

    float-to-int p0, p0

    invoke-static {p2, p0}, Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I

    move-result p0

    float-to-int p1, p1

    invoke-static {p2, p1}, Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I

    move-result p1

    invoke-direct {v0, p0, p1}, Landroid/graphics/Point;-><init>(II)V

    return-object v0
.end method

.method private static getRawAppLovinConsentFlowUserGeography(Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;->GDPR:Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    if-ne v0, p0, :cond_0

    const-string p0, "G"

    return-object p0

    :cond_0
    sget-object v0, Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;->OTHER:Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    if-ne v0, p0, :cond_1

    const-string p0, "O"

    return-object p0

    :cond_1
    const-string p0, "U"

    return-object p0
.end method

.method public static synthetic h(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$hideAdView$10(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method private hideAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lxg;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p2, p0, p1}, Lxg;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic i(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Z)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$createAdView$4(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Z)V

    return-void
.end method

.method private isInclusiveVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->toVersionCode(Ljava/lang/String;)I

    move-result p1

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->toVersionCode(Ljava/lang/String;)I

    move-result p2

    if-ge p1, p2, :cond_1

    return v2

    :cond_1
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_2

    invoke-static {p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->toVersionCode(Ljava/lang/String;)I

    move-result p2

    if-le p1, p2, :cond_2

    return v2

    :cond_2
    return v1
.end method

.method public static synthetic j(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$updateAdViewPosition$8(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;)V

    return-void
.end method

.method public static synthetic k(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$showAdView$9(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic l(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewExtraParameters$13(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$createAdView$4(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Z)V
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Creating "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", position: \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", and offset: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    move-object v1, p0

    move-object v3, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " does not exist"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    if-nez p2, :cond_1

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeAttachToCurrentActivity(Lcom/applovin/mediation/ads/MaxAdView;)V

    iget-object p2, v1, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    invoke-interface {p2, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, v2, v3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    :cond_1
    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxAdView;->loadAd()V

    iget-object p1, v1, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adUnitIdsToShowAfterCreate:Ljava/util/List;

    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-direct {p0, v2, v3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    iget-object p1, v1, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adUnitIdsToShowAfterCreate:Ljava/util/List;

    invoke-interface {p1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method

.method private synthetic lambda$destroyAdView$11(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Destroying "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setListener(Lcom/applovin/mediation/MaxAdViewAdListener;)V

    invoke-virtual {v0, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    invoke-static {v0}, Lcom/safedk/android/internal/special/SpecialsBridge;->maxAdViewDestroy(Lcom/applovin/mediation/ads/MaxAdView;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewOffsets:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewWidths:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static synthetic lambda$destroyNativeUIComponentAdView$3(ILcom/facebook/react/bridge/Promise;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->destroyNativeUIComponentAdView(ILcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method private synthetic lambda$hideAdView$10(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Hiding "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adUnitIdsToShowAfterCreate:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    const/16 p1, 0x8

    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p2}, Lcom/applovin/mediation/ads/MaxAdView;->stopAutoRefresh()V

    return-void
.end method

.method private synthetic lambda$initialize$0(Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinSdkConfiguration;)V
    .locals 1

    const-string v0, "SDK initialized"

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdkConfiguration:Lcom/applovin/sdk/AppLovinSdkConfiguration;

    const/4 p2, 0x1

    iput-boolean p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isSdkInitialized:Z

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v0, "window"

    invoke-virtual {p2, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/WindowManager;

    iput-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->windowManager:Landroid/view/WindowManager;

    invoke-interface {p2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/Display;->getRotation()I

    move-result p2

    iput p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lastRotation:I

    new-instance p2, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {p2, p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Landroid/content/Context;)V

    invoke-virtual {p2}, Landroid/view/OrientationEventListener;->enable()V

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInitializationMessage()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method private synthetic lambda$preloadNativeUIComponentAdView$2(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;)V
    .locals 9

    iget-object v8, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    move-object v0, p1

    move-object v1, p2

    move v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    invoke-static/range {v0 .. v8}, Lcom/applovin/reactnative/AppLovinMAXAdView;->preloadNativeUIComponentAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method

.method private synthetic lambda$setAdViewBackgroundColor$12(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Setting "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" to color: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {p2, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setBackgroundColor(I)V

    return-void
.end method

.method private synthetic lambda$setAdViewCustomData$6(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 7

    const-string v0, "Setting custom data \""

    const-string v1, "\" for "

    invoke-static {v0, p1, v1}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    sget-object v5, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    const/4 v6, 0x1

    const-string v4, ""

    move-object v1, p0

    move-object v3, p2

    move-object v2, p3

    invoke-direct/range {v1 .. v6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " does not exist"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p2, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setCustomData(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$setAdViewExtraParameters$13(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Setting "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " extra with key: \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" value: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p4, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {v0, p2, p3}, Lcom/applovin/mediation/ads/MaxAdView;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "force_banner"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, p1, :cond_2

    invoke-static {p3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    goto :goto_0

    :cond_1
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object p1

    :goto_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    invoke-interface {p2, p4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p4, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_2
    const-string v0, "adaptive_banner"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_4

    const-string p2, "Setting adaptive banners via extra parameters is deprecated and will be removed in a future plugin version. Please use the BannerAd.createAd(adUnitId: string, position: AdViewPosition, xOffset: number, yOffset: number, isAdaptive: boolean) API to properly configure adaptive banners."

    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    invoke-static {p3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;

    invoke-interface {p2, p4}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;

    invoke-interface {p2, p4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :goto_1
    invoke-direct {p0, p4, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    :cond_4
    return-void
.end method

.method private synthetic lambda$setAdViewLocalExtraParameters$14(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Setting "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " local extra with key: \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" value: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p4, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p4

    if-nez p4, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p4, p2, p3}, Lcom/applovin/mediation/ads/MaxAdView;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private synthetic lambda$setAdViewPlacement$5(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 7

    const-string v0, "Setting placement \""

    const-string v1, "\" for "

    invoke-static {v0, p1, v1}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    sget-object v5, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    const/4 v6, 0x1

    const-string v4, ""

    move-object v1, p0

    move-object v3, p2

    move-object v2, p3

    invoke-direct/range {v1 .. v6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " does not exist"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p2, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setPlacement(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$setAdViewWidth$7(ILcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Setting width "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " for \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\" with ad unit identifier \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getSize()Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getWidth()I

    move-result v0

    if-ge p1, v0, :cond_0

    const-string v1, "dp is smaller than the minimum required width: "

    const-string v2, "dp for ad format: "

    const-string v3, "The provided width: "

    invoke-static {p1, v3, v0, v1, v2}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ". Please set the width higher than the minimum required."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewWidths:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p3, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method private synthetic lambda$showAdView$9(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Showing "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist for ad unit id "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adUnitIdsToShowAfterCreate:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeAttachToCurrentActivity(Lcom/applovin/mediation/ads/MaxAdView;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxAdView;->startAutoRefresh()V

    return-void
.end method

.method private static synthetic lambda$showCmpForExistingUser$1(Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinCmpError;)V
    .locals 3

    if-nez p1, :cond_0

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p1}, Lcom/applovin/sdk/AppLovinCmpError;->getCode()Lcom/applovin/sdk/AppLovinCmpError$Code;

    move-result-object v1

    invoke-virtual {v1}, Lcom/applovin/sdk/AppLovinCmpError$Code;->getValue()I

    move-result v1

    const-string v2, "code"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "message"

    invoke-interface {p1}, Lcom/applovin/sdk/AppLovinCmpError;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "cmpCode"

    invoke-interface {p1}, Lcom/applovin/sdk/AppLovinCmpError;->getCmpCode()I

    move-result v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "cmpMessage"

    invoke-interface {p1}, Lcom/applovin/sdk/AppLovinCmpError;->getCmpMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p0, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method private synthetic lambda$startAutoRefresh$15(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Starting auto refresh "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p2}, Lcom/applovin/mediation/ads/MaxAdView;->startAutoRefresh()V

    return-void
.end method

.method private synthetic lambda$stopAutoRefresh$16(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Stopping auto refresh "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p2

    if-nez p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {p2}, Lcom/applovin/mediation/ads/MaxAdView;->stopAutoRefresh()V

    return-void
.end method

.method private synthetic lambda$updateAdViewPosition$8(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Updating "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " position to \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" for ad unit id \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-direct {p0, p3, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " does not exist"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {v0, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewOffsets:Ljava/util/Map;

    invoke-interface {p2, p3, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p3, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method private logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "invalid ad format: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logStackTrace(Ljava/lang/Exception;)V

    return-void
.end method

.method private logStackTrace(Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void
.end method

.method public static logUninitializedAccessError(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public static logUninitializedAccessError(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    .line 2
    const-string v0, "ERROR: Failed to execute "

    const-string v1, "() - please ensure the AppLovin MAX React Native module has been initialized by calling \'AppLovinMAX.initialize(...);\'!"

    .line 3
    invoke-static {v0, p0, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p1, :cond_0

    .line 4
    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic m(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$startAutoRefresh$15(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method private maybeAttachToCurrentActivity(Lcom/applovin/mediation/ads/MaxAdView;)V
    .locals 3

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeGetCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Landroid/widget/RelativeLayout;

    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v1, v2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {p1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, p1}, Landroid/app/Activity;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_0
    return-void
.end method

.method private maybeGetCurrentActivity()Landroid/app/Activity;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->hasCurrentActivity()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    sput-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->currentActivity:Landroid/app/Activity;

    :cond_0
    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->currentActivity:Landroid/app/Activity;

    return-object v0
.end method

.method public static synthetic n(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$stopAutoRefresh$16(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic o(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p2, p0, p1, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewWidth$7(ILcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic p(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$setAdViewBackgroundColor$12(Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private positionAdView(Lcom/applovin/mediation/MaxAd;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getAdUnitId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method private positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 8

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " does not exist"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    if-nez v1, :cond_1

    .line 5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\'s parent does not exist"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 7
    invoke-virtual {v1, v2}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 8
    iget-object v3, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 9
    iget-object v4, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewOffsets:Ljava/util/Map;

    invoke-interface {v4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Point;

    .line 10
    iget-object v5, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;

    invoke-interface {v5, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    .line 11
    iget-object v6, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewWidths:Ljava/util/Map;

    invoke-interface {v6, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    .line 12
    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewWidths:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_1

    .line 13
    :cond_2
    const-string p1, "top_center"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "bottom_center"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    .line 14
    :cond_3
    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getSize()Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getWidth()I

    move-result p1

    goto :goto_1

    .line 15
    :cond_4
    :goto_0
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result p1

    .line 16
    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v2, p1}, Lcom/applovin/sdk/AppLovinSdkUtils;->pxToDp(Landroid/content/Context;I)I

    move-result p1

    .line 17
    :goto_1
    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    if-eq p2, v2, :cond_5

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->LEADER:Lcom/applovin/mediation/MaxAdFormat;

    if-ne p2, v2, :cond_6

    :cond_5
    if-nez v5, :cond_6

    .line 18
    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p2, p1, v2}, Lcom/applovin/mediation/MaxAdFormat;->getAdaptiveSize(ILandroid/content/Context;)Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object v2

    invoke-virtual {v2}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getHeight()I

    move-result v2

    goto :goto_2

    .line 19
    :cond_6
    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->getSize()Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object v2

    invoke-virtual {v2}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getHeight()I

    move-result v2

    .line 20
    :goto_2
    iget-object v5, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v5, p1}, Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I

    move-result p1

    .line 21
    iget-object v5, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v5, v2}, Lcom/applovin/sdk/AppLovinSdkUtils;->dpToPx(Landroid/content/Context;I)I

    move-result v2

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    check-cast v5, Landroid/widget/RelativeLayout$LayoutParams;

    .line 23
    iput v2, v5, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 24
    invoke-virtual {v0, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotation(F)V

    .line 26
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    const/4 v0, 0x0

    .line 27
    invoke-virtual {v5, v0, v0, v0, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 28
    const-string v2, "centered"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    const/4 v7, -0x1

    if-eqz v2, :cond_9

    .line 29
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, p2, :cond_8

    if-eqz v6, :cond_7

    goto :goto_3

    .line 30
    :cond_7
    iput v7, v5, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    goto :goto_4

    .line 31
    :cond_8
    :goto_3
    iput p1, v5, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    :goto_4
    const/16 p1, 0x11

    goto :goto_8

    .line 32
    :cond_9
    const-string v2, "top"

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_a

    const/16 v0, 0x30

    goto :goto_5

    .line 33
    :cond_a
    const-string v2, "bottom"

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_b

    const/16 v0, 0x50

    .line 34
    :cond_b
    :goto_5
    const-string v2, "center"

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_f

    or-int/lit8 v0, v0, 0x1

    .line 35
    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v2, p2, :cond_d

    if-eqz v6, :cond_c

    goto :goto_6

    .line 36
    :cond_c
    iput v7, v5, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    goto :goto_7

    .line 37
    :cond_d
    :goto_6
    iput p1, v5, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    :cond_e
    :goto_7
    move p1, v0

    goto :goto_8

    .line 38
    :cond_f
    iput p1, v5, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    .line 39
    const-string p1, "left"

    invoke-virtual {v3, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_10

    or-int/lit8 p1, v0, 0x3

    goto :goto_8

    .line 40
    :cond_10
    const-string p1, "right"

    invoke-virtual {v3, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_e

    or-int/lit8 p1, v0, 0x5

    .line 41
    :goto_8
    invoke-virtual {v1, p1}, Landroid/widget/RelativeLayout;->setGravity(I)V

    .line 42
    iget p1, v4, Landroid/graphics/Point;->x:I

    iget p2, v4, Landroid/graphics/Point;->y:I

    invoke-virtual {v1, p1, p2, p1, p2}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public static synthetic q(ILcom/facebook/react/bridge/Promise;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lambda$destroyNativeUIComponentAdView$3(ILcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public static bridge synthetic r(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)Ljava/util/Map;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    return-object p0
.end method

.method private retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;
    .locals 6

    .line 1
    sget-object v4, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    const/4 v5, 0x1

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object p1

    return-object p1
.end method

.method private retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)Lcom/applovin/mediation/ads/MaxAdView;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/applovin/mediation/ads/MaxAdView;

    if-nez v0, :cond_2

    if-eqz p3, :cond_2

    if-eqz p4, :cond_2

    .line 3
    invoke-static {}, Lcom/applovin/mediation/MaxAdViewConfiguration;->builder()Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    move-result-object v0

    .line 4
    invoke-virtual {p2}, Lcom/applovin/mediation/MaxAdFormat;->isBannerOrLeaderAd()Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz p5, :cond_0

    .line 5
    sget-object p5, Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;->ANCHORED:Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;

    invoke-interface {v0, p5}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->setAdaptiveType(Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;)Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    goto :goto_0

    .line 6
    :cond_0
    sget-object p5, Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;->NONE:Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;

    invoke-interface {v0, p5}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->setAdaptiveType(Lcom/applovin/mediation/MaxAdViewConfiguration$AdaptiveType;)Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;

    .line 7
    iget-object p5, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->disabledAdaptiveBannerAdUnitIds:Ljava/util/Set;

    invoke-interface {p5, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_1
    :goto_0
    new-instance p5, Lcom/applovin/mediation/ads/MaxAdView;

    invoke-interface {v0}, Lcom/applovin/mediation/MaxAdViewConfiguration$Builder;->build()Lcom/applovin/mediation/MaxAdViewConfiguration;

    move-result-object v0

    invoke-direct {p5, p1, p2, v0}, Lcom/applovin/mediation/ads/MaxAdView;-><init>(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/mediation/MaxAdViewConfiguration;)V

    .line 9
    invoke-virtual {p5, p0}, Lcom/applovin/mediation/ads/MaxAdView;->setListener(Lcom/applovin/mediation/MaxAdViewAdListener;)V

    .line 10
    invoke-virtual {p5, p0}, Lcom/applovin/mediation/ads/MaxAdView;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    .line 11
    const-string p2, "allow_pause_auto_refresh_immediately"

    const-string v0, "true"

    invoke-virtual {p5, p2, v0}, Lcom/applovin/mediation/ads/MaxAdView;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    invoke-interface {p2, p1, p5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewOffsets:Ljava/util/Map;

    invoke-interface {p2, p1, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p5

    :cond_2
    return-object v0
.end method

.method private retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->appOpenAds:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/applovin/mediation/ads/MaxAppOpenAd;

    if-nez v0, :cond_0

    new-instance v0, Lcom/applovin/mediation/ads/MaxAppOpenAd;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-direct {v0, p1, v1}, Lcom/applovin/mediation/ads/MaxAppOpenAd;-><init>(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;)V

    invoke-virtual {v0, p0}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->setListener(Lcom/applovin/mediation/MaxAdListener;)V

    invoke-virtual {v0, p0}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->appOpenAds:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v0
.end method

.method private retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;
    .locals 2

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeGetCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Unable to get current Activity, returning null interstitial for "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "()"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/applovin/mediation/ads/MaxInterstitialAd;

    if-nez p2, :cond_1

    new-instance p2, Lcom/applovin/mediation/ads/MaxInterstitialAd;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-direct {p2, p1, v1, v0}, Lcom/applovin/mediation/ads/MaxInterstitialAd;-><init>(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V

    invoke-virtual {p2, p0}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->setListener(Lcom/applovin/mediation/MaxAdListener;)V

    invoke-virtual {p2, p0}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object p2
.end method

.method private retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;
    .locals 1

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeGetCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Unable to get current Activity, returning null rewarded ad for "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "()"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/applovin/mediation/ads/MaxRewardedAd;

    if-nez p2, :cond_1

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-static {p1, p2, v0}, Lcom/applovin/mediation/ads/MaxRewardedAd;->getInstance(Ljava/lang/String;Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object p2

    invoke-virtual {p2, p0}, Lcom/applovin/mediation/ads/MaxRewardedAd;->setListener(Lcom/applovin/mediation/MaxRewardedAdListener;)V

    invoke-virtual {p2, p0}, Lcom/applovin/mediation/ads/MaxRewardedAd;->setRevenueListener(Lcom/applovin/mediation/MaxAdRevenueListener;)V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object p2
.end method

.method public static bridge synthetic s(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)I
    .locals 0

    iget p0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lastRotation:I

    return p0
.end method

.method private sendReactNativeEventForAdLoadFailed(Ljava/lang/String;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V
    .locals 0

    invoke-virtual {p0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdLoadFailedInfo(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private setAdViewBackgroundColor(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lyg;

    invoke-direct {v1, p2, p0, p1, p3}, Lyg;-><init>(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAdViewCustomData(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lyg;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v5, p1

    move-object v4, p2

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, Lyg;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAdViewExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lvg;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v6, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v7}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAdViewLocalExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lvg;

    move-object v2, p0

    move-object v6, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v6}, Lvg;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAdViewPlacement(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lyg;

    const/4 v6, 0x1

    move-object v2, p0

    move-object v5, p1

    move-object v4, p2

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, Lyg;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAdViewWidth(Ljava/lang/String;ILcom/applovin/mediation/MaxAdFormat;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lf;

    invoke-direct {v1, p2, p3, p0, p1}, Lf;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private setAmazonResult(Ljava/lang/Object;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "Failed to set Amazon result - SDK not initialized: "

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    if-nez p1, :cond_1

    const-string p1, "Failed to set Amazon result - null value"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getLocalExtraParameterKeyForAmazonResult(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    const-string v2, "setAmazonResult"

    if-ne p3, v1, :cond_3

    invoke-direct {p0, p2, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object p2

    if-nez p2, :cond_2

    const-string p1, "Failed to set Amazon result - unable to find interstitial"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-virtual {p2, v0, p1}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_3
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne p3, v1, :cond_5

    invoke-direct {p0, p2, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object p2

    if-nez p2, :cond_4

    const-string p1, "Failed to set Amazon result - unable to find rewarded ad"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_4
    invoke-virtual {p2, v0, p1}, Lcom/applovin/mediation/ads/MaxRewardedAd;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_5
    invoke-static {p2}, Lcom/applovin/reactnative/AppLovinMAXAdView;->getInstance(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v1

    if-nez v1, :cond_6

    invoke-direct {p0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v1

    :cond_6
    if-eqz v1, :cond_7

    invoke-virtual {v1, v0, p1}, Lcom/applovin/mediation/ads/MaxAdView;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Failed to set Amazon result - unable to find "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void
.end method

.method private showAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lxg;

    const/4 v2, 0x3

    invoke-direct {v1, v2, p2, p0, p1}, Lxg;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private startAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lxg;

    const/4 v2, 0x2

    invoke-direct {v1, v2, p2, p0, p1}, Lxg;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private stopAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lxg;

    const/4 v2, 0x1

    invoke-direct {v1, v2, p2, p0, p1}, Lxg;-><init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static bridge synthetic t(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)Landroid/view/WindowManager;
    .locals 0

    iget-object p0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->windowManager:Landroid/view/WindowManager;

    return-object p0
.end method

.method private static toVersionCode(Ljava/lang/String;)I
    .locals 7

    const-string v0, "\\."

    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v4, v0, v2

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    const/4 v6, 0x2

    if-le v5, v6, :cond_0

    const-string v0, "Version number components cannot be longer than two digits -> "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->w(Ljava/lang/String;)V

    return v3

    :cond_0
    mul-int/lit8 v3, v3, 0x64

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v3
.end method

.method public static bridge synthetic u(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;I)V
    .locals 0

    iput p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->lastRotation:I

    return-void
.end method

.method private updateAdViewPosition(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Lcom/applovin/mediation/MaxAdFormat;)V
    .locals 8

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lvg;

    const/4 v7, 0x1

    move-object v2, p0

    move-object v5, p1

    move-object v4, p2

    move-object v6, p3

    move-object v3, p4

    invoke-direct/range {v1 .. v7}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static bridge synthetic v(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p1, p2, p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public static w(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[AppLovinMAXModule] "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "AppLovinSdk"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method


# virtual methods
.method public addSegment(ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    if-eqz v0, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "A segment must be added before calling \'AppLovinMAX.initialize(...);\'"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/Number;

    if-eqz v3, :cond_1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p2

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-eq p2, v1, :cond_2

    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "Value for key "

    const-string v1, " is not an array of integers."

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_2
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->segmentCollectionBuilder:Lcom/applovin/mediation/MaxSegmentCollection$Builder;

    new-instance v1, Lcom/applovin/mediation/MaxSegment;

    invoke-direct {v1, p1, v0}, Lcom/applovin/mediation/MaxSegment;-><init>(ILjava/util/List;)V

    invoke-interface {p2, v1}, Lcom/applovin/mediation/MaxSegmentCollection$Builder;->addSegment(Lcom/applovin/mediation/MaxSegment;)Lcom/applovin/mediation/MaxSegmentCollection$Builder;

    const/4 p1, 0x0

    invoke-interface {p3, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public createBanner(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 6

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "createBanner"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v2

    sget-object v4, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)V

    return-void
.end method

.method public createBannerWithOffsets(Ljava/lang/String;Ljava/lang/String;FFZ)V
    .locals 6

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "createBannerWithOffsets"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p3, p4, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getOffsetPixels(FFLandroid/content/Context;)Landroid/graphics/Point;

    move-result-object v4

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)V

    return-void
.end method

.method public createMRec(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "createMRec"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    sget-object v4, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Landroid/graphics/Point;Z)V

    return-void
.end method

.method public destroyBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "destroyBanner"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public destroyMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "destroyMRec"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public destroyNativeUIComponentAdView(ILcom/facebook/react/bridge/Promise;)V
    .locals 3

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, LAe;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p2, v2}, LAe;-><init>(ILjava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public getAdDisplayFailedInfo(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "code"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "message"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "mediatedNetworkErrorCode"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMediatedNetworkErrorCode()I

    move-result v1

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "mediatedNetworkErrorMessage"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMediatedNetworkErrorMessage()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "adUnitId"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getAdUnitId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v1

    invoke-virtual {v1}, Lcom/applovin/mediation/MaxAdFormat;->getLabel()Ljava/lang/String;

    move-result-object v1

    const-string v2, "adFormat"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "networkName"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getNetworkName()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "networkPlacement"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getNetworkPlacement()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getCreativeId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/applovin/sdk/AppLovinSdkUtils;->isValidString(Ljava/lang/String;)Z

    move-result v1

    const-string v2, ""

    if-eqz v1, :cond_0

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getCreativeId()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const-string v3, "creativeId"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getPlacement()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/applovin/sdk/AppLovinSdkUtils;->isValidString(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getPlacement()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    const-string v3, "placement"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "revenue"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getRevenue()D

    move-result-wide v3

    invoke-interface {v0, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "revenuePrecision"

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getRevenuePrecision()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getWaterfall()Lcom/applovin/mediation/MaxAdWaterfallInfo;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createAdWaterfallInfo(Lcom/applovin/mediation/MaxAdWaterfallInfo;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v3, "waterfall"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getRequestLatencyMillis()J

    move-result-wide v3

    long-to-double v3, v3

    const-string v1, "latencyMillis"

    invoke-interface {v0, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getDspName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/applovin/sdk/AppLovinSdkUtils;->isValidString(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getDspName()Ljava/lang/String;

    move-result-object v2

    :cond_2
    const-string v1, "dspName"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getSize()Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object v2

    invoke-virtual {v2}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getWidth()I

    move-result v2

    const-string v3, "width"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getSize()Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getHeight()I

    move-result p1

    const-string v2, "height"

    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "size"

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0
.end method

.method public getAdLoadFailedInfo(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "adUnitId"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "code"

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getCode()I

    move-result v1

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "message"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "mediatedNetworkErrorCode"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMediatedNetworkErrorCode()I

    move-result v1

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "mediatedNetworkErrorMessage"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getMediatedNetworkErrorMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "adLoadFailureInfo"

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getAdLoadFailureInfo()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p2}, Lcom/applovin/mediation/MaxError;->getWaterfall()Lcom/applovin/mediation/MaxAdWaterfallInfo;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->createAdWaterfallInfo(Lcom/applovin/mediation/MaxAdWaterfallInfo;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "waterfall"

    invoke-interface {v0, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0

    :cond_0
    const/4 p2, -0x1

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v0
.end method

.method public getAdaptiveBannerHeightForWidth(FLcom/facebook/react/bridge/Promise;)V
    .locals 2

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    float-to-int p1, p1

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0, p1, v1}, Lcom/applovin/mediation/MaxAdFormat;->getAdaptiveSize(ILandroid/content/Context;)Lcom/applovin/sdk/AppLovinSdkUtils$Size;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/sdk/AppLovinSdkUtils$Size;->getHeight()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getConstants()Ljava/util/Map;
    .locals 3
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

    const-string v1, "ON_MREC_AD_LOADED_EVENT"

    const-string v2, "OnMRecAdLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_MREC_AD_LOAD_FAILED_EVENT"

    const-string v2, "OnMRecAdLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_MREC_AD_CLICKED_EVENT"

    const-string v2, "OnMRecAdClickedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_MREC_AD_COLLAPSED_EVENT"

    const-string v2, "OnMRecAdCollapsedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_MREC_AD_EXPANDED_EVENT"

    const-string v2, "OnMRecAdExpandedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_MREC_AD_REVENUE_PAID"

    const-string v2, "OnMRecAdRevenuePaid"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_LOADED_EVENT"

    const-string v2, "OnBannerAdLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_LOAD_FAILED_EVENT"

    const-string v2, "OnBannerAdLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_CLICKED_EVENT"

    const-string v2, "OnBannerAdClickedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_COLLAPSED_EVENT"

    const-string v2, "OnBannerAdCollapsedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_EXPANDED_EVENT"

    const-string v2, "OnBannerAdExpandedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_BANNER_AD_REVENUE_PAID"

    const-string v2, "OnBannerAdRevenuePaid"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_LOADED_EVENT"

    const-string v2, "OnInterstitialLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_LOAD_FAILED_EVENT"

    const-string v2, "OnInterstitialLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_CLICKED_EVENT"

    const-string v2, "OnInterstitialClickedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_DISPLAYED_EVENT"

    const-string v2, "OnInterstitialDisplayedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT"

    const-string v2, "OnInterstitialAdFailedToDisplayEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_HIDDEN_EVENT"

    const-string v2, "OnInterstitialHiddenEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_INTERSTITIAL_AD_REVENUE_PAID"

    const-string v2, "OnInterstitialAdRevenuePaid"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_LOADED_EVENT"

    const-string v2, "OnRewardedAdLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_LOAD_FAILED_EVENT"

    const-string v2, "OnRewardedAdLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_CLICKED_EVENT"

    const-string v2, "OnRewardedAdClickedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_DISPLAYED_EVENT"

    const-string v2, "OnRewardedAdDisplayedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT"

    const-string v2, "OnRewardedAdFailedToDisplayEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_HIDDEN_EVENT"

    const-string v2, "OnRewardedAdHiddenEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_RECEIVED_REWARD_EVENT"

    const-string v2, "OnRewardedAdReceivedRewardEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_REWARDED_AD_REVENUE_PAID"

    const-string v2, "OnRewardedAdRevenuePaid"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_LOADED_EVENT"

    const-string v2, "OnAppOpenAdLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_LOAD_FAILED_EVENT"

    const-string v2, "OnAppOpenAdLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_CLICKED_EVENT"

    const-string v2, "OnAppOpenAdClickedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_DISPLAYED_EVENT"

    const-string v2, "OnAppOpenAdDisplayedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT"

    const-string v2, "OnAppOpenAdFailedToDisplayEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_HIDDEN_EVENT"

    const-string v2, "OnAppOpenAdHiddenEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_APPOPEN_AD_REVENUE_PAID"

    const-string v2, "OnAppOpenAdRevenuePaid"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOADED_EVENT"

    const-string v2, "OnNativeUIComponentAdViewAdLoadedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOAD_FAILED_EVENT"

    const-string v2, "OnNativeUIComponentAdViewAdLoadFailedEvent"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, -0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_UNSPECIFIED"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0xcc

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_NO_FILL"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x1389

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_AD_LOAD_FAILED"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x106d

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_AD_DISPLAY_FAILED"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x3e8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_NETWORK_ERROR"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x3e9

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_NETWORK_TIMEOUT"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x3f1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_NO_NETWORK"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x17

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_FULLSCREEN_AD_ALREADY_SHOWING"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x18

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_FULLSCREEN_AD_NOT_READY"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x15e2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_DONT_KEEP_ACTIVITIES_ENABLED"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x15e3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_INVALID_AD_UNIT_ID"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, -0x19

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "MAX_ERROR_CODE_FULLSCREEN_AD_INVALID_VIEW_CONTROLLER"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public getSdk()Lcom/applovin/sdk/AppLovinSdk;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    return-object v0
.end method

.method public getSegments(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isSdkInitialized:Z

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Segments cannot be retrieved before calling \'AppLovinMAX.initialize(...).\'"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSegmentCollection()Lcom/applovin/mediation/MaxSegmentCollection;

    move-result-object v0

    invoke-interface {v0}, Lcom/applovin/mediation/MaxSegmentCollection;->getSegments()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/applovin/mediation/MaxSegment;

    invoke-virtual {v2}, Lcom/applovin/mediation/MaxSegment;->getKey()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/applovin/mediation/MaxSegment;->getValues()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_0

    :cond_2
    invoke-static {v1}, Lcom/facebook/react/bridge/Arguments;->fromBundle(Landroid/os/Bundle;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public hasSupportedCmp(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    if-nez v0, :cond_0

    const-string v0, "showCmpForExistingUser"

    invoke-static {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getCmpService()Lcom/applovin/sdk/AppLovinCmpService;

    move-result-object v0

    invoke-interface {v0}, Lcom/applovin/sdk/AppLovinCmpService;->hasSupportedCmp()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public hasUserConsent(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, Lcom/applovin/sdk/AppLovinPrivacySettings;->hasUserConsent(Landroid/content/Context;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public hideBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "hideBanner"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hideAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public hideMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "hideMRec"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->hideAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public initialize(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getInitializationMessage()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {p3, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Initializing AppLovin MAX React Native v"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "..."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Ljava/lang/String;)V

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Unable to initialize AppLovin SDK - no SDK key provided!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p2, v0}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;->builder(Ljava/lang/String;Landroid/content/Context;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "React-Native-"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->setPluginVersion(Ljava/lang/String;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    const-string p1, "max"

    invoke-interface {p2, p1}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->setMediationProvider(Ljava/lang/String;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->segmentCollectionBuilder:Lcom/applovin/mediation/MaxSegmentCollection$Builder;

    invoke-interface {p1}, Lcom/applovin/mediation/MaxSegmentCollection$Builder;->build()Lcom/applovin/mediation/MaxSegmentCollection;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->setSegmentCollection(Lcom/applovin/mediation/MaxSegmentCollection;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initializationAdUnitIdsToSet:Ljava/util/List;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-interface {p2, p1}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->setAdUnitIds(Ljava/util/List;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initializationAdUnitIdsToSet:Ljava/util/List;

    :cond_2
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->testDeviceAdvertisingIdsToSet:Ljava/util/List;

    if-eqz p1, :cond_3

    invoke-interface {p2, p1}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->setTestDeviceAdvertisingIds(Ljava/util/List;)Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->testDeviceAdvertisingIdsToSet:Ljava/util/List;

    :cond_3
    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-interface {p2}, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration$Builder;->build()Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;

    move-result-object p2

    new-instance v0, Lzg;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0, p3}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, p2, v0}, Lcom/applovin/sdk/AppLovinSdk;->initialize(Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;Lcom/applovin/sdk/AppLovinSdk$SdkInitializationListener;)V

    return-void
.end method

.method public isAppOpenAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "isAppOpenAdReady"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->isReady()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isDoNotSell(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, Lcom/applovin/sdk/AppLovinPrivacySettings;->isDoNotSell(Landroid/content/Context;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isInitialized(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isSdkInitialized:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isInterstitialReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "isInterstitialReady"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->isReady()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isMuted(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkSettings;->isMuted()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isRewardedAdReady(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "isRewardedAdReady"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxRewardedAd;->isReady()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public isTablet(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeGetCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    :goto_0
    invoke-static {v0}, Lcom/applovin/sdk/AppLovinSdkUtils;->isTablet(Landroid/content/Context;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public loadAppOpenAd(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "loadAppOpenAd"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;

    move-result-object p1

    invoke-virtual {p1}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->loadAd()V

    return-void
.end method

.method public loadInterstitial(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "loadInterstitial"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "OnInterstitialLoadFailedEvent"

    const/4 v1, 0x0

    invoke-direct {p0, v0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEventForAdLoadFailed(Ljava/lang/String;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :cond_1
    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->loadAd()V

    return-void
.end method

.method public loadRewardedAd(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "loadRewardedAd"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "OnRewardedAdLoadFailedEvent"

    const/4 v1, 0x0

    invoke-direct {p0, v0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEventForAdLoadFailed(Ljava/lang/String;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :cond_1
    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxRewardedAd;->loadAd()V

    return-void
.end method

.method public onAdClicked(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v1, v0, :cond_5

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->LEADER:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_1

    const-string v0, "OnMRecAdClickedEvent"

    goto :goto_1

    :cond_1
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_2

    const-string v0, "OnInterstitialClickedEvent"

    goto :goto_1

    :cond_2
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_3

    const-string v0, "OnRewardedAdClickedEvent"

    goto :goto_1

    :cond_3
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_4

    const-string v0, "OnAppOpenAdClickedEvent"

    goto :goto_1

    :cond_4
    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_5
    :goto_0
    const-string v0, "OnBannerAdClickedEvent"

    :goto_1
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdCollapsed(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/MaxAdFormat;->isAdViewAd()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_0
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_1

    const-string v0, "OnMRecAdCollapsedEvent"

    goto :goto_0

    :cond_1
    const-string v0, "OnBannerAdCollapsedEvent"

    :goto_0
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdDisplayFailed(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)V
    .locals 3

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v1, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    return-void

    :cond_0
    if-ne v1, v0, :cond_1

    const-string v0, "OnInterstitialAdFailedToDisplayEvent"

    goto :goto_0

    :cond_1
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_2

    const-string v0, "OnRewardedAdFailedToDisplayEvent"

    goto :goto_0

    :cond_2
    const-string v0, "OnAppOpenAdFailedToDisplayEvent"

    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdDisplayFailedInfo(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdDisplayed(Lcom/applovin/mediation/MaxAd;)V
    .locals 3

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v1, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    return-void

    :cond_0
    if-ne v1, v0, :cond_1

    const-string v0, "OnInterstitialDisplayedEvent"

    goto :goto_0

    :cond_1
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_2

    const-string v0, "OnRewardedAdDisplayedEvent"

    goto :goto_0

    :cond_2
    const-string v0, "OnAppOpenAdDisplayedEvent"

    :goto_0
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdExpanded(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/MaxAdFormat;->isAdViewAd()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_0
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_1

    const-string v0, "OnMRecAdExpandedEvent"

    goto :goto_0

    :cond_1
    const-string v0, "OnBannerAdExpandedEvent"

    :goto_0
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdHidden(Lcom/applovin/mediation/MaxAd;)V
    .locals 3

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v1, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    sget-object v2, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v2, :cond_0

    return-void

    :cond_0
    if-ne v1, v0, :cond_1

    const-string v0, "OnInterstitialHiddenEvent"

    goto :goto_0

    :cond_1
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_2

    const-string v0, "OnRewardedAdHiddenEvent"

    goto :goto_0

    :cond_2
    const-string v0, "OnAppOpenAdHiddenEvent"

    :goto_0
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onAdLoadFailed(Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V
    .locals 2

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "adUnitId cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logStackTrace(Ljava/lang/Exception;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewAdFormats:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_1

    const-string v0, "OnMRecAdLoadFailedEvent"

    goto :goto_0

    :cond_1
    const-string v0, "OnBannerAdLoadFailedEvent"

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "OnInterstitialLoadFailedEvent"

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "OnRewardedAdLoadFailedEvent"

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->appOpenAds:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "OnAppOpenAdLoadFailedEvent"

    :goto_0
    invoke-direct {p0, v0, p1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEventForAdLoadFailed(Ljava/lang/String;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "invalid adUnitId: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logStackTrace(Ljava/lang/Exception;)V

    return-void
.end method

.method public onAdLoaded(Lcom/applovin/mediation/MaxAd;)V
    .locals 4

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/mediation/MaxAdFormat;->isAdViewAd()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_0

    const-string v1, "OnMRecAdLoadedEvent"

    goto :goto_0

    :cond_0
    const-string v1, "OnBannerAdLoadedEvent"

    :goto_0
    iget-object v2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getAdUnitId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lcom/applovin/sdk/AppLovinSdkUtils;->isValidString(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->positionAdView(Lcom/applovin/mediation/MaxAd;)V

    :cond_1
    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getAdUnitId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)Lcom/applovin/mediation/ads/MaxAdView;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {v0}, Lcom/applovin/mediation/ads/MaxAdView;->stopAutoRefresh()V

    goto :goto_1

    :cond_2
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_3

    const-string v1, "OnInterstitialLoadedEvent"

    goto :goto_1

    :cond_3
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_4

    const-string v1, "OnRewardedAdLoadedEvent"

    goto :goto_1

    :cond_4
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_6

    const-string v1, "OnAppOpenAdLoadedEvent"

    :cond_5
    :goto_1
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v1, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_6
    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public onAdRevenuePaid(Lcom/applovin/mediation/MaxAd;)V
    .locals 2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v1, v0, :cond_5

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->LEADER:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_1

    const-string v0, "OnMRecAdRevenuePaid"

    goto :goto_1

    :cond_1
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_2

    const-string v0, "OnInterstitialAdRevenuePaid"

    goto :goto_1

    :cond_2
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_3

    const-string v0, "OnRewardedAdRevenuePaid"

    goto :goto_1

    :cond_3
    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->APP_OPEN:Lcom/applovin/mediation/MaxAdFormat;

    if-ne v1, v0, :cond_4

    const-string v0, "OnAppOpenAdRevenuePaid"

    goto :goto_1

    :cond_4
    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_5
    :goto_0
    const-string v0, "OnBannerAdRevenuePaid"

    :goto_1
    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public onHostDestroy()V
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViews:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/applovin/mediation/ads/MaxAdView;

    invoke-virtual {v1}, Lcom/applovin/mediation/ads/MaxAdView;->getAdUnitId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/applovin/mediation/ads/MaxAdView;->getAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v1

    invoke-direct {p0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->destroyAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/applovin/mediation/ads/MaxInterstitialAd;

    invoke-virtual {v1}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->destroy()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->interstitials:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/applovin/mediation/ads/MaxRewardedAd;

    invoke-virtual {v1}, Lcom/applovin/mediation/ads/MaxRewardedAd;->destroy()V

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->rewardedAds:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    return-void
.end method

.method public onHostPause()V
    .locals 0

    return-void
.end method

.method public onHostResume()V
    .locals 0

    return-void
.end method

.method public onUserRewarded(Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxReward;)V
    .locals 2

    invoke-interface {p1}, Lcom/applovin/mediation/MaxAd;->getFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    if-eq v0, v1, :cond_0

    invoke-direct {p0, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logInvalidAdFormat(Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :cond_0
    invoke-interface {p2}, Lcom/applovin/mediation/MaxReward;->getLabel()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2}, Lcom/applovin/mediation/MaxReward;->getAmount()I

    move-result p2

    invoke-virtual {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdInfo(Lcom/applovin/mediation/MaxAd;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "rewardLabel"

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "rewardAmount"

    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p2, "OnRewardedAdReceivedRewardEvent"

    invoke-virtual {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public preloadNativeUIComponentAdView(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 10

    const-string v0, "BANNER"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object p2

    :goto_0
    move-object v3, p2

    goto :goto_1

    :cond_0
    const-string v0, "MREC"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object p2, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    goto :goto_0

    :goto_1
    const/4 p2, 0x0

    if-eqz p6, :cond_1

    invoke-interface/range {p6 .. p6}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object v0

    move-object v7, v0

    goto :goto_2

    :cond_1
    move-object v7, p2

    :goto_2
    if-eqz p7, :cond_2

    invoke-interface/range {p7 .. p7}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object p2

    :cond_2
    move-object v8, p2

    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v0, LAg;

    move-object v1, p0

    move-object v2, p1

    move v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v9}, LAg;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lcom/facebook/react/bridge/Promise;)V

    invoke-virtual {p2, v0}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p3, "invalid ad format: "

    invoke-static {p3, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    move-object/from16 v9, p8

    invoke-interface {v9, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void
.end method

.method public sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sendReactNativeViewEvent(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 7

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;

    move-object v2, p0

    move v3, p1

    move v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;-><init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public setAmazonBannerResult(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->BANNER:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAmazonResult(Ljava/lang/Object;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public setAmazonInterstitialResult(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->INTERSTITIAL:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAmazonResult(Ljava/lang/Object;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public setAmazonMRecResult(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAmazonResult(Ljava/lang/Object;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public setAmazonRewardedResult(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->REWARDED:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAmazonResult(Ljava/lang/Object;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public setAppOpenAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setAppOpenAdExtraParameter"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;

    move-result-object p1

    invoke-virtual {p1, p2, p3}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setAppOpenAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;

    move-result-object p1

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setBannerBackgroundColor(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setBannerBackgroundColor"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewBackgroundColor(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerCustomData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setBannerCustomData"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewCustomData(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setBannerExtraParameter"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-direct {p0, p1, v0, v1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewLocalExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setBannerPlacement(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setBannerPlacement"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewPlacement(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public setBannerWidth(Ljava/lang/String;I)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setBannerWidth"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewWidth(Ljava/lang/String;ILcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public setConsentFlowDebugUserGeography(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkSettings;->getTermsAndPrivacyPolicyFlowSettings()Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;

    move-result-object v0

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAppLovinConsentFlowUserGeography(Ljava/lang/String;)Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;->setDebugUserGeography(Lcom/applovin/sdk/AppLovinSdkConfiguration$ConsentFlowUserGeography;)V

    return-void
.end method

.method public setCreativeDebuggerEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/sdk/AppLovinSdkSettings;->setCreativeDebuggerEnabled(Z)V

    return-void
.end method

.method public setDoNotSell(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1, v0}, Lcom/applovin/sdk/AppLovinPrivacySettings;->setDoNotSell(ZLandroid/content/Context;)V

    return-void
.end method

.method public setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "ERROR: Failed to set extra parameter for null or empty key: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->e(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/applovin/sdk/AppLovinSdkSettings;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setHasUserConsent(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1, v0}, Lcom/applovin/sdk/AppLovinPrivacySettings;->setHasUserConsent(ZLandroid/content/Context;)V

    return-void
.end method

.method public setInitializationAdUnitIds(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initializationAdUnitIdsToSet:Ljava/util/List;

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initializationAdUnitIdsToSet:Ljava/util/List;

    check-cast v0, Ljava/lang/String;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setInterstitialExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "setInterstitialExtraParameter"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1, p2, p3}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setInterstitialLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "setInterstitialLocalExtraParameter"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setMRecCustomData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setMRecCustomData"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewCustomData(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public setMRecExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setMRecLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-direct {p0, p1, v0, v1, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewLocalExtraParameters(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setMRecPlacement(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "setMRecPlacement"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0, p2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->setAdViewPlacement(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;)V

    return-void
.end method

.method public setMuted(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/sdk/AppLovinSdkSettings;->setMuted(Z)V

    return-void
.end method

.method public setPrivacyPolicyUrl(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkSettings;->getTermsAndPrivacyPolicyFlowSettings()Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;

    move-result-object v0

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;->setPrivacyPolicyUri(Landroid/net/Uri;)V

    return-void
.end method

.method public setRewardedAdExtraParameter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "setRewardedAdExtraParameter"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1, p2, p3}, Lcom/applovin/mediation/ads/MaxRewardedAd;->setExtraParameter(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setRewardedAdLocalExtraParameter(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "setRewardedAdLocalExtraParameter"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Lcom/applovin/mediation/ads/MaxRewardedAd;->setLocalExtraParameter(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setTermsAndPrivacyPolicyFlowEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkSettings;->getTermsAndPrivacyPolicyFlowSettings()Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;->setEnabled(Z)V

    return-void
.end method

.method public setTermsOfServiceUrl(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdkSettings;->getTermsAndPrivacyPolicyFlowSettings()Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;

    move-result-object v0

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/applovin/sdk/AppLovinTermsAndPrivacyPolicyFlowSettings;->setTermsOfServiceUri(Landroid/net/Uri;)V

    return-void
.end method

.method public setTestDeviceAdvertisingIds(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iput-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->testDeviceAdvertisingIdsToSet:Ljava/util/List;

    return-void
.end method

.method public setUserId(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/sdk/AppLovinSdkSettings;->setUserIdentifier(Ljava/lang/String;)V

    return-void
.end method

.method public setVerboseLogging(Z)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->getSettings()Lcom/applovin/sdk/AppLovinSdkSettings;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/applovin/sdk/AppLovinSdkSettings;->setVerboseLogging(Z)V

    return-void
.end method

.method public showAppOpenAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "showAppOpenAd"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveAppOpenAd(Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxAppOpenAd;

    move-result-object p1

    invoke-virtual {p1, p2, p3}, Lcom/applovin/mediation/ads/MaxAppOpenAd;->showAd(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public showBanner(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "showBanner"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public showCmpForExistingUser(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isPluginInitialized:Z

    if-nez v0, :cond_0

    const-string v0, "showCmpForExistingUser"

    invoke-static {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->maybeGetCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ERROR: Failed to execute showCmpForExistingUser() - unable to get current Activity."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v1}, Lcom/applovin/sdk/AppLovinSdk;->getCmpService()Lcom/applovin/sdk/AppLovinCmpService;

    move-result-object v1

    new-instance v2, Lb6;

    const/4 v3, 0x1

    invoke-direct {v2, v3, p1}, Lb6;-><init>(ILcom/facebook/react/bridge/Promise;)V

    invoke-interface {v1, v0, v2}, Lcom/applovin/sdk/AppLovinCmpService;->showCmpForExistingUser(Landroid/app/Activity;Lcom/applovin/sdk/AppLovinCmpService$OnCompletedListener;)V

    return-void
.end method

.method public showInterstitial(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "showInterstitial"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveInterstitial(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxInterstitialAd;

    move-result-object v0

    if-nez v0, :cond_1

    const-string p2, "OnInterstitialAdFailedToDisplayEvent"

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdUnitInfo(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_1
    invoke-virtual {v0, p2, p3}, Lcom/applovin/mediation/ads/MaxInterstitialAd;->showAd(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public showMRec(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "showMRec"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->showAdView(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public showMediationDebugger()V
    .locals 1

    iget-boolean v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->isSdkInitialized:Z

    if-nez v0, :cond_0

    const-string v0, "showMediationDebugger"

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {v0}, Lcom/applovin/sdk/AppLovinSdk;->showMediationDebugger()V

    return-void
.end method

.method public showRewardedAd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    const-string v1, "showRewardedAd"

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->retrieveRewardedAd(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/mediation/ads/MaxRewardedAd;

    move-result-object v0

    if-nez v0, :cond_1

    const-string p2, "OnRewardedAdFailedToDisplayEvent"

    invoke-direct {p0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getAdUnitInfo(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sendReactNativeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_1
    invoke-virtual {v0, p2, p3}, Lcom/applovin/mediation/ads/MaxRewardedAd;->showAd(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public startBannerAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "startBannerAutoRefresh"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->startAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public startMRecAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "startMRecAutoRefresh"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->startAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public stopBannerAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "stopBannerAutoRefresh"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->stopAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public stopMRecAutoRefresh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "stopMRecAutoRefresh"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->stopAutoRefresh(Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public trackEvent(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    invoke-virtual {p2}, Lcom/applovin/sdk/AppLovinSdk;->getEventService()Lcom/applovin/sdk/AppLovinEventService;

    move-result-object p2

    invoke-interface {p2, p1, v0}, Lcom/applovin/sdk/AppLovinEventService;->trackEvent(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public updateBannerOffsets(Ljava/lang/String;FF)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "updateBannerOffsets"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->adViewPositions:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p2, p3, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getOffsetPixels(FFLandroid/content/Context;)Landroid/graphics/Point;

    move-result-object p2

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object p3

    invoke-direct {p0, p1, v0, p2, p3}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateAdViewPosition(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public updateBannerPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "updateBannerPosition"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    invoke-direct {p0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->getDeviceSpecificBannerAdViewAdFormat()Lcom/applovin/mediation/MaxAdFormat;

    move-result-object v1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateAdViewPosition(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method

.method public updateMRecPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->sdk:Lcom/applovin/sdk/AppLovinSdk;

    if-nez v0, :cond_0

    const-string p1, "updateMRecPosition"

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->logUninitializedAccessError(Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->DEFAULT_AD_VIEW_OFFSET:Landroid/graphics/Point;

    sget-object v1, Lcom/applovin/mediation/MaxAdFormat;->MREC:Lcom/applovin/mediation/MaxAdFormat;

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->updateAdViewPosition(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void
.end method
