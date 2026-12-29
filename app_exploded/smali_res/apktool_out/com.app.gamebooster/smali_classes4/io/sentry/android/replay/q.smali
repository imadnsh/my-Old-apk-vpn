.class public final Lio/sentry/android/replay/q;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lio/sentry/android/replay/ReplayIntegration;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/ReplayIntegration;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/q;->i:I

    iput-object p1, p0, Lio/sentry/android/replay/q;->j:Lio/sentry/android/replay/ReplayIntegration;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lio/sentry/android/replay/q;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lio/sentry/N;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lio/sentry/N;-><init>(I)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    new-instance v1, Lio/sentry/android/replay/util/e;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, Lio/sentry/android/replay/q;->j:Lio/sentry/android/replay/ReplayIntegration;

    iget-object v2, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v2, :cond_0

    invoke-direct {v1, v0, v2}, Lio/sentry/android/replay/util/e;-><init>(Ljava/util/concurrent/ScheduledExecutorService;Lio/sentry/android/core/SentryAndroidOptions;)V

    return-object v1

    :cond_0
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_0
    new-instance v0, Lio/sentry/N;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/N;-><init>(I)V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    new-instance v1, Lio/sentry/android/replay/util/e;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, Lio/sentry/android/replay/q;->j:Lio/sentry/android/replay/ReplayIntegration;

    iget-object v2, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v2, :cond_1

    invoke-direct {v1, v0, v2}, Lio/sentry/android/replay/util/e;-><init>(Ljava/util/concurrent/ScheduledExecutorService;Lio/sentry/android/core/SentryAndroidOptions;)V

    return-object v1

    :cond_1
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
