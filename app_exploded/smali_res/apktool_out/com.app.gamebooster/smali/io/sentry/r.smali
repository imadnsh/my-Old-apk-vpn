.class public final Lio/sentry/r;
.super Ljava/util/TimerTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lio/sentry/t;


# direct methods
.method public constructor <init>(Lio/sentry/t;Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/r;->b:Lio/sentry/t;

    iput-object p2, p0, Lio/sentry/r;->a:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v0, p0, Lio/sentry/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    new-instance v0, Lio/sentry/r1;

    iget-object v1, p0, Lio/sentry/r;->b:Lio/sentry/t;

    iget-object v1, v1, Lio/sentry/t;->g:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/b2;->d()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lio/sentry/r1;-><init>(J)V

    iget-object v1, p0, Lio/sentry/r;->b:Lio/sentry/t;

    iget-object v1, v1, Lio/sentry/t;->d:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/d0;

    invoke-interface {v2, v0}, Lio/sentry/d0;->b(Lio/sentry/r1;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lio/sentry/r;->b:Lio/sentry/t;

    iget-object v1, v1, Lio/sentry/t;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/s;

    iget-wide v3, v0, Lio/sentry/r1;->g:J

    iget-object v5, v2, Lio/sentry/s;->a:Ljava/util/ArrayList;

    monitor-enter v5

    :try_start_0
    iget-object v6, v2, Lio/sentry/s;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v5, v2, Lio/sentry/s;->b:Lio/sentry/r0;

    if-eqz v5, :cond_1

    iget-wide v5, v2, Lio/sentry/s;->c:J

    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v8, 0x7530

    invoke-virtual {v7, v8, v9}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v7

    add-long/2addr v7, v5

    cmp-long v3, v3, v7

    if-lez v3, :cond_1

    iget-object v2, v2, Lio/sentry/s;->b:Lio/sentry/r0;

    if-eqz v2, :cond_1

    iget-object v3, p0, Lio/sentry/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_2
    iget-object v0, p0, Lio/sentry/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/r0;

    iget-object v2, p0, Lio/sentry/r;->b:Lio/sentry/t;

    invoke-virtual {v2, v1}, Lio/sentry/t;->e(Lio/sentry/r0;)Ljava/util/List;

    goto :goto_2

    :cond_3
    return-void
.end method
