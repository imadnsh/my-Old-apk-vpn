.class public final synthetic Lmj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lmj0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    const-string v0, "handleMotionEvent"

    iget v1, p0, Lmj0;->a:I

    const/4 v2, 0x0

    packed-switch v1, :pswitch_data_0

    invoke-static {}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->b()LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->isCurrentThread()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    sget-object v0, LHQ0;->a:LYC;

    return-object v2

    :pswitch_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "CompositionLocal LocalSavedStateRegistryOwner not present"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_4
    sget-object v0, LCQ0;->a:LD02;

    sget-object v0, LTA1;->d:LTA1;

    return-object v0

    :pswitch_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "CompositionLocal LocalLifecycleOwner not present"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_6
    sget-object v0, LBB0;->b:LAB0;

    return-object v0

    :pswitch_7
    sget-object v0, LiC0;->b:LhC0;

    return-object v0

    :pswitch_8
    sget-object v0, LZB0;->b:LVr1;

    return-object v0

    :pswitch_9
    sget-object v0, LdC0;->b:LCQ1;

    return-object v0

    :pswitch_a
    sget-object v0, LoC0;->b:LCQ1;

    return-object v0

    :pswitch_b
    invoke-static {}, Lcom/ironsource/Jg;->c()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_c
    const-class v1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    const-class v3, Landroid/view/MotionEvent;

    const-class v4, LSz0;

    :try_start_0
    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    filled-new-array {v3, v1, v5}, [Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v4, v0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :try_start_1
    filled-new-array {v3, v1}, [Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v4, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    move-object v0, v2

    :goto_0
    return-object v0

    :pswitch_d
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->r()Lcom/ironsource/Fe;

    move-result-object v0

    return-object v0

    :pswitch_e
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->p()Lcom/ironsource/la;

    move-result-object v0

    return-object v0

    :pswitch_f
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->t()Lcom/ironsource/la;

    move-result-object v0

    return-object v0

    :pswitch_10
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->u()Lcom/ironsource/la;

    move-result-object v0

    return-object v0

    :pswitch_11
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->o()Lcom/ironsource/la;

    move-result-object v0

    return-object v0

    :pswitch_12
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->q()Landroid/os/Handler;

    move-result-object v0

    return-object v0

    :pswitch_13
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->s()Lcom/ironsource/Vf;

    move-result-object v0

    return-object v0

    :pswitch_14
    invoke-static {}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->n()Lcom/ironsource/environment/thread/b;

    move-result-object v0

    return-object v0

    :pswitch_15
    sget-object v0, Lbx0;->a:LD02;

    return-object v2

    :pswitch_16
    sget-object v0, LJu0;->a:LYC;

    sget-object v0, LNN;->a:LNN;

    return-object v0

    :pswitch_17
    new-instance v0, Lfr0;

    invoke-direct {v0}, Lfr0;-><init>()V

    return-object v0

    :pswitch_18
    invoke-static {}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->G()Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

    :pswitch_19
    invoke-static {}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->s()Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

    :pswitch_1a
    invoke-static {}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->x()Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

    :pswitch_1b
    invoke-static {}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->Q()Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

    :pswitch_1c
    invoke-static {}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->d()Lcom/unity3d/ads/adplayer/ExposedFunction;

    move-result-object v0

    return-object v0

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
