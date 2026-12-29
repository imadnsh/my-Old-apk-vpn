.class public final synthetic Lio/sentry/cache/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/cache/g;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/cache/g;I)V
    .locals 0

    iput p2, p0, Lio/sentry/cache/f;->a:I

    iput-object p1, p0, Lio/sentry/cache/f;->b:Lio/sentry/cache/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget v0, p0, Lio/sentry/cache/f;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/cache/f;->b:Lio/sentry/cache/g;

    iget-object v1, v0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v2, v0, Lio/sentry/cache/g;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    sget-object v6, Lio/sentry/cache/g;->g:Ljava/lang/Object;

    if-ne v5, v6, :cond_1

    invoke-virtual {v0, v4}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const-string v6, ".scope-cache"

    invoke-static {v1, v5, v6, v4}, Lio/sentry/cache/a;->d(Lio/sentry/U2;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v2, v0, Lio/sentry/cache/g;->b:Lio/sentry/util/f;

    invoke-virtual {v2}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/cache/tape/f;

    const/4 v3, 0x0

    :goto_1
    iget-object v4, v0, Lio/sentry/cache/g;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_4

    :try_start_0
    sget-object v5, Lio/sentry/cache/g;->h:Ljava/lang/Object;

    if-ne v4, v5, :cond_3

    invoke-virtual {v2}, Lio/sentry/cache/tape/f;->clear()V

    goto :goto_2

    :catch_0
    move-exception v4

    goto :goto_3

    :cond_3
    check-cast v4, Lio/sentry/g;

    invoke-virtual {v2, v4}, Lio/sentry/cache/tape/f;->h0(Ljava/lang/Comparable;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_2
    const/4 v3, 0x1

    goto :goto_1

    :goto_3
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v7, "Failed to apply breadcrumb change to file queue"

    invoke-interface {v5, v6, v7, v4}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_4
    if-eqz v3, :cond_5

    :try_start_1
    invoke-virtual {v2}, Lio/sentry/cache/tape/f;->k0()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :catch_1
    move-exception v0

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to sync breadcrumbs file queue"

    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_4
    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/cache/f;->b:Lio/sentry/cache/g;

    iget-object v1, v0, Lio/sentry/cache/g;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iget-object v2, v0, Lio/sentry/cache/g;->c:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v3, v0, Lio/sentry/cache/g;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    :try_start_2
    new-instance v5, Lio/sentry/cache/f;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v6}, Lio/sentry/cache/f;-><init>(Lio/sentry/cache/g;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v5}, Lio/sentry/cache/f;->run()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v5

    :try_start_4
    iget-object v6, v0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v8, "Serialization task failed"

    invoke-interface {v6, v7, v8, v5}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_5
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    :cond_6
    invoke-virtual {v0}, Lio/sentry/cache/g;->s()V

    :cond_7
    return-void

    :catchall_1
    move-exception v5

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9

    :cond_8
    invoke-virtual {v0}, Lio/sentry/cache/g;->s()V

    :cond_9
    throw v5

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
