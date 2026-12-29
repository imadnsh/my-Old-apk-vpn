.class public final synthetic LFL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lh11;LN30;LJg1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LFL0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFL0;->c:Ljava/lang/Object;

    iput-object p2, p0, LFL0;->b:Ljava/lang/Object;

    iput-object p3, p0, LFL0;->d:Ljava/lang/Object;

    iput-object p4, p0, LFL0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LFL0;->a:I

    iput-object p1, p0, LFL0;->b:Ljava/lang/Object;

    iput-object p2, p0, LFL0;->c:Ljava/lang/Object;

    iput-object p3, p0, LFL0;->d:Ljava/lang/Object;

    iput-object p4, p0, LFL0;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;LoF;LHe0;Lte0;)V
    .locals 1

    .line 3
    const/4 v0, 0x1

    iput v0, p0, LFL0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFL0;->b:Ljava/lang/Object;

    iput-object p2, p0, LFL0;->c:Ljava/lang/Object;

    iput-object p3, p0, LFL0;->d:Ljava/lang/Object;

    iput-object p4, p0, LFL0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v0, p0

    iget v1, v0, LFL0;->a:I

    const/16 v2, 0x9

    sget-object v3, Le11;->a:Le11;

    const/4 v4, 0x0

    sget-object v5, LWB;->a:LZ81;

    sget-object v6, LTi2;->a:LTi2;

    iget-object v9, v0, LFL0;->e:Ljava/lang/Object;

    iget-object v10, v0, LFL0;->d:Ljava/lang/Object;

    iget-object v11, v0, LFL0;->c:Ljava/lang/Object;

    iget-object v12, v0, LFL0;->b:Ljava/lang/Object;

    packed-switch v1, :pswitch_data_0

    check-cast v12, LAX1;

    check-cast v11, LeN0;

    check-cast v10, LB82;

    move-object v15, v9

    check-cast v15, Lvd1;

    move-object/from16 v1, p1

    check-cast v1, Lh11;

    move-object/from16 v2, p2

    check-cast v2, LXB;

    move-object/from16 v6, p3

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v2, LfC;

    const v6, -0x5097aed    # -6.4000205E35f

    invoke-virtual {v2, v6}, LfC;->Y(I)V

    sget-object v6, LTC;->w:LD02;

    invoke-virtual {v2, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {v2, v6}, LfC;->g(Z)Z

    move-result v9

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v9, :cond_0

    if-ne v13, v5, :cond_1

    :cond_0
    new-instance v13, LdI;

    invoke-direct {v13, v6}, LdI;-><init>(Z)V

    invoke-virtual {v2, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    move-object v14, v13

    check-cast v14, LdI;

    iget-wide v7, v12, LAX1;->a:J

    const-wide/16 v16, 0x10

    cmp-long v6, v7, v16

    if-nez v6, :cond_2

    const/4 v7, 0x0

    goto :goto_0

    :cond_2
    const/4 v7, 0x1

    :goto_0
    sget-object v6, LTC;->t:LD02;

    invoke-virtual {v2, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljt2;

    check-cast v6, LQM0;

    iget-object v6, v6, LQM0;->a:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-virtual {v11}, LeN0;->b()Z

    move-result v6

    if-eqz v6, :cond_7

    iget-wide v8, v10, LB82;->b:J

    invoke-static {v8, v9}, Lv92;->c(J)Z

    move-result v6

    if-eqz v6, :cond_7

    if-eqz v7, :cond_7

    const v3, -0x2a2b68da

    invoke-virtual {v2, v3}, LfC;->Y(I)V

    iget-object v3, v10, LB82;->a:Lwd;

    iget-wide v6, v10, LB82;->b:J

    new-instance v8, Lv92;

    invoke-direct {v8, v6, v7}, Lv92;-><init>(J)V

    invoke-virtual {v2, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_3

    if-ne v7, v5, :cond_4

    :cond_3
    new-instance v7, LG72;

    invoke-direct {v7, v14, v4}, LG72;-><init>(LdI;LyF;)V

    invoke-virtual {v2, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v7, Lkotlin/jvm/functions/Function2;

    invoke-static {v3, v8, v7, v2}, LGz0;->i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    invoke-virtual {v2, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v2, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v2, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v2, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v2, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_5

    if-ne v4, v5, :cond_6

    :cond_5
    new-instance v13, LK9;

    move-object/from16 v16, v10

    move-object/from16 v17, v11

    move-object/from16 v18, v12

    invoke-direct/range {v13 .. v18}, LK9;-><init>(LdI;Lvd1;LB82;LeN0;LAX1;)V

    invoke-virtual {v2, v13}, LfC;->j0(Ljava/lang/Object;)V

    move-object v4, v13

    :cond_6
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v4}, Luh0;->t(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, LfC;->p(Z)V

    goto :goto_1

    :cond_7
    const/4 v1, 0x0

    const v4, -0x2a0caad9

    invoke-virtual {v2, v4}, LfC;->Y(I)V

    invoke-virtual {v2, v1}, LfC;->p(Z)V

    :goto_1
    invoke-virtual {v2, v1}, LfC;->p(Z)V

    return-object v3

    :pswitch_0
    move-object v7, v11

    check-cast v7, Lh11;

    move-object v8, v12

    check-cast v8, LN30;

    check-cast v10, LJg1;

    check-cast v9, Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p1

    check-cast v1, LQc;

    move-object/from16 v11, p2

    check-cast v11, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$AnimatedVisibility"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    sget-object v2, LyV0;->p:LBn;

    sget-object v3, LLh;->c:LW81;

    const/16 v4, 0x30

    invoke-static {v3, v2, v11, v4}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v2

    move-object v3, v11

    check-cast v3, LfC;

    iget-wide v4, v3, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v11, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v14, v3, LfC;->S:Z

    if-eqz v14, :cond_8

    invoke-virtual {v3, v12}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_8
    invoke-virtual {v3}, LfC;->m0()V

    :goto_2
    sget-object v12, LTB;->f:LAb;

    invoke-static {v11, v2, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v11, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v4, LTB;->g:LAb;

    invoke-static {v11, v2, v4}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v11, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v11, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v12, 0x0

    move-object/from16 v28, v10

    move-object v10, v9

    move-object/from16 v9, v28

    invoke-static/range {v7 .. v12}, Lr40;->d(Lh11;LN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 v13, 0x1

    invoke-virtual {v3, v13}, LfC;->p(Z)V

    return-object v6

    :pswitch_1
    const/4 v13, 0x1

    check-cast v12, Lkotlin/jvm/functions/Function2;

    check-cast v11, LoF;

    move-object/from16 v24, v10

    check-cast v24, LHe0;

    move-object/from16 v25, v9

    check-cast v25, Lte0;

    move-object/from16 v1, p1

    check-cast v1, LnF;

    move-object/from16 v3, p2

    check-cast v3, LXB;

    move-object/from16 v4, p3

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    and-int/lit8 v5, v4, 0x6

    if-nez v5, :cond_a

    move-object v5, v3

    check-cast v5, LfC;

    invoke-virtual {v5, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    const/4 v5, 0x4

    goto :goto_3

    :cond_9
    const/4 v5, 0x2

    :goto_3
    or-int/2addr v4, v5

    :cond_a
    and-int/lit8 v5, v4, 0x13

    const/16 v7, 0x12

    if-eq v5, v7, :cond_b

    move v7, v13

    goto :goto_4

    :cond_b
    const/4 v7, 0x0

    :goto_4
    and-int/lit8 v5, v4, 0x1

    check-cast v3, LfC;

    invoke-virtual {v3, v5, v7}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_d

    const/16 v19, 0x0

    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v12, v3, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v21, v5

    check-cast v21, Ljava/lang/String;

    invoke-static/range {v21 .. v21}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_c

    const-string v5, "Label must not be blank"

    invoke-static {v5}, Lvw0;->c(Ljava/lang/String;)V

    :cond_c
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v20, LH02;->b:LwB;

    sget-object v22, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    shl-int/lit8 v2, v4, 0x9

    and-int/lit16 v2, v2, 0x1c00

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v27

    move-object/from16 v23, v1

    move-object/from16 v26, v3

    invoke-virtual/range {v20 .. v27}, LwB;->k(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LfC;Ljava/lang/Integer;)Ljava/lang/Object;

    goto :goto_5

    :cond_d
    move-object/from16 v26, v3

    invoke-virtual/range {v26 .. v26}, LfC;->R()V

    :goto_5
    return-object v6

    :pswitch_2
    move-object v8, v12

    check-cast v8, LSL0;

    move-object v1, v11

    check-cast v1, Lh11;

    move-object v3, v10

    check-cast v3, LGL0;

    check-cast v9, LV31;

    move-object/from16 v7, p1

    check-cast v7, LqL1;

    move-object/from16 v10, p2

    check-cast v10, LXB;

    move-object/from16 v11, p3

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v13, v10

    check-cast v13, LfC;

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    const/16 v14, 0x8

    if-ne v10, v5, :cond_e

    new-instance v10, LDL0;

    new-instance v11, Lab;

    invoke-direct {v11, v9, v14}, Lab;-><init>(LV31;I)V

    invoke-direct {v10, v7, v11}, LDL0;-><init>(LqL1;Lab;)V

    invoke-virtual {v13, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    move-object v9, v10

    check-cast v9, LDL0;

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v5, :cond_f

    new-instance v7, LY12;

    new-instance v10, Lgz2;

    invoke-direct {v10, v9}, Lgz2;-><init>(LDL0;)V

    invoke-direct {v7, v10}, LY12;-><init>(Lb22;)V

    invoke-virtual {v13, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    move-object v10, v7

    check-cast v10, LY12;

    if-eqz v8, :cond_17

    const v7, 0x67eb8deb

    invoke-virtual {v13, v7}, LfC;->Y(I)V

    const v7, 0x34e696b7

    invoke-virtual {v13, v7}, LfC;->Y(I)V

    sget-object v7, Ltr1;->a:Lsr1;

    if-eqz v7, :cond_10

    const v4, 0x503387d0

    invoke-virtual {v13, v4}, LfC;->Y(I)V

    const/4 v4, 0x0

    invoke-virtual {v13, v4}, LfC;->p(Z)V

    :goto_6
    move-object v11, v7

    goto :goto_7

    :cond_10
    const v7, 0x50344781

    invoke-virtual {v13, v7}, LfC;->Y(I)V

    sget-object v7, LP8;->f:LD02;

    invoke-virtual {v13, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/View;

    invoke-virtual {v13, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_11

    if-ne v12, v5, :cond_14

    :cond_11
    const v11, 0x7f0a011f

    invoke-virtual {v7, v11}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v12

    instance-of v15, v12, Lrr1;

    if-eqz v15, :cond_12

    move-object v4, v12

    check-cast v4, Lrr1;

    :cond_12
    if-nez v4, :cond_13

    new-instance v4, LAa;

    invoke-direct {v4, v7}, LAa;-><init>(Landroid/view/View;)V

    invoke-virtual {v7, v11, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_13
    move-object v12, v4

    invoke-virtual {v13, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    move-object v7, v12

    check-cast v7, Lrr1;

    const/4 v4, 0x0

    invoke-virtual {v13, v4}, LfC;->p(Z)V

    goto :goto_6

    :goto_7
    invoke-virtual {v13, v4}, LfC;->p(Z)V

    filled-new-array {v8, v9, v10, v11}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v13, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v13, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v7, v12

    invoke-virtual {v13, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v7, v12

    invoke-virtual {v13, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v7, v12

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v7, :cond_15

    if-ne v12, v5, :cond_16

    :cond_15
    new-instance v7, LiG;

    const/4 v12, 0x3

    invoke-direct/range {v7 .. v12}, LiG;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v13, v7}, LfC;->j0(Ljava/lang/Object;)V

    move-object v12, v7

    :cond_16
    check-cast v12, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, v12, v13}, LGz0;->f([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    const/4 v4, 0x0

    :goto_8
    invoke-virtual {v13, v4}, LfC;->p(Z)V

    goto :goto_9

    :cond_17
    const/4 v4, 0x0

    const v7, 0x678cf6cd

    invoke-virtual {v13, v7}, LfC;->Y(I)V

    goto :goto_8

    :goto_9
    sget v4, LTL0;->a:I

    if-eqz v8, :cond_19

    new-instance v4, LAe2;

    invoke-direct {v4, v8}, LAe2;-><init>(LSL0;)V

    invoke-interface {v1, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    if-nez v4, :cond_18

    goto :goto_a

    :cond_18
    move-object v1, v4

    :cond_19
    :goto_a
    invoke-virtual {v13, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v13, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v4, v7

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_1a

    if-ne v7, v5, :cond_1b

    :cond_1a
    new-instance v7, Lhq;

    invoke-direct {v7, v2, v9, v3}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v7, Lkotlin/jvm/functions/Function2;

    invoke-static {v10, v1, v7, v13, v14}, Lbv2;->f(LY12;Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
