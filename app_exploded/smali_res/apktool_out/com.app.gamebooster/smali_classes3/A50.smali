.class public final LA50;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/events/EventDispatcher;
.implements Lcom/facebook/react/bridge/LifecycleEventListener;


# static fields
.field public static final h:Landroid/os/Handler;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final d:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final e:Le20;

.field public f:Z

.field public final g:Lz50;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->getUiThreadHandler()Landroid/os/Handler;

    move-result-object v0

    sput-object v0, LA50;->h:Landroid/os/Handler;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/fabric/events/FabricEventEmitter;)V
    .locals 3

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA50;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v0, Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    invoke-direct {v0, p1}, Lcom/facebook/react/uimanager/events/EventEmitterImpl;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, LA50;->b:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, LA50;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, LA50;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Le20;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Le20;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LA50;->e:Le20;

    new-instance v1, Lz50;

    invoke-direct {v1, p0, v2}, Lz50;-><init>(LA50;I)V

    iput-object v1, p0, LA50;->g:Lz50;

    invoke-virtual {p1, p0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    invoke-virtual {v0, p2}, Lcom/facebook/react/uimanager/events/EventEmitterImpl;->registerFabricEventEmitter(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->useOptimizedEventBatchingOnAndroid()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LA50;->f:Z

    sget-object v0, LA50;->h:Landroid/os/Handler;

    iget-object v1, p0, LA50;->g:Lz50;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    iget-object v0, p0, LA50;->e:Le20;

    const/4 v1, 0x1

    iput-boolean v1, v0, Le20;->c:Z

    return-void
.end method

.method public final b()V
    .locals 4

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->useOptimizedEventBatchingOnAndroid()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LA50;->f:Z

    if-nez v0, :cond_3

    iput-boolean v1, p0, LA50;->f:Z

    sget-object v0, LA50;->h:Landroid/os/Handler;

    iget-object v1, p0, LA50;->g:Lz50;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    iget-object v0, p0, LA50;->e:Le20;

    iget-boolean v2, v0, Le20;->b:Z

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v0, Le20;->d:Ljava/lang/Object;

    check-cast v2, LA50;

    iget-object v2, v2, LA50;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->isOnUiQueueThread()Z

    move-result v2

    if-eqz v2, :cond_4

    iget-boolean v2, v0, Le20;->b:Z

    if-nez v2, :cond_3

    iput-boolean v1, v0, Le20;->b:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_2

    sget-object v2, LXy1;->d:LXy1;

    iget-object v0, v0, Le20;->d:Ljava/lang/Object;

    check-cast v0, LA50;

    iget-object v0, v0, LA50;->e:Le20;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ReactChoreographer needs to be initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_0
    return-void

    :cond_4
    iget-object v1, v0, Le20;->d:Ljava/lang/Object;

    check-cast v1, LA50;

    iget-object v1, v1, LA50;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v2, LPP;

    const/16 v3, 0xb

    invoke-direct {v2, v0, v3}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LA50;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, LA50;->b:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/events/EventEmitterImpl;->registerFabricEventEmitter(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V

    new-instance v0, Lz50;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lz50;-><init>(LA50;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final g(Ld20;)V
    .locals 10

    iget-object v0, p0, LA50;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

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
    invoke-virtual {p1}, Ld20;->internal_experimental_isSynchronous$ReactAndroid_release()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "FabricEventDispatcher.dispatchSynchronous(\'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\')"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lje0;->i(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, LA50;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v1, 0x2

    invoke-static {v0, v1}, LLV1;->G(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    instance-of v1, v0, Lw42;

    if-eqz v1, :cond_1

    move-object v2, v0

    check-cast v2, Lw42;

    invoke-virtual {p1}, Ld20;->getSurfaceId()I

    move-result v3

    invoke-virtual {p1}, Ld20;->getViewTag()I

    move-result v4

    invoke-virtual {p1}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Ld20;->canCoalesce()Z

    move-result v6

    invoke-virtual {p1}, Ld20;->internal_getEventData$ReactAndroid_release()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    invoke-virtual {p1}, Ld20;->internal_getEventCategory$ReactAndroid_release()I

    move-result v8

    const/4 v9, 0x1

    invoke-interface/range {v2 .. v9}, Lw42;->receiveEvent(IILjava/lang/String;ZLcom/facebook/react/bridge/WritableMap;IZ)V

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_1
    const-string v0, "FabricEventDispatcher"

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Fabric UIManager expected to implement SynchronousEventReceiver."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_3

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_2
    iget-object v0, p0, LA50;->b:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    invoke-virtual {p1, v0}, Ld20;->dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V

    :goto_3
    invoke-virtual {p1}, Ld20;->dispose()V

    invoke-virtual {p0}, LA50;->b()V

    return-void
.end method

.method public final n(Lg20;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LA50;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final onHostDestroy()V
    .locals 0

    invoke-virtual {p0}, LA50;->a()V

    return-void
.end method

.method public final onHostPause()V
    .locals 0

    invoke-virtual {p0}, LA50;->a()V

    return-void
.end method

.method public final onHostResume()V
    .locals 2

    invoke-virtual {p0}, LA50;->b()V

    sget-object v0, LZI;->f:LIA1;

    check-cast v0, LJA1;

    invoke-virtual {v0}, LJA1;->useOptimizedEventBatchingOnAndroid()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LA50;->e:Le20;

    const/4 v1, 0x0

    iput-boolean v1, v0, Le20;->c:Z

    :cond_0
    return-void
.end method
