.class public final synthetic LQI1;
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

    iput p1, p0, LQI1;->a:I

    iput-object p2, p0, LQI1;->b:Ljava/lang/Object;

    iput-object p3, p0, LQI1;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LQI1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1}, Len2;->onVideoDecoderReleased(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Exception;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1}, Len2;->onVideoCodecError(Ljava/lang/Exception;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/VideoSize;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1}, Len2;->onVideoSizeChanged(Landroidx/media3/common/VideoSize;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/wg;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/environment/thread/a;

    invoke-static {v0, v1}, Lcom/ironsource/Vf;->b(Lcom/ironsource/wg;Lcom/ironsource/environment/thread/a;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/utils/AdaptyLogLevel;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lte0;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->a(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, [B

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    :try_start_0
    invoke-virtual {v1, v0}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    :try_start_1
    invoke-virtual {v1}, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    :try_start_2
    const-string v2, "JavaScriptEngineUtils"

    const-string v3, "Writing to outputStream failed"

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catch_1
    :goto_1
    return-void

    :goto_2
    :try_start_3
    invoke-virtual {v1}, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    throw v0

    :pswitch_5
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LmS1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->b(LmS1;Lcom/google/common/util/concurrent/ListenableFuture;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/IUnityAdsLoadListener;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/services/ads/UnityAdsImplementation;->a(Lcom/unity3d/ads/IUnityAdsLoadListener;Ljava/lang/String;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, LDQ1;

    const-string v2, "$command"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "this$0"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_4
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    invoke-virtual {v1}, LDQ1;->a()V

    return-void

    :catchall_1
    move-exception v0

    invoke-virtual {v1}, LDQ1;->a()V

    throw v0

    :pswitch_8
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LyU;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, LRZ1;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "$token"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LyU;->c:Ljava/lang/Object;

    check-cast v0, LhL1;

    const/4 v2, 0x3

    invoke-virtual {v0, v1, v2}, LhL1;->g(LRZ1;I)V

    return-void

    :pswitch_9
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Callable;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lu62;

    new-instance v2, Lp62;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, Lp62;-><init>(Lu62;I)V

    :try_start_5
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr62;

    iget-object v3, v0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v3
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    :try_start_6
    iget-object v4, v0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    iget-boolean v5, v0, Lr62;->b:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    monitor-exit v4

    if-eqz v5, :cond_0

    invoke-virtual {v2, v0}, Lp62;->a(Lr62;)Ljava/lang/Object;

    goto :goto_3

    :catchall_2
    move-exception v0

    goto :goto_4

    :cond_0
    iget-object v0, v0, Lr62;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :goto_3
    :try_start_9
    monitor-exit v3
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_4
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    goto :goto_6

    :catch_3
    move-exception v0

    goto :goto_5

    :catchall_3
    move-exception v0

    :try_start_a
    monitor-exit v4

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    :goto_4
    :try_start_b
    monitor-exit v3

    throw v0
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_4
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_3

    :goto_5
    invoke-virtual {v1, v0}, Lu62;->d(Ljava/lang/Exception;)V

    goto :goto_6

    :catch_4
    invoke-virtual {v1}, Lu62;->c()V

    :goto_6
    return-void

    :pswitch_a
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lp52;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Lp52;->setIcon(Landroid/graphics/drawable/Drawable;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Ta;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, LqN0;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->m(Lcom/ironsource/Ta;LqN0;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Ta;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->q(Lcom/ironsource/Ta;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LnN0;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->o(LnN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/T9;

    invoke-static {v0, v1}, Lcom/ironsource/T9;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/T9;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LJy0;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/T9;

    invoke-static {v0, v1}, Lcom/ironsource/T9;->b(LJy0;Lcom/ironsource/T9;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LJ02;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0}, LJ02;->a()LWt2;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v2, "dark-content"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0, v1}, LWt2;->b(Z)V

    :cond_1
    return-void

    :pswitch_11
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LQU1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewGroup;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-ge v2, v3, :cond_2

    iget-object v0, v0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, LhJ1;

    invoke-virtual {v0}, LhJ1;->k()V

    goto :goto_7

    :cond_2
    invoke-static {v1}, LLo1;->t(Landroid/view/ViewGroup;)Landroid/window/SplashScreenView;

    move-result-object v0

    invoke-static {v0}, LLo1;->A(Landroid/window/SplashScreenView;)V

    :goto_7
    return-void

    :pswitch_12
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LQU1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, LqU1;

    const-string v2, "$splashScreenViewProvider"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "$finalListener"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LQU1;->a:Ljava/lang/Object;

    check-cast v2, LhJ1;

    invoke-virtual {v2}, LhJ1;->i()Landroid/view/ViewGroup;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->bringToFront()V

    invoke-virtual {v1, v0}, LqU1;->c(LQU1;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, LjY1;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/SurfaceTexture;

    iget-object v2, v0, LjY1;->g:Landroid/graphics/SurfaceTexture;

    iget-object v3, v0, LjY1;->h:Landroid/view/Surface;

    new-instance v4, Landroid/view/Surface;

    invoke-direct {v4, v1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    iput-object v1, v0, LjY1;->g:Landroid/graphics/SurfaceTexture;

    iput-object v4, v0, LjY1;->h:Landroid/view/Surface;

    iget-object v0, v0, LjY1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiY1;

    invoke-interface {v1, v4}, LiY1;->onVideoSurfaceCreated(Landroid/view/Surface;)V

    goto :goto_8

    :cond_3
    if-eqz v2, :cond_4

    invoke-virtual {v2}, Landroid/graphics/SurfaceTexture;->release()V

    :cond_4
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Landroid/view/Surface;->release()V

    :cond_5
    return-void

    :pswitch_14
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/location/Location;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/SpeedcheckerSDK;->a(Landroid/content/Context;Landroid/location/Location;)V

    return-void

    :pswitch_15
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/SimpleBasePlayer;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-static {v0, v1}, Landroidx/media3/common/SimpleBasePlayer;->p(Landroidx/media3/common/SimpleBasePlayer;Lcom/google/common/util/concurrent/ListenableFuture;)V

    return-void

    :pswitch_16
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/layoutReanimation/SharedTransitionManager;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewParent;

    invoke-static {v0, v1}, Lcom/swmansion/reanimated/layoutReanimation/SharedTransitionManager;->a(Lcom/swmansion/reanimated/layoutReanimation/SharedTransitionManager;Landroid/view/ViewParent;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/IUnityAdsInitializationListener;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/properties/SdkProperties;->b(Lcom/unity3d/ads/IUnityAdsInitializationListener;Ljava/lang/String;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/InitializationListener;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/properties/SdkProperties;->c(Lcom/unity3d/ads/InitializationListener;Ljava/lang/String;)V

    return-void

    :pswitch_19
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/S2;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Sg;

    invoke-static {v0, v1}, Lcom/ironsource/S2;->Q(Lcom/ironsource/S2;Lcom/ironsource/Sg;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/S2;

    invoke-static {v0, v1}, Lcom/ironsource/S2;->P(Ljava/lang/Throwable;Lcom/ironsource/S2;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/S2;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-static {v0, v1}, Lcom/ironsource/S2;->N(Lcom/ironsource/S2;Ljava/util/Map;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, LQI1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/RewardedOffersShowListener;

    iget-object v1, p0, LQI1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/RewardedOffersAd;

    invoke-static {v0, v1}, Lcom/unity3d/ads/RewardedOffersAd;->a(Lcom/unity3d/ads/RewardedOffersShowListener;Lcom/unity3d/ads/RewardedOffersAd;)V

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
