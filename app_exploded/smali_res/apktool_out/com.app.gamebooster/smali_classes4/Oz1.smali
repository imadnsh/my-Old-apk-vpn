.class public final synthetic LOz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V
    .locals 0

    iput p2, p0, LOz1;->a:I

    iput-object p1, p0, LOz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LOz1;->a:I

    iget-object v1, p0, LOz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "Creating BridgelessReactContext"

    const-string v2, "getOrCreateReactContext()"

    invoke-virtual {v1, v2, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lsq;

    iget-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->a:Landroid/content/Context;

    invoke-direct {v0, v2, v1}, Lsq;-><init>(Landroid/content/Context;Lcom/facebook/react/runtime/ReactHostImpl;)V

    return-object v0

    :pswitch_0
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "Start"

    const-string v2, "getOrCreateReactInstanceTask()"

    invoke-virtual {v1, v2, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    sget-object v2, Lcom/facebook/react/bridge/ReactMarkerConstants;->REACT_BRIDGELESS_LOADING_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    const/4 v3, 0x1

    invoke-static {v2, v3}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;I)V

    const-string v2, "getJSBundleLoader()"

    invoke-virtual {v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-boolean v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v2, :cond_0

    iget-boolean v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->f:Z

    if-eqz v2, :cond_0

    const-string v2, "isMetroRunning()"

    invoke-virtual {v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    new-instance v2, Lu62;

    invoke-direct {v2}, Lu62;-><init>()V

    iget-object v4, v1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    new-instance v5, Lzg;

    const/16 v6, 0x11

    invoke-direct {v5, v6, v1, v2}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v4, v5}, LBS;->B(Lfk1;)V

    iget-object v2, v2, Lu62;->a:Ljava/lang/Object;

    check-cast v2, Lr62;

    new-instance v4, LPz1;

    invoke-direct {v4, v1, v3}, LPz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "executor"

    invoke-static {v0, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Ln62;

    invoke-direct {v5, v4, v3}, Ln62;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v5, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v2

    goto :goto_0

    :cond_0
    :try_start_0
    sget-object v2, Lr62;->g:Lr62;

    iget-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    invoke-virtual {v2}, LG40;->a()Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v2

    invoke-static {v2}, La91;->k(Ljava/lang/Object;)Lr62;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    sget-object v3, Lr62;->g:Lr62;

    invoke-static {v2}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object v2

    :goto_0
    new-instance v3, LPz1;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v4}, LPz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {v2, v3, v0}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v0

    new-instance v2, LjV0;

    const/16 v3, 0x13

    invoke-direct {v2, v1, v3}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LVz1;

    invoke-direct {v3, v2}, LVz1;-><init>(LjV0;)V

    iget-object v1, v1, Lcom/facebook/react/runtime/ReactHostImpl;->e:Ljava/util/concurrent/Executor;

    invoke-virtual {v0, v3, v1}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    new-instance v1, LQz1;

    invoke-direct {v1, v4}, LQz1;-><init>(I)V

    sget-object v2, Lr62;->g:Lr62;

    sget-object v2, LU51;->d:Lv9;

    invoke-virtual {v0, v1, v2}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public handleException(Ljava/lang/Exception;)V
    .locals 1

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "e"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->f(Ljava/lang/Exception;)V

    return-void
.end method
