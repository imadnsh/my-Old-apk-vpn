.class public final Lio/sentry/android/core/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/android/core/F;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicLong;

.field public final b:J

.field public c:Ljava/util/concurrent/Future;

.field public final d:Lio/sentry/util/a;

.field public final e:Lio/sentry/M1;

.field public final f:Z

.field public final g:Z

.field public final h:Lio/sentry/transport/d;


# direct methods
.method public constructor <init>(JZZ)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lio/sentry/android/core/h0;->a:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/h0;->d:Lio/sentry/util/a;

    iput-wide p1, p0, Lio/sentry/android/core/h0;->b:J

    iput-boolean p3, p0, Lio/sentry/android/core/h0;->f:Z

    iput-boolean p4, p0, Lio/sentry/android/core/h0;->g:Z

    sget-object p1, Lio/sentry/M1;->a:Lio/sentry/M1;

    iput-object p1, p0, Lio/sentry/android/core/h0;->e:Lio/sentry/M1;

    sget-object p1, Lio/sentry/transport/d;->a:Lio/sentry/transport/d;

    iput-object p1, p0, Lio/sentry/android/core/h0;->h:Lio/sentry/transport/d;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 2

    iget-boolean v0, p0, Lio/sentry/android/core/h0;->g:Z

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/g;

    invoke-direct {v0}, Lio/sentry/g;-><init>()V

    const-string v1, "navigation"

    iput-object v1, v0, Lio/sentry/g;->e:Ljava/lang/String;

    const-string v1, "state"

    invoke-virtual {v0, p1, v1}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "app.lifecycle"

    iput-object p1, v0, Lio/sentry/g;->g:Ljava/lang/String;

    sget-object p1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    iput-object p1, v0, Lio/sentry/g;->i:Lio/sentry/t2;

    iget-object p1, p0, Lio/sentry/android/core/h0;->e:Lio/sentry/M1;

    invoke-virtual {p1, v0}, Lio/sentry/M1;->e(Lio/sentry/g;)V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/h0;->d:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/h0;->c:Ljava/util/concurrent/Future;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    const/4 v1, 0x0

    iput-object v1, p0, Lio/sentry/android/core/h0;->c:Ljava/util/concurrent/Future;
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

.method public final e()V
    .locals 8

    invoke-virtual {p0}, Lio/sentry/android/core/h0;->b()V

    iget-object v0, p0, Lio/sentry/android/core/h0;->h:Lio/sentry/transport/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    new-instance v2, Lcl2;

    const/16 v3, 0x12

    invoke-direct {v2, p0, v3}, Lcl2;-><init>(Ljava/lang/Object;I)V

    iget-object v3, p0, Lio/sentry/android/core/h0;->e:Lio/sentry/M1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    iget-object v2, p0, Lio/sentry/android/core/h0;->a:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v4

    const-wide/16 v6, 0x0

    cmp-long v6, v4, v6

    if-eqz v6, :cond_1

    iget-wide v6, p0, Lio/sentry/android/core/h0;->b:J

    add-long/2addr v4, v6

    cmp-long v4, v4, v0

    if-gtz v4, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v4, 0x1

    :goto_1
    if-eqz v4, :cond_2

    iget-boolean v5, p0, Lio/sentry/android/core/h0;->f:Z

    if-eqz v5, :cond_2

    invoke-virtual {v3}, Lio/sentry/M1;->s()V

    :cond_2
    invoke-virtual {v3}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v3

    invoke-virtual {v3}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v3

    invoke-interface {v3, v4}, Lio/sentry/A1;->c(Z)V

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    const-string v0, "foreground"

    invoke-virtual {p0, v0}, Lio/sentry/android/core/h0;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final g()V
    .locals 6

    iget-object v0, p0, Lio/sentry/android/core/h0;->h:Lio/sentry/transport/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lio/sentry/android/core/h0;->a:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    iget-object v0, p0, Lio/sentry/android/core/h0;->e:Lio/sentry/M1;

    invoke-virtual {v0}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/A1;->g()V

    iget-object v1, p0, Lio/sentry/android/core/h0;->d:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {p0}, Lio/sentry/android/core/h0;->b()V

    new-instance v2, Lio/sentry/android/core/t;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v3

    invoke-virtual {v3}, Lio/sentry/U2;->getTimerExecutorService()Lio/sentry/l0;

    move-result-object v3

    iget-wide v4, p0, Lio/sentry/android/core/h0;->b:J

    invoke-interface {v3, v4, v5, v2}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v3

    iput-object v3, p0, Lio/sentry/android/core/h0;->c:Ljava/util/concurrent/Future;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v3

    :try_start_2
    invoke-virtual {v0}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Failed to schedule end of session. Ending it now."

    invoke-interface {v0, v4, v5, v3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v2}, Lio/sentry/android/core/t;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_0
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    const-string v0, "background"

    invoke-virtual {p0, v0}, Lio/sentry/android/core/h0;->a(Ljava/lang/String;)V

    return-void

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v0
.end method
