.class public final synthetic Lio/sentry/android/core/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/q0;

.field public final synthetic b:Lio/sentry/protocol/w;

.field public final synthetic c:Lio/sentry/protocol/w;

.field public final synthetic d:Lio/sentry/android/core/internal/profiling/a;

.field public final synthetic e:Ljava/util/HashMap;

.field public final synthetic f:Lio/sentry/b2;

.field public final synthetic g:Z

.field public final synthetic h:Lio/sentry/h0;

.field public final synthetic i:Lio/sentry/U2;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/q0;Lio/sentry/protocol/w;Lio/sentry/protocol/w;Lio/sentry/android/core/internal/profiling/a;Ljava/util/HashMap;Lio/sentry/b2;ZLio/sentry/h0;Lio/sentry/U2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/n0;->a:Lio/sentry/android/core/q0;

    iput-object p2, p0, Lio/sentry/android/core/n0;->b:Lio/sentry/protocol/w;

    iput-object p3, p0, Lio/sentry/android/core/n0;->c:Lio/sentry/protocol/w;

    iput-object p4, p0, Lio/sentry/android/core/n0;->d:Lio/sentry/android/core/internal/profiling/a;

    iput-object p5, p0, Lio/sentry/android/core/n0;->e:Ljava/util/HashMap;

    iput-object p6, p0, Lio/sentry/android/core/n0;->f:Lio/sentry/b2;

    iput-boolean p7, p0, Lio/sentry/android/core/n0;->g:Z

    iput-object p8, p0, Lio/sentry/android/core/n0;->h:Lio/sentry/h0;

    iput-object p9, p0, Lio/sentry/android/core/n0;->i:Lio/sentry/U2;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 13

    move-object v4, p1

    check-cast v4, Ljava/io/File;

    iget-object v6, p0, Lio/sentry/android/core/n0;->a:Lio/sentry/android/core/q0;

    iget-object p1, v6, Lio/sentry/android/core/q0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v11, v6, Lio/sentry/android/core/q0;->a:Lio/sentry/ILogger;

    iget-object v0, p0, Lio/sentry/android/core/n0;->d:Lio/sentry/android/core/internal/profiling/a;

    if-eqz v0, :cond_1

    if-eqz v4, :cond_0

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, Lio/sentry/profiling/c;->RECORDED:Lio/sentry/profiling/c;

    goto :goto_0

    :cond_0
    sget-object v1, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;

    :goto_0
    invoke-virtual {v0, v1}, Lio/sentry/android/core/internal/profiling/a;->a(Lio/sentry/profiling/c;)V

    :cond_1
    const/4 v12, 0x0

    if-nez v4, :cond_2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "An error occurred while collecting a profile chunk, and it won\'t be sent."

    new-array v2, v12, [Ljava/lang/Object;

    invoke-interface {v11, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    new-instance v0, Lio/sentry/t1;

    iget-object v1, p0, Lio/sentry/android/core/n0;->b:Lio/sentry/protocol/w;

    iget-object v2, p0, Lio/sentry/android/core/n0;->c:Lio/sentry/protocol/w;

    iget-object v3, p0, Lio/sentry/android/core/n0;->e:Ljava/util/HashMap;

    iget-object v5, p0, Lio/sentry/android/core/n0;->f:Lio/sentry/b2;

    invoke-direct/range {v0 .. v5}, Lio/sentry/t1;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/util/Map;Ljava/io/File;Lio/sentry/b2;)V

    const-string v1, "application/x-perfetto-trace"

    iput-object v1, v0, Lio/sentry/t1;->g:Ljava/lang/String;

    new-instance v5, Lio/sentry/android/core/o0;

    const/4 v10, 0x0

    iget-object v7, p0, Lio/sentry/android/core/n0;->h:Lio/sentry/h0;

    iget-object v9, p0, Lio/sentry/android/core/n0;->i:Lio/sentry/U2;

    move-object v8, v0

    invoke-direct/range {v5 .. v10}, Lio/sentry/android/core/o0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "SentryExecutorServiceThreadFactory"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v5}, Lio/sentry/android/core/o0;->run()V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_3
    iget-object v0, v6, Lio/sentry/android/core/q0;->b:Lio/sentry/android/core/q;

    iget-object v0, v0, Lio/sentry/android/core/q;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v0

    invoke-interface {v0, v5}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Failed to send profile chunk."

    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    iget-boolean v0, p0, Lio/sentry/android/core/n0;->g:Z

    if-eqz v0, :cond_6

    iget-object v1, v6, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_1
    iget-boolean v0, v6, Lio/sentry/android/core/q0;->f:Z

    if-nez v0, :cond_5

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p1

    if-nez p1, :cond_5

    iget-boolean p1, v6, Lio/sentry/android/core/q0;->o:Z

    if-eqz p1, :cond_4

    goto :goto_3

    :cond_4
    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "Profile chunk finished. Starting a new one."

    new-array v2, v12, [Ljava/lang/Object;

    invoke-interface {v11, p1, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v6}, Lio/sentry/android/core/q0;->j()V

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_5

    :cond_5
    :goto_3
    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping."

    new-array v2, v12, [Ljava/lang/Object;

    invoke-interface {v11, p1, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_4
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    goto :goto_7

    :goto_5
    :try_start_2
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_6
    throw p1

    :cond_6
    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "Profile chunk finished."

    new-array v1, v12, [Ljava/lang/Object;

    invoke-interface {v11, p1, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_7
    return-void
.end method
