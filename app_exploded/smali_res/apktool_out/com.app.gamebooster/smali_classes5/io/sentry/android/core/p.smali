.class public final Lio/sentry/android/core/p;
.super LXx2;
.source "SourceFile"

# interfaces
.implements Lio/sentry/android/core/F;


# virtual methods
.method public final b(Z)V
    .locals 1

    sget-object v0, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    invoke-virtual {v0, p0}, Lio/sentry/android/core/I;->h(Lio/sentry/android/core/F;)V

    invoke-super {p0, p1}, LXx2;->b(Z)V

    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 5

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v1

    new-instance v2, Lio/sentry/android/core/m;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, Lio/sentry/android/core/m;-><init>(Lio/sentry/android/core/F;I)V

    invoke-interface {v1, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "Failed to submit metrics flush in onBackground()"

    invoke-interface {v0, v2, v1, v4, v3}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
