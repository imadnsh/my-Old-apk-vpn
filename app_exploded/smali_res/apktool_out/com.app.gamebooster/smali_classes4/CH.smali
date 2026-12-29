.class public final LCH;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LKz;LfT1;Lrh2;LwB;I)V
    .locals 0

    const/4 p5, 0x2

    iput p5, p0, LCH;->i:I

    .line 1
    iput-object p1, p0, LCH;->j:Ljava/lang/Object;

    iput-object p2, p0, LCH;->k:Ljava/lang/Object;

    iput-object p3, p0, LCH;->l:Ljava/lang/Object;

    iput-object p4, p0, LCH;->m:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LCH;->i:I

    iput-object p1, p0, LCH;->j:Ljava/lang/Object;

    iput-object p2, p0, LCH;->k:Ljava/lang/Object;

    iput-object p3, p0, LCH;->l:Ljava/lang/Object;

    iput-object p4, p0, LCH;->m:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    iget v0, v1, LCH;->i:I

    packed-switch v0, :pswitch_data_0

    move-object/from16 v6, p1

    check-cast v6, LXB;

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    iget-object v0, v1, LCH;->j:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LKz;

    iget-object v0, v1, LCH;->k:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LfT1;

    iget-object v0, v1, LCH;->l:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lrh2;

    iget-object v0, v1, LCH;->m:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LwB;

    const/16 v0, 0xc01

    invoke-static {v0}, LCg2;->r0(I)I

    move-result v7

    invoke-static/range {v2 .. v7}, LUW0;->a(LKz;LfT1;Lrh2;LwB;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    iget-object v3, v1, LCH;->j:Ljava/lang/Object;

    check-cast v3, LPL;

    and-int/lit8 v2, v2, 0x3

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    move-object v2, v0

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    move-object v2, v3

    check-cast v2, LQL;

    invoke-virtual {v2}, LQL;->b()Ljava/lang/Long;

    move-result-object v4

    move-object v5, v3

    check-cast v5, LQL;

    iget-object v6, v5, LQL;->d:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljt;

    iget-wide v6, v6, Ljt;->e:J

    invoke-virtual {v2}, LQL;->a()I

    move-result v2

    move-object v15, v0

    check-cast v15, LfC;

    invoke-virtual {v15, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, LWB;->a:LZ81;

    if-nez v0, :cond_2

    if-ne v8, v9, :cond_3

    :cond_2
    new-instance v8, LeL;

    const/4 v0, 0x1

    invoke-direct {v8, v3, v0}, LeL;-><init>(LPL;I)V

    invoke-virtual {v15, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v15, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_4

    if-ne v10, v9, :cond_5

    :cond_4
    new-instance v10, LeL;

    const/4 v0, 0x2

    invoke-direct {v10, v3, v0}, LeL;-><init>(LPL;I)V

    invoke-virtual {v15, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    move-object v9, v10

    check-cast v9, Lkotlin/jvm/functions/Function1;

    iget-object v0, v1, LCH;->k:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Lgt;

    iget-object v11, v5, LQL;->a:LBx0;

    iget-object v0, v1, LCH;->l:Ljava/lang/Object;

    move-object v12, v0

    check-cast v12, LbL;

    iget-object v0, v5, LQL;->c:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, LjP1;

    iget-object v0, v1, LCH;->m:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, LTK;

    const/16 v16, 0x0

    move-wide v5, v6

    move v7, v2

    invoke-static/range {v4 .. v16}, LNL;->k(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    and-int/lit8 v5, v2, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eq v5, v6, :cond_6

    move v5, v7

    goto :goto_2

    :cond_6
    move v5, v3

    :goto_2
    and-int/2addr v2, v7

    move-object v13, v0

    check-cast v13, LfC;

    invoke-virtual {v13, v2, v5}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_14

    iget-object v0, v1, LCH;->j:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Lde2;

    new-instance v0, Lbc;

    iget-object v2, v1, LCH;->k:Ljava/lang/Object;

    check-cast v2, Llf2;

    const/4 v5, 0x1

    invoke-direct {v0, v2, v5}, Lbc;-><init>(Ljava/lang/Object;I)V

    sget-object v12, Lsh0;->b:Lnf2;

    invoke-virtual {v8}, Lde2;->g()Z

    move-result v2

    sget-object v5, LWB;->a:LZ81;

    if-nez v2, :cond_a

    const v2, 0x6355e4b0

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    invoke-virtual {v13, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_7

    if-ne v6, v5, :cond_9

    :cond_7
    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v6

    goto :goto_3

    :cond_8
    const/4 v6, 0x0

    :goto_3
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v9

    :try_start_0
    invoke-virtual {v8}, Lde2;->c()Ljava/lang/Object;

    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v9, v6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v13, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v10

    :cond_9
    invoke-virtual {v13, v3}, LfC;->p(Z)V

    goto :goto_4

    :catchall_0
    move-exception v0

    invoke-static {v2, v9, v6}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0

    :cond_a
    const v2, 0x6359c50d

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    invoke-virtual {v13, v3}, LfC;->p(Z)V

    invoke-virtual {v8}, Lde2;->c()Ljava/lang/Object;

    move-result-object v6

    :goto_4
    const v2, 0x522f0047

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    iget-object v15, v1, LCH;->l:Ljava/lang/Object;

    invoke-static {v6, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    const/4 v9, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    if-eqz v6, :cond_b

    move v6, v10

    goto :goto_5

    :cond_b
    move v6, v9

    :goto_5
    invoke-virtual {v13, v3}, LfC;->p(Z)V

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v13, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v11, :cond_c

    if-ne v14, v5, :cond_d

    :cond_c
    new-instance v11, LBH;

    const/4 v14, 0x0

    invoke-direct {v11, v8, v14}, LBH;-><init>(Lde2;I)V

    invoke-static {v11}, Lje0;->t(Lte0;)LrR;

    move-result-object v14

    invoke-virtual {v13, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    check-cast v14, Ld02;

    invoke-interface {v14}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    invoke-static {v11, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    move v9, v10

    :cond_e
    invoke-virtual {v13, v3}, LfC;->p(Z)V

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v13, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v2, :cond_f

    if-ne v9, v5, :cond_10

    :cond_f
    new-instance v2, LBH;

    const/4 v9, 0x1

    invoke-direct {v2, v8, v9}, LBH;-><init>(Lde2;I)V

    invoke-static {v2}, Lje0;->t(Lte0;)LrR;

    move-result-object v9

    invoke-virtual {v13, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v9, Ld02;

    invoke-interface {v9}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2, v13, v4}, Lbc;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Lf80;

    const/4 v14, 0x0

    move-object v9, v6

    invoke-static/range {v8 .. v14}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v0

    invoke-virtual {v13, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_11

    if-ne v6, v5, :cond_12

    :cond_11
    new-instance v6, LAH;

    const/4 v2, 0x0

    invoke-direct {v6, v0, v2}, LAH;-><init>(Ld02;I)V

    invoke-virtual {v13, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v6, Lkotlin/jvm/functions/Function1;

    sget-object v0, Le11;->a:Le11;

    invoke-static {v0, v6}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    iget-object v2, v1, LCH;->m:Ljava/lang/Object;

    check-cast v2, LwB;

    sget-object v5, LyV0;->b:LDn;

    invoke-static {v3, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    iget-wide v5, v13, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v13, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v9, v13, LfC;->S:Z

    if-eqz v9, :cond_13

    invoke-virtual {v13, v8}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_13
    invoke-virtual {v13}, LfC;->m0()V

    :goto_6
    sget-object v8, LTB;->f:LAb;

    invoke-static {v13, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v13, v6, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    sget-object v5, LTB;->g:LAb;

    invoke-static {v13, v3, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->h:Li3;

    invoke-static {v13, v3}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v3, LTB;->d:LAb;

    invoke-static {v13, v0, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v2, v15, v13, v4}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v13, v7}, LfC;->p(Z)V

    goto :goto_7

    :cond_14
    invoke-virtual {v13}, LfC;->R()V

    :goto_7
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
