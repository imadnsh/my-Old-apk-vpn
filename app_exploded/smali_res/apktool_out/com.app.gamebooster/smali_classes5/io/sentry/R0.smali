.class public final Lio/sentry/R0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lio/sentry/R0;->a:I

    iput-object p1, p0, Lio/sentry/R0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Lio/sentry/R0;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, Lio/sentry/R0;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    move-object v0, v2

    check-cast v0, LXx2;

    iget-object v2, v0, LXx2;->c:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, Ljava/util/concurrent/ConcurrentLinkedQueue;

    :cond_0
    invoke-virtual {v0}, LXx2;->I()V

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I

    move-result v2

    const/16 v4, 0x3e8

    if-ge v2, v4, :cond_0

    iget-object v2, v0, LXx2;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LXx2;->Z(Z)V

    :cond_1
    return-void

    :pswitch_0
    move-object v0, v2

    check-cast v0, Lio/sentry/logger/d;

    iget-object v3, v0, Lio/sentry/logger/d;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    :cond_2
    invoke-virtual {v0}, Lio/sentry/logger/d;->c()V

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I

    move-result v2

    const/16 v4, 0x64

    if-ge v2, v4, :cond_2

    iget-object v2, v0, Lio/sentry/logger/d;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v0, v1}, Lio/sentry/logger/d;->f(Z)V

    :cond_3
    return-void

    :pswitch_1
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_2
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_3
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_4
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_5
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_6
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_7
    check-cast v2, Lio/sentry/android/replay/capture/a;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_8
    check-cast v2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "Cache dir is not set, not moving the previous session."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-virtual {v2}, Lio/sentry/U2;->getEnvelopeDiskCache()Lio/sentry/cache/d;

    move-result-object v1

    instance-of v2, v1, Lio/sentry/cache/c;

    if-eqz v2, :cond_5

    sget-object v2, Lio/sentry/cache/c;->i:Ljava/nio/charset/Charset;

    new-instance v2, Ljava/io/File;

    const-string v3, "session.json"

    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Ljava/io/File;

    const-string v4, "previous_session.json"

    invoke-direct {v3, v0, v4}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v1, Lio/sentry/cache/c;

    invoke-virtual {v1, v2, v3}, Lio/sentry/cache/c;->d(Ljava/io/File;Ljava/io/File;)V

    iget-object v0, v1, Lio/sentry/cache/c;->e:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    :cond_5
    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
