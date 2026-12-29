.class public final synthetic LfG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LfG;->a:I

    iput-object p1, p0, LfG;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    iget v0, v1, LfG;->a:I

    const/4 v2, 0x1

    sget-object v3, LTi2;->a:LTi2;

    const/4 v5, 0x0

    iget-object v6, v1, LfG;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v6, LHL1;

    invoke-interface {v6}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    new-instance v2, LgE1;

    invoke-direct {v2, v6, v5}, LgE1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, LHN0;->a(LWN0;)V

    return-object v3

    :pswitch_0
    check-cast v6, Luo2;

    invoke-static {v6}, Lrh0;->z(Luo2;)LBL1;

    move-result-object v0

    return-object v0

    :pswitch_1
    check-cast v6, LwL1;

    iget-object v0, v6, LwL1;->c:LFL1;

    if-eqz v0, :cond_1

    new-array v2, v5, [Lkotlin/Pair;

    invoke-static {v2, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lkotlin/Pair;

    invoke-static {v2}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v0, v2}, LFL1;->b(Landroid/os/Bundle;)V

    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v2

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v4, 0x0

    :goto_1
    return-object v4

    :pswitch_2
    check-cast v6, LpL1;

    iget-object v0, v6, LpL1;->a:LKL1;

    iget-object v2, v6, LpL1;->d:Ljava/lang/Object;

    if-eqz v2, :cond_2

    invoke-interface {v0, v6, v2}, LKL1;->d(LLL1;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Value should be initialized"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_3
    check-cast v6, Lcom/ironsource/S2;

    invoke-static {v6}, Lcom/ironsource/S2;->S(Lcom/ironsource/S2;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_4
    check-cast v6, LA10;

    iget-object v0, v6, LA10;->c:Ljava/lang/Object;

    check-cast v0, LzF0;

    invoke-interface {v0}, LzF0;->f()LkE0;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type kotlin.reflect.KClass<*>"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LXD0;

    invoke-static {v0}, LCg2;->Q(LXD0;)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LhF0;

    invoke-interface {v7}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Ljava/lang/annotation/Annotation;

    instance-of v10, v10, Lexpo/modules/kotlin/records/Field;

    if-eqz v10, :cond_4

    goto :goto_3

    :cond_5
    const/4 v9, 0x0

    :goto_3
    check-cast v9, Lexpo/modules/kotlin/records/Field;

    if-nez v9, :cond_6

    const/4 v8, 0x0

    goto/16 :goto_e

    :cond_6
    iget-object v8, v6, LA10;->b:Ljava/lang/Object;

    check-cast v8, Log2;

    invoke-interface {v7}, LSD0;->getReturnType()LzF0;

    move-result-object v10

    invoke-virtual {v8, v10}, Log2;->a(LzF0;)Llg2;

    move-result-object v8

    invoke-interface {v7}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_8

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Ljava/lang/annotation/Annotation;

    instance-of v12, v12, LAH1;

    if-eqz v12, :cond_7

    goto :goto_4

    :cond_8
    const/4 v11, 0x0

    :goto_4
    check-cast v11, LAH1;

    if-eqz v11, :cond_9

    move v10, v2

    goto :goto_5

    :cond_9
    move v10, v5

    :goto_5
    invoke-interface {v7}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v11

    check-cast v11, Ljava/lang/Iterable;

    new-instance v12, Ljava/util/ArrayList;

    const/16 v13, 0xa

    invoke-static {v11, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v14

    invoke-direct {v12, v14}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_d

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/annotation/Annotation;

    invoke-static {v14}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v15

    invoke-interface {v15}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v15

    check-cast v15, Ljava/lang/Iterable;

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :cond_a
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_b

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v4, v16

    check-cast v4, Ljava/lang/annotation/Annotation;

    instance-of v4, v4, LSn;

    if-eqz v4, :cond_a

    goto :goto_7

    :cond_b
    const/16 v16, 0x0

    :goto_7
    move-object/from16 v4, v16

    check-cast v4, LSn;

    if-nez v4, :cond_c

    const/4 v15, 0x0

    goto :goto_8

    :cond_c
    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_8
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_d
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_e
    :goto_9
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    if-eqz v12, :cond_e

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_f
    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v4, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_17

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    iget-object v3, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/annotation/Annotation;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, LSn;

    invoke-interface {v0}, LSn;->binder()Ljava/lang/Class;

    move-result-object v0

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->d()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_14

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LtE0;

    invoke-interface {v7}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    instance-of v8, v7, Ljava/util/Collection;

    if-eqz v8, :cond_10

    move-object v8, v7

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_10

    goto :goto_b

    :cond_10
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_11
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_12

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVE0;

    check-cast v8, LYE0;

    invoke-virtual {v8}, LYE0;->m()Z

    move-result v8

    if-nez v8, :cond_11

    goto :goto_a

    :cond_12
    :goto_b
    if-eqz v5, :cond_13

    :goto_c
    const/4 v4, 0x0

    goto :goto_d

    :cond_13
    move v5, v2

    move-object v4, v6

    goto :goto_a

    :cond_14
    if-nez v5, :cond_15

    goto :goto_c

    :cond_15
    :goto_d
    check-cast v4, LtE0;

    if-eqz v4, :cond_16

    sget-object v0, Lt00;->a:Lt00;

    invoke-interface {v4, v0}, LSD0;->callBy(Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type expo.modules.kotlin.records.ValidationBinder"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_16
    new-instance v2, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Class should have a single no-arg constructor: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_17
    new-instance v4, LYD1;

    invoke-direct {v4, v8, v9, v10, v11}, LYD1;-><init>(Llg2;Lexpo/modules/kotlin/records/Field;ZLjava/util/ArrayList;)V

    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v7, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_e
    if-eqz v8, :cond_3

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_18
    invoke-static {v3}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_5
    check-cast v6, Lhq1;

    sget-object v0, Lfq1;->f:Lfq1;

    new-array v2, v5, [LAQ1;

    new-instance v3, LjV0;

    const/16 v4, 0x11

    invoke-direct {v3, v6, v4}, LjV0;-><init>(Ljava/lang/Object;I)V

    const-string v4, "kotlinx.serialization.Polymorphic"

    invoke-static {v4, v0, v2, v3}, LGz0;->D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object v0

    iget-object v2, v6, Lhq1;->a:LXD0;

    const-string v3, "context"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LmF;

    invoke-direct {v3, v0, v2}, LmF;-><init>(LCQ1;LXD0;)V

    return-object v3

    :pswitch_6
    check-cast v6, LKp1;

    new-instance v0, LIp1;

    invoke-direct {v0, v6}, LIp1;-><init>(LKp1;)V

    return-object v0

    :pswitch_7
    check-cast v6, LXc1;

    sget-object v0, LH12;->i:LH12;

    new-array v2, v5, [LAQ1;

    new-instance v3, LjV0;

    const/16 v4, 0xb

    invoke-direct {v3, v6, v4}, LjV0;-><init>(Ljava/lang/Object;I)V

    const-string v4, "kotlin.Unit"

    invoke-static {v4, v0, v2, v3}, LGz0;->D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object v0

    return-object v0

    :pswitch_8
    check-cast v6, Lcom/app/gamebooster/features/ping/NetworkPingService;

    sget v0, Lcom/app/gamebooster/features/ping/NetworkPingService;->f:I

    const-string v0, "notification"

    invoke-virtual {v6, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/NotificationManager;

    return-object v0

    :pswitch_9
    check-cast v6, Lcom/facebook/react/bridge/Promise;

    invoke-static {v6}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->a(Lcom/facebook/react/bridge/Promise;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_a
    check-cast v6, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    invoke-static {v6}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->a(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_b
    check-cast v6, Ltv;

    invoke-interface {v6}, LAD1;->n()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li21;

    return-object v0

    :pswitch_c
    check-cast v6, Lw11;

    iput-boolean v2, v6, Lw11;->c:Z

    iget-object v0, v6, Lw11;->a:Ln11;

    iget-object v2, v6, Lw11;->b:Lq11;

    iget-object v3, v2, Lq11;->a:Ljava/lang/String;

    const-string v4, ".jsObject"

    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "[ExpoModulesCore] "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0}, Ln11;->b()Lhg;

    move-result-object v4

    iget-object v0, v0, Ln11;->a:LqK1;

    if-eqz v0, :cond_1d

    iget-object v0, v0, LqK1;->f:Lexpo/modules/kotlin/jni/JNIDeallocator;

    new-instance v7, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    invoke-direct {v7, v0}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    iget-object v8, v2, Lq11;->b:LRc1;

    invoke-static {v6, v4, v8, v7, v3}, Lw11;->a(Lw11;Lhg;LRc1;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    const-string v8, "__expo_module_name__"

    new-array v10, v5, [Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v11, Lsr2;

    const/16 v9, 0x16

    invoke-direct {v11, v6, v9}, Lsr2;-><init>(Ljava/lang/Object;I)V

    new-array v13, v5, [Lexpo/modules/kotlin/jni/ExpectedType;

    const/4 v14, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    invoke-virtual/range {v7 .. v14}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerProperty(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V

    new-instance v8, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    invoke-direct {v8, v0}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    iget-object v9, v2, Lq11;->c:Ljava/util/Map;

    new-instance v10, Lu11;

    invoke-direct {v10, v0, v8, v6, v4}, Lu11;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lw11;Lhg;)V

    new-instance v11, Lv11;

    invoke-direct {v11, v10}, Lv11;-><init>(Lu11;)V

    invoke-interface {v9, v11}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    const-string v9, "ViewPrototypes"

    invoke-virtual {v7, v9, v8}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerObject(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V

    const-string v8, "[ExpoModulesCore] Attaching classes"

    invoke-static {v8}, Lth0;->h(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, v2, Lq11;->e:Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcx;

    new-instance v9, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    invoke-direct {v9, v0}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    iget-object v10, v8, Lcx;->c:LRc1;

    iget-object v11, v8, Lcx;->a:Ljava/lang/String;

    invoke-static {v6, v4, v10, v9, v11}, Lw11;->a(Lw11;Lhg;LRc1;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    iget-object v10, v8, Lcx;->b:Lr42;

    iget-object v12, v10, Lhe;->d:LzF0;

    if-eqz v12, :cond_19

    invoke-interface {v12}, LzF0;->f()LkE0;

    move-result-object v12

    goto :goto_10

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_19
    const/4 v12, 0x0

    :goto_10
    instance-of v13, v12, LXD0;

    if-eqz v13, :cond_1a

    check-cast v12, LXD0;

    goto :goto_11

    :cond_1a
    const/4 v12, 0x0

    :goto_11
    if-eqz v12, :cond_1b

    invoke-static {v12}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v12

    goto :goto_12

    :cond_1b
    const/4 v12, 0x0

    :goto_12
    iget-object v13, v8, Lcx;->a:Ljava/lang/String;

    invoke-virtual {v10}, Lhe;->d()Z

    move-result v14

    iget-boolean v8, v8, Lcx;->d:Z

    invoke-virtual {v10}, Lhe;->c()Ljava/util/ArrayList;

    move-result-object v15

    new-array v1, v5, [Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lexpo/modules/kotlin/jni/ExpectedType;

    const-string v15, "moduleName"

    invoke-static {v11, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move v15, v14

    new-instance v14, LX5;

    const/16 v5, 0x10

    invoke-direct {v14, v10, v11, v4, v5}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v11, v12

    move v10, v15

    move v12, v8

    move-object v8, v13

    move-object v13, v1

    invoke-virtual/range {v7 .. v14}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerClass(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v1, p0

    const/4 v5, 0x0

    goto :goto_f

    :cond_1c
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    new-instance v1, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    invoke-direct {v1, v0, v3}, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;->decorate(Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v1

    :catchall_1
    move-exception v0

    goto :goto_14

    :goto_13
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_1d
    const-string v0, "The module wasn\'t created! You can\'t access the runtime context."

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_14
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :pswitch_d
    check-cast v6, Ln11;

    invoke-virtual {v6}, Ln11;->b()Lhg;

    move-result-object v0

    iget-object v1, v0, Lhg;->b:LqK1;

    :try_start_4
    iget-object v0, v0, Lhg;->a:LE11;

    const-class v2, Lj20;

    iget-object v0, v0, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_15

    :catch_0
    const/4 v0, 0x0

    :goto_15
    check-cast v0, Lj20;

    if-nez v0, :cond_1e

    const/4 v4, 0x0

    goto :goto_18

    :cond_1e
    iget-object v2, v1, LqK1;->c:LD11;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LD11;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_20

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lw11;

    iget-object v4, v4, Lw11;->a:Ln11;

    if-ne v4, v6, :cond_1f

    goto :goto_16

    :cond_20
    const/4 v3, 0x0

    :goto_16
    instance-of v2, v3, Lw11;

    if-eqz v2, :cond_21

    move-object v4, v3

    check-cast v4, Lw11;

    goto :goto_17

    :cond_21
    const/4 v4, 0x0

    :goto_17
    if-eqz v4, :cond_22

    iget-object v1, v1, LqK1;->a:Ljava/lang/ref/WeakReference;

    new-instance v2, LxE0;

    invoke-direct {v2, v4, v0, v1}, LxE0;-><init>(Lw11;Lj20;Ljava/lang/ref/WeakReference;)V

    move-object v4, v2

    :goto_18
    return-object v4

    :cond_22
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot create an event emitter for the module that isn\'t present in the module registry."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_e
    check-cast v6, LfN0;

    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    iget-object v1, v6, LfN0;->a:Landroid/view/View;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    return-object v0

    :pswitch_f
    check-cast v6, Landroid/app/ApplicationExitInfo;

    invoke-static {v6}, Lcom/ironsource/Ld;->d(Landroid/app/ApplicationExitInfo;)[Ljava/lang/StackTraceElement;

    move-result-object v0

    return-object v0

    :pswitch_10
    check-cast v6, LxM0;

    invoke-virtual {v6}, LxM0;->h()LoM0;

    move-result-object v0

    iget v0, v0, LoM0;->n:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_11
    check-cast v6, LjG0;

    new-instance v0, LiG0;

    invoke-direct {v0, v6}, LiG0;-><init>(LjG0;)V

    return-object v0

    :pswitch_12
    check-cast v6, Lxt2;

    invoke-virtual {v6}, Lxt2;->b()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    int-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_13
    check-cast v6, LHw0;

    iget-object v0, v6, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "input_method"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0

    :pswitch_14
    check-cast v6, LSG;

    invoke-interface {v6}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    invoke-static {v0}, LeM;->L(LHG;)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_15
    check-cast v6, Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;

    invoke-static {v6}, Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;->a(Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_16
    check-cast v6, Lexpo/modules/kotlin/ExpoBridgeModule;

    invoke-static {v6}, Lexpo/modules/kotlin/ExpoBridgeModule;->a(Lexpo/modules/kotlin/ExpoBridgeModule;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_17
    check-cast v6, Ljj1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljj1;->e()V

    return-object v3

    :pswitch_18
    check-cast v6, Lb00;

    iget-object v0, v6, Lb00;->d:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, v6, Lb00;->f:Ljava/lang/Object;

    check-cast v1, LQF;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    return-object v3

    :pswitch_19
    check-cast v6, Lq72;

    invoke-interface {v6}, Lq72;->close()V

    return-object v3

    :pswitch_1a
    check-cast v6, LHS;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, v6, LHS;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/SharedPreferences;

    const-string v2, "expire"

    const-wide/16 v3, 0x0

    invoke-interface {v1, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-lez v2, :cond_24

    const-string v2, "bundle"

    const/4 v3, 0x0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_24

    const/4 v4, 0x0

    invoke-static {v2, v4}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v2

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v5

    array-length v6, v2

    invoke-virtual {v5, v2, v4, v6}, Landroid/os/Parcel;->unmarshall([BII)V

    invoke-virtual {v5, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {v5, v3}, Landroid/os/Parcel;->readBundle(Ljava/lang/ClassLoader;)Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    if-nez v2, :cond_23

    goto :goto_19

    :cond_23
    move-object v0, v2

    :cond_24
    :goto_19
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v0

    :pswitch_1b
    check-cast v6, LFg1;

    new-instance v0, Le82;

    const/4 v1, 0x0

    invoke-direct {v0, v6, v1}, Le82;-><init>(LFg1;F)V

    return-object v0

    :pswitch_1c
    check-cast v6, LeN0;

    invoke-virtual {v6}, LeN0;->d()Lf92;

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
