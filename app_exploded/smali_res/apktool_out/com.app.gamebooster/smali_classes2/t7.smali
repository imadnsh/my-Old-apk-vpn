.class public final Lt7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lt7;->i:I

    iput-object p1, p0, Lt7;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/16 v0, 0x15

    iput v0, p0, Lt7;->i:I

    .line 2
    check-cast p1, LEI0;

    iput-object p1, p0, Lt7;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, Lt7;->i:I

    const/4 v1, 0x3

    const/16 v2, 0x20

    const-wide v3, 0xffffffffL

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lf11;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->b(Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LcB0;

    if-nez p1, :cond_1

    iget-object p1, v0, LcB0;->a:LnS1;

    invoke-virtual {p1}, La1;->isDone()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    const-string p1, "Failed requirement."

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    instance-of v1, p1, Ljava/util/concurrent/CancellationException;

    if-eqz v1, :cond_2

    iget-object p1, v0, LcB0;->a:LnS1;

    invoke-virtual {p1, v5}, La1;->cancel(Z)Z

    goto :goto_1

    :cond_2
    iget-object v0, v0, LcB0;->a:LnS1;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move-object p1, v1

    :goto_0
    invoke-virtual {v0, p1}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, LWx0;

    iget-object v1, p1, LWx0;->c:Ljava/lang/Object;

    monitor-enter v1

    const/4 v0, 0x5

    :try_start_0
    iput v0, p1, LWx0;->d:I

    iput-object v7, p1, LWx0;->f:Lnu;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v1

    throw p1

    :pswitch_2
    check-cast p1, Lzc1;

    iget-object v0, p1, Lzc1;->b:LaE1;

    if-eqz v0, :cond_4

    invoke-virtual {p1, v0}, Lzc1;->a(LaE1;)V

    iput-object v7, p1, Lzc1;->b:LaE1;

    :cond_4
    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LIw0;

    iget-object v1, v0, LIw0;->d:LX31;

    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v3, v1, LX31;->c:I

    :goto_2
    if-ge v6, v3, :cond_6

    aget-object v4, v2, v6

    check-cast v4, Ljr2;

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_6
    const/4 v6, -0x1

    :goto_3
    if-ltz v6, :cond_7

    invoke-virtual {v1, v6}, LX31;->l(I)Ljava/lang/Object;

    :cond_7
    iget p1, v1, LX31;->c:I

    if-nez p1, :cond_8

    iget-object p1, v0, LIw0;->b:Lma;

    invoke-virtual {p1}, Lma;->invoke()Ljava/lang/Object;

    :cond_8
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Lsl2;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LKi0;

    invoke-virtual {v0, p1}, LKi0;->g(Lsl2;)V

    iget-object v0, v0, LKi0;->i:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_9

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, LIW;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lui0;

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object v1

    invoke-virtual {v1}, LHS;->B()Ltu;

    move-result-object v1

    iget-object v0, v0, Lui0;->d:Lkotlin/jvm/functions/Function2;

    if-eqz v0, :cond_a

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object p1

    iget-object p1, p1, LHS;->b:Ljava/lang/Object;

    check-cast p1, Lri0;

    invoke-interface {v0, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, LIW;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lri0;

    iget-object v1, v0, Lri0;->l:Lkm1;

    iget-boolean v2, v0, Lri0;->n:Z

    if-eqz v2, :cond_b

    iget-boolean v2, v0, Lri0;->w:Z

    if-eqz v2, :cond_b

    if-eqz v1, :cond_b

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object v2

    invoke-virtual {v2}, LHS;->G()J

    move-result-wide v3

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v5

    invoke-interface {v5}, Ltu;->n()V

    :try_start_1
    iget-object v5, v2, LHS;->a:Ljava/lang/Object;

    check-cast v5, LQ71;

    iget-object v5, v5, LQ71;->a:Ljava/lang/Object;

    check-cast v5, LHS;

    invoke-virtual {v5}, LHS;->B()Ltu;

    move-result-object v5

    invoke-interface {v5, v1}, Ltu;->b(Lkm1;)V

    invoke-virtual {v0, p1}, Lri0;->c(LIW;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v2, v3, v4}, LHS;->V(J)V

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v2, v3, v4}, LHS;->V(J)V

    throw p1

    :cond_b
    invoke-virtual {v0, p1}, Lri0;->c(LIW;)V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    sget-object p1, LTi2;->a:LTi2;

    sget-object v0, LLh0;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v6, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_c

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Ljr;

    invoke-interface {v0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    return-object p1

    :pswitch_7
    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, LEI0;

    and-long/2addr v0, v3

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    int-to-long v0, v6

    shl-long/2addr v0, v2

    int-to-long v5, p1

    and-long v2, v5, v3

    or-long/2addr v0, v2

    new-instance p1, Lyx0;

    invoke-direct {p1, v0, v1}, Lyx0;-><init>(J)V

    return-object p1

    :pswitch_8
    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    and-long/2addr v0, v3

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    int-to-long v0, v6

    shl-long/2addr v0, v2

    int-to-long v5, p1

    and-long v2, v5, v3

    or-long/2addr v0, v2

    new-instance p1, Lyx0;

    invoke-direct {p1, v0, v1}, Lyx0;-><init>(J)V

    return-object p1

    :pswitch_9
    check-cast p1, LNV;

    invoke-virtual {p1}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_d

    sget-object p1, Lye2;->b:Lye2;

    goto :goto_6

    :cond_d
    iget-object v0, p1, LNV;->b:LNV;

    if-eqz v0, :cond_f

    iget-object v1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v1, LOw2;

    new-instance v2, Lt7;

    const/16 v3, 0x13

    invoke-direct {v2, v1, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v0}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v3, Lye2;->a:Lye2;

    if-eq v1, v3, :cond_e

    goto :goto_5

    :cond_e
    invoke-static {v0, v2}, LGz0;->e0(Lze2;Lkotlin/jvm/functions/Function1;)V

    :cond_f
    :goto_5
    iput-object v7, p1, LNV;->b:LNV;

    iput-object v7, p1, LNV;->a:LNV;

    sget-object p1, Lye2;->a:Lye2;

    :goto_6
    return-object p1

    :pswitch_a
    check-cast p1, Ljava/util/Map$Entry;

    const-string v0, "entry"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Ljava/util/Collection;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lpn2;->f(Landroid/view/View;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_b
    check-cast p1, LYP1;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lkotlin/Pair;

    iget-object v0, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {p1, v0}, LWP1;->b(LYP1;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_c
    check-cast p1, LYP1;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_10

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->L:LXP1;

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_10
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_d
    check-cast p1, Ljava/lang/Throwable;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LAK;

    iget-object v1, v0, LAK;->j:Lv42;

    if-eqz p1, :cond_11

    iget-object v0, v0, LAK;->h:LQ71;

    new-instance v2, LV70;

    invoke-direct {v2, p1}, LV70;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v2}, LQ71;->K(Lb02;)V

    :cond_11
    invoke-virtual {v1}, Lv42;->isInitialized()Z

    move-result p1

    if-eqz p1, :cond_12

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lt70;

    invoke-virtual {p1}, Lt70;->close()V

    :cond_12
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_e
    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lde2;

    iget-object v0, v0, Lde2;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    xor-int/2addr p1, v5

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_f
    check-cast p1, Ljava/lang/Throwable;

    if-eqz p1, :cond_13

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, Landroid/os/CancellationSignal;

    invoke-virtual {p1}, Landroid/os/CancellationSignal;->cancel()V

    :cond_13
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_10
    check-cast p1, Lod;

    iget v0, p1, Lod;->b:F

    const/4 v1, 0x0

    cmpg-float v2, v0, v1

    if-gez v2, :cond_14

    move v0, v1

    :cond_14
    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v3, v0, v2

    if-lez v3, :cond_15

    move v0, v2

    :cond_15
    iget v3, p1, Lod;->c:F

    const/high16 v4, -0x41000000    # -0.5f

    cmpg-float v5, v3, v4

    if-gez v5, :cond_16

    move v3, v4

    :cond_16
    const/high16 v5, 0x3f000000    # 0.5f

    cmpl-float v6, v3, v5

    if-lez v6, :cond_17

    move v3, v5

    :cond_17
    iget v6, p1, Lod;->d:F

    cmpg-float v7, v6, v4

    if-gez v7, :cond_18

    goto :goto_7

    :cond_18
    move v4, v6

    :goto_7
    cmpl-float v6, v4, v5

    if-lez v6, :cond_19

    goto :goto_8

    :cond_19
    move v5, v4

    :goto_8
    iget p1, p1, Lod;->a:F

    cmpg-float v4, p1, v1

    if-gez v4, :cond_1a

    goto :goto_9

    :cond_1a
    move v1, p1

    :goto_9
    cmpl-float p1, v1, v2

    if-lez p1, :cond_1b

    goto :goto_a

    :cond_1b
    move v2, v1

    :goto_a
    sget-object p1, LPz;->x:LId1;

    invoke-static {v0, v3, v5, v2, p1}, LyB2;->d(FFFFLNz;)J

    move-result-wide v0

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, LNz;

    invoke-static {v0, v1, p1}, Lzz;->a(JLNz;)J

    move-result-wide v0

    new-instance p1, Lzz;

    invoke-direct {p1, v0, v1}, Lzz;-><init>(J)V

    return-object p1

    :pswitch_11
    check-cast p1, Lsd1;

    iget-wide v2, p1, Lsd1;->a:J

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, LLy;

    invoke-virtual {p1}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v4, LIy;

    invoke-direct {v4, p1, v2, v3, v7}, LIy;-><init>(LLy;JLyF;)V

    invoke-static {v0, v7, v7, v4, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_12
    check-cast p1, LKE;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Le3;

    invoke-virtual {v0, p1}, Le3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_13
    check-cast p1, LiE1;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lwq;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v2

    new-instance v3, Lvq;

    invoke-direct {v3, v0, p1, v7}, Lvq;-><init>(Lwq;LiE1;LyF;)V

    invoke-static {v2, v7, v7, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1c
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_14
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, Lzs1;

    check-cast p1, Lws1;

    invoke-virtual {p1, v7}, Lws1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_15
    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_16
    check-cast p1, LcR;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/LayoutNode;->c0(LcR;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_17
    check-cast p1, LPU;

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, LSU;

    new-instance v0, LL8;

    invoke-direct {v0, p1, v6}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_18
    check-cast p1, LQP1;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/Resources;

    invoke-static {p1, v0}, LQF0;->g(LQP1;Landroid/content/res/Resources;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_19
    check-cast p1, LQP1;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, Lwx0;

    iget p1, p1, LQP1;->g:I

    invoke-virtual {v0, p1}, Lwx0;->a(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1a
    move-object v0, p1

    check-cast v0, LVT0;

    iget-object p1, p0, Lt7;->j:Ljava/lang/Object;

    check-cast p1, Ll8;

    iget-object p1, p1, Ll8;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getInsetsListener()LWw0;

    move-result-object v1

    iget-object v1, v1, LWw0;->e:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    if-lez v1, :cond_20

    sget-object v1, Lcu2;->a:Lp31;

    iput-boolean v5, v0, LVT0;->a:Z

    iget-object v1, v0, LVT0;->d:LYT0;

    invoke-virtual {v1}, LYT0;->z0()LYI0;

    move-result-object v5

    iget-wide v7, v0, LVT0;->b:J

    const-wide v9, 0x7fffffff7fffffffL

    invoke-static {v7, v8, v9, v10}, Lyx0;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_1d

    const-wide/16 v7, 0x0

    invoke-interface {v5, v7, v8}, LYI0;->O(J)J

    move-result-wide v7

    invoke-static {v7, v8}, LFB1;->A0(J)J

    move-result-wide v7

    iput-wide v7, v0, LVT0;->b:J

    invoke-interface {v5}, LYI0;->o()J

    move-result-wide v7

    iput-wide v7, v0, LVT0;->c:J

    :cond_1d
    invoke-virtual {v1}, LYT0;->B0()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    invoke-virtual {v1}, LyJ0;->b()V

    invoke-interface {v5}, LYI0;->o()J

    move-result-wide v7

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getInsetsListener()LWw0;

    move-result-object v1

    iget-object v9, v1, LWw0;->d:LO31;

    shr-long v1, v7, v2

    long-to-int v1, v1

    and-long v2, v7, v3

    long-to-int v5, v2

    sget-object v7, Lcu2;->b:[Lau2;

    array-length v8, v7

    move v10, v6

    :goto_b
    if-ge v10, v8, :cond_1f

    aget-object v2, v7, v10

    invoke-virtual {v9, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v11, v3

    check-cast v11, Lnu2;

    move-object v12, v2

    check-cast v12, Lbu2;

    move v4, v1

    iget-object v1, v12, Lbu2;->c:LDw0;

    iget-wide v2, v11, Lnu2;->h:J

    invoke-static/range {v0 .. v5}, Lcu2;->a(LVT0;LDw0;JII)V

    iget-object v1, v11, Lnu2;->b:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1e

    iget-object v1, v11, Lnu2;->f:LDw0;

    iget-wide v2, v11, Lnu2;->j:J

    invoke-static/range {v0 .. v5}, Lcu2;->a(LVT0;LDw0;JII)V

    iget-object v1, v11, Lnu2;->g:LDw0;

    iget-wide v2, v11, Lnu2;->k:J

    invoke-static/range {v0 .. v5}, Lcu2;->a(LVT0;LDw0;JII)V

    :cond_1e
    iget-object v1, v12, Lbu2;->d:LDw0;

    iget-wide v2, v11, Lnu2;->i:J

    invoke-static/range {v0 .. v5}, Lcu2;->a(LVT0;LDw0;JII)V

    add-int/lit8 v10, v10, 0x1

    move v1, v4

    goto :goto_b

    :cond_1f
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getInsetsListener()LWw0;

    move-result-object v1

    iget-object v1, v1, LWw0;->f:LE31;

    invoke-virtual {v1}, LE31;->i()Z

    move-result v2

    if-eqz v2, :cond_20

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getInsetsListener()LWw0;

    move-result-object p1

    iget-object p1, p1, LWw0;->g:LlX1;

    iget-object v2, v1, LE31;->a:[Ljava/lang/Object;

    iget v1, v1, LE31;->b:I

    :goto_c
    if-ge v6, v1, :cond_20

    aget-object v3, v2, v6

    check-cast v3, LV31;

    invoke-virtual {p1, v6}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LDw0;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Rect;

    invoke-virtual {v4}, LDw0;->b()Lal0;

    move-result-object v5

    iget v7, v3, Landroid/graphics/Rect;->left:I

    int-to-float v7, v7

    invoke-virtual {v0, v5, v7}, LVT0;->a(Lal0;F)V

    invoke-virtual {v4}, LDw0;->d()Lal0;

    move-result-object v5

    iget v7, v3, Landroid/graphics/Rect;->top:I

    int-to-float v7, v7

    invoke-virtual {v0, v5, v7}, LVT0;->a(Lal0;F)V

    invoke-virtual {v4}, LDw0;->c()Lal0;

    move-result-object v5

    iget v7, v3, Landroid/graphics/Rect;->right:I

    int-to-float v7, v7

    invoke-virtual {v0, v5, v7}, LVT0;->a(Lal0;F)V

    invoke-virtual {v4}, LDw0;->a()Lal0;

    move-result-object v4

    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    int-to-float v3, v3

    invoke-virtual {v0, v4, v3}, LVT0;->a(Lal0;F)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_c

    :cond_20
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1b
    check-cast p1, Ljb0;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LHa0;

    iget v0, v0, LHa0;->a:I

    invoke-virtual {p1, v0}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1c
    check-cast p1, Lu7;

    iget-object v0, p0, Lt7;->j:Ljava/lang/Object;

    check-cast v0, LvJ0;

    invoke-interface {p1}, Lu7;->M()I

    move-result v1

    const v2, 0x7fffffff

    if-ne v1, v2, :cond_21

    goto/16 :goto_10

    :cond_21
    invoke-interface {p1}, Lu7;->a()LvJ0;

    move-result-object v1

    iget-boolean v1, v1, LvJ0;->b:Z

    if-eqz v1, :cond_22

    invoke-interface {p1}, Lu7;->w()V

    :cond_22
    invoke-interface {p1}, Lu7;->a()LvJ0;

    move-result-object v1

    iget-object v1, v1, LvJ0;->g:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_23

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXk0;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-interface {p1}, Lu7;->J()LCw0;

    move-result-object v4

    invoke-static {v0, v3, v2, v4}, LvJ0;->a(LvJ0;LXk0;ILk91;)V

    goto :goto_d

    :cond_23
    invoke-interface {p1}, Lu7;->J()LCw0;

    move-result-object p1

    iget-object p1, p1, Lk91;->q:Lk91;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_e
    iget-object v1, v0, LvJ0;->a:Leo1;

    invoke-interface {v1}, Lu7;->J()LCw0;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_25

    invoke-virtual {v0, p1}, LvJ0;->b(Lk91;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_24

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXk0;

    invoke-virtual {v0, p1, v2}, LvJ0;->c(Lk91;LXk0;)I

    move-result v3

    invoke-static {v0, v2, v3, p1}, LvJ0;->a(LvJ0;LXk0;ILk91;)V

    goto :goto_f

    :cond_24
    iget-object p1, p1, Lk91;->q:Lk91;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_e

    :cond_25
    :goto_10
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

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
