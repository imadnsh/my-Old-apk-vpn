.class public final synthetic LKz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcn;

.field public final synthetic c:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method public synthetic constructor <init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V
    .locals 0

    iput p3, p0, LKz1;->a:I

    iput-object p1, p0, LKz1;->b:Lcn;

    iput-object p2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LKz1;->a:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateDestroyTask()"

    sget-object v4, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v4, "task"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "4: Destroying ReactInstance"

    invoke-virtual {v0, p1, v4}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    if-nez v0, :cond_0

    const-string v0, "Skipping ReactInstance.destroy(): ReactInstance null"

    invoke-virtual {v2, v3, v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    const-string v4, "Resetting ReactInstance ptr"

    invoke-virtual {v2, v3, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    const-string v4, "Destroying ReactInstance"

    invoke-virtual {v2, v3, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactInstance;->d()V

    :goto_0
    const-string v0, "Resetting start task ref"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->x:Lr62;

    const-string v0, "Resetting destroy task ref"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->z:Lr62;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateDestroyTask()"

    sget-object v4, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v4, "task"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "2: Stopping surfaces"

    invoke-virtual {v0, p1, v4}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    if-nez v0, :cond_1

    const-string v0, "Skipping surface shutdown: ReactInstance null"

    invoke-virtual {v2, v3, v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->m(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V

    iget-object v0, v2, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter v0

    :try_start_0
    iget-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    :goto_1
    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :pswitch_1
    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateReloadTask()"

    sget-object v4, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v4, "task"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "5: Restarting surfaces"

    invoke-virtual {v0, p1, v4}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    if-nez v0, :cond_2

    const-string v0, "Skipping surface restart: ReactInstance null"

    invoke-virtual {v2, v3, v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_3

    :cond_2
    const-string v1, "Restarting previously running React Native Surfaces"

    invoke-virtual {v2, v3, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter v1

    :try_start_1
    iget-object v2, v2, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LlC1;

    invoke-virtual {v0, v3}, Lcom/facebook/react/runtime/ReactInstance;->h(LlC1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_3
    monitor-exit v1

    :goto_3
    return-object p1

    :goto_4
    monitor-exit v1

    throw p1

    :pswitch_2
    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateReloadTask()"

    sget-object v4, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v4, "task"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "4: Destroying ReactInstance"

    invoke-virtual {v0, p1, v4}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    if-nez p1, :cond_4

    const-string p1, "Skipping ReactInstance.destroy(): ReactInstance null"

    invoke-virtual {v2, v3, p1, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_5

    :cond_4
    const-string v0, "Resetting ReactInstance ptr"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    const-string v0, "Destroying ReactInstance"

    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/facebook/react/runtime/ReactInstance;->d()V

    :goto_5
    const-string p1, "Resetting start task ref"

    invoke-virtual {v2, v3, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->x:Lr62;

    const-string p1, "getOrCreateReactInstanceTask()"

    invoke-virtual {v2, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-object p1, v2, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    new-instance v0, LOz1;

    const/4 v1, 0x0

    invoke-direct {v0, v2, v1}, LOz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, v0}, Loq;->c(LOz1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lr62;

    return-object p1

    :pswitch_3
    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v1, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v2, "getOrCreateReloadTask()"

    sget-object v3, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v3, "task"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "3: Destroying ReactContext"

    invoke-virtual {v0, p1, v3}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->v:Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v3, v1, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lte0;

    invoke-interface {v4}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_6

    :cond_5
    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->s:LRz1;

    if-eqz v0, :cond_6

    const-string v4, "Removing memory pressure listener"

    invoke-virtual {v1, v2, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, v1, Lcom/facebook/react/runtime/ReactHostImpl;->i:LD9;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v4, LD9;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    :cond_6
    invoke-virtual {v3}, Loq;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsq;

    if-eqz v0, :cond_7

    const-string v4, "Resetting ReactContext ref"

    invoke-virtual {v1, v2, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, Loq;->d()V

    const-string v3, "Destroying ReactContext"

    invoke-virtual {v1, v2, v3}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_7
    iget-boolean v3, v1, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v3, :cond_8

    if-eqz v0, :cond_8

    const-string v3, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)"

    invoke-virtual {v1, v2, v3}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v1, v0}, LBS;->z(Lcom/facebook/react/bridge/ReactContext;)V

    :cond_8
    return-object p1

    :pswitch_4
    iget-object v0, p0, LKz1;->b:Lcn;

    iget-object v2, p0, LKz1;->c:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "getOrCreateReloadTask()"

    sget-object v4, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v4, "task"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "2: Surface shutdown"

    invoke-virtual {v0, p1, v4}, Lcn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/runtime/ReactInstance;

    if-nez v0, :cond_9

    const-string v0, "Skipping surface shutdown: ReactInstance null"

    invoke-virtual {v2, v3, v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_7

    :cond_9
    invoke-virtual {v2, v3, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->m(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V

    :goto_7
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
