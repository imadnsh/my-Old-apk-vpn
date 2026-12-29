.class public final Lio/sentry/android/core/q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/V;
.implements Lio/sentry/transport/o;


# instance fields
.field public final a:Lio/sentry/ILogger;

.field public final b:Lio/sentry/android/core/q;

.field public final c:Lio/sentry/android/core/r;

.field public d:Lio/sentry/android/core/t0;

.field public final e:LjM;

.field public f:Z

.field public g:Lio/sentry/h0;

.field public h:Lio/sentry/o;

.field public i:Ljava/util/concurrent/Future;

.field public j:Lio/sentry/protocol/w;

.field public k:Lio/sentry/protocol/w;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public m:Lio/sentry/b2;

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:I

.field public final r:Lio/sentry/util/a;

.field public final s:Ljava/util/ArrayDeque;

.field public final t:Lio/sentry/util/a;


# direct methods
.method public constructor <init>(Lio/sentry/ILogger;Lio/sentry/android/core/internal/util/p;Lio/sentry/android/core/q;Lio/sentry/android/core/r;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/q0;->d:Lio/sentry/android/core/t0;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/android/core/q0;->f:Z

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v1, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    iput-object v1, p0, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/android/core/q0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v1, Lio/sentry/C2;

    invoke-direct {v1}, Lio/sentry/C2;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/q0;->m:Lio/sentry/b2;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lio/sentry/android/core/q0;->n:Z

    iput-boolean v0, p0, Lio/sentry/android/core/q0;->o:Z

    iput-boolean v0, p0, Lio/sentry/android/core/q0;->p:Z

    iput v0, p0, Lio/sentry/android/core/q0;->q:I

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    new-instance v0, Ljava/util/ArrayDeque;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    iput-object v0, p0, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    iput-object p1, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    new-instance p1, LjM;

    invoke-direct {p1, p2}, LjM;-><init>(Lio/sentry/android/core/internal/util/p;)V

    iput-object p1, p0, Lio/sentry/android/core/q0;->e:LjM;

    iput-object p3, p0, Lio/sentry/android/core/q0;->b:Lio/sentry/android/core/q;

    iput-object p4, p0, Lio/sentry/android/core/q0;->c:Lio/sentry/android/core/r;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/q0;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return v1

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public final b(Z)V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    const/4 v1, 0x0

    :try_start_0
    iput v1, p0, Lio/sentry/android/core/q0;->q:I

    const/4 v2, 0x1

    iput-boolean v2, p0, Lio/sentry/android/core/q0;->o:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lio/sentry/android/core/q0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0, v1}, Lio/sentry/android/core/q0;->k(Z)V

    iget-object p1, p0, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    invoke-virtual {p1}, Lio/sentry/util/a;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    iget-object v1, p0, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/core/internal/profiling/a;

    if-eqz v1, :cond_0

    monitor-enter v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v2, v1, Lio/sentry/android/core/internal/profiling/a;->d:Lio/sentry/profiling/c;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    monitor-exit v1

    sget-object v3, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;

    if-ne v2, v3, :cond_0

    sget-object v2, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;

    invoke-virtual {v1, v2}, Lio/sentry/android/core/internal/profiling/a;->a(Lio/sentry/profiling/c;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :catchall_1
    move-exception v2

    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_0
    :goto_0
    :try_start_6
    invoke-virtual {p1}, Lio/sentry/util/a;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_3

    :goto_1
    :try_start_7
    invoke-virtual {p1}, Lio/sentry/util/a;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    :try_start_8
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception p1

    goto :goto_4

    :cond_1
    :goto_3
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_4
    :try_start_9
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_5

    :catchall_4
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw p1
.end method

.method public final c(Lio/sentry/w1;Lio/sentry/o3;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/q0;->n:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/util/l;->c()D

    move-result-wide v3

    invoke-virtual {p2, v3, v4}, Lio/sentry/o3;->b(D)Z

    move-result p2

    iput-boolean p2, p0, Lio/sentry/android/core/q0;->p:Z

    iput-boolean v2, p0, Lio/sentry/android/core/q0;->n:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-boolean p2, p0, Lio/sentry/android/core/q0;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    if-nez p2, :cond_1

    :try_start_1
    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Profiler was not started due to sampling decision."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v1, p1, p2, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_1
    :try_start_2
    sget-object p2, Lio/sentry/android/core/p0;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_3

    const/4 p2, 0x2

    if-eq p1, p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lio/sentry/android/core/q0;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v1, p1, p2, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_3
    :try_start_3
    iget p1, p0, Lio/sentry/android/core/q0;->q:I

    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    add-int/2addr p1, p2

    iput p1, p0, Lio/sentry/android/core/q0;->q:I

    :cond_4
    :goto_1
    invoke-virtual {p0}, Lio/sentry/android/core/q0;->a()Z

    move-result p1

    if-nez p1, :cond_5

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Started Profiler."

    new-array v3, v2, [Ljava/lang/Object;

    invoke-interface {v1, p1, p2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-boolean v2, p0, Lio/sentry/android/core/q0;->o:Z

    invoke-virtual {p0}, Lio/sentry/android/core/q0;->j()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_5
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_4
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Lio/sentry/android/core/q0;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public final e(Lio/sentry/protocol/w;Lio/sentry/b2;Lio/sentry/b2;)Lio/sentry/profiling/c;
    .locals 12

    iget-object v0, p0, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/android/core/internal/profiling/a;

    iget-object v6, v5, Lio/sentry/android/core/internal/profiling/a;->a:Lio/sentry/protocol/w;

    invoke-virtual {v6, p1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    iget-object v6, v5, Lio/sentry/android/core/internal/profiling/a;->b:Lio/sentry/b2;

    invoke-virtual {p3, v6}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v6

    const-wide/16 v8, 0x0

    cmp-long v6, v6, v8

    const/4 v7, 0x1

    if-gez v6, :cond_1

    move v6, v7

    goto :goto_1

    :cond_1
    move v6, v2

    :goto_1
    if-eqz v6, :cond_2

    goto :goto_0

    :cond_2
    iget-object v6, v5, Lio/sentry/android/core/internal/profiling/a;->c:Lio/sentry/b2;

    if-eqz v6, :cond_4

    invoke-virtual {p2, v6}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v10

    cmp-long v6, v10, v8

    if-lez v6, :cond_3

    move v6, v7

    goto :goto_2

    :cond_3
    move v6, v2

    :goto_2
    if-nez v6, :cond_0

    :cond_4
    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v6, v5, Lio/sentry/android/core/internal/profiling/a;->d:Lio/sentry/profiling/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v5

    sget-object v5, Lio/sentry/profiling/c;->RECORDED:Lio/sentry/profiling/c;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne v6, v5, :cond_5

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object v5

    :cond_5
    :try_start_3
    sget-object v5, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v6, v5, :cond_6

    move v3, v7

    goto :goto_0

    :cond_6
    move v4, v7

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catchall_1
    move-exception p1

    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    throw p1

    :cond_7
    if-eqz v3, :cond_8

    sget-object p1, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :cond_8
    if-eqz v4, :cond_9

    :try_start_6
    sget-object p1, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :cond_9
    :try_start_7
    sget-object p1, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :goto_3
    :try_start_8
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw p1
.end method

.method public final f(Lio/sentry/w1;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/android/core/p0;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v2, 0x2

    if-eq p1, v2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lio/sentry/android/core/q0;->o:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    iget p1, p0, Lio/sentry/android/core/q0;->q:I

    sub-int/2addr p1, v1

    iput p1, p0, Lio/sentry/android/core/q0;->q:I

    const/4 v2, 0x0

    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lio/sentry/android/core/q0;->q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez p1, :cond_2

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_2
    :try_start_1
    iput-boolean v1, p0, Lio/sentry/android/core/q0;->o:Z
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
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public final h()Lio/sentry/h0;
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/q0;->g:Lio/sentry/h0;

    if-eqz v0, :cond_0

    sget-object v1, Lio/sentry/c1;->b:Lio/sentry/c1;

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    sget-object v1, Lio/sentry/c1;->b:Lio/sentry/c1;

    if-ne v0, v1, :cond_1

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    const-string v4, "PerfettoContinuousProfiler: scopes not available. This is unexpected."

    invoke-interface {v3, v1, v4, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0

    :cond_1
    iput-object v0, p0, Lio/sentry/android/core/q0;->g:Lio/sentry/h0;

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getCompositePerformanceCollector()Lio/sentry/o;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/android/core/q0;->h:Lio/sentry/o;

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, v0, Lio/sentry/transport/p;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    iget-object v0, p0, Lio/sentry/android/core/q0;->g:Lio/sentry/h0;

    return-object v0
.end method

.method public final i(Lio/sentry/transport/p;)V
    .locals 5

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
    iget-object p1, p0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {p1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "SDK is rate limited. Stopping profiler."

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v3}, Lio/sentry/android/core/q0;->k(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    invoke-virtual {p1}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v0
.end method

.method public final j()V
    .locals 12

    invoke-virtual {p0}, Lio/sentry/android/core/q0;->h()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    sget-object v3, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v1, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v3

    if-nez v3, :cond_0

    sget-object v3, Lio/sentry/p;->ProfileChunkUi:Lio/sentry/p;

    invoke-virtual {v1, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "SDK is rate limited. Stopping profiler."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lio/sentry/android/core/q0;->k(Z)V

    return-void

    :cond_1
    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/U;->z()Lio/sentry/S;

    move-result-object v1

    sget-object v3, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    if-ne v1, v3, :cond_2

    iget-object v0, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Device is offline. Stopping profiler."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lio/sentry/android/core/q0;->k(Z)V

    return-void

    :cond_2
    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/q0;->m:Lio/sentry/b2;

    iget-object v0, p0, Lio/sentry/android/core/q0;->c:Lio/sentry/android/core/r;

    invoke-virtual {v0}, Lio/sentry/android/core/r;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/t0;

    iput-object v0, p0, Lio/sentry/android/core/q0;->d:Lio/sentry/android/core/t0;

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iget-object v1, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    invoke-virtual {v0, v1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v1, Lio/sentry/protocol/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    :cond_3
    new-instance v1, Lio/sentry/android/core/internal/profiling/a;

    iget-object v3, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    iget-object v4, p0, Lio/sentry/android/core/q0;->m:Lio/sentry/b2;

    invoke-direct {v1, v3, v4}, Lio/sentry/android/core/internal/profiling/a;-><init>(Lio/sentry/protocol/w;Lio/sentry/b2;)V

    iget-object v3, p0, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    iget-object v4, p0, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->size()I

    move-result v5

    const/16 v6, 0xa

    if-ne v5, v6, :cond_4

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_4
    :goto_0
    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    iget-object v3, p0, Lio/sentry/android/core/q0;->d:Lio/sentry/android/core/t0;

    iget-boolean v4, v3, Lio/sentry/android/core/t0;->h:Z

    if-eqz v4, :cond_5

    iget-object v0, v3, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "PerfettoProfiler was already started."

    new-array v5, v2, [Ljava/lang/Object;

    invoke-interface {v0, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_5
    const/4 v4, 0x1

    iput-boolean v4, v3, Lio/sentry/android/core/t0;->h:Z

    iget-object v5, v3, Lio/sentry/android/core/t0;->c:Landroid/os/ProfilingManager;

    if-nez v5, :cond_6

    iget-object v0, v3, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "ProfilingManager is not available."

    new-array v5, v2, [Ljava/lang/Object;

    invoke-interface {v0, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_6
    iput-object v1, v3, Lio/sentry/android/core/t0;->i:Lio/sentry/android/core/internal/profiling/a;

    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    const-string v6, "KEY_DURATION_MS"

    const-wide/32 v7, 0xea60

    long-to-int v9, v7

    invoke-virtual {v5, v6, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v6, "KEY_FREQUENCY_HZ"

    const/16 v9, 0x65

    invoke-virtual {v5, v6, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :try_start_1
    iget-object v6, v3, Lio/sentry/android/core/t0;->c:Landroid/os/ProfilingManager;

    iget-object v9, v3, Lio/sentry/android/core/t0;->d:Landroid/os/CancellationSignal;

    new-instance v10, LEh;

    const/4 v11, 0x2

    invoke-direct {v10, v11}, LEh;-><init>(I)V

    new-instance v11, Lio/sentry/android/core/s0;

    invoke-direct {v11, v3}, Lio/sentry/android/core/s0;-><init>(Lio/sentry/android/core/t0;)V

    invoke-static {v6, v5, v9, v10, v11}, Lio/sentry/android/core/r0;->e(Landroid/os/ProfilingManager;Landroid/os/Bundle;Landroid/os/CancellationSignal;LEh;Lio/sentry/android/core/s0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iput-boolean v4, p0, Lio/sentry/android/core/q0;->f:Z

    iget-object v1, p0, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    invoke-virtual {v1, v0}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Lio/sentry/protocol/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    :cond_7
    iget-object v0, p0, Lio/sentry/android/core/q0;->e:LjM;

    iget-object v1, p0, Lio/sentry/android/core/q0;->h:Lio/sentry/o;

    iget-object v2, p0, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    iput-object v1, v0, LjM;->d:Ljava/lang/Object;

    iput-object v2, v0, LjM;->e:Ljava/lang/Object;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v5

    iput-wide v5, v0, LjM;->a:J

    iget-object v3, v0, LjM;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->clear()V

    iget-object v3, v0, LjM;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->clear()V

    iget-object v3, v0, LjM;->h:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->clear()V

    iget-object v3, v0, LjM;->b:Ljava/lang/Object;

    check-cast v3, Lio/sentry/android/core/internal/util/p;

    new-instance v5, Lio/sentry/android/core/u;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v6}, Lio/sentry/android/core/u;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v3, v5}, Lio/sentry/android/core/internal/util/p;->b(Lio/sentry/android/core/internal/util/o;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, LjM;->c:Ljava/lang/Object;

    if-eqz v1, :cond_8

    invoke-interface {v1, v2}, Lio/sentry/o;->f(Ljava/lang/String;)V

    :cond_8
    :try_start_2
    iget-object v0, p0, Lio/sentry/android/core/q0;->b:Lio/sentry/android/core/q;

    iget-object v0, v0, Lio/sentry/android/core/q;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/t;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v7, v8, v1}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/q0;->i:Ljava/util/concurrent/Future;
    :try_end_2
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?"

    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v4, p0, Lio/sentry/android/core/q0;->o:Z

    return-void

    :catchall_1
    move-exception v0

    iget-object v4, v3, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Failed to request Profiling."

    invoke-interface {v4, v5, v6, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    iput-object v0, v3, Lio/sentry/android/core/t0;->i:Lio/sentry/android/core/internal/profiling/a;

    :goto_1
    iget-object v0, p0, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_3
    iget-object v3, p0, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->remove(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    iget-object v0, p0, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to start Perfetto profiling."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :catchall_2
    move-exception v1

    :try_start_4
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1

    :goto_3
    :try_start_5
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_4

    :catchall_4
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw v0
.end method

.method public final k(Z)V
    .locals 27

    move-object/from16 v1, p0

    iget-object v10, v1, Lio/sentry/android/core/q0;->d:Lio/sentry/android/core/t0;

    iget-object v0, v1, Lio/sentry/android/core/q0;->i:Ljava/util/concurrent/Future;

    const/4 v11, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, v11}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_0
    if-eqz v10, :cond_16

    iget-boolean v0, v1, Lio/sentry/android/core/q0;->f:Z

    if-nez v0, :cond_1

    goto/16 :goto_c

    :cond_1
    invoke-virtual {v1}, Lio/sentry/android/core/q0;->h()Lio/sentry/h0;

    move-result-object v8

    invoke-interface {v8}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v9

    iget-object v0, v1, Lio/sentry/android/core/q0;->e:LjM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iget-object v2, v0, LjM;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/internal/util/p;

    iget-object v3, v0, LjM;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Lio/sentry/android/core/internal/util/p;->c(Ljava/lang/String;)V

    const/4 v12, 0x0

    iput-object v12, v0, LjM;->c:Ljava/lang/Object;

    iget-object v2, v0, LjM;->h:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ConcurrentLinkedDeque;

    iget-object v3, v0, LjM;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentLinkedDeque;

    const-string v4, "nanosecond"

    iget-object v6, v0, LjM;->f:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-virtual {v6}, Ljava/util/concurrent/ConcurrentLinkedDeque;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_2

    const-string v7, "slow_frame_renders"

    new-instance v13, Lio/sentry/profilemeasurements/a;

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {v13, v4, v14}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v7, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, "frozen_frame_renders"

    new-instance v7, Lio/sentry/profilemeasurements/a;

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {v7, v4, v13}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedDeque;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4

    const-string v3, "screen_frame_rates"

    new-instance v4, Lio/sentry/profilemeasurements/a;

    const-string v6, "hz"

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {v4, v6, v7}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget-object v2, v0, LjM;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/o;

    if-eqz v2, :cond_e

    iget-object v3, v0, LjM;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_e

    invoke-interface {v2, v3}, Lio/sentry/o;->b(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v3

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v6

    iget-wide v13, v0, LjM;->a:J

    if-eqz v2, :cond_5

    move-object v15, v2

    check-cast v15, Ljava/util/ArrayList;

    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v16

    if-eqz v16, :cond_6

    :cond_5
    move-object/from16 v24, v8

    goto/16 :goto_3

    :cond_6
    new-instance v11, Ljava/util/ArrayDeque;

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v12

    invoke-direct {v11, v12}, Ljava/util/ArrayDeque;-><init>(I)V

    new-instance v12, Ljava/util/ArrayDeque;

    move-wide/from16 v17, v3

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v12, v3}, Ljava/util/ArrayDeque;-><init>(I)V

    new-instance v3, Ljava/util/ArrayDeque;

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayDeque;-><init>(I)V

    monitor-enter v2

    :try_start_0
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lio/sentry/r1;

    move-wide/from16 v19, v6

    iget-wide v6, v15, Lio/sentry/r1;->g:J

    sub-long v21, v17, v6

    sub-long v21, v19, v21

    sub-long v21, v21, v13

    move-object/from16 v23, v4

    iget-boolean v4, v15, Lio/sentry/r1;->b:Z

    if-eqz v4, :cond_7

    new-instance v4, Lio/sentry/profilemeasurements/b;

    move-object/from16 v24, v8

    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    move-wide/from16 v25, v13

    iget-wide v13, v15, Lio/sentry/r1;->a:D

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v13

    invoke-direct {v4, v8, v13, v6, v7}, Lio/sentry/profilemeasurements/b;-><init>(Ljava/lang/Long;Ljava/lang/Number;J)V

    invoke-virtual {v11, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_7
    move-object/from16 v24, v8

    move-wide/from16 v25, v13

    :goto_1
    iget-boolean v4, v15, Lio/sentry/r1;->d:Z

    if-eqz v4, :cond_8

    new-instance v4, Lio/sentry/profilemeasurements/b;

    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    iget-wide v13, v15, Lio/sentry/r1;->c:J

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    invoke-direct {v4, v8, v13, v6, v7}, Lio/sentry/profilemeasurements/b;-><init>(Ljava/lang/Long;Ljava/lang/Number;J)V

    invoke-virtual {v12, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    :cond_8
    iget-boolean v4, v15, Lio/sentry/r1;->f:Z

    if-eqz v4, :cond_9

    new-instance v4, Lio/sentry/profilemeasurements/b;

    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    iget-wide v13, v15, Lio/sentry/r1;->e:J

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    invoke-direct {v4, v8, v13, v6, v7}, Lio/sentry/profilemeasurements/b;-><init>(Ljava/lang/Long;Ljava/lang/Number;J)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    :cond_9
    move-wide/from16 v6, v19

    move-object/from16 v4, v23

    move-object/from16 v8, v24

    move-wide/from16 v13, v25

    goto :goto_0

    :cond_a
    move-object/from16 v24, v8

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v11}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    const-string v2, "cpu_usage"

    new-instance v4, Lio/sentry/profilemeasurements/a;

    const-string v6, "percent"

    invoke-direct {v4, v6, v11}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    invoke-virtual {v12}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "memory_footprint"

    new-instance v4, Lio/sentry/profilemeasurements/a;

    const-string v6, "byte"

    invoke-direct {v4, v6, v12}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_d

    const-string v2, "memory_native_footprint"

    new-instance v4, Lio/sentry/profilemeasurements/a;

    const-string v6, "byte"

    invoke-direct {v4, v6, v3}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_d
    :goto_3
    const/4 v2, 0x0

    goto :goto_4

    :cond_e
    move-object/from16 v24, v8

    move-object v2, v12

    :goto_4
    iput-object v2, v0, LjM;->d:Ljava/lang/Object;

    iput-object v2, v0, LjM;->e:Ljava/lang/Object;

    iget-object v2, v1, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    iget-object v3, v1, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    iget-object v6, v1, Lio/sentry/android/core/q0;->m:Lio/sentry/b2;

    invoke-virtual {v9}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    iget-object v4, v1, Lio/sentry/android/core/q0;->t:Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V

    :try_start_2
    iget-object v7, v1, Lio/sentry/android/core/q0;->s:Ljava/util/ArrayDeque;

    invoke-virtual {v7}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/android/core/internal/profiling/a;

    if-eqz v7, :cond_10

    iget-object v8, v7, Lio/sentry/android/core/internal/profiling/a;->c:Lio/sentry/b2;

    if-eqz v8, :cond_f

    goto :goto_6

    :cond_f
    iput-object v0, v7, Lio/sentry/android/core/internal/profiling/a;->c:Lio/sentry/b2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    move-object v4, v7

    :goto_5
    const/4 v0, 0x0

    goto :goto_7

    :catchall_1
    move-exception v0

    move-object v2, v0

    goto/16 :goto_a

    :cond_10
    :goto_6
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    const/4 v4, 0x0

    goto :goto_5

    :goto_7
    iput-boolean v0, v1, Lio/sentry/android/core/q0;->f:Z

    const/4 v0, 0x0

    iput-object v0, v1, Lio/sentry/android/core/q0;->d:Lio/sentry/android/core/t0;

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, v1, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    if-eqz p1, :cond_11

    iget-boolean v7, v1, Lio/sentry/android/core/q0;->o:Z

    if-eqz v7, :cond_12

    :cond_11
    iput-object v0, v1, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    :cond_12
    if-eqz p1, :cond_13

    iget-boolean v0, v1, Lio/sentry/android/core/q0;->o:Z

    if-nez v0, :cond_13

    const/4 v0, 0x1

    move v7, v0

    goto :goto_8

    :cond_13
    const/4 v7, 0x0

    :goto_8
    new-instance v0, Lio/sentry/android/core/n0;

    move-object/from16 v8, v24

    invoke-direct/range {v0 .. v9}, Lio/sentry/android/core/n0;-><init>(Lio/sentry/android/core/q0;Lio/sentry/protocol/w;Lio/sentry/protocol/w;Lio/sentry/android/core/internal/profiling/a;Ljava/util/HashMap;Lio/sentry/b2;ZLio/sentry/h0;Lio/sentry/U2;)V

    iget-boolean v2, v10, Lio/sentry/android/core/t0;->h:Z

    if-nez v2, :cond_14

    iget-object v2, v10, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "PerfettoProfiler was never started"

    const/4 v5, 0x0

    new-array v5, v5, [Ljava/lang/Object;

    invoke-interface {v2, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lio/sentry/android/core/n0;->accept(Ljava/lang/Object;)V

    return-void

    :cond_14
    iget-object v2, v10, Lio/sentry/android/core/t0;->d:Landroid/os/CancellationSignal;

    invoke-virtual {v2}, Landroid/os/CancellationSignal;->cancel()V

    iget-object v2, v10, Lio/sentry/android/core/t0;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_3
    iget-object v3, v10, Lio/sentry/android/core/t0;->f:Landroid/os/ProfilingResult;

    if-eqz v3, :cond_15

    invoke-virtual {v10, v3}, Lio/sentry/android/core/t0;->b(Landroid/os/ProfilingResult;)Ljava/io/File;

    move-result-object v3

    invoke-virtual {v0, v3}, Lio/sentry/android/core/n0;->accept(Ljava/lang/Object;)V

    monitor-exit v2

    return-void

    :catchall_2
    move-exception v0

    goto :goto_9

    :cond_15
    iput-object v0, v10, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    iget-object v0, v10, Lio/sentry/android/core/t0;->b:Lio/sentry/l0;

    new-instance v2, Lio/sentry/android/core/t;

    const/4 v3, 0x5

    invoke-direct {v2, v10, v3}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v3, 0x1388

    invoke-interface {v0, v3, v4, v2}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_4
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object v2, v10, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Failed to schedule profiling result timeout."

    invoke-interface {v2, v3, v4, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :goto_9
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0

    :goto_a
    :try_start_6
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_b

    :catchall_3
    move-exception v0

    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_b
    throw v2

    :cond_16
    :goto_c
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, v1, Lio/sentry/android/core/q0;->j:Lio/sentry/protocol/w;

    iput-object v0, v1, Lio/sentry/android/core/q0;->k:Lio/sentry/protocol/w;

    return-void
.end method
