.class public final synthetic LjV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LjV0;->a:I

    iput-object p2, p0, LjV0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LSG;Ljava/net/Socket;)V
    .locals 0

    .line 2
    const/16 p1, 0x8

    iput p1, p0, LjV0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LjV0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p2, p0, LjV0;->a:I

    iput-object p1, p0, LjV0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LjV0;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LKT1;

    check-cast p1, Ljava/lang/Number;

    iget-object p1, v0, LKT1;->a:LDM1;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LCQ1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, v0, LCQ1;->f:[Ljava/lang/String;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, LCQ1;->g:[LAQ1;

    aget-object p1, v0, p1

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LiV1;

    check-cast p1, LUp1;

    iget-wide v7, p1, LUp1;->c:J

    iget-object v0, v5, LiV1;->d:Ljava/lang/Object;

    check-cast v0, Lq82;

    invoke-virtual {v0}, Lq82;->k()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    iget-object v1, v1, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lq82;->d:LeN0;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LeN0;->d()Lf92;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v6

    const/4 v9, 0x0

    sget-object v10, LZ81;->k:LqP1;

    invoke-virtual/range {v5 .. v10}, LiV1;->q(LB82;JZLqP1;)J

    goto :goto_1

    :cond_2
    :goto_0
    move v3, v4

    :goto_1
    if-eqz v3, :cond_3

    invoke-virtual {p1}, LUp1;->a()V

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LvO1;

    check-cast p1, LwI;

    invoke-static {v0, p1}, LvO1;->i(LvO1;LwI;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LlO1;

    check-cast p1, Lsd1;

    iget-object v1, v0, LlO1;->k:LFN1;

    iget-wide v2, p1, Lsd1;->a:J

    iget p1, v0, LlO1;->j:I

    invoke-virtual {v0, v1, v2, v3, p1}, LlO1;->c(LFN1;JI)J

    move-result-wide v0

    new-instance p1, Lsd1;

    invoke-direct {p1, v0, v1}, Lsd1;-><init>(J)V

    return-object p1

    :pswitch_4
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LHN1;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v2, v0, LHN1;->a:LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v5

    int-to-float v5, v5

    add-float/2addr v5, p1

    iget v6, v0, LHN1;->f:F

    add-float/2addr v5, v6

    iget-object v6, v0, LHN1;->e:LLl1;

    invoke-virtual {v6}, LLl1;->h()I

    move-result v6

    int-to-float v6, v6

    invoke-static {v5, v1, v6}, Lfk0;->q(FFF)F

    move-result v1

    cmpg-float v5, v5, v1

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    move v3, v4

    :goto_2
    invoke-virtual {v2}, LLl1;->h()I

    move-result v4

    int-to-float v4, v4

    sub-float/2addr v1, v4

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v4

    invoke-virtual {v2}, LLl1;->h()I

    move-result v5

    add-int/2addr v5, v4

    invoke-virtual {v2, v5}, LLl1;->i(I)V

    int-to-float v2, v4

    sub-float v2, v1, v2

    iput v2, v0, LHN1;->f:F

    if-nez v3, :cond_5

    move p1, v1

    :cond_5
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_5
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LrL1;

    iget-object v0, v0, LrL1;->c:LtL1;

    if-eqz v0, :cond_6

    invoke-interface {v0, p1}, LtL1;->c(Ljava/lang/Object;)Z

    move-result v3

    :cond_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_6
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LaE1;

    check-cast p1, LfZ;

    invoke-virtual {v0, p1}, LaE1;->a(LfZ;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_7
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LVD1;

    check-cast p1, Ljava/lang/Throwable;

    const-string v1, "Recomposer effect job completed"

    invoke-static {v1, p1}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v1

    iget-object v3, v0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, v0, LVD1;->e:LZA0;

    if-eqz v4, :cond_7

    iget-object v5, v0, LVD1;->v:Lg02;

    sget-object v6, LPD1;->b:LPD1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v2, v6}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-interface {v4, v1}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    iput-object v2, v0, LVD1;->s:Lnu;

    new-instance v1, LS;

    const/16 v2, 0x1c

    invoke-direct {v1, v2, v0, p1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v4, v1}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_4

    :cond_7
    iput-object v1, v0, LVD1;->f:Ljava/lang/Throwable;

    iget-object p1, v0, LVD1;->v:Lg02;

    sget-object v0, LPD1;->a:LPD1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v2, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    monitor-exit v3

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    monitor-exit v3

    throw p1

    :pswitch_8
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LLC;

    invoke-virtual {v0, p1}, LLC;->y(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_9
    const-string v0, "ReactContext.onHostResume()"

    iget-object v1, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    const-string v5, "getOrCreateReactInstanceTask()"

    check-cast p1, Lr62;

    sget-object v6, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v6, "task"

    invoke-static {p1, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_d

    check-cast p1, LTz1;

    iget-object v6, p1, LTz1;->a:Lcom/facebook/react/runtime/ReactInstance;

    iget-object v7, p1, LTz1;->b:Lsq;

    iget-boolean p1, p1, LTz1;->c:Z

    iget-object v8, v1, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    iget-object v9, v8, LbA2;->b:Ljava/lang/Object;

    check-cast v9, Lcom/facebook/react/common/LifecycleState;

    iget-object v10, v8, LbA2;->a:Ljava/lang/Object;

    check-cast v10, LOw2;

    sget-object v11, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v9, v11, :cond_8

    goto :goto_5

    :cond_8
    move v3, v4

    :goto_5
    if-eqz p1, :cond_a

    if-nez v3, :cond_a

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    iget-object v2, v8, LbA2;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v11, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v10, v0}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v7, p1}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    iput-object v11, v8, LbA2;->b:Ljava/lang/Object;

    goto :goto_6

    :cond_a
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    iget-object v2, v8, LbA2;->b:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v11, :cond_b

    invoke-virtual {v10, v0}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v7, p1}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    :cond_b
    :goto_6
    const-string p1, "Executing ReactInstanceEventListeners"

    invoke-virtual {v1, v5, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v1, Lcom/facebook/react/runtime/ReactHostImpl;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjA1;

    invoke-interface {v0, v7}, LjA1;->a(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    goto :goto_7

    :cond_c
    return-object v6

    :cond_d
    const-string p1, "Required value was null."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_a
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LPy1;

    if-nez p1, :cond_e

    invoke-virtual {v0}, LPy1;->getReactNativeHost()LUA1;

    throw v2

    :cond_e
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :pswitch_b
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lhq1;

    check-cast p1, Lrx;

    const-string v1, "$this$buildSerialDescriptor"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "type"

    sget-object v2, Lv12;->b:LVr1;

    invoke-static {p1, v1, v2}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    const-string v1, "value"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "kotlinx.serialization.Polymorphic<"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lhq1;->a:LXD0;

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x3e

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, LFQ1;->f:LFQ1;

    new-array v3, v4, [LAQ1;

    invoke-static {v0, v2, v3}, LGz0;->E(Ljava/lang/String;LQF0;[LAQ1;)LCQ1;

    move-result-object v0

    invoke-static {p1, v1, v0}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    sget-object v0, Ls00;->a:Ls00;

    iput-object v0, p1, Lrx;->b:Ljava/util/List;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_c
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LGp1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, v0, LGp1;->e:[Ljava/lang/String;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, LGp1;->h(I)LAQ1;

    move-result-object p1

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_d
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lel1;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, v0, Lel1;->b:LXk1;

    invoke-virtual {v0}, LXk1;->o()I

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v0}, LXk1;->o()I

    move-result v1

    int-to-float v1, v1

    div-float v1, p1, v1

    :cond_f
    invoke-static {v1}, Lfk0;->l0(F)I

    move-result p1

    iget-object v1, v0, LXk1;->d:LjG0;

    iget-object v1, v1, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    add-int/2addr v1, p1

    invoke-virtual {v0, v1}, LXk1;->k(I)I

    move-result p1

    iget-object v0, v0, LXk1;->s:LLl1;

    invoke-virtual {v0, p1}, LLl1;->i(I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_e
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lrk1;

    check-cast p1, Lcx0;

    const-string v1, "padding"

    iput-object v1, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v1, "paddingValues"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_f
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lvj1;

    check-cast p1, Lw01;

    const-string v1, "miniChart"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Lvj1;->f:Ljava/util/List;

    invoke-virtual {p1, v0}, Lw01;->setHealthStates(Ljava/util/List;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_10
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Ld02;

    check-cast p1, Lvi0;

    const-string v1, "$this$graphicsLayer"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    check-cast p1, LBI1;

    invoke-virtual {p1, v1}, LBI1;->o(F)V

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-virtual {p1, v0}, LBI1;->q(F)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_11
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LXc1;

    check-cast p1, Lrx;

    const-string v1, "$this$buildSerialDescriptor"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ls00;->a:Ls00;

    iput-object v0, p1, Lrx;->b:Ljava/util/List;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_12
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/ping/NetworkPingService;

    check-cast p1, LTn1;

    sget v1, Lcom/app/gamebooster/features/ping/NetworkPingService;->f:I

    const-string v1, "metricsData"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, 0x7f130122

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "getString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p1}, Lcom/app/gamebooster/features/ping/NetworkPingService;->a(Ljava/lang/String;LTn1;)Landroid/app/Notification;

    move-result-object v1

    iget-object v0, v0, Lcom/app/gamebooster/features/ping/NetworkPingService;->e:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    const/16 v2, 0x3e9

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    sget-object v0, Le81;->a:LT41;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LT41;->u(LTn1;)Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lng;->b()LQp0;

    move-result-object v0

    new-instance v1, LOp0;

    invoke-direct {v1, p1}, LOp0;-><init>(Ljava/lang/String;)V

    iget-object p1, v0, LQp0;->a:LpT1;

    invoke-virtual {p1, v1}, LpT1;->b(Ljava/lang/Object;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_13
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LuF;

    check-cast p1, Ljava/lang/Throwable;

    sget-object v1, Le81;->c:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_10
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_11

    goto :goto_8

    :cond_11
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v0, :cond_10

    :goto_8
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_14
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/net/Socket;

    check-cast p1, Ljava/lang/Throwable;

    :try_start_1
    invoke-virtual {v0}, Ljava/net/Socket;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_9

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_15
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LfI1;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    return-object p1

    :pswitch_16
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->b(Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;I)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_17
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->a(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;I)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_18
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    check-cast p1, Lcom/facebook/react/bridge/ReadableArrayBuilder;

    invoke-static {v0, p1}, Lcom/facebook/react/animated/NativeAnimatedModule;->d(Ljava/util/HashSet;Lcom/facebook/react/bridge/ReadableArrayBuilder;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_19
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lj41;

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {v0, v2}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1a
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;->a(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1

    :pswitch_1b
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, LrW0;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, LrW0;->a(I)LoW0;

    move-result-object p1

    return-object p1

    :pswitch_1c
    iget-object v0, p0, LjV0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainApplication;

    check-cast p1, LbI0;

    sget-boolean v1, Lcom/app/gamebooster/MainApplication;->e:Z

    const-string v1, "$this$startKoin"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p1, LbI0;->a:LjU;

    iget-object v2, v1, LjU;->d:Ljava/lang/Object;

    check-cast v2, LZ81;

    sget-object v5, LlN0;->b:LlN0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LlN0;->e:LlN0;

    invoke-virtual {v6, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v7

    if-gtz v7, :cond_12

    const-string v7, "[init] declare Android Context"

    invoke-virtual {v2, v5, v7}, LZ81;->z(LlN0;Ljava/lang/String;)V

    :cond_12
    new-instance v2, LdI0;

    invoke-direct {v2, v0, v4}, LdI0;-><init>(Landroid/content/Context;I)V

    new-instance v0, Lm11;

    invoke-direct {v0}, Lm11;-><init>()V

    invoke-virtual {v2, v0}, LdI0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v1, v0, v3}, LjU;->s(Ljava/util/List;Z)V

    sget-object v0, LHg;->b:Ljava/util/List;

    iget-boolean p1, p1, LbI0;->b:Z

    const-string v2, "modules"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-gtz v2, :cond_13

    invoke-static {}, LP11;->a()J

    move-result-wide v2

    invoke-virtual {v1, v0, p1}, LjU;->s(Ljava/util/List;Z)V

    invoke-static {v2, v3}, LCb2;->b(J)J

    move-result-wide v2

    iget-object p1, v1, LjU;->c:Ljava/lang/Object;

    check-cast p1, LjU;

    iget-object p1, p1, LjU;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result p1

    const-string v0, "Started "

    const-string v1, " definitions in "

    invoke-static {p1, v0, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    sget-object v0, LZX;->b:LYX;

    sget-object v0, LdY;->c:LdY;

    invoke-static {v2, v3, v0}, LZX;->k(JLdY;)J

    move-result-wide v0

    long-to-double v0, v0

    const-wide v2, 0x408f400000000000L    # 1000.0

    div-double/2addr v0, v2

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, " ms"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "msg"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_a

    :cond_13
    invoke-virtual {v1, v0, p1}, LjU;->s(Ljava/util/List;Z)V

    :goto_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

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
