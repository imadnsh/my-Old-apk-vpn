.class public final synthetic Lio/sentry/android/core/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, Lio/sentry/android/core/o0;->a:I

    iput-object p1, p0, Lio/sentry/android/core/o0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/o0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/o0;->d:Ljava/lang/Object;

    iput-object p4, p0, Lio/sentry/android/core/o0;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, Lio/sentry/android/core/o0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/o0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/Window;

    iget-object v1, p0, Lio/sentry/android/core/o0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/Window$Callback;

    iget-object v2, p0, Lio/sentry/android/core/o0;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Runnable;

    iget-object v3, p0, Lio/sentry/android/core/o0;->e:Ljava/lang/Object;

    check-cast v3, Lio/sentry/android/core/T;

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v0, v1}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    new-instance v0, Lio/sentry/android/core/internal/util/h;

    invoke-direct {v0, v4, v2}, Lio/sentry/android/core/internal/util/h;-><init>(Landroid/view/View;Ljava/lang/Runnable;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->addOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/o0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/ScreenshotEventProcessor;

    iget-object v1, p0, Lio/sentry/android/core/o0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, Lio/sentry/android/core/o0;->d:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, Lio/sentry/android/core/o0;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {v0, v2}, Lio/sentry/android/core/ScreenshotEventProcessor;->a(Landroid/app/Activity;)Lio/sentry/android/replay/viewhierarchy/g;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    throw v0

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/o0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/q0;

    iget-object v1, p0, Lio/sentry/android/core/o0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/h0;

    iget-object v2, p0, Lio/sentry/android/core/o0;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/t1;

    iget-object v3, p0, Lio/sentry/android/core/o0;->e:Ljava/lang/Object;

    move-object v11, v3

    check-cast v11, Lio/sentry/U2;

    iget-object v0, v0, Lio/sentry/android/core/q0;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v4, Lio/sentry/u1;

    iget-object v5, v2, Lio/sentry/t1;->a:Lio/sentry/protocol/w;

    iget-object v6, v2, Lio/sentry/t1;->b:Lio/sentry/protocol/w;

    iget-object v7, v2, Lio/sentry/t1;->d:Ljava/io/File;

    iget-object v8, v2, Lio/sentry/t1;->c:Ljava/util/concurrent/ConcurrentHashMap;

    iget-wide v9, v2, Lio/sentry/t1;->e:D

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    iget-object v10, v2, Lio/sentry/t1;->f:Ljava/lang/String;

    invoke-direct/range {v4 .. v11}, Lio/sentry/u1;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/io/File;Ljava/util/AbstractMap;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/U2;)V

    iget-object v0, v2, Lio/sentry/t1;->g:Ljava/lang/String;

    iput-object v0, v4, Lio/sentry/u1;->k:Ljava/lang/String;

    invoke-interface {v1, v4}, Lio/sentry/h0;->k(Lio/sentry/u1;)Lio/sentry/protocol/w;

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
