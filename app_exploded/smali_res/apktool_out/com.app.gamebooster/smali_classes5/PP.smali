.class public final synthetic LPP;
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

    iput p2, p0, LPP;->a:I

    iput-object p1, p0, LPP;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LPP;->a:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LQU0;

    invoke-virtual {v0}, LQU0;->c()V

    return-void

    :pswitch_0
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LIU0;

    iget-object v1, v0, LIU0;->O:Ljava/util/concurrent/Semaphore;

    iget-object v2, v0, LIU0;->q:LMC;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->acquire()V

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, LSU0;->a()F

    move-result v0

    invoke-virtual {v2, v0}, LMC;->r(F)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catch_0
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->release()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->release()V

    throw v0

    :goto_0
    return-void

    :pswitch_1
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/zip/ZipInputStream;

    invoke-static {v0}, Ljl2;->b(Ljava/io/Closeable;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    invoke-static {v0}, Ljl2;->b(Ljava/io/Closeable;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LBT0;

    invoke-virtual {v0, v3}, Ljg0;->a(Z)V

    return-void

    :pswitch_4
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/utils/LifecycleManager;

    invoke-static {v0}, Lcom/adapty/internal/utils/LifecycleManager;->a(Lcom/adapty/internal/utils/LifecycleManager;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;

    invoke-static {v0}, Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;->c(Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LCA0;

    invoke-virtual {v0}, LCA0;->i()V

    return-void

    :pswitch_8
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mb;

    invoke-static {v0}, Lcom/ironsource/Ib;->f(Lcom/ironsource/mb;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Class;

    invoke-static {v0}, Lcom/ironsource/Ib;->e(Ljava/lang/Class;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lfl0;

    invoke-virtual {v0}, Lfl0;->J()V

    return-void

    :pswitch_b
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LK71;

    invoke-virtual {v0}, LK71;->u()V

    return-void

    :pswitch_c
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v0, v0, Landroidx/fragment/app/x;->n:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkd0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_1
    return-void

    :pswitch_d
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LUb0;

    const-string v2, "fetchFonts result is not OK. ("

    iget-object v4, v0, LUb0;->d:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    iget-object v5, v0, LUb0;->h:Lbv2;

    if-nez v5, :cond_2

    monitor-exit v4

    goto/16 :goto_8

    :catchall_1
    move-exception v0

    goto/16 :goto_a

    :cond_2
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v0}, LUb0;->c()Lrc0;

    move-result-object v4

    iget v5, v4, Lrc0;->f:I

    if-ne v5, v1, :cond_3

    iget-object v1, v0, LUb0;->d:Ljava/lang/Object;

    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    monitor-exit v1

    goto :goto_2

    :catchall_2
    move-exception v2

    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    move-exception v1

    goto/16 :goto_6

    :cond_3
    :goto_2
    if-nez v5, :cond_6

    :try_start_5
    const-string v1, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    sget v2, LLc2;->a:I

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    iget-object v1, v0, LUb0;->c:LV81;

    iget-object v2, v0, LUb0;->a:Landroid/content/Context;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    filled-new-array {v4}, [Lrc0;

    move-result-object v1

    sget-object v5, Lch2;->a:LA;

    const-string v5, "TypefaceCompat.createFromFontInfo"

    invoke-static {v5}, Lth0;->h(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    :try_start_6
    sget-object v5, Lch2;->a:LA;

    invoke-virtual {v5, v2, v1, v3}, LA;->x0(Landroid/content/Context;[Lrc0;I)Landroid/graphics/Typeface;

    move-result-object v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-object v2, v0, LUb0;->a:Landroid/content/Context;

    iget-object v3, v4, Lrc0;->a:Landroid/net/Uri;

    invoke-static {v2, v3}, LsC2;->I(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;

    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    if-eqz v2, :cond_5

    if-eqz v1, :cond_5

    :try_start_8
    const-string v3, "EmojiCompat.MetadataRepo.create"

    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    new-instance v3, LTs;

    invoke-static {v2}, LpY0;->C(Ljava/nio/MappedByteBuffer;)Lj01;

    move-result-object v2

    invoke-direct {v3, v1, v2}, LTs;-><init>(Landroid/graphics/Typeface;Lj01;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :try_start_9
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-object v1, v0, LUb0;->d:Ljava/lang/Object;

    monitor-enter v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :try_start_b
    iget-object v2, v0, LUb0;->h:Lbv2;

    if-eqz v2, :cond_4

    invoke-virtual {v2, v3}, Lbv2;->F(LTs;)V

    goto :goto_3

    :catchall_4
    move-exception v2

    goto :goto_4

    :cond_4
    :goto_3
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    :try_start_c
    invoke-virtual {v0}, LUb0;->b()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    goto :goto_8

    :goto_4
    :try_start_d
    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    :try_start_e
    throw v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    :catchall_5
    move-exception v1

    :try_start_f
    sget v2, LLc2;->a:I

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v1

    :cond_5
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Unable to open file."

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_6
    move-exception v1

    goto :goto_5

    :catchall_7
    move-exception v1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    :goto_5
    :try_start_10
    sget v2, LLc2;->a:I

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v1

    :cond_6
    new-instance v1, Ljava/lang/RuntimeException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    :goto_6
    iget-object v2, v0, LUb0;->d:Ljava/lang/Object;

    monitor-enter v2

    :try_start_11
    iget-object v3, v0, LUb0;->h:Lbv2;

    if-eqz v3, :cond_7

    invoke-virtual {v3, v1}, Lbv2;->E(Ljava/lang/Throwable;)V

    goto :goto_7

    :catchall_8
    move-exception v0

    goto :goto_9

    :cond_7
    :goto_7
    monitor-exit v2
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    invoke-virtual {v0}, LUb0;->b()V

    :goto_8
    return-void

    :goto_9
    :try_start_12
    monitor-exit v2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    throw v0

    :goto_a
    :try_start_13
    monitor-exit v4
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    throw v0

    :pswitch_e
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowView;

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/ui/FlowView;->a(Lcom/adapty/internal/crossplatform/ui/FlowView;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Le90;

    invoke-virtual {v0}, Ljg0;->m()V

    return-void

    :pswitch_10
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/installations/FirebaseInstallations;

    invoke-static {v0}, Lcom/google/firebase/installations/FirebaseInstallations;->d(Lcom/google/firebase/installations/FirebaseInstallations;)V

    return-void

    :pswitch_11
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Le20;

    iget-boolean v1, v0, Le20;->b:Z

    if-nez v1, :cond_9

    iput-boolean v2, v0, Le20;->b:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_8

    sget-object v2, LXy1;->d:LXy1;

    iget-object v0, v0, Le20;->d:Ljava/lang/Object;

    check-cast v0, LA50;

    iget-object v0, v0, LA50;->e:Le20;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    goto :goto_b

    :cond_8
    const-string v0, "ReactChoreographer needs to be initialized."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    :goto_b
    return-void

    :pswitch_12
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Le20;

    iget-boolean v1, v0, Le20;->b:Z

    if-nez v1, :cond_b

    iput-boolean v2, v0, Le20;->b:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_a

    sget-object v2, LXy1;->d:LXy1;

    iget-object v0, v0, Le20;->d:Ljava/lang/Object;

    check-cast v0, Lf20;

    iget-object v0, v0, Lf20;->j:Le20;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    goto :goto_c

    :cond_a
    const-string v0, "ReactChoreographer needs to be initialized."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_b
    :goto_c
    return-void

    :pswitch_13
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lf20;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, v0, Lf20;->j:Le20;

    iput-boolean v2, v0, Le20;->c:Z

    return-void

    :pswitch_14
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LTC1;

    if-nez v0, :cond_c

    goto :goto_e

    :cond_c
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_d

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_d

    :cond_d
    const/4 v1, 0x0

    :goto_d
    if-nez v1, :cond_e

    goto :goto_e

    :cond_e
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :goto_e
    return-void

    :pswitch_15
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LQX;

    iget-object v1, v0, LQX;->h:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {v1}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    move-result v1

    invoke-virtual {v0, v1}, LQX;->t(Z)V

    iput-boolean v1, v0, LQX;->m:Z

    return-void

    :pswitch_16
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LCU1;

    iput-boolean v3, v0, LCU1;->a:Z

    return-void

    :pswitch_17
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LqO;

    invoke-static {v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->a(LqO;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/debug/DevSettingsModule;

    invoke-static {v0}, Lcom/facebook/react/modules/debug/DevSettingsModule;->a(Lcom/facebook/react/modules/debug/DevSettingsModule;)V

    return-void

    :pswitch_19
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/debug/DevMenuModule;

    invoke-static {v0}, Lcom/facebook/react/modules/debug/DevMenuModule;->a(Lcom/facebook/react/modules/debug/DevMenuModule;)V

    return-void

    :pswitch_1a
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/devloading/DevLoadingModule;

    invoke-static {v0}, Lcom/facebook/react/modules/devloading/DevLoadingModule;->b(Lcom/facebook/react/modules/devloading/DevLoadingModule;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, LYP;

    invoke-virtual {v0, v3}, LYP;->d(Z)V

    return-void

    :pswitch_1c
    iget-object v0, p0, LPP;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/g;

    invoke-static {v1}, Landroidx/fragment/app/x;->M(I)Z

    move-result v1

    if-eqz v1, :cond_f

    const-string v1, "FragmentManager"

    const-string v2, "Transition for all operations has completed"

    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_f
    iget-object v1, v0, Landroidx/fragment/app/g;->c:Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQP;

    iget-object v2, v2, Landroidx/fragment/app/f;->a:Landroidx/fragment/app/E;

    invoke-virtual {v2, v0}, Landroidx/fragment/app/E;->c(LXX1;)V

    goto :goto_f

    :cond_10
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
