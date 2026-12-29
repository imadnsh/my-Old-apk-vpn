.class public final LRu2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LSu2;LnS1;Ljava/util/UUID;Lvc0;Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRu2;->a:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRu2;->f:Ljava/lang/Object;

    iput-object p2, p0, LRu2;->b:Ljava/lang/Object;

    iput-object p3, p0, LRu2;->c:Ljava/lang/Object;

    iput-object p4, p0, LRu2;->d:Ljava/lang/Object;

    iput-object p5, p0, LRu2;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/W1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRu2;->a:I

    const-string v0, "mainLooperHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LRu2;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LRu2;->c:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LRu2;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LwB2;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LRu2;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRu2;->b:Ljava/lang/Object;

    iput-object p2, p0, LRu2;->c:Ljava/lang/Object;

    iput-object p3, p0, LRu2;->d:Ljava/lang/Object;

    iput-object p4, p0, LRu2;->e:Ljava/lang/Object;

    iput-object p5, p0, LRu2;->f:Ljava/lang/Object;

    return-void
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, LRu2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRu2;->b:Ljava/lang/Object;

    check-cast v0, LwB2;

    iget-object v0, v0, LwB2;->g:LGL1;

    invoke-virtual {v0}, LGL1;->d()V

    iget-object v0, p0, LRu2;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LRu2;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LRu2;->c:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, LRu2;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/Map;

    invoke-static {v0, v1, v3}, LXo2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v2, v0, v1}, LRu2;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LRu2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v1, p0, LRu2;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v1

    iget-boolean v1, v1, Lio/sentry/Y2;->o:Z

    if-eqz v1, :cond_6

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Not capturing frames, recording is not running."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v1

    iget-boolean v1, v1, Lio/sentry/Y2;->o:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Capturing a frame."

    new-array v5, v2, [Ljava/lang/Object;

    invoke-interface {v1, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p0, LRu2;->d:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/x;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lio/sentry/android/replay/x;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to capture a frame"

    invoke-interface {v3, v4, v5, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v1

    iget-boolean v1, v1, Lio/sentry/Y2;->o:Z

    const/4 v3, 0x1

    if-eqz v1, :cond_4

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Posting the capture runnable again, frame rate is "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, p0, LRu2;->e:Ljava/lang/Object;

    check-cast v6, Lio/sentry/android/replay/y;

    if-eqz v6, :cond_3

    iget v6, v6, Lio/sentry/android/replay/y;->e:I

    goto :goto_3

    :cond_3
    move v6, v3

    :goto_3
    const-string v7, " fps."

    invoke-static {v6, v7, v5}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Object;

    invoke-interface {v1, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4
    iget-object v1, p0, LRu2;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/W1;

    iget-object v4, p0, LRu2;->e:Ljava/lang/Object;

    check-cast v4, Lio/sentry/android/replay/y;

    if-eqz v4, :cond_5

    iget v3, v4, Lio/sentry/android/replay/y;->e:I

    :cond_5
    int-to-long v3, v3

    const-wide/16 v5, 0x3e8

    div-long/2addr v5, v3

    iget-object v1, v1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    invoke-virtual {v1, p0, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    move-result v1

    if-nez v1, :cond_6

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to post the capture runnable, main looper is shutting down."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_6
    :goto_4
    return-void

    :pswitch_1
    :try_start_1
    iget-object v0, p0, LRu2;->b:Ljava/lang/Object;

    check-cast v0, LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    instance-of v0, v0, LD0;

    if-nez v0, :cond_8

    iget-object v0, p0, LRu2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LRu2;->f:Ljava/lang/Object;

    check-cast v1, LSu2;

    iget-object v1, v1, LSu2;->c:Lqv2;

    check-cast v1, Lsv2;

    invoke-virtual {v1, v0}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v1

    if-eqz v1, :cond_7

    iget-object v2, v1, Lpv2;->b:LVu2;

    invoke-virtual {v2}, LVu2;->a()Z

    move-result v2

    if-nez v2, :cond_7

    iget-object v2, p0, LRu2;->f:Ljava/lang/Object;

    check-cast v2, LSu2;

    iget-object v2, v2, LSu2;->b:Lxc0;

    iget-object v3, p0, LRu2;->d:Ljava/lang/Object;

    check-cast v3, Lvc0;

    check-cast v2, Lrs1;

    invoke-virtual {v2, v0, v3}, Lrs1;->h(Ljava/lang/String;Lvc0;)V

    iget-object v0, p0, LRu2;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v1}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v1

    iget-object v2, p0, LRu2;->d:Ljava/lang/Object;

    check-cast v2, Lvc0;

    invoke-static {v0, v1, v2}, LF42;->b(Landroid/content/Context;LTu2;Lvc0;)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, LRu2;->e:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_6

    :cond_7
    const-string v0, "Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8
    :goto_5
    iget-object v0, p0, LRu2;->b:Ljava/lang/Object;

    check-cast v0, LnS1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LnS1;->h(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :goto_6
    iget-object v1, p0, LRu2;->b:Ljava/lang/Object;

    check-cast v1, LnS1;

    invoke-virtual {v1, v0}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_7
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
