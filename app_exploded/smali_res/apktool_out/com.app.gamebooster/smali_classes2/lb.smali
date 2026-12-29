.class public final Llb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/facebook/react/modules/core/JavaTimerManager;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Llb;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llb;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lnu;Lmb;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, Llb;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llb;->b:Ljava/lang/Object;

    iput-object p3, p0, Llb;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 5

    iget v0, p0, Llb;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Llb;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v0, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Llb;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v0, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    const v0, 0xf4240

    int-to-long v0, v0

    div-long/2addr p1, v0

    iget-object v0, p0, Llb;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->e:Ljava/lang/Object;

    monitor-enter v1

    :goto_0
    :try_start_0
    iget-object v2, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_5

    iget-object v2, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LHA0;

    iget-wide v2, v2, LHA0;->b:J

    cmp-long v2, v2, p1

    if-gez v2, :cond_5

    iget-object v2, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {v2}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LHA0;

    if-nez v2, :cond_1

    goto :goto_2

    :cond_1
    iget-object v3, p0, Llb;->b:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/WritableArray;

    if-nez v3, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    iput-object v3, p0, Llb;->b:Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_2
    :goto_1
    iget-object v3, p0, Llb;->b:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/WritableArray;

    if-eqz v3, :cond_3

    iget v4, v2, LHA0;->a:I

    invoke-interface {v3, v4}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    :cond_3
    iget-boolean v3, v2, LHA0;->d:Z

    if-eqz v3, :cond_4

    iget v3, v2, LHA0;->c:I

    int-to-long v3, v3

    add-long/2addr v3, p1

    iput-wide v3, v2, LHA0;->b:J

    iget-object v3, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {v3, v2}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    iget-object v3, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->g:Landroid/util/SparseArray;

    iget v2, v2, LHA0;->a:I

    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->remove(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_5
    :goto_2
    monitor-exit v1

    iget-object p1, p0, Llb;->b:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/bridge/WritableArray;

    if-eqz p1, :cond_6

    iget-object p2, p0, Llb;->c:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object p2, p2, Lcom/facebook/react/modules/core/JavaTimerManager;->b:LDA0;

    invoke-interface {p2, p1}, LDA0;->callTimers(Lcom/facebook/react/bridge/WritableArray;)V

    const/4 p1, 0x0

    iput-object p1, p0, Llb;->b:Ljava/lang/Object;

    :cond_6
    iget-object p1, p0, Llb;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object p1, p1, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object p2, LXy1;->d:LXy1;

    invoke-virtual {p1, p2, p0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    :goto_3
    return-void

    :goto_4
    monitor-exit v1

    throw p1

    :pswitch_0
    iget-object v0, p0, Llb;->b:Ljava/lang/Object;

    check-cast v0, Lnu;

    iget-object v1, p0, Llb;->c:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    :try_start_1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_5
    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
