.class public final synthetic LJz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic c:Lcn;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LJz1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJz1;->c:Lcn;

    iput-object p2, p0, LJz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p3, p0, LJz1;->d:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Lcn;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p4, p0, LJz1;->a:I

    iput-object p1, p0, LJz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, LJz1;->c:Lcn;

    iput-object p3, p0, LJz1;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LJz1;->a:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LJz1;->c:Lcn;

    iget-object v2, p0, LJz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateDestroyTask()"

    iget-object v4, p0, LJz1;->d:Ljava/lang/String;

    sget-object v5, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v5, "task"

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "3: Destroying ReactContext"

    invoke-virtual {v0, p1, v5}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->v:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lte0;

    invoke-interface {v5}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v0}, Loq;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsq;

    if-nez v0, :cond_1

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "ReactContext is null. Destroy reason: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_1
    const-string v4, "Destroying MemoryPressureRouter"

    invoke-virtual {v2, v3, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, v2, Lcom/facebook/react/runtime/ReactHostImpl;->i:LD9;

    iget-object v5, v2, Lcom/facebook/react/runtime/ReactHostImpl;->a:Landroid/content/Context;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "context"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5, v4}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    if-eqz v0, :cond_2

    const-string v0, "Resetting ReactContext ref"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v0}, Loq;->d()V

    const-string v0, "Destroying ReactContext"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v2, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->l(Landroid/app/Activity;)V

    sget-object v0, LRH1;->a:LRH1;

    const-class v0, LRH1;

    monitor-enter v0

    :try_start_0
    sget-object v1, LRH1;->b:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :pswitch_0
    iget-object v0, p0, LJz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v2, "getOrCreateDestroyTask()"

    iget-object v3, p0, LJz1;->c:Lcn;

    iget-object v4, p0, LJz1;->d:Ljava/lang/String;

    sget-object v5, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v5, "task"

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "Starting React Native destruction"

    invoke-virtual {v0, v2, v5}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "1: Starting destroy"

    invoke-virtual {v3, p1, v5}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    invoke-virtual {v0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->n(Lcom/facebook/react/runtime/ReactInstance;)V

    iget-boolean v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v3, :cond_3

    const-string v3, "DevSupportManager cleanup"

    invoke-virtual {v0, v2, v3}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v3}, LBS;->c()V

    :cond_3
    iget-object v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v3}, Loq;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsq;

    if-nez v3, :cond_4

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "ReactContext is null. Destroy reason: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_4
    const-string v1, "Move ReactHost to onHostDestroy()"

    invoke-virtual {v0, v2, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    invoke-virtual {v0, v3}, LbA2;->O(Lcom/facebook/react/bridge/ReactContext;)V

    sget-object v0, Lr62;->g:Lr62;

    invoke-static {p1}, La91;->k(Ljava/lang/Object;)Lr62;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LJz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v2, "getOrCreateReloadTask()"

    iget-object v3, p0, LJz1;->c:Lcn;

    iget-object v4, p0, LJz1;->d:Ljava/lang/String;

    sget-object v5, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v5, "task"

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "Starting React Native reload"

    invoke-virtual {v0, v2, v5}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "1: Starting reload"

    invoke-virtual {v3, p1, v5}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    invoke-virtual {v0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->n(Lcom/facebook/react/runtime/ReactInstance;)V

    iget-object v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v3}, Loq;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsq;

    if-nez v3, :cond_5

    const-string v5, "ReactContext is null. Reload reason: "

    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_5
    if-eqz v3, :cond_6

    iget-object v1, v0, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    iget-object v1, v1, LbA2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/common/LifecycleState;

    sget-object v4, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v4, :cond_6

    const-string v1, "Calling ReactContext.onHostPause()"

    invoke-virtual {v0, v2, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    :cond_6
    sget-object v0, Lr62;->g:Lr62;

    invoke-static {p1}, La91;->k(Ljava/lang/Object;)Lr62;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
