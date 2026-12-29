.class public final Lio/sentry/android/replay/capture/e;
.super Lio/sentry/android/replay/capture/c;
.source "SourceFile"


# instance fields
.field public final v:Lio/sentry/U2;

.field public final w:Lio/sentry/h0;

.field public final x:Lio/sentry/transport/f;

.field public final y:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/M1;Lio/sentry/transport/d;Lio/sentry/android/replay/util/e;Lio/sentry/android/replay/util/e;)V
    .locals 1

    const-string v0, "options"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dateProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "persistingExecutor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p5}, Lio/sentry/android/replay/capture/c;-><init>(Lio/sentry/U2;Lio/sentry/h0;Lio/sentry/transport/f;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    iput-object p2, p1, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    iput-object p3, p1, Lio/sentry/android/replay/capture/e;->w:Lio/sentry/h0;

    iput-object p4, p1, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p1, Lio/sentry/android/replay/capture/e;->y:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/android/replay/y;)V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/capture/d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/capture/d;-><init>(Lio/sentry/android/replay/capture/e;I)V

    const-string v1, "configuration_changed"

    invoke-virtual {p0, v1, v0}, Lio/sentry/android/replay/capture/e;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0, p1}, Lio/sentry/android/replay/capture/c;->l(Lio/sentry/android/replay/y;)V

    return-void
.end method

.method public final b(Ld3;)V
    .locals 7

    iget-object v0, p0, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    invoke-interface {v0}, Lio/sentry/transport/f;->a()J

    move-result-wide v4

    new-instance v0, Lio/sentry/android/replay/util/f;

    new-instance v1, Lcn2;

    const/4 v6, 0x4

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    const-string p1, "BufferCaptureStrategy.add_frame"

    invoke-direct {v0, v1, p1}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object p1, v2, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public final c(Lkotlin/jvm/functions/Function1;Z)V
    .locals 3

    const-string v0, "onSegmentSent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iget-object v1, p0, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    if-eqz p2, :cond_0

    iget-object p1, p0, Lio/sentry/android/replay/capture/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Not capturing replay for crashed event, will be captured on next launch"

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p2, v1, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object p2, p0, Lio/sentry/android/replay/capture/e;->w:Lio/sentry/h0;

    if-eqz p2, :cond_2

    invoke-interface {p2}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object p2

    if-eqz p2, :cond_2

    sget-object v2, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {p2, v2}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-virtual {p2, v2}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result p2

    if-eqz p2, :cond_2

    :cond_1
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v2, "Replay is rate-limited, not capturing for event"

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p2, v2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p1

    sget-object p2, Lio/sentry/clientreport/d;->RATELIMIT_BACKOFF:Lio/sentry/clientreport/d;

    sget-object v0, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-interface {p1, p2, v0}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    return-void

    :cond_2
    new-instance p2, Le3;

    const/16 v0, 0x19

    invoke-direct {p2, v0, p0, p1}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string p1, "capture_replay"

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/replay/capture/e;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final d(Landroid/view/MotionEvent;)V
    .locals 4

    invoke-super {p0, p1}, Lio/sentry/android/replay/capture/c;->d(Landroid/view/MotionEvent;)V

    iget-object p1, p0, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    invoke-interface {p1}, Lio/sentry/transport/f;->a()J

    move-result-wide v0

    iget-object p1, p0, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    iget-wide v2, p1, Lio/sentry/Y2;->j:J

    sub-long/2addr v0, v2

    const-string p1, "events"

    iget-object v2, p0, Lio/sentry/android/replay/capture/c;->q:Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-static {v2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedDeque;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const-string v2, "iterator(...)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/rrweb/b;

    iget-wide v2, v2, Lio/sentry/rrweb/b;->b:J

    cmp-long v2, v2, v0

    if-gez v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final e()Lio/sentry/android/replay/capture/k;
    .locals 10

    iget-object v0, p0, Lio/sentry/android/replay/capture/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    const/4 v1, 0x0

    iget-object v2, p0, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Not converting to session mode, because the process is about to terminate"

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p0

    :cond_0
    iget-object v0, p0, Lio/sentry/android/replay/capture/e;->w:Lio/sentry/h0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v3, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v0, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-virtual {v0, v3}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Not converting to session mode, because replay is rate-limited"

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object p0

    :cond_2
    new-instance v4, Lio/sentry/android/replay/capture/m;

    iget-object v8, p0, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v9, p0, Lio/sentry/android/replay/capture/c;->e:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v5, p0, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    iget-object v6, p0, Lio/sentry/android/replay/capture/e;->w:Lio/sentry/h0;

    iget-object v7, p0, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    invoke-direct/range {v4 .. v9}, Lio/sentry/android/replay/capture/m;-><init>(Lio/sentry/U2;Lio/sentry/h0;Lio/sentry/transport/f;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->j()Lio/sentry/android/replay/y;

    move-result-object v0

    invoke-virtual {v4, v0}, Lio/sentry/android/replay/capture/c;->l(Lio/sentry/android/replay/y;)V

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->i()I

    move-result v0

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v1

    sget-object v2, Lio/sentry/V2;->BUFFER:Lio/sentry/V2;

    invoke-virtual {v4, v0, v1, v2}, Lio/sentry/android/replay/capture/m;->f(ILio/sentry/protocol/w;Lio/sentry/V2;)V

    return-object v4
.end method

.method public final n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 10

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->j()Lio/sentry/android/replay/y;

    move-result-object v6

    iget-object v0, p0, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    if-nez v6, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Recorder config is not set, not creating segment for task: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p2, v0, p1, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v0

    iget-wide v0, v0, Lio/sentry/Y2;->j:J

    iget-object v2, p0, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    invoke-interface {v2}, Lio/sentry/transport/f;->a()J

    move-result-wide v2

    iget-object v4, p0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v4, :cond_2

    iget-object v5, v4, Lio/sentry/android/replay/i;->e:Lio/sentry/util/a;

    invoke-virtual {v5}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v4, v4, Lio/sentry/android/replay/i;->h:Ljava/util/ArrayList;

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/android/replay/j;

    const/4 v7, 0x0

    if-eqz v4, :cond_1

    iget-wide v8, v4, Lio/sentry/android/replay/j;->b:J

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_1
    move-object v4, v7

    :goto_0
    invoke-static {v5, v7}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4, v0, v1}, Ljava/util/Date;-><init>(J)V

    goto :goto_2

    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    move-object p2, v0

    invoke-static {v5, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p2

    :cond_2
    sub-long v0, v2, v0

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4, v0, v1}, Ljava/util/Date;-><init>(J)V

    :goto_2
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    sub-long/2addr v2, v0

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v5

    new-instance v8, Lio/sentry/android/replay/util/f;

    const-string v0, "BufferCaptureStrategy."

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, LM41;

    move-object v1, p0

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LM41;-><init>(Lio/sentry/android/replay/capture/e;JLjava/util/Date;Lio/sentry/protocol/w;Lio/sentry/android/replay/y;Lkotlin/jvm/functions/Function1;)V

    invoke-direct {v8, v0, p1}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object p1, v1, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {p1, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public final pause()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/capture/d;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/capture/d;-><init>(Lio/sentry/android/replay/capture/e;I)V

    const-string v1, "pause"

    invoke-virtual {p0, v1, v0}, Lio/sentry/android/replay/capture/e;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final stop()V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-instance v1, Lio/sentry/android/replay/util/f;

    new-instance v2, Lio/sentry/android/core/J0;

    const/16 v3, 0x8

    invoke-direct {v2, v3, v0, p0}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "BufferCaptureStrategy.stop"

    invoke-direct {v1, v2, v0}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object v0, p0, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    new-instance v1, Lio/sentry/android/replay/util/f;

    new-instance v2, Lio/sentry/android/core/t;

    const/16 v3, 0xd

    invoke-direct {v2, p0, v3}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    const-string v3, "CaptureStrategy.stop"

    invoke-direct {v1, v2, v3}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method
