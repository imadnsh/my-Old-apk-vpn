.class public final synthetic Lio/sentry/android/core/J0;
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

    iput p1, p0, Lio/sentry/android/core/J0;->a:I

    iput-object p2, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, Lio/sentry/android/core/J0;->a:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/x0;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/ironsource/ob$a;->b(Lcom/ironsource/x0;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    invoke-static {v0, v1}, Lcom/ironsource/ob;->e(Lcom/ironsource/ob;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/k0;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/ob;

    invoke-static {v0, v1}, Lcom/ironsource/ob;->l(Lcom/ironsource/k0;Lcom/ironsource/ob;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, LoN0;

    invoke-static {v0, v1}, Lcom/ironsource/ob;->b(Lcom/ironsource/ob;LoN0;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/o;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/o;->b(Lcom/applovin/impl/sdk/o;Ljava/lang/Long;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/m;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinBidTokenCollectionListener;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/m;->c(Lcom/applovin/impl/sdk/m;Lcom/applovin/sdk/AppLovinBidTokenCollectionListener;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/l8;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-static {v0, v1}, Lcom/applovin/impl/l8;->a(Lcom/applovin/impl/l8;Ljava/lang/ref/WeakReference;)V

    return-void

    :pswitch_6
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/l6;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/mediation/MaxErrorImpl;

    invoke-static {v0, v1}, Lcom/applovin/impl/l6;->f(Lcom/applovin/impl/l6;Lcom/applovin/impl/mediation/MaxErrorImpl;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/l;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/l;->n(Lcom/applovin/impl/sdk/l;Lcom/applovin/sdk/AppLovinSdkInitializationConfiguration;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/l;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/l;->m(Lcom/applovin/impl/sdk/l;Ljava/lang/String;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/k9;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Set;

    invoke-static {v0, v1}, Lcom/ironsource/k9;->b(Lcom/ironsource/k9;Ljava/util/Set;)V

    return-void

    :pswitch_a
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/k9;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    invoke-static {v0, v1}, Lcom/ironsource/k9;->c(Lcom/ironsource/k9;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k6;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/mediation/MaxErrorImpl;

    invoke-static {v0, v1}, Lcom/applovin/impl/k6;->e(Lcom/applovin/impl/k6;Lcom/applovin/impl/mediation/MaxErrorImpl;)V

    return-void

    :pswitch_c
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k4;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/webkit/WebView;

    invoke-static {v0, v1}, Lcom/applovin/impl/k4;->c(Lcom/applovin/impl/k4;Landroid/webkit/WebView;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k4;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/applovin/impl/k4;->g(Lcom/applovin/impl/k4;Ljava/lang/String;)V

    return-void

    :pswitch_e
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, LRw2;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v0, v1}, LRw2;->e([Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    return-void

    :pswitch_f
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/load/l;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/load/k;->a(Lcom/vungle/ads/internal/load/l;Ljava/lang/Throwable;)V

    return-void

    :pswitch_10
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/N2;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/q2;

    invoke-static {v0, v1}, Lcom/ironsource/jc$a;->d(Lcom/ironsource/N2;Lcom/ironsource/q2;)V

    return-void

    :pswitch_11
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/c2;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    :try_start_0
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v2

    new-instance v3, Lio/sentry/react/o;

    invoke-direct {v3, v0, v1}, Lio/sentry/react/o;-><init>(Lio/sentry/c2;Lcom/facebook/react/bridge/Promise;)V

    invoke-virtual {v2, v3}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v2, "Failed to receive the instance of Choreographer"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void

    :pswitch_12
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/lang/Runnable;

    iget-object v0, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/android/replay/util/e;

    :try_start_1
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    iget-object v2, v2, Lio/sentry/android/replay/util/e;->b:Lio/sentry/U2;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Failed to execute task "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    instance-of v5, v1, Lio/sentry/android/replay/util/f;

    if-eqz v5, :cond_0

    check-cast v1, Lio/sentry/android/replay/util/f;

    iget-object v1, v1, Lio/sentry/android/replay/util/f;->a:Ljava/lang/String;

    goto :goto_1

    :cond_0
    const-string v1, ""

    :goto_1
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void

    :pswitch_13
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/t;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/U2;

    :try_start_2
    invoke-virtual {v0}, Lio/sentry/android/core/t;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to execute task ReplayIntegration.finalize_previous_replay"

    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    return-void

    :pswitch_14
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/capture/e;

    invoke-static {v0}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    const/4 v0, -0x1

    invoke-virtual {v1, v0}, Lio/sentry/android/replay/capture/c;->k(I)V

    return-void

    :pswitch_15
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/c;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Date;

    invoke-virtual {v0, v1}, Lio/sentry/android/replay/capture/c;->m(Ljava/util/Date;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/android/replay/ReplayIntegration;

    iget-object v0, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/util/concurrent/CountDownLatch;

    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    :try_start_3
    invoke-virtual {v2}, Lio/sentry/android/replay/ReplayIntegration;->g0()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    invoke-virtual {v2, v1}, Lio/sentry/android/replay/ReplayIntegration;->l0(Z)V

    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :catchall_2
    move-exception v0

    invoke-virtual {v2, v1}, Lio/sentry/android/replay/ReplayIntegration;->l0(Z)V

    invoke-virtual {v3}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    throw v0

    :pswitch_17
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/ndk/d;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    iget-object v2, v1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v2}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v1, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {v1}, Lio/sentry/j3;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v1}, Lio/sentry/ndk/NativeScope;->nativeSetTrace(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_18
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/android/ndk/d;

    iget-object v0, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lio/sentry/g;

    iget-object v4, v2, Lio/sentry/android/ndk/d;->a:Lio/sentry/U2;

    iget-object v0, v3, Lio/sentry/g;->i:Lio/sentry/t2;

    const/4 v5, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    move-object v6, v0

    goto :goto_4

    :cond_1
    move-object v6, v5

    :goto_4
    invoke-virtual {v3}, Lio/sentry/g;->c()Ljava/util/Date;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/config/a;->D(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v10

    :try_start_4
    invoke-virtual {v3}, Lio/sentry/g;->b()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_2

    invoke-virtual {v4}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v7

    invoke-interface {v7, v0}, Lio/sentry/n0;->e(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v0

    goto :goto_6

    :cond_2
    :goto_5
    move-object v11, v5

    goto :goto_7

    :goto_6
    invoke-virtual {v4}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v8, "Breadcrumb data is not serializable."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v4, v7, v0, v8, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_5

    :goto_7
    iget-object v0, v2, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    iget-object v7, v3, Lio/sentry/g;->d:Ljava/lang/String;

    iget-object v8, v3, Lio/sentry/g;->g:Ljava/lang/String;

    iget-object v9, v3, Lio/sentry/g;->e:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {v6 .. v11}, Lio/sentry/ndk/NativeScope;->nativeAddBreadcrumb(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_19
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/ndk/d;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/protocol/I;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    if-nez v1, :cond_3

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/ndk/NativeScope;->nativeRemoveUser()V

    goto :goto_8

    :cond_3
    iget-object v2, v1, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    iget-object v3, v1, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    iget-object v4, v1, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    iget-object v1, v1, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v3, v4, v1}, Lio/sentry/ndk/NativeScope;->nativeSetUser(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_8
    return-void

    :pswitch_1a
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/core/internal/util/p;

    iget-object v0, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lio/sentry/ILogger;

    :try_start_5
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    iput-object v0, v1, Lio/sentry/android/core/internal/util/p;->k:Landroid/view/Choreographer;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_9

    :catchall_4
    move-exception v0

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported."

    invoke-interface {v2, v3, v4, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_9
    :try_start_6
    const-class v0, Landroid/view/Choreographer;

    const-string v3, "mLastFrameTimeNanos"

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    iput-object v0, v1, Lio/sentry/android/core/internal/util/p;->l:Ljava/lang/reflect/Field;

    iget-object v0, v1, Lio/sentry/android/core/internal/util/p;->l:Ljava/lang/reflect/Field;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_6 .. :try_end_6} :catch_1

    goto :goto_a

    :catch_1
    move-exception v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Unable to get the frame timestamp from the choreographer: "

    invoke-interface {v2, v1, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_a
    return-void

    :pswitch_1b
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;

    iget-object v2, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/anr/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v2, :cond_4

    goto :goto_b

    :cond_4
    :try_start_7
    invoke-virtual {v2}, Lio/sentry/android/core/anr/d;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    goto :goto_b

    :catch_2
    iget-object v0, v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;->i:Lio/sentry/ILogger;

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to close AnrProfileManager"

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_b
    return-void

    :pswitch_1c
    iget-object v0, p0, Lio/sentry/android/core/J0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/L0;

    iget-object v1, p0, Lio/sentry/android/core/J0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v0}, Lio/sentry/android/core/L0;->show()V

    :cond_5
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
