.class public abstract Lfc;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J

.field public static final synthetic b:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const/high16 v0, -0x80000000

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long v2, v0, v2

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    sput-wide v0, Lfc;->a:J

    return-void
.end method

.method public static final a(Lde2;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    move-object/from16 v3, p2

    move-object/from16 v8, p3

    move/from16 v9, p6

    sget-object v0, LyV0;->b:LDn;

    move-object/from16 v10, p5

    check-cast v10, LfC;

    const v2, 0x1e804e2f

    invoke-virtual {v10, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v9, 0x6

    const/4 v4, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v9

    goto :goto_1

    :cond_1
    move v2, v9

    :goto_1
    and-int/lit8 v5, v9, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v10, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v2, v5

    :cond_3
    and-int/lit16 v5, v9, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v10, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v2, v5

    :cond_5
    and-int/lit16 v5, v9, 0xc00

    if-nez v5, :cond_7

    invoke-virtual {v10, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/16 v0, 0x800

    goto :goto_4

    :cond_6
    const/16 v0, 0x400

    :goto_4
    or-int/2addr v2, v0

    :cond_7
    and-int/lit16 v0, v9, 0x6000

    if-nez v0, :cond_9

    invoke-virtual {v10, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    const/16 v0, 0x4000

    goto :goto_5

    :cond_8
    const/16 v0, 0x2000

    :goto_5
    or-int/2addr v2, v0

    :cond_9
    const/high16 v0, 0x30000

    and-int/2addr v0, v9

    move-object/from16 v5, p4

    if-nez v0, :cond_b

    invoke-virtual {v10, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/high16 v0, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v0, 0x10000

    :goto_6
    or-int/2addr v2, v0

    :cond_b
    const v0, 0x12493

    and-int/2addr v0, v2

    const v6, 0x12492

    const/4 v11, 0x1

    const/4 v12, 0x0

    if-eq v0, v6, :cond_c

    move v0, v11

    goto :goto_7

    :cond_c
    move v0, v12

    :goto_7
    and-int/lit8 v6, v2, 0x1

    invoke-virtual {v10, v6, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_30

    sget-object v0, LTC;->n:LD02;

    invoke-virtual {v10, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LbJ0;

    and-int/lit8 v0, v2, 0xe

    if-ne v0, v4, :cond_d

    move v2, v11

    goto :goto_8

    :cond_d
    move v2, v12

    :goto_8
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v13, LWB;->a:LZ81;

    if-nez v2, :cond_e

    if-ne v6, v13, :cond_f

    :cond_e
    new-instance v6, Lqc;

    invoke-direct {v6, v1}, Lqc;-><init>(Lde2;)V

    invoke-virtual {v10, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v6, Lqc;

    if-ne v0, v4, :cond_10

    move v2, v11

    goto :goto_9

    :cond_10
    move v2, v12

    :goto_9
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v2, :cond_11

    if-ne v14, v13, :cond_12

    :cond_11
    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    new-instance v14, LlX1;

    invoke-direct {v14}, LlX1;-><init>()V

    invoke-static {v2}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    invoke-virtual {v14, v2}, LlX1;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v10, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v14, LlX1;

    if-ne v0, v4, :cond_13

    move v0, v11

    goto :goto_a

    :cond_13
    move v0, v12

    :goto_a
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_14

    if-ne v2, v13, :cond_15

    :cond_14
    sget-object v0, LXL1;->a:[J

    new-instance v2, LO31;

    invoke-direct {v2}, LO31;-><init>()V

    invoke-virtual {v10, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_15
    move-object v15, v2

    check-cast v15, LO31;

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    iget-object v2, v1, Lde2;->d:LOl1;

    invoke-virtual {v14, v0}, LlX1;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    invoke-virtual {v14}, LlX1;->clear()V

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v0}, LlX1;->add(Ljava/lang/Object;)Z

    :cond_16
    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    invoke-virtual {v14}, LlX1;->size()I

    move-result v0

    if-ne v0, v11, :cond_17

    invoke-virtual {v14, v12}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    :cond_17
    invoke-virtual {v14}, LlX1;->clear()V

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v0}, LlX1;->add(Ljava/lang/Object;)Z

    :cond_18
    iget v0, v15, LO31;->e:I

    if-ne v0, v11, :cond_19

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v15, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    :cond_19
    invoke-virtual {v15}, LO31;->a()V

    :cond_1a
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1b
    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v0}, LlX1;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    invoke-virtual {v14}, LlX1;->listIterator()Ljava/util/ListIterator;

    move-result-object v0

    move v4, v12

    :goto_b
    move-object/from16 v16, v0

    check-cast v16, Lik0;

    invoke-virtual/range {v16 .. v16}, Lik0;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_1d

    invoke-virtual/range {v16 .. v16}, Lik0;->next()Ljava/lang/Object;

    move-result-object v12

    invoke-interface {v8, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v8, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v12, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1c

    :goto_c
    const/4 v0, -0x1

    goto :goto_d

    :cond_1c
    add-int/lit8 v4, v4, 0x1

    const/4 v11, 0x1

    const/4 v12, 0x0

    goto :goto_b

    :cond_1d
    const/4 v4, -0x1

    goto :goto_c

    :goto_d
    if-ne v4, v0, :cond_1e

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v0}, LlX1;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_1e
    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v14, v4, v0}, LlX1;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_1f
    :goto_e
    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v15, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v15, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    goto :goto_f

    :cond_20
    const v0, 0x72cb6333

    invoke-virtual {v10, v0}, LfC;->Y(I)V

    const/4 v0, 0x0

    invoke-virtual {v10, v0}, LfC;->p(Z)V

    move-object v0, v3

    move-object v5, v14

    move-object v14, v6

    goto :goto_11

    :cond_21
    :goto_f
    const v0, 0x75350ad1

    invoke-virtual {v10, v0}, LfC;->Y(I)V

    invoke-virtual {v15}, LO31;->a()V

    invoke-virtual {v14}, LlX1;->size()I

    move-result v11

    const/4 v12, 0x0

    :goto_10
    if-ge v12, v11, :cond_22

    invoke-virtual {v14, v12}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v2

    new-instance v0, Ldc;

    move-object v4, v6

    move-object v6, v5

    move-object v5, v14

    invoke-direct/range {v0 .. v6}, Ldc;-><init>(Lde2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lqc;LlX1;LwB;)V

    move-object v1, v0

    move-object v0, v3

    move-object v14, v4

    const v3, -0x16ceaa7

    invoke-static {v3, v1, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    invoke-virtual {v15, v2, v1}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v1, p0

    move-object v3, v0

    move-object v6, v14

    move-object v14, v5

    move-object/from16 v5, p4

    goto :goto_10

    :cond_22
    move-object v0, v3

    move-object v5, v14

    const/4 v1, 0x0

    move-object v14, v6

    invoke-virtual {v10, v1}, LfC;->p(Z)V

    :goto_11
    invoke-virtual/range {p0 .. p0}, Lde2;->f()LXd2;

    move-result-object v1

    invoke-virtual {v10, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v2

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_23

    if-ne v2, v13, :cond_24

    :cond_23
    invoke-interface {v0, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LfF;

    invoke-virtual {v10, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    check-cast v2, LfF;

    iget-object v1, v14, Lqc;->a:Lde2;

    invoke-virtual {v10, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_25

    if-ne v4, v13, :cond_26

    :cond_25
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v4

    invoke-virtual {v10, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_26
    check-cast v4, LV31;

    iget-object v2, v2, LfF;->d:LBV1;

    invoke-static {v2, v10}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v11

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v2

    iget-object v1, v1, Lde2;->d:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_27

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v4, v1}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_12

    :cond_27
    invoke-interface {v11}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_28

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v4, v1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_28
    :goto_12
    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    sget-object v12, Le11;->a:Le11;

    if-eqz v1, :cond_2b

    const v1, 0x50a652f9

    invoke-virtual {v10, v1}, LfC;->Y(I)V

    iget-object v1, v14, Lqc;->a:Lde2;

    sget-object v2, Lsh0;->i:Lnf2;

    move-object v3, v5

    const/4 v5, 0x0

    const/4 v6, 0x2

    move-object v4, v3

    const/4 v3, 0x0

    move-object/from16 v18, v10

    move-object v10, v4

    move-object/from16 v4, v18

    invoke-static/range {v1 .. v6}, Lfe2;->b(Lde2;Lnf2;Ljava/lang/String;LXB;II)LVd2;

    move-result-object v1

    invoke-virtual {v4, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_29

    if-ne v3, v13, :cond_2a

    :cond_29
    invoke-interface {v11}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LBV1;

    invoke-static {v12}, LR81;->t(Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2a
    move-object v12, v3

    check-cast v12, Lh11;

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    goto :goto_13

    :cond_2b
    move-object v4, v10

    const/4 v2, 0x0

    move-object v10, v5

    const v1, 0x50aa6233

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    const/4 v1, 0x0

    :goto_13
    new-instance v2, Lmc;

    invoke-direct {v2, v1, v11, v14}, Lmc;-><init>(LVd2;LV31;Lqc;)V

    invoke-interface {v12, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    invoke-interface {v7, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v13, :cond_2c

    new-instance v2, Lhc;

    invoke-direct {v2, v14}, Lhc;-><init>(Lqc;)V

    invoke-virtual {v4, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2c
    check-cast v2, Lhc;

    iget-wide v5, v4, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v4, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v11, v4, LfC;->S:Z

    if-eqz v11, :cond_2d

    invoke-virtual {v4, v6}, LfC;->k(Lte0;)V

    goto :goto_14

    :cond_2d
    invoke-virtual {v4}, LfC;->m0()V

    :goto_14
    sget-object v6, LTB;->f:LAb;

    invoke-static {v4, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v4, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LTB;->g:LAb;

    invoke-static {v4, v2, v3}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v4, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v4, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x334534ba    # -9.7933872E7f

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    invoke-virtual {v10}, LlX1;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_15
    if-ge v2, v1, :cond_2f

    invoke-virtual {v10, v2}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v3

    const v5, -0x78c25a0a

    invoke-interface {v8, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, LfC;->V(ILjava/lang/Object;)V

    invoke-virtual {v15, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/jvm/functions/Function2;

    if-nez v3, :cond_2e

    const v3, 0x6077a733

    invoke-virtual {v4, v3}, LfC;->Y(I)V

    const/4 v5, 0x0

    :goto_16
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    goto :goto_17

    :cond_2e
    const/4 v5, 0x0

    const v6, -0x78c25572

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v3, v4, v6}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :goto_17
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_15

    :cond_2f
    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    const/4 v1, 0x1

    invoke-virtual {v4, v1}, LfC;->p(Z)V

    goto :goto_18

    :cond_30
    move-object v0, v3

    move-object v4, v10

    invoke-virtual {v4}, LfC;->R()V

    :goto_18
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_31

    new-instance v0, Lec;

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move-object v2, v7

    move-object v4, v8

    move v6, v9

    invoke-direct/range {v0 .. v6}, Lec;-><init>(Lde2;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LwB;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_31
    return-void
.end method

.method public static final b(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;LXB;II)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v5, p4

    move/from16 v8, p8

    move-object/from16 v14, p7

    check-cast v14, LfC;

    const v0, 0x598416e0

    invoke-virtual {v14, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v8, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v14, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v8

    goto :goto_2

    :cond_2
    move v0, v8

    :goto_2
    and-int/lit8 v2, p9, 0x2

    if-eqz v2, :cond_4

    or-int/lit8 v0, v0, 0x30

    :cond_3
    move-object/from16 v3, p1

    goto :goto_4

    :cond_4
    and-int/lit8 v3, v8, 0x30

    if-nez v3, :cond_3

    move-object/from16 v3, p1

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/16 v4, 0x20

    goto :goto_3

    :cond_5
    const/16 v4, 0x10

    :goto_3
    or-int/2addr v0, v4

    :goto_4
    and-int/lit16 v4, v8, 0x180

    move-object/from16 v11, p2

    if-nez v4, :cond_7

    invoke-virtual {v14, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x100

    goto :goto_5

    :cond_6
    const/16 v4, 0x80

    :goto_5
    or-int/2addr v0, v4

    :cond_7
    or-int/lit16 v0, v0, 0xc00

    and-int/lit16 v4, v8, 0x6000

    if-nez v4, :cond_9

    invoke-virtual {v14, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v4, 0x4000

    goto :goto_6

    :cond_8
    const/16 v4, 0x2000

    :goto_6
    or-int/2addr v0, v4

    :cond_9
    const/high16 v4, 0x30000

    or-int/2addr v0, v4

    const/high16 v4, 0x180000

    and-int/2addr v4, v8

    move-object/from16 v7, p6

    if-nez v4, :cond_b

    invoke-virtual {v14, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/high16 v4, 0x100000

    goto :goto_7

    :cond_a
    const/high16 v4, 0x80000

    :goto_7
    or-int/2addr v0, v4

    :cond_b
    const v4, 0x92493

    and-int/2addr v4, v0

    const v6, 0x92492

    if-eq v4, v6, :cond_c

    const/4 v4, 0x1

    goto :goto_8

    :cond_c
    const/4 v4, 0x0

    :goto_8
    and-int/lit8 v6, v0, 0x1

    invoke-virtual {v14, v6, v4}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_f

    if-eqz v2, :cond_d

    sget-object v2, Le11;->a:Le11;

    move-object v10, v2

    goto :goto_9

    :cond_d
    move-object v10, v3

    :goto_9
    sget-object v2, LyV0;->b:LDn;

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LWB;->a:LZ81;

    if-ne v3, v4, :cond_e

    sget-object v3, Li3;->x:Li3;

    invoke-virtual {v14, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    move-object v12, v3

    check-cast v12, Lkotlin/jvm/functions/Function1;

    and-int/lit8 v3, v0, 0xe

    shr-int/lit8 v4, v0, 0x9

    and-int/lit8 v4, v4, 0x70

    or-int/2addr v3, v4

    invoke-static {v1, v5, v14, v3}, Lfe2;->d(Ljava/lang/Object;Ljava/lang/String;LXB;I)Lde2;

    move-result-object v9

    and-int/lit16 v3, v0, 0x1ff0

    shr-int/lit8 v0, v0, 0x3

    const v4, 0xe000

    and-int/2addr v4, v0

    or-int/2addr v3, v4

    const/high16 v4, 0x70000

    and-int/2addr v0, v4

    or-int v15, v3, v0

    move-object v13, v7

    invoke-static/range {v9 .. v15}, Lfc;->a(Lde2;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LwB;LXB;I)V

    move-object v4, v2

    move-object v2, v10

    move-object v6, v12

    goto :goto_a

    :cond_f
    invoke-virtual {v14}, LfC;->R()V

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move-object v2, v3

    :goto_a
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_10

    new-instance v0, Lac;

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Lac;-><init>(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;II)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method
