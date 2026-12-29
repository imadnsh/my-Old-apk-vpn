.class public final Lio/sentry/android/core/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/V;
.implements Lio/sentry/transport/o;


# instance fields
.field public final a:Lio/sentry/ILogger;

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:Lio/sentry/util/e;

.field public final e:Lio/sentry/android/core/T;

.field public f:Z

.field public final g:Lio/sentry/android/core/internal/util/p;

.field public h:Lio/sentry/android/core/w;

.field public i:Z

.field public j:Lio/sentry/h0;

.field public k:Ljava/util/concurrent/Future;

.field public l:Lio/sentry/o;

.field public final m:Ljava/util/ArrayList;

.field public n:Lio/sentry/protocol/w;

.field public o:Lio/sentry/protocol/w;

.field public final p:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public q:Lio/sentry/b2;

.field public volatile r:Z

.field public s:Z

.field public t:Z

.field public u:I

.field public final v:Lio/sentry/util/a;

.field public final w:Lio/sentry/util/a;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/p;Lio/sentry/ILogger;Ljava/lang/String;ILio/sentry/util/e;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/android/core/i;->f:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    iput-boolean v0, p0, Lio/sentry/android/core/i;->i:Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/i;->m:Ljava/util/ArrayList;

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v1, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    iput-object v1, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/android/core/i;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v1, Lio/sentry/C2;

    invoke-direct {v1}, Lio/sentry/C2;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/i;->q:Lio/sentry/b2;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lio/sentry/android/core/i;->r:Z

    iput-boolean v0, p0, Lio/sentry/android/core/i;->s:Z

    iput-boolean v0, p0, Lio/sentry/android/core/i;->t:Z

    iput v0, p0, Lio/sentry/android/core/i;->u:I

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/i;->v:Lio/sentry/util/a;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/i;->w:Lio/sentry/util/a;

    iput-object p3, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    iput-object p2, p0, Lio/sentry/android/core/i;->g:Lio/sentry/android/core/internal/util/p;

    iput-object p1, p0, Lio/sentry/android/core/i;->e:Lio/sentry/android/core/T;

    iput-object p4, p0, Lio/sentry/android/core/i;->b:Ljava/lang/String;

    iput p5, p0, Lio/sentry/android/core/i;->c:I

    iput-object p6, p0, Lio/sentry/android/core/i;->d:Lio/sentry/util/e;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    if-eqz v0, :cond_0

    sget-object v1, Lio/sentry/c1;->b:Lio/sentry/c1;

    if-ne v0, v1, :cond_1

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    sget-object v1, Lio/sentry/c1;->b:Lio/sentry/c1;

    if-eq v0, v1, :cond_1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getCompositePerformanceCollector()Lio/sentry/o;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/i;->l:Lio/sentry/o;

    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lio/sentry/transport/p;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final b(Z)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/i;->v:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    const/4 v1, 0x0

    :try_start_0
    iput v1, p0, Lio/sentry/android/core/i;->u:I

    const/4 v2, 0x1

    iput-boolean v2, p0, Lio/sentry/android/core/i;->s:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0, v1}, Lio/sentry/android/core/i;->j(Z)V

    iget-object p1, p0, Lio/sentry/android/core/i;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final c(Lio/sentry/w1;Lio/sentry/o3;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/i;->v:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/i;->r:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/util/l;->c()D

    move-result-wide v3

    invoke-virtual {p2, v3, v4}, Lio/sentry/o3;->b(D)Z

    move-result p2

    iput-boolean p2, p0, Lio/sentry/android/core/i;->t:Z

    iput-boolean v2, p0, Lio/sentry/android/core/i;->r:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-boolean p2, p0, Lio/sentry/android/core/i;->t:Z

    if-nez p2, :cond_1

    iget-object p1, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Profiler was not started due to sampling decision."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, p2, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_1
    :try_start_1
    sget-object p2, Lio/sentry/android/core/h;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_3

    const/4 p2, 0x2

    if-eq p1, p2, :cond_2

    goto :goto_1

    :cond_2
    iget-boolean p1, p0, Lio/sentry/android/core/i;->i:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Profiler is already running."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, p2, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_3
    :try_start_2
    iget p1, p0, Lio/sentry/android/core/i;->u:I

    if-gez p1, :cond_4

    iput v2, p0, Lio/sentry/android/core/i;->u:I

    :cond_4
    iget p1, p0, Lio/sentry/android/core/i;->u:I

    add-int/2addr p1, p2

    iput p1, p0, Lio/sentry/android/core/i;->u:I

    :cond_5
    :goto_1
    iget-boolean p1, p0, Lio/sentry/android/core/i;->i:Z

    if-nez p1, :cond_6

    iget-object p1, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Started Profiler."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, p2, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/sentry/android/core/i;->h()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_6
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_3
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1
.end method

.method public final d()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/sentry/android/core/i;->r:Z

    return-void
.end method

.method public final e(Lio/sentry/protocol/w;Lio/sentry/b2;Lio/sentry/b2;)Lio/sentry/profiling/c;
    .locals 0

    sget-object p1, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;

    return-object p1
.end method

.method public final f(Lio/sentry/w1;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/i;->v:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/android/core/h;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v2, 0x2

    if-eq p1, v2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lio/sentry/android/core/i;->s:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    iget p1, p0, Lio/sentry/android/core/i;->u:I

    sub-int/2addr p1, v1

    iput p1, p0, Lio/sentry/android/core/i;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez p1, :cond_2

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_2
    if-gez p1, :cond_3

    const/4 p1, 0x0

    :try_start_1
    iput p1, p0, Lio/sentry/android/core/i;->u:I

    :cond_3
    iput-boolean v1, p0, Lio/sentry/android/core/i;->s:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_2
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final g()Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final h()V
    .locals 10

    invoke-virtual {p0}, Lio/sentry/android/core/i;->a()V

    iget-object v0, p0, Lio/sentry/android/core/i;->e:Lio/sentry/android/core/T;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v0, p0, Lio/sentry/android/core/i;->f:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v3, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lio/sentry/android/core/i;->f:Z

    iget-object v5, p0, Lio/sentry/android/core/i;->b:Ljava/lang/String;

    if-nez v5, :cond_1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Disabling profiling because no profiling traces dir path is defined in options."

    new-array v5, v2, [Ljava/lang/Object;

    invoke-interface {v3, v0, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    iget v0, p0, Lio/sentry/android/core/i;->c:I

    if-gtz v0, :cond_2

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v5, "Disabling profiling because trace rate is set to %d"

    invoke-interface {v3, v4, v5, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    new-instance v4, Lio/sentry/android/core/w;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v7, 0x1

    invoke-virtual {v6, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    move-result-wide v6

    long-to-int v6, v6

    div-int/2addr v6, v0

    const/4 v8, 0x0

    iget-object v9, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    iget-object v7, p0, Lio/sentry/android/core/i;->g:Lio/sentry/android/core/internal/util/p;

    invoke-direct/range {v4 .. v9}, Lio/sentry/android/core/w;-><init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/p;Lio/sentry/util/e;Lio/sentry/ILogger;)V

    iput-object v4, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    :goto_0
    iget-object v0, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    if-eqz v0, :cond_7

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v4, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v0, v4}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v4

    if-nez v4, :cond_4

    sget-object v4, Lio/sentry/p;->ProfileChunkUi:Lio/sentry/p;

    invoke-virtual {v0, v4}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "SDK is rate limited. Stopping profiler."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v3, v0, v1, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lio/sentry/android/core/i;->j(Z)V

    return-void

    :cond_5
    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/U;->z()Lio/sentry/S;

    move-result-object v0

    sget-object v4, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    if-ne v0, v4, :cond_6

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "Device is offline. Stopping profiler."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v3, v0, v1, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lio/sentry/android/core/i;->j(Z)V

    return-void

    :cond_6
    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/i;->q:Lio/sentry/b2;

    goto :goto_1

    :cond_7
    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/i;->q:Lio/sentry/b2;

    :goto_1
    iget-object v0, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    invoke-virtual {v0}, Lio/sentry/android/core/w;->c()LXU0;

    move-result-object v0

    if-nez v0, :cond_8

    :goto_2
    return-void

    :cond_8
    iput-boolean v1, p0, Lio/sentry/android/core/i;->i:Z

    iget-object v0, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v0, v2}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v0, Lio/sentry/protocol/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    :cond_9
    iget-object v0, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    invoke-virtual {v0, v2}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, Lio/sentry/protocol/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    :cond_a
    iget-object v0, p0, Lio/sentry/android/core/i;->l:Lio/sentry/o;

    if-eqz v0, :cond_b

    iget-object v2, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Lio/sentry/o;->f(Ljava/lang/String;)V

    :cond_b
    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/i;->d:Lio/sentry/util/e;

    invoke-interface {v0}, Lio/sentry/util/e;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/l0;

    new-instance v2, LZn2;

    const/16 v4, 0x1d

    invoke-direct {v2, p0, v4}, LZn2;-><init>(Ljava/lang/Object;I)V

    const-wide/32 v4, 0xea60

    invoke-interface {v0, v4, v5, v2}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/i;->k:Ljava/util/concurrent/Future;
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?"

    invoke-interface {v3, v2, v4, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v1, p0, Lio/sentry/android/core/i;->s:Z

    return-void
.end method

.method public final i(Lio/sentry/transport/p;)V
    .locals 4

    sget-object v0, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {p1, v0}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lio/sentry/p;->ProfileChunkUi:Lio/sentry/p;

    invoke-virtual {p1, v0}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "SDK is rate limited. Stopping profiler."

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    iget-object v3, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    invoke-interface {v3, p1, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v1}, Lio/sentry/android/core/i;->j(Z)V

    return-void
.end method

.method public final j(Z)V
    .locals 12

    invoke-virtual {p0}, Lio/sentry/android/core/i;->a()V

    iget-object v1, p0, Lio/sentry/android/core/i;->v:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/i;->k:Ljava/util/concurrent/Future;

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    invoke-interface {v0, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_7

    :cond_0
    :goto_0
    iget-object v0, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    if-eqz v0, :cond_6

    iget-boolean v0, p0, Lio/sentry/android/core/i;->i:Z

    if-nez v0, :cond_1

    goto/16 :goto_6

    :cond_1
    iget-object v0, p0, Lio/sentry/android/core/i;->e:Lio/sentry/android/core/T;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/core/i;->l:Lio/sentry/o;

    if-eqz v0, :cond_2

    iget-object v2, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Lio/sentry/o;->b(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    iget-object v2, p0, Lio/sentry/android/core/i;->h:Lio/sentry/android/core/w;

    const/4 v3, 0x0

    invoke-virtual {v2, v0, v3}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, p0, Lio/sentry/android/core/i;->a:Lio/sentry/ILogger;

    if-nez v0, :cond_3

    :try_start_1
    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "An error occurred while collecting a profile chunk, and it won\'t be sent."

    new-array v5, v3, [Ljava/lang/Object;

    invoke-interface {v2, v0, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v4, p0, Lio/sentry/android/core/i;->w:Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v5, p0, Lio/sentry/android/core/i;->m:Ljava/util/ArrayList;

    new-instance v6, Lio/sentry/t1;

    iget-object v7, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    iget-object v8, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    iget-object v9, v0, Lio/sentry/android/core/v;->d:Ljava/util/Map;

    iget-object v10, v0, Lio/sentry/android/core/v;->c:Ljava/io/File;

    iget-object v11, p0, Lio/sentry/android/core/i;->q:Lio/sentry/b2;

    invoke-direct/range {v6 .. v11}, Lio/sentry/t1;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/util/Map;Ljava/io/File;Lio/sentry/b2;)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    :goto_2
    iput-boolean v3, p0, Lio/sentry/android/core/i;->i:Z

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    iget-object v0, p0, Lio/sentry/android/core/i;->j:Lio/sentry/h0;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v4}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v5

    new-instance v6, Lio/sentry/android/core/w0;

    const/4 v7, 0x2

    invoke-direct {v6, p0, v4, v0, v7}, Lio/sentry/android/core/w0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v5, v6}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    :try_start_5
    invoke-virtual {v4}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v6, "Failed to send profile chunks."

    invoke-interface {v4, v5, v6, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    if-eqz p1, :cond_5

    iget-boolean p1, p0, Lio/sentry/android/core/i;->s:Z

    if-nez p1, :cond_5

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "Profile chunk finished. Starting a new one."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v2, p1, v0, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/sentry/android/core/i;->h()V

    goto :goto_4

    :cond_5
    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object p1, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "Profile chunk finished."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v2, p1, v0, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_4
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_2
    move-exception v0

    move-object p1, v0

    :try_start_6
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v0

    :try_start_7
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw p1

    :cond_6
    :goto_6
    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object p1, p0, Lio/sentry/android/core/i;->n:Lio/sentry/protocol/w;

    iput-object p1, p0, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    return-void

    :goto_7
    :try_start_8
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_8

    :catchall_4
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw p1
.end method
