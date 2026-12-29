.class public final Lcom/facebook/react/modules/core/JavaTimerManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/LifecycleEventListener;
.implements LPj0;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:LDA0;

.field public final c:LYy1;

.field public final d:LBS;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Landroid/util/SparseArray;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Llb;

.field public final k:LSI;

.field public l:LGA0;

.field public m:Z

.field public n:Z

.field public o:Z

.field public final p:Ljava/util/PriorityQueue;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LDA0;LYy1;LBS;)V
    .locals 2

    const-string v0, "javaScriptTimerExecutor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactChoreographer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "devSupportManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->b:LDA0;

    iput-object p3, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    iput-object p4, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->d:LBS;

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->e:Ljava/lang/Object;

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    new-instance p2, Landroid/util/SparseArray;

    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->g:Landroid/util/SparseArray;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p3, 0x1

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p4, 0x0

    invoke-direct {p2, p4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p2, Llb;

    invoke-direct {p2, p0}, Llb;-><init>(Lcom/facebook/react/modules/core/JavaTimerManager;)V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->j:Llb;

    new-instance p2, LSI;

    invoke-direct {p2, p0, p3}, LSI;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->k:LSI;

    new-instance p2, Ljava/util/PriorityQueue;

    new-instance v0, LIG;

    const/16 v1, 0xc

    invoke-direct {v0, v1, p4}, LIG;-><init>(IB)V

    new-instance p4, LNA;

    invoke-direct {p4, v0, p3}, LNA;-><init>(Ljava/lang/Object;I)V

    const/16 p3, 0xb

    invoke-direct {p2, p3, p4}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    iput-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {p1, p0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    sget-object p2, LOj0;->g:Ljava/util/WeakHashMap;

    invoke-static {p1}, Laz0;->o(Lcom/facebook/react/bridge/ReactContext;)LOj0;

    move-result-object p1

    invoke-virtual {p1, p0}, LOj0;->a(LPj0;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v2, LXy1;->d:LXy1;

    iget-object v3, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->j:Llb;

    invoke-virtual {v0, v2, v3}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    iput-boolean v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    :cond_0
    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->o:Z

    if-eqz v2, :cond_1

    iget-boolean v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z

    if-nez v2, :cond_1

    iget-object v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v3, LXy1;->e:LXy1;

    iget-object v4, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->k:LSI;

    invoke-virtual {v2, v3, v4}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    iput-boolean v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_2
    return-void
.end method

.method public final b(I)V
    .locals 1

    sget-object p1, LOj0;->g:Ljava/util/WeakHashMap;

    iget-object p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1}, Laz0;->o(Lcom/facebook/react/bridge/ReactContext;)LOj0;

    move-result-object p1

    iget-object p1, p1, LOj0;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->c()V

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->d()V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 3

    sget-object v0, LOj0;->g:Ljava/util/WeakHashMap;

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, Laz0;->o(Lcom/facebook/react/bridge/ReactContext;)LOj0;

    move-result-object v0

    iget-boolean v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LOj0;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LXy1;->d:LXy1;

    iget-object v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->j:Llb;

    iget-object v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    invoke-virtual {v2, v0, v1}, LYy1;->d(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    :cond_0
    return-void
.end method

.method public createTimer(IJZ)V
    .locals 8
    .annotation build LkV;
    .end annotation

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    const v2, 0xf4240

    int-to-long v2, v2

    div-long/2addr v0, v2

    add-long v5, v0, p2

    new-instance v2, LHA0;

    long-to-int v4, p2

    move v3, p1

    move v7, p4

    invoke-direct/range {v2 .. v7}, LHA0;-><init>(IIJZ)V

    iget-object p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->e:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {p2, v2}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    iget-object p2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->g:Landroid/util/SparseArray;

    invoke-virtual {p2, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    move-object p2, v0

    monitor-exit p1

    throw p2
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->c()V

    :cond_0
    return-void
.end method

.method public deleteTimer(I)V
    .locals 3
    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->g:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LHA0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    :try_start_1
    iget-object v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->g:Landroid/util/SparseArray;

    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->remove(I)V

    iget-object p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->p:Ljava/util/PriorityQueue;

    invoke-virtual {p1, v1}, Ljava/util/PriorityQueue;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final onHostDestroy()V
    .locals 0

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->c()V

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->d()V

    return-void
.end method

.method public final onHostPause()V
    .locals 2

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->c()V

    invoke-virtual {p0}, Lcom/facebook/react/modules/core/JavaTimerManager;->d()V

    return-void
.end method

.method public final onHostResume()V
    .locals 5

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-boolean v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    const/4 v1, 0x1

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v2, LXy1;->d:LXy1;

    iget-object v3, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->j:Llb;

    invoke-virtual {v0, v2, v3}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    iput-boolean v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->m:Z

    :cond_0
    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->o:Z

    if-eqz v2, :cond_1

    iget-boolean v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z

    if-nez v2, :cond_1

    iget-object v2, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v3, LXy1;->e:LXy1;

    iget-object v4, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->k:LSI;

    invoke-virtual {v2, v3, v4}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    iput-boolean v1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public setSendIdleEvents(Z)V
    .locals 2
    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-boolean p1, p0, Lcom/facebook/react/modules/core/JavaTimerManager;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    new-instance v0, Ln;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Ln;-><init>(Ljava/lang/Object;ZI)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
