.class public final synthetic Lk5;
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

    iput p2, p0, Lk5;->a:I

    iput-object p1, p0, Lk5;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 38

    move-object/from16 v1, p0

    iget v0, v1, Lk5;->a:I

    const/4 v2, 0x7

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    const/4 v2, 0x4

    invoke-static {v2, v0}, Lyd0;->a(ILjava/util/ArrayList;)V

    return-void

    :pswitch_0
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LYE1;

    const-string v2, "$seekCancelLambda"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lte0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_0
    return-void

    :pswitch_1
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LWN;

    invoke-virtual {v0, v6}, LWN;->d(LrX;)V

    return-void

    :pswitch_2
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LZN;

    iget-boolean v2, v0, LZN;->c:Z

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v0, LZN;->b:LoX;

    if-eqz v2, :cond_2

    iget-object v3, v0, LZN;->a:LrX;

    invoke-interface {v2, v3}, LoX;->d(LrX;)V

    :cond_2
    iget-object v2, v0, LZN;->d:LaO;

    iget-object v2, v2, LaO;->n:Ljava/util/Set;

    invoke-interface {v2, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iput-boolean v7, v0, LZN;->c:Z

    :goto_0
    return-void

    :pswitch_3
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LHS;

    iget-object v2, v0, LHS;->c:Ljava/lang/Object;

    check-cast v2, Landroid/widget/PopupWindow;

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v3

    if-ne v3, v7, :cond_4

    invoke-virtual {v2}, Landroid/widget/PopupWindow;->dismiss()V

    iput-object v6, v0, LHS;->c:Ljava/lang/Object;

    iput-object v6, v0, LHS;->b:Ljava/lang/Object;

    :cond_4
    :goto_1
    return-void

    :pswitch_4
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LmN;

    iget-wide v5, v0, LmN;->k0:J

    const-wide/32 v8, 0x493e0

    cmp-long v2, v5, v8

    if-ltz v2, :cond_5

    iget-object v2, v0, LmN;->s:LK71;

    iget-object v2, v2, LK71;->b:Ljava/lang/Object;

    check-cast v2, LLX0;

    iput-boolean v7, v2, LLX0;->P0:Z

    iput-wide v3, v0, LmN;->k0:J

    :cond_5
    return-void

    :pswitch_5
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LWM;

    invoke-virtual {v0}, LWM;->a()LN7;

    move-result-object v2

    new-instance v3, LSM;

    const/16 v4, 0xc

    invoke-direct {v3, v4}, LSM;-><init>(I)V

    const/16 v4, 0x404

    invoke-virtual {v0, v2, v4, v3}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    iget-object v0, v0, LWM;->f:Landroidx/media3/common/util/ListenerSet;

    invoke-virtual {v0}, Landroidx/media3/common/util/ListenerSet;->release()V

    return-void

    :pswitch_6
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/work/CoroutineWorker;

    invoke-static {v0}, Landroidx/work/CoroutineWorker;->a(Landroidx/work/CoroutineWorker;)V

    return-void

    :pswitch_7
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/ControllerActivity;

    invoke-static {v0}, Lcom/ironsource/sdk/controller/ControllerActivity;->b(Lcom/ironsource/sdk/controller/ControllerActivity;)V

    return-void

    :pswitch_8
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LaB0;

    invoke-virtual {v0, v6}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    return-void

    :pswitch_9
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    instance-of v0, v0, LD0;

    if-eqz v0, :cond_6

    goto/16 :goto_5

    :cond_6
    invoke-virtual {v3}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v4, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    invoke-virtual {v0, v4}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    const-string v0, "get()"

    invoke-static {v5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_7

    goto/16 :goto_4

    :cond_7
    invoke-virtual {v3}, LBP0;->getWorkerFactory()Lzv2;

    move-result-object v0

    invoke-virtual {v3}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    iget-object v7, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->a:Landroidx/work/WorkerParameters;

    invoke-virtual {v0, v6, v4, v7}, Lzv2;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)LBP0;

    move-result-object v0

    iput-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->e:LBP0;

    if-nez v0, :cond_8

    sget-object v0, LlE;->a:Ljava/lang/String;

    const-string v2, "No worker to delegate to."

    invoke-virtual {v5, v0, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LxP0;

    invoke-direct {v2}, LxP0;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z

    goto/16 :goto_5

    :cond_8
    invoke-virtual {v3}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v0

    iget-object v6, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v6}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v6

    invoke-virtual {v3}, LBP0;->getId()Ljava/util/UUID;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v8, "id.toString()"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lsv2;

    invoke-virtual {v6, v7}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v6

    if-nez v6, :cond_9

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LlE;->a:Ljava/lang/String;

    new-instance v2, LxP0;

    invoke-direct {v2}, LxP0;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z

    goto/16 :goto_5

    :cond_9
    new-instance v7, Lr11;

    iget-object v8, v0, LZu2;->j:Ljd2;

    const-string v9, "workManagerImpl.trackers"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v7, v8}, Lr11;-><init>(Ljd2;)V

    iget-object v0, v0, LZu2;->d:Lv62;

    check-cast v0, Lev2;

    iget-object v0, v0, Lev2;->b:LKG;

    const-string v8, "workManagerImpl.workTask\u2026r.taskCoroutineDispatcher"

    invoke-static {v0, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7, v6, v0, v3}, LJu2;->a(Lr11;Lpv2;LKG;LYd1;)LaB0;

    move-result-object v0

    iget-object v8, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    new-instance v9, Lk5;

    const/16 v10, 0x14

    invoke-direct {v9, v0, v10}, Lk5;-><init>(Ljava/lang/Object;I)V

    new-instance v0, Lv9;

    invoke-direct {v0, v2}, Lv9;-><init>(I)V

    invoke-virtual {v8, v9, v0}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v7, v6}, Lr11;->a(Lpv2;)Z

    move-result v0

    if-eqz v0, :cond_c

    sget-object v0, LlE;->a:Ljava/lang/String;

    const-string v2, "Constraints met for delegate "

    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->e:LBP0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, LBP0;->startWork()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    const-string v2, "delegate!!.startWork()"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ll;

    const/16 v6, 0x19

    invoke-direct {v2, v6, v3, v0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3}, LBP0;->getBackgroundExecutor()Ljava/util/concurrent/Executor;

    move-result-object v6

    invoke-interface {v0, v2, v6}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    sget-object v2, LlE;->a:Ljava/lang/String;

    const-string v6, "Delegated worker "

    const-string v7, " threw exception in startWork."

    invoke-static {v6, v4, v7}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget v6, v5, Ly80;->b:I

    const/4 v7, 0x3

    if-gt v6, v7, :cond_a

    invoke-static {v2, v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_a
    iget-object v4, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    iget-boolean v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->c:Z

    if-eqz v0, :cond_b

    const-string v0, "Constraints were unmet, Retrying."

    invoke-virtual {v5, v2, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LyP0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_b
    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LxP0;

    invoke-direct {v2}, LxP0;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_2
    monitor-exit v4

    goto :goto_5

    :goto_3
    monitor-exit v4

    throw v0

    :cond_c
    sget-object v0, LlE;->a:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "Constraints not met for delegate "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ". Requesting retry."

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LyP0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_d
    :goto_4
    sget-object v0, LlE;->a:Ljava/lang/String;

    const-string v2, "No worker to delegate to."

    invoke-virtual {v5, v0, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v3, Landroidx/work/impl/workers/ConstraintTrackingWorker;->d:LnS1;

    const-string v2, "future"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LxP0;

    invoke-direct {v2}, LxP0;-><init>()V

    invoke-virtual {v0, v2}, LnS1;->h(Ljava/lang/Object;)Z

    :goto_5
    return-void

    :pswitch_a
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LDC;

    iget v2, v0, LDC;->m:I

    sub-int/2addr v2, v7

    iput v2, v0, LDC;->m:I

    if-lez v2, :cond_e

    goto :goto_6

    :cond_e
    if-ltz v2, :cond_f

    iget-object v0, v0, LDC;->d:Lan2;

    invoke-virtual {v0}, Lan2;->a()V

    :goto_6
    return-void

    :cond_f
    new-instance v2, Ljava/lang/IllegalStateException;

    iget v0, v0, LDC;->m:I

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :pswitch_b
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LmB;

    invoke-static {v0}, LmB;->a(LmB;)V

    return-void

    :pswitch_c
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LgB;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LgB;->b:Ljava/lang/Runnable;

    if-eqz v2, :cond_10

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    iput-object v6, v0, LgB;->b:Ljava/lang/Runnable;

    :cond_10
    return-void

    :pswitch_d
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LIx;

    invoke-virtual {v0, v7}, LIx;->t(Z)V

    return-void

    :pswitch_e
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/carousel/CarouselLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/l;->o0()V

    return-void

    :pswitch_f
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;

    invoke-static {v0}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->a(Lcom/adapty/ui/internal/cache/CacheCleanupService;)V

    return-void

    :pswitch_10
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-static {v0}, Lcom/qmdeve/blurview/BlurNative;->a(Ljava/lang/Runnable;)V

    return-void

    :pswitch_11
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LTi;

    iget-object v2, v0, LTi;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_2
    iget-boolean v5, v0, LTi;->m:Z

    if-eqz v5, :cond_11

    monitor-exit v2

    goto :goto_7

    :catchall_2
    move-exception v0

    goto :goto_8

    :cond_11
    iget-wide v5, v0, LTi;->l:J

    const-wide/16 v7, 0x1

    sub-long/2addr v5, v7

    iput-wide v5, v0, LTi;->l:J

    cmp-long v3, v5, v3

    if-lez v3, :cond_12

    monitor-exit v2

    goto :goto_7

    :cond_12
    if-gez v3, :cond_13

    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-direct {v3}, Ljava/lang/IllegalStateException;-><init>()V

    iget-object v4, v0, LTi;->a:Ljava/lang/Object;

    monitor-enter v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    iput-object v3, v0, LTi;->n:Ljava/lang/IllegalStateException;

    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_7

    :catchall_3
    move-exception v0

    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :try_start_6
    throw v0

    :cond_13
    invoke-virtual {v0}, LTi;->a()V

    monitor-exit v2

    :goto_7
    return-void

    :goto_8
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    throw v0

    :pswitch_12
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LSq2;

    sget-object v2, Lcom/onesignal/core/internal/application/impl/a;->m:Lcom/onesignal/core/internal/application/impl/a$a;

    const-string v2, "$waiter"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LSq2;->a()V

    return-void

    :pswitch_13
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;

    invoke-static {v0}, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;->e(Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;)V

    return-void

    :pswitch_14
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXNativeAdView;->i(Lcom/applovin/reactnative/AppLovinMAXNativeAdView;)V

    return-void

    :pswitch_15
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXAdView;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXAdView;->k(Lcom/applovin/reactnative/AppLovinMAXAdView;)V

    return-void

    :pswitch_16
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/adview/AppLovinFullscreenActivity;

    invoke-static {v0}, Lcom/applovin/adview/AppLovinFullscreenActivity;->d(Lcom/applovin/adview/AppLovinFullscreenActivity;)V

    return-void

    :pswitch_17
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lbd;

    iget-object v0, v0, Lbd;->c:LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, Lbd;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v8

    iget-object v2, v0, Lbd;->b:Ljava/util/ArrayList;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v10

    move v12, v5

    :goto_9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v12, v13, :cond_1e

    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LJY1;

    if-nez v13, :cond_15

    :cond_14
    :goto_a
    move/from16 v25, v7

    move-wide/from16 v26, v8

    move-wide/from16 v18, v10

    goto/16 :goto_12

    :cond_15
    iget-object v14, v0, Lbd;->a:LcU1;

    invoke-virtual {v14, v13}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Long;

    if-nez v15, :cond_16

    goto :goto_b

    :cond_16
    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v15

    cmp-long v15, v15, v10

    if-gez v15, :cond_14

    invoke-virtual {v14, v13}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_b
    iget-wide v14, v13, LJY1;->i:J

    cmp-long v16, v14, v3

    if-nez v16, :cond_17

    iput-wide v8, v13, LJY1;->i:J

    iget v14, v13, LJY1;->b:F

    invoke-virtual {v13, v14}, LJY1;->e(F)V

    goto :goto_a

    :cond_17
    sub-long v14, v8, v14

    iput-wide v8, v13, LJY1;->i:J

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v3

    iget v3, v3, Lbd;->g:F

    const/4 v4, 0x0

    cmpl-float v18, v3, v4

    if-nez v18, :cond_18

    const-wide/32 v14, 0x7fffffff

    :goto_c
    move-wide/from16 v23, v14

    goto :goto_d

    :cond_18
    long-to-float v14, v14

    div-float/2addr v14, v3

    float-to-long v14, v14

    goto :goto_c

    :goto_d
    iget-boolean v3, v13, LJY1;->o:Z

    const v14, 0x7f7fffff    # Float.MAX_VALUE

    if-eqz v3, :cond_1a

    iget v3, v13, LJY1;->n:F

    cmpl-float v15, v3, v14

    if-eqz v15, :cond_19

    iget-object v15, v13, LJY1;->m:LKY1;

    move/from16 v25, v7

    move-wide/from16 v26, v8

    float-to-double v7, v3

    iput-wide v7, v15, LKY1;->i:D

    iput v14, v13, LJY1;->n:F

    goto :goto_e

    :cond_19
    move/from16 v25, v7

    move-wide/from16 v26, v8

    :goto_e
    iget-object v3, v13, LJY1;->m:LKY1;

    iget-wide v7, v3, LKY1;->i:D

    double-to-float v3, v7

    iput v3, v13, LJY1;->b:F

    iput v4, v13, LJY1;->a:F

    iput-boolean v5, v13, LJY1;->o:Z

    move-wide/from16 v18, v10

    :goto_f
    move/from16 v3, v25

    goto/16 :goto_11

    :cond_1a
    move/from16 v25, v7

    move-wide/from16 v26, v8

    iget v3, v13, LJY1;->n:F

    cmpl-float v3, v3, v14

    if-eqz v3, :cond_1b

    iget-object v3, v13, LJY1;->m:LKY1;

    iget v7, v13, LJY1;->b:F

    float-to-double v7, v7

    iget v9, v13, LJY1;->a:F

    move-wide/from16 v29, v7

    float-to-double v6, v9

    const-wide/16 v8, 0x2

    div-long v33, v23, v8

    move-object/from16 v28, v3

    move-wide/from16 v31, v6

    invoke-virtual/range {v28 .. v34}, LKY1;->c(DDJ)LpY;

    move-result-object v3

    iget-object v6, v13, LJY1;->m:LKY1;

    iget v7, v13, LJY1;->n:F

    float-to-double v7, v7

    iput-wide v7, v6, LKY1;->i:D

    iput v14, v13, LJY1;->n:F

    iget v7, v3, LpY;->a:F

    float-to-double v7, v7

    iget v3, v3, LpY;->b:F

    move-object/from16 v31, v6

    float-to-double v5, v3

    move-wide/from16 v36, v33

    move-wide/from16 v34, v5

    move-wide/from16 v32, v7

    invoke-virtual/range {v31 .. v37}, LKY1;->c(DDJ)LpY;

    move-result-object v3

    iget v5, v3, LpY;->a:F

    iput v5, v13, LJY1;->b:F

    iget v3, v3, LpY;->b:F

    iput v3, v13, LJY1;->a:F

    goto :goto_10

    :cond_1b
    iget-object v3, v13, LJY1;->m:LKY1;

    iget v5, v13, LJY1;->b:F

    float-to-double v5, v5

    iget v7, v13, LJY1;->a:F

    float-to-double v7, v7

    move-object/from16 v18, v3

    move-wide/from16 v19, v5

    move-wide/from16 v21, v7

    invoke-virtual/range {v18 .. v24}, LKY1;->c(DDJ)LpY;

    move-result-object v3

    iget v5, v3, LpY;->a:F

    iput v5, v13, LJY1;->b:F

    iget v3, v3, LpY;->b:F

    iput v3, v13, LJY1;->a:F

    :goto_10
    iget v3, v13, LJY1;->b:F

    iget v5, v13, LJY1;->h:F

    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v3

    iput v3, v13, LJY1;->b:F

    iget v5, v13, LJY1;->g:F

    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    move-result v3

    iput v3, v13, LJY1;->b:F

    iget v5, v13, LJY1;->a:F

    iget-object v6, v13, LJY1;->m:LKY1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    float-to-double v7, v5

    move-wide/from16 v18, v10

    iget-wide v9, v6, LKY1;->e:D

    cmpg-double v7, v7, v9

    if-gez v7, :cond_1c

    iget-wide v7, v6, LKY1;->i:D

    double-to-float v7, v7

    sub-float/2addr v3, v7

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    float-to-double v7, v3

    iget-wide v9, v6, LKY1;->d:D

    cmpg-double v3, v7, v9

    if-gez v3, :cond_1c

    iget-object v3, v13, LJY1;->m:LKY1;

    iget-wide v6, v3, LKY1;->i:D

    double-to-float v3, v6

    iput v3, v13, LJY1;->b:F

    iput v4, v13, LJY1;->a:F

    goto/16 :goto_f

    :cond_1c
    const/4 v3, 0x0

    :goto_11
    iget v4, v13, LJY1;->b:F

    iget v6, v13, LJY1;->g:F

    invoke-static {v4, v6}, Ljava/lang/Math;->min(FF)F

    move-result v4

    iput v4, v13, LJY1;->b:F

    iget v6, v13, LJY1;->h:F

    invoke-static {v4, v6}, Ljava/lang/Math;->max(FF)F

    move-result v4

    iput v4, v13, LJY1;->b:F

    invoke-virtual {v13, v4}, LJY1;->e(F)V

    if-eqz v3, :cond_1d

    const/4 v9, 0x0

    invoke-virtual {v13, v9}, LJY1;->c(Z)V

    :cond_1d
    :goto_12
    add-int/lit8 v12, v12, 0x1

    move-wide/from16 v10, v18

    move/from16 v7, v25

    move-wide/from16 v8, v26

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto/16 :goto_9

    :cond_1e
    move/from16 v25, v7

    iget-boolean v3, v0, Lbd;->f:Z

    if-eqz v3, :cond_22

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    :goto_13
    if-ltz v3, :cond_20

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_1f

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_1f
    add-int/lit8 v3, v3, -0x1

    goto :goto_13

    :cond_20
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-nez v3, :cond_21

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x21

    if-lt v3, v4, :cond_21

    iget-object v3, v0, Lbd;->h:LQz0;

    iget-object v4, v3, LQz0;->a:Ljava/lang/Object;

    check-cast v4, LZc;

    invoke-static {v4}, LR2;->x(LZc;)Z

    const/4 v15, 0x0

    iput-object v15, v3, LQz0;->a:Ljava/lang/Object;

    :cond_21
    const/4 v9, 0x0

    iput-boolean v9, v0, Lbd;->f:Z

    goto :goto_14

    :cond_22
    const/4 v9, 0x0

    :goto_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_23

    iget-object v2, v0, Lbd;->e:Lgz2;

    iget-object v0, v0, Lbd;->d:Lk5;

    iget-object v2, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/Choreographer;

    new-instance v3, Lad;

    invoke-direct {v3, v0, v9}, Lad;-><init>(Ljava/lang/Runnable;I)V

    invoke-virtual {v2, v3}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_23
    return-void

    :pswitch_18
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/worklets/AndroidUIScheduler;

    iget-object v2, v0, Lcom/swmansion/worklets/AndroidUIScheduler;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    monitor-enter v2

    :try_start_7
    iget-object v3, v0, Lcom/swmansion/worklets/AndroidUIScheduler;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_24

    invoke-virtual {v0}, Lcom/swmansion/worklets/AndroidUIScheduler;->triggerUI()V

    goto :goto_15

    :catchall_4
    move-exception v0

    goto :goto_16

    :cond_24
    :goto_15
    monitor-exit v2

    return-void

    :goto_16
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    throw v0

    :pswitch_19
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LYa;

    iget-object v0, v0, LYa;->h:Landroid/view/ActionMode;

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Landroid/view/ActionMode;->finish()V

    :cond_25
    return-void

    :pswitch_1a
    move/from16 v25, v7

    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LS8;

    invoke-virtual {v0}, LS8;->e()Z

    move-result v3

    iget-object v4, v0, LS8;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    if-nez v3, :cond_26

    goto/16 :goto_1b

    :cond_26
    const-string v3, "ContentCapture:changeChecker"

    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    move/from16 v3, v25

    :try_start_8
    invoke-virtual {v4, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V

    iget-object v3, v0, LS8;->l:Lp31;

    iget-object v5, v3, Lwx0;->b:[I

    iget-object v3, v3, Lwx0;->a:[J

    array-length v6, v3

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_2a

    const/4 v7, 0x0

    :goto_17
    aget-wide v10, v3, v7

    not-long v12, v10

    shl-long/2addr v12, v2

    and-long/2addr v12, v10

    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v12, v14

    cmp-long v8, v12, v14

    if-eqz v8, :cond_29

    sub-int v8, v7, v6

    not-int v8, v8

    ushr-int/lit8 v8, v8, 0x1f

    const/16 v12, 0x8

    rsub-int/lit8 v8, v8, 0x8

    move-wide v13, v10

    const/4 v10, 0x0

    :goto_18
    if-ge v10, v8, :cond_28

    const-wide/16 v15, 0xff

    and-long/2addr v15, v13

    const-wide/16 v17, 0x80

    cmp-long v11, v15, v17

    if-gez v11, :cond_27

    shl-int/lit8 v11, v7, 0x3

    add-int/2addr v11, v10

    aget v11, v5, v11

    invoke-virtual {v0}, LS8;->d()Lwx0;

    move-result-object v15

    invoke-virtual {v15, v11}, Lwx0;->a(I)Z

    move-result v15

    if-nez v15, :cond_27

    iget-object v15, v0, LS8;->d:Ljava/util/ArrayList;

    move-object/from16 v16, v15

    new-instance v15, LFE;

    move-object/from16 v22, v3

    iget-wide v2, v0, LS8;->k:J

    sget-object v19, LGE;->b:LGE;

    const/16 v20, 0x0

    move-wide/from16 v17, v2

    move-object/from16 v2, v16

    move/from16 v16, v11

    invoke-direct/range {v15 .. v20}, LFE;-><init>(IJLGE;LQ22;)V

    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, LS8;->h:Ljr;

    sget-object v3, LTi2;->a:LTi2;

    invoke-interface {v2, v3}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_19

    :cond_27
    move-object/from16 v22, v3

    :goto_19
    shr-long/2addr v13, v12

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v3, v22

    const/4 v2, 0x7

    goto :goto_18

    :cond_28
    move-object/from16 v22, v3

    if-ne v8, v12, :cond_2a

    goto :goto_1a

    :cond_29
    move-object/from16 v22, v3

    :goto_1a
    if-eq v7, v6, :cond_2a

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v3, v22

    const/4 v2, 0x7

    goto :goto_17

    :cond_2a
    const-string v2, "ContentCapture:sendAppearEvents"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :try_start_9
    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v2

    invoke-virtual {v2}, LTP1;->a()LQP1;

    move-result-object v2

    iget-object v3, v0, LS8;->m:LRP1;

    invoke-virtual {v0, v2, v3}, LS8;->g(LQP1;LRP1;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {v0}, LS8;->d()Lwx0;

    move-result-object v2

    invoke-virtual {v0, v2}, LS8;->b(Lwx0;)V

    invoke-virtual {v0}, LS8;->k()V

    const/4 v9, 0x0

    iput-boolean v9, v0, LS8;->n:Z
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    invoke-static {}, Landroid/os/Trace;->endSection()V

    :goto_1b
    return-void

    :catchall_5
    move-exception v0

    goto :goto_1c

    :catchall_6
    move-exception v0

    :try_start_b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    :goto_1c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :pswitch_1b
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, LC8;

    const-string v2, "measureAndLayout"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_c
    iget-object v2, v0, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string v2, "checkForSemanticsChanges"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_d
    invoke-virtual {v0}, LC8;->n()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    invoke-static {}, Landroid/os/Trace;->endSection()V

    const/4 v9, 0x0

    iput-boolean v9, v0, LC8;->J:Z

    return-void

    :catchall_7
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :catchall_8
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :pswitch_1c
    iget-object v0, v1, Lk5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;

    invoke-static {v0}, Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;->a(Lcom/ironsource/mediationsdk/adquality/AdQualityBridge;)V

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
