.class public final synthetic Lio/sentry/android/core/internal/util/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/core/internal/util/p;

.field public final synthetic c:Landroid/view/Window;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/p;Landroid/view/Window;I)V
    .locals 0

    iput p3, p0, Lio/sentry/android/core/internal/util/k;->a:I

    iput-object p1, p0, Lio/sentry/android/core/internal/util/k;->b:Lio/sentry/android/core/internal/util/p;

    iput-object p2, p0, Lio/sentry/android/core/internal/util/k;->c:Landroid/view/Window;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Lio/sentry/android/core/internal/util/k;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/internal/util/k;->b:Lio/sentry/android/core/internal/util/p;

    iget-object v1, p0, Lio/sentry/android/core/internal/util/k;->c:Landroid/view/Window;

    :try_start_0
    iget-object v2, v0, Lio/sentry/android/core/internal/util/p;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, v0, Lio/sentry/android/core/internal/util/p;->i:Lio/sentry/android/core/internal/util/c;

    iget-object v3, v0, Lio/sentry/android/core/internal/util/p;->j:Lio/sentry/android/core/internal/util/l;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v3}, Landroid/view/Window;->removeOnFrameMetricsAvailableListener(Landroid/view/Window$OnFrameMetricsAvailableListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    iget-object v0, v0, Lio/sentry/android/core/internal/util/p;->c:Lio/sentry/ILogger;

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to remove frameMetricsAvailableListener"

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/internal/util/k;->b:Lio/sentry/android/core/internal/util/p;

    iget-object v1, p0, Lio/sentry/android/core/internal/util/k;->c:Landroid/view/Window;

    iget-object v2, v0, Lio/sentry/android/core/internal/util/p;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    :try_start_1
    iget-object v2, v0, Lio/sentry/android/core/internal/util/p;->i:Lio/sentry/android/core/internal/util/c;

    iget-object v3, v0, Lio/sentry/android/core/internal/util/p;->j:Lio/sentry/android/core/internal/util/l;

    iget-object v4, v0, Lio/sentry/android/core/internal/util/p;->d:Landroid/os/Handler;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1, v3, v4}, Landroid/view/Window;->addOnFrameMetricsAvailableListener(Landroid/view/Window$OnFrameMetricsAvailableListener;Landroid/os/Handler;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    iget-object v0, v0, Lio/sentry/android/core/internal/util/p;->c:Lio/sentry/ILogger;

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to add frameMetricsAvailableListener"

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
