.class public final synthetic LPz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/runtime/ReactHostImpl;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V
    .locals 0

    iput p2, p0, LPz1;->a:I

    iput-object p1, p0, LPz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 14

    iget v0, p0, LPz1;->a:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    const-string v3, "Required value was null."

    const-string v4, "task"

    iget-object v5, p0, LPz1;->b:Lcom/facebook/react/runtime/ReactHostImpl;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LU51;->d:Lv9;

    sget-object v6, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->f()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-boolean v2, v5, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v2, :cond_0

    iget-object v2, v5, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v2, p1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    iget-object v2, v5, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    invoke-virtual {v2, p1}, LG40;->b(Ljava/lang/Exception;)V

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "getOrCreateStartTask() failure: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->d(Ljava/lang/String;Ljava/lang/Exception;)Lr62;

    move-result-object v2

    new-instance v3, Ln62;

    invoke-direct {v3, p1, v1}, Ln62;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance v1, LQz1;

    invoke-direct {v1, v2}, LQz1;-><init>(I)V

    invoke-virtual {p1, v1, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_0
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    if-eqz p1, :cond_4

    iget-boolean v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v0, :cond_3

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    goto :goto_2

    :cond_3
    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    invoke-virtual {v0, p1}, LG40;->b(Ljava/lang/Exception;)V

    :goto_2
    const-string v0, "Reload failed"

    invoke-virtual {v5, v0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->d(Ljava/lang/String;Ljava/lang/Exception;)Lr62;

    move-result-object p1

    goto :goto_3

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    :goto_3
    return-object p1

    :pswitch_1
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {v5, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->f(Ljava/lang/Exception;)V

    goto :goto_4

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_4
    const/4 p1, 0x0

    return-object p1

    :pswitch_2
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_d

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    const-string p1, "loadJSBundleFromMetro()"

    invoke-virtual {v5, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    new-instance p1, Lu62;

    invoke-direct {p1}, Lu62;-><init>()V

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v0

    check-cast v1, LJS;

    iget-object v4, v1, LJS;->h:LxS;

    iget-object v0, v1, LJS;->c:Ljava/lang/String;

    if-eqz v0, :cond_b

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LtS;->a:[LtS;

    iget-object v6, v4, LxS;->c:LTs;

    invoke-virtual {v6}, LTs;->Y()Ljava/lang/String;

    move-result-object v6

    const/16 v7, 0x18

    invoke-static {v4, v0, v6, v7}, LxS;->a(LxS;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v6

    new-instance v7, LUz1;

    invoke-direct {v7, v5, v6, v1, p1}, LUz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;LJS;Lu62;)V

    const-string v0, "bundleURL"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->DOWNLOAD_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    :try_start_0
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    move-result v5

    const/4 v8, -0x1

    if-eq v5, v8, :cond_8

    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    move-result v5

    goto :goto_5

    :cond_8
    invoke-virtual {v0}, Ljava/net/URL;->getDefaultPort()I

    move-result v5

    :goto_5
    iget-object v8, v1, LJS;->d:LHS;

    if-eqz v8, :cond_9

    iget-object v9, v1, LJS;->a:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object v0

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ":"

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v5, 0x7f130086

    invoke-virtual {v9, v5, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v5, "getString(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Ll;

    const/16 v9, 0x1d

    invoke-direct {v5, v9, v8, v0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v5}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_9
    iput-boolean v2, v1, LJS;->t:Z

    goto :goto_6

    :catch_0
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "Bundle url format is invalid. \n\n"

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "ReactNative"

    invoke-static {v2, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :goto_6
    new-instance v0, LFr;

    invoke-direct {v0}, LFr;-><init>()V

    new-instance v2, LHS;

    invoke-direct {v2, v1, v0, v7}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v1, v1, LJS;->o:Ljava/io/File;

    new-instance v5, Lokhttp3/Request$Builder;

    invoke-direct {v5}, Lokhttp3/Request$Builder;-><init>()V

    const-string v7, "outputFile"

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v4, LxS;->e:LIr;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v6}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v5

    const-string v6, "Accept"

    const-string v7, "multipart/mixed"

    invoke-virtual {v5, v6, v7}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v5

    invoke-virtual {v5}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v5

    iget-object v6, v4, LIr;->a:Lokhttp3/OkHttpClient;

    invoke-virtual {v6, v5}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v5

    iput-object v5, v4, LIr;->b:Lokhttp3/Call;

    if-eqz v5, :cond_a

    new-instance v3, LGr;

    invoke-direct {v3, v4, v2, v1, v0}, LGr;-><init>(LIr;LHS;Ljava/io/File;LFr;)V

    invoke-interface {v5, v3}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    iget-object p1, p1, Lu62;->a:Ljava/lang/Object;

    check-cast p1, Lr62;

    goto :goto_7

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    sget-object p1, Lr62;->g:Lr62;

    iget-object p1, v5, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    invoke-virtual {p1}, LG40;->a()Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object p1

    invoke-static {p1}, La91;->k(Ljava/lang/Object;)Lr62;

    move-result-object p1

    :goto_7
    return-object p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_11

    check-cast p1, Lcom/facebook/react/bridge/JSBundleLoader;

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    iget-object v3, v5, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    new-instance v4, LOz1;

    invoke-direct {v4, v5, v1}, LOz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {v0, v4}, Loq;->c(LOz1;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lsq;

    invoke-virtual {v7, v3}, Lcom/facebook/react/bridge/ReactContext;->setJSExceptionHandler(Lcom/facebook/react/bridge/JSExceptionHandler;)V

    const-string v0, "Creating ReactInstance"

    const-string v1, "getOrCreateReactInstanceTask()"

    invoke-virtual {v5, v1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v6, Lcom/facebook/react/runtime/ReactInstance;

    iget-object v8, v5, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    iget-object v9, v5, Lcom/facebook/react/runtime/ReactHostImpl;->c:Lcom/facebook/react/fabric/ComponentFactory;

    iget-object v10, v5, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    new-instance v11, LOz1;

    invoke-direct {v11, v5, v2}, LOz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    iget-boolean v12, v5, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    if-nez v0, :cond_e

    invoke-static {}, Lcom/facebook/react/devsupport/InspectorFlags;->getFuseboxEnabled()Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v0, Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    invoke-direct {v0, v5}, Lcom/facebook/react/runtime/ReactHostInspectorTarget;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;)V

    iput-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    :cond_e
    iget-object v13, v5, Lcom/facebook/react/runtime/ReactHostImpl;->w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    invoke-direct/range {v6 .. v13}, Lcom/facebook/react/runtime/ReactInstance;-><init>(Lsq;LG40;Lcom/facebook/react/fabric/ComponentFactory;LBS;LOz1;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)V

    iput-object v6, v5, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v6}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v4, LRz1;

    invoke-direct {v4, v5, v0}, LRz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/ref/WeakReference;)V

    iput-object v4, v5, Lcom/facebook/react/runtime/ReactHostImpl;->s:LRz1;

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->i:LD9;

    iget-object v0, v0, LD9;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_f

    invoke-virtual {v0, v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    iget-object v0, v6, Lcom/facebook/react/runtime/ReactInstance;->e:Lcom/facebook/react/bridge/queue/ReactQueueConfigurationImpl;

    invoke-interface {v0}, Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;->getNativeModulesQueueThread()Lcom/facebook/react/bridge/queue/MessageQueueThread;

    move-result-object v0

    new-instance v4, LeA1;

    const/4 v8, 0x0

    invoke-direct {v4, v6, v8}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/queue/MessageQueueThread;->runOnQueue(Ljava/lang/Runnable;)Z

    const-string v0, "Loading JS Bundle"

    invoke-virtual {v5, v1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "ReactInstance.loadJSBundle"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    new-instance v0, Lty2;

    invoke-direct {v0, v6}, Lty2;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/JSBundleLoader;->loadScript(Lcom/facebook/react/bridge/JSBundleLoaderDelegate;)Ljava/lang/String;

    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string p1, "Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)"

    invoke-virtual {v5, v1, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v7}, LBS;->y(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance p1, LG6;

    const/16 v0, 0x8

    invoke-direct {p1, v0}, LG6;-><init>(I)V

    invoke-virtual {v7, p1}, Lcom/facebook/react/bridge/ReactContext;->runOnJSQueueThread(Ljava/lang/Runnable;)Z

    new-instance p1, LTz1;

    iget-object v0, v5, Lcom/facebook/react/runtime/ReactHostImpl;->y:Lr62;

    if-eqz v0, :cond_10

    goto :goto_8

    :cond_10
    move v2, v8

    :goto_8
    invoke-direct {p1, v6, v7, v2}, LTz1;-><init>(Lcom/facebook/react/runtime/ReactInstance;Lsq;Z)V

    return-object p1

    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
