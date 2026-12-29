.class public final Lf20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/events/EventDispatcher;
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# static fields
.field public static final q:Lza;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Landroid/util/LongSparseArray;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:LW3;

.field public final g:Ljava/util/ArrayList;

.field public final h:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final i:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final j:Le20;

.field public final k:Ljava/util/concurrent/atomic/AtomicInteger;

.field public l:[Ld20;

.field public m:I

.field public final n:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

.field public o:S

.field public volatile p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lza;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Lf20;->q:Lza;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf20;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lf20;->b:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lf20;->c:Ljava/lang/Object;

    new-instance v0, Landroid/util/LongSparseArray;

    invoke-direct {v0}, Landroid/util/LongSparseArray;-><init>()V

    iput-object v0, p0, Lf20;->d:Landroid/util/LongSparseArray;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lf20;->e:Ljava/util/LinkedHashMap;

    new-instance v0, LW3;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lf20;->f:LW3;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lf20;->g:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lf20;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lf20;->i:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v0, Le20;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Le20;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lf20;->j:Le20;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lf20;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    const/16 v0, 0x10

    new-array v0, v0, [Ld20;

    iput-object v0, p0, Lf20;->l:[Ld20;

    invoke-virtual {p1, p0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    new-instance v0, Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    invoke-direct {v0, p1}, Lcom/facebook/react/uimanager/events/EventEmitterImpl;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, Lf20;->n:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    return-void
.end method

.method public static final a(Lf20;)V
    .locals 14

    iget-object v0, p0, Lf20;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lf20;->c:Ljava/lang/Object;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, p0, Lf20;->g:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_7

    iget-object v4, p0, Lf20;->g:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "get(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ld20;

    invoke-virtual {v4}, Ld20;->canCoalesce()Z

    move-result v5

    if-nez v5, :cond_0

    invoke-virtual {p0, v4}, Lf20;->b(Ld20;)V

    goto/16 :goto_3

    :catchall_0
    move-exception p0

    goto/16 :goto_4

    :cond_0
    invoke-virtual {v4}, Ld20;->getViewTag()I

    move-result v5

    invoke-virtual {v4}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, Ld20;->getCoalescingKey()S

    move-result v7

    iget-object v8, p0, Lf20;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v8, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Short;

    if-eqz v9, :cond_1

    invoke-virtual {v9}, Ljava/lang/Short;->shortValue()S

    move-result v6

    goto :goto_1

    :cond_1
    iget-short v9, p0, Lf20;->o:S

    add-int/lit8 v10, v9, 0x1

    int-to-short v10, v10

    iput-short v10, p0, Lf20;->o:S

    invoke-static {v9}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v10

    invoke-interface {v8, v6, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v6, v9

    :goto_1
    int-to-long v8, v5

    int-to-long v5, v6

    const-wide/32 v10, 0xffff

    and-long/2addr v5, v10

    const/16 v12, 0x20

    shl-long/2addr v5, v12

    or-long/2addr v5, v8

    int-to-long v7, v7

    and-long/2addr v7, v10

    const/16 v9, 0x30

    shl-long/2addr v7, v9

    or-long/2addr v5, v7

    iget-object v7, p0, Lf20;->d:Landroid/util/LongSparseArray;

    invoke-virtual {v7, v5, v6}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    const/4 v8, 0x0

    if-nez v7, :cond_2

    iget-object v7, p0, Lf20;->d:Landroid/util/LongSparseArray;

    iget v9, p0, Lf20;->m:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v7, v5, v6, v9}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    goto :goto_2

    :cond_2
    iget-object v9, p0, Lf20;->l:[Ld20;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v10

    aget-object v9, v9, v10

    if-eqz v9, :cond_6

    invoke-virtual {v4, v9}, Ld20;->coalesce(Ld20;)Ld20;

    move-result-object v10

    if-eq v10, v9, :cond_3

    iget-object v4, p0, Lf20;->d:Landroid/util/LongSparseArray;

    iget v11, p0, Lf20;->m:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v4, v5, v6, v11}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    iget-object v4, p0, Lf20;->l:[Ld20;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v5

    aput-object v8, v4, v5

    move-object v8, v9

    move-object v4, v10

    goto :goto_2

    :cond_3
    move-object v13, v8

    move-object v8, v4

    move-object v4, v13

    :goto_2
    if-eqz v4, :cond_4

    invoke-virtual {p0, v4}, Lf20;->b(Ld20;)V

    :cond_4
    if-eqz v8, :cond_5

    invoke-virtual {v8}, Ld20;->dispose()V

    :cond_5
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_6
    const-string p0, "Required value was null."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_7
    :try_start_2
    monitor-exit v1

    iget-object p0, p0, Lf20;->g:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    return-void

    :catchall_1
    move-exception p0

    goto :goto_5

    :goto_4
    :try_start_3
    monitor-exit v1

    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_5
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public final b(Ld20;)V
    .locals 3

    iget v0, p0, Lf20;->m:I

    iget-object v1, p0, Lf20;->l:[Ld20;

    array-length v2, v1

    if-ne v0, v2, :cond_0

    array-length v0, v1

    mul-int/lit8 v0, v0, 0x2

    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v1, "copyOf(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, [Ld20;

    iput-object v0, p0, Lf20;->l:[Ld20;

    :cond_0
    iget-object v0, p0, Lf20;->l:[Ld20;

    iget v1, p0, Lf20;->m:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lf20;->m:I

    aput-object p1, v0, v1

    return-void
.end method

.method public final c(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lf20;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, Lf20;->j:Le20;

    iget-boolean v1, v0, Le20;->b:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Le20;->d:Ljava/lang/Object;

    check-cast v1, Lf20;

    iget-object v1, v1, Lf20;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->isOnUiQueueThread()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-boolean v1, v0, Le20;->b:Z

    if-nez v1, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, v0, Le20;->b:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_1

    sget-object v2, LXy1;->d:LXy1;

    iget-object v0, v0, Le20;->d:Ljava/lang/Object;

    check-cast v0, Lf20;

    iget-object v0, v0, Lf20;->j:Le20;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ReactChoreographer needs to be initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    return-void

    :cond_3
    iget-object v1, v0, Le20;->d:Ljava/lang/Object;

    check-cast v1, Lf20;

    iget-object v1, v1, Lf20;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v2, LPP;

    const/16 v3, 0xa

    invoke-direct {v2, v0, v3}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final e()V
    .locals 2

    new-instance v0, LPP;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final g(Ld20;)V
    .locals 3

    invoke-virtual {p1}, Ld20;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lf20;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "iterator(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg20;

    invoke-interface {v1, p1}, Lg20;->onEventDispatch(Ld20;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf20;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lf20;->g:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ld20;->getUniqueID()I

    move-result p1

    const-string v2, "sectionName"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, p1}, Lth0;->g(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-virtual {p0}, Lf20;->d()V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_1
    const-string p1, "Dispatched event hasn\'t been initialized"

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final n(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lf20;->h:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final onHostDestroy()V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, Lf20;->j:Le20;

    const/4 v1, 0x1

    iput-boolean v1, v0, Le20;->c:Z

    return-void
.end method

.method public final onHostPause()V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, Lf20;->j:Le20;

    const/4 v1, 0x1

    iput-boolean v1, v0, Le20;->c:Z

    return-void
.end method

.method public final onHostResume()V
    .locals 0

    invoke-virtual {p0}, Lf20;->d()V

    return-void
.end method
