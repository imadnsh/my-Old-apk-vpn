.class public final synthetic Ll;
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
    iput p1, p0, Ll;->a:I

    iput-object p2, p0, Ll;->b:Ljava/lang/Object;

    iput-object p3, p0, Ll;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LwA;Lcom/google/common/util/concurrent/ListenableFuture;I)V
    .locals 0

    .line 2
    const/4 p3, 0x5

    iput p3, p0, Ll;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ll;->b:Ljava/lang/Object;

    iput-object p2, p0, Ll;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget v0, p0, Ll;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LHS;

    iget-object v4, p0, Ll;->c:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    const-string v5, "ReactNative"

    iget-object v6, v0, LHS;->c:Ljava/lang/Object;

    check-cast v6, Landroid/widget/PopupWindow;

    if-eqz v6, :cond_0

    invoke-virtual {v6}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v6

    if-ne v6, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, v0, LHS;->a:Ljava/lang/Object;

    check-cast v2, LWz1;

    invoke-virtual {v2}, LWz1;->a()Landroid/app/Activity;

    move-result-object v2

    if-nez v2, :cond_1

    const-string v0, "Unable to display loading message because react activity isn\'t available"

    invoke-static {v5, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    :try_start_0
    new-instance v6, Landroid/graphics/Rect;

    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v7

    invoke-virtual {v7, v6}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    iget v6, v6, Landroid/graphics/Rect;->top:I

    const-string v7, "layout_inflater"

    invoke-virtual {v2, v7}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    const-string v8, "null cannot be cast to non-null type android.view.LayoutInflater"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroid/view/LayoutInflater;

    const v8, 0x7f0d0157

    invoke-virtual {v7, v8, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    const-string v7, "null cannot be cast to non-null type android.widget.TextView"

    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v7, Landroid/widget/PopupWindow;

    const/4 v8, -0x1

    const/4 v9, -0x2

    invoke-direct {v7, v1, v8, v9}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    invoke-virtual {v7, v3}, Landroid/widget/PopupWindow;->setTouchable(Z)V

    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v7, v2, v3, v3, v6}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    iput-object v1, v0, LHS;->b:Ljava/lang/Object;

    iput-object v7, v0, LHS;->c:Ljava/lang/Object;
    :try_end_0
    .catch Landroid/view/WindowManager$BadTokenException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to display loading message because react activity isn\'t active, message: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, LWj;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LLX0;

    iget-object v0, v0, LLX0;->F0:LbA2;

    iget-object v3, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    if-eqz v3, :cond_2

    new-instance v4, LQj;

    invoke-direct {v4, v0, v1, v2}, LQj;-><init>(LbA2;LWj;I)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    return-void

    :pswitch_1
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->d(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->c(Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v2, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-boolean v3, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->c:Z

    if-eqz v3, :cond_3

    iget-object v0, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v1, "future"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LlE;->a:Ljava/lang/String;

    new-instance v1, LyP0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v1}, LnS1;->h(Ljava/lang/Object;)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    iget-object v0, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    invoke-virtual {v0, v1}, LnS1;->j(Lcom/google/common/util/concurrent/ListenableFuture;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    monitor-exit v2

    return-void

    :goto_2
    monitor-exit v2

    throw v0

    :pswitch_4
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, LjE;

    const-string v2, "$listenersList"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "this$0"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LTD;

    iget-object v3, v1, LjE;->d:Ljava/lang/Object;

    invoke-virtual {v2, v3}, LTD;->a(Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    return-void

    :pswitch_5
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LCC;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lfn2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgn2;

    invoke-interface {v1}, Lfn2;->j()V

    return-void

    :pswitch_6
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/activity/ComponentActivity;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, LUd1;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "$dispatcher"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1}, Landroidx/activity/ComponentActivity;->access$addObserverForBackInvoker(Landroidx/activity/ComponentActivity;LUd1;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->b(Lcom/adapty/ui/internal/cache/CacheCleanupService;Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/C6;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, LoN0;

    invoke-static {v0, v1}, Lcom/ironsource/C6;->b(Lcom/ironsource/C6;LoN0;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/modules/blob/BlobModule;

    invoke-static {v0, v1}, Lcom/facebook/react/modules/blob/BlobCollector;->a(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/modules/blob/BlobModule;)V

    return-void

    :pswitch_a
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Bb;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    invoke-static {v0, v1}, Lcom/ironsource/Bb;->b(Lcom/ironsource/Bb;Ljava/util/Map;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/LoadListener;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/BannerConfiguration;

    invoke-static {v0, v1}, Lcom/unity3d/ads/BannerAd$Companion;->a(Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;)V

    return-void

    :pswitch_c
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    invoke-interface {v0, v1}, LVj;->onAudioDecoderReleased(Ljava/lang/String;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    invoke-static {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->k(Landroid/view/View;Landroid/view/View;)V

    return-void

    :pswitch_e
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/adview/AppLovinFullscreenActivity;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/r2;

    invoke-static {v0, v1}, Lcom/applovin/adview/AppLovinFullscreenActivity;->f(Lcom/applovin/adview/AppLovinFullscreenActivity;Lcom/applovin/impl/r2;)V

    return-void

    :pswitch_f
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/adview/AppLovinFullscreenActivity;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-static {v0, v1}, Lcom/applovin/adview/AppLovinFullscreenActivity;->e(Lcom/applovin/adview/AppLovinFullscreenActivity;Ljava/lang/Long;)V

    return-void

    :pswitch_10
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/adapters/AppLovinAdapterAdViewListener;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v1}, Lcom/applovin/mediation/adapters/AppLovinAdapterAdViewListener;->a(Lcom/applovin/mediation/adapters/AppLovinAdapterAdViewListener;Lcom/applovin/sdk/AppLovinAd;)V

    return-void

    :pswitch_11
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinAdLoadListener;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/ad/b;

    invoke-static {v0, v1}, Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->e(Lcom/applovin/sdk/AppLovinAdLoadListener;Lcom/applovin/impl/sdk/ad/b;)V

    return-void

    :pswitch_12
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LDQ1;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_2
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v0}, LDQ1;->a()V

    return-void

    :catchall_1
    move-exception v1

    invoke-virtual {v0}, LDQ1;->a()V

    throw v1

    :pswitch_13
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lgz2;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/appcompat/app/AppCompatActivity;

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-string v2, "iterator(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LU4;

    invoke-virtual {v2, v1}, LU4;->a(Landroidx/appcompat/app/AppCompatActivity;)V

    goto :goto_4

    :cond_5
    return-void

    :pswitch_14
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LU4;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/appcompat/app/AppCompatActivity;

    invoke-virtual {v0, v1}, LU4;->a(Landroidx/appcompat/app/AppCompatActivity;)V

    return-void

    :pswitch_15
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LS8;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/LongSparseArray;

    invoke-static {v0, v1}, Lfk0;->F(LS8;Landroid/util/LongSparseArray;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LwA;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lfs0;

    invoke-virtual {v0, v1}, LwA;->h(Lfs0;)V

    return-void

    :pswitch_17
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, LwA;

    iget-object v2, p0, Ll;->c:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/ListenableFuture;

    :try_start_3
    invoke-interface {v2}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v4

    if-eqz v4, :cond_6

    iput-object v1, v0, LwA;->e:Lfs0;

    invoke-virtual {v0, v3}, LZ0;->cancel(Z)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception v2

    goto :goto_6

    :cond_6
    :try_start_4
    invoke-static {v2}, Lrf0;->b(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v2

    :try_start_5
    invoke-virtual {v0, v2}, LwA;->i(Ljava/lang/Throwable;)V

    goto :goto_5

    :catch_1
    move-exception v2

    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    invoke-virtual {v0, v2}, LwA;->i(Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_5
    invoke-virtual {v0, v1}, LwA;->h(Lfs0;)V

    return-void

    :goto_6
    invoke-virtual {v0, v1}, LwA;->h(Lfs0;)V

    throw v2

    :pswitch_18
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/react/AdaptyOnboardingViewManager;

    invoke-static {v0, v1}, Lcom/adapty/react/AdaptyOnboardingViewManager;->a(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Lcom/adapty/react/AdaptyOnboardingViewManager;)V

    return-void

    :pswitch_19
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowView;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/react/AdaptyFlowViewManager;

    invoke-static {v0, v1}, Lcom/adapty/react/AdaptyFlowViewManager;->b(Lcom/adapty/internal/crossplatform/ui/FlowView;Lcom/adapty/react/AdaptyFlowViewManager;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/AdjustConfig;

    invoke-static {v0, v1}, Lcom/adjust/sdk/ActivityHandler;->g(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/AdjustConfig;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/AdjustThirdPartySharing;

    invoke-static {v1, v0}, Lcom/adjust/sdk/ActivityHandler;->U(Lcom/adjust/sdk/AdjustThirdPartySharing;Lcom/adjust/sdk/ActivityHandler;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, Ll;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/A6;

    iget-object v1, p0, Ll;->c:Ljava/lang/Object;

    check-cast v1, LoN0;

    invoke-static {v0, v1}, Lcom/ironsource/A6;->b(Lcom/ironsource/A6;LoN0;)V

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
