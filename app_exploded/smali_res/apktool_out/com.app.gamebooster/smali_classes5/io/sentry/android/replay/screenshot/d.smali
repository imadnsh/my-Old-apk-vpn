.class public final synthetic Lio/sentry/android/replay/screenshot/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LMR;


# direct methods
.method public synthetic constructor <init>(LMR;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/screenshot/d;->a:I

    iput-object p1, p0, Lio/sentry/android/replay/screenshot/d;->b:LMR;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lio/sentry/android/replay/screenshot/d;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/replay/screenshot/d;->b:LMR;

    :try_start_0
    iget-object v1, v0, LMR;->a:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/ReplayIntegration;

    iget-object v2, v0, LMR;->g:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-virtual {v1, v2}, Lio/sentry/android/replay/ReplayIntegration;->h0(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LMR;->j()V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, LMR;->j()V

    throw v1

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/replay/screenshot/d;->b:LMR;

    iget-object v1, v0, LMR;->g:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, LMR;->g:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    monitor-enter v1

    :try_start_1
    iget-object v2, v0, LMR;->g:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, v0, LMR;->g:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1

    throw v0

    :cond_1
    :goto_2
    iget-object v0, v0, LMR;->j:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/util/d;

    invoke-virtual {v0}, Lio/sentry/android/replay/util/d;->close()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
