.class public final synthetic LR71;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LR71;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LR71;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->T2()Lcom/unity3d/ads/core/domain/IsCronetFallbackAvailable;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->C()Lcom/unity3d/services/core/network/core/CronetEngineBuilderFactory;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->M1()Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;

    move-result-object v0

    return-object v0

    :pswitch_2
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->I3()Lcom/unity3d/ads/core/domain/billing/IsBillingClientAvailable;

    move-result-object v0

    return-object v0

    :pswitch_3
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->k1()Lcom/unity3d/ads/core/domain/HandleDebugSettings;

    move-result-object v0

    return-object v0

    :pswitch_4
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->M0()Lcom/unity3d/ads/core/data/datasource/FIdExistenceDataSource;

    move-result-object v0

    return-object v0

    :pswitch_5
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->V1()Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    move-result-object v0

    return-object v0

    :pswitch_6
    sget-object v0, LHP1;->a:LYC;

    return-object v3

    :pswitch_7
    new-instance v0, LHN1;

    invoke-direct {v0, v2}, LHN1;-><init>(I)V

    return-object v0

    :pswitch_8
    sget-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->j:LMM1;

    const-string v0, "[RNScreens] Attempt to require missing react context"

    return-object v0

    :pswitch_9
    sget-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->j:LMM1;

    const-string v0, "[RNScreens] ReactContext missing in onHostResume! This should not happen."

    return-object v0

    :pswitch_a
    sget-object v0, Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;->j:LMM1;

    const-string v0, "[RNScreens] Context was null-ed before dummy layout was initialized"

    return-object v0

    :pswitch_b
    sget-object v0, LvL1;->a:LD02;

    return-object v3

    :pswitch_c
    new-instance v0, LrL1;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-direct {v0, v1}, LrL1;-><init>(Ljava/util/Map;)V

    return-object v0

    :pswitch_d
    invoke-static {}, Lcom/ironsource/S9;->c()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_e
    sget-object v0, LoJ1;->a:LD02;

    sget-object v0, LOA;->c:LOA;

    return-object v0

    :pswitch_f
    new-instance v0, LYv2;

    invoke-static {}, Lcom/facebook/yoga/YogaNative;->jni_YGConfigNewJNI()J

    move-result-wide v1

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    iput-wide v1, v0, LYv2;->a:J

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Lcom/facebook/yoga/YogaNative;->jni_YGConfigSetPointScaleFactorJNI(JF)V

    iget-wide v1, v0, LYv2;->a:J

    const v3, 0x7fffffff

    invoke-static {v1, v2, v3}, Lcom/facebook/yoga/YogaNative;->jni_YGConfigSetErrataJNI(JI)V

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Failed to allocate native memory"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_10
    const-class v0, LiC1;

    const-string v2, "backingMap"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    return-object v0

    :pswitch_11
    sget-object v0, LhB1;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    :try_start_0
    const-string v2, "mScrollEnabled"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move-object v3, v0

    :goto_1
    check-cast v3, Ljava/lang/reflect/Field;

    :goto_2
    return-object v3

    :pswitch_12
    sget-object v0, LhB1;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-nez v0, :cond_3

    goto :goto_6

    :cond_3
    :try_start_1
    const-string v1, "getScrollEnabled"

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_3
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_4

    move-object v1, v3

    :cond_4
    check-cast v1, Ljava/lang/reflect/Method;

    if-nez v1, :cond_6

    :try_start_2
    const-string v1, "isScrollEnabled"

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_4
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    move-object v3, v0

    :goto_5
    check-cast v3, Ljava/lang/reflect/Method;

    goto :goto_6

    :cond_6
    move-object v3, v1

    :goto_6
    return-object v3

    :pswitch_13
    :try_start_3
    const-string v0, "com.facebook.react.views.scroll.ReactNestedScrollView"

    const-class v1, LKB1;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_7
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_7

    goto :goto_8

    :cond_7
    move-object v3, v0

    :goto_8
    check-cast v3, Ljava/lang/Class;

    return-object v3

    :pswitch_14
    new-instance v0, LJA1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :pswitch_15
    sget-object v0, LJU;->a:LAP;

    sget-object v0, LlV0;->a:Lqj0;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0

    :pswitch_16
    const-string v0, "RNGestureHandlerRootView"

    sget-object v1, Lcom/facebook/react/bridge/ModuleSpec;->Companion:Lcom/facebook/react/bridge/ModuleSpec$Companion;

    new-instance v2, LmV0;

    const/16 v3, 0x18

    invoke-direct {v2, v3}, LmV0;-><init>(I)V

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ModuleSpec$Companion;->viewManagerSpec(Ljavax/inject/Provider;)Lcom/facebook/react/bridge/ModuleSpec;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "RNGestureHandlerButton"

    new-instance v2, LmV0;

    const/16 v4, 0x19

    invoke-direct {v2, v4}, LmV0;-><init>(I)V

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ModuleSpec$Companion;->viewManagerSpec(Ljavax/inject/Provider;)Lcom/facebook/react/bridge/ModuleSpec;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_17
    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    return-object v0

    :pswitch_18
    new-instance v0, LCj1;

    invoke-direct {v0}, LCj1;-><init>()V

    return-object v0

    :pswitch_19
    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    sget-object v0, Ljj1;->p:LZi1;

    sget-object v1, Ljj1;->q:Ljj1;

    if-nez v1, :cond_9

    monitor-enter v0

    :try_start_4
    sget-object v1, Ljj1;->q:Ljj1;

    if-nez v1, :cond_8

    new-instance v1, Ljj1;

    invoke-direct {v1}, Ljj1;-><init>()V

    sput-object v1, Ljj1;->q:Ljj1;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_9

    :catchall_4
    move-exception v1

    goto :goto_a

    :cond_8
    :goto_9
    monitor-exit v0

    goto :goto_b

    :goto_a
    monitor-exit v0

    throw v1

    :cond_9
    :goto_b
    return-object v1

    :pswitch_1a
    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1b
    sget-object v0, Lt00;->a:Lt00;

    return-object v0

    :pswitch_1c
    new-instance v0, Lcom/marsounjan/icmp4a/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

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
