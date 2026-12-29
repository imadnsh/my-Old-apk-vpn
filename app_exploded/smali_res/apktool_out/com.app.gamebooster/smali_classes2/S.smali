.class public final synthetic LS;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, LS;->a:I

    iput-object p2, p0, LS;->b:Ljava/lang/Object;

    iput-object p3, p0, LS;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget v2, v1, LS;->a:I

    const/16 v3, 0x20

    const-wide v4, 0xffffffffL

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    packed-switch v2, :pswitch_data_0

    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LYE1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LWM1;

    check-cast v0, LSM1;

    const-string v4, "it"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, LYE1;->a:Ljava/lang/Object;

    if-eq v0, v2, :cond_0

    iget-object v2, v3, LWM1;->i:Ljava/util/HashSet;

    invoke-static {v2, v0}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    invoke-interface {v0}, LSM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getActivityState()LyM1;

    move-result-object v0

    sget-object v2, LyM1;->a:LyM1;

    if-ne v0, v2, :cond_2

    :cond_1
    move v7, v8

    :cond_2
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LVD1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v4, v2, LVD1;->d:Ljava/lang/Object;

    monitor-enter v4

    if-eqz v3, :cond_4

    if-eqz v0, :cond_5

    :try_start_0
    instance-of v5, v0, Ljava/util/concurrent/CancellationException;

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    move-object v0, v6

    :goto_0
    if-eqz v0, :cond_5

    invoke-static {v3, v0}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_4
    move-object v3, v6

    :cond_5
    :goto_1
    iput-object v3, v2, LVD1;->f:Ljava/lang/Throwable;

    iget-object v0, v2, LVD1;->v:Lg02;

    sget-object v2, LPD1;->a:LPD1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v6, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_2
    monitor-exit v4

    throw v0

    :pswitch_1
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LLC;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LP31;

    invoke-virtual {v2, v0}, LLC;->z(Ljava/lang/Object;)V

    if-eqz v3, :cond_6

    invoke-virtual {v3, v0}, LP31;->a(Ljava/lang/Object;)Z

    :cond_6
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LS92;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LzA1;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v2, v3, v0}, Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurSwitchManager;->a(LS92;LzA1;Z)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LV31;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    check-cast v0, Ldo1;

    new-instance v4, Lzd;

    invoke-direct {v4, v8, v3}, Lzd;-><init>(ILjava/util/ArrayList;)V

    iput-boolean v8, v0, Ldo1;->a:Z

    invoke-virtual {v4, v0}, Lzd;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-boolean v7, v0, Ldo1;->a:Z

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lqk1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Leo1;

    check-cast v0, Ldo1;

    iget-boolean v4, v2, Lqk1;->e:Z

    if-eqz v4, :cond_7

    iget v4, v2, Lqk1;->a:F

    invoke-interface {v0, v4}, LcR;->G(F)I

    move-result v4

    iget v2, v2, Lqk1;->b:F

    invoke-interface {v0, v2}, LcR;->G(F)I

    move-result v2

    invoke-static {v0, v3, v4, v2}, Ldo1;->q(Ldo1;Leo1;II)V

    goto :goto_3

    :cond_7
    iget v4, v2, Lqk1;->a:F

    invoke-interface {v0, v4}, LcR;->G(F)I

    move-result v4

    iget v2, v2, Lqk1;->b:F

    invoke-interface {v0, v2}, LcR;->G(F)I

    move-result v2

    const/4 v5, 0x0

    invoke-virtual {v0, v3, v4, v2, v5}, Ldo1;->k(Leo1;IIF)V

    :goto_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lgz2;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lte0;

    check-cast v0, LRi1;

    const-string v4, "intent"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Lgz2;->m(LRi1;)V

    invoke-interface {v3}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lyd1;

    iget-object v6, v1, LS;->c:Ljava/lang/Object;

    move-object v8, v6

    check-cast v8, Leo1;

    move-object v7, v0

    check-cast v7, Ldo1;

    iget-object v0, v2, Lyd1;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lyx0;

    iget-wide v9, v0, Lyx0;->a:J

    iget-boolean v0, v2, Lyd1;->b:Z

    if-eqz v0, :cond_8

    shr-long v2, v9, v3

    long-to-int v0, v2

    and-long v2, v9, v4

    long-to-int v2, v2

    invoke-static {v7, v8, v0, v2}, Ldo1;->t(Ldo1;Leo1;II)V

    goto :goto_4

    :cond_8
    shr-long v2, v9, v3

    long-to-int v0, v2

    and-long v2, v9, v4

    long-to-int v10, v2

    const/4 v11, 0x0

    const/16 v12, 0xc

    move v9, v0

    invoke-static/range {v7 .. v12}, Ldo1;->w(Ldo1;Leo1;IILkotlin/jvm/functions/Function1;I)V

    :goto_4
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_7
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    check-cast v0, LfI1;

    const-string v4, "newState"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move v7, v8

    :cond_9
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v3, v0}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->c(Lkotlin/jvm/functions/Function1;Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_9
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LUO0;

    check-cast v0, Ldo1;

    iget-object v3, v3, LUO0;->b:Ljava/lang/Object;

    check-cast v3, Lte0;

    invoke-static {v2, v3}, LUv2;->i(Ljava/util/List;Lte0;)Ljava/util/ArrayList;

    move-result-object v2

    if-eqz v2, :cond_b

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    :goto_5
    if-ge v7, v3, :cond_b

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lkotlin/Pair;

    iget-object v5, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Leo1;

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v4, Lte0;

    if-eqz v4, :cond_a

    invoke-interface {v4}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lyx0;

    iget-wide v8, v4, Lyx0;->a:J

    goto :goto_6

    :cond_a
    const-wide/16 v8, 0x0

    :goto_6
    invoke-static {v0, v5, v8, v9}, Ldo1;->o(Ldo1;Leo1;J)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_a
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LtL1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LrL1;

    check-cast v0, Ljava/util/Map;

    new-instance v4, LCM0;

    invoke-direct {v4, v2, v0, v3}, LCM0;-><init>(LtL1;Ljava/util/Map;LrL1;)V

    return-object v4

    :pswitch_b
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LCM0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v0, LPU;

    iget-object v0, v2, LCM0;->c:LP31;

    invoke-virtual {v0, v3}, LP31;->i(Ljava/lang/Object;)V

    new-instance v0, LM8;

    const/4 v4, 0x3

    invoke-direct {v0, v4, v2, v3}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :pswitch_c
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LtK0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    move-object v8, v3

    check-cast v8, LsK0;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    iget-object v0, v2, LtK0;->f:Ljava/lang/Object;

    check-cast v0, LCK0;

    iget v3, v0, LCK0;->a:I

    invoke-virtual {v0, v9}, LCK0;->l(I)I

    move-result v11

    invoke-virtual {v2, v7, v11}, LtK0;->c(II)J

    move-result-wide v12

    const/4 v10, 0x0

    iget v14, v8, LsK0;->e:I

    invoke-virtual/range {v8 .. v14}, LsK0;->F0(IIIJI)LxK0;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LCK0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LtK0;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, LCK0;->d(I)Lqc0;

    move-result-object v0

    iget v2, v0, Lqc0;->a:I

    new-instance v4, Ljava/util/ArrayList;

    iget-object v0, v0, Lqc0;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    move-object v5, v0

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    move v6, v7

    :goto_7
    if-ge v7, v5, :cond_c

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LGi0;

    iget-wide v9, v9, LGi0;->a:J

    long-to-int v9, v9

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v3, v6, v9}, LtK0;->c(II)J

    move-result-wide v11

    new-instance v13, LqE;

    invoke-direct {v13, v11, v12}, LqE;-><init>(J)V

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v10, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v2, v8

    add-int/2addr v6, v9

    add-int/lit8 v7, v7, 0x1

    goto :goto_7

    :cond_c
    return-object v4

    :pswitch_e
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lgv0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Ldv0;

    check-cast v0, LPU;

    iget-object v0, v2, Lgv0;->a:LX31;

    invoke-virtual {v0, v3}, LX31;->b(Ljava/lang/Object;)V

    iget-object v0, v2, Lgv0;->b:LOl1;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    new-instance v0, LM8;

    const/4 v4, 0x2

    invoke-direct {v0, v4, v2, v3}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :pswitch_f
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LWE1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LWE1;

    check-cast v0, LpW0;

    iget v4, v2, LWE1;->a:I

    const/4 v5, -0x1

    if-ne v4, v5, :cond_d

    move-object v4, v0

    check-cast v4, LsW0;

    iget-object v4, v4, LsW0;->a:Ljava/util/regex/Matcher;

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->start()I

    move-result v5

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->end()I

    move-result v4

    invoke-static {v5, v4}, Lfk0;->w0(II)LBx0;

    move-result-object v4

    iget v4, v4, Lzx0;->a:I

    iput v4, v2, LWE1;->a:I

    :cond_d
    check-cast v0, LsW0;

    iget-object v0, v0, LsW0;->a:Ljava/util/regex/Matcher;

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v2

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v0

    invoke-static {v2, v0}, Lfk0;->w0(II)LBx0;

    move-result-object v0

    iget v0, v0, Lzx0;->b:I

    add-int/2addr v0, v8

    iput v0, v3, LWE1;->a:I

    const-string v0, ""

    return-object v0

    :pswitch_10
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lqj0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LYN;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v2, Lqj0;->b:Landroid/os/Handler;

    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_11
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LJb0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    move-object v12, v3

    check-cast v12, Ljh2;

    move-object v14, v0

    check-cast v14, Lkotlin/jvm/functions/Function1;

    iget-object v0, v2, LJb0;->d:LPb0;

    iget-object v15, v2, LJb0;->a:LB9;

    iget-object v3, v2, LJb0;->f:Lk0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v12, Ljh2;->a:LIb0;

    instance-of v5, v4, LMb0;

    if-nez v5, :cond_e

    move-object v10, v6

    goto/16 :goto_26

    :cond_e
    check-cast v4, LMb0;

    iget-object v4, v4, LMb0;->c:Ljava/util/List;

    iget-object v5, v12, Ljh2;->b:Loc0;

    iget v9, v12, Ljh2;->c:I

    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v11

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    move-object v11, v4

    check-cast v11, Ljava/util/Collection;

    invoke-interface {v11}, Ljava/util/Collection;->size()I

    move-result v13

    move v6, v7

    :goto_8
    if-ge v6, v13, :cond_10

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v7, v8

    check-cast v7, LX7;

    iget-object v7, v7, LX7;->b:Loc0;

    invoke-static {v7, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_f

    if-nez v9, :cond_f

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    add-int/lit8 v6, v6, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x1

    goto :goto_8

    :cond_10
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_11

    goto/16 :goto_1d

    :cond_11
    new-instance v6, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v11}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_9
    if-ge v8, v7, :cond_13

    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LX7;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v9, :cond_12

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_13
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_14

    goto :goto_a

    :cond_14
    move-object v4, v6

    :goto_a
    check-cast v4, Ljava/util/List;

    sget-object v6, Loc0;->b:Loc0;

    invoke-virtual {v5, v6}, Loc0;->a(Loc0;)I

    move-result v6

    iget v7, v5, Loc0;->a:I

    if-gez v6, :cond_1d

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_b
    if-ge v10, v6, :cond_1a

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LX7;

    iget-object v11, v11, LX7;->b:Loc0;

    iget v13, v11, Loc0;->a:I

    invoke-static {v13, v7}, Lbz0;->u(II)I

    move-result v16

    if-gez v16, :cond_16

    move-object/from16 p1, v5

    if-eqz v8, :cond_15

    iget v5, v8, Loc0;->a:I

    invoke-static {v13, v5}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_18

    :cond_15
    move-object v8, v11

    goto :goto_c

    :cond_16
    move-object/from16 p1, v5

    invoke-static {v13, v7}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_19

    if-eqz v9, :cond_17

    iget v5, v9, Loc0;->a:I

    invoke-static {v13, v5}, Lbz0;->u(II)I

    move-result v5

    if-gez v5, :cond_18

    :cond_17
    move-object v9, v11

    :cond_18
    :goto_c
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v5, p1

    goto :goto_b

    :cond_19
    move-object v8, v11

    move-object v9, v8

    goto :goto_d

    :cond_1a
    move-object/from16 p1, v5

    :goto_d
    if-nez v8, :cond_1b

    move-object v8, v9

    :cond_1b
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_e
    if-ge v6, v5, :cond_3b

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, LX7;

    iget-object v9, v9, LX7;->b:Loc0;

    invoke-static {v9, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1c

    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1c
    add-int/lit8 v6, v6, 0x1

    goto :goto_e

    :cond_1d
    sget-object v6, Loc0;->c:Loc0;

    invoke-virtual {v5, v6}, Loc0;->a(Loc0;)I

    move-result v5

    if-lez v5, :cond_26

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_f
    if-ge v10, v6, :cond_23

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LX7;

    iget-object v11, v11, LX7;->b:Loc0;

    iget v13, v11, Loc0;->a:I

    invoke-static {v13, v7}, Lbz0;->u(II)I

    move-result v16

    if-gez v16, :cond_1f

    move-object/from16 p1, v5

    if-eqz v8, :cond_1e

    iget v5, v8, Loc0;->a:I

    invoke-static {v13, v5}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_21

    :cond_1e
    move-object v8, v11

    goto :goto_10

    :cond_1f
    move-object/from16 p1, v5

    invoke-static {v13, v7}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_22

    if-eqz v9, :cond_20

    iget v5, v9, Loc0;->a:I

    invoke-static {v13, v5}, Lbz0;->u(II)I

    move-result v5

    if-gez v5, :cond_21

    :cond_20
    move-object v9, v11

    :cond_21
    :goto_10
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v5, p1

    goto :goto_f

    :cond_22
    move-object v8, v11

    move-object v9, v8

    goto :goto_11

    :cond_23
    move-object/from16 p1, v5

    :goto_11
    if-nez v9, :cond_24

    goto :goto_12

    :cond_24
    move-object v8, v9

    :goto_12
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_13
    if-ge v6, v5, :cond_3b

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, LX7;

    iget-object v9, v9, LX7;->b:Loc0;

    invoke-static {v9, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_25

    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_25
    add-int/lit8 v6, v6, 0x1

    goto :goto_13

    :cond_26
    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_14
    if-ge v11, v8, :cond_2d

    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LX7;

    iget-object v13, v13, LX7;->b:Loc0;

    move-object/from16 p1, v5

    iget v5, v13, Loc0;->a:I

    move/from16 v16, v8

    iget v8, v6, Loc0;->a:I

    invoke-static {v5, v8}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_27

    goto :goto_15

    :cond_27
    iget v5, v13, Loc0;->a:I

    invoke-static {v5, v7}, Lbz0;->u(II)I

    move-result v8

    if-gez v8, :cond_29

    if-eqz v9, :cond_28

    iget v8, v9, Loc0;->a:I

    invoke-static {v5, v8}, Lbz0;->u(II)I

    move-result v5

    if-lez v5, :cond_2b

    :cond_28
    move-object v9, v13

    goto :goto_15

    :cond_29
    invoke-static {v5, v7}, Lbz0;->u(II)I

    move-result v8

    if-lez v8, :cond_2c

    if-eqz v10, :cond_2a

    iget v8, v10, Loc0;->a:I

    invoke-static {v5, v8}, Lbz0;->u(II)I

    move-result v5

    if-gez v5, :cond_2b

    :cond_2a
    move-object v10, v13

    :cond_2b
    :goto_15
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v5, p1

    move/from16 v8, v16

    goto :goto_14

    :cond_2c
    move-object v9, v13

    move-object v10, v9

    goto :goto_16

    :cond_2d
    move-object/from16 p1, v5

    :goto_16
    if-nez v10, :cond_2e

    goto :goto_17

    :cond_2e
    move-object v9, v10

    :goto_17
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_18
    if-ge v6, v5, :cond_30

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, LX7;

    iget-object v11, v11, LX7;->b:Loc0;

    invoke-static {v11, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2f

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2f
    add-int/lit8 v6, v6, 0x1

    goto :goto_18

    :cond_30
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_3b

    sget-object v5, Loc0;->c:Loc0;

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_19
    if-ge v10, v6, :cond_38

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LX7;

    iget-object v11, v11, LX7;->b:Loc0;

    if-eqz v5, :cond_31

    iget v13, v11, Loc0;->a:I

    move/from16 v16, v6

    iget v6, v5, Loc0;->a:I

    invoke-static {v13, v6}, Lbz0;->u(II)I

    move-result v6

    if-gez v6, :cond_32

    goto :goto_1a

    :cond_31
    move/from16 v16, v6

    :cond_32
    iget v6, v11, Loc0;->a:I

    invoke-static {v6, v7}, Lbz0;->u(II)I

    move-result v13

    if-gez v13, :cond_34

    if-eqz v8, :cond_33

    iget v13, v8, Loc0;->a:I

    invoke-static {v6, v13}, Lbz0;->u(II)I

    move-result v6

    if-lez v6, :cond_36

    :cond_33
    move-object v8, v11

    goto :goto_1a

    :cond_34
    invoke-static {v6, v7}, Lbz0;->u(II)I

    move-result v13

    if-lez v13, :cond_37

    if-eqz v9, :cond_35

    iget v13, v9, Loc0;->a:I

    invoke-static {v6, v13}, Lbz0;->u(II)I

    move-result v6

    if-gez v6, :cond_36

    :cond_35
    move-object v9, v11

    :cond_36
    :goto_1a
    add-int/lit8 v10, v10, 0x1

    move/from16 v6, v16

    goto :goto_19

    :cond_37
    move-object v8, v11

    move-object v9, v8

    :cond_38
    if-nez v9, :cond_39

    goto :goto_1b

    :cond_39
    move-object v8, v9

    :goto_1b
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_1c
    if-ge v6, v5, :cond_3b

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, LX7;

    iget-object v9, v9, LX7;->b:Loc0;

    invoke-static {v9, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3a

    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3a
    add-int/lit8 v6, v6, 0x1

    goto :goto_1c

    :cond_3b
    :goto_1d
    iget-object v4, v0, LPb0;->a:LHS;

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v5

    if-lez v5, :cond_43

    const/4 v5, 0x0

    invoke-interface {v10, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LX7;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v4, LHS;->c:Ljava/lang/Object;

    check-cast v6, Lf91;

    monitor-enter v6

    :try_start_1
    new-instance v7, LMi;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v7, v5}, LMi;-><init>(LX7;)V

    iget-object v8, v4, LHS;->a:Ljava/lang/Object;

    check-cast v8, LYU0;

    invoke-virtual {v8, v7}, LYU0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LLi;

    if-nez v8, :cond_3c

    iget-object v8, v4, LHS;->b:Ljava/lang/Object;

    check-cast v8, LO31;

    invoke-virtual {v8, v7}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LLi;

    goto :goto_1e

    :catchall_1
    move-exception v0

    goto/16 :goto_24

    :cond_3c
    :goto_1e
    if-eqz v8, :cond_3d

    iget-object v4, v8, LLi;->a:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v6

    goto :goto_22

    :cond_3d
    monitor-exit v6

    :try_start_2
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v6, v5, LX7;

    if-eqz v6, :cond_40

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v15, LB9;->b:Landroid/content/Context;

    instance-of v7, v5, LX7;

    if-eqz v7, :cond_3e

    move-object v7, v5

    goto :goto_1f

    :cond_3e
    const/4 v7, 0x0

    :goto_1f
    if-eqz v7, :cond_40

    iget-boolean v8, v7, LX7;->c:Z

    if-nez v8, :cond_3f

    iget-object v8, v7, LX7;->d:Landroid/graphics/Typeface;

    if-nez v8, :cond_3f

    invoke-virtual {v7, v6}, LX7;->a(Landroid/content/Context;)Landroid/graphics/Typeface;

    move-result-object v6

    iput-object v6, v7, LX7;->d:Landroid/graphics/Typeface;

    :cond_3f
    const/4 v6, 0x1

    iput-boolean v6, v7, LX7;->c:Z

    iget-object v6, v7, LX7;->d:Landroid/graphics/Typeface;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_20

    :cond_40
    const/4 v6, 0x0

    goto :goto_20

    :catch_0
    invoke-virtual {v3, v12}, Lk0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    :goto_20
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LMi;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v7, v5}, LMi;-><init>(LX7;)V

    iget-object v8, v4, LHS;->c:Ljava/lang/Object;

    check-cast v8, Lf91;

    monitor-enter v8

    if-nez v6, :cond_41

    :try_start_3
    iget-object v4, v4, LHS;->b:Ljava/lang/Object;

    check-cast v4, LO31;

    new-instance v9, LLi;

    const/4 v10, 0x0

    invoke-direct {v9, v10}, LLi;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v4, v7, v9}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_21

    :catchall_2
    move-exception v0

    goto :goto_23

    :cond_41
    iget-object v4, v4, LHS;->a:Ljava/lang/Object;

    check-cast v4, LYU0;

    new-instance v9, LLi;

    invoke-direct {v9, v6}, LLi;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v4, v7, v9}, LYU0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :goto_21
    monitor-exit v8

    move-object v4, v6

    :goto_22
    if-nez v4, :cond_42

    invoke-virtual {v3, v12}, Lk0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    :cond_42
    iget v3, v12, Ljh2;->d:I

    iget-object v6, v12, Ljh2;->b:Loc0;

    iget v7, v12, Ljh2;->c:I

    invoke-static {v3, v4, v5, v6, v7}, LpY0;->J(ILjava/lang/Object;LX7;Loc0;I)Ljava/lang/Object;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    const/4 v10, 0x0

    invoke-direct {v4, v10, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_25

    :goto_23
    monitor-exit v8

    throw v0

    :goto_24
    monitor-exit v6

    throw v0

    :cond_43
    invoke-virtual {v3, v12}, Lk0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    const/4 v10, 0x0

    invoke-direct {v4, v10, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_25
    iget-object v3, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object v10, v3

    check-cast v10, Ljava/util/List;

    iget-object v11, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    if-nez v10, :cond_44

    new-instance v0, Llh2;

    const/4 v6, 0x1

    invoke-direct {v0, v11, v6}, Llh2;-><init>(Ljava/lang/Object;Z)V

    move-object v10, v0

    goto :goto_26

    :cond_44
    const/4 v6, 0x1

    new-instance v9, LCi;

    iget-object v13, v0, LPb0;->a:LHS;

    invoke-direct/range {v9 .. v15}, LCi;-><init>(Ljava/util/List;Ljava/lang/Object;Ljh2;LHS;Lkotlin/jvm/functions/Function1;LB9;)V

    iget-object v0, v0, LPb0;->b:LuF;

    sget-object v3, LVG;->d:LVG;

    new-instance v4, LNb0;

    const/4 v10, 0x0

    invoke-direct {v4, v9, v10}, LNb0;-><init>(LCi;LyF;)V

    invoke-static {v0, v10, v3, v4, v6}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v10, Lkh2;

    invoke-direct {v10, v9}, Lkh2;-><init>(LCi;)V

    :goto_26
    if-nez v10, :cond_4a

    iget-object v0, v2, LJb0;->e:LxZ1;

    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LXo1;

    iget-object v2, v12, Ljh2;->a:LIb0;

    iget v3, v12, Ljh2;->c:I

    iget-object v4, v12, Ljh2;->b:Loc0;

    if-eqz v2, :cond_48

    instance-of v5, v2, LnO;

    if-eqz v5, :cond_45

    goto :goto_27

    :cond_45
    instance-of v5, v2, Lcg0;

    if-eqz v5, :cond_46

    check-cast v2, Lcg0;

    invoke-interface {v0, v2, v4, v3}, LXo1;->d(Lcg0;Loc0;I)Landroid/graphics/Typeface;

    move-result-object v0

    goto :goto_28

    :cond_46
    instance-of v0, v2, LbQ0;

    if-eqz v0, :cond_47

    check-cast v2, LbQ0;

    iget-object v0, v2, LbQ0;->c:LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Typeface;

    goto :goto_28

    :cond_47
    const/4 v6, 0x0

    goto :goto_29

    :cond_48
    :goto_27
    invoke-interface {v0, v4, v3}, LXo1;->b(Loc0;I)Landroid/graphics/Typeface;

    move-result-object v0

    :goto_28
    new-instance v6, Llh2;

    const/4 v2, 0x1

    invoke-direct {v6, v0, v2}, Llh2;-><init>(Ljava/lang/Object;Z)V

    :goto_29
    if-eqz v6, :cond_49

    move-object v10, v6

    goto :goto_2a

    :cond_49
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Could not load font"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4a
    :goto_2a
    return-object v10

    :pswitch_12
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Ls31;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LRx0;

    check-cast v0, Ljava/lang/Throwable;

    check-cast v2, Lt31;

    invoke-virtual {v2, v3}, Lt31;->b(LRx0;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_13
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lte0;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4b

    new-instance v0, LHi1;

    const/4 v6, 0x1

    invoke-direct {v0, v6}, LHi1;-><init>(Z)V

    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2b

    :cond_4b
    invoke-interface {v3}, Lte0;->invoke()Ljava/lang/Object;

    :goto_2b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LV31;

    check-cast v0, LJg1;

    const-string v4, "state"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LMi1;

    invoke-direct {v4, v0}, LMi1;-><init>(LJg1;)V

    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_15
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LaW1;

    iget-object v6, v1, LS;->c:Ljava/lang/Object;

    check-cast v6, LzW;

    check-cast v0, LVV;

    iget-wide v7, v0, LVV;->a:J

    iget-boolean v0, v6, LzW;->z:Z

    if-eqz v0, :cond_4c

    const/high16 v0, -0x40800000    # -1.0f

    :goto_2c
    invoke-static {v0, v7, v8}, Lsd1;->h(FJ)J

    move-result-wide v7

    goto :goto_2d

    :cond_4c
    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_2c

    :goto_2d
    iget-object v0, v6, LzW;->v:LFg1;

    sget-object v6, LvW;->a:LuW;

    sget-object v6, LFg1;->a:LFg1;

    if-ne v0, v6, :cond_4d

    and-long v3, v7, v4

    :goto_2e
    long-to-int v0, v3

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    goto :goto_2f

    :cond_4d
    shr-long v3, v7, v3

    goto :goto_2e

    :goto_2f
    iget-object v2, v2, LaW1;->a:LbW1;

    invoke-virtual {v2, v0}, LbW1;->a(F)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_16
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LeN0;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, LRq;

    check-cast v0, LKE;

    move-object v4, v0

    check-cast v4, LwJ0;

    invoke-virtual {v4}, LwJ0;->a()V

    iget-object v0, v2, LeN0;->s:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4e

    iget-object v0, v2, LeN0;->t:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4f

    :cond_4e
    const/4 v11, 0x0

    const/16 v12, 0x7e

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v12}, LIW;->o0(LKE;LRq;JJFLJW;I)V

    :cond_4f
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_17
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lty2;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LNE;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v2, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, v3}, LX31;->k(Ljava/lang/Object;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_18
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lsh1;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    move-object v6, v3

    check-cast v6, LRq;

    check-cast v0, LKE;

    move-object v4, v0

    check-cast v4, LwJ0;

    invoke-virtual {v4}, LwJ0;->a()V

    iget-object v5, v2, Lsh1;->a:Lkm1;

    const/4 v8, 0x0

    const/16 v9, 0x3c

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_19
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Lia;

    iget-object v2, v1, LS;->c:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, LRq;

    check-cast v0, LKE;

    move-object v3, v0

    check-cast v3, LwJ0;

    invoke-virtual {v3}, LwJ0;->a()V

    const/4 v7, 0x0

    const/16 v8, 0x3c

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1a
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, LB82;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    check-cast v0, LB82;

    invoke-static {v2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_50

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_50
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1b
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Lol;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, Lpl;

    check-cast v0, LqG1;

    sget-object v0, LTi2;->a:LTi2;

    iget-object v4, v2, Lol;->a:Lna2;

    if-eqz v4, :cond_51

    invoke-virtual {v4}, Lna2;->b()V

    :cond_51
    const/4 v10, 0x0

    iput-object v10, v2, Lol;->a:Lna2;

    iget-object v2, v3, Lpl;->b:LQA;

    if-eqz v2, :cond_52

    invoke-virtual {v2, v0}, LnB0;->T(Ljava/lang/Object;)Z

    :cond_52
    iput-object v10, v3, Lpl;->b:LQA;

    return-object v0

    :pswitch_1c
    iget-object v2, v1, LS;->b:Ljava/lang/Object;

    check-cast v2, Ls31;

    iget-object v3, v1, LS;->c:Ljava/lang/Object;

    check-cast v3, LEr1;

    check-cast v0, Ljava/lang/Throwable;

    check-cast v2, Lt31;

    invoke-virtual {v2, v3}, Lt31;->b(LRx0;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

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
