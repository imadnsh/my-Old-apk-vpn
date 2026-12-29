.class public final synthetic Lhr2;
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

    .line 1
    iput p1, p0, Lhr2;->a:I

    iput-object p2, p0, Lhr2;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhr2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/We;Lcom/ironsource/Je;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lhr2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhr2;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhr2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/p0;Lio/sentry/p0;)V
    .locals 0

    .line 3
    const/16 p1, 0x19

    iput p1, p0, Lhr2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lhr2;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhr2;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lhr2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-boolean v2, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->d:Z

    if-eqz v2, :cond_2

    invoke-virtual {v0, v1}, Lio/sentry/android/core/FeedbackShakeIntegration;->c(Landroid/app/Activity;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :try_start_0
    iget-object v3, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->g:Lio/sentry/B0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lio/sentry/android/core/L0;

    invoke-direct {v3, v1}, Lio/sentry/android/core/L0;-><init>(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v3}, Lio/sentry/android/core/L0;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    move-object v2, v3

    goto :goto_0

    :catchall_1
    move-exception v1

    :goto_0
    if-eqz v2, :cond_1

    invoke-virtual {v0, v2}, Lio/sentry/android/core/FeedbackShakeIntegration;->g(Lio/sentry/android/core/L0;)V

    :cond_1
    iget-object v0, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to show feedback dialog on shake."

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/FeedbackShakeIntegration;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v2, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->b:Lio/sentry/android/core/G0;

    iget-object v0, v0, Lio/sentry/android/core/FeedbackShakeIntegration;->a:Landroid/app/Application;

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    monitor-enter v2

    :try_start_2
    iput-object v1, v2, Lio/sentry/android/core/G0;->f:Lio/sentry/ILogger;

    invoke-virtual {v2, v0}, Lio/sentry/android/core/G0;->b(Landroid/content/Context;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit v2

    return-void

    :catchall_2
    move-exception v0

    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v0

    :pswitch_1
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/I;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/ILogger;

    invoke-virtual {v0, v1}, Lio/sentry/android/core/I;->e(Lio/sentry/ILogger;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/AnrIntegration;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v2, v0, Lio/sentry/android/core/AnrIntegration;->c:Lio/sentry/util/a;

    invoke-virtual {v2}, Lio/sentry/util/a;->c()V

    :try_start_4
    iget-boolean v3, v0, Lio/sentry/android/core/AnrIntegration;->b:Z

    if-nez v3, :cond_3

    invoke-virtual {v0, v1}, Lio/sentry/android/core/AnrIntegration;->c(Lio/sentry/android/core/SentryAndroidOptions;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    return-void

    :goto_3
    :try_start_5
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_4

    :catchall_4
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw v0

    :pswitch_3
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/p0;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/p0;

    invoke-static {v0, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->e(Lio/sentry/p0;Lio/sentry/p0;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/ShutdownHookIntegration;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v2, v0, Lio/sentry/ShutdownHookIntegration;->a:Ljava/lang/Runtime;

    iget-object v0, v0, Lio/sentry/ShutdownHookIntegration;->b:Ljava/lang/Thread;

    invoke-virtual {v2, v0}, Ljava/lang/Runtime;->addShutdownHook(Ljava/lang/Thread;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "ShutdownHookIntegration installed."

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "ShutdownHook"

    invoke-static {v0}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/L1;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/l0;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v2

    invoke-interface {v1, v2, v3}, Lio/sentry/l0;->b(J)V

    return-void

    :pswitch_6
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/h0;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/hardware/SensorEventListener;

    invoke-static {v0, v1}, Lcom/applovin/impl/h0;->b(Lcom/applovin/impl/h0;Landroid/hardware/SensorEventListener;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/h0;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/o9;

    invoke-static {v0, v1}, Lcom/ironsource/h0;->b(Lcom/ironsource/h0;Lcom/ironsource/o9;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lcom/applovin/impl/mediation/h;->f(Lcom/applovin/impl/mediation/h;Ljava/lang/Runnable;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Liy2;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v2}, LNx2;->a(Landroid/content/Context;Ljava/lang/Boolean;)Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v0

    new-instance v2, Landroid/os/Message;

    invoke-direct {v2}, Landroid/os/Message;-><init>()V

    iput-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    return-void

    :pswitch_a
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/platform/c;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, LBE;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/platform/c;->a(Lcom/vungle/ads/internal/platform/c;LBE;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/c;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/g3;

    invoke-static {v0, v1}, Lcom/applovin/impl/mediation/c;->a(Lcom/applovin/impl/mediation/c;Lcom/applovin/impl/g3;)V

    return-void

    :pswitch_c
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/b;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/g3;

    invoke-static {v0, v1}, Lcom/applovin/impl/mediation/b;->a(Lcom/applovin/impl/mediation/b;Lcom/applovin/impl/g3;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/session/b;->a(Ljava/io/File;Ljava/lang/String;)V

    return-void

    :pswitch_e
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/nativeAd/b;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/nativeAd/b;->e(Lcom/applovin/impl/sdk/nativeAd/b;Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;)V

    return-void

    :pswitch_f
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/BidTokenCallback;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/a3;->a(Lcom/vungle/ads/BidTokenCallback;Lkotlin/Lazy;)V

    return-void

    :pswitch_10
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/adview/a;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v1}, Lcom/applovin/impl/adview/a;->o(Lcom/applovin/impl/adview/a;Lcom/applovin/sdk/AppLovinAd;)V

    return-void

    :pswitch_11
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/adview/a;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/webkit/WebView;

    invoke-static {v0, v1}, Lcom/applovin/impl/adview/a;->s(Lcom/applovin/impl/adview/a;Landroid/webkit/WebView;)V

    return-void

    :pswitch_12
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/adview/a;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/MotionEvent;

    invoke-static {v0, v1}, Lcom/applovin/impl/adview/a;->a(Lcom/applovin/impl/adview/a;Landroid/view/MotionEvent;)V

    return-void

    :pswitch_13
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/ref/WeakReference;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1}, Lcom/ironsource/Xf;->b(Ljava/lang/ref/WeakReference;Lkotlin/jvm/functions/Function1;)V

    return-void

    :pswitch_14
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Oe;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0, v1}, Lcom/ironsource/Xe;->e(Lcom/ironsource/Oe;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_15
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/lf;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Oe;

    invoke-static {v0, v1}, Lcom/ironsource/Xe;->b(Lcom/ironsource/lf;Lcom/ironsource/Oe;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, LAv2;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v0, v0, LAv2;->q:LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    instance-of v0, v0, LD0;

    if-eqz v0, :cond_4

    const/4 v0, 0x1

    invoke-interface {v1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_4
    return-void

    :pswitch_17
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, LQu2;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, LnS1;

    iget-object v2, v0, LQu2;->a:LnS1;

    iget-object v2, v2, La1;->a:Ljava/lang/Object;

    instance-of v2, v2, LD0;

    if-nez v2, :cond_5

    iget-object v0, v0, LQu2;->d:LBP0;

    invoke-virtual {v0}, LBP0;->getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    invoke-virtual {v1, v0}, LnS1;->j(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    goto :goto_5

    :cond_5
    const/4 v0, 0x1

    invoke-virtual {v1, v0}, La1;->cancel(Z)Z

    :goto_5
    return-void

    :pswitch_18
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_19
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/He;

    invoke-static {v0, v1}, Lcom/ironsource/We$b;->b(Lkotlin/jvm/functions/Function1;Lcom/ironsource/He;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Je;

    invoke-static {v0, v1}, Lcom/ironsource/We$b;->c(Lkotlin/jvm/functions/Function1;Lcom/ironsource/Je;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    iget-object v1, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Je;

    invoke-static {v0, v1}, Lcom/ironsource/We;->i(Lcom/ironsource/We;Lcom/ironsource/Je;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, Lhr2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Re;

    iget-object v1, p0, Lhr2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/We;

    invoke-static {v0, v1}, Lcom/ironsource/We;->e(Lcom/ironsource/Re;Lcom/ironsource/We;)V

    return-void

    nop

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
