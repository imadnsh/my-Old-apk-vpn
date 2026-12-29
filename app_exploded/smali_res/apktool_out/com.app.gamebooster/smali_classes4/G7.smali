.class public final synthetic LG7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LBP;LXk;LqP1;LMk;)V
    .locals 0

    .line 1
    const/16 p3, 0xa

    iput p3, p0, LG7;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG7;->b:Ljava/lang/Object;

    iput-object p2, p0, LG7;->c:Ljava/lang/Object;

    iput-object p4, p0, LG7;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/16 v0, 0x1a

    iput v0, p0, LG7;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG7;->b:Ljava/lang/Object;

    iput-object p2, p0, LG7;->d:Ljava/lang/Object;

    iput-object p3, p0, LG7;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, LG7;->a:I

    iput-object p1, p0, LG7;->b:Ljava/lang/Object;

    iput-object p2, p0, LG7;->c:Ljava/lang/Object;

    iput-object p3, p0, LG7;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget v0, p0, LG7;->a:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LCp1;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/SurfaceView;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Runnable;

    invoke-static {v1}, LLo1;->m(Landroid/view/SurfaceView;)Landroid/view/AttachedSurfaceControl;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, LyX0;->m()Landroid/window/SurfaceSyncGroup;

    move-result-object v3

    iput-object v3, v0, LCp1;->a:Landroid/window/SurfaceSyncGroup;

    new-instance v0, LG6;

    const/4 v4, 0x7

    invoke-direct {v0, v4}, LG6;-><init>(I)V

    invoke-static {v3, v1, v0}, LyX0;->z(Landroid/window/SurfaceSyncGroup;Landroid/view/AttachedSurfaceControl;LG6;)Z

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    invoke-static {}, LOj1;->m()Landroid/view/SurfaceControl$Transaction;

    move-result-object v0

    invoke-static {v1, v0}, LLo1;->w(Landroid/view/AttachedSurfaceControl;Landroid/view/SurfaceControl$Transaction;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v2, p0, LG7;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LG7;->d:Ljava/lang/Object;

    check-cast v3, LAS;

    iget-object v4, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v4, Landroid/app/Dialog;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Landroid/app/Dialog;->dismiss()V

    :cond_1
    iget-object v4, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v4, LCS;

    iget-object v4, v4, LCS;->a:Lqq;

    iget-object v4, v4, LJS;->b:LWz1;

    invoke-virtual {v4}, LWz1;->a()Landroid/app/Activity;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    move-result v6

    if-eqz v6, :cond_3

    :cond_2
    move-object v4, v5

    :cond_3
    if-nez v4, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v6

    const v7, 0x7f0d02f0

    invoke-virtual {v6, v7, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v5

    const-string v6, "inflate(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v6, 0x7f0a00a7

    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    new-instance v7, Lpv;

    const/16 v8, 0xb

    invoke-direct {v7, v3, v8}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v3, 0x7f0a00a9

    invoke-virtual {v5, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v2, Landroid/app/Dialog;

    const v3, 0x7f1401a4

    invoke-direct {v2, v4, v3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v2, v5}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    invoke-virtual {v2, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    iput-object v2, v0, LbA2;->b:Ljava/lang/Object;

    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v3

    const-string v4, "getAttributes(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x3e4ccccd    # 0.2f

    iput v4, v3, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    invoke-virtual {v2, v3}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, Landroid/view/Window;->addFlags(I)V

    const/16 v3, 0x30

    invoke-virtual {v2, v3}, Landroid/view/Window;->setGravity(I)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/Window;->setElevation(F)V

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    const v1, 0x7f080236

    invoke-virtual {v2, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    :cond_5
    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Dialog;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    :cond_6
    :goto_1
    return-void

    :pswitch_1
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LGo2;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, LS92;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LC71;

    invoke-static {v0, v1, v2}, Lcom/reactnativepagerview/PagerViewViewManager;->a(LGo2;LS92;LC71;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, LG7;->d:Ljava/lang/Object;

    check-cast v1, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;

    iget-object v2, p0, LG7;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;->b(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;Ljava/lang/String;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/Pair;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Exception;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    invoke-virtual {v0, v3, v1, v2}, LWM;->b(ILrY0;Ljava/lang/Exception;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LwY0;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LhY0;

    iget v3, v0, LwY0;->a:I

    iget-object v0, v0, LwY0;->b:LrY0;

    invoke-interface {v1, v3, v0, v2}, LxY0;->v(ILrY0;LhY0;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/exoplayer/n;

    iget-object v2, p0, LG7;->c:Ljava/lang/Object;

    check-cast v2, Lis0;

    iget-object v3, p0, LG7;->d:Ljava/lang/Object;

    check-cast v3, LrY0;

    iget-object v0, v0, Landroidx/media3/exoplayer/n;->c:LJ7;

    invoke-virtual {v2}, Lis0;->g()LgG1;

    move-result-object v2

    check-cast v0, LWM;

    iget-object v4, v0, LWM;->d:LVM;

    iget-object v0, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Player;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lns0;->q(Ljava/util/Collection;)Lns0;

    move-result-object v5

    iput-object v5, v4, LVM;->b:Lns0;

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_7

    invoke-virtual {v2, v1}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LrY0;

    iput-object v1, v4, LVM;->e:LrY0;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LrY0;

    iput-object v1, v4, LVM;->f:LrY0;

    :cond_7
    iget-object v1, v4, LVM;->d:LrY0;

    if-nez v1, :cond_8

    iget-object v1, v4, LVM;->b:Lns0;

    iget-object v2, v4, LVM;->e:LrY0;

    iget-object v3, v4, LVM;->a:Landroidx/media3/common/Timeline$Period;

    invoke-static {v0, v1, v2, v3}, LVM;->b(Landroidx/media3/common/Player;Lns0;LrY0;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object v1

    iput-object v1, v4, LVM;->d:LrY0;

    :cond_8
    invoke-interface {v0}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v0

    invoke-virtual {v4, v0}, LVM;->d(Landroidx/media3/common/Timeline;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxError;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;->a(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/g3;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAd;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;->b(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;Lcom/applovin/impl/g3;Lcom/applovin/mediation/MaxAd;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxAdViewImpl;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/mediation/ads/a$a;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/i;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/mediation/ads/MaxAdViewImpl;->l(Lcom/applovin/impl/mediation/ads/MaxAdViewImpl;Lcom/applovin/impl/mediation/ads/a$a;Lcom/applovin/impl/i;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/l;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/sdk/utils/ImageViewUtils;->f(Lcom/applovin/impl/sdk/l;Landroid/graphics/Bitmap;Landroid/widget/ImageView;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/He;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/w5;

    invoke-static {v0, v1, v2}, Lcom/ironsource/Ib$a;->b(Lcom/ironsource/He;Landroid/content/Context;Lcom/ironsource/w5;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LOj0;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, LMj0;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LRj0;

    monitor-enter v0

    :try_start_0
    iget-object v3, v0, LOj0;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v3

    invoke-virtual {v0, v1, v3}, LOj0;->c(LMj0;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, v2, LRj0;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :pswitch_c
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/messaging/EnhancedIntentService;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Intent;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/tasks/TaskCompletionSource;

    invoke-static {v0, v1, v2}, Lcom/google/firebase/messaging/EnhancedIntentService;->a(Lcom/google/firebase/messaging/EnhancedIntentService;Landroid/content/Intent;Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LEz2;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lbv2;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    :try_start_2
    iget-object v0, v0, LEz2;->a:Landroid/content/Context;

    invoke-static {v0}, La61;->C(Landroid/content/Context;)LVb0;

    move-result-object v0

    if-eqz v0, :cond_9

    iget-object v3, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v3, LNZ;

    check-cast v3, LUb0;

    iget-object v4, v3, LUb0;->d:Ljava/lang/Object;

    monitor-enter v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iput-object v2, v3, LUb0;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, LNZ;

    new-instance v3, LQZ;

    invoke-direct {v3, v1, v2}, LQZ;-><init>(Lbv2;Ljava/util/concurrent/ThreadPoolExecutor;)V

    invoke-interface {v0, v3}, LNZ;->a(Lbv2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_2

    :catchall_2
    move-exception v0

    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    throw v0

    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "EmojiCompat font provider not available on this device."

    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_2
    invoke-virtual {v1, v0}, Lbv2;->E(Ljava/lang/Throwable;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :goto_3
    return-void

    :pswitch_e
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LrX;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Exception;

    iget v3, v0, LrX;->a:I

    iget-object v0, v0, LrX;->b:LrY0;

    invoke-interface {v1, v3, v0, v2}, LsX;->b(ILrY0;Ljava/lang/Exception;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LBT;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/bridge/Callback;

    invoke-static {v0, v1, v2}, Lcom/facebook/react/modules/dialog/DialogModule;->a(LBT;Landroid/os/Bundle;Lcom/facebook/react/bridge/Callback;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/E;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/fragment/app/E;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/fragment/app/g;

    iget-object v0, v0, Landroidx/fragment/app/E;->c:Landroidx/fragment/app/o;

    iget-object v1, v1, Landroidx/fragment/app/E;->c:Landroidx/fragment/app/o;

    iget-boolean v2, v2, Landroidx/fragment/app/g;->o:Z

    sget-object v3, Lyd0;->a:LDd0;

    const-string v3, "inFragment"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "outFragment"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v2, :cond_a

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getEnterTransitionCallback()LlT1;

    goto :goto_4

    :cond_a
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getEnterTransitionCallback()LlT1;

    :goto_4
    return-void

    :pswitch_11
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/fragment/app/c;

    const-string v3, "$container"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "this$0"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v0, v2, Landroidx/fragment/app/c;->c:Landroidx/fragment/app/d;

    iget-object v0, v0, Landroidx/fragment/app/f;->a:Landroidx/fragment/app/E;

    invoke-virtual {v0, v2}, Landroidx/fragment/app/E;->c(LXX1;)V

    return-void

    :pswitch_12
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LBP;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, LXk;

    iget-object v2, v1, LXk;->a:Ljava/lang/String;

    iget-object v3, p0, LG7;->d:Ljava/lang/Object;

    check-cast v3, LMk;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LBP;->f:Ljava/util/logging/Logger;

    const-string v5, "Transport backend \'"

    :try_start_7
    iget-object v6, v0, LBP;->c:Ld01;

    invoke-virtual {v6, v2}, Ld01;->a(Ljava/lang/String;)Lue2;

    move-result-object v6

    if-nez v6, :cond_b

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' is not registered"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_6

    :catch_0
    move-exception v0

    goto :goto_5

    :cond_b
    check-cast v6, LRu;

    invoke-virtual {v6, v3}, LRu;->a(LMk;)LMk;

    move-result-object v2

    iget-object v3, v0, LBP;->e:Lu42;

    new-instance v5, LX5;

    const/4 v6, 0x3

    invoke-direct {v5, v0, v1, v2, v6}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    check-cast v3, LAK1;

    invoke-virtual {v3, v5}, LAK1;->p(Lt42;)Ljava/lang/Object;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    goto :goto_6

    :goto_5
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Error scheduling event "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    :goto_6
    return-void

    :pswitch_13
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/common/util/BiConsumer;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    invoke-static {v0, v1, v2}, Lcom/google/firebase/remoteconfig/internal/ConfigGetParameterHandler;->a(Lcom/google/android/gms/common/util/BiConsumer;Ljava/lang/String;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LCC;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lfn2;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/VideoFrameProcessingException;

    new-instance v3, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    iget-object v0, v0, LCC;->f:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    invoke-direct {v3, v2, v0}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/Format;)V

    invoke-interface {v1, v3}, Lfn2;->i(Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;)V

    return-void

    :pswitch_15
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lor;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, LOs;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LF00;

    iget-object v3, v0, Lor;->g:LxZ1;

    const-string v4, "$key"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_8
    invoke-virtual {v0, v1, v2}, Lor;->e(LOs;LF00;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v1, v2}, LxZ1;->X(LOs;LF00;)V

    invoke-virtual {v2}, LF00;->close()V

    return-void

    :catchall_3
    move-exception v0

    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    :catchall_4
    move-exception v0

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v1, v2}, LxZ1;->X(LOs;LF00;)V

    invoke-virtual {v2}, LF00;->close()V

    throw v0

    :pswitch_16
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LLM;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    invoke-interface {v0, v1, v2}, LVj;->onAudioInputFormatChanged(Landroidx/media3/common/Format;LLM;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    sget-object v3, Lcom/onesignal/core/internal/application/impl/a;->m:Lcom/onesignal/core/internal/application/impl/a$a;

    const-string v3, "$self"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "$runnable"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "this$0"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Llh;

    invoke-direct {v3, v0, v1, v2}, Llh;-><init>(Lcom/onesignal/core/internal/application/impl/a;Ljava/lang/Runnable;Lcom/onesignal/core/internal/application/impl/a;)V

    invoke-virtual {v0, v3}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXAdView;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAdFormat;

    invoke-static {v0, v1, v2}, Lcom/applovin/reactnative/AppLovinMAXAdView;->i(Lcom/applovin/reactnative/AppLovinMAXAdView;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;)V

    return-void

    :pswitch_19
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/AppLovinError;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/sdk/AppLovinAdLoadListener;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->b(Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;Lcom/applovin/impl/sdk/AppLovinError;Lcom/applovin/sdk/AppLovinAdLoadListener;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAdLoadListener;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/sdk/AppLovinAd;

    invoke-static {v0, v2, v1}, Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->f(Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;Lcom/applovin/sdk/AppLovinAd;Lcom/applovin/sdk/AppLovinAdLoadListener;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, LYa;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, LVa;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, LWa;

    iget-object v3, v0, LYa;->a:Landroid/view/View;

    new-instance v4, Lw90;

    invoke-direct {v4, v1}, Lw90;-><init>(LVa;)V

    const/4 v1, 0x1

    invoke-virtual {v3, v4, v1}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object v1

    iget-object v0, v0, LYa;->h:Landroid/view/ActionMode;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-nez v1, :cond_c

    invoke-virtual {v2}, LWa;->close()V

    :cond_c
    return-void

    :pswitch_1c
    iget-object v0, p0, LG7;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    iget-object v1, p0, LG7;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG7;->d:Ljava/lang/Object;

    check-cast v2, Lcom/vungle/ads/internal/util/u;

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/AnalyticsClient;->b(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;Lcom/vungle/ads/internal/util/u;)V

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
