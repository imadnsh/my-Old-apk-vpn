.class public final Lio/sentry/android/replay/capture/m;
.super Lio/sentry/android/replay/capture/c;
.source "SourceFile"


# instance fields
.field public final v:Lio/sentry/U2;

.field public final w:Lio/sentry/h0;

.field public final x:Lio/sentry/transport/f;


# direct methods
.method public constructor <init>(Lio/sentry/U2;Lio/sentry/h0;Lio/sentry/transport/f;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V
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

    iput-object p2, p1, Lio/sentry/android/replay/capture/m;->v:Lio/sentry/U2;

    iput-object p3, p1, Lio/sentry/android/replay/capture/m;->w:Lio/sentry/h0;

    iput-object p4, p1, Lio/sentry/android/replay/capture/m;->x:Lio/sentry/transport/f;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/android/replay/y;)V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/capture/l;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/capture/l;-><init>(Lio/sentry/android/replay/capture/m;I)V

    const-string v1, "onConfigurationChanged"

    invoke-virtual {p0, v1, v0}, Lio/sentry/android/replay/capture/m;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0, p1}, Lio/sentry/android/replay/capture/c;->l(Lio/sentry/android/replay/y;)V

    return-void
.end method

.method public final b(Ld3;)V
    .locals 7

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->j()Lio/sentry/android/replay/y;

    move-result-object v5

    iget-object v0, p0, Lio/sentry/android/replay/capture/m;->x:Lio/sentry/transport/f;

    invoke-interface {v0}, Lio/sentry/transport/f;->a()J

    move-result-wide v3

    new-instance v6, Lio/sentry/android/replay/util/f;

    new-instance v0, LH7;

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, LH7;-><init>(Lio/sentry/android/replay/capture/m;Ld3;JLio/sentry/android/replay/y;)V

    const-string p1, "SessionCaptureStrategy.add_frame"

    invoke-direct {v6, v0, p1}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object p1, v1, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {p1, v6}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public final c(Lkotlin/jvm/functions/Function1;Z)V
    .locals 3

    const-string v0, "onSegmentSent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lio/sentry/android/replay/capture/m;->v:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v0

    iget-boolean v0, v0, Lio/sentry/Y2;->o:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "Replay is already running in \'session\' mode, not capturing for event"

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    iget-object p1, p0, Lio/sentry/android/replay/capture/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method

.method public final e()Lio/sentry/android/replay/capture/k;
    .locals 0

    return-object p0
.end method

.method public final f(ILio/sentry/protocol/w;Lio/sentry/V2;)V
    .locals 1

    const-string v0, "replayId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3}, Lio/sentry/android/replay/capture/c;->f(ILio/sentry/protocol/w;Lio/sentry/V2;)V

    iget-object p1, p0, Lio/sentry/android/replay/capture/m;->w:Lio/sentry/h0;

    if-eqz p1, :cond_0

    new-instance p2, Lcl2;

    const/16 p3, 0x1a

    invoke-direct {p2, p0, p3}, Lcl2;-><init>(Ljava/lang/Object;I)V

    const/4 p3, 0x0

    invoke-interface {p1, p3, p2}, Lio/sentry/h0;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_0
    return-void
.end method

.method public final n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 8

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->j()Lio/sentry/android/replay/y;

    move-result-object v5

    if-nez v5, :cond_0

    iget-object p2, p0, Lio/sentry/android/replay/capture/m;->v:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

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
    iget-object v0, p0, Lio/sentry/android/replay/capture/m;->x:Lio/sentry/transport/f;

    invoke-interface {v0}, Lio/sentry/transport/f;->a()J

    move-result-wide v2

    invoke-virtual {p0}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v4

    new-instance v7, Lio/sentry/android/replay/util/f;

    const-string v0, "SessionCaptureStrategy."

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, LUz2;

    move-object v1, p0

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LUz2;-><init>(Lio/sentry/android/replay/capture/m;JLio/sentry/protocol/w;Lio/sentry/android/replay/y;Lkotlin/jvm/functions/Function1;)V

    invoke-direct {v7, v0, p1}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object p1, v1, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {p1, v7}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public final pause()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/capture/l;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/capture/l;-><init>(Lio/sentry/android/replay/capture/m;I)V

    const-string v1, "pause"

    invoke-virtual {p0, v1, v0}, Lio/sentry/android/replay/capture/m;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final stop()V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    new-instance v2, Le3;

    const/16 v3, 0x1b

    invoke-direct {v2, v3, p0, v0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "stop"

    invoke-virtual {p0, v0, v2}, Lio/sentry/android/replay/capture/m;->n(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, p0, Lio/sentry/android/replay/capture/m;->w:Lio/sentry/h0;

    if-eqz v0, :cond_1

    new-instance v2, Lio/sentry/B0;

    const/16 v3, 0x11

    invoke-direct {v2, v3}, Lio/sentry/B0;-><init>(I)V

    invoke-interface {v0, v1, v2}, Lio/sentry/h0;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_1
    new-instance v0, Lio/sentry/android/replay/util/f;

    new-instance v1, Lio/sentry/android/core/t;

    const/16 v2, 0xd

    invoke-direct {v1, p0, v2}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    const-string v2, "CaptureStrategy.stop"

    invoke-direct {v0, v1, v2}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method
