.class public final synthetic LoV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LoV0;->a:I

    iput-object p1, p0, LoV0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, LoV0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lhz1;

    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    iget-object v0, v0, Lhz1;->e:LUA1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v1, v0, LnA1;->s:Z

    const-string v2, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call."

    invoke-static {v1, v2}, LR81;->l(ZLjava/lang/String;)V

    invoke-virtual {v0}, LnA1;->k()V

    :cond_1
    return-void

    :pswitch_0
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lzy1;

    invoke-virtual {v2}, Lzy1;->getMainComponentName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Lzy1;->composeLaunchOptions()Landroid/os/Bundle;

    move-result-object v5

    iget-object v1, v2, Lzy1;->a:Landroid/app/Activity;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-static {}, Lcom/facebook/react/views/view/WindowUtilKt;->isEdgeToEdgeFeatureFlagOn()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {v1}, Lcom/facebook/react/views/view/WindowUtilKt;->enableEdgeToEdge(Landroid/view/Window;)V

    :cond_2
    invoke-virtual {v2}, Lzy1;->isWideColorGamutEnabled()Z

    move-result v3

    if-eqz v3, :cond_3

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/view/Window;->setColorMode(I)V

    :cond_3
    invoke-static {}, LZI;->r()Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v1, Lhz1;

    invoke-virtual {v2}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v3

    invoke-virtual {v2}, Lzy1;->getReactHost()LGz1;

    move-result-object v4

    invoke-direct {v1, v3, v4, v5}, Lhz1;-><init>(Landroid/app/Activity;LGz1;Landroid/os/Bundle;)V

    iput-object v1, v2, Lzy1;->e:Lhz1;

    goto :goto_1

    :cond_4
    new-instance v1, Lyy1;

    invoke-virtual {v2}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v3

    invoke-virtual {v2}, Lzy1;->getReactNativeHost()LUA1;

    move-result-object v4

    invoke-virtual {v2}, Lzy1;->isFabricEnabled()Z

    move-result v6

    invoke-direct/range {v1 .. v6}, Lyy1;-><init>(Lzy1;Landroid/app/Activity;LUA1;Landroid/os/Bundle;Z)V

    iput-object v1, v2, Lzy1;->e:Lhz1;

    :goto_1
    if-eqz v0, :cond_5

    invoke-virtual {v2, v0}, Lzy1;->loadApp(Ljava/lang/String;)V

    :cond_5
    return-void

    :pswitch_1
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LRI0;

    check-cast v0, LTe;

    invoke-virtual {v0}, LTe;->i()V

    return-void

    :pswitch_2
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lay1;

    invoke-virtual {v0}, Lay1;->m()V

    return-void

    :pswitch_3
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    invoke-static {v0}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->e(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LOw1;

    iget-object v0, v0, LOw1;->c:LNw1;

    if-eqz v0, :cond_6

    iget v1, v0, Ljg0;->f:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_6

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljg0;->a(Z)V

    invoke-virtual {v0}, Ljg0;->k()V

    :cond_6
    return-void

    :pswitch_5
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-static {v0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->a(Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v1, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    iget v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->b:I

    const/4 v3, 0x1

    if-nez v2, :cond_7

    iput-boolean v3, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->c:Z

    sget-object v2, LEN0;->ON_PAUSE:LEN0;

    invoke-virtual {v1, v2}, LZN0;->e(LEN0;)V

    :cond_7
    iget v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->a:I

    if-nez v2, :cond_8

    iget-boolean v2, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->c:Z

    if-eqz v2, :cond_8

    sget-object v2, LEN0;->ON_STOP:LEN0;

    invoke-virtual {v1, v2}, LZN0;->e(LEN0;)V

    iput-boolean v3, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->d:Z

    :cond_8
    return-void

    :pswitch_7
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/ui/PlayerView;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_8
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lnp1;

    invoke-virtual {v0}, Lnp1;->o()V

    return-void

    :pswitch_9
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/shopify/reactnative/skia/PlatformContext;

    invoke-static {v0}, Lcom/shopify/reactnative/skia/PlatformContext;->a(Lcom/shopify/reactnative/skia/PlatformContext;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/app/Dialog;

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    :cond_9
    const/4 v1, 0x0

    iput-object v1, v0, LbA2;->b:Ljava/lang/Object;

    return-void

    :pswitch_b
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lem1;

    iget-object v0, v0, Lem1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    const-string v2, "LOCATION_HELPER_TIMEOUT"

    const-wide/16 v3, 0x2710

    invoke-virtual {v1, v2, v3, v4}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v8

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    const-string v2, "LOCATION_HELPER_MAX_VALID_TIME_MS"

    const-wide/32 v3, 0xea60

    invoke-virtual {v1, v2, v3, v4}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v10

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1}, LDz2;->d()I

    move-result v6

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    iget-object v1, v1, LDz2;->b:Landroid/content/Context;

    invoke-static {v1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "LOCATION_HELPER_MAX_VALID_ACCURACY"

    const/16 v3, 0x1f4

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v7

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v5

    invoke-virtual/range {v5 .. v11}, LSx2;->c(IIJJ)Landroid/location/Location;

    move-result-object v1

    if-eqz v1, :cond_a

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->g:Lsr2;

    invoke-virtual {v0, v1}, Lsr2;->n(Landroid/location/Location;)V

    :cond_a
    return-void

    :pswitch_c
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lkl1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lkl1;->a(Z)V

    return-void

    :pswitch_d
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LC71;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LC71;->setDidSetInitialIndex(Z)V

    return-void

    :pswitch_e
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LGo2;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-static {v3, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->measure(II)V

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/View;->layout(IIII)V

    return-void

    :pswitch_f
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lokhttp3/Call;

    invoke-interface {v0}, Lokhttp3/Call;->cancel()V

    return-void

    :pswitch_10
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/onesignal/NotificationOpenedActivityHMS;

    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "activity"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    :cond_b
    return-void

    :pswitch_11
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "activity"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-nez v1, :cond_c

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_c

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    :cond_c
    return-void

    :pswitch_12
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;->a(Lcom/app/gamebooster/turbomodule/webview/NativeWebViewModule;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/logging/NativeLoggingModule;->b(Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LI01;

    iget-object v0, v0, LI01;->d:Lp8;

    invoke-virtual {v0}, Lp8;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeG0;

    if-eqz v0, :cond_d

    const/4 v1, 0x0

    iput-boolean v1, v0, LeG0;->n:Z

    :cond_d
    return-void

    :pswitch_15
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LeG0;

    const-wide/16 v1, 0x0

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2, v1}, LeG0;->g(Ljava/lang/Boolean;Ljava/lang/Double;)V

    return-void

    :pswitch_16
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/communicator/CommunicatorMessageImpl;

    invoke-static {v0}, Lcom/applovin/impl/communicator/MessagingServiceImpl;->d(Lcom/applovin/impl/communicator/CommunicatorMessageImpl;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/common/futures/SimpleSettableFuture;

    invoke-static {v0}, Lcom/facebook/react/bridge/queue/MessageQueueThreadImpl$Companion;->a(Lcom/facebook/react/common/futures/SimpleSettableFuture;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/queue/MessageQueueThreadImpl;

    invoke-static {v0}, Lcom/facebook/react/bridge/queue/MessageQueueThreadImpl;->a(Lcom/facebook/react/bridge/queue/MessageQueueThreadImpl;)V

    return-void

    :pswitch_19
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/MaxNativeAdView;

    invoke-static {v0}, Lcom/applovin/mediation/nativeAds/MaxNativeAdView;->c(Lcom/applovin/mediation/nativeAds/MaxNativeAdView;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;

    invoke-static {v0}, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;->c(Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-static {v0}, Lcom/google/android/material/button/MaterialButton;->a(Lcom/google/android/material/button/MaterialButton;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, LoV0;->b:Ljava/lang/Object;

    check-cast v0, LqV0;

    invoke-virtual {v0}, LqV0;->a()V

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
