.class public final Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/cloud/AnalyticsTracker;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000c2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J>\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\"\u0010\u001c\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001aH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ^\u0010!\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000c2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\"\u0010\u001c\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001a2\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010%R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010&R\u0014\u0010\'\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006)"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "LTi0;",
        "gson",
        "LaQ1;",
        "dataLocalSemaphore",
        "Lcom/adapty/internal/utils/MetaInfoRetriever;",
        "metaInfoRetriever",
        "<init>",
        "(Lcom/adapty/internal/data/cache/CacheRepository;LTi0;LaQ1;Lcom/adapty/internal/utils/MetaInfoRetriever;)V",
        "",
        "eventName",
        "",
        "",
        "subMap",
        "Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "createEvent",
        "(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;",
        "event",
        "LTi2;",
        "retainEvent",
        "(Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
        "customData",
        "Lkotlin/Function2;",
        "LyF;",
        "onEventRegistered",
        "trackSystemEvent",
        "(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V",
        "Lcom/adapty/utils/ErrorCallback;",
        "completion",
        "trackEvent",
        "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "LTi0;",
        "LaQ1;",
        "Lcom/adapty/internal/utils/MetaInfoRetriever;",
        "sessionId",
        "Ljava/lang/String;",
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

.field private final gson:LTi0;

.field private final metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

.field private final sessionId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cache/CacheRepository;LTi0;LaQ1;Lcom/adapty/internal/utils/MetaInfoRetriever;)V
    .locals 1

    const-string v0, "cacheRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gson"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataLocalSemaphore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metaInfoRetriever"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->gson:LTi0;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->dataLocalSemaphore:LaQ1;

    iput-object p4, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->sessionId:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$createEvent(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->createEvent(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$retainEvent(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->retainEvent(Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final createEvent(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/adapty/internal/data/models/AnalyticsEvent;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    invoke-static {v0, v3, v4, v1, v2}, Lcom/adapty/internal/utils/MetaInfoRetriever;->formatDateTimeGMT$default(Lcom/adapty/internal/utils/MetaInfoRetriever;JILjava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object v6

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->sessionId:Ljava/lang/String;

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getInstallationMetaId()Ljava/lang/String;

    move-result-object v10

    if-nez p2, :cond_0

    sget-object v0, Lt00;->a:Lt00;

    goto :goto_0

    :cond_0
    move-object/from16 v0, p2

    :goto_0
    new-instance v13, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    invoke-direct {v13, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;

    if-eqz v3, :cond_3

    :try_start_0
    iget-object v3, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->gson:LTi0;

    invoke-virtual {v3, v0}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-nez v3, :cond_1

    check-cast v0, Ljava/lang/String;

    goto :goto_3

    :cond_1
    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v4, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v5, v4, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v5}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v5

    if-eqz v5, :cond_2

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "Couldn\'t handle system event. "

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v4, v5, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    const-string v3, "{\"event_name\":\"error\",\"message\":\""

    const-string v4, "\"}"

    invoke-static {v3, v0, v4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_3
    if-nez v0, :cond_3

    const-string v0, ""

    :cond_3
    invoke-interface {v13, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    new-instance v5, Lcom/adapty/internal/data/models/AnalyticsEvent;

    const-string v12, "Android"

    move-object v7, p1

    invoke-direct/range {v5 .. v13}, Lcom/adapty/internal/data/models/AnalyticsEvent;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-object v5
.end method

.method private final retainEvent(Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/AnalyticsEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;

    iget v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->Z$0:Z

    iget-object v1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$2:Ljava/lang/Object;

    check-cast v1, LaQ1;

    iget-object v2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/data/models/AnalyticsEvent;

    iget-object v0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsEvent;->isSystemLog()Z

    move-result p2

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->dataLocalSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$1:Ljava/lang/Object;

    iput-object v2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->L$2:Ljava/lang/Object;

    iput-boolean p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->Z$0:Z

    iput v3, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$1;->label:I

    move-object v3, v2

    check-cast v3, LdQ1;

    invoke-virtual {v3, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    move-object v1, v2

    move-object v2, p1

    move p1, p2

    :goto_1
    :try_start_0
    iget-object p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p2, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getAnalyticsData(Z)Lcom/adapty/internal/data/models/AnalyticsData;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/AnalyticsData;->component1()Ljava/util/List;

    move-result-object v3

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/AnalyticsData;->component2()J

    move-result-wide v4

    const-wide/16 v6, 0x1

    add-long/2addr v4, v6

    invoke-virtual {v2, v4, v5}, Lcom/adapty/internal/data/models/AnalyticsEvent;->setOrdinal(J)V

    iget-object p2, v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    check-cast v3, Ljava/lang/Iterable;

    new-instance v0, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$lambda$7$$inlined$sortedBy$1;

    invoke-direct {v0}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$retainEvent$lambda$7$$inlined$sortedBy$1;-><init>()V

    invoke-static {v0, v3}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    const/16 v3, 0x1f3

    invoke-static {v3, v0}, Ltz;->q1(ILjava/util/List;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-static {v0}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v2, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-direct {v2, v0, v4, v5}, Lcom/adapty/internal/data/models/AnalyticsData;-><init>(Ljava/util/List;J)V

    invoke-virtual {p2, v2, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveAnalyticsData(Lcom/adapty/internal/data/models/AnalyticsData;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, LdQ1;

    invoke-virtual {v1}, LdQ1;->c()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    check-cast v1, LdQ1;

    invoke-virtual {v1}, LdQ1;->c()V

    throw p1
.end method


# virtual methods
.method public trackEvent(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2;",
            "Lcom/adapty/utils/ErrorCallback;",
            ")V"
        }
    .end annotation

    const-string v0, "eventName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onEventRegistered"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder$trackEvent$1;-><init>(Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;LyF;)V

    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method public trackSystemEvent(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    const-string v0, "customData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onEventRegistered"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "custom_data"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    const/16 v7, 0x8

    const/4 v8, 0x0

    const-string v3, "system_log"

    const/4 v6, 0x0

    move-object v2, p0

    move-object v5, p2

    invoke-static/range {v2 .. v8}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;ILjava/lang/Object;)V

    return-void
.end method
