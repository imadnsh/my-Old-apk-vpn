.class public final synthetic Lio/sentry/android/core/internal/util/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lio/sentry/android/core/internal/util/j;->a:I

    iput-object p2, p0, Lio/sentry/android/core/internal/util/j;->b:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/internal/util/j;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 10

    iget v0, p0, Lio/sentry/android/core/internal/util/j;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/internal/util/j;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lio/sentry/android/core/internal/util/j;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-static {v0, v1, p1}, Lcom/vungle/ads/internal/util/j;->a(Lkotlin/jvm/functions/Function1;Landroid/graphics/Bitmap;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/internal/util/j;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LMR;

    iget-object v0, p0, Lio/sentry/android/core/internal/util/j;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroid/view/View;

    const-string v0, "getSessionReplay(...)"

    iget-object v1, v2, LMR;->m:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v4, v2, LMR;->i:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v5, v2, LMR;->l:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v6, v2, LMR;->b:Ljava/lang/Object;

    move-object v7, v6

    check-cast v7, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const/4 v6, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "PixelCopyStrategy is closed, ignoring capture result"

    new-array v3, v6, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v2}, LMR;->j()V

    goto/16 :goto_3

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v3, "Failed to capture replay recording: %d"

    invoke-interface {v0, v1, v3, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v2}, LMR;->j()V

    goto/16 :goto_3

    :cond_1
    iget-object p1, v2, LMR;->k:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p1

    const/4 v1, 0x1

    if-eqz p1, :cond_2

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v5

    if-gt v5, v1, :cond_2

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v1, "Failed to determine view hierarchy, not capturing"

    new-array v3, v6, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v2}, LMR;->j()V

    goto/16 :goto_3

    :cond_2
    :try_start_0
    invoke-virtual {v7}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    invoke-static {v4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    invoke-static {v3, v5, v4}, Lio/sentry/config/a;->u(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;)Lio/sentry/android/replay/viewhierarchy/g;

    move-result-object v4

    invoke-virtual {v7}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v6

    iget-boolean v6, v6, Lio/sentry/Y2;->q:Z

    if-eqz v6, :cond_3

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_3
    :goto_0
    invoke-virtual {v7}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v6

    invoke-static {v6, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    const-string v8, "getLogger(...)"

    invoke-static {v0, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v4, v6, v0, v5}, Lio/sentry/config/a;->Q(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;Lio/sentry/ILogger;Ljava/util/List;)V

    if-eqz v5, :cond_5

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    iget-object v0, v2, LMR;->d:Ljava/lang/Object;

    check-cast v0, LHu2;

    invoke-virtual {v0}, LHu2;->invoke()Ljava/lang/Object;

    xor-int/2addr p1, v1

    invoke-virtual {v2, v3, v5, v4, p1}, LMR;->e(Landroid/view/View;Ljava/util/ArrayList;Lio/sentry/android/replay/viewhierarchy/g;Z)V

    goto :goto_3

    :cond_5
    :goto_1
    iget-object v0, v2, LMR;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v8, Lio/sentry/android/replay/util/f;

    const-string v9, "screenshot_recorder.mask"

    new-instance v1, LG20;

    const/4 v6, 0x1

    move v5, p1

    invoke-direct/range {v1 .. v6}, LG20;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-direct {v8, v1, v9}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {v0, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p1

    if-nez p1, :cond_6

    invoke-virtual {v2}, LMR;->j()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :goto_2
    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to process replay frame"

    invoke-interface {v0, v1, v3, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v2}, LMR;->j()V

    :cond_6
    :goto_3
    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/internal/util/j;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v1, p0, Lio/sentry/android/core/internal/util/j;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
