.class public final Lio/sentry/d3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/r0;


# instance fields
.field public final a:Lio/sentry/protocol/w;

.field public final b:Lio/sentry/g3;

.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final d:Lio/sentry/L1;

.field public final e:Ljava/lang/String;

.field public f:Lio/sentry/c3;

.field public volatile g:Ljava/util/concurrent/Future;

.field public volatile h:Ljava/util/concurrent/Future;

.field public volatile i:Z

.field public final j:Lio/sentry/util/a;

.field public final k:Lio/sentry/util/a;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final m:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final n:Lio/sentry/protocol/H;

.field public final o:Lio/sentry/w0;

.field public final p:Lio/sentry/protocol/e;

.field public final q:Lio/sentry/o;

.field public final r:Lio/sentry/q3;


# direct methods
.method public constructor <init>(Lio/sentry/p3;Lio/sentry/L1;Lio/sentry/q3;Lio/sentry/o;)V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/protocol/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/d3;->a:Lio/sentry/protocol/w;

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    sget-object v0, Lio/sentry/c3;->c:Lio/sentry/c3;

    iput-object v0, p0, Lio/sentry/d3;->f:Lio/sentry/c3;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/d3;->i:Z

    new-instance v1, Lio/sentry/util/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lio/sentry/d3;->j:Lio/sentry/util/a;

    new-instance v2, Lio/sentry/util/a;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, Lio/sentry/d3;->k:Lio/sentry/util/a;

    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v2, p0, Lio/sentry/d3;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v2, p0, Lio/sentry/d3;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v3, Lio/sentry/protocol/e;

    invoke-direct {v3}, Lio/sentry/protocol/e;-><init>()V

    iput-object v3, p0, Lio/sentry/d3;->p:Lio/sentry/protocol/e;

    new-instance v4, Lio/sentry/g3;

    invoke-direct {v4, p1, p0, p2, p3}, Lio/sentry/g3;-><init>(Lio/sentry/p3;Lio/sentry/d3;Lio/sentry/L1;Lio/sentry/q3;)V

    iput-object v4, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v5, p1, Lio/sentry/p3;->p:Ljava/lang/String;

    iput-object v5, p0, Lio/sentry/d3;->e:Ljava/lang/String;

    iget-object v5, p1, Lio/sentry/h3;->l:Lio/sentry/w0;

    iput-object v5, p0, Lio/sentry/d3;->o:Lio/sentry/w0;

    iput-object p2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0}, Lio/sentry/d3;->E()Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v6

    const/4 v7, 0x0

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    move-object p4, v7

    :goto_0
    iput-object p4, p0, Lio/sentry/d3;->q:Lio/sentry/o;

    iget-object p1, p1, Lio/sentry/p3;->q:Lio/sentry/protocol/H;

    iput-object p1, p0, Lio/sentry/d3;->n:Lio/sentry/protocol/H;

    iput-object p3, p0, Lio/sentry/d3;->r:Lio/sentry/q3;

    invoke-virtual {p0, v4}, Lio/sentry/d3;->F(Lio/sentry/g3;)V

    invoke-virtual {p0}, Lio/sentry/d3;->C()Lio/sentry/protocol/w;

    move-result-object p1

    sget-object v4, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {p1, v4}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {p0}, Lio/sentry/d3;->E()Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    new-instance v4, Lio/sentry/v1;

    invoke-direct {v4, p1}, Lio/sentry/v1;-><init>(Lio/sentry/protocol/w;)V

    const-string p1, "profile"

    invoke-virtual {v3, v4, p1}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_1
    if-eqz p4, :cond_2

    invoke-interface {p4, p0}, Lio/sentry/o;->d(Lio/sentry/d3;)V

    :cond_2
    iget-object p1, p3, Lio/sentry/q3;->g:Ljava/lang/Long;

    if-nez p1, :cond_4

    iget-object p1, p3, Lio/sentry/q3;->h:Ljava/lang/Long;

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    return-void

    :cond_4
    :goto_1
    const/4 p1, 0x1

    iput-boolean p1, p0, Lio/sentry/d3;->i:Z

    iget-object p3, p3, Lio/sentry/q3;->h:Ljava/lang/Long;

    if-eqz p3, :cond_8

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean p4, p0, Lio/sentry/d3;->i:Z

    if-eqz p4, :cond_7

    invoke-virtual {p0}, Lio/sentry/d3;->y()V

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p2

    invoke-virtual {p2}, Lio/sentry/U2;->getTimerExecutorService()Lio/sentry/l0;

    move-result-object p2

    new-instance p4, Lio/sentry/b3;

    const/4 v2, 0x1

    invoke-direct {p4, p0, v2}, Lio/sentry/b3;-><init>(Lio/sentry/d3;I)V

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-interface {p2, v2, v3, p4}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p2

    iput-object p2, p0, Lio/sentry/d3;->h:Ljava/util/concurrent/Future;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p2

    :try_start_2
    iget-object p3, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p3}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p3

    invoke-virtual {p3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object p4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Failed to schedule finish timer"

    invoke-interface {p3, p4, v2, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lio/sentry/d3;->getStatus()Lio/sentry/l3;

    move-result-object p2

    if-eqz p2, :cond_5

    goto :goto_2

    :cond_5
    sget-object p2, Lio/sentry/l3;->DEADLINE_EXCEEDED:Lio/sentry/l3;

    :goto_2
    iget-object p3, p0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object p3, p3, Lio/sentry/q3;->g:Ljava/lang/Long;

    if-eqz p3, :cond_6

    goto :goto_3

    :cond_6
    move p1, v0

    :goto_3
    invoke-virtual {p0, p2, p1, v7}, Lio/sentry/d3;->d(Lio/sentry/l3;ZLio/sentry/L;)V

    iget-object p1, p0, Lio/sentry/d3;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p1

    goto :goto_5

    :cond_7
    :goto_4
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    goto :goto_7

    :goto_5
    :try_start_3
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_6
    throw p1

    :cond_8
    :goto_7
    invoke-virtual {p0}, Lio/sentry/d3;->r()V

    return-void
.end method

.method public static D(Lio/sentry/V;Lio/sentry/g3;Lio/sentry/b2;)Z
    .locals 2

    const-string v0, "profiler_id"

    iget-object v1, p1, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v1, Lio/sentry/protocol/w;

    check-cast v0, Ljava/lang/String;

    invoke-direct {v1, v0}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p1, Lio/sentry/g3;->b:Lio/sentry/b2;

    iget-object p1, p1, Lio/sentry/g3;->a:Lio/sentry/b2;

    if-eqz v0, :cond_1

    move-object p2, v0

    :cond_1
    invoke-interface {p0, v1, p1, p2}, Lio/sentry/V;->e(Lio/sentry/protocol/w;Lio/sentry/b2;Lio/sentry/b2;)Lio/sentry/profiling/c;

    move-result-object p0

    sget-object p1, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;

    if-ne p0, p1, :cond_2

    const/4 p0, 0x1

    return p0

    :catch_0
    :cond_2
    :goto_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final A(Lio/sentry/h3;Lio/sentry/k3;)Lio/sentry/p0;
    .locals 12

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v0, v0, Lio/sentry/g3;->g:Z

    sget-object v1, Lio/sentry/j1;->a:Lio/sentry/j1;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/d3;->o:Lio/sentry/w0;

    iget-object v2, p1, Lio/sentry/h3;->l:Lio/sentry/w0;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/U2;->getIgnoredSpanOrigins()Ljava/util/List;

    move-result-object v2

    iget-object v3, p2, Lio/sentry/k3;->d:Ljava/lang/String;

    invoke-static {v3, v2}, Lio/sentry/util/p;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_2

    :goto_0
    return-object v1

    :cond_2
    iget-object v2, p1, Lio/sentry/h3;->c:Lio/sentry/j3;

    iget-object v3, p1, Lio/sentry/h3;->e:Ljava/lang/String;

    iget-object v4, p1, Lio/sentry/h3;->f:Ljava/lang/String;

    iget-object v5, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v6

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v7

    invoke-virtual {v7}, Lio/sentry/U2;->getMaxSpans()I

    move-result v7

    if-ge v6, v7, :cond_4

    const-string v0, "parentSpanId is required"

    invoke-static {v2, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "operation is required"

    invoke-static {v3, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lio/sentry/d3;->z()V

    new-instance v6, Lio/sentry/g3;

    new-instance v11, Lcl2;

    const/16 v0, 0xd

    invoke-direct {v11, p0, v0}, Lcl2;-><init>(Ljava/lang/Object;I)V

    iget-object v8, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    move-object v7, p0

    move-object v9, p1

    move-object v10, p2

    invoke-direct/range {v6 .. v11}, Lio/sentry/g3;-><init>(Lio/sentry/d3;Lio/sentry/L1;Lio/sentry/h3;Lio/sentry/k3;Lcl2;)V

    invoke-virtual {p0, v6}, Lio/sentry/d3;->F(Lio/sentry/g3;)V

    invoke-virtual {v5, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, v7, Lio/sentry/d3;->q:Lio/sentry/o;

    if-eqz p1, :cond_3

    invoke-interface {p1, v6}, Lio/sentry/o;->c(Lio/sentry/g3;)V

    :cond_3
    return-object v6

    :cond_4
    move-object v7, p0

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan."

    filled-new-array {v3, v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, p2, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

.method public final B(Lio/sentry/l3;Lio/sentry/b2;ZLio/sentry/L;)V
    .locals 8

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p2, v0

    :goto_0
    if-nez p2, :cond_1

    iget-object p2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p2

    invoke-virtual {p2}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p2

    invoke-interface {p2}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p2

    :cond_1
    iget-object v0, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g3;

    iget-object v1, v1, Lio/sentry/g3;->i:Lio/sentry/k3;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_2
    new-instance v0, Lio/sentry/c3;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lio/sentry/c3;-><init>(ZLio/sentry/l3;)V

    iput-object v0, p0, Lio/sentry/d3;->f:Lio/sentry/c3;

    iget-object p1, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean p1, p1, Lio/sentry/g3;->g:Z

    if-nez p1, :cond_11

    iget-object p1, p0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-boolean p1, p1, Lio/sentry/q3;->f:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->listIterator()Ljava/util/ListIterator;

    move-result-object p1

    :cond_3
    invoke-interface {p1}, Ljava/util/ListIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/g3;

    iget-boolean v1, v0, Lio/sentry/g3;->g:Z

    if-nez v1, :cond_3

    iget-object v0, v0, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-nez v0, :cond_3

    return-void

    :cond_4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v0, Lio/sentry/g3;->j:Lio/sentry/i3;

    new-instance v2, LX5;

    const/16 v3, 0x15

    invoke-direct {v2, p0, v1, p1, v3}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v2, v0, Lio/sentry/g3;->j:Lio/sentry/i3;

    iget-object v1, p0, Lio/sentry/d3;->f:Lio/sentry/c3;

    iget-object v1, v1, Lio/sentry/c3;->b:Lio/sentry/l3;

    invoke-virtual {v0, v1, p2}, Lio/sentry/g3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0}, Lio/sentry/d3;->E()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    iget-object v1, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v1, v1, Lio/sentry/h3;->d:LO02;

    if-nez v1, :cond_5

    move-object v1, v2

    goto :goto_2

    :cond_5
    iget-object v1, v1, LO02;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getTransactionProfiler()Lio/sentry/s0;

    move-result-object v0

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    iget-object v3, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v3}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v3

    invoke-interface {v0, p0, v1, v3}, Lio/sentry/s0;->b(Lio/sentry/d3;Ljava/util/List;Lio/sentry/U2;)Lio/sentry/x1;

    move-result-object v0

    goto :goto_3

    :cond_6
    move-object v0, v2

    :goto_3
    iget-object v1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->isContinuousProfilingEnabled()Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getProfileLifecycle()Lio/sentry/w1;

    move-result-object v1

    sget-object v3, Lio/sentry/w1;->TRACE:Lio/sentry/w1;

    if-ne v1, v3, :cond_7

    iget-object v1, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v1, v1, Lio/sentry/h3;->o:Lio/sentry/protocol/w;

    sget-object v4, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v1, v4}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v1

    invoke-interface {v1, v3}, Lio/sentry/V;->f(Lio/sentry/w1;)V

    :cond_7
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    :cond_8
    iget-object p1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p1}, Lio/sentry/L1;->isEnabled()Z

    move-result v1

    const/4 v3, 0x0

    if-nez v1, :cond_9

    invoke-virtual {p1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Instance is disabled and this \'configureScope\' call is a no-op."

    new-array v5, v3, [Ljava/lang/Object;

    invoke-interface {p1, v1, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_4

    :cond_9
    :try_start_0
    iget-object v1, p1, Lio/sentry/L1;->f:Lio/sentry/n;

    invoke-virtual {v1, v2}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v1

    new-instance v4, Lzg;

    const/16 v5, 0x1c

    invoke-direct {v4, v5, p0, v1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v4}, Lio/sentry/f0;->U(Lio/sentry/F1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v1

    invoke-virtual {p1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Error in the \'configureScope\' callback."

    invoke-interface {p1, v4, v5, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    iget-object p1, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v4

    instance-of v5, v4, Lio/sentry/V0;

    if-eqz v5, :cond_a

    goto :goto_6

    :cond_a
    invoke-static {v4, p1, p2}, Lio/sentry/d3;->D(Lio/sentry/V;Lio/sentry/g3;Lio/sentry/b2;)Z

    move-result v5

    const-string v6, "profiler_id"

    if-eqz v5, :cond_b

    invoke-virtual {p1, v2, v6}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lio/sentry/d3;->p:Lio/sentry/protocol/e;

    const-string v5, "profile"

    invoke-virtual {p1, v5}, Lio/sentry/protocol/e;->n(Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "No profile was recorded for transaction, dropping its profiler id."

    new-array v7, v3, [Ljava/lang/Object;

    invoke-interface {p1, v1, v5, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_b
    iget-object p1, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_c
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g3;

    invoke-static {v4, v1, p2}, Lio/sentry/d3;->D(Lio/sentry/V;Lio/sentry/g3;Lio/sentry/b2;)Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-virtual {v1, v2, v6}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_5

    :cond_d
    :goto_6
    new-instance p1, Lio/sentry/protocol/F;

    invoke-direct {p1, p0}, Lio/sentry/protocol/F;-><init>(Lio/sentry/d3;)V

    iget-boolean p2, p0, Lio/sentry/d3;->i:Z

    if-eqz p2, :cond_f

    iget-object p2, p0, Lio/sentry/d3;->j:Lio/sentry/util/a;

    invoke-virtual {p2}, Lio/sentry/util/a;->c()V

    :try_start_1
    iget-boolean v1, p0, Lio/sentry/d3;->i:Z

    if-eqz v1, :cond_e

    invoke-virtual {p0}, Lio/sentry/d3;->z()V

    invoke-virtual {p0}, Lio/sentry/d3;->y()V

    iput-boolean v3, p0, Lio/sentry/d3;->i:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception p1

    goto :goto_8

    :cond_e
    :goto_7
    invoke-virtual {p2}, Lio/sentry/util/a;->close()V

    goto :goto_a

    :goto_8
    :try_start_2
    invoke-virtual {p2}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_9

    :catchall_2
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_9
    throw p1

    :cond_f
    :goto_a
    if-eqz p3, :cond_10

    iget-object p2, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_10

    iget-object p2, p0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object p2, p2, Lio/sentry/q3;->g:Ljava/lang/Long;

    if-eqz p2, :cond_10

    iget-object p1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object p3, p0, Lio/sentry/d3;->e:Ljava/lang/String;

    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p3

    const-string p4, "Dropping idle transaction %s because it has no child spans"

    invoke-interface {p1, p2, p4, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_10
    iget-object p2, p1, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    iget-object p3, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object p3, p3, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2, p3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    iget-object p2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p0}, Lio/sentry/d3;->j()Lio/sentry/n3;

    move-result-object p3

    invoke-virtual {p2, p1, p3, p4, v0}, Lio/sentry/L1;->C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;

    :cond_11
    return-void
.end method

.method public final C()Lio/sentry/protocol/w;
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v1, v1, Lio/sentry/h3;->o:Lio/sentry/protocol/w;

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v1, v2}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->o:Lio/sentry/protocol/w;

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/V;->g()Lio/sentry/protocol/w;

    move-result-object v0

    return-object v0
.end method

.method public final E()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->d:LO02;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, v0, LO02;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    return-object v0
.end method

.method public final F(Lio/sentry/g3;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/d3;->C()Lio/sentry/protocol/w;

    move-result-object v1

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v1, v2}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v3, p1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v3, v3, Lio/sentry/h3;->d:LO02;

    if-nez v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    iget-object v3, v3, LO02;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Boolean;

    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "profiler_id"

    invoke-virtual {v1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v2}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    invoke-interface {v0}, Lio/sentry/util/thread/a;->c()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "thread.id"

    invoke-virtual {p1, v1, v2}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "thread.name"

    invoke-interface {v0}, Lio/sentry/util/thread/a;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v1}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final G(Lio/sentry/c;)V
    .locals 13

    iget-object v1, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    iget-object v3, p0, Lio/sentry/d3;->k:Lio/sentry/util/a;

    invoke-virtual {v3}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v0, p1, Lio/sentry/c;->f:Z

    if-eqz v0, :cond_1

    new-instance v4, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    invoke-virtual {v2}, Lio/sentry/L1;->isEnabled()Z

    move-result v0

    const/4 v5, 0x0

    if-nez v0, :cond_0

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v6, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v7, "Instance is disabled and this \'configureScope\' call is a no-op."

    new-array v8, v5, [Ljava/lang/Object;

    invoke-interface {v0, v6, v7, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_0

    :cond_0
    :try_start_1
    iget-object v0, v2, Lio/sentry/L1;->f:Lio/sentry/n;

    const/4 v6, 0x0

    invoke-virtual {v0, v6}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_2
    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v6

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v8, "Error in the \'configureScope\' callback."

    invoke-interface {v6, v7, v8, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v7, v0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v9

    iget-object v0, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v10, v0, Lio/sentry/h3;->d:LO02;

    iget-object v11, p0, Lio/sentry/d3;->e:Ljava/lang/String;

    iget-object v12, p0, Lio/sentry/d3;->n:Lio/sentry/protocol/H;

    move-object v6, p1

    invoke-virtual/range {v6 .. v12}, Lio/sentry/c;->e(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Lio/sentry/U2;LO02;Ljava/lang/String;Lio/sentry/protocol/H;)V

    iput-boolean v5, v6, Lio/sentry/c;->f:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v3}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_3
    invoke-virtual {v3}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1
.end method

.method public final a(Lio/sentry/l3;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v1, v0, Lio/sentry/g3;->g:Z

    if-eqz v1, :cond_1

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    if-nez p1, :cond_0

    const-string p1, "null"

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "The transaction is already finished. Status %s cannot be set"

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iput-object p1, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    return-void
.end method

.method public final b()Lio/sentry/a3;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    invoke-virtual {v0}, Lio/sentry/g3;->b()Lio/sentry/a3;

    move-result-object v0

    return-object v0
.end method

.method public final c(Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;)Lio/sentry/p0;
    .locals 6

    new-instance v5, Lio/sentry/k3;

    invoke-direct {v5}, Lio/sentry/k3;-><init>()V

    const-string v1, "activity.load"

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-virtual/range {v0 .. v5}, Lio/sentry/d3;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final d(Lio/sentry/l3;ZLio/sentry/L;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v0, v0, Lio/sentry/g3;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v2, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/g3;

    const/4 v3, 0x0

    iput-object v3, v2, Lio/sentry/g3;->j:Lio/sentry/i3;

    invoke-virtual {v2, p1, v0}, Lio/sentry/g3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1, v0, p2, p3}, Lio/sentry/d3;->B(Lio/sentry/l3;Lio/sentry/b2;ZLio/sentry/L;)V

    return-void
.end method

.method public final e()V
    .locals 2

    invoke-virtual {p0}, Lio/sentry/d3;->getStatus()Lio/sentry/l3;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lio/sentry/d3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v1, v0, Lio/sentry/g3;->g:Z

    if-eqz v1, :cond_0

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "The transaction is already finished. Description %s cannot be set"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iput-object p1, v0, Lio/sentry/h3;->f:Ljava/lang/String;

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    invoke-virtual {v0, p1, p2}, Lio/sentry/g3;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final getEventId()Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->a:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final getStatus()Lio/sentry/l3;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    return-object v0
.end method

.method public final h(Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v1, v0, Lio/sentry/g3;->g:Z

    if-eqz v1, :cond_0

    iget-object p1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "The transaction is already finished. Throwable cannot be set"

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    iput-object p1, v0, Lio/sentry/g3;->e:Ljava/lang/Exception;

    return-void
.end method

.method public final i(Ljava/lang/String;)Lio/sentry/p0;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/sentry/d3;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final isFinished()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v0, v0, Lio/sentry/g3;->g:Z

    return v0
.end method

.method public final j()Lio/sentry/n3;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTraceSampling()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->m:Lio/sentry/c;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lio/sentry/d3;->G(Lio/sentry/c;)V

    invoke-virtual {v0}, Lio/sentry/c;->f()Lio/sentry/n3;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final k(Ljava/lang/Number;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    invoke-virtual {v0, p1, p2}, Lio/sentry/g3;->k(Ljava/lang/Number;Ljava/lang/String;)V

    return-void
.end method

.method public final l(Lio/sentry/l3;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/sentry/d3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    return-void
.end method

.method public final m(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v1, v0, Lio/sentry/g3;->g:Z

    if-eqz v1, :cond_0

    iget-object p1, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {p1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "The transaction is already finished. Data %s cannot be set"

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {v0, p1, p2}, Lio/sentry/g3;->m(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final n()Lio/sentry/d;
    .locals 19

    move-object/from16 v1, p0

    const-string v2, "%20"

    const-string v3, "\\+"

    const-string v4, "UTF-8"

    iget-object v0, v1, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTraceSampling()Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_a

    iget-object v0, v1, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v6, v0, Lio/sentry/h3;->m:Lio/sentry/c;

    if-eqz v6, :cond_a

    iget-object v7, v6, Lio/sentry/c;->h:Lio/sentry/ILogger;

    invoke-virtual {v1, v6}, Lio/sentry/d3;->G(Lio/sentry/c;)V

    const/4 v0, 0x1

    invoke-static {v7, v5, v0}, Lio/sentry/c;->a(Lio/sentry/ILogger;Ljava/lang/String;Z)Lio/sentry/c;

    move-result-object v8

    iget-object v8, v8, Lio/sentry/c;->e:Ljava/lang/String;

    iget-object v9, v6, Lio/sentry/c;->a:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, ","

    const/4 v12, 0x0

    if-eqz v8, :cond_2

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_2

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v13, Lio/sentry/util/q;->a:Ljava/nio/charset/Charset;

    move v13, v12

    :goto_0
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v14

    if-ge v12, v14, :cond_1

    invoke-virtual {v8, v12}, Ljava/lang/String;->charAt(I)C

    move-result v14

    const/16 v15, 0x2c

    if-ne v14, v15, :cond_0

    add-int/lit8 v13, v13, 0x1

    :cond_0
    add-int/lit8 v12, v12, 0x1

    goto :goto_0

    :cond_1
    add-int/lit8 v12, v13, 0x1

    move-object v0, v11

    goto :goto_1

    :cond_2
    const-string v0, ""

    :goto_1
    iget-object v8, v6, Lio/sentry/c;->b:Lio/sentry/util/a;

    invoke-virtual {v8}, Lio/sentry/util/a;->c()V

    :try_start_0
    new-instance v13, Ljava/util/TreeSet;

    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentHashMap;->keys()Ljava/util/Enumeration;

    move-result-object v14

    invoke-static {v14}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    move-result-object v14

    invoke-direct {v13, v14}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    invoke-virtual {v8}, Lio/sentry/util/a;->close()V

    const-string v8, "sentry-sample_rate"

    invoke-virtual {v13, v8}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    const-string v14, "sentry-sample_rand"

    invoke-virtual {v13, v14}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v13}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    move-result-object v13

    move v15, v12

    move-object v12, v0

    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v16, v5

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, v6, Lio/sentry/c;->c:Ljava/lang/Double;

    invoke-static {v0}, Lio/sentry/c;->c(Ljava/lang/Double;)Ljava/lang/String;

    move-result-object v0

    :goto_3
    move-object v1, v0

    goto :goto_4

    :cond_3
    invoke-virtual {v14, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, v6, Lio/sentry/c;->d:Ljava/lang/Double;

    invoke-static {v0}, Lio/sentry/c;->c(Ljava/lang/Double;)Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_4
    invoke-virtual {v9, v5}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_3

    :goto_4
    if-eqz v1, :cond_5

    const/16 v0, 0x40

    if-lt v15, v0, :cond_6

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v5, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v5, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s."

    invoke-interface {v7, v1, v5, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_5
    move-object/from16 v18, v2

    move-object/from16 v17, v6

    goto :goto_6

    :cond_6
    :try_start_1
    invoke-static {v5, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object/from16 v17, v6

    :try_start_2
    invoke-static {v1, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v3, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object/from16 v18, v2

    :try_start_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    add-int/2addr v6, v2

    const/16 v2, 0x2000

    if-le v6, v2, :cond_7

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Not adding baggage value %s as the total header value length would exceed the maximum of %s."

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v5, v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v7, v0, v6, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_7
    add-int/lit8 v15, v15, 0x1

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object v12, v11

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object/from16 v18, v2

    goto :goto_5

    :catchall_2
    move-exception v0

    move-object/from16 v18, v2

    move-object/from16 v17, v6

    :goto_5
    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Unable to encode baggage key value pair (key=%s,value=%s)."

    filled-new-array {v5, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v7, v2, v0, v6, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_6
    move-object/from16 v1, p0

    move-object/from16 v5, v16

    move-object/from16 v6, v17

    move-object/from16 v2, v18

    goto/16 :goto_2

    :cond_8
    move-object/from16 v16, v5

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    move-object/from16 v5, v16

    goto :goto_7

    :cond_9
    new-instance v5, Lio/sentry/d;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v0, v5, Lio/sentry/d;->a:Ljava/lang/String;

    :goto_7
    return-object v5

    :catchall_3
    move-exception v0

    move-object v1, v0

    :try_start_4
    invoke-virtual {v8}, Lio/sentry/util/a;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_8

    :catchall_4
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw v1

    :cond_a
    move-object/from16 v16, v5

    return-object v16
.end method

.method public final o()V
    .locals 4

    iget-object v0, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->isEnabled()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    const-string v3, "Instance is disabled and this \'configureScope\' call is a no-op."

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    :try_start_0
    iget-object v1, v0, Lio/sentry/L1;->f:Lio/sentry/n;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/sentry/n;->d(Lio/sentry/K1;)Lio/sentry/f0;

    move-result-object v1

    invoke-interface {v1, p0}, Lio/sentry/f0;->A(Lio/sentry/r0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Error in the \'configureScope\' callback."

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final p()Lio/sentry/p0;
    .locals 3

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g3;

    iget-boolean v2, v1, Lio/sentry/g3;->g:Z

    if-nez v2, :cond_0

    return-object v1

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;
    .locals 10

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-boolean v0, v0, Lio/sentry/g3;->g:Z

    sget-object v1, Lio/sentry/j1;->a:Lio/sentry/j1;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/d3;->o:Lio/sentry/w0;

    invoke-virtual {v0, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-object v1

    :cond_1
    iget-object v0, p0, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v0

    iget-object v2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v3

    invoke-virtual {v3}, Lio/sentry/U2;->getMaxSpans()I

    move-result v3

    if-ge v0, v3, :cond_2

    iget-object v4, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    move-object v8, p4

    move-object v9, p5

    invoke-virtual/range {v4 .. v9}, Lio/sentry/g3;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1

    :cond_2
    move-object v5, p1

    move-object v6, p2

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p3, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan."

    filled-new-array {v5, v6}, [Ljava/lang/Object;

    move-result-object p4

    invoke-interface {p1, p2, p3, p4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

.method public final r()V
    .locals 6

    iget-object v0, p0, Lio/sentry/d3;->j:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/d3;->i:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object v1, v1, Lio/sentry/q3;->g:Ljava/lang/Long;

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lio/sentry/d3;->z()V

    iget-object v2, p0, Lio/sentry/d3;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/U2;->getTimerExecutorService()Lio/sentry/l0;

    move-result-object v2

    new-instance v3, Lio/sentry/b3;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, Lio/sentry/b3;-><init>(Lio/sentry/d3;I)V

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-interface {v2, v4, v5, v3}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/d3;->g:Ljava/util/concurrent/Future;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    :try_start_2
    iget-object v2, p0, Lio/sentry/d3;->d:Lio/sentry/L1;

    invoke-virtual {v2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Failed to schedule finish timer"

    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lio/sentry/d3;->getStatus()Lio/sentry/l3;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    :goto_0
    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Lio/sentry/d3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    iget-object v1, p0, Lio/sentry/d3;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_3
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw v1
.end method

.method public final s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/g3;->s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V

    return-void
.end method

.method public final t()Lio/sentry/h3;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    return-object v0
.end method

.method public final u()Lio/sentry/b2;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->b:Lio/sentry/b2;

    return-object v0
.end method

.method public final v(Lio/sentry/l3;Lio/sentry/b2;)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v0, v1}, Lio/sentry/d3;->B(Lio/sentry/l3;Lio/sentry/b2;ZLio/sentry/L;)V

    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;
    .locals 6

    sget-object v4, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    new-instance v5, Lio/sentry/k3;

    invoke-direct {v5}, Lio/sentry/k3;-><init>()V

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Lio/sentry/d3;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final x()Lio/sentry/b2;
    .locals 1

    iget-object v0, p0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v0, v0, Lio/sentry/g3;->a:Lio/sentry/b2;

    return-object v0
.end method

.method public final y()V
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->j:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/d3;->h:Ljava/util/concurrent/Future;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/d3;->h:Ljava/util/concurrent/Future;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iget-object v1, p0, Lio/sentry/d3;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    const/4 v1, 0x0

    iput-object v1, p0, Lio/sentry/d3;->h:Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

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

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
.end method

.method public final z()V
    .locals 3

    iget-object v0, p0, Lio/sentry/d3;->j:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/d3;->g:Ljava/util/concurrent/Future;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/d3;->g:Ljava/util/concurrent/Future;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iget-object v1, p0, Lio/sentry/d3;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    const/4 v1, 0x0

    iput-object v1, p0, Lio/sentry/d3;->g:Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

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

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
.end method
