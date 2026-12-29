.class public final synthetic Lrl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LfC;Lqv;LfW1;Lu21;)V
    .locals 0

    .line 1
    const/4 p4, 0x2

    iput p4, p0, Lrl;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lrl;->b:Ljava/lang/Object;

    iput-object p2, p0, Lrl;->c:Ljava/lang/Object;

    iput-object p3, p0, Lrl;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lrl;->a:I

    iput-object p1, p0, Lrl;->b:Ljava/lang/Object;

    iput-object p2, p0, Lrl;->c:Ljava/lang/Object;

    iput-object p3, p0, Lrl;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lrl;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/x6;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, LYE1;

    invoke-static {v0, v1, v2}, Lcom/ironsource/x6;->M(Lcom/ironsource/x6;Landroid/app/Activity;LYE1;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, LP7;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, LjW1;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, LTf1;

    if-eqz v0, :cond_0

    invoke-virtual {v1, v0}, LjW1;->c(LP7;)I

    move-result v0

    iget v3, v1, LjW1;->t:I

    sub-int/2addr v0, v3

    invoke-virtual {v1, v0}, LjW1;->a(I)V

    :cond_0
    iget v0, v1, LjW1;->t:I

    const/4 v3, 0x0

    invoke-static {v1, v3, v0, v3}, Lsh0;->r(LjW1;Ljava/lang/Integer;ILjava/lang/Integer;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSB;

    if-eqz v1, :cond_1

    iget-object v3, v1, LSB;->b:Ljava/lang/Integer;

    :cond_1
    invoke-interface {v2, v3}, LTf1;->b(Ljava/lang/Integer;)Ljava/util/List;

    move-result-object v1

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSB;

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->N0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    iget v2, v2, LSB;->a:I

    new-instance v4, LSB;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5, v3}, LSB;-><init>(ILuh0;Ljava/lang/Integer;)V

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v2}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    :cond_3
    :goto_0
    new-instance v2, LQB;

    check-cast v0, Ljava/util/Collection;

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-direct {v2, v0}, LQB;-><init>(Ljava/util/List;)V

    return-object v2

    :pswitch_1
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, LrR;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, LxM0;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, LPK0;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjM0;

    new-instance v3, LH9;

    iget-object v4, v1, LxM0;->e:LzK0;

    iget-object v4, v4, LzK0;->f:LJL0;

    invoke-virtual {v4}, LJL0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LBx0;

    invoke-direct {v3, v4, v0}, LH9;-><init>(LBx0;LFB1;)V

    new-instance v4, LkM0;

    invoke-direct {v4, v1, v0, v2, v3}, LkM0;-><init>(LxM0;LjM0;LPK0;LH9;)V

    return-object v4

    :pswitch_2
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, LV31;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, LV31;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, Lte0;

    new-instance v3, LHk1;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIe0;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-direct {v3, v0, v1, v2}, LHk1;-><init>(LIe0;Lkotlin/jvm/functions/Function1;I)V

    return-object v3

    :pswitch_3
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LQE;

    iget-object v0, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v0, Lnk2;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, LJq;

    iget-object v9, v1, LQE;->f:Lty2;

    :goto_1
    iget-object v2, v9, Lty2;->a:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v3, v2, LX31;->c:I

    sget-object v10, LTi2;->a:LTi2;

    const/4 v11, 0x1

    if-eqz v3, :cond_6

    if-eqz v3, :cond_5

    add-int/lit8 v3, v3, -0x1

    iget-object v2, v2, LX31;->a:[Ljava/lang/Object;

    aget-object v2, v2, v3

    check-cast v2, LNE;

    iget-object v2, v2, LNE;->a:LCq;

    invoke-virtual {v2}, LCq;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiE1;

    if-nez v2, :cond_4

    move v2, v11

    goto :goto_2

    :cond_4
    const-wide/16 v5, 0x0

    const/4 v7, 0x3

    const-wide/16 v3, 0x0

    invoke-static/range {v1 .. v7}, LQE;->s0(LQE;LiE1;JJI)Z

    move-result v2

    :goto_2
    if-eqz v2, :cond_6

    iget-object v2, v9, Lty2;->a:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v3, v2, LX31;->c:I

    sub-int/2addr v3, v11

    invoke-virtual {v2, v3}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LNE;

    iget-object v2, v2, LNE;->b:Lnu;

    invoke-virtual {v2, v10}, Lnu;->resumeWith(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "MutableVector is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    iget-boolean v2, v1, LQE;->g:Z

    if-eqz v2, :cond_8

    iget-object v2, v1, LQE;->e:LTN1;

    invoke-virtual {v2}, LTN1;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiE1;

    const/4 v9, 0x0

    if-eqz v2, :cond_7

    const-wide/16 v5, 0x0

    const/4 v7, 0x3

    const-wide/16 v3, 0x0

    invoke-static/range {v1 .. v7}, LQE;->s0(LQE;LiE1;JJI)Z

    move-result v2

    if-ne v2, v11, :cond_7

    goto :goto_3

    :cond_7
    move v11, v9

    :goto_3
    if-eqz v11, :cond_8

    iput-boolean v9, v1, LQE;->g:Z

    :cond_8
    const-wide/16 v2, 0x0

    invoke-static {v1, v8, v2, v3}, LQE;->r0(LQE;LJq;J)F

    move-result v1

    iput v1, v0, Lnk2;->e:F

    return-object v10

    :pswitch_4
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LfC;

    iget-object v0, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v0, Lqv;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, LfW1;

    iget-object v3, v1, LfC;->M:LYB;

    iget-object v4, v3, LYB;->b:Lqv;

    :try_start_0
    iput-object v0, v3, LYB;->b:Lqv;

    iget-object v5, v1, LfC;->G:LfW1;

    iget-object v6, v1, LfC;->o:[I

    iget-object v7, v1, LfC;->v:Lp31;

    const/4 v0, 0x0

    iput-object v0, v1, LfC;->o:[I

    iput-object v0, v1, LfC;->v:Lp31;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iput-object v2, v1, LfC;->G:LfW1;

    iget-boolean v2, v3, LYB;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v0, 0x0

    :try_start_2
    iput-boolean v0, v3, LYB;->e:Z

    const/4 v0, 0x0

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception v0

    :try_start_3
    iput-boolean v2, v3, LYB;->e:Z

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_4
    iput-object v5, v1, LfC;->G:LfW1;

    iput-object v6, v1, LfC;->o:[I

    iput-object v7, v1, LfC;->v:Lp31;

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    iput-object v4, v3, LYB;->b:Lqv;

    throw v0

    :pswitch_5
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, LGq;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, Lk91;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, Lf3;

    invoke-static {v0, v1, v2}, LGq;->r0(LGq;Lk91;Lf3;)LiE1;

    move-result-object v4

    if-eqz v4, :cond_a

    iget-object v3, v0, LGq;->a:LQE;

    iget-wide v0, v3, LQE;->h:J

    const-wide/16 v5, 0x0

    invoke-static {v0, v1, v5, v6}, LGx0;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_9

    const-string v0, "Expected BringIntoViewRequester to not be used before parents are placed."

    invoke-static {v0}, Lvw0;->c(Ljava/lang/String;)V

    :cond_9
    iget-wide v5, v3, LQE;->h:J

    const-wide/16 v7, 0x0

    invoke-virtual/range {v3 .. v8}, LQE;->u0(LiE1;JJ)J

    move-result-wide v0

    const-wide v2, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long/2addr v0, v2

    invoke-virtual {v4, v0, v1}, LiE1;->i(J)LiE1;

    move-result-object v0

    goto :goto_4

    :cond_a
    const/4 v0, 0x0

    :goto_4
    return-object v0

    :pswitch_6
    iget-object v0, p0, Lrl;->b:Ljava/lang/Object;

    check-cast v0, Lsl;

    iget-object v1, p0, Lrl;->c:Ljava/lang/Object;

    check-cast v1, LyQ;

    iget-object v2, p0, Lrl;->d:Ljava/lang/Object;

    check-cast v2, LWE1;

    invoke-virtual {v0}, Lsl;->a()V

    iget-object v0, v1, LyQ;->d:Ljava/lang/Object;

    check-cast v0, Ldj;

    iget v1, v2, LWE1;->a:I

    :cond_b
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v2

    ushr-int/lit8 v3, v2, 0x1b

    and-int/lit8 v3, v3, 0xf

    if-ne v3, v1, :cond_c

    add-int/lit8 v3, v2, -0x1

    goto :goto_5

    :cond_c
    move v3, v2

    :goto_5
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v2

    if-eqz v2, :cond_b

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
