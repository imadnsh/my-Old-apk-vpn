.class public abstract Ld7;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:Ltk1;

.field public static final f:Ltk1;

.field public static final g:Ltk1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x118

    int-to-float v0, v0

    sput v0, Ld7;->a:F

    const/16 v0, 0x230

    int-to-float v0, v0

    sput v0, Ld7;->b:F

    const/16 v0, 0x8

    int-to-float v0, v0

    sput v0, Ld7;->c:F

    const/16 v0, 0xc

    int-to-float v0, v0

    sput v0, Ld7;->d:F

    const/16 v0, 0x18

    int-to-float v0, v0

    new-instance v1, Ltk1;

    invoke-direct {v1, v0, v0, v0, v0}, Ltk1;-><init>(FFFF)V

    sput-object v1, Ld7;->e:Ltk1;

    const/16 v1, 0x10

    int-to-float v1, v1

    const/4 v2, 0x0

    const/4 v3, 0x7

    invoke-static {v2, v2, v2, v1, v3}, LH02;->d(FFFFI)Ltk1;

    invoke-static {v2, v2, v2, v1, v3}, LH02;->d(FFFFI)Ltk1;

    move-result-object v1

    sput-object v1, Ld7;->f:Ltk1;

    invoke-static {v2, v2, v2, v0, v3}, LH02;->d(FFFFI)Ltk1;

    move-result-object v0

    sput-object v0, Ld7;->g:Ltk1;

    return-void
.end method

.method public static final a(LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJJLXB;I)V
    .locals 25

    move-object/from16 v6, p16

    check-cast v6, LfC;

    const v0, 0x5ac0a9b7

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    or-int/lit8 v0, p17, 0x30

    const/4 v1, 0x0

    invoke-virtual {v6, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0x100

    goto :goto_0

    :cond_0
    const/16 v1, 0x80

    :goto_0
    or-int/2addr v0, v1

    move-object/from16 v8, p2

    invoke-virtual {v6, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x800

    goto :goto_1

    :cond_1
    const/16 v1, 0x400

    :goto_1
    or-int/2addr v0, v1

    move-object/from16 v9, p3

    invoke-virtual {v6, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x4000

    goto :goto_2

    :cond_2
    const/16 v1, 0x2000

    :goto_2
    or-int/2addr v0, v1

    move-object/from16 v1, p4

    invoke-virtual {v6, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/high16 v2, 0x20000

    goto :goto_3

    :cond_3
    const/high16 v2, 0x10000

    :goto_3
    or-int/2addr v0, v2

    move-wide/from16 v2, p5

    invoke-virtual {v6, v2, v3}, LfC;->e(J)Z

    move-result v4

    if-eqz v4, :cond_4

    const/high16 v4, 0x100000

    goto :goto_4

    :cond_4
    const/high16 v4, 0x80000

    :goto_4
    or-int/2addr v0, v4

    move/from16 v4, p7

    invoke-virtual {v6, v4}, LfC;->c(F)Z

    move-result v5

    if-eqz v5, :cond_5

    const/high16 v5, 0x800000

    goto :goto_5

    :cond_5
    const/high16 v5, 0x400000

    :goto_5
    or-int/2addr v0, v5

    move-wide/from16 v10, p8

    invoke-virtual {v6, v10, v11}, LfC;->e(J)Z

    move-result v5

    if-eqz v5, :cond_6

    const/high16 v5, 0x4000000

    goto :goto_6

    :cond_6
    const/high16 v5, 0x2000000

    :goto_6
    or-int/2addr v0, v5

    move-wide/from16 v12, p10

    invoke-virtual {v6, v12, v13}, LfC;->e(J)Z

    move-result v5

    if-eqz v5, :cond_7

    const/high16 v5, 0x20000000

    goto :goto_7

    :cond_7
    const/high16 v5, 0x10000000

    :goto_7
    or-int/2addr v0, v5

    move-wide/from16 v14, p12

    invoke-virtual {v6, v14, v15}, LfC;->e(J)Z

    move-result v5

    if-eqz v5, :cond_8

    const/4 v5, 0x4

    :goto_8
    move-wide/from16 v14, p14

    goto :goto_9

    :cond_8
    const/4 v5, 0x2

    goto :goto_8

    :goto_9
    invoke-virtual {v6, v14, v15}, LfC;->e(J)Z

    move-result v7

    if-eqz v7, :cond_9

    const/16 v7, 0x20

    goto :goto_a

    :cond_9
    const/16 v7, 0x10

    :goto_a
    or-int/2addr v5, v7

    const v7, 0x12492493

    and-int/2addr v7, v0

    move/from16 p16, v0

    const v0, 0x12492492

    if-ne v7, v0, :cond_b

    and-int/lit8 v0, v5, 0x13

    const/16 v5, 0x12

    if-ne v0, v5, :cond_b

    invoke-virtual {v6}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_b

    :cond_a
    invoke-virtual {v6}, LfC;->R()V

    move-object/from16 v9, p1

    goto :goto_c

    :cond_b
    :goto_b
    new-instance v7, LS6;

    move-object/from16 v18, p0

    move-wide/from16 v16, v10

    move-wide v10, v12

    move-wide/from16 v12, p12

    invoke-direct/range {v7 .. v18}, LS6;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJJJLwB;)V

    const v0, -0x7ebce384

    invoke-static {v0, v7, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    shr-int/lit8 v0, p16, 0xc

    and-int/lit8 v7, v0, 0x70

    const v8, 0xc00006

    or-int/2addr v7, v8

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v7

    shr-int/lit8 v7, p16, 0x9

    const v8, 0xe000

    and-int/2addr v7, v8

    or-int/2addr v7, v0

    sget-object v0, Le11;->a:Le11;

    invoke-static/range {v0 .. v7}, LG32;->a(Lh11;LAS1;JFLwB;LXB;I)V

    move-object v9, v0

    :goto_c
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v7, LT6;

    move-object/from16 v8, p0

    move-object/from16 v10, p2

    move-object/from16 v11, p3

    move-object/from16 v12, p4

    move-wide/from16 v13, p5

    move/from16 v15, p7

    move-wide/from16 v16, p8

    move-wide/from16 v18, p10

    move-wide/from16 v20, p12

    move-wide/from16 v22, p14

    move/from16 v24, p17

    invoke-direct/range {v7 .. v24}, LT6;-><init>(LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJJI)V

    iput-object v7, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static final b(FFLwB;LXB;I)V
    .locals 6

    check-cast p3, LfC;

    const v0, 0x22fa2ee9

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit16 v0, p4, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_1

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p3}, LfC;->R()V

    goto :goto_2

    :cond_1
    :goto_0
    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_2

    new-instance v0, LV6;

    invoke-direct {v0, p0, p1}, LV6;-><init>(FF)V

    invoke-virtual {p3, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, LnX0;

    iget-wide v1, p3, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {p3}, LfC;->l()Lsn1;

    move-result-object v2

    sget-object v3, Le11;->a:Le11;

    invoke-static {p3, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {p3}, LfC;->c0()V

    iget-boolean v5, p3, LfC;->S:Z

    if-eqz v5, :cond_3

    invoke-virtual {p3, v4}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p3}, LfC;->m0()V

    :goto_1
    sget-object v4, LTB;->f:LAb;

    invoke-static {p3, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p3, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->g:LAb;

    iget-boolean v2, p3, LfC;->S:Z

    if-nez v2, :cond_4

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    :cond_4
    invoke-static {v1, p3, v1, v0}, LLz;->s(ILfC;ILAb;)V

    :cond_5
    sget-object v0, LTB;->d:LAb;

    invoke-static {p3, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v0, 0x6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p2, p3, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    :goto_2
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_6

    new-instance v0, LW6;

    invoke-direct {v0, p0, p1, p2, p4}, LW6;-><init>(FFLwB;I)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final c(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JJJJFLCT;LXB;II)V
    .locals 26

    move/from16 v0, p18

    move/from16 v1, p19

    move-object/from16 v6, p17

    check-cast v6, LfC;

    const v2, -0x36d36f5c    # -706826.25f

    invoke-virtual {v6, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v0, 0x6

    if-nez v2, :cond_1

    move-object/from16 v2, p0

    invoke-virtual {v6, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v0

    goto :goto_1

    :cond_1
    move-object/from16 v2, p0

    move v5, v0

    :goto_1
    and-int/lit8 v7, v0, 0x30

    if-nez v7, :cond_3

    move-object/from16 v7, p1

    invoke-virtual {v6, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2

    const/16 v10, 0x20

    goto :goto_2

    :cond_2
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v5, v10

    goto :goto_3

    :cond_3
    move-object/from16 v7, p1

    :goto_3
    and-int/lit16 v10, v0, 0x180

    if-nez v10, :cond_5

    move-object/from16 v10, p2

    invoke-virtual {v6, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x100

    goto :goto_4

    :cond_4
    const/16 v13, 0x80

    :goto_4
    or-int/2addr v5, v13

    goto :goto_5

    :cond_5
    move-object/from16 v10, p2

    :goto_5
    and-int/lit16 v13, v0, 0xc00

    if-nez v13, :cond_7

    move-object/from16 v13, p3

    invoke-virtual {v6, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_6

    const/16 v16, 0x800

    goto :goto_6

    :cond_6
    const/16 v16, 0x400

    :goto_6
    or-int v5, v5, v16

    goto :goto_7

    :cond_7
    move-object/from16 v13, p3

    :goto_7
    and-int/lit16 v3, v0, 0x6000

    if-nez v3, :cond_9

    const/4 v3, 0x0

    invoke-virtual {v6, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_8

    :cond_8
    const/16 v3, 0x2000

    :goto_8
    or-int/2addr v5, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v0

    if-nez v3, :cond_b

    move-object/from16 v3, p4

    invoke-virtual {v6, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_a

    const/high16 v16, 0x20000

    goto :goto_9

    :cond_a
    const/high16 v16, 0x10000

    :goto_9
    or-int v5, v5, v16

    goto :goto_a

    :cond_b
    move-object/from16 v3, p4

    :goto_a
    const/high16 v16, 0x180000

    and-int v16, v0, v16

    move-object/from16 v4, p5

    if-nez v16, :cond_d

    invoke-virtual {v6, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_c

    const/high16 v17, 0x100000

    goto :goto_b

    :cond_c
    const/high16 v17, 0x80000

    :goto_b
    or-int v5, v5, v17

    :cond_d
    const/high16 v17, 0xc00000

    and-int v17, v0, v17

    move-object/from16 v8, p6

    if-nez v17, :cond_f

    invoke-virtual {v6, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_e

    const/high16 v18, 0x800000

    goto :goto_c

    :cond_e
    const/high16 v18, 0x400000

    :goto_c
    or-int v5, v5, v18

    :cond_f
    const/high16 v18, 0x6000000

    and-int v18, v0, v18

    move-wide/from16 v9, p7

    if-nez v18, :cond_11

    invoke-virtual {v6, v9, v10}, LfC;->e(J)Z

    move-result v19

    if-eqz v19, :cond_10

    const/high16 v19, 0x4000000

    goto :goto_d

    :cond_10
    const/high16 v19, 0x2000000

    :goto_d
    or-int v5, v5, v19

    :cond_11
    const/high16 v19, 0x30000000

    and-int v19, v0, v19

    move-wide/from16 v11, p9

    if-nez v19, :cond_13

    invoke-virtual {v6, v11, v12}, LfC;->e(J)Z

    move-result v21

    if-eqz v21, :cond_12

    const/high16 v21, 0x20000000

    goto :goto_e

    :cond_12
    const/high16 v21, 0x10000000

    :goto_e
    or-int v5, v5, v21

    :cond_13
    and-int/lit8 v21, v1, 0x6

    move-wide/from16 v14, p11

    if-nez v21, :cond_15

    invoke-virtual {v6, v14, v15}, LfC;->e(J)Z

    move-result v23

    if-eqz v23, :cond_14

    const/16 v16, 0x4

    goto :goto_f

    :cond_14
    const/16 v16, 0x2

    :goto_f
    or-int v16, v1, v16

    goto :goto_10

    :cond_15
    move/from16 v16, v1

    :goto_10
    and-int/lit8 v23, v1, 0x30

    move-wide/from16 v2, p13

    if-nez v23, :cond_17

    invoke-virtual {v6, v2, v3}, LfC;->e(J)Z

    move-result v23

    if-eqz v23, :cond_16

    const/16 v17, 0x20

    goto :goto_11

    :cond_16
    const/16 v17, 0x10

    :goto_11
    or-int v16, v16, v17

    :cond_17
    and-int/lit16 v0, v1, 0x180

    if-nez v0, :cond_19

    move/from16 v0, p15

    invoke-virtual {v6, v0}, LfC;->c(F)Z

    move-result v17

    if-eqz v17, :cond_18

    const/16 v19, 0x100

    goto :goto_12

    :cond_18
    const/16 v19, 0x80

    :goto_12
    or-int v16, v16, v19

    goto :goto_13

    :cond_19
    move/from16 v0, p15

    :goto_13
    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_1b

    move-object/from16 v0, p16

    invoke-virtual {v6, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_1a

    const/16 v21, 0x800

    goto :goto_14

    :cond_1a
    const/16 v21, 0x400

    :goto_14
    or-int v16, v16, v21

    :goto_15
    move/from16 v0, v16

    goto :goto_16

    :cond_1b
    move-object/from16 v0, p16

    goto :goto_15

    :goto_16
    const v16, 0x12492493

    and-int v1, v5, v16

    const v2, 0x12492492

    if-ne v1, v2, :cond_1d

    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_1d

    invoke-virtual {v6}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_17

    :cond_1c
    invoke-virtual {v6}, LfC;->R()V

    goto :goto_18

    :cond_1d
    :goto_17
    new-instance v10, LY6;

    move-wide/from16 v21, p13

    move/from16 v16, p15

    move-object/from16 v24, v7

    move-wide/from16 v17, v11

    move-object/from16 v23, v13

    move-wide/from16 v19, v14

    move-object/from16 v11, p4

    move-wide/from16 v14, p7

    move-object v12, v4

    move-object v13, v8

    invoke-direct/range {v10 .. v24}, LY6;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJLkotlin/jvm/functions/Function2;LwB;)V

    const v1, -0x6e701922

    invoke-static {v1, v10, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    and-int/lit8 v2, v5, 0xe

    or-int/lit16 v2, v2, 0xc00

    shr-int/lit8 v3, v5, 0x3

    and-int/lit8 v3, v3, 0x70

    or-int/2addr v2, v3

    shr-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int v7, v2, v0

    move-object/from16 v2, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p16

    move-object v5, v1

    invoke-static/range {v2 .. v7}, Ld7;->d(Lte0;Lh11;LCT;LwB;LXB;I)V

    :goto_18
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_1e

    move-object v1, v0

    new-instance v0, LZ6;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-wide/from16 v8, p7

    move-wide/from16 v10, p9

    move-wide/from16 v12, p11

    move-wide/from16 v14, p13

    move/from16 v16, p15

    move-object/from16 v17, p16

    move/from16 v18, p18

    move/from16 v19, p19

    move-object/from16 v25, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v19}, LZ6;-><init>(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JJJJFLCT;II)V

    move-object/from16 v1, v25

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1e
    return-void
.end method

.method public static final d(Lte0;Lh11;LCT;LwB;LXB;I)V
    .locals 6

    move-object v3, p4

    check-cast v3, LfC;

    const p4, -0x729d2b99

    invoke-virtual {v3, p4}, LfC;->a0(I)LfC;

    and-int/lit8 p4, p5, 0x6

    if-nez p4, :cond_1

    invoke-virtual {v3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_0

    const/4 p4, 0x4

    goto :goto_0

    :cond_0
    const/4 p4, 0x2

    :goto_0
    or-int/2addr p4, p5

    goto :goto_1

    :cond_1
    move p4, p5

    :goto_1
    and-int/lit8 v0, p5, 0x30

    if-nez v0, :cond_3

    invoke-virtual {v3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x20

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p4, v0

    :cond_3
    and-int/lit16 v0, p5, 0x180

    if-nez v0, :cond_5

    invoke-virtual {v3, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x100

    goto :goto_3

    :cond_4
    const/16 v0, 0x80

    :goto_3
    or-int/2addr p4, v0

    :cond_5
    and-int/lit16 v0, p5, 0xc00

    if-nez v0, :cond_7

    invoke-virtual {v3, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/16 v0, 0x800

    goto :goto_4

    :cond_6
    const/16 v0, 0x400

    :goto_4
    or-int/2addr p4, v0

    :cond_7
    and-int/lit16 v0, p4, 0x493

    const/16 v1, 0x492

    if-ne v0, v1, :cond_9

    invoke-virtual {v3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v3}, LfC;->R()V

    move-object v0, p0

    move-object v1, p2

    goto :goto_6

    :cond_9
    :goto_5
    new-instance v0, Lb7;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1, p3}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v1, 0x35f59d30

    invoke-static {v1, v0, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    and-int/lit8 v0, p4, 0xe

    or-int/lit16 v0, v0, 0x180

    shr-int/lit8 p4, p4, 0x3

    and-int/lit8 p4, p4, 0x70

    or-int v4, v0, p4

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    invoke-static/range {v0 .. v5}, LU51;->b(Lte0;LCT;LwB;LXB;II)V

    :goto_6
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v2

    if-eqz v2, :cond_a

    new-instance p0, Lc7;

    move-object p2, p1

    move-object p4, p3

    move-object p1, v0

    move-object p3, v1

    invoke-direct/range {p0 .. p5}, Lc7;-><init>(Lte0;Lh11;LCT;LwB;I)V

    iput-object p0, v2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method
