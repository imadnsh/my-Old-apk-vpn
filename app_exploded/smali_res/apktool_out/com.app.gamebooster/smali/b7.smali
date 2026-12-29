.class public final Lb7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lb7;->i:I

    iput-object p2, p0, Lb7;->j:Ljava/lang/Object;

    iput-object p3, p0, Lb7;->k:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .line 2
    iput p4, p0, Lb7;->i:I

    iput-object p1, p0, Lb7;->j:Ljava/lang/Object;

    iput-object p2, p0, Lb7;->k:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    move-object/from16 v0, p0

    iget v1, v0, Lb7;->i:I

    sget-object v2, LWB;->a:LZ81;

    const/4 v3, 0x6

    const/16 v4, 0xc

    sget-object v5, Le11;->a:Le11;

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    sget-object v9, LTi2;->a:LTi2;

    iget-object v10, v0, Lb7;->k:Ljava/lang/Object;

    iget-object v11, v0, Lb7;->j:Ljava/lang/Object;

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    if-ne v2, v7, :cond_1

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v7

    if-nez v7, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    move-object v14, v11

    check-cast v14, Lxb2;

    move-object/from16 v16, v10

    check-cast v16, LXa2;

    sget-object v2, LLh;->a:LV81;

    sget-object v7, LyV0;->k:LCn;

    invoke-static {v2, v7, v1, v8}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v2

    invoke-static {v1}, Lrh0;->y(LXB;)I

    move-result v7

    move-object v8, v1

    check-cast v8, LfC;

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v1, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v11

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v13, v8, LfC;->S:Z

    if-eqz v13, :cond_2

    invoke-virtual {v8, v12}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, LfC;->m0()V

    :goto_1
    sget-object v12, LTB;->f:LAb;

    invoke-static {v1, v2, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v1, v10, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->g:LAb;

    iget-boolean v10, v8, LfC;->S:Z

    if-nez v10, :cond_3

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4

    :cond_3
    invoke-static {v7, v8, v7, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object v2, LTB;->d:LAb;

    invoke-static {v1, v11, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v2, LAb2;->k:F

    sget v7, LAb2;->j:F

    invoke-static {v5, v2, v7}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v12

    invoke-interface {v14}, Lxb2;->g()Z

    move-result v10

    if-eqz v10, :cond_5

    invoke-interface {v14}, Lxb2;->h()I

    move-result v4

    rem-int/lit8 v4, v4, 0x18

    :goto_2
    move v13, v4

    goto :goto_3

    :cond_5
    invoke-interface {v14}, Lxb2;->h()I

    move-result v10

    rem-int/2addr v10, v4

    if-nez v10, :cond_6

    goto :goto_2

    :cond_6
    invoke-interface {v14}, Lxb2;->i()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v14}, Lxb2;->h()I

    move-result v10

    add-int/lit8 v4, v10, -0xc

    goto :goto_2

    :cond_7
    invoke-interface {v14}, Lxb2;->h()I

    move-result v4

    goto :goto_2

    :goto_3
    const/4 v15, 0x0

    const/16 v18, 0xc06

    move-object/from16 v17, v1

    invoke-static/range {v12 .. v18}, Lvb2;->o(Lh11;ILxb2;ILXa2;LXB;I)V

    sget v4, Lvb2;->e:F

    sget v10, LAb2;->h:F

    invoke-static {v5, v4, v10}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v4

    invoke-static {v4, v1, v3}, Lvb2;->n(Lh11;LXB;I)V

    invoke-static {v5, v2, v7}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v12

    invoke-interface {v14}, Lxb2;->f()I

    move-result v13

    const/4 v15, 0x1

    invoke-static/range {v12 .. v18}, Lvb2;->o(Lh11;ILxb2;ILXa2;LXB;I)V

    invoke-virtual {v8, v6}, LfC;->p(Z)V

    :goto_4
    return-object v9

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Ltu;

    move-object/from16 v2, p2

    check-cast v2, Lri0;

    check-cast v11, Lk91;

    iget-object v3, v11, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v4

    if-eqz v4, :cond_8

    iput-object v1, v11, Lk91;->H:Ltu;

    iput-object v2, v11, Lk91;->G:Lri0;

    invoke-static {v3}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v1

    sget-object v2, Lk91;->M:LBI1;

    sget-object v2, LqL;->D:LqL;

    check-cast v10, Lh91;

    iget-object v1, v1, LMj1;->a:LnX1;

    invoke-virtual {v1, v11, v2, v10}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iput-boolean v8, v11, Lk91;->K:Z

    goto :goto_5

    :cond_8
    iput-boolean v6, v11, Lk91;->K:Z

    :goto_5
    return-object v9

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    if-ne v2, v7, :cond_a

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_7

    :cond_a
    :goto_6
    check-cast v11, Lrh2;

    iget-object v2, v11, Lrh2;->j:LF92;

    check-cast v10, LwB;

    invoke-static {v2, v10, v1, v8}, LV82;->a(LF92;LwB;LXB;I)V

    :goto_7
    return-object v9

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v7, :cond_b

    move v3, v6

    goto :goto_8

    :cond_b
    move v3, v8

    :goto_8
    and-int/2addr v2, v6

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_11

    check-cast v11, LAJ0;

    iget-object v2, v11, LAJ0;->g:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    check-cast v10, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v1, v2}, LfC;->b0(Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, LfC;->g(Z)Z

    move-result v2

    if-eqz v3, :cond_c

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v10, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_c
    iget v3, v1, LfC;->l:I

    if-nez v3, :cond_d

    goto :goto_9

    :cond_d
    const-string v3, "No nodes can be emitted before calling deactivateToEndGroup"

    invoke-static {v3}, LgC;->a(Ljava/lang/String;)V

    :goto_9
    iget-boolean v3, v1, LfC;->S:Z

    if-nez v3, :cond_f

    if-nez v2, :cond_e

    invoke-virtual {v1}, LfC;->Q()V

    goto :goto_a

    :cond_e
    iget-object v2, v1, LfC;->G:LfW1;

    iget v3, v2, LfW1;->g:I

    iget v2, v2, LfW1;->h:I

    iget-object v4, v1, LfC;->M:LYB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v8}, LYB;->d(Z)V

    iget-object v4, v4, LYB;->b:Lqv;

    iget-object v4, v4, Lqv;->f:Ljg1;

    sget-object v5, Lnf1;->d:Lnf1;

    invoke-virtual {v4, v5}, Ljg1;->a0(LS80;)V

    iget-object v4, v1, LfC;->s:Ljava/util/ArrayList;

    invoke-static {v3, v2, v4}, Lgw2;->e(IILjava/util/List;)V

    iget-object v2, v1, LfC;->G:LfW1;

    invoke-virtual {v2}, LfW1;->t()V

    :cond_f
    :goto_a
    iget-boolean v2, v1, LfC;->y:Z

    if-eqz v2, :cond_10

    iget-object v2, v1, LfC;->G:LfW1;

    iget v2, v2, LfW1;->i:I

    iget v3, v1, LfC;->z:I

    if-ne v2, v3, :cond_10

    const/4 v2, -0x1

    iput v2, v1, LfC;->z:I

    iput-boolean v8, v1, LfC;->y:Z

    :cond_10
    invoke-virtual {v1, v8}, LfC;->p(Z)V

    goto :goto_b

    :cond_11
    invoke-virtual {v1}, LfC;->R()V

    :goto_b
    return-object v9

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    check-cast v11, LCY;

    check-cast v10, LwB;

    const/16 v2, 0x31

    invoke-static {v11, v10, v1, v2}, LLV1;->e(LCY;LwB;LXB;I)V

    return-object v9

    :pswitch_4
    move-object/from16 v17, p1

    check-cast v17, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    check-cast v11, LPL;

    and-int/lit8 v1, v1, 0x3

    if-ne v1, v7, :cond_13

    move-object/from16 v1, v17

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_c

    :cond_12
    invoke-virtual {v1}, LfC;->R()V

    goto :goto_d

    :cond_13
    :goto_c
    sget-object v12, LXK;->a:LXK;

    check-cast v11, LQL;

    invoke-virtual {v11}, LQL;->b()Ljava/lang/Long;

    move-result-object v13

    invoke-virtual {v11}, LQL;->a()I

    move-result v14

    move-object v15, v10

    check-cast v15, LbL;

    sget-object v1, LNL;->f:Ltk1;

    invoke-static {v5, v1}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v16

    const/16 v18, 0x6c00

    invoke-virtual/range {v12 .. v18}, LXK;->a(Ljava/lang/Long;ILbL;Lh11;LXB;I)V

    :goto_d
    return-object v9

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    check-cast v10, Ljava/lang/String;

    and-int/lit8 v3, v3, 0x3

    if-ne v3, v7, :cond_15

    move-object v3, v1

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_14

    goto :goto_e

    :cond_14
    invoke-virtual {v3}, LfC;->R()V

    goto :goto_f

    :cond_15
    :goto_e
    move-object v12, v11

    check-cast v12, Ljava/lang/String;

    check-cast v1, LfC;

    invoke-virtual {v1, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_16

    if-ne v6, v2, :cond_17

    :cond_16
    new-instance v6, Le3;

    invoke-direct {v6, v4, v11, v10}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v8, v6}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v13

    const/16 v32, 0x0

    const v33, 0x1fffc

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    move-object/from16 v30, v1

    invoke-static/range {v12 .. v33}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_f
    return-object v9

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    if-ne v2, v7, :cond_19

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_18

    goto :goto_10

    :cond_18
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_12

    :cond_19
    :goto_10
    sget v2, LLr;->b:F

    sget v4, LLr;->c:F

    invoke-static {v5, v2, v4}, Landroidx/compose/foundation/layout/b;->a(Lh11;FF)Lh11;

    move-result-object v2

    check-cast v11, Lrk1;

    invoke-static {v2, v11}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v2

    sget-object v4, LLh;->d:LHh;

    sget-object v5, LyV0;->l:LCn;

    check-cast v10, LHe0;

    const/16 v7, 0x36

    invoke-static {v4, v5, v1, v7}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    invoke-static {v1}, Lrh0;->y(LXB;)I

    move-result v5

    move-object v7, v1

    check-cast v7, LfC;

    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v7}, LfC;->c0()V

    iget-boolean v12, v7, LfC;->S:Z

    if-eqz v12, :cond_1a

    invoke-virtual {v7, v11}, LfC;->k(Lte0;)V

    goto :goto_11

    :cond_1a
    invoke-virtual {v7}, LfC;->m0()V

    :goto_11
    sget-object v11, LTB;->f:LAb;

    invoke-static {v1, v4, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v1, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->g:LAb;

    iget-boolean v8, v7, LfC;->S:Z

    if-nez v8, :cond_1b

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v8, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1c

    :cond_1b
    invoke-static {v5, v7, v5, v4}, LLz;->s(ILfC;ILAb;)V

    :cond_1c
    sget-object v4, LTB;->d:LAb;

    invoke-static {v1, v2, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LmK1;->a:LmK1;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v10, v2, v1, v3}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7, v6}, LfC;->p(Z)V

    :goto_12
    return-object v9

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    move-object/from16 v2, p2

    check-cast v2, LQP1;

    check-cast v10, LS8;

    check-cast v11, LRP1;

    iget-object v3, v11, LRP1;->b:Lq31;

    iget v4, v2, LQP1;->g:I

    invoke-virtual {v3, v4}, Lq31;->b(I)Z

    move-result v3

    if-nez v3, :cond_1d

    invoke-virtual {v10, v1, v2}, LS8;->i(ILQP1;)V

    iget-object v1, v10, LS8;->h:Ljr;

    invoke-interface {v1, v9}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1d
    return-object v9

    :pswitch_8
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    check-cast v11, Landroidx/compose/ui/platform/AndroidComposeView;

    check-cast v10, Lkotlin/jvm/functions/Function2;

    invoke-static {v6}, LCg2;->r0(I)I

    move-result v2

    invoke-static {v11, v10, v1, v2}, LP8;->a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-object v9

    :pswitch_9
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    and-int/lit8 v3, v3, 0x3

    if-ne v3, v7, :cond_1f

    move-object v3, v1

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_1e

    goto :goto_13

    :cond_1e
    invoke-virtual {v3}, LfC;->R()V

    goto/16 :goto_15

    :cond_1f
    :goto_13
    const v3, 0x7f130174

    invoke-static {v1, v3}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v3

    check-cast v11, Lh11;

    sget v4, Ld7;->a:F

    const/16 v7, 0xa

    invoke-static {v11, v4, v7}, Landroidx/compose/foundation/layout/b;->o(Lh11;FI)Lh11;

    move-result-object v4

    check-cast v1, LfC;

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v7, :cond_20

    if-ne v11, v2, :cond_21

    :cond_20
    new-instance v11, La7;

    invoke-direct {v11, v3, v8}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_21
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v8, v11}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    invoke-interface {v4, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    check-cast v10, LwB;

    sget-object v3, LyV0;->b:LDn;

    invoke-static {v6, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    iget-wide v4, v1, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v1, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v1}, LfC;->c0()V

    iget-boolean v11, v1, LfC;->S:Z

    if-eqz v11, :cond_22

    invoke-virtual {v1, v7}, LfC;->k(Lte0;)V

    goto :goto_14

    :cond_22
    invoke-virtual {v1}, LfC;->m0()V

    :goto_14
    sget-object v7, LTB;->f:LAb;

    invoke-static {v1, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v1, v5, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v5, v1, LfC;->S:Z

    if-nez v5, :cond_23

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_24

    :cond_23
    invoke-static {v4, v1, v4, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_24
    sget-object v3, LTB;->d:LAb;

    invoke-static {v1, v2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v10, v1, v2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v6}, LfC;->p(Z)V

    :goto_15
    return-object v9

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
