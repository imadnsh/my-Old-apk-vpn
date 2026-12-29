.class public final Le20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:I

.field public volatile b:Z

.field public c:Z

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Le20;->a:I

    iput-object p1, p0, Le20;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 1

    iget p1, p0, Le20;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean p1, p0, Le20;->c:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Le20;->b:Z

    goto :goto_0

    :cond_0
    sget-object p1, LYy1;->f:LYy1;

    if-eqz p1, :cond_2

    sget-object p2, LXy1;->d:LXy1;

    iget-object v0, p0, Le20;->d:Ljava/lang/Object;

    check-cast v0, LA50;

    iget-object v0, v0, LA50;->e:Le20;

    invoke-virtual {p1, p2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    :goto_0
    const-string p1, "BatchEventDispatchedListeners"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object p1, p0, Le20;->d:Ljava/lang/Object;

    check-cast p1, LA50;

    iget-object p1, p1, LA50;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const-string p2, "iterator(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lon;

    invoke-interface {p2}, Lon;->onBatchEventDispatched()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "ReactChoreographer needs to be initialized."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean p1, p0, Le20;->c:Z

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    iput-boolean p1, p0, Le20;->b:Z

    goto :goto_3

    :cond_3
    sget-object p1, LYy1;->f:LYy1;

    if-eqz p1, :cond_5

    sget-object p2, LXy1;->d:LXy1;

    iget-object v0, p0, Le20;->d:Ljava/lang/Object;

    check-cast v0, Lf20;

    iget-object v0, v0, Lf20;->j:Le20;

    invoke-virtual {p1, p2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    :goto_3
    const-string p1, "ScheduleDispatchFrameCallback"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_1
    iget-object p2, p0, Le20;->d:Ljava/lang/Object;

    check-cast p2, Lf20;

    invoke-static {p2}, Lf20;->a(Lf20;)V

    iget-object p2, p0, Le20;->d:Ljava/lang/Object;

    check-cast p2, Lf20;

    iget-boolean p2, p2, Lf20;->p:Z

    if-nez p2, :cond_4

    iget-object p2, p0, Le20;->d:Ljava/lang/Object;

    check-cast p2, Lf20;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lf20;->p:Z

    iget-object p2, p0, Le20;->d:Ljava/lang/Object;

    check-cast p2, Lf20;

    iget-object p2, p2, Lf20;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p2

    invoke-static {p1, p2}, Lth0;->g(Ljava/lang/String;I)V

    iget-object p1, p0, Le20;->d:Ljava/lang/Object;

    check-cast p1, Lf20;

    iget-object p2, p1, Lf20;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object p1, p1, Lf20;->f:LW3;

    invoke-virtual {p2, p1}, Lcom/facebook/react/bridge/ReactContext;->runOnJSQueueThread(Ljava/lang/Runnable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p1

    goto :goto_5

    :cond_4
    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "ReactChoreographer needs to be initialized."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
