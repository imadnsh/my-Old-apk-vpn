.class public final Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/utils/LifecycleManager$StateCallback;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ;\u0010\"\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001e2\u0010\u0010!\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030 0\u001eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\u0010\u00a2\u0006\u0004\u0008$\u0010\u0012J\u000f\u0010%\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008%\u0010\u0012J\u000f\u0010&\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008&\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010(R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010*R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010+R\u0014\u0010,\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0014\u0010.\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008.\u0010-R\u0014\u0010/\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008/\u0010-R\u0014\u00100\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u00080\u0010-R\u0014\u00101\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u00081\u0010-R\u0014\u00102\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u00082\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u001c\u0010;\u001a\n :*\u0004\u0018\u000109098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006="
    }
    d2 = {
        "Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;",
        "Lcom/adapty/internal/utils/LifecycleManager$StateCallback;",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "lifecycleManager",
        "Lcom/adapty/internal/domain/ProfileInteractor;",
        "profileInteractor",
        "Lcom/adapty/internal/domain/UserAcquisitionInteractor;",
        "userAcquisitionInteractor",
        "Lcom/adapty/internal/domain/PurchasesInteractor;",
        "purchasesInteractor",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "analyticsTracker",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "LTi2;",
        "updateWebPaywallProfileRefreshStartTimeIfNeeded",
        "()V",
        "cancelScheduledRequests",
        "handleAppOpenedEvent",
        "handleRequestCrossPlacementInfo",
        "handleSyncUnsyncedValidateData",
        "handleRegisterInstall",
        "",
        "initialDelayMillis",
        "scheduleGetProfileRequest",
        "(J)V",
        "getProfileRefreshDelay",
        "()J",
        "Lkotlin/Function0;",
        "delayMillisProvider",
        "Ly90;",
        "call",
        "runPeriodically",
        "(JLte0;Lte0;LyF;)Ljava/lang/Object;",
        "restart",
        "onGoForeground",
        "onGoBackground",
        "Lcom/adapty/internal/domain/ProfileInteractor;",
        "Lcom/adapty/internal/domain/UserAcquisitionInteractor;",
        "Lcom/adapty/internal/domain/PurchasesInteractor;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "PERIODIC_REQUEST_INTERVAL",
        "J",
        "APP_OPENED_EVENT_MIN_INTERVAL",
        "CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL",
        "WEB_PAYWALL_OPENED_MAX_DURATION",
        "WEB_PAYWALL_FREQUENT_REFRESH_DURATION",
        "WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL",
        "LZA0;",
        "scheduleGetProfileJob",
        "LZA0;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "areRequestsAllowed",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "appOpenedHandlingExecutor",
        "Ljava/util/concurrent/ExecutorService;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final APP_OPENED_EVENT_MIN_INTERVAL:J

.field private final CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL:J

.field private final PERIODIC_REQUEST_INTERVAL:J

.field private final WEB_PAYWALL_FREQUENT_REFRESH_DURATION:J

.field private final WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL:J

.field private final WEB_PAYWALL_OPENED_MAX_DURATION:J

.field private final analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

.field private final appOpenedHandlingExecutor:Ljava/util/concurrent/ExecutorService;

.field private final areRequestsAllowed:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

.field private final purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

.field private scheduleGetProfileJob:LZA0;

.field private final userAcquisitionInteractor:Lcom/adapty/internal/domain/UserAcquisitionInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "lifecycleManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileInteractor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userAcquisitionInteractor"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchasesInteractor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsTracker"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

    iput-object p3, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->userAcquisitionInteractor:Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    iput-object p4, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

    iput-object p5, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    iput-object p6, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    const-wide/32 p2, 0xea60

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->PERIODIC_REQUEST_INTERVAL:J

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->APP_OPENED_EVENT_MIN_INTERVAL:J

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL:J

    const-wide/32 p2, 0x124f80

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_OPENED_MAX_DURATION:J

    const-wide/32 p2, 0x493e0

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_FREQUENT_REFRESH_DURATION:J

    const-wide/16 p2, 0xbb8

    iput-wide p2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL:J

    iput-object p0, p1, Lcom/adapty/internal/utils/LifecycleManager;->stateCallback:Lcom/adapty/internal/utils/LifecycleManager$StateCallback;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->areRequestsAllowed:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->appOpenedHandlingExecutor:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;J)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleAppOpenedEvent$lambda$1$lambda$0(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;J)V

    return-void
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getProfileInteractor$p(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;)Lcom/adapty/internal/domain/ProfileInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

    return-object p0
.end method

.method public static final synthetic access$getProfileRefreshDelay(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;)J
    .locals 2

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->getProfileRefreshDelay()J

    move-result-wide v0

    return-wide v0
.end method

.method public static final synthetic access$getPurchasesInteractor$p(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;)Lcom/adapty/internal/domain/PurchasesInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

    return-object p0
.end method

.method public static final synthetic access$getUserAcquisitionInteractor$p(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;)Lcom/adapty/internal/domain/UserAcquisitionInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->userAcquisitionInteractor:Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    return-object p0
.end method

.method public static final synthetic access$runPeriodically(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLte0;Lte0;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->runPeriodically(JLte0;Lte0;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleAppOpenedEvent$lambda$1(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method private final cancelScheduledRequests()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileJob:LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LZA0;->isActive()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileJob:LZA0;

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileJob:LZA0;

    return-void
.end method

.method private final getProfileRefreshDelay()J
    .locals 8

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastWebPaywallOpenedTime()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-lez v4, :cond_0

    sub-long v4, v0, v2

    iget-wide v6, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_OPENED_MAX_DURATION:J

    cmp-long v4, v4, v6

    if-gez v4, :cond_0

    iget-object v4, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v4}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastWebPaywallProfileRefreshStartTime()J

    move-result-wide v4

    cmp-long v2, v4, v2

    if-lez v2, :cond_0

    sub-long/2addr v0, v4

    iget-wide v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_FREQUENT_REFRESH_DURATION:J

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    iget-wide v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL:J

    return-wide v0

    :cond_0
    iget-wide v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->PERIODIC_REQUEST_INTERVAL:J

    return-wide v0
.end method

.method private final handleAppOpenedEvent()V
    .locals 10

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->APP_OPENED_EVENT_MIN_INTERVAL:J

    iget-object v4, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v4}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastAppOpenedTime()J

    move-result-wide v4

    sub-long v4, v0, v4

    const-wide/16 v6, 0x0

    cmp-long v6, v6, v4

    if-gtz v6, :cond_0

    cmp-long v2, v4, v2

    if-gtz v2, :cond_0

    return-void

    :cond_0
    iget-object v3, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    new-instance v7, LIN0;

    invoke-direct {v7, p0, v0, v1}, LIN0;-><init>(Ljava/lang/Object;J)V

    const/4 v8, 0x6

    const/4 v9, 0x0

    const-string v4, "app_opened"

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v9}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;ILjava/lang/Object;)V

    return-void
.end method

.method private static final handleAppOpenedEvent$lambda$1(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLcom/adapty/errors/AdaptyError;)V
    .locals 2

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_0

    iget-object p3, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->appOpenedHandlingExecutor:Ljava/util/concurrent/ExecutorService;

    new-instance v0, LTj;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, LTj;-><init>(Ljava/lang/Object;JI)V

    invoke-interface {p3, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method private static final handleAppOpenedEvent$lambda$1$lambda$0(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;J)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastAppOpenedTime(J)V

    return-void
.end method

.method private final handleRegisterInstall()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleRegisterInstall$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleRegisterInstall$1;-><init>(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method private final handleRequestCrossPlacementInfo()V
    .locals 8

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL:J

    iget-object v4, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v4}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastRequestedCrossPlacementInfoTime()J

    move-result-wide v4

    sub-long v4, v0, v4

    const-wide/16 v6, 0x0

    cmp-long v6, v6, v4

    if-gtz v6, :cond_0

    cmp-long v2, v4, v2

    if-gtz v2, :cond_0

    return-void

    :cond_0
    new-instance v2, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v0, v1, v3}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1;-><init>(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLyF;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method private final handleSyncUnsyncedValidateData()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1;-><init>(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method private final runPeriodically(JLte0;Lte0;LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lte0;",
            "Lte0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p5, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;

    iget v1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;

    invoke-direct {v0, p0, p5}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;-><init>(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;LyF;)V

    :goto_0
    iget-object p5, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_5

    if-eq v2, v5, :cond_4

    if-eq v2, v4, :cond_3

    if-ne v2, v3, :cond_2

    iget-object p1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lte0;

    iget-object p2, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lte0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    :cond_1
    move-object p4, p1

    move-object p3, p2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    iget-object p1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lte0;

    iget-object p2, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lte0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object p1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    move-object p4, p1

    check-cast p4, Lte0;

    iget-object p1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    move-object p3, p1

    check-cast p3, Lte0;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    const-wide/16 v6, 0x0

    cmp-long p5, p1, v6

    if-lez p5, :cond_6

    iput-object p3, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    iput-object p4, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    invoke-static {p1, p2, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_1
    invoke-interface {p4}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ly90;

    new-instance p2, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$2;

    const/4 p5, 0x0

    invoke-direct {p2, p5}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$2;-><init>(LyF;)V

    new-instance p5, LJ90;

    invoke-direct {p5, p1, p2}, LJ90;-><init>(Ly90;LHe0;)V

    iput-object p3, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    iput-object p4, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    invoke-static {p5, v0}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_3

    :cond_7
    move-object p2, p3

    move-object p1, p4

    :goto_2
    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    move-result-wide p3

    iput-object p2, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$runPeriodically$1;->label:I

    invoke-static {p3, p4, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_1

    :goto_3
    return-object v1
.end method

.method private final scheduleGetProfileRequest(J)V
    .locals 2

    new-instance v0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$scheduleGetProfileRequest$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner$scheduleGetProfileRequest$1;-><init>(Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;JLyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileJob:LZA0;

    return-void
.end method

.method private final updateWebPaywallProfileRefreshStartTimeIfNeeded()V
    .locals 10

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastWebPaywallOpenedTime()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-lez v6, :cond_1

    sub-long v6, v0, v2

    iget-wide v8, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->WEB_PAYWALL_OPENED_MAX_DURATION:J

    cmp-long v6, v6, v8

    if-gez v6, :cond_1

    iget-object v6, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v6}, Lcom/adapty/internal/data/cache/CacheRepository;->getLastWebPaywallProfileRefreshStartTime()J

    move-result-wide v6

    cmp-long v4, v6, v4

    if-eqz v4, :cond_0

    cmp-long v2, v6, v2

    if-gez v2, :cond_1

    :cond_0
    iget-object v2, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastWebPaywallProfileRefreshStartTime(J)V

    :cond_1
    return-void
.end method


# virtual methods
.method public onGoBackground()V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cancelScheduledRequests()V

    return-void
.end method

.method public onGoForeground()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->areRequestsAllowed:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleAppOpenedEvent()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleRequestCrossPlacementInfo()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleRegisterInstall()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleSyncUnsyncedValidateData()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->updateWebPaywallProfileRefreshStartTimeIfNeeded()V

    const-wide/16 v0, 0x0

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileRequest(J)V

    :cond_0
    return-void
.end method

.method public final restart()V
    .locals 2

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->cancelScheduledRequests()V

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->areRequestsAllowed:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v0, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->e:LFN0;

    invoke-virtual {v0, v1}, LFN0;->a(LFN0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleAppOpenedEvent()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleRequestCrossPlacementInfo()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleRegisterInstall()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->handleSyncUnsyncedValidateData()V

    iget-wide v0, p0, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->PERIODIC_REQUEST_INTERVAL:J

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;->scheduleGetProfileRequest(J)V

    :cond_0
    return-void
.end method
