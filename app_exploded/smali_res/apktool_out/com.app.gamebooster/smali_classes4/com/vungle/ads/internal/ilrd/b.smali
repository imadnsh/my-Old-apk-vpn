.class public final Lcom/vungle/ads/internal/ilrd/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/vungle/ads/internal/ilrd/b;

.field public static final b:Ljava/util/concurrent/LinkedBlockingQueue;

.field public static volatile c:Lcom/vungle/ads/internal/network/VungleApiClient;

.field public static volatile d:Lcom/vungle/ads/internal/executor/j;

.field public static e:I

.field public static f:J

.field public static g:Ljava/util/concurrent/ScheduledExecutorService;

.field public static h:Ljava/util/concurrent/ScheduledFuture;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/ilrd/b;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/b;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    const/4 v0, 0x1

    sput v0, Lcom/vungle/ads/internal/ilrd/b;->e:I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/util/ArrayList;Lcom/vungle/ads/internal/model/p3;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;
    .locals 3

    const-string v0, "events"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "device"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;->newBuilder()Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    move-result-object v0

    .line 75
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 76
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 77
    check-cast v2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    .line 78
    invoke-virtual {v2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v2

    check-cast v2, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->addAllEvents(Ljava/lang/Iterable;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    move-result-object p0

    .line 79
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->setOs(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    move-result-object p0

    .line 80
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->c()Ljava/lang/Integer;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    .line 81
    :goto_1
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->b()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->setIfa(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    .line 82
    :cond_2
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->a()Lcom/vungle/ads/internal/model/o3;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/o3;->c()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->setGaid(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    .line 83
    :cond_3
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->a()Lcom/vungle/ads/internal/model/o3;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/o3;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->setAppSetId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    .line 84
    :cond_4
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/p3;->a()Lcom/vungle/ads/internal/model/o3;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/o3;->b()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;->setAppSetIdScope(J)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch$Builder;

    .line 85
    :cond_5
    invoke-virtual {p0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p0

    const-string p1, "batch.build()"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    return-object p0
.end method

.method public static a(Ljava/lang/String;Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediationSdkVersion"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->newBuilder()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 27
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setEventUuid(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 28
    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSource(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p0

    .line 29
    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceSdkVersion(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p0

    const-string p1, "newBuilder()\n           \u2026sion(mediationSdkVersion)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final a(Lcom/vungle/ads/internal/ilrd/b;)V
    .locals 2

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    sget-object p0, Lcom/vungle/ads/internal/ilrd/b;->d:Lcom/vungle/ads/internal/executor/j;

    if-eqz p0, :cond_0

    new-instance v0, LG6;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LG6;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/executor/j;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public static final a(Ljava/lang/String;)V
    .locals 8

    const-string v0, "$source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    sget-object v1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 71
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_CALLBACK_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 72
    const-string v0, ":capture_failed"

    invoke-static {p0, v0}, Lcom/iab/omid/library/vungle/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v5, 0x0

    const/4 v7, 0x6

    const-wide/16 v3, 0x0

    .line 73
    invoke-static/range {v1 .. v7}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    return-void
.end method

.method public static a(Ljava/lang/String;Lte0;)V
    .locals 7

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->d:Lcom/vungle/ads/internal/executor/j;

    if-nez v0, :cond_0

    .line 31
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ILRD not initialized; dropping "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " event"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "IlrdClient"

    invoke-static {p1, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 32
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 33
    new-instance v1, Lcn2;

    const/4 v6, 0x2

    move-object v5, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcn2;-><init>(Ljava/lang/Object;JLjava/lang/Object;I)V

    new-instance p0, Lah;

    const/4 p1, 0x1

    invoke-direct {p0, v5, p1}, Lah;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1, p0}, Lcom/vungle/ads/internal/executor/j;->a(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method

.method public static final a(Lte0;JLjava/lang/String;)V
    .locals 10

    const-string v0, "$parse"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$source"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    :try_start_0
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    invoke-virtual {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setTsMs(J)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p0, v0

    .line 35
    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    .line 36
    :goto_0
    instance-of p1, p0, LiI1;

    if-nez p1, :cond_2

    .line 37
    move-object p1, p0

    check-cast p1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    .line 38
    sget-object p2, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    monitor-enter p2

    .line 40
    :try_start_1
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V

    .line 41
    sget-object v0, LTi2;->a:LTi2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    .line 42
    :try_start_2
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 43
    :goto_1
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 44
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v1, "IlrdClient"

    const-string v2, "Cannot capture ILRD event"

    invoke-static {v1, v2, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    sget-object v3, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 46
    sget-object v4, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_CALLBACK_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->getSource()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ":capture_failed"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x6

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    .line 48
    invoke-static/range {v3 .. v9}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 49
    monitor-exit p2

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object p0, v0

    goto :goto_3

    .line 50
    :cond_0
    :try_start_3
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    move-result v0

    sget v1, Lcom/vungle/ads/internal/ilrd/b;->e:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-lt v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_2

    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_2
    monitor-exit p2

    .line 52
    sget-object v1, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 53
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_CALLBACK_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->getSource()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ":accepted"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v5, 0x0

    const/4 v7, 0x6

    const-wide/16 v3, 0x0

    .line 55
    invoke-static/range {v1 .. v7}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    if-eqz v0, :cond_2

    .line 56
    invoke-virtual {p2}, Lcom/vungle/ads/internal/ilrd/b;->b()V

    goto :goto_4

    .line 57
    :goto_3
    monitor-exit p2

    throw p0

    .line 58
    :cond_2
    :goto_4
    invoke-static {p0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 59
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Failed to parse "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " revenue event"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "IlrdClient"

    invoke-static {p2, p1, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 61
    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_CALLBACK_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 62
    const-string p1, ":parse_failed:"

    .line 63
    invoke-static {p3, p1}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 64
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v4, 0x0

    const/4 v6, 0x6

    const-wide/16 v2, 0x0

    .line 65
    invoke-static/range {v0 .. v6}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    :cond_3
    return-void
.end method

.method public static final c()V
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/ilrd/b;->b()V

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 2

    monitor-enter p0

    .line 21
    :try_start_0
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->h:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 22
    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->h:Ljava/util/concurrent/ScheduledFuture;

    .line 23
    sget-object v1, Lcom/vungle/ads/internal/ilrd/b;->g:Ljava/util/concurrent/ScheduledExecutorService;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 24
    :cond_1
    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->g:Ljava/util/concurrent/ScheduledExecutorService;

    .line 25
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized a(Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/executor/j;ZIJ)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    const-string v4, "initOrUpdate enabled="

    monitor-enter p0

    :try_start_0
    const-string v5, "vungleApiClient"

    invoke-static {v0, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "executor"

    invoke-static {v2, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-boolean v5, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "IlrdClient"

    invoke-static {v5, v4}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->c:Lcom/vungle/ads/internal/network/VungleApiClient;

    .line 3
    sput-object v2, Lcom/vungle/ads/internal/ilrd/b;->d:Lcom/vungle/ads/internal/executor/j;

    const/4 v0, 0x1

    move/from16 v2, p4

    if-ge v2, v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    .line 4
    :goto_0
    sput v0, Lcom/vungle/ads/internal/ilrd/b;->e:I

    .line 5
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x1

    cmp-long v2, p5, v4

    if-gez v2, :cond_1

    goto :goto_1

    :cond_1
    move-wide/from16 v4, p5

    :goto_1
    invoke-virtual {v0, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v8

    if-nez v3, :cond_3

    .line 6
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/LinkedBlockingQueue;->size()I

    move-result v0

    if-lez v0, :cond_2

    .line 7
    sget-object v10, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 8
    sget-object v11, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_DELIVERY_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    int-to-long v12, v0

    .line 9
    const-string v15, "config_disabled"

    const/16 v16, 0x4

    const/4 v14, 0x0

    invoke-static/range {v10 .. v16}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    .line 10
    :cond_2
    :goto_2
    invoke-virtual {v1}, Lcom/vungle/ads/internal/ilrd/b;->a()V

    goto :goto_3

    .line 11
    :cond_3
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->h:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_4

    sget-wide v2, Lcom/vungle/ads/internal/ilrd/b;->f:J

    cmp-long v2, v8, v2

    if-eqz v2, :cond_7

    :cond_4
    if-eqz v0, :cond_5

    const/4 v2, 0x0

    .line 12
    invoke-interface {v0, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 13
    :cond_5
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->g:Ljava/util/concurrent/ScheduledExecutorService;

    if-nez v0, :cond_6

    .line 14
    new-instance v0, Lcom/vungle/ads/internal/executor/c;

    const-string v2, "vng_ilrd"

    invoke-direct {v0, v2}, Lcom/vungle/ads/internal/executor/c;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    .line 15
    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->g:Ljava/util/concurrent/ScheduledExecutorService;

    :cond_6
    move-object v6, v0

    .line 16
    new-instance v7, LZn2;

    const/16 v0, 0xb

    invoke-direct {v7, v1, v0}, LZn2;-><init>(Ljava/lang/Object;I)V

    .line 17
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    move-wide v10, v8

    .line 18
    invoke-interface/range {v6 .. v12}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleWithFixedDelay(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/ilrd/b;->h:Ljava/util/concurrent/ScheduledFuture;

    .line 19
    :cond_7
    :goto_3
    sput-wide v8, Lcom/vungle/ads/internal/ilrd/b;->f:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final b()V
    .locals 13

    sget-object v1, Lcom/vungle/ads/internal/ilrd/b;->c:Lcom/vungle/ads/internal/network/VungleApiClient;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    monitor-enter p0

    :try_start_0
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->b:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/LinkedBlockingQueue;->drainTo(Ljava/util/Collection;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit p0

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :try_start_1
    invoke-virtual {v1, v0}, Lcom/vungle/ads/internal/network/VungleApiClient;->a(Z)Lcom/vungle/ads/internal/model/p3;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/vungle/ads/internal/ilrd/b;->a(Ljava/util/ArrayList;Lcom/vungle/ads/internal/model/p3;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdBatch;

    move-result-object v0

    invoke-virtual {v0}, LE1;->toByteArray()[B

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_2

    sget-boolean v4, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v4, "IlrdClient"

    const-string v5, "Cannot build ILRD batch"

    invoke-static {v4, v5, v3}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v6, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    sget-object v7, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->ILRD_DELIVERY_RESULT:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    int-to-long v8, v4

    const-string v4, "build_failed:"

    invoke-static {v4}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    const/4 v10, 0x0

    const/4 v12, 0x4

    invoke-static/range {v6 .. v12}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;I)V

    :cond_2
    instance-of v3, v0, LiI1;

    if-eqz v3, :cond_3

    const/4 v0, 0x0

    :cond_3
    check-cast v0, [B

    if-nez v0, :cond_4

    :goto_1
    return-void

    :cond_4
    new-instance v3, Lcom/vungle/ads/internal/ilrd/a;

    invoke-direct {v3, v2}, Lcom/vungle/ads/internal/ilrd/a;-><init>(Ljava/util/ArrayList;)V

    invoke-virtual {v1, v0, v3}, Lcom/vungle/ads/internal/network/VungleApiClient;->a([BLcom/vungle/ads/internal/ilrd/a;)V

    return-void

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method
