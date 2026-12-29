.class public final synthetic Ln;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Ln;->a:I

    iput-object p1, p0, Ln;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Ln;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Ln;->a:I

    iput-boolean p1, p0, Ln;->b:Z

    iput-object p2, p0, Ln;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget v0, p0, Ln;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Landroid/webkit/WebView;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/applovin/impl/s8;->d(Landroid/webkit/WebView;Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q4;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/applovin/impl/q4;->k(Lcom/applovin/impl/q4;Z)V

    return-void

    :pswitch_1
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/adview/a;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/applovin/impl/adview/a;->b(Lcom/applovin/impl/adview/a;Z)V

    return-void

    :pswitch_2
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;->c(Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;Z)V

    return-void

    :pswitch_3
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/facebook/react/modules/statusbar/StatusBarModule;->a(Landroid/app/Activity;Z)V

    return-void

    :pswitch_4
    iget-boolean v0, p0, Ln;->b:Z

    iget-object v1, p0, Ln;->c:Ljava/lang/Object;

    check-cast v1, LJ02;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LJ02;->a()LWt2;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, LWt2;->a(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ02;->a()LWt2;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, LWt2;->c(I)V

    :cond_1
    :goto_0
    return-void

    :pswitch_5
    iget-boolean v0, p0, Ln;->b:Z

    iget-object v1, p0, Ln;->c:Ljava/lang/Object;

    check-cast v1, LWt2;

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {v1, v2}, LWt2;->a(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1, v2}, LWt2;->c(I)V

    :goto_1
    return-void

    :pswitch_6
    iget-boolean v0, p0, Ln;->b:Z

    iget-object v1, p0, Ln;->c:Ljava/lang/Object;

    check-cast v1, LRM1;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    sget-object v0, LPM1;->a:LPM1;

    invoke-virtual {v1, v0, v1}, LRM1;->i(LPM1;LSM1;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {v1, v0, v2}, LRM1;->j(FZ)V

    goto :goto_2

    :cond_3
    sget-object v0, LPM1;->b:LPM1;

    invoke-virtual {v1, v0, v1}, LRM1;->i(LPM1;LSM1;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0, v2}, LRM1;->j(FZ)V

    :goto_2
    return-void

    :pswitch_7
    const-string v0, "ReactInstanceManager.recreateReactContextInBackground()"

    const-string v1, "ReactNative"

    iget-object v2, p0, Ln;->c:Ljava/lang/Object;

    check-cast v2, LO5;

    iget-boolean v3, p0, Ln;->b:Z

    iget-object v2, v2, LO5;->b:Ljava/lang/Object;

    check-cast v2, LnA1;

    iget-object v4, v2, LnA1;->i:LBS;

    if-eqz v3, :cond_4

    invoke-interface {v4}, LBS;->u()V

    goto :goto_3

    :cond_4
    invoke-interface {v4}, LBS;->w()Z

    move-result v3

    if-eqz v3, :cond_6

    iget-boolean v3, v2, LnA1;->z:Z

    if-nez v3, :cond_6

    const-string v3, "ReactInstanceManager.onJSBundleLoadedFromServer()"

    invoke-static {v1, v3}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v4}, LBS;->l()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v4}, LBS;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/facebook/react/bridge/JSBundleLoader;->createCachedBundleFromNetworkLoader(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v3

    iget-object v4, v2, LnA1;->e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    invoke-static {v1, v0}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    new-instance v0, Lgz2;

    invoke-direct {v0, v4, v3}, Lgz2;-><init>(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V

    iget-object v1, v2, LnA1;->d:Ljava/lang/Thread;

    if-nez v1, :cond_5

    invoke-virtual {v2, v0}, LnA1;->l(Lgz2;)V

    goto :goto_3

    :cond_5
    iput-object v0, v2, LnA1;->c:Lgz2;

    goto :goto_3

    :cond_6
    sget-object v3, LnA1;->A:Ljava/lang/String;

    const-string v4, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()"

    invoke-static {v3, v4}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v3, Lgz1;->a:LeZ;

    const-string v4, "tag"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LnA1;->e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    iget-object v4, v2, LnA1;->f:Lcom/facebook/react/bridge/JSBundleLoader;

    invoke-static {v1, v0}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    new-instance v0, Lgz2;

    invoke-direct {v0, v3, v4}, Lgz2;-><init>(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V

    iget-object v1, v2, LnA1;->d:Ljava/lang/Thread;

    if-nez v1, :cond_7

    invoke-virtual {v2, v0}, LnA1;->l(Lgz2;)V

    goto :goto_3

    :cond_7
    iput-object v0, v2, LnA1;->c:Lgz2;

    :goto_3
    return-void

    :pswitch_8
    iget-boolean v0, p0, Ln;->b:Z

    iget-object v1, p0, Ln;->c:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    if-nez v0, :cond_8

    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    :cond_8
    return-void

    :pswitch_9
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-boolean v1, p0, Ln;->b:Z

    iget-object v2, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    monitor-enter v2

    if-eqz v1, :cond_9

    :try_start_0
    iget-boolean v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z

    if-nez v1, :cond_a

    iget-object v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v3, LXy1;->e:LXy1;

    iget-object v4, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->k:LSI;

    invoke-virtual {v1, v3, v4}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_9
    iget-boolean v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z

    if-eqz v1, :cond_a

    iget-object v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->c:LYy1;

    sget-object v3, LXy1;->e:LXy1;

    iget-object v4, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->k:LSI;

    invoke-virtual {v1, v3, v4}, LYy1;->d(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_a
    :goto_4
    monitor-exit v2

    return-void

    :goto_5
    monitor-exit v2

    throw v0

    :pswitch_a
    iget-boolean v0, p0, Ln;->b:Z

    iget-object v1, p0, Ln;->c:Ljava/lang/Object;

    check-cast v1, LHS;

    iget-object v2, v1, LHS;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/WindowManager;

    if-eqz v0, :cond_c

    iget-object v3, v1, LHS;->c:Ljava/lang/Object;

    check-cast v3, LQc0;

    iget-object v4, v1, LHS;->a:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/bridge/ReactContext;

    if-nez v3, :cond_c

    invoke-static {v4}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_b

    const-string v0, "ReactNative"

    const-string v1, "Wait for overlay permission to be set"

    invoke-static {v0, v1}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_b
    new-instance v0, LQc0;

    invoke-direct {v0, v4}, LQc0;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    iput-object v0, v1, LHS;->c:Ljava/lang/Object;

    new-instance v5, Landroid/view/WindowManager$LayoutParams;

    const/16 v9, 0x18

    const/4 v10, -0x3

    const/4 v6, -0x1

    const/4 v7, -0x1

    const/16 v8, 0x7f6

    invoke-direct/range {v5 .. v10}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    iget-object v0, v1, LHS;->c:Ljava/lang/Object;

    check-cast v0, LQc0;

    invoke-interface {v2, v0, v5}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_6

    :cond_c
    if-nez v0, :cond_d

    iget-object v0, v1, LHS;->c:Ljava/lang/Object;

    check-cast v0, LQc0;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, v1, LHS;->c:Ljava/lang/Object;

    check-cast v0, LQc0;

    invoke-interface {v2, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput-object v0, v1, LHS;->c:Ljava/lang/Object;

    :cond_d
    :goto_6
    return-void

    :pswitch_b
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-boolean v1, p0, Ln;->b:Z

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    invoke-interface {v0, v1}, LVj;->onSkipSilenceEnabledChanged(Z)V

    return-void

    :pswitch_c
    iget-object v0, p0, Ln;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/A9;

    iget-boolean v1, p0, Ln;->b:Z

    invoke-static {v0, v1}, Lcom/ironsource/A9;->b(Lcom/ironsource/A9;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
