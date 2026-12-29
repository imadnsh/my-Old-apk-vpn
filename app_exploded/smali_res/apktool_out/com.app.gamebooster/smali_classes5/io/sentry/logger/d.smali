.class public Lio/sentry/logger/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/logger/b;


# instance fields
.field public final a:Lio/sentry/android/core/SentryAndroidOptions;

.field public final b:LjG0;

.field public final c:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public final d:Lio/sentry/m2;

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile f:Z

.field public final g:Lio/sentry/W1;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V
    .locals 3

    new-instance v0, Lio/sentry/m2;

    invoke-direct {v0, p1}, Lio/sentry/m2;-><init>(Lio/sentry/U2;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/logger/d;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-boolean v2, p0, Lio/sentry/logger/d;->f:Z

    new-instance v1, Lio/sentry/W1;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lio/sentry/W1;-><init>(I)V

    iput-object v1, p0, Lio/sentry/logger/d;->g:Lio/sentry/W1;

    iput-object p1, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    iput-object p2, p0, Lio/sentry/logger/d;->b:LjG0;

    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object p1, p0, Lio/sentry/logger/d;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iput-object v0, p0, Lio/sentry/logger/d;->d:Lio/sentry/m2;

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 3

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lio/sentry/logger/d;->f(Z)V

    :try_start_0
    iget-object v1, p0, Lio/sentry/logger/d;->g:Lio/sentry/W1;

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/transport/q;

    invoke-virtual {v2, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide p1

    invoke-virtual {v1, v0, p1, p2}, Ljava/util/concurrent/locks/AbstractQueuedSynchronizer;->tryAcquireSharedNanos(IJ)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    iget-object p2, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Failed to flush log events"

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method

.method public b(Z)V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lio/sentry/logger/d;->f:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0, v0}, Lio/sentry/logger/d;->f(Z)V

    iget-object p1, p0, Lio/sentry/logger/d;->d:Lio/sentry/m2;

    new-instance v0, Lio/sentry/android/core/t;

    const/16 v1, 0xe

    invoke-direct {v0, p0, v1}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Lio/sentry/m2;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void

    :cond_0
    iget-object p1, p0, Lio/sentry/logger/d;->d:Lio/sentry/m2;

    iget-object v0, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lio/sentry/m2;->b(J)V

    :goto_0
    iget-object p1, p0, Lio/sentry/logger/d;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lio/sentry/logger/d;->c()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    :cond_0
    iget-object v2, p0, Lio/sentry/logger/d;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/v2;

    if-eqz v3, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lt v2, v1, :cond_0

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, Lio/sentry/w2;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lio/sentry/w2;-><init>(Ljava/lang/Object;I)V

    iget-object v3, p0, Lio/sentry/logger/d;->b:LjG0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {v3, v1}, LjG0;->p(Lio/sentry/w2;)Lio/sentry/internal/debugmeta/c;

    move-result-object v1

    const/4 v4, 0x0

    invoke-virtual {v3, v1, v4}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    iget-object v3, v3, LjG0;->b:Ljava/lang/Object;

    check-cast v3, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Capturing logs failed."

    new-array v6, v2, [Ljava/lang/Object;

    invoke-interface {v3, v4, v1, v5, v6}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v2, v1, :cond_3

    iget-object v1, p0, Lio/sentry/logger/d;->g:Lio/sentry/W1;

    iget-object v1, v1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/transport/q;

    sget v3, Lio/sentry/transport/q;->a:I

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/util/concurrent/locks/AbstractQueuedSynchronizer;->releaseShared(I)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final d(Lio/sentry/v2;)V
    .locals 4

    iget-boolean v0, p0, Lio/sentry/logger/d;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/sentry/logger/d;->g:Lio/sentry/W1;

    iget-object v0, v0, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/q;

    invoke-static {v0}, Lio/sentry/transport/q;->a(Lio/sentry/transport/q;)I

    move-result v0

    const/16 v1, 0x3e8

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v0

    sget-object v1, Lio/sentry/clientreport/d;->QUEUE_OVERFLOW:Lio/sentry/clientreport/d;

    sget-object v2, Lio/sentry/p;->LogItem:Lio/sentry/p;

    invoke-interface {v0, v1, v2}, Lio/sentry/clientreport/f;->a(Lio/sentry/clientreport/d;Lio/sentry/p;)V

    iget-object v0, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v0

    iget-object v2, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    invoke-static {v0, v2, p1}, Lio/sentry/util/d;->b(Lio/sentry/n0;Lio/sentry/ILogger;Lio/sentry/M0;)J

    move-result-wide v2

    iget-object p1, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object p1

    sget-object v0, Lio/sentry/p;->LogByte:Lio/sentry/p;

    invoke-interface {p1, v1, v0, v2, v3}, Lio/sentry/clientreport/f;->g(Lio/sentry/clientreport/d;Lio/sentry/p;J)V

    return-void

    :cond_1
    iget-object v0, p0, Lio/sentry/logger/d;->g:Lio/sentry/W1;

    iget-object v0, v0, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/q;

    invoke-static {v0}, Lio/sentry/transport/q;->b(Lio/sentry/transport/q;)V

    iget-object v0, p0, Lio/sentry/logger/d;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->offer(Ljava/lang/Object;)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lio/sentry/logger/d;->f(Z)V

    return-void
.end method

.method public final f(Z)V
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, Lio/sentry/logger/d;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    if-eqz p1, :cond_0

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2, v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    move p1, v1

    goto :goto_1

    :cond_2
    const/16 p1, 0x1388

    :goto_1
    :try_start_0
    iget-object v0, p0, Lio/sentry/logger/d;->d:Lio/sentry/m2;

    new-instance v3, Lio/sentry/R0;

    const/16 v4, 0x8

    invoke-direct {v3, p0, v4}, Lio/sentry/R0;-><init>(Ljava/lang/Object;I)V

    int-to-long v4, p1

    invoke-virtual {v0, v4, v5, v3}, Lio/sentry/m2;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Logs batch processor flush task rejected"

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
