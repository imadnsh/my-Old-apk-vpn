.class public abstract Len;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x28

    int-to-float v0, v0

    invoke-static {v0, v0}, Lrh0;->b(FF)J

    return-void
.end method

.method public static final a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;LDG0;LdG0;ZIILPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;LwB;LXB;II)V
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p5

    move/from16 v4, p7

    move/from16 v10, p17

    move-object/from16 v15, p15

    check-cast v15, LfC;

    const v3, -0x39e1fa71

    invoke-virtual {v15, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v15, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x2

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    or-int v3, p16, v3

    invoke-virtual {v15, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    const/16 v7, 0x10

    if-eqz v6, :cond_1

    const/16 v6, 0x20

    goto :goto_1

    :cond_1
    move v6, v7

    :goto_1
    or-int/2addr v3, v6

    move-object/from16 v13, p2

    invoke-virtual {v15, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x100

    goto :goto_2

    :cond_2
    const/16 v6, 0x80

    :goto_2
    or-int/2addr v3, v6

    move/from16 v14, p3

    invoke-virtual {v15, v14}, LfC;->g(Z)Z

    move-result v6

    const/16 v9, 0x800

    if-eqz v6, :cond_3

    move v6, v9

    goto :goto_3

    :cond_3
    const/16 v6, 0x400

    :goto_3
    or-int/2addr v3, v6

    and-int/lit8 v6, v10, 0x10

    const/4 v12, 0x0

    const/16 v16, 0x2000

    const/16 v17, 0x4000

    if-eqz v6, :cond_4

    or-int/lit16 v3, v3, 0x6000

    :goto_4
    move-object/from16 v6, p4

    goto :goto_6

    :cond_4
    invoke-virtual {v15, v12}, LfC;->g(Z)Z

    move-result v6

    if-eqz v6, :cond_5

    move/from16 v6, v17

    goto :goto_5

    :cond_5
    move/from16 v6, v16

    :goto_5
    or-int/2addr v3, v6

    goto :goto_4

    :goto_6
    invoke-virtual {v15, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_6

    const/high16 v18, 0x20000

    goto :goto_7

    :cond_6
    const/high16 v18, 0x10000

    :goto_7
    or-int v3, v3, v18

    invoke-virtual {v15, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_7

    const/high16 v18, 0x100000

    goto :goto_8

    :cond_7
    const/high16 v18, 0x80000

    :goto_8
    or-int v3, v3, v18

    move-object/from16 v12, p6

    invoke-virtual {v15, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_8

    const/high16 v19, 0x800000

    goto :goto_9

    :cond_8
    const/high16 v19, 0x400000

    :goto_9
    or-int v3, v3, v19

    invoke-virtual {v15, v4}, LfC;->g(Z)Z

    move-result v19

    if-eqz v19, :cond_9

    const/high16 v19, 0x4000000

    goto :goto_a

    :cond_9
    const/high16 v19, 0x2000000

    :goto_a
    or-int v3, v3, v19

    move/from16 v11, p8

    invoke-virtual {v15, v11}, LfC;->d(I)Z

    move-result v20

    if-eqz v20, :cond_a

    const/high16 v20, 0x20000000

    goto :goto_b

    :cond_a
    const/high16 v20, 0x10000000

    :goto_b
    or-int v3, v3, v20

    move/from16 v11, p9

    invoke-virtual {v15, v11}, LfC;->d(I)Z

    move-result v20

    if-eqz v20, :cond_b

    const/4 v5, 0x4

    :cond_b
    const/high16 v20, 0x30000

    or-int v5, v20, v5

    move-object/from16 v11, p10

    invoke-virtual {v15, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_c

    const/16 v7, 0x20

    :cond_c
    or-int/2addr v5, v7

    or-int/lit16 v7, v5, 0x180

    and-int/lit16 v8, v10, 0x2000

    if-eqz v8, :cond_d

    or-int/lit16 v5, v5, 0xd80

    move v7, v5

    move-object/from16 v5, p12

    :goto_c
    move-object/from16 v9, p13

    goto :goto_e

    :cond_d
    move-object/from16 v5, p12

    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_e

    move/from16 v21, v9

    goto :goto_d

    :cond_e
    const/16 v21, 0x400

    :goto_d
    or-int v7, v7, v21

    goto :goto_c

    :goto_e
    invoke-virtual {v15, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_f

    move/from16 v16, v17

    :cond_f
    or-int v16, v7, v16

    const v7, 0x12492493

    and-int/2addr v7, v3

    move/from16 v17, v3

    const v3, 0x12492492

    const/16 v21, 0x1

    if-ne v7, v3, :cond_11

    const v3, 0x12493

    and-int v3, v16, v3

    const v7, 0x12492

    if-eq v3, v7, :cond_10

    goto :goto_f

    :cond_10
    const/4 v3, 0x0

    goto :goto_10

    :cond_11
    :goto_f
    move/from16 v3, v21

    :goto_10
    and-int/lit8 v7, v17, 0x1

    invoke-virtual {v15, v7, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-virtual {v15}, LfC;->T()V

    and-int/lit8 v3, p16, 0x1

    sget-object v7, LWB;->a:LZ81;

    const/16 v22, 0x0

    if-eqz v3, :cond_13

    invoke-virtual {v15}, LfC;->y()Z

    move-result v3

    if-eqz v3, :cond_12

    goto :goto_12

    :cond_12
    invoke-virtual {v15}, LfC;->R()V

    move-object/from16 v23, p11

    :goto_11
    move-object/from16 v24, v5

    goto :goto_13

    :cond_13
    :goto_12
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v7, :cond_14

    new-instance v3, LEb;

    const/4 v4, 0x5

    invoke-direct {v3, v4}, LEb;-><init>(I)V

    invoke-virtual {v15, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    check-cast v3, Lkotlin/jvm/functions/Function1;

    if-eqz v8, :cond_15

    move-object/from16 v5, v22

    :cond_15
    move-object/from16 v23, v3

    goto :goto_11

    :goto_13
    invoke-virtual {v15}, LfC;->q()V

    new-instance v3, LZr0;

    iget v4, v2, LDG0;->a:I

    new-instance v5, LnG0;

    invoke-direct {v5, v4}, LnG0;-><init>(I)V

    const/4 v8, -0x1

    if-ne v4, v8, :cond_16

    move-object/from16 v5, v22

    :cond_16
    if-eqz v5, :cond_17

    iget v4, v5, LnG0;->a:I

    move v5, v4

    goto :goto_14

    :cond_17
    const/4 v5, 0x0

    :goto_14
    iget-object v4, v2, LDG0;->b:Ljava/lang/Boolean;

    if-eqz v4, :cond_18

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_15

    :cond_18
    move/from16 v4, v21

    :goto_15
    iget v8, v2, LDG0;->c:I

    move-object/from16 p12, v3

    new-instance v3, LJG0;

    invoke-direct {v3, v8}, LJG0;-><init>(I)V

    if-nez v8, :cond_19

    move-object/from16 v3, v22

    :cond_19
    if-eqz v3, :cond_1a

    iget v3, v3, LJG0;->a:I

    goto :goto_16

    :cond_1a
    move/from16 v3, v21

    :goto_16
    iget v8, v2, LDG0;->d:I

    new-instance v2, LYr0;

    invoke-direct {v2, v8}, LYr0;-><init>(I)V

    move-object/from16 v25, v2

    const/4 v2, -0x1

    if-ne v8, v2, :cond_1b

    move-object/from16 v2, v22

    goto :goto_17

    :cond_1b
    move-object/from16 v2, v25

    :goto_17
    if-eqz v2, :cond_1c

    iget v2, v2, LYr0;->a:I

    move v8, v2

    goto :goto_18

    :cond_1c
    move/from16 v8, v21

    :goto_18
    sget-object v9, LJQ0;->c:LJQ0;

    move v6, v4

    move-object v10, v7

    move/from16 v2, v17

    move/from16 v4, p7

    move v7, v3

    move-object/from16 v3, p12

    invoke-direct/range {v3 .. v9}, LZr0;-><init>(ZIZIILJQ0;)V

    xor-int/lit8 v8, p7, 0x1

    if-eqz p7, :cond_1d

    move/from16 v4, v21

    goto :goto_19

    :cond_1d
    move/from16 v4, p9

    :goto_19
    if-eqz p7, :cond_1e

    move/from16 v9, v21

    goto :goto_1a

    :cond_1e
    move/from16 v9, p8

    :goto_1a
    and-int/lit8 v5, v2, 0xe

    const/4 v6, 0x4

    if-ne v5, v6, :cond_1f

    move/from16 v5, v21

    goto :goto_1b

    :cond_1f
    const/4 v5, 0x0

    :goto_1b
    and-int/lit8 v6, v2, 0x70

    const/16 v7, 0x20

    if-ne v6, v7, :cond_20

    move/from16 v18, v21

    goto :goto_1c

    :cond_20
    const/16 v18, 0x0

    :goto_1c
    or-int v5, v5, v18

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_21

    if-ne v6, v10, :cond_22

    :cond_21
    new-instance v6, LS;

    const/4 v5, 0x2

    invoke-direct {v6, v5, v0, v1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v15, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_22
    check-cast v6, Lkotlin/jvm/functions/Function1;

    and-int/lit16 v5, v2, 0x38e

    shr-int/lit8 v7, v2, 0x6

    and-int/lit16 v7, v7, 0x1c00

    or-int/2addr v5, v7

    shl-int/lit8 v7, v16, 0x9

    const v10, 0xe000

    and-int v16, v7, v10

    or-int v5, v5, v16

    or-int v5, v5, v20

    const/high16 v16, 0x380000

    and-int v16, v7, v16

    or-int v5, v5, v16

    const/high16 v16, 0x1c00000

    and-int v7, v7, v16

    or-int v16, v5, v7

    shr-int/lit8 v5, v2, 0xf

    and-int/lit16 v5, v5, 0x380

    and-int/lit16 v7, v2, 0x1c00

    or-int/2addr v5, v7

    and-int/2addr v2, v10

    or-int/2addr v2, v5

    or-int v17, v2, v20

    move-object/from16 v7, p13

    move v10, v4

    move-object v1, v6

    move-object v4, v11

    move-object v2, v13

    move v13, v14

    move-object/from16 v5, v23

    move-object/from16 v6, v24

    move-object/from16 v14, p14

    move-object v11, v3

    move-object/from16 v3, p4

    invoke-static/range {v0 .. v17}, LCg2;->a(LB82;Lkotlin/jvm/functions/Function1;Lh11;LF92;LPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;ZIILZr0;LdG0;ZLwB;LXB;II)V

    move-object v12, v5

    move-object v13, v6

    goto :goto_1d

    :cond_23
    invoke-virtual {v15}, LfC;->R()V

    move-object/from16 v12, p11

    move-object v13, v5

    :goto_1d
    invoke-virtual {v15}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_24

    move-object v1, v0

    new-instance v0, Ldn;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move/from16 v17, p17

    move-object/from16 v26, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v17}, Ldn;-><init>(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;LDG0;LdG0;ZIILPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;LwB;II)V

    move-object/from16 v1, v26

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_24
    return-void
.end method
