.class public final Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017JA\u0010\u001d\u001a\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001c0\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001c0\u00140\u001b2\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00110 2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u0014H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008!\u0010\"J)\u0010$\u001a\u00020\u00112\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008$\u0010\u001eJ\u0015\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u001c\u00a2\u0006\u0004\u0008&\u0010\'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010*R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010,R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010-R\u0014\u0010\u000e\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010-R\u001a\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\u001c0.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u00061"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;",
        "",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "httpClient",
        "Lcom/adapty/internal/data/cloud/MainRequestFactory;",
        "mainRequestFactory",
        "Lcom/adapty/internal/data/cloud/NetConfigManager;",
        "netConfigManager",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "lifecycleManager",
        "LaQ1;",
        "dataLocalSemaphore",
        "dataRemoteSemaphore",
        "<init>",
        "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/NetConfigManager;Lcom/adapty/internal/utils/LifecycleManager;LaQ1;LaQ1;)V",
        "LTi2;",
        "startProcessingEvents",
        "()V",
        "",
        "",
        "fetchEventsExcludedFromSending",
        "()Ljava/util/List;",
        "excludedEvents",
        "",
        "isSystemLog",
        "Lkotlin/Pair;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "prepareData",
        "(Ljava/util/List;ZLyF;)Ljava/lang/Object;",
        "filteredEvents",
        "Ly90;",
        "sendData",
        "(Ljava/util/List;LyF;)Ljava/lang/Object;",
        "processedEvents",
        "removeProcessedEventsOnSuccess",
        "event",
        "addToQueue",
        "(Lcom/adapty/internal/data/models/AnalyticsEvent;)V",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "Lcom/adapty/internal/data/cloud/MainRequestFactory;",
        "Lcom/adapty/internal/data/cloud/NetConfigManager;",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "LaQ1;",
        "LS31;",
        "eventFlow",
        "LS31;",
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
.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final dataLocalSemaphore:LaQ1;

.field private final dataRemoteSemaphore:LaQ1;

.field private final eventFlow:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

.field private final lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

.field private final mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

.field private final netConfigManager:Lcom/adapty/internal/data/cloud/NetConfigManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/NetConfigManager;Lcom/adapty/internal/utils/LifecycleManager;LaQ1;LaQ1;)V
    .locals 1

    const-string v0, "cacheRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "httpClient"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mainRequestFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "netConfigManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataLocalSemaphore"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataRemoteSemaphore"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    iput-object p4, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->netConfigManager:Lcom/adapty/internal/data/cloud/NetConfigManager;

    iput-object p5, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    iput-object p6, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->dataLocalSemaphore:LaQ1;

    iput-object p7, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->dataRemoteSemaphore:LaQ1;

    const/4 p1, 0x0

    const/4 p2, 0x7

    const/4 p3, 0x0

    invoke-static {p3, p3, p1, p2}, LU51;->d(IILcr;I)LpT1;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->eventFlow:LS31;

    invoke-direct {p0}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->startProcessingEvents()V

    return-void
.end method

.method public static final synthetic access$fetchEventsExcludedFromSending(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)Ljava/util/List;
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->fetchEventsExcludedFromSending()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getDataRemoteSemaphore$p(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->dataRemoteSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$getEventFlow$p(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)LS31;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->eventFlow:LS31;

    return-object p0
.end method

.method public static final synthetic access$getHttpClient$p(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)Lcom/adapty/internal/data/cloud/HttpClient;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    return-object p0
.end method

.method public static final synthetic access$getLifecycleManager$p(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)Lcom/adapty/internal/utils/LifecycleManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    return-object p0
.end method

.method public static final synthetic access$getMainRequestFactory$p(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)Lcom/adapty/internal/data/cloud/MainRequestFactory;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    return-object p0
.end method

.method public static final synthetic access$prepareData(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;Ljava/util/List;ZLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->prepareData(Ljava/util/List;ZLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$removeProcessedEventsOnSuccess(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;Ljava/util/List;ZLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->removeProcessedEventsOnSuccess(Ljava/util/List;ZLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$sendData(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->sendData(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final fetchEventsExcludedFromSending()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->netConfigManager:Lcom/adapty/internal/data/cloud/NetConfigManager;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/NetConfigManager;->getConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/NetConfig;->getEventsExcludedFromSending()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private final prepareData(Ljava/util/List;ZLyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;

    iget v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->Z$0:Z

    iget-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$2:Ljava/lang/Object;

    check-cast p1, LaQ1;

    iget-object v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->dataLocalSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$1:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->L$2:Ljava/lang/Object;

    iput-boolean p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->Z$0:Z

    iput v3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$1;->label:I

    move-object v2, p3

    check-cast v2, LdQ1;

    invoke-virtual {v2, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    move-object v1, p1

    move-object p1, p3

    :goto_1
    :try_start_0
    iget-object p3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p3, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getAnalyticsData(Z)Lcom/adapty/internal/data/models/AnalyticsData;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/AnalyticsData;->getEvents()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    new-instance p3, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$lambda$1$$inlined$sortedByDescending$1;

    invoke-direct {p3}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$prepareData$lambda$1$$inlined$sortedByDescending$1;-><init>()V

    invoke-static {p3, p2}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    const/4 v0, 0x0

    :goto_2
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/data/models/AnalyticsEvent;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/16 v4, 0x1f4

    if-lt v3, v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, Lcom/adapty/internal/data/models/AnalyticsEvent;->getEventName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_6
    :goto_3
    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2, v0}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p2

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :catchall_0
    move-exception p2

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V

    throw p2
.end method

.method private final removeProcessedEventsOnSuccess(Ljava/util/List;ZLyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/AnalyticsEvent;",
            ">;Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;

    iget v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->Z$0:Z

    iget-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$2:Ljava/lang/Object;

    check-cast p1, LaQ1;

    iget-object v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p1

    move-object p1, v1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->dataLocalSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$1:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->L$2:Ljava/lang/Object;

    iput-boolean p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->Z$0:Z

    iput v3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1;->label:I

    move-object v2, p3

    check-cast v2, LdQ1;

    invoke-virtual {v2, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    :try_start_0
    iget-object v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getAnalyticsData(Z)Lcom/adapty/internal/data/models/AnalyticsData;

    move-result-object v1

    iget-object v0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    new-instance v2, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/AnalyticsData;->getEvents()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    check-cast p1, Ljava/lang/Iterable;

    const-string v4, "<this>"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "other"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v3

    instance-of v4, p1, Ljava/util/Collection;

    if-eqz v4, :cond_4

    :goto_2
    check-cast p1, Ljava/util/Collection;

    goto :goto_3

    :cond_4
    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    goto :goto_2

    :goto_3
    invoke-interface {v3, p1}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    new-instance p1, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$lambda$4$lambda$3$$inlined$sortedBy$1;

    invoke-direct {p1}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$lambda$4$lambda$3$$inlined$sortedBy$1;-><init>()V

    invoke-static {p1, v3}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    const/16 v3, 0x1f4

    invoke-static {v3, p1}, Ltz;->q1(ILjava/util/List;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    invoke-static {p1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/AnalyticsData;->getPrevOrdinal()J

    move-result-wide v3

    invoke-direct {v2, p1, v3, v4}, Lcom/adapty/internal/data/models/AnalyticsData;-><init>(Ljava/util/List;J)V

    invoke-virtual {v0, v2, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveAnalyticsData(Lcom/adapty/internal/data/models/AnalyticsData;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast p3, LdQ1;

    invoke-virtual {p3}, LdQ1;->c()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    check-cast p3, LdQ1;

    invoke-virtual {p3}, LdQ1;->c()V

    throw p1
.end method

.method private final sendData(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/AnalyticsEvent;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p2, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$sendData$2;

    const/4 v0, 0x0

    invoke-direct {p2, p1, p0, v0}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$sendData$2;-><init>(Ljava/util/List;Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, p2}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method private final startProcessingEvents()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$startProcessingEvents$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$startProcessingEvents$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method


# virtual methods
.method public final addToQueue(Lcom/adapty/internal/data/models/AnalyticsEvent;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$addToQueue$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher$addToQueue$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method
