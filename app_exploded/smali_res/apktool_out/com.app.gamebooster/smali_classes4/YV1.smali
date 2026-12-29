.class public abstract LYV1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, LcW1;->d:F

    sput v0, LYV1;->a:F

    sget v0, LcW1;->c:F

    sput v0, LYV1;->b:F

    sget v1, LcW1;->b:F

    invoke-static {v0, v1}, Lrh0;->b(FF)J

    sget v0, LcW1;->a:F

    return-void
.end method

.method public static final a(FLkotlin/jvm/functions/Function1;Lh11;ZLPV1;Ls31;ILwB;LwB;Lbz;LXB;II)V
    .locals 23

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v10, p9

    move/from16 v11, p11

    move/from16 v12, p12

    move-object/from16 v0, p10

    check-cast v0, LfC;

    const v3, 0x46ffd149

    invoke-virtual {v0, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v11, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v0, v1}, LfC;->c(F)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v11

    goto :goto_1

    :cond_1
    move v3, v11

    :goto_1
    and-int/lit8 v6, v11, 0x30

    if-nez v6, :cond_3

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v3, v6

    :cond_3
    and-int/lit16 v6, v11, 0x180

    move-object/from16 v14, p2

    if-nez v6, :cond_5

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v3, v6

    :cond_5
    and-int/lit8 v6, v12, 0x8

    if-eqz v6, :cond_7

    or-int/lit16 v3, v3, 0xc00

    :cond_6
    move/from16 v7, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v7, v11, 0xc00

    if-nez v7, :cond_6

    move/from16 v7, p3

    invoke-virtual {v0, v7}, LfC;->g(Z)Z

    move-result v8

    if-eqz v8, :cond_8

    const/16 v8, 0x800

    goto :goto_4

    :cond_8
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v3, v8

    :goto_5
    or-int/lit16 v3, v3, 0x6000

    const/high16 v8, 0x30000

    and-int/2addr v8, v11

    if-nez v8, :cond_b

    and-int/lit8 v8, v12, 0x20

    if-nez v8, :cond_9

    move-object/from16 v8, p4

    invoke-virtual {v0, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    const/high16 v9, 0x20000

    goto :goto_6

    :cond_9
    move-object/from16 v8, p4

    :cond_a
    const/high16 v9, 0x10000

    :goto_6
    or-int/2addr v3, v9

    goto :goto_7

    :cond_b
    move-object/from16 v8, p4

    :goto_7
    const/high16 v9, 0x180000

    or-int/2addr v9, v3

    and-int/lit16 v13, v12, 0x80

    if-eqz v13, :cond_d

    const/high16 v9, 0xd80000

    or-int/2addr v9, v3

    :cond_c
    move/from16 v3, p6

    goto :goto_9

    :cond_d
    const/high16 v3, 0xc00000

    and-int/2addr v3, v11

    if-nez v3, :cond_c

    move/from16 v3, p6

    invoke-virtual {v0, v3}, LfC;->d(I)Z

    move-result v16

    if-eqz v16, :cond_e

    const/high16 v16, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v16, 0x400000

    :goto_8
    or-int v9, v9, v16

    :goto_9
    const/high16 v16, 0x6000000

    and-int v16, v11, v16

    move-object/from16 v5, p7

    if-nez v16, :cond_10

    invoke-virtual {v0, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x4000000

    goto :goto_a

    :cond_f
    const/high16 v16, 0x2000000

    :goto_a
    or-int v9, v9, v16

    :cond_10
    const/high16 v16, 0x30000000

    and-int v16, v11, v16

    move-object/from16 v15, p8

    if-nez v16, :cond_12

    invoke-virtual {v0, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_11

    const/high16 v17, 0x20000000

    goto :goto_b

    :cond_11
    const/high16 v17, 0x10000000

    :goto_b
    or-int v9, v9, v17

    :cond_12
    invoke-virtual {v0, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_13

    const/16 v17, 0x4

    goto :goto_c

    :cond_13
    const/16 v17, 0x2

    :goto_c
    const v18, 0x12492493

    and-int v4, v9, v18

    const v3, 0x12492492

    if-ne v4, v3, :cond_15

    and-int/lit8 v3, v17, 0x3

    const/4 v4, 0x2

    if-ne v3, v4, :cond_15

    invoke-virtual {v0}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_14

    goto :goto_d

    :cond_14
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v6, p5

    move-object/from16 v20, v0

    move v4, v7

    move-object v5, v8

    move/from16 v7, p6

    goto/16 :goto_13

    :cond_15
    :goto_d
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v3, v11, 0x1

    sget-object v4, LWB;->a:LZ81;

    const v18, -0x70001

    const/16 v19, 0x0

    const/16 v20, 0x1

    if-eqz v3, :cond_18

    invoke-virtual {v0}, LfC;->y()Z

    move-result v3

    if-eqz v3, :cond_16

    goto :goto_e

    :cond_16
    invoke-virtual {v0}, LfC;->R()V

    and-int/lit8 v3, v12, 0x20

    if-eqz v3, :cond_17

    and-int v9, v9, v18

    :cond_17
    move-object v3, v8

    move/from16 v6, v17

    move-object/from16 v17, p5

    move/from16 v8, p6

    goto :goto_11

    :cond_18
    :goto_e
    if-eqz v6, :cond_19

    move/from16 v7, v20

    :cond_19
    and-int/lit8 v3, v12, 0x20

    if-eqz v3, :cond_1a

    sget v3, LRV1;->a:I

    invoke-static {v0}, LRV1;->a(LXB;)LPV1;

    move-result-object v3

    and-int v9, v9, v18

    goto :goto_f

    :cond_1a
    move-object v3, v8

    :goto_f
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_1b

    invoke-static {v0}, Lvk;->d(LfC;)Lt31;

    move-result-object v6

    :cond_1b
    check-cast v6, Ls31;

    if-eqz v13, :cond_1c

    move/from16 v8, v19

    goto :goto_10

    :cond_1c
    move/from16 v8, p6

    :goto_10
    move/from16 v22, v17

    move-object/from16 v17, v6

    move/from16 v6, v22

    :goto_11
    invoke-virtual {v0}, LfC;->q()V

    const/high16 v13, 0x1c00000

    and-int/2addr v13, v9

    move-object/from16 p3, v3

    const/high16 v3, 0x800000

    if-ne v13, v3, :cond_1d

    move/from16 v3, v20

    goto :goto_12

    :cond_1d
    move/from16 v3, v19

    :goto_12
    and-int/lit8 v13, v6, 0xe

    xor-int/lit8 v13, v13, 0x6

    move/from16 p4, v3

    const/4 v3, 0x4

    if-le v13, v3, :cond_1e

    invoke-virtual {v0, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_1f

    :cond_1e
    and-int/lit8 v6, v6, 0x6

    if-ne v6, v3, :cond_20

    :cond_1f
    move/from16 v19, v20

    :cond_20
    or-int v3, p4, v19

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_21

    if-ne v6, v4, :cond_22

    :cond_21
    new-instance v6, LbW1;

    invoke-direct {v6, v1, v8, v10}, LbW1;-><init>(FILbz;)V

    invoke-virtual {v0, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_22
    move-object v13, v6

    check-cast v13, LbW1;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v2, v13, LbW1;->d:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v13, v1}, LbW1;->b(F)V

    shr-int/lit8 v3, v9, 0x3

    and-int/lit16 v3, v3, 0x3f0

    shr-int/lit8 v4, v9, 0x6

    const v6, 0xe000

    and-int/2addr v4, v6

    or-int/2addr v3, v4

    shr-int/lit8 v4, v9, 0x9

    const/high16 v6, 0x70000

    and-int/2addr v6, v4

    or-int/2addr v3, v6

    const/high16 v6, 0x380000

    and-int/2addr v4, v6

    or-int v21, v3, v4

    const/16 v16, 0x0

    move-object/from16 v20, v0

    move-object/from16 v18, v5

    move-object/from16 v19, v15

    move v15, v7

    invoke-static/range {v13 .. v21}, LYV1;->b(LbW1;Lh11;ZLPV1;Ls31;LwB;LwB;LXB;I)V

    move-object/from16 v5, p3

    move v7, v8

    move v4, v15

    move-object/from16 v6, v17

    :goto_13
    invoke-virtual/range {v20 .. v20}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_23

    new-instance v0, LSV1;

    move-object/from16 v3, p2

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v12}, LSV1;-><init>(FLkotlin/jvm/functions/Function1;Lh11;ZLPV1;Ls31;ILwB;LwB;Lbz;II)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_23
    return-void
.end method

.method public static final b(LbW1;Lh11;ZLPV1;Ls31;LwB;LwB;LXB;I)V
    .locals 10

    move/from16 v8, p8

    move-object/from16 v6, p7

    check-cast v6, LfC;

    const v0, -0x4db7b0d2

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v6, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v1, v8, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v6, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v8, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v6, p2}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v8, 0xc00

    if-nez v1, :cond_6

    or-int/lit16 v0, v0, 0x400

    :cond_6
    and-int/lit16 v1, v8, 0x6000

    if-nez v1, :cond_8

    invoke-virtual {v6, p4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    const/16 v1, 0x4000

    goto :goto_4

    :cond_7
    const/16 v1, 0x2000

    :goto_4
    or-int/2addr v0, v1

    :cond_8
    const/high16 v1, 0x30000

    and-int/2addr v1, v8

    if-nez v1, :cond_a

    invoke-virtual {v6, p5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    const/high16 v1, 0x20000

    goto :goto_5

    :cond_9
    const/high16 v1, 0x10000

    :goto_5
    or-int/2addr v0, v1

    :cond_a
    const/high16 v1, 0x180000

    and-int/2addr v1, v8

    move-object/from16 v7, p6

    if-nez v1, :cond_c

    invoke-virtual {v6, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    const/high16 v1, 0x100000

    goto :goto_6

    :cond_b
    const/high16 v1, 0x80000

    :goto_6
    or-int/2addr v0, v1

    :cond_c
    const v1, 0x92493

    and-int/2addr v1, v0

    const v2, 0x92492

    if-ne v1, v2, :cond_e

    invoke-virtual {v6}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_7

    :cond_d
    invoke-virtual {v6}, LfC;->R()V

    move-object v4, p3

    goto :goto_a

    :cond_e
    :goto_7
    invoke-virtual {v6}, LfC;->T()V

    and-int/lit8 v1, v8, 0x1

    if-eqz v1, :cond_10

    invoke-virtual {v6}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_8

    :cond_f
    invoke-virtual {v6}, LfC;->R()V

    and-int/lit16 v0, v0, -0x1c01

    move-object v9, p3

    goto :goto_9

    :cond_10
    :goto_8
    sget v1, LRV1;->a:I

    invoke-static {v6}, LRV1;->a(LXB;)LPV1;

    move-result-object v1

    and-int/lit16 v0, v0, -0x1c01

    move-object v9, v1

    :goto_9
    invoke-virtual {v6}, LfC;->q()V

    iget v1, p0, LbW1;->a:I

    if-ltz v1, :cond_12

    shr-int/lit8 v1, v0, 0x3

    and-int/lit8 v2, v1, 0xe

    shl-int/lit8 v5, v0, 0x3

    and-int/lit8 v5, v5, 0x70

    or-int/2addr v2, v5

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v2

    and-int/lit16 v2, v1, 0x1c00

    or-int/2addr v0, v2

    const v2, 0xe000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    move-object v1, p0

    move v2, p2

    move-object v3, p4

    move-object v4, p5

    move-object v5, v7

    move v7, v0

    move-object v0, p1

    invoke-static/range {v0 .. v7}, LYV1;->c(Lh11;LbW1;ZLs31;LwB;LwB;LXB;I)V

    move-object v4, v9

    :goto_a
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_11

    new-instance v0, LPr;

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    invoke-direct/range {v0 .. v8}, LPr;-><init>(LbW1;Lh11;ZLPV1;Ls31;LwB;LwB;I)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_11
    return-void

    :cond_12
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "steps should be >= 0"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final c(Lh11;LbW1;ZLs31;LwB;LwB;LXB;I)V
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p4

    move-object/from16 v10, p5

    move/from16 v11, p7

    move-object/from16 v12, p6

    check-cast v12, LfC;

    const v5, 0x52e8d309    # 4.99986498E11f

    invoke-virtual {v12, v5}, LfC;->a0(I)LfC;

    and-int/lit8 v5, v11, 0x6

    const/4 v6, 0x4

    if-nez v5, :cond_1

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    move v5, v6

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v11

    goto :goto_1

    :cond_1
    move v5, v11

    :goto_1
    and-int/lit8 v7, v11, 0x30

    if-nez v7, :cond_3

    invoke-virtual {v12, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v5, v7

    :cond_3
    and-int/lit16 v7, v11, 0x180

    if-nez v7, :cond_5

    invoke-virtual {v12, v3}, LfC;->g(Z)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x100

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v5, v7

    :cond_5
    and-int/lit16 v7, v11, 0xc00

    if-nez v7, :cond_7

    invoke-virtual {v12, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_4

    :cond_6
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v5, v7

    :cond_7
    and-int/lit16 v7, v11, 0x6000

    if-nez v7, :cond_9

    invoke-virtual {v12, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_5

    :cond_8
    const/16 v7, 0x2000

    :goto_5
    or-int/2addr v5, v7

    :cond_9
    const/high16 v7, 0x30000

    and-int/2addr v7, v11

    if-nez v7, :cond_b

    invoke-virtual {v12, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_a

    const/high16 v7, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v7, 0x10000

    :goto_6
    or-int/2addr v5, v7

    :cond_b
    move v13, v5

    const v5, 0x12493

    and-int/2addr v5, v13

    const v7, 0x12492

    if-ne v5, v7, :cond_d

    invoke-virtual {v12}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual {v12}, LfC;->R()V

    goto/16 :goto_f

    :cond_d
    :goto_7
    sget-object v5, LTC;->n:LD02;

    invoke-virtual {v12, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    sget-object v7, LbJ0;->b:LbJ0;

    if-ne v5, v7, :cond_e

    const/4 v5, 0x1

    goto :goto_8

    :cond_e
    const/4 v5, 0x0

    :goto_8
    iput-boolean v5, v2, LbW1;->g:Z

    const/4 v5, 0x0

    sget-object v7, Le11;->a:Le11;

    if-eqz v3, :cond_f

    new-instance v8, LXV1;

    invoke-direct {v8, v2, v5}, LXV1;-><init>(LbW1;LyF;)V

    sget-object v9, LS32;->a:LLp1;

    new-instance v9, LQ32;

    new-instance v15, LR32;

    invoke-direct {v15, v8}, LR32;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-direct {v9, v2, v4, v15, v6}, LQ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    move-object v15, v9

    goto :goto_9

    :cond_f
    move-object v15, v7

    :goto_9
    sget-object v6, LFg1;->a:LFg1;

    iget-boolean v9, v2, LbW1;->g:Z

    iget-object v6, v2, LbW1;->j:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {v12, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    sget-object v5, LWB;->a:LZ81;

    if-nez v8, :cond_10

    if-ne v14, v5, :cond_11

    :cond_10
    new-instance v14, LWV1;

    const/4 v8, 0x0

    invoke-direct {v14, v2, v8}, LWV1;-><init>(LbW1;LyF;)V

    invoke-virtual {v12, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    move-object v8, v14

    check-cast v8, LHe0;

    move-object v14, v7

    sget-object v7, LvW;->a:LuW;

    new-instance v2, LtW;

    move-object v11, v14

    move-object v14, v5

    move-object v5, v4

    move v4, v3

    move-object/from16 v3, p1

    invoke-direct/range {v2 .. v9}, LtW;-><init>(LbW1;ZLs31;ZLHe0;LHe0;Z)V

    move-object/from16 v22, v5

    move-object v5, v2

    move-object v2, v3

    move v3, v4

    move-object/from16 v4, v22

    sget-object v6, LTx0;->a:LD02;

    sget-object v6, Lx01;->a:Lx01;

    invoke-interface {v1, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v16

    const/16 v20, 0x0

    const/16 v21, 0xc

    sget v17, LYV1;->b:F

    sget v18, LYV1;->a:F

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/b;->j(Lh11;FFFFI)Lh11;

    move-result-object v6

    new-instance v7, Lh10;

    const/4 v8, 0x1

    invoke-direct {v7, v3, v2, v8}, Lh10;-><init>(ZLjava/lang/Object;I)V

    const/4 v8, 0x0

    invoke-static {v6, v8, v7}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v6

    sget-object v7, Lj3;->b:Lh11;

    invoke-interface {v6, v7}, Lh11;->then(Lh11;)Lh11;

    move-result-object v6

    iget-object v7, v2, LbW1;->c:LKl1;

    invoke-virtual {v7}, LKl1;->h()F

    move-result v7

    iget-object v8, v2, LbW1;->b:Lbz;

    iget v9, v8, Lbz;->a:F

    iget v8, v8, Lbz;->b:F

    new-instance v1, Lbz;

    invoke-direct {v1, v9, v8}, Lbz;-><init>(FF)V

    iget v8, v2, LbW1;->a:I

    new-instance v9, LTs1;

    invoke-direct {v9, v7, v8, v1}, LTs1;-><init>(FILbz;)V

    const/4 v8, 0x1

    invoke-static {v6, v8, v9}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    invoke-static {v1, v3, v4}, LIK1;->b0(Lh11;ZLs31;)Lh11;

    move-result-object v1

    invoke-interface {v1, v15}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    invoke-interface {v1, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v12, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_12

    if-ne v6, v14, :cond_13

    :cond_12
    new-instance v6, LUO0;

    const/4 v8, 0x1

    invoke-direct {v6, v2, v8}, LUO0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v12, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    check-cast v6, LnX0;

    iget-wide v7, v12, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v12, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v9, v12, LfC;->S:Z

    if-eqz v9, :cond_14

    invoke-virtual {v12, v8}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_14
    invoke-virtual {v12}, LfC;->m0()V

    :goto_a
    sget-object v9, LTB;->f:LAb;

    invoke-static {v12, v6, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->e:LAb;

    invoke-static {v12, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->g:LAb;

    iget-boolean v15, v12, LfC;->S:Z

    if-nez v15, :cond_15

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v15, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_16

    :cond_15
    invoke-static {v5, v12, v5, v7}, LLz;->s(ILfC;ILAb;)V

    :cond_16
    sget-object v3, LTB;->d:LAb;

    invoke-static {v12, v1, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LQV1;->a:LQV1;

    invoke-static {v11, v1}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v1

    sget-object v5, LyV0;->o:LBn;

    const/4 v15, 0x0

    invoke-static {v1, v5, v15}, Landroidx/compose/foundation/layout/b;->u(Lh11;Ll7;Z)Lh11;

    move-result-object v1

    invoke-virtual {v12, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v5, :cond_18

    if-ne v15, v14, :cond_17

    goto :goto_b

    :cond_17
    const/4 v5, 0x0

    goto :goto_c

    :cond_18
    :goto_b
    new-instance v15, LTV1;

    const/4 v5, 0x0

    invoke-direct {v15, v2, v5}, LTV1;-><init>(LbW1;I)V

    invoke-virtual {v12, v15}, LfC;->j0(Ljava/lang/Object;)V

    :goto_c
    check-cast v15, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v15}, LFB1;->o0(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget-object v14, LyV0;->b:LDn;

    invoke-static {v5, v14}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v15

    iget-wide v4, v12, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v12, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v12}, LfC;->c0()V

    move/from16 v16, v13

    iget-boolean v13, v12, LfC;->S:Z

    if-eqz v13, :cond_19

    invoke-virtual {v12, v8}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_19
    invoke-virtual {v12}, LfC;->m0()V

    :goto_d
    invoke-static {v12, v15, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v5, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v5, v12, LfC;->S:Z

    if-nez v5, :cond_1a

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v5, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    :cond_1a
    invoke-static {v4, v12, v4, v7}, LLz;->s(ILfC;ILAb;)V

    :cond_1b
    invoke-static {v12, v1, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v1, v16, 0x3

    and-int/lit8 v1, v1, 0xe

    shr-int/lit8 v4, v16, 0x9

    and-int/lit8 v4, v4, 0x70

    or-int/2addr v4, v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v2, v12, v4}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x1

    invoke-virtual {v12, v4}, LfC;->p(Z)V

    sget-object v4, LQV1;->b:LQV1;

    invoke-static {v11, v4}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v4

    const/4 v15, 0x0

    invoke-static {v15, v14}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    iget-wide v13, v12, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v12, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v14, v12, LfC;->S:Z

    if-eqz v14, :cond_1c

    invoke-virtual {v12, v8}, LfC;->k(Lte0;)V

    goto :goto_e

    :cond_1c
    invoke-virtual {v12}, LfC;->m0()V

    :goto_e
    invoke-static {v12, v5, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v13, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v5, v12, LfC;->S:Z

    if-nez v5, :cond_1d

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1e

    :cond_1d
    invoke-static {v11, v12, v11, v7}, LLz;->s(ILfC;ILAb;)V

    :cond_1e
    invoke-static {v12, v4, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v3, v16, 0xc

    and-int/lit8 v3, v3, 0x70

    or-int/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v10, v2, v12, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v8, 0x1

    invoke-virtual {v12, v8}, LfC;->p(Z)V

    invoke-virtual {v12, v8}, LfC;->p(Z)V

    :goto_f
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1f

    new-instance v0, LVV1;

    move-object/from16 v1, p0

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v7, p7

    move-object v6, v10

    invoke-direct/range {v0 .. v7}, LVV1;-><init>(Lh11;LbW1;ZLs31;LwB;LwB;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1f
    return-void
.end method

.method public static final d(F[FFF)F
    .locals 6

    array-length v0, p1

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    aget v0, p1, v0

    array-length v1, p1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    if-nez v1, :cond_1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-static {p2, p3, v0}, LeM;->a0(FFF)F

    move-result v3

    sub-float/2addr v3, p0

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    new-instance v4, LBx0;

    invoke-direct {v4, v2, v1, v2}, Lzx0;-><init>(III)V

    invoke-virtual {v4}, Lzx0;->a()LAx0;

    move-result-object v1

    :cond_2
    :goto_0
    iget-boolean v2, v1, LAx0;->c:Z

    if-eqz v2, :cond_3

    invoke-virtual {v1}, LAx0;->nextInt()I

    move-result v2

    aget v2, p1, v2

    invoke-static {p2, p3, v2}, LeM;->a0(FFF)F

    move-result v4

    sub-float/2addr v4, p0

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-lez v5, :cond_2

    move v0, v2

    move v3, v4

    goto :goto_0

    :cond_3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    :goto_1
    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p0

    invoke-static {p2, p3, p0}, LeM;->a0(FFF)F

    move-result p0

    :cond_4
    return p0
.end method
