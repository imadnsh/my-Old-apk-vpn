.class public final Lcom/adapty/ui/AdaptyUI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration;,
        Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;,
        Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;,
        Lcom/adapty/ui/AdaptyUI$WhenMappings;,
        Lcom/adapty/ui/AdaptyUI$Action;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0004OPQRB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jk\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J1\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000c\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008 \u0010!J;\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\"2\n\u0008\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0008\u0002\u0010\'\u001a\u00020&2\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00060(H\u0007\u00a2\u0006\u0004\u0008+\u0010,J!\u00101\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-2\u0008\u0008\u0002\u00100\u001a\u00020/H\u0007\u00a2\u0006\u0004\u00081\u00102J#\u00105\u001a\u00020*2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000103H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0017\u00109\u001a\u00020*2\u0006\u00108\u001a\u000207H\u0007\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010=\u001a\u00020*2\u0006\u0010<\u001a\u00020;H\u0007\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010?\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008?\u0010\u0003J\u0017\u0010B\u001a\u00020*2\u0006\u0010A\u001a\u00020@H\u0002\u00a2\u0006\u0004\u0008B\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u0010F\u001a\u0004\u0008L\u0010M\u00a8\u0006S"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI;",
        "",
        "<init>",
        "()V",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "flowConfiguration",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "eventListener",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "insets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "customAssets",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "tagResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
        "timerResolver",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "observerModeHandler",
        "Lcom/adapty/ui/AdaptyFlowView;",
        "getFlowView",
        "(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)Lcom/adapty/ui/AdaptyFlowView;",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "viewConfig",
        "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;",
        "",
        "safeAreaPaddings",
        "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "getOnboardingView",
        "(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
        "Lcom/adapty/models/AdaptyFlow;",
        "flow",
        "",
        "locale",
        "Lcom/adapty/utils/TimeInterval;",
        "loadTimeout",
        "Lcom/adapty/utils/ResultCallback;",
        "callback",
        "LTi2;",
        "getFlowConfiguration",
        "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V",
        "Lcom/adapty/models/AdaptyOnboarding;",
        "onboarding",
        "Lcom/adapty/models/AdaptyWebPresentation;",
        "externalUrlsPresentation",
        "getOnboardingConfiguration",
        "(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;",
        "",
        "rawConfig",
        "preloadMedia",
        "(Ljava/util/Map;)V",
        "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;",
        "config",
        "configureMediaCache",
        "(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V",
        "Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;",
        "strategy",
        "clearMediaCache",
        "(Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;)V",
        "initAllDeps",
        "Landroid/content/Context;",
        "appContext",
        "contributeDepsOnAdaptyReady",
        "(Landroid/content/Context;)V",
        "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;",
        "viewConfigMapper$delegate",
        "Lkotlin/Lazy;",
        "getViewConfigMapper",
        "()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;",
        "viewConfigMapper",
        "Lcom/adapty/ui/internal/cache/MediaFetchService;",
        "mediaFetchService$delegate",
        "getMediaFetchService",
        "()Lcom/adapty/ui/internal/cache/MediaFetchService;",
        "mediaFetchService",
        "Action",
        "ClearCacheStrategy",
        "FlowConfiguration",
        "MediaCacheConfiguration",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/adapty/ui/AdaptyUI;

.field private static final mediaFetchService$delegate:Lkotlin/Lazy;

.field private static final viewConfigMapper$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/ui/AdaptyUI;

    invoke-direct {v0}, Lcom/adapty/ui/AdaptyUI;-><init>()V

    sput-object v0, Lcom/adapty/ui/AdaptyUI;->INSTANCE:Lcom/adapty/ui/AdaptyUI;

    invoke-direct {v0}, Lcom/adapty/ui/AdaptyUI;->initAllDeps()V

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v2}, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;-><init>(Ljava/lang/String;Lte0;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, Lcom/adapty/ui/AdaptyUI;->viewConfigMapper$delegate:Lkotlin/Lazy;

    new-instance v1, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$2;

    invoke-direct {v1, v2, v2}, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$2;-><init>(Ljava/lang/String;Lte0;)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/AdaptyUI;->mediaFetchService$delegate:Lkotlin/Lazy;

    const/16 v0, 0x8

    sput v0, Lcom/adapty/ui/AdaptyUI;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$contributeDepsOnAdaptyReady(Lcom/adapty/ui/AdaptyUI;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/AdaptyUI;->contributeDepsOnAdaptyReady(Landroid/content/Context;)V

    return-void
.end method

.method public static final synthetic access$getViewConfigMapper(Lcom/adapty/ui/AdaptyUI;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyUI;->getViewConfigMapper()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object p0

    return-object p0
.end method

.method public static final clearMediaCache(Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;)V
    .locals 4

    const-string v0, "strategy"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/AdaptyUI$clearMediaCache$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/AdaptyUI$clearMediaCache$1;-><init>(Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v2, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1, v0, v2, v0}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/cache/CacheCleanupService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    move-object v0, v1

    :goto_1
    check-cast v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    if-nez v0, :cond_1

    sget-object p0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v0, Lcom/adapty/ui/AdaptyUI$clearMediaCache$cacheCleanupService$2$1;->INSTANCE:Lcom/adapty/ui/AdaptyUI$clearMediaCache$cacheCleanupService$2$1;

    invoke-static {p0, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_1
    sget-object v1, Lcom/adapty/ui/AdaptyUI$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v1, p0

    const/4 v1, 0x1

    if-eq p0, v1, :cond_3

    const/4 v1, 0x2

    if-eq p0, v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->clearExpired()V

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->clearAll()V

    :goto_2
    return-void
.end method

.method public static final configureMediaCache(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V
    .locals 4

    const-string v0, "config"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/AdaptyUI$configureMediaCache$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/AdaptyUI$configureMediaCache$1;-><init>(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v2, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v1, v0, v2, v0}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    move-object v0, v1

    :goto_1
    check-cast v0, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

    if-nez v0, :cond_1

    sget-object p0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v0, Lcom/adapty/ui/AdaptyUI$configureMediaCache$cacheConfigManager$2$1;->INSTANCE:Lcom/adapty/ui/AdaptyUI$configureMediaCache$cacheConfigManager$2$1;

    invoke-static {p0, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_1
    invoke-virtual {v0, p0}, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;->setCurrentCacheConfig(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V

    return-void
.end method

.method private final contributeDepsOnAdaptyReady(Landroid/content/Context;)V
    .locals 11

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v1, LIF1;->a:LJF1;

    const-class v2, LTi0;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const-string v3, "base"

    const/4 v4, 0x0

    invoke-virtual {v0, v3, v2, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LTi0;

    new-instance v3, Lcom/adapty/ui/internal/script/JSStateMachine;

    new-instance v5, Lcom/adapty/ui/internal/script/JSActionBridge;

    invoke-direct {v5, v2}, Lcom/adapty/ui/internal/script/JSActionBridge;-><init>(LTi0;)V

    invoke-direct {v3, p1, v5, v2}, Lcom/adapty/ui/internal/script/JSStateMachine;-><init>(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V

    const-class v5, Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v1, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$1;

    invoke-direct {v6, p1}, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$1;-><init>(Landroid/content/Context;)V

    const/4 v7, 0x2

    invoke-static {v0, v6, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    invoke-virtual {v1, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$2;->INSTANCE:Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$2;

    invoke-static {v0, v6, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/ui/internal/cache/MediaFetchService;

    invoke-virtual {v1, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    sget-object v6, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;->INSTANCE:Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$3;

    invoke-static {v0, v6, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v6

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v5, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-virtual {v1, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    new-instance v6, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;

    invoke-direct {v6, v3, v2}, Lcom/adapty/ui/AdaptyUI$contributeDepsOnAdaptyReady$4;-><init>(Lcom/adapty/ui/internal/script/JSStateMachine;LTi0;)V

    invoke-static {v0, v6, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v8, v9, v10, v3}, [Lkotlin/Pair;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-virtual {v0, v2}, Lcom/adapty/internal/di/Dependencies;->contribute(Ljava/lang/Iterable;)V

    const-class v2, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {v0, v4, v1, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    invoke-virtual {v1, p1}, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;->provideDeps(Landroid/content/Context;)Ljava/lang/Iterable;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {v0, p1}, Lcom/adapty/internal/di/Dependencies;->contribute(Ljava/lang/Iterable;)V

    :cond_0
    return-void
.end method

.method public static final getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Lcom/adapty/utils/ResultCallback<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "flow"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    move-object v4, p1

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration$default(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;ILjava/lang/Object;)V

    return-void
.end method

.method public static final getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/ResultCallback;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "Lcom/adapty/utils/ResultCallback<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            ">;)V"
        }
    .end annotation

    .line 2
    const-string v0, "flow"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration$default(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;ILjava/lang/Object;)V

    return-void
.end method

.method public static final getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "Lcom/adapty/utils/TimeInterval;",
            "Lcom/adapty/utils/ResultCallback<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            ">;)V"
        }
    .end annotation

    const-string v0, "flow"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadTimeout"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v1, Lcom/adapty/Adapty;->INSTANCE:Lcom/adapty/Adapty;

    new-instance v5, Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;

    invoke-direct {v5, p0}, Lcom/adapty/ui/AdaptyUI$getFlowConfiguration$1;-><init>(Lcom/adapty/models/AdaptyFlow;)V

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v6, p3

    invoke-virtual/range {v1 .. v6}, Lcom/adapty/Adapty;->getFlowViewConfiguration$adapty_release(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method public static synthetic getFlowConfiguration$default(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getDEFAULT_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object p2

    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyUI;->getFlowConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    .line 1
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v10, 0x1f0

    const/4 v11, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/AdaptyUI;->getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    .line 2
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v10, 0x1e0

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/AdaptyUI;->getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    .line 3
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v10, 0x1c0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/AdaptyUI;->getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    .line 4
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v10, 0x180

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/AdaptyUI;->getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    .line 5
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerResolver"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v10, 0x100

    const/4 v11, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/AdaptyUI;->getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method public static final getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            ")",
            "Lcom/adapty/ui/AdaptyFlowView;"
        }
    .end annotation

    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tagResolver"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerResolver"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Lcom/adapty/ui/AdaptyFlowView;

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/AdaptyFlowView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p0, v1

    .line 7
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    invoke-virtual/range {p0 .. p8}, Lcom/adapty/ui/AdaptyFlowView;->showFlow(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    return-object p0
.end method

.method public static synthetic getFlowView$default(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;ILjava/lang/Object;)Lcom/adapty/ui/AdaptyFlowView;
    .locals 9

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    sget-object p4, Lcom/adapty/ui/AdaptyFlowInsets;->Unspecified:Lcom/adapty/ui/AdaptyFlowInsets;

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, v0, 0x20

    if-eqz p4, :cond_1

    sget-object p4, Lcom/adapty/ui/AdaptyCustomAssets;->Empty:Lcom/adapty/ui/AdaptyCustomAssets;

    move-object v5, p4

    goto :goto_0

    :cond_1
    move-object v5, p5

    :goto_0
    and-int/lit8 p4, v0, 0x40

    if-eqz p4, :cond_2

    sget-object p4, Lcom/adapty/ui/listeners/AdaptyUiTagResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-object v6, p4

    goto :goto_1

    :cond_2
    move-object v6, p6

    :goto_1
    and-int/lit16 p4, v0, 0x80

    if-eqz p4, :cond_3

    sget-object p4, Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-object v7, p4

    goto :goto_2

    :cond_3
    move-object/from16 v7, p7

    :goto_2
    and-int/lit16 p4, v0, 0x100

    if-eqz p4, :cond_4

    const/4 p4, 0x0

    move-object v8, p4

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    goto :goto_4

    :cond_4
    move-object/from16 v8, p8

    goto :goto_3

    :goto_4
    invoke-static/range {v0 .. v8}, Lcom/adapty/ui/AdaptyUI;->getFlowView(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)Lcom/adapty/ui/AdaptyFlowView;

    move-result-object p0

    return-object p0
.end method

.method private final getMediaFetchService()Lcom/adapty/ui/internal/cache/MediaFetchService;
    .locals 1

    sget-object v0, Lcom/adapty/ui/AdaptyUI;->mediaFetchService$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/cache/MediaFetchService;

    return-object v0
.end method

.method public static final getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;
    .locals 2
    .annotation runtime LlR;
    .end annotation

    .line 1
    const-string v0, "onboarding"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-static {p0, v0, v1, v0}, Lcom/adapty/ui/AdaptyUI;->getOnboardingConfiguration$default(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;ILjava/lang/Object;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object p0

    return-object p0
.end method

.method public static final getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const-string v0, "onboarding"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "externalUrlsPresentation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;-><init>(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)V

    return-object v0
.end method

.method public static synthetic getOnboardingConfiguration$default(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;ILjava/lang/Object;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;
    .locals 0

    and-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_0

    sget-object p1, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_0
    invoke-static {p0, p1}, Lcom/adapty/ui/AdaptyUI;->getOnboardingConfiguration(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object p0

    return-object p0
.end method

.method public static final getOnboardingView(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 7
    .annotation runtime LlR;
    .end annotation

    .line 1
    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/AdaptyUI;->getOnboardingView$default(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;ZILjava/lang/Object;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object p0

    return-object p0
.end method

.method public static final getOnboardingView(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 7
    .annotation runtime LlR;
    .end annotation

    const-string v0, "activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p0

    invoke-virtual {v1, p0}, Landroid/view/View;->setId(I)V

    .line 4
    new-instance p0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p0, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v1, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 5
    invoke-virtual {v1, p1, p2, p3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->show(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)V

    return-object v1
.end method

.method public static synthetic getOnboardingView$default(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;ZILjava/lang/Object;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;
    .locals 0

    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_0

    const/4 p3, 0x1

    :cond_0
    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyUI;->getOnboardingView(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    move-result-object p0

    return-object p0
.end method

.method private final getViewConfigMapper()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
    .locals 1

    sget-object v0, Lcom/adapty/ui/AdaptyUI;->viewConfigMapper$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    return-object v0
.end method

.method private final initAllDeps()V
    .locals 9

    new-instance v0, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    invoke-direct {v0}, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;-><init>()V

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    new-instance v4, Lcom/adapty/ui/AdaptyUI$initAllDeps$1;

    invoke-direct {v4, v0}, Lcom/adapty/ui/AdaptyUI$initAllDeps$1;-><init>(Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;)V

    const/4 v5, 0x0

    const/4 v6, 0x2

    invoke-static {v1, v4, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v3, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    sget-object v4, Lcom/adapty/ui/AdaptyUI$initAllDeps$2;->INSTANCE:Lcom/adapty/ui/AdaptyUI$initAllDeps$2;

    invoke-static {v1, v4, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v3, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    new-instance v4, Lcom/adapty/ui/AdaptyUI$initAllDeps$3;

    invoke-direct {v4, v0}, Lcom/adapty/ui/AdaptyUI$initAllDeps$3;-><init>(Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;)V

    invoke-static {v1, v4, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-class v0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

    invoke-virtual {v2, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    sget-object v3, Lcom/adapty/ui/AdaptyUI$initAllDeps$4;->INSTANCE:Lcom/adapty/ui/AdaptyUI$initAllDeps$4;

    invoke-static {v1, v3, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->singleVariantDiObject$default(Lcom/adapty/internal/di/Dependencies;Lte0;Lcom/adapty/internal/di/DIObject$InitType;ILjava/lang/Object;)Ljava/util/Map;

    move-result-object v3

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v8, v4, v6}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-virtual {v1, v0}, Lcom/adapty/internal/di/Dependencies;->contribute(Ljava/lang/Iterable;)V

    :try_start_0
    const-class v0, Landroid/content/Context;

    invoke-virtual {v2, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-virtual {v1, v5, v0, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    move-object v5, v0

    :goto_1
    check-cast v5, Landroid/content/Context;

    if-nez v5, :cond_1

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    sget-object v1, Lcom/adapty/ui/AdaptyUI$initAllDeps$5;->INSTANCE:Lcom/adapty/ui/AdaptyUI$initAllDeps$5;

    invoke-virtual {v0, v1}, Lcom/adapty/internal/di/Dependencies;->setOnInitialDepsCreated(Lte0;)V

    goto :goto_2

    :cond_1
    invoke-direct {p0, v5}, Lcom/adapty/ui/AdaptyUI;->contributeDepsOnAdaptyReady(Landroid/content/Context;)V

    :goto_2
    return-void
.end method

.method private final preloadMedia(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0}, Lcom/adapty/ui/AdaptyUI;->getViewConfigMapper()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->mapToMediaUrls(Ljava/util/Map;)Lkotlin/Pair;

    move-result-object p1

    iget-object v0, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/Set;

    invoke-direct {p0}, Lcom/adapty/ui/AdaptyUI;->getMediaFetchService()Lcom/adapty/ui/internal/cache/MediaFetchService;

    move-result-object v1

    check-cast p1, Ljava/util/Collection;

    invoke-virtual {v1, v0, p1}, Lcom/adapty/ui/internal/cache/MediaFetchService;->preloadMedia(Ljava/lang/String;Ljava/util/Collection;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    return-void
.end method
