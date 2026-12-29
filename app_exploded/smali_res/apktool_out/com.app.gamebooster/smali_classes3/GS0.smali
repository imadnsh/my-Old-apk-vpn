.class public final LGS0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldp0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lte0;

.field public final c:Lkotlin/jvm/functions/Function2;

.field public final d:Lkn0;

.field public final e:Lkotlin/jvm/functions/Function1;

.field public final f:LHe0;

.field public final g:LHe0;

.field public final h:Lkotlin/jvm/functions/Function2;

.field public final i:Ljava/lang/Object;

.field public final j:Lv42;

.field public final k:LYe1;

.field public final l:Lv42;

.field public m:LT9;

.field public n:LS9;

.field public o:Ljn0;

.field public p:LVn0;

.field public q:LZc1;

.field public r:LfS0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lte0;",
            "Lkotlin/jvm/functions/Function2;",
            "Lkn0;",
            "Lkotlin/jvm/functions/Function1;",
            "LHe0;",
            "LHe0;",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureManagerProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platformProviderFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileStoreFactory"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crashHandlerFactory"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "anrDetectorFactory"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "remoteTelemetryFactory"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LGS0;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, LGS0;->b:Lte0;

    .line 4
    iput-object p3, p0, LGS0;->c:Lkotlin/jvm/functions/Function2;

    .line 5
    iput-object p4, p0, LGS0;->d:Lkn0;

    .line 6
    iput-object p5, p0, LGS0;->e:Lkotlin/jvm/functions/Function1;

    .line 7
    iput-object p6, p0, LGS0;->f:LHe0;

    .line 8
    iput-object p7, p0, LGS0;->g:LHe0;

    .line 9
    iput-object p8, p0, LGS0;->h:Lkotlin/jvm/functions/Function2;

    .line 10
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGS0;->i:Ljava/lang/Object;

    .line 11
    new-instance p1, LGS0$h;

    invoke-direct {p1, p0}, LGS0$h;-><init>(LGS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LGS0;->j:Lv42;

    .line 12
    new-instance p1, LYe1;

    new-instance p2, LGS0$g;

    invoke-direct {p2, p0}, LGS0$g;-><init>(LGS0;)V

    invoke-direct {p1, p4, p2}, LYe1;-><init>(Lkn0;Lte0;)V

    iput-object p1, p0, LGS0;->k:LYe1;

    .line 13
    new-instance p1, LGS0$f;

    invoke-direct {p1, p0}, LGS0$f;-><init>(LGS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LGS0;->l:Lv42;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_0

    .line 14
    sget-object p3, LGS0$a;->i:LGS0$a;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, v0, 0x8

    if-eqz p3, :cond_1

    .line 15
    new-instance p4, LU9;

    invoke-direct {p4}, LU9;-><init>()V

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, v0, 0x10

    if-eqz p3, :cond_2

    .line 16
    sget-object p3, LGS0$b;->i:LGS0$b;

    move-object v5, p3

    goto :goto_0

    :cond_2
    move-object v5, p5

    :goto_0
    and-int/lit8 p3, v0, 0x20

    if-eqz p3, :cond_3

    .line 17
    sget-object p3, LGS0$c;->i:LGS0$c;

    move-object v6, p3

    goto :goto_1

    :cond_3
    move-object v6, p6

    :goto_1
    and-int/lit8 p3, v0, 0x40

    if-eqz p3, :cond_4

    .line 18
    sget-object p3, LGS0$d;->i:LGS0$d;

    move-object v7, p3

    goto :goto_2

    :cond_4
    move-object/from16 v7, p7

    :goto_2
    and-int/lit16 p3, v0, 0x80

    if-eqz p3, :cond_5

    .line 19
    sget-object p3, LGS0$e;->i:LGS0$e;

    move-object v8, p3

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    goto :goto_4

    :cond_5
    move-object/from16 v8, p8

    goto :goto_3

    .line 20
    :goto_4
    invoke-direct/range {v0 .. v8}, LGS0;-><init>(Landroid/content/Context;Lte0;Lkotlin/jvm/functions/Function2;Lkn0;Lkotlin/jvm/functions/Function1;LHe0;LHe0;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method


# virtual methods
.method public final a(Lad1;LZc1;)V
    .locals 5

    iget-boolean v0, p2, LZc1;->a:Z

    iget-object v1, p2, LZc1;->b:LfS0;

    if-nez v0, :cond_1

    iget-object v2, p0, LGS0;->m:LT9;

    if-nez v2, :cond_0

    iget-object v2, p0, LGS0;->n:LS9;

    if-nez v2, :cond_0

    iget-object v2, p0, LGS0;->o:Ljn0;

    if-eqz v2, :cond_1

    :cond_0
    invoke-virtual {p0}, LGS0;->d()V

    iput-object p2, p0, LGS0;->q:LZc1;

    return-void

    :cond_1
    instance-of v2, p1, Lad1$b;

    if-eqz v2, :cond_3

    if-nez v1, :cond_2

    sget-object v1, LfS0;->ERROR:LfS0;

    :cond_2
    invoke-virtual {p0, v1}, LGS0;->e(LfS0;)Z

    move-result p1

    goto :goto_2

    :cond_3
    instance-of v2, p1, Lad1$d;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    check-cast p1, Lad1$d;

    iget-object p1, p1, Lad1$d;->b:LfS0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: Updating logger module log level to "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_0
    invoke-virtual {p0, p1}, LGS0;->j(LfS0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: Failed to update logger log level: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    goto :goto_2

    :cond_4
    instance-of v2, p1, Lad1$a;

    if-eqz v2, :cond_5

    invoke-virtual {p0}, LGS0;->d()V

    :goto_0
    move p1, v4

    goto :goto_2

    :cond_5
    instance-of p1, p1, Lad1$c;

    if-eqz p1, :cond_a

    if-nez v1, :cond_6

    sget-object v1, LfS0;->ERROR:LfS0;

    :cond_6
    if-eqz v0, :cond_8

    iget-object p1, p0, LGS0;->m:LT9;

    if-eqz p1, :cond_7

    iget-object p1, p0, LGS0;->n:LS9;

    if-eqz p1, :cond_7

    iget-object p1, p0, LGS0;->o:Ljn0;

    if-eqz p1, :cond_7

    iget-object p1, p0, LGS0;->r:LfS0;

    if-ne p1, v1, :cond_7

    goto :goto_1

    :cond_7
    invoke-virtual {p0, v1}, LGS0;->e(LfS0;)Z

    move-result p1

    goto :goto_2

    :cond_8
    :goto_1
    const-string p1, "OneSignal: logger config unchanged"

    invoke-static {p1, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :goto_2
    if-eqz p1, :cond_9

    iput-object p2, p0, LGS0;->q:LZc1;

    :cond_9
    return-void

    :cond_a
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final b(LVn0;)V
    .locals 7

    const-string v0, "OneSignal: Failed to attach the event recorder to the live remote telemetry: "

    const-string v1, "OneSignal: Error detaching the replaced event recorder: "

    const-string v2, "OneSignal: event recorder handed over, remote telemetry is "

    iget-object v3, p0, LGS0;->i:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, LGS0;->p:LVn0;

    iput-object p1, p0, LGS0;->p:LVn0;

    iget-object v5, p0, LGS0;->o:Ljn0;

    if-nez v5, :cond_0

    const-string v6, "not live yet"

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    const-string v6, "already live"

    :goto_0
    invoke-virtual {v2, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v6, 0x0

    invoke-static {v2, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v5, :cond_1

    monitor-exit v3

    return-void

    :cond_1
    if-eqz v4, :cond_2

    if-eq v4, p1, :cond_2

    :try_start_1
    check-cast v4, Ldd1;

    invoke-virtual {v4, v5}, Ldd1;->c(Lhn0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v2

    :try_start_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_2
    :goto_1
    :try_start_3
    check-cast p1, Ldd1;

    invoke-virtual {p1, v5}, Ldd1;->a(Lhn0;)V

    const-string p1, "OneSignal: event recorder attached to the live remote telemetry"

    invoke-static {p1, v6}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    :try_start_4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_2
    monitor-exit v3

    return-void

    :goto_3
    monitor-exit v3

    throw p1
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final d()V
    .locals 4

    const-string v0, "OneSignal: Disabling logger module features"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_0
    iget-object v0, p0, LGS0;->n:LS9;

    iput-object v1, p0, LGS0;->n:LS9;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LS9;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error stopping logger ANR detector: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    :try_start_1
    iget-object v0, p0, LGS0;->m:LT9;

    iput-object v1, p0, LGS0;->m:LT9;

    if-eqz v0, :cond_2

    iget-boolean v2, v0, LT9;->e:Z

    if-nez v2, :cond_1

    iget-object v0, v0, LT9;->b:Lkn0;

    const-string v2, "AndroidLogCrashHandler: not initialized, nothing to unregister"

    check-cast v0, LU9;

    invoke-virtual {v0, v2}, LU9;->a(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v2, v0, LT9;->c:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-static {v2}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    iput-object v1, v0, LT9;->c:Ljava/lang/Thread$UncaughtExceptionHandler;

    const/4 v2, 0x0

    iput-boolean v2, v0, LT9;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error unregistering logger crash handler: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    :try_start_2
    iget-object v0, p0, LGS0;->p:LVn0;

    iget-object v2, p0, LGS0;->o:Ljn0;

    if-eqz v0, :cond_3

    if-eqz v2, :cond_3

    check-cast v0, Ldd1;

    invoke-virtual {v0, v2}, Ldd1;->c(Lhn0;)V

    const-string v0, "OneSignal: event recorder detached from the remote telemetry"

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error detaching the event recorder: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_3
    :goto_2
    :try_start_3
    iget-object v0, p0, LGS0;->o:Ljn0;

    iput-object v1, p0, LGS0;->o:Ljn0;

    iput-object v1, p0, LGS0;->r:LfS0;

    sget-object v2, LPS0;->a:LPS0;

    sget-object v3, LIS0;->i:LIS0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "shouldSend"

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v1, LPS0;->d:Ljn0;

    sput-object v3, LPS0;->e:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_4

    check-cast v0, LoS0;

    invoke-virtual {v0}, LoS0;->f()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "OneSignal: Error disabling logger logging: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public final e(LfS0;)Z
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: Enabling logger module features at level "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, LGS0;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "OneSignal: Failed to start logger crash handler: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v3, v2}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    move v2, v0

    :goto_0
    :try_start_1
    invoke-virtual {p0}, LGS0;->g()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "OneSignal: Failed to start logger ANR detector: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v3, v2}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    move v2, v0

    :goto_1
    :try_start_2
    iget-object v3, p0, LGS0;->o:Ljn0;

    if-eqz v3, :cond_0

    iget-object v3, p0, LGS0;->r:LfS0;

    if-eq v3, p1, :cond_1

    goto :goto_2

    :catchall_2
    move-exception p1

    goto :goto_3

    :cond_0
    :goto_2
    invoke-virtual {p0, p1}, LGS0;->j(LfS0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :cond_1
    move v0, v2

    goto :goto_4

    :goto_3
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Failed to start logger logging: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v2, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_4
    if-nez v0, :cond_2

    const-string p1, "OneSignal: Some logger features did not start; will retry on the next config refresh"

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    return v0
.end method

.method public final f()Lln0;
    .locals 1

    iget-object v0, p0, LGS0;->j:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lln0;

    return-object v0
.end method

.method public final g()V
    .locals 4

    iget-object v0, p0, LGS0;->n:LS9;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LGS0;->f()Lln0;

    move-result-object v0

    iget-object v1, p0, LGS0;->l:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lfn0;

    iget-object v2, p0, LGS0;->d:Lkn0;

    iget-object v3, p0, LGS0;->g:LHe0;

    invoke-interface {v3, v0, v1, v2}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldn0;

    :try_start_0
    move-object v1, v0

    check-cast v1, LS9;

    invoke-virtual {v1}, LS9;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v1, p0, LGS0;->n:LS9;

    const-string v0, "OneSignal: logger ANR detector started"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    check-cast v0, LS9;

    invoke-virtual {v0}, LS9;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error unwinding a partially started logger ANR detector: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 2

    check-cast p1, LoD;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "HYDRATE"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, Lid1;->a:Lid1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-boolean p2, Lid1;->b:Z

    if-nez p2, :cond_1

    :goto_0
    return-void

    :cond_1
    :try_start_0
    new-instance p2, LZc1;

    invoke-virtual {p1}, LoD;->getRemoteLoggingParams()LFG1;

    move-result-object v0

    invoke-virtual {v0}, LFG1;->isEnabled()Z

    move-result v0

    invoke-virtual {p1}, LoD;->getRemoteLoggingParams()LFG1;

    move-result-object p1

    invoke-virtual {p1}, LFG1;->getLogLevel()LfS0;

    move-result-object p1

    invoke-direct {p2, v0, p1}, LZc1;-><init>(ZLfS0;)V

    iget-object p1, p0, LGS0;->i:Ljava/lang/Object;

    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v0, Lbd1;->a:Lbd1;

    iget-object v1, p0, LGS0;->q:LZc1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, p2}, Lbd1;->a(LZc1;LZc1;)Lad1;

    move-result-object v0

    invoke-virtual {p0, v0, p2}, LGS0;->a(Lad1;LZc1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception p2

    monitor-exit p1

    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "OneSignal: Failed to refresh logger module from remote config: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2, p1}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final i()V
    .locals 4

    iget-object v0, p0, LGS0;->m:LT9;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LGS0;->f:LHe0;

    invoke-virtual {p0}, LGS0;->f()Lln0;

    move-result-object v1

    iget-object v2, p0, LGS0;->l:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lfn0;

    iget-object v3, p0, LGS0;->d:Lkn0;

    invoke-interface {v0, v1, v2, v3}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT9;

    const/4 v1, 0x0

    :try_start_0
    iget-boolean v2, v0, LT9;->e:Z

    if-eqz v2, :cond_1

    iget-object v2, v0, LT9;->b:Lkn0;

    const-string v3, "AndroidLogCrashHandler already initialized, skipping"

    check-cast v2, LU9;

    invoke-virtual {v2, v3}, LU9;->d(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v2

    iput-object v2, v0, LT9;->c:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    const/4 v2, 0x1

    iput-boolean v2, v0, LT9;->e:Z

    iget-object v2, v0, LT9;->b:Lkn0;

    const-string v3, "AndroidLogCrashHandler: registered as default uncaught exception handler"

    check-cast v2, LU9;

    invoke-virtual {v2, v3}, LU9;->c(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    iput-object v0, p0, LGS0;->m:LT9;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "OneSignal: logger crash handler initialized \u2014 logs at: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LGS0;->f()Lln0;

    move-result-object v2

    check-cast v2, LKS0;

    iget-object v2, v2, LKS0;->u:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v2

    :try_start_1
    iget-boolean v3, v0, LT9;->e:Z

    if-nez v3, :cond_2

    iget-object v0, v0, LT9;->b:Lkn0;

    const-string v1, "AndroidLogCrashHandler: not initialized, nothing to unregister"

    check-cast v0, LU9;

    invoke-virtual {v0, v1}, LU9;->a(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object v3, v0, LT9;->c:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-static {v3}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    iput-object v1, v0, LT9;->c:Ljava/lang/Thread$UncaughtExceptionHandler;

    const/4 v1, 0x0

    iput-boolean v1, v0, LT9;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error unwinding a partially initialized logger crash handler: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :goto_1
    throw v2
.end method

.method public final j(LfS0;)V
    .locals 5

    const-string v0, "OneSignal: event recorder attached to the remote telemetry at level "

    iget-object v1, p0, LGS0;->h:Lkotlin/jvm/functions/Function2;

    invoke-virtual {p0}, LGS0;->f()Lln0;

    move-result-object v2

    iget-object v3, p0, LGS0;->k:LYe1;

    invoke-interface {v1, v2, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljn0;

    new-instance v2, LJS0;

    invoke-direct {v2, p1}, LJS0;-><init>(LfS0;)V

    iget-object v3, p0, LGS0;->o:Ljn0;

    iput-object v1, p0, LGS0;->o:Ljn0;

    iput-object p1, p0, LGS0;->r:LfS0;

    sget-object v4, LPS0;->a:LPS0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v1, LPS0;->d:Ljn0;

    sput-object v2, LPS0;->e:Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    :try_start_0
    iget-object v4, p0, LGS0;->p:LVn0;

    if-eqz v4, :cond_0

    check-cast v4, Ldd1;

    invoke-virtual {v4, v1}, Ldd1;->a(Lhn0;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "OneSignal: Failed to attach the event recorder: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    if-eqz v3, :cond_1

    :try_start_1
    check-cast v3, LoS0;

    invoke-virtual {v3}, LoS0;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "OneSignal: Error shutting down previous logger telemetry: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    :cond_1
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: logger module logging active at level "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
