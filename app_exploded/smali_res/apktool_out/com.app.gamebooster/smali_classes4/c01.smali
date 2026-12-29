.class public final synthetic Lc01;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lc01;->a:I

    iput-object p2, p0, Lc01;->b:Ljava/lang/Object;

    iput-object p3, p0, Lc01;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 8

    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LPA1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, LNA1;

    iget-object v2, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, LPA1;->c:Ljava/util/HashMap;

    iget-object v4, v1, LNA1;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v0, v0, LPA1;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v2

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, "rnfb_"

    iget-object v3, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v3

    :try_start_1
    iget-boolean v4, v0, LPA1;->k:Z

    if-nez v4, :cond_1

    monitor-exit v3

    goto/16 :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_6

    :cond_1
    iget-object v4, v0, LPA1;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/bridge/ReactContext;

    if-nez v4, :cond_2

    iget-object v4, v0, LPA1;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/bridge/ReactContext;

    :cond_2
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {v4}, LPA1;->f(Lcom/facebook/react/bridge/ReactContext;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v3

    iget-object v4, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v4

    :try_start_2
    iget-boolean v5, v0, LPA1;->k:Z

    if-nez v5, :cond_3

    monitor-exit v4

    goto/16 :goto_4

    :catchall_2
    move-exception v0

    goto/16 :goto_5

    :cond_3
    invoke-virtual {v0, v3}, LPA1;->h(Lcom/facebook/react/bridge/ReactContext;)Z

    iget-object v5, v0, LPA1;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/facebook/react/bridge/ReactContext;

    iget-object v6, v0, LPA1;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/facebook/react/bridge/ReactContext;

    iget-object v7, v0, LPA1;->f:Ljava/lang/ref/WeakReference;

    invoke-virtual {v7}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v6, :cond_4

    move-object v3, v6

    goto :goto_3

    :cond_4
    if-nez v3, :cond_5

    :goto_0
    move-object v3, v5

    goto :goto_3

    :cond_5
    if-eqz v5, :cond_8

    if-ne v5, v3, :cond_6

    goto :goto_2

    :cond_6
    if-eqz v7, :cond_7

    if-ne v7, v3, :cond_7

    goto :goto_1

    :cond_7
    iget-boolean v6, v0, LPA1;->j:Z

    if-eqz v6, :cond_9

    :goto_1
    goto :goto_0

    :cond_8
    :goto_2
    if-ne v5, v3, :cond_9

    invoke-virtual {v0}, LPA1;->d()V

    const/4 v5, 0x0

    iput-boolean v5, v0, LPA1;->j:Z

    :cond_9
    :goto_3
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eqz v3, :cond_b

    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_4

    :cond_a
    :try_start_3
    const-class v4, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    invoke-virtual {v3, v4}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v3

    check-cast v3, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v1, LNA1;->a:Ljava/lang/String;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v1, LNA1;->b:Lcom/facebook/react/bridge/WritableMap;

    invoke-interface {v3, v2, v4}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return-void

    :catch_0
    move-exception v2

    const-string v3, "RNFB_EMITTER"

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Error sending Event "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v1, LNA1;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4, v2}, Lio/sentry/android/core/S;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_b
    :goto_4
    iget-object v2, v0, LPA1;->c:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_4
    iget-object v0, v0, LPA1;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v2

    return-void

    :catchall_3
    move-exception v0

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    throw v0

    :goto_5
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0

    :goto_6
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw v0

    :goto_7
    :try_start_7
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, Lc01;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/RewardedShowListener;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/RewardedAd;

    invoke-static {v0, v1}, Lcom/unity3d/ads/RewardedAd;->a(Lcom/unity3d/ads/RewardedShowListener;Lcom/unity3d/ads/RewardedAd;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lsh0;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Lsh0;->Q(Landroid/graphics/Typeface;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lzs1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/remoteconfig/ConfigUpdate;

    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/RemoteConfigKt$configUpdates$1$registration$1;->a(Lzs1;Lcom/google/firebase/remoteconfig/ConfigUpdate;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/ReanimatedModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, v1}, Lcom/swmansion/reanimated/ReanimatedModule;->c(Lcom/swmansion/reanimated/ReanimatedModule;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/ReanimatedModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/UIManager;

    invoke-static {v0, v1}, Lcom/swmansion/reanimated/ReanimatedModule;->b(Lcom/swmansion/reanimated/ReanimatedModule;Lcom/facebook/react/bridge/UIManager;)V

    return-void

    :pswitch_4
    invoke-direct {p0}, Lc01;->a()V

    return-void

    :pswitch_5
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LnA1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/BridgeReactContext;

    :try_start_0
    invoke-virtual {v0, v1}, LnA1;->m(Lcom/facebook/react/bridge/BridgeReactContext;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    iget-object v0, v0, LnA1;->i:LBS;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    :goto_0
    return-void

    :pswitch_6
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LnA1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lgz2;

    sget-object v2, Lcom/facebook/react/bridge/ReactMarkerConstants;->REACT_CONTEXT_THREAD_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    iget-object v2, v0, LnA1;->t:Ljava/lang/Boolean;

    monitor-enter v2

    :catch_1
    :goto_1
    :try_start_1
    iget-object v3, v0, LnA1;->t:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v3, :cond_0

    :try_start_2
    iget-object v3, v0, LnA1;->t:Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->wait()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/4 v2, 0x1

    iput-boolean v2, v0, LnA1;->s:Z

    const/4 v2, -0x4

    const/4 v3, 0x0

    :try_start_4
    invoke-static {v2}, Landroid/os/Process;->setThreadPriority(I)V

    sget-object v2, Lcom/facebook/react/bridge/ReactMarkerConstants;->VM_INIT:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    iget-object v2, v1, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    invoke-interface {v2}, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;->create()Lcom/facebook/react/bridge/JavaScriptExecutor;

    move-result-object v2

    iget-object v1, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/JSBundleLoader;

    invoke-virtual {v0, v2, v1}, LnA1;->c(Lcom/facebook/react/bridge/JavaScriptExecutor;Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/bridge/BridgeReactContext;

    move-result-object v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    :try_start_5
    iput-object v3, v0, LnA1;->d:Ljava/lang/Thread;

    sget-object v2, Lcom/facebook/react/bridge/ReactMarkerConstants;->PRE_SETUP_REACT_CONTEXT_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    new-instance v2, LeA1;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3}, LeA1;-><init>(Ljava/lang/Object;I)V

    new-instance v3, Lc01;

    const/16 v4, 0x17

    invoke-direct {v3, v4, v0, v1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    invoke-static {v2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_2

    :catch_2
    move-exception v1

    iget-object v0, v0, LnA1;->i:LBS;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    goto :goto_2

    :catch_3
    move-exception v1

    const/4 v2, 0x0

    iput-boolean v2, v0, LnA1;->s:Z

    iput-object v3, v0, LnA1;->d:Ljava/lang/Thread;

    iget-object v0, v0, LnA1;->i:LBS;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    :goto_2
    return-void

    :goto_3
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw v0

    :pswitch_7
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v0, v1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->a(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Landroid/app/Activity;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Low1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, Low1;->a:Lpw1;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lpw1;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/R9;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/da;

    invoke-static {v0, v1}, Lcom/ironsource/R9;->b(Lcom/ironsource/R9;Lcom/ironsource/da;)V

    return-void

    :pswitch_a
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/R9;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/R9;->c(Lcom/ironsource/R9;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lbt1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, LVO1;

    iget-object v2, v0, Lbt1;->s:Lxq0;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v2, :cond_1

    move-object v2, v1

    goto :goto_4

    :cond_1
    new-instance v2, Lgl;

    invoke-direct {v2, v3, v4}, Lgl;-><init>(J)V

    :goto_4
    iput-object v2, v0, Lbt1;->A:LVO1;

    invoke-interface {v1}, LVO1;->k()J

    move-result-wide v5

    iput-wide v5, v0, Lbt1;->B:J

    iget-boolean v2, v0, Lbt1;->H:Z

    const/4 v5, 0x1

    if-nez v2, :cond_2

    invoke-interface {v1}, LVO1;->k()J

    move-result-wide v6

    cmp-long v2, v6, v3

    if-nez v2, :cond_2

    move v2, v5

    goto :goto_5

    :cond_2
    const/4 v2, 0x0

    :goto_5
    iput-boolean v2, v0, Lbt1;->C:Z

    if-eqz v2, :cond_3

    const/4 v5, 0x7

    :cond_3
    iput v5, v0, Lbt1;->D:I

    iget-boolean v2, v0, Lbt1;->w:Z

    if-eqz v2, :cond_4

    iget-object v2, v0, Lbt1;->g:Let1;

    iget-wide v3, v0, Lbt1;->B:J

    invoke-interface {v1}, LVO1;->g()Z

    move-result v1

    iget-boolean v0, v0, Lbt1;->C:Z

    invoke-virtual {v2, v3, v4, v1, v0}, Let1;->w(JZZ)V

    goto :goto_6

    :cond_4
    invoke-virtual {v0}, Lbt1;->y()V

    :goto_6
    return-void

    :pswitch_c
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lrs1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, LTu2;

    iget-object v2, v0, Lrs1;->k:Ljava/lang/Object;

    monitor-enter v2

    :try_start_7
    iget-object v0, v0, Lrs1;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LN20;

    const/4 v4, 0x0

    invoke-interface {v3, v1, v4}, LN20;->a(LTu2;Z)V

    goto :goto_7

    :catchall_1
    move-exception v0

    goto :goto_8

    :cond_5
    monitor-exit v2

    return-void

    :goto_8
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    throw v0

    :pswitch_d
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LAA0;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$runnable"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xa

    :try_start_8
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :catchall_2
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_e
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/ui/PlayerView;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    invoke-static {v0, v1}, Landroidx/media3/ui/PlayerView;->a(Landroidx/media3/ui/PlayerView;Landroid/graphics/Bitmap;)V

    return-void

    :pswitch_f
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/P9;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/P9;->h(Lcom/ironsource/P9;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_10
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LiP1;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lme1;

    sget-object v2, LTi2;->a:LTi2;

    check-cast v0, LhP1;

    invoke-virtual {v0, v1, v2}, LhP1;->g(Ljava/lang/Object;Ljava/lang/Object;)I

    return-void

    :pswitch_11
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/NetworkTypeObserver;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/NetworkTypeObserver$Listener;

    invoke-static {v0, v1}, Landroidx/media3/common/util/NetworkTypeObserver;->a(Landroidx/media3/common/util/NetworkTypeObserver;Landroidx/media3/common/util/NetworkTypeObserver$Listener;)V

    return-void

    :pswitch_12
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/ramcleaner/NativeRamCleanerModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/ramcleaner/NativeRamCleanerModule;->a(Lcom/app/gamebooster/turbomodule/ramcleaner/NativeRamCleanerModule;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_13
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lio/invertase/firebase/utils/NativeRNFBTurboUtils;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1}, Lio/invertase/firebase/utils/NativeRNFBTurboUtils;->b(Lio/invertase/firebase/utils/NativeRNFBTurboUtils;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_14
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1}, Lio/invertase/firebase/analytics/NativeRNFBTurboAnalytics;->f(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_15
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->e(Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;Lcom/facebook/react/runtime/ReactHostImpl;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->d(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    return-void

    :pswitch_17
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, LGz1;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->b(Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;LGz1;)V

    return-void

    :pswitch_18
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/logging/NativeLoggingModule;->a(Ljava/util/ArrayList;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_19
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/deviceinfo/NativeDeviceInfoModule;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/deviceinfo/NativeDeviceInfoModule;->a(Lcom/app/gamebooster/turbomodule/deviceinfo/NativeDeviceInfoModule;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, LL41;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Ld20;

    invoke-virtual {v0, v1}, LL41;->k(Ld20;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lwb0;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/String;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "$tables"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Lwb0;->c:Ljava/lang/Object;

    check-cast v0, Lnz0;

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "tables"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, Lnz0;->j:LfL1;

    monitor-enter v1

    :try_start_9
    iget-object v0, v0, Lnz0;->j:LfL1;

    invoke-virtual {v0}, LfL1;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    move-object v2, v0

    check-cast v2, LbL1;

    invoke-virtual {v2}, LbL1;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-virtual {v2}, LbL1;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    const-string v3, "(observer, wrapper)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LL21;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lmz0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    goto :goto_9

    :catchall_3
    move-exception v0

    goto :goto_a

    :cond_6
    monitor-exit v1

    return-void

    :goto_a
    monitor-exit v1

    throw v0

    :pswitch_1c
    iget-object v0, p0, Lc01;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/common/futures/SimpleSettableFuture;

    iget-object v1, p0, Lc01;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/Callable;

    invoke-static {v0, v1}, Lcom/facebook/react/bridge/queue/MessageQueueThreadImpl;->b(Lcom/facebook/react/common/futures/SimpleSettableFuture;Ljava/util/concurrent/Callable;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
