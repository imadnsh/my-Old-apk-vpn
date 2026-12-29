.class public abstract LNL;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:Ltk1;

.field public static final e:Ltk1;

.field public static final f:Ltk1;

.field public static final g:F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const/16 v0, 0x30

    int-to-float v0, v0

    sput v0, LNL;->a:F

    const/16 v0, 0x38

    int-to-float v0, v0

    sput v0, LNL;->b:F

    const/16 v0, 0xc

    int-to-float v0, v0

    sput v0, LNL;->c:F

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-static {v2, v2, v0, v0, v1}, LH02;->d(FFFFI)Ltk1;

    move-result-object v1

    sput-object v1, LNL;->d:Ltk1;

    const/16 v1, 0x18

    int-to-float v1, v1

    const/16 v3, 0x10

    int-to-float v3, v3

    const/16 v4, 0x8

    invoke-static {v1, v3, v0, v2, v4}, LH02;->d(FFFFI)Ltk1;

    move-result-object v4

    sput-object v4, LNL;->e:Ltk1;

    const/4 v4, 0x2

    invoke-static {v1, v2, v0, v0, v4}, LH02;->d(FFFFI)Ltk1;

    move-result-object v0

    sput-object v0, LNL;->f:Ltk1;

    sput v3, LNL;->g:F

    return-void
.end method

.method public static final a(Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LTK;LF92;FLwB;LXB;I)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v6, p4

    move-object/from16 v8, p7

    move/from16 v9, p9

    move-object/from16 v0, p8

    check-cast v0, LfC;

    const v2, 0x59d86e5f

    invoke-virtual {v0, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v9, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v9

    goto :goto_1

    :cond_1
    move v2, v9

    :goto_1
    and-int/lit8 v3, v9, 0x30

    move-object/from16 v10, p1

    if-nez v3, :cond_3

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v9, 0x180

    if-nez v3, :cond_5

    move-object/from16 v3, p2

    invoke-virtual {v0, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v2, v4

    goto :goto_4

    :cond_5
    move-object/from16 v3, p2

    :goto_4
    and-int/lit16 v4, v9, 0xc00

    if-nez v4, :cond_7

    move-object/from16 v4, p3

    invoke-virtual {v0, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_5

    :cond_6
    const/16 v5, 0x400

    :goto_5
    or-int/2addr v2, v5

    goto :goto_6

    :cond_7
    move-object/from16 v4, p3

    :goto_6
    and-int/lit16 v5, v9, 0x6000

    if-nez v5, :cond_9

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v5, 0x4000

    goto :goto_7

    :cond_8
    const/16 v5, 0x2000

    :goto_7
    or-int/2addr v2, v5

    :cond_9
    const/high16 v5, 0x30000

    and-int/2addr v5, v9

    move-object/from16 v7, p5

    if-nez v5, :cond_b

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    const/high16 v5, 0x20000

    goto :goto_8

    :cond_a
    const/high16 v5, 0x10000

    :goto_8
    or-int/2addr v2, v5

    :cond_b
    const/high16 v5, 0x180000

    and-int/2addr v5, v9

    move/from16 v15, p6

    if-nez v5, :cond_d

    invoke-virtual {v0, v15}, LfC;->c(F)Z

    move-result v5

    if-eqz v5, :cond_c

    const/high16 v5, 0x100000

    goto :goto_9

    :cond_c
    const/high16 v5, 0x80000

    :goto_9
    or-int/2addr v2, v5

    :cond_d
    const/high16 v5, 0xc00000

    and-int/2addr v5, v9

    if-nez v5, :cond_f

    invoke-virtual {v0, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    const/high16 v5, 0x800000

    goto :goto_a

    :cond_e
    const/high16 v5, 0x400000

    :goto_a
    or-int/2addr v2, v5

    :cond_f
    move/from16 v19, v2

    const v2, 0x492493

    and-int v2, v19, v2

    const v5, 0x492492

    if-ne v2, v5, :cond_11

    invoke-virtual {v0}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_b

    :cond_10
    invoke-virtual {v0}, LfC;->R()V

    move-object v2, v0

    goto/16 :goto_d

    :cond_11
    :goto_b
    sget v2, LOL;->b:F

    const/16 v11, 0xe

    invoke-static {v1, v2, v11}, Landroidx/compose/foundation/layout/b;->o(Lh11;FI)Lh11;

    move-result-object v2

    sget-object v5, Li3;->M:Li3;

    const/4 v12, 0x0

    invoke-static {v2, v12, v5}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    iget-wide v13, v6, LTK;->a:J

    sget-object v5, LeM;->d:Lcl0;

    invoke-static {v2, v13, v14, v5}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v2

    sget-object v5, LLh;->c:LW81;

    sget-object v13, LyV0;->n:LBn;

    invoke-static {v5, v13, v0, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v12, v0, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v0, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v14, LUB;->S8:LTB;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v11, v0, LfC;->S:Z

    if-eqz v11, :cond_12

    invoke-virtual {v0, v14}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_12
    invoke-virtual {v0}, LfC;->m0()V

    :goto_c
    sget-object v11, LTB;->f:LAb;

    invoke-static {v0, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v0, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->g:LAb;

    iget-boolean v11, v0, LfC;->S:Z

    if-nez v11, :cond_13

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_14

    :cond_13
    invoke-static {v12, v0, v12, v5}, LLz;->s(ILfC;ILAb;)V

    :cond_14
    sget-object v5, LTB;->d:LAb;

    invoke-static {v0, v2, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-wide v11, v6, LTK;->b:J

    iget-wide v13, v6, LTK;->c:J

    new-instance v2, LzH;

    move-object v5, v10

    invoke-direct/range {v2 .. v7}, LzH;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LTK;LF92;)V

    const v3, -0xda65ed2

    invoke-static {v3, v2, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v16

    and-int/lit8 v2, v19, 0x70

    const v3, 0x30006

    or-int/2addr v2, v3

    const v3, 0xe000

    shr-int/lit8 v4, v19, 0x6

    and-int/2addr v3, v4

    or-int v18, v2, v3

    move-object/from16 v10, p1

    move-object/from16 v17, v0

    const/16 v0, 0xe

    invoke-static/range {v10 .. v18}, LNL;->c(Lkotlin/jvm/functions/Function2;JJFLwB;LXB;I)V

    move-object/from16 v2, v17

    shr-int/lit8 v3, v19, 0x15

    and-int/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v8, v2, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-virtual {v2, v0}, LfC;->p(Z)V

    :goto_d
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_15

    new-instance v0, LcL;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    invoke-direct/range {v0 .. v9}, LcL;-><init>(Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LTK;LF92;FLwB;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_15
    return-void
.end method

.method public static final b(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;LXB;II)V
    .locals 19

    move-object/from16 v1, p0

    move/from16 v8, p8

    move-object/from16 v0, p7

    check-cast v0, LfC;

    const v2, 0x304311b5

    invoke-virtual {v0, v2}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v8

    or-int/lit16 v3, v2, 0xb0

    and-int/lit8 v4, p9, 0x8

    if-eqz v4, :cond_2

    or-int/lit16 v3, v2, 0xcb0

    :cond_1
    move-object/from16 v2, p3

    goto :goto_2

    :cond_2
    and-int/lit16 v2, v8, 0xc00

    if-nez v2, :cond_1

    move-object/from16 v2, p3

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x800

    goto :goto_1

    :cond_3
    const/16 v5, 0x400

    :goto_1
    or-int/2addr v3, v5

    :goto_2
    and-int/lit8 v5, p9, 0x10

    if-eqz v5, :cond_5

    or-int/lit16 v3, v3, 0x6000

    :cond_4
    move-object/from16 v6, p4

    goto :goto_4

    :cond_5
    and-int/lit16 v6, v8, 0x6000

    if-nez v6, :cond_4

    move-object/from16 v6, p4

    invoke-virtual {v0, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x4000

    goto :goto_3

    :cond_6
    const/16 v7, 0x2000

    :goto_3
    or-int/2addr v3, v7

    :goto_4
    and-int/lit8 v7, p9, 0x20

    const/high16 v9, 0x30000

    if-eqz v7, :cond_8

    or-int/2addr v3, v9

    :cond_7
    move/from16 v9, p5

    goto :goto_6

    :cond_8
    and-int/2addr v9, v8

    if-nez v9, :cond_7

    move/from16 v9, p5

    invoke-virtual {v0, v9}, LfC;->g(Z)Z

    move-result v10

    if-eqz v10, :cond_9

    const/high16 v10, 0x20000

    goto :goto_5

    :cond_9
    const/high16 v10, 0x10000

    :goto_5
    or-int/2addr v3, v10

    :goto_6
    const/high16 v10, 0x80000

    or-int/2addr v3, v10

    const v10, 0x92493

    and-int/2addr v10, v3

    const v11, 0x92492

    if-ne v10, v11, :cond_b

    invoke-virtual {v0}, LfC;->A()Z

    move-result v10

    if-nez v10, :cond_a

    goto :goto_7

    :cond_a
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move-object/from16 v17, v0

    move-object v4, v2

    move-object v5, v6

    move v6, v9

    move-object/from16 v2, p1

    goto/16 :goto_c

    :cond_b
    :goto_7
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v10, v8, 0x1

    const v11, -0x380381

    const/4 v12, 0x0

    sget-object v13, LWB;->a:LZ81;

    const/4 v14, 0x1

    if-eqz v10, :cond_d

    invoke-virtual {v0}, LfC;->y()Z

    move-result v10

    if-eqz v10, :cond_c

    goto :goto_9

    :cond_c
    invoke-virtual {v0}, LfC;->R()V

    and-int/2addr v3, v11

    move-object/from16 v10, p2

    move-object/from16 v4, p6

    move v5, v3

    move v3, v9

    move-object/from16 v9, p1

    :goto_8
    move-object v11, v6

    goto :goto_a

    :cond_d
    :goto_9
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v13, :cond_e

    sget-object v10, LXK;->a:LXK;

    new-instance v10, LbL;

    invoke-direct {v10}, LbL;-><init>()V

    invoke-virtual {v0, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    check-cast v10, LbL;

    if-eqz v4, :cond_f

    new-instance v2, LdL;

    invoke-direct {v2, v1, v12}, LdL;-><init>(LPL;I)V

    const v4, -0x59b4743f

    invoke-static {v4, v2, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    :cond_f
    if-eqz v5, :cond_10

    new-instance v4, Lb7;

    const/4 v5, 0x5

    invoke-direct {v4, v5, v1, v10}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v5, -0x6a194f29

    invoke-static {v5, v4, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    move-object v6, v4

    :cond_10
    if-eqz v7, :cond_11

    move v9, v14

    :cond_11
    sget-object v4, LXK;->a:LXK;

    invoke-static {v0}, LXK;->c(LXB;)LTK;

    move-result-object v4

    and-int/2addr v3, v11

    sget-object v5, Le11;->a:Le11;

    move-object v11, v5

    move v5, v3

    move v3, v9

    move-object v9, v11

    goto :goto_8

    :goto_a
    invoke-virtual {v0}, LfC;->q()V

    invoke-static {v0}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v6

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v7, :cond_12

    if-ne v15, v13, :cond_13

    :cond_12
    new-instance v15, Lht;

    invoke-direct {v15, v6}, Lht;-><init>(Ljava/util/Locale;)V

    invoke-virtual {v0, v15}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    check-cast v15, Lgt;

    const v6, 0xf3bf580

    invoke-virtual {v0, v6}, LfC;->Y(I)V

    if-eqz v3, :cond_14

    new-instance v6, LdL;

    invoke-direct {v6, v1, v14}, LdL;-><init>(LPL;I)V

    const v7, 0x76266147

    invoke-static {v7, v6, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v6

    goto :goto_b

    :cond_14
    const/4 v6, 0x0

    :goto_b
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    sget v7, LOL;->r:I

    invoke-static {v0, v7}, Lsh2;->a(LXB;I)LF92;

    move-result-object v14

    move-object v7, v15

    sget v15, LOL;->f:F

    new-instance v12, LCH;

    const/4 v13, 0x1

    move-object/from16 p2, v1

    move-object/from16 p5, v4

    move-object/from16 p3, v7

    move-object/from16 p4, v10

    move-object/from16 p1, v12

    move/from16 p6, v13

    invoke-direct/range {p1 .. p6}, LCH;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v4, p1

    move-object/from16 v1, p4

    move-object/from16 v13, p5

    const v7, -0x6db7473a

    invoke-static {v7, v4, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v16

    shr-int/lit8 v4, v5, 0x6

    and-int/lit8 v5, v4, 0x70

    const v7, 0xd80006

    or-int/2addr v5, v7

    and-int/lit16 v4, v4, 0x380

    or-int v18, v5, v4

    move-object/from16 v17, v0

    move-object v10, v2

    move-object v12, v6

    invoke-static/range {v9 .. v18}, LNL;->a(Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LTK;LF92;FLwB;LXB;I)V

    move v6, v3

    move-object v2, v9

    move-object v4, v10

    move-object v5, v11

    move-object v7, v13

    move-object v3, v1

    :goto_c
    invoke-virtual/range {v17 .. v17}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_15

    new-instance v0, LQr;

    move-object/from16 v1, p0

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LQr;-><init>(LPL;Lh11;LbL;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLTK;II)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_15
    return-void
.end method

.method public static final c(Lkotlin/jvm/functions/Function2;JJFLwB;LXB;I)V
    .locals 16

    move-object/from16 v1, p0

    move-wide/from16 v4, p3

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p8

    move-object/from16 v13, p7

    check-cast v13, LfC;

    const v0, -0x3b5e5457

    invoke-virtual {v13, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    sget-object v2, Le11;->a:Le11;

    if-nez v0, :cond_1

    invoke-virtual {v13, v2}, LfC;->f(Ljava/lang/Object;)Z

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
    and-int/lit8 v3, v8, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v13, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v8, 0x180

    move-wide/from16 v9, p1

    if-nez v3, :cond_5

    invoke-virtual {v13, v9, v10}, LfC;->e(J)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    and-int/lit16 v3, v8, 0xc00

    if-nez v3, :cond_7

    invoke-virtual {v13, v4, v5}, LfC;->e(J)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v0, v3

    :cond_7
    and-int/lit16 v3, v8, 0x6000

    if-nez v3, :cond_9

    invoke-virtual {v13, v6}, LfC;->c(F)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v0, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v8

    if-nez v3, :cond_b

    invoke-virtual {v13, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v0, v3

    :cond_b
    const v3, 0x12493

    and-int/2addr v3, v0

    const v11, 0x12492

    if-ne v3, v11, :cond_d

    invoke-virtual {v13}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual {v13}, LfC;->R()V

    goto/16 :goto_a

    :cond_d
    :goto_7
    const/4 v3, 0x1

    if-eqz v1, :cond_e

    const/4 v11, 0x0

    invoke-static {v11, v6, v3}, Landroidx/compose/foundation/layout/b;->b(FFI)Lh11;

    move-result-object v11

    goto :goto_8

    :cond_e
    move-object v11, v2

    :goto_8
    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v2, v12}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    invoke-interface {v2, v11}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    sget-object v11, LLh;->f:LHh;

    sget-object v12, LyV0;->n:LBn;

    const/4 v14, 0x6

    invoke-static {v11, v12, v13, v14}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v11

    iget-wide v14, v13, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v14

    invoke-static {v13, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v3, v13, LfC;->S:Z

    if-eqz v3, :cond_f

    invoke-virtual {v13, v15}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_f
    invoke-virtual {v13}, LfC;->m0()V

    :goto_9
    sget-object v3, LTB;->f:LAb;

    invoke-static {v13, v11, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v13, v14, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v11, v13, LfC;->S:Z

    if-nez v11, :cond_10

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v11, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_11

    :cond_10
    invoke-static {v12, v13, v12, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_11
    sget-object v3, LTB;->d:LAb;

    invoke-static {v13, v2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v2, 0x236cb056

    invoke-virtual {v13, v2}, LfC;->Y(I)V

    if-eqz v1, :cond_12

    sget v2, LOL;->t:I

    invoke-static {v13, v2}, Lsh2;->a(LXB;I)LF92;

    move-result-object v11

    new-instance v2, LR6;

    const/4 v3, 0x3

    invoke-direct {v2, v1, v3}, LR6;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v3, 0x73691ce2

    invoke-static {v3, v2, v13}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v12

    shr-int/lit8 v2, v0, 0x6

    and-int/lit8 v2, v2, 0xe

    or-int/lit16 v14, v2, 0x180

    invoke-static/range {v9 .. v14}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :cond_12
    const/4 v2, 0x0

    invoke-virtual {v13, v2}, LfC;->p(Z)V

    sget-object v2, LIE;->a:LYC;

    new-instance v3, Lzz;

    invoke-direct {v3, v4, v5}, Lzz;-><init>(J)V

    invoke-virtual {v2, v3}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    shr-int/lit8 v0, v0, 0xc

    and-int/lit8 v0, v0, 0x70

    const/16 v3, 0x8

    or-int/2addr v0, v3

    invoke-static {v2, v7, v13, v0}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v0, 0x1

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    :goto_a
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_13

    new-instance v0, LmL;

    move-wide/from16 v2, p1

    invoke-direct/range {v0 .. v8}, LmL;-><init>(Lkotlin/jvm/functions/Function2;JJFLwB;I)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_13
    return-void
.end method

.method public static final d(ZLte0;ZZZLjava/lang/String;LTK;LwB;LXB;I)V
    .locals 18

    move/from16 v0, p0

    move/from16 v14, p2

    move/from16 v3, p3

    move/from16 v15, p4

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    move-object/from16 v11, p8

    check-cast v11, LfC;

    const v4, -0x5584f905

    invoke-virtual {v11, v4}, LfC;->a0(I)LfC;

    invoke-virtual {v11, v0}, LfC;->g(Z)Z

    move-result v4

    if-eqz v4, :cond_0

    const/16 v4, 0x20

    goto :goto_0

    :cond_0
    const/16 v4, 0x10

    :goto_0
    or-int v4, p9, v4

    move-object/from16 v5, p1

    invoke-virtual {v11, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/16 v6, 0x100

    goto :goto_1

    :cond_1
    const/16 v6, 0x80

    :goto_1
    or-int/2addr v4, v6

    invoke-virtual {v11, v14}, LfC;->g(Z)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x800

    goto :goto_2

    :cond_2
    const/16 v6, 0x400

    :goto_2
    or-int/2addr v4, v6

    invoke-virtual {v11, v3}, LfC;->g(Z)Z

    move-result v6

    if-eqz v6, :cond_3

    const/16 v6, 0x4000

    goto :goto_3

    :cond_3
    const/16 v6, 0x2000

    :goto_3
    or-int/2addr v4, v6

    invoke-virtual {v11, v15}, LfC;->g(Z)Z

    move-result v6

    if-eqz v6, :cond_4

    const/high16 v6, 0x20000

    goto :goto_4

    :cond_4
    const/high16 v6, 0x10000

    :goto_4
    or-int/2addr v4, v6

    const/4 v6, 0x0

    invoke-virtual {v11, v6}, LfC;->g(Z)Z

    move-result v7

    if-eqz v7, :cond_5

    const/high16 v7, 0x100000

    goto :goto_5

    :cond_5
    const/high16 v7, 0x80000

    :goto_5
    or-int/2addr v4, v7

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    const/high16 v8, 0x800000

    if-eqz v7, :cond_6

    move v7, v8

    goto :goto_6

    :cond_6
    const/high16 v7, 0x400000

    :goto_6
    or-int/2addr v4, v7

    invoke-virtual {v11, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    const/high16 v7, 0x4000000

    goto :goto_7

    :cond_7
    const/high16 v7, 0x2000000

    :goto_7
    or-int/2addr v4, v7

    const v7, 0x12492493

    and-int/2addr v7, v4

    const v9, 0x12492492

    if-ne v7, v9, :cond_9

    invoke-virtual {v11}, LfC;->A()Z

    move-result v7

    if-nez v7, :cond_8

    goto :goto_8

    :cond_8
    invoke-virtual {v11}, LfC;->R()V

    goto/16 :goto_e

    :cond_9
    :goto_8
    const/high16 v7, 0x1c00000

    and-int/2addr v7, v4

    const/4 v9, 0x1

    if-ne v7, v8, :cond_a

    move v7, v9

    goto :goto_9

    :cond_a
    move v7, v6

    :goto_9
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_b

    sget-object v7, LWB;->a:LZ81;

    if-ne v8, v7, :cond_c

    :cond_b
    new-instance v8, La7;

    const/4 v7, 0x3

    invoke-direct {v8, v1, v7}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v11, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v8, Lkotlin/jvm/functions/Function1;

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v9, v8}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v7

    sget v8, LOL;->j:I

    invoke-static {v11, v8}, LgT1;->a(LXB;I)LAS1;

    move-result-object v8

    shr-int/lit8 v4, v4, 0x3

    if-eqz v0, :cond_e

    if-eqz v3, :cond_d

    iget-wide v9, v2, LTK;->r:J

    goto :goto_a

    :cond_d
    iget-wide v9, v2, LTK;->s:J

    goto :goto_a

    :cond_e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-wide v9, Lzz;->f:J

    :goto_a
    const/16 v12, 0x64

    const/4 v13, 0x0

    const/4 v6, 0x6

    if-eqz v14, :cond_f

    const v0, -0xcf4b2cd

    invoke-virtual {v11, v0}, LfC;->Y(I)V

    const/4 v0, 0x0

    invoke-static {v12, v0, v13, v6}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v9, v10, v1, v11, v0}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v1

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    goto :goto_b

    :cond_f
    const/4 v0, 0x0

    const v1, -0xcf2f0d1    # -1.117587E31f

    invoke-virtual {v11, v1}, LfC;->Y(I)V

    new-instance v1, Lzz;

    invoke-direct {v1, v9, v10}, Lzz;-><init>(J)V

    invoke-static {v1, v11}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v1

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    :goto_b
    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    iget-wide v9, v2, LTK;->o:J

    if-eqz p0, :cond_11

    if-eqz v3, :cond_11

    iget-wide v9, v2, LTK;->p:J

    :cond_10
    :goto_c
    move-wide/from16 v16, v0

    goto :goto_d

    :cond_11
    if-eqz p0, :cond_12

    if-nez v3, :cond_12

    iget-wide v9, v2, LTK;->q:J

    goto :goto_c

    :cond_12
    if-eqz v15, :cond_13

    iget-wide v9, v2, LTK;->t:J

    goto :goto_c

    :cond_13
    if-eqz v3, :cond_10

    iget-wide v9, v2, LTK;->n:J

    goto :goto_c

    :goto_d
    const v0, -0x315df623

    invoke-virtual {v11, v0}, LfC;->Y(I)V

    const/4 v0, 0x0

    invoke-static {v12, v0, v13, v6}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v9, v10, v1, v11, v0}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v1

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    if-eqz v15, :cond_14

    if-nez p0, :cond_14

    sget v6, LOL;->e:F

    iget-wide v9, v2, LTK;->u:J

    new-instance v13, LFp;

    new-instance v12, LAX1;

    invoke-direct {v12, v9, v10}, LAX1;-><init>(J)V

    invoke-direct {v13, v6, v12}, LFp;-><init>(FLAX1;)V

    :cond_14
    move-object v9, v13

    new-instance v6, LnL;

    const/4 v10, 0x0

    move-object/from16 v12, p7

    invoke-direct {v6, v12, v10}, LnL;-><init>(LwB;I)V

    const v10, -0x791a83db

    invoke-static {v10, v6, v11}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v10

    and-int/lit16 v4, v4, 0x1c7e

    const/16 v13, 0x580

    move v12, v4

    move-object v2, v7

    move-object v4, v8

    move-wide v7, v0

    move-object v1, v5

    move-wide/from16 v5, v16

    move/from16 v0, p0

    invoke-static/range {v0 .. v13}, LG32;->b(ZLte0;Lh11;ZLAS1;JJLFp;LwB;LXB;II)V

    :goto_e
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_15

    new-instance v0, LoL;

    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p9

    move v3, v14

    move v5, v15

    invoke-direct/range {v0 .. v9}, LoL;-><init>(ZLte0;ZZZLjava/lang/String;LTK;LwB;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_15
    return-void
.end method

.method public static final e(Lh11;ILkotlin/jvm/functions/Function1;LXB;I)V
    .locals 9

    move-object v5, p3

    check-cast v5, LfC;

    const p3, 0x53146763

    invoke-virtual {v5, p3}, LfC;->a0(I)LfC;

    invoke-virtual {v5, p1}, LfC;->d(I)Z

    move-result p3

    if-eqz p3, :cond_0

    const/16 p3, 0x20

    goto :goto_0

    :cond_0
    const/16 p3, 0x10

    :goto_0
    or-int/2addr p3, p4

    invoke-virtual {v5, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x100

    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    const/16 v0, 0x80

    :goto_1
    or-int/2addr p3, v0

    and-int/lit16 v0, p3, 0x93

    const/16 v2, 0x92

    if-ne v0, v2, :cond_3

    invoke-virtual {v5}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v5}, LfC;->R()V

    move-object v1, p0

    goto :goto_5

    :cond_3
    :goto_2
    sget-object v0, LWB;->a:LZ81;

    const/4 v2, 0x1

    const/4 v8, 0x0

    if-nez p1, :cond_7

    const v3, -0x1882b5bc

    invoke-virtual {v5, v3}, LfC;->Y(I)V

    and-int/lit16 p3, p3, 0x380

    if-ne p3, v1, :cond_4

    goto :goto_3

    :cond_4
    move v2, v8

    :goto_3
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object p3

    if-nez v2, :cond_5

    if-ne p3, v0, :cond_6

    :cond_5
    new-instance p3, LpL;

    const/4 v0, 0x0

    invoke-direct {p3, p2, v0}, LpL;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v5, p3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    move-object v0, p3

    check-cast v0, Lte0;

    sget-object v4, LAB;->a:LwB;

    const v6, 0x30030

    const/16 v7, 0x1c

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v0 .. v7}, Lgw2;->c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V

    invoke-virtual {v5, v8}, LfC;->p(Z)V

    goto :goto_5

    :cond_7
    const v3, -0x187e6825

    invoke-virtual {v5, v3}, LfC;->Y(I)V

    and-int/lit16 p3, p3, 0x380

    if-ne p3, v1, :cond_8

    goto :goto_4

    :cond_8
    move v2, v8

    :goto_4
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object p3

    if-nez v2, :cond_9

    if-ne p3, v0, :cond_a

    :cond_9
    new-instance p3, LpL;

    const/4 v0, 0x1

    invoke-direct {p3, p2, v0}, LpL;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v5, p3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    move-object v0, p3

    check-cast v0, Lte0;

    sget-object v4, LAB;->b:LwB;

    const v6, 0x30030

    const/16 v7, 0x1c

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v0 .. v7}, Lgw2;->c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V

    invoke-virtual {v5, v8}, LfC;->p(Z)V

    :goto_5
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object p0

    if-eqz p0, :cond_b

    new-instance p3, LVK;

    invoke-direct {p3, v1, p1, p2, p4}, LVK;-><init>(Lh11;ILkotlin/jvm/functions/Function1;I)V

    iput-object p3, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final f(LxM0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v3, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v11, p10

    move-object/from16 v12, p9

    check-cast v12, LfC;

    const v0, -0x76e59735

    invoke-virtual {v12, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v11, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v11

    goto :goto_1

    :cond_1
    move v0, v11

    :goto_1
    and-int/lit8 v2, v11, 0x30

    if-nez v2, :cond_3

    move-object/from16 v2, p1

    invoke-virtual {v12, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v0, v4

    goto :goto_3

    :cond_3
    move-object/from16 v2, p1

    :goto_3
    and-int/lit16 v4, v11, 0x180

    move-object/from16 v5, p2

    if-nez v4, :cond_5

    invoke-virtual {v12, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_4

    :cond_4
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v0, v4

    :cond_5
    and-int/lit16 v4, v11, 0xc00

    move-object/from16 v15, p3

    if-nez v4, :cond_7

    invoke-virtual {v12, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_5

    :cond_6
    const/16 v4, 0x400

    :goto_5
    or-int/2addr v0, v4

    :cond_7
    and-int/lit16 v4, v11, 0x6000

    if-nez v4, :cond_9

    invoke-virtual {v12, v3}, LfC;->h(Ljava/lang/Object;)Z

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

    and-int/2addr v4, v11

    if-nez v4, :cond_b

    invoke-virtual {v12, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/high16 v4, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v4, 0x10000

    :goto_7
    or-int/2addr v0, v4

    :cond_b
    const/high16 v4, 0x180000

    and-int/2addr v4, v11

    if-nez v4, :cond_e

    const/high16 v4, 0x200000

    and-int/2addr v4, v11

    if-nez v4, :cond_c

    invoke-virtual {v12, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_8

    :cond_c
    invoke-virtual {v12, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    :goto_8
    if-eqz v4, :cond_d

    const/high16 v4, 0x100000

    goto :goto_9

    :cond_d
    const/high16 v4, 0x80000

    :goto_9
    or-int/2addr v0, v4

    :cond_e
    const/high16 v4, 0xc00000

    and-int/2addr v4, v11

    move-object/from16 v8, p7

    if-nez v4, :cond_10

    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    const/high16 v4, 0x800000

    goto :goto_a

    :cond_f
    const/high16 v4, 0x400000

    :goto_a
    or-int/2addr v0, v4

    :cond_10
    const/high16 v4, 0x6000000

    and-int/2addr v4, v11

    move-object/from16 v9, p8

    if-nez v4, :cond_12

    invoke-virtual {v12, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    const/high16 v4, 0x4000000

    goto :goto_b

    :cond_11
    const/high16 v4, 0x2000000

    :goto_b
    or-int/2addr v0, v4

    :cond_12
    const v4, 0x2492493

    and-int/2addr v4, v0

    const v10, 0x2492492

    if-ne v4, v10, :cond_14

    invoke-virtual {v12}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_13

    goto :goto_c

    :cond_13
    invoke-virtual {v12}, LfC;->R()V

    goto/16 :goto_11

    :cond_14
    :goto_c
    invoke-virtual {v3}, Lgt;->b()Let;

    move-result-object v4

    invoke-virtual {v12, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    sget-object v13, LWB;->a:LZ81;

    const/4 v11, 0x1

    if-nez v10, :cond_15

    if-ne v14, v13, :cond_16

    :cond_15
    iget v10, v6, Lzx0;->a:I

    move-object v14, v3

    check-cast v14, Lht;

    invoke-static {v10, v11, v11}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    move-result-object v10

    invoke-virtual {v14, v10}, Lht;->d(Ljava/time/LocalDate;)Ljt;

    move-result-object v14

    invoke-virtual {v12, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v14, Ljt;

    sget v10, LOL;->k:I

    invoke-static {v12, v10}, Lsh2;->a(LXB;I)LF92;

    move-result-object v10

    move/from16 v16, v0

    new-instance v0, LtL;

    move-object v11, v10

    move-object v10, v9

    move-object v9, v8

    move-object v8, v7

    move-object v7, v2

    move-object v2, v6

    move-object v6, v4

    move-object v4, v14

    move/from16 v14, v16

    invoke-direct/range {v0 .. v10}, LtL;-><init>(LxM0;LBx0;Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V

    move-object v6, v2

    const v1, 0x59a68b7a

    invoke-static {v1, v0, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v11, v0, v12, v1}, LV82;->a(LF92;LwB;LXB;I)V

    and-int/lit8 v0, v14, 0xe

    const/4 v1, 0x0

    const/4 v2, 0x4

    if-ne v0, v2, :cond_17

    const/4 v0, 0x1

    goto :goto_d

    :cond_17
    move v0, v1

    :goto_d
    and-int/lit16 v2, v14, 0x1c00

    const/16 v4, 0x800

    if-ne v2, v4, :cond_18

    const/4 v11, 0x1

    goto :goto_e

    :cond_18
    move v11, v1

    :goto_e
    or-int/2addr v0, v11

    invoke-virtual {v12, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1a

    if-ne v1, v13, :cond_19

    goto :goto_f

    :cond_19
    move-object v0, v1

    move-object/from16 v1, p0

    goto :goto_10

    :cond_1a
    :goto_f
    new-instance v0, LuL;

    const/4 v5, 0x0

    move-object/from16 v1, p0

    move-object v4, v6

    move-object v2, v15

    invoke-direct/range {v0 .. v5}, LuL;-><init>(LxM0;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LyF;)V

    invoke-virtual {v12, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_10
    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {v12, v1, v0}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :goto_11
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v11

    if-eqz v11, :cond_1b

    new-instance v0, LvL;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, LvL;-><init>(LxM0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1b
    return-void
.end method

.method public static final g(Ljt;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;LbL;LjP1;LTK;LXB;I)V
    .locals 28

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v0, p8

    check-cast v0, LfC;

    const v8, -0x72041855

    invoke-virtual {v0, v8}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int v8, p9, v8

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    const/16 v9, 0x20

    goto :goto_1

    :cond_1
    const/16 v9, 0x10

    :goto_1
    or-int/2addr v8, v9

    invoke-virtual {v0, v3, v4}, LfC;->e(J)Z

    move-result v9

    if-eqz v9, :cond_2

    const/16 v9, 0x100

    goto :goto_2

    :cond_2
    const/16 v9, 0x80

    :goto_2
    or-int/2addr v8, v9

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    const/16 v9, 0x800

    goto :goto_3

    :cond_3
    const/16 v9, 0x400

    :goto_3
    or-int/2addr v8, v9

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/high16 v9, 0x100000

    goto :goto_4

    :cond_4
    const/high16 v9, 0x80000

    :goto_4
    or-int/2addr v8, v9

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    const/high16 v9, 0x800000

    goto :goto_5

    :cond_5
    const/high16 v9, 0x400000

    :goto_5
    or-int/2addr v8, v9

    move-object/from16 v14, p7

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    const/high16 v9, 0x4000000

    goto :goto_6

    :cond_6
    const/high16 v9, 0x2000000

    :goto_6
    or-int v18, v8, v9

    const v8, 0x2492493

    and-int v8, v18, v8

    const v9, 0x2492492

    if-ne v8, v9, :cond_8

    invoke-virtual {v0}, LfC;->A()Z

    move-result v8

    if-nez v8, :cond_7

    goto :goto_7

    :cond_7
    invoke-virtual {v0}, LfC;->R()V

    move-object v8, v0

    goto/16 :goto_15

    :cond_8
    :goto_7
    const v8, 0x6c90de63

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    const/4 v8, 0x0

    invoke-virtual {v0, v8}, LfC;->p(Z)V

    invoke-static {v0}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v9

    const/4 v12, 0x6

    int-to-float v13, v12

    sget v15, LNL;->a:F

    mul-float/2addr v13, v15

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v13}, Landroidx/compose/foundation/layout/b;->h(Lh11;F)Lh11;

    move-result-object v13

    invoke-interface {v13, v11}, Lh11;->then(Lh11;)Lh11;

    move-result-object v13

    sget-object v10, LLh;->e:LHh;

    sget-object v8, LyV0;->n:LBn;

    invoke-static {v10, v8, v0, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v8

    move-object/from16 v19, v13

    iget-wide v12, v0, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v13

    move-object/from16 v10, v19

    invoke-static {v0, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    sget-object v19, LUB;->S8:LTB;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v4, v0, LfC;->S:Z

    if-eqz v4, :cond_9

    invoke-virtual {v0, v3}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_9
    invoke-virtual {v0}, LfC;->m0()V

    :goto_8
    sget-object v3, LTB;->f:LAb;

    invoke-static {v0, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v0, v13, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v4, v0, LfC;->S:Z

    if-nez v4, :cond_a

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    :cond_a
    invoke-static {v12, v0, v12, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_b
    sget-object v3, LTB;->d:LAb;

    invoke-static {v0, v10, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v3, -0x269779dc

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_9
    const/4 v10, 0x6

    if-ge v4, v10, :cond_21

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v11, v12}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v12

    sget-object v13, LLh;->e:LHh;

    sget-object v10, LyV0;->l:LCn;

    const/16 v8, 0x36

    invoke-static {v13, v10, v0, v8}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v8

    move v10, v3

    move/from16 v21, v4

    iget-wide v3, v0, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {v0, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v5, v0, LfC;->S:Z

    if-eqz v5, :cond_c

    invoke-virtual {v0, v13}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_c
    invoke-virtual {v0}, LfC;->m0()V

    :goto_a
    sget-object v5, LTB;->f:LAb;

    invoke-static {v0, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v0, v4, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->g:LAb;

    iget-boolean v5, v0, LfC;->S:Z

    if-nez v5, :cond_d

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v5, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    :cond_d
    invoke-static {v3, v0, v3, v4}, LLz;->s(ILfC;ILAb;)V

    :cond_e
    sget-object v3, LTB;->d:LAb;

    invoke-static {v0, v12, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v3, -0x544d0c7

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    move v3, v10

    const/4 v4, 0x0

    :goto_b
    const/4 v5, 0x7

    if-ge v4, v5, :cond_20

    iget v5, v1, Ljt;->d:I

    if-lt v3, v5, :cond_f

    iget v8, v1, Ljt;->c:I

    add-int/2addr v5, v8

    if-lt v3, v5, :cond_10

    :cond_f
    move-object v8, v0

    move/from16 v22, v3

    move/from16 v23, v4

    move-object/from16 v26, v9

    move-object v0, v11

    move v2, v15

    const/16 v3, 0x20

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/high16 v6, 0x800000

    const/16 v20, 0x6

    goto/16 :goto_13

    :cond_10
    const v5, 0x5cb5139f

    invoke-virtual {v0, v5}, LfC;->Y(I)V

    iget v5, v1, Ljt;->d:I

    sub-int v5, v3, v5

    iget-wide v12, v1, Ljt;->e:J

    move/from16 v22, v3

    move/from16 v23, v4

    int-to-long v3, v5

    const-wide/32 v24, 0x5265c00

    mul-long v3, v3, v24

    add-long/2addr v3, v12

    cmp-long v8, v3, p2

    if-nez v8, :cond_11

    const/4 v12, 0x1

    goto :goto_c

    :cond_11
    const/4 v12, 0x0

    :goto_c
    if-nez p4, :cond_12

    goto :goto_d

    :cond_12
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Long;->longValue()J

    move-result-wide v24

    cmp-long v8, v3, v24

    if-nez v8, :cond_13

    const/4 v8, 0x1

    goto :goto_e

    :cond_13
    :goto_d
    const/4 v8, 0x0

    :goto_e
    const v10, -0x54447bc

    invoke-virtual {v0, v10}, LfC;->Y(I)V

    const/4 v10, 0x0

    invoke-virtual {v0, v10}, LfC;->p(Z)V

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v24, v8

    const v8, -0x269b9635

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    invoke-virtual {v0, v10}, LfC;->p(Z)V

    const v8, -0x269b60a9

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    const-string v8, ", "

    if-eqz v12, :cond_15

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_14

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_14
    const v10, 0x7f13016a

    invoke-static {v0, v10}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_15
    const/4 v10, 0x0

    invoke-virtual {v0, v10}, LfC;->p(Z)V

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->length()I

    move-result v17

    if-nez v17, :cond_16

    const/4 v13, 0x0

    goto :goto_f

    :cond_16
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    :goto_f
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    move-object/from16 v25, v11

    const/4 v11, 0x1

    invoke-virtual {v6, v10, v9, v11}, LbL;->a(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_17

    const-string v10, ""

    :cond_17
    and-int/lit8 v11, v18, 0x70

    const/16 v6, 0x20

    if-ne v11, v6, :cond_18

    const/4 v11, 0x1

    goto :goto_10

    :cond_18
    const/4 v11, 0x0

    :goto_10
    invoke-virtual {v0, v3, v4}, LfC;->e(J)Z

    move-result v16

    or-int v11, v11, v16

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v26, v9

    sget-object v9, LWB;->a:LZ81;

    if-nez v11, :cond_19

    if-ne v6, v9, :cond_1a

    :cond_19
    new-instance v6, LwL;

    invoke-direct {v6, v2, v3, v4}, LwL;-><init>(Lkotlin/jvm/functions/Function1;J)V

    invoke-virtual {v0, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v6, Lte0;

    invoke-virtual {v0, v3, v4}, LfC;->e(J)Z

    move-result v11

    const/high16 v27, 0x1c00000

    and-int v2, v18, v27

    move-object/from16 v27, v6

    const/high16 v6, 0x800000

    if-ne v2, v6, :cond_1b

    const/4 v2, 0x1

    goto :goto_11

    :cond_1b
    const/4 v2, 0x0

    :goto_11
    or-int/2addr v2, v11

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v2, :cond_1c

    if-ne v11, v9, :cond_1e

    :cond_1c
    iget v2, v1, Ljt;->a:I

    invoke-interface {v7, v2}, LjP1;->isSelectableYear(I)Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-interface {v7, v3, v4}, LjP1;->isSelectableDate(J)Z

    move-result v2

    if-eqz v2, :cond_1d

    const/4 v2, 0x1

    goto :goto_12

    :cond_1d
    const/4 v2, 0x0

    :goto_12
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v0, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-eqz v13, :cond_1f

    invoke-static {v13, v8, v10}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    :cond_1f
    move-object v13, v10

    new-instance v2, LxL;

    invoke-direct {v2, v5}, LxL;-><init>(I)V

    const v3, -0x7ce9f1df

    invoke-static {v3, v2, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/high16 v3, 0xe000000

    and-int v3, v18, v3

    const v4, 0x30000006

    or-int/2addr v3, v4

    move/from16 v10, v24

    move v4, v15

    move-object v15, v2

    move v2, v4

    move-object/from16 v16, v0

    move/from16 v17, v3

    move/from16 v8, v24

    move-object/from16 v0, v25

    move-object/from16 v9, v27

    const/16 v3, 0x20

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/16 v20, 0x6

    invoke-static/range {v8 .. v17}, LNL;->d(ZLte0;ZZZLjava/lang/String;LTK;LwB;LXB;I)V

    move-object/from16 v8, v16

    invoke-virtual {v8, v5}, LfC;->p(Z)V

    goto :goto_14

    :goto_13
    const v9, 0x5cad3996

    invoke-virtual {v8, v9}, LfC;->Y(I)V

    invoke-static {v0, v2, v2}, Landroidx/compose/foundation/layout/b;->i(Lh11;FF)Lh11;

    move-result-object v9

    invoke-static {v8, v9}, LGz0;->q(LXB;Lh11;)V

    invoke-virtual {v8, v5}, LfC;->p(Z)V

    :goto_14
    add-int/lit8 v9, v22, 0x1

    add-int/lit8 v10, v23, 0x1

    move-object/from16 v6, p5

    move-object/from16 v14, p7

    move-object v11, v0

    move v15, v2

    move-object v0, v8

    move v3, v9

    move v4, v10

    move-object/from16 v9, v26

    move-object/from16 v2, p1

    goto/16 :goto_b

    :cond_20
    move-object v8, v0

    move/from16 v22, v3

    move-object/from16 v26, v9

    move-object v0, v11

    move v2, v15

    const/16 v3, 0x20

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/high16 v6, 0x800000

    const/16 v20, 0x6

    invoke-virtual {v8, v5}, LfC;->p(Z)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    add-int/lit8 v4, v21, 0x1

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v14, p7

    move-object v0, v8

    move/from16 v3, v22

    move-object/from16 v2, p1

    goto/16 :goto_9

    :cond_21
    move-object v8, v0

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v8, v5}, LfC;->p(Z)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    :goto_15
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_22

    new-instance v0, LyL;

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v8, p7

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LyL;-><init>(Ljt;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;LbL;LjP1;LTK;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_22
    return-void
.end method

.method public static final h(Lh11;ZZZLjava/lang/String;Lte0;Lte0;Lte0;LTK;LXB;I)V
    .locals 17

    move-object/from16 v1, p0

    move/from16 v4, p3

    move-object/from16 v0, p8

    move/from16 v10, p10

    move-object/from16 v11, p9

    check-cast v11, LfC;

    const v2, -0x2e21392a

    invoke-virtual {v11, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v10, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v10

    goto :goto_1

    :cond_1
    move v2, v10

    :goto_1
    and-int/lit8 v3, v10, 0x30

    move/from16 v9, p1

    if-nez v3, :cond_3

    invoke-virtual {v11, v9}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v10, 0x180

    move/from16 v7, p2

    if-nez v3, :cond_5

    invoke-virtual {v11, v7}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v3, v10, 0xc00

    if-nez v3, :cond_7

    invoke-virtual {v11, v4}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v10, 0x6000

    move-object/from16 v5, p4

    if-nez v3, :cond_9

    invoke-virtual {v11, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v2, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v10

    move-object/from16 v6, p5

    if-nez v3, :cond_b

    invoke-virtual {v11, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v2, v3

    :cond_b
    const/high16 v3, 0x180000

    and-int/2addr v3, v10

    if-nez v3, :cond_d

    move-object/from16 v3, p6

    invoke-virtual {v11, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_c

    const/high16 v8, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v8, 0x80000

    :goto_7
    or-int/2addr v2, v8

    goto :goto_8

    :cond_d
    move-object/from16 v3, p6

    :goto_8
    const/high16 v8, 0xc00000

    and-int/2addr v8, v10

    if-nez v8, :cond_f

    move-object/from16 v8, p7

    invoke-virtual {v11, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    const/high16 v12, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v12, 0x400000

    :goto_9
    or-int/2addr v2, v12

    goto :goto_a

    :cond_f
    move-object/from16 v8, p7

    :goto_a
    const/high16 v12, 0x6000000

    and-int/2addr v12, v10

    if-nez v12, :cond_11

    invoke-virtual {v11, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_10

    const/high16 v12, 0x4000000

    goto :goto_b

    :cond_10
    const/high16 v12, 0x2000000

    :goto_b
    or-int/2addr v2, v12

    :cond_11
    const v12, 0x2492493

    and-int/2addr v2, v12

    const v12, 0x2492492

    if-ne v2, v12, :cond_13

    invoke-virtual {v11}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_c

    :cond_12
    invoke-virtual {v11}, LfC;->R()V

    goto/16 :goto_f

    :cond_13
    :goto_c
    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    sget v12, LNL;->b:F

    invoke-static {v2, v12}, Landroidx/compose/foundation/layout/b;->h(Lh11;F)Lh11;

    move-result-object v2

    if-eqz v4, :cond_14

    sget-object v12, LLh;->a:LV81;

    goto :goto_d

    :cond_14
    sget-object v12, LLh;->f:LHh;

    :goto_d
    sget-object v13, LyV0;->l:LCn;

    const/16 v14, 0x30

    invoke-static {v12, v13, v11, v14}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v12

    iget-wide v13, v11, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v14

    invoke-static {v11, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v1, v11, LfC;->S:Z

    if-eqz v1, :cond_15

    invoke-virtual {v11, v15}, LfC;->k(Lte0;)V

    goto :goto_e

    :cond_15
    invoke-virtual {v11}, LfC;->m0()V

    :goto_e
    sget-object v1, LTB;->f:LAb;

    invoke-static {v11, v12, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {v11, v14, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->g:LAb;

    iget-boolean v12, v11, LfC;->S:Z

    if-nez v12, :cond_16

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_17

    :cond_16
    invoke-static {v13, v11, v13, v1}, LLz;->s(ILfC;ILAb;)V

    :cond_17
    sget-object v1, LTB;->d:LAb;

    invoke-static {v11, v2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LIE;->a:LYC;

    iget-wide v12, v0, LTK;->f:J

    new-instance v2, Lzz;

    invoke-direct {v2, v12, v13}, Lzz;-><init>(J)V

    invoke-virtual {v1, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    new-instance v2, LzL;

    move-object/from16 v16, v6

    move-object v6, v3

    move-object v3, v8

    move-object/from16 v8, v16

    invoke-direct/range {v2 .. v9}, LzL;-><init>(Lte0;ZLjava/lang/String;Lte0;ZLte0;Z)V

    const v3, -0x39633dce

    invoke-static {v3, v2, v11}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v3, 0x38

    invoke-static {v1, v2, v11, v3}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v1, 0x1

    invoke-virtual {v11, v1}, LfC;->p(Z)V

    :goto_f
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v11

    if-eqz v11, :cond_18

    new-instance v0, LAL;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v10}, LAL;-><init>(Lh11;ZZZLjava/lang/String;Lte0;Lte0;Lte0;LTK;I)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_18
    return-void
.end method

.method public static final i(LTK;Lgt;LXB;I)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, LfC;

    const v4, -0x6e3c9a2f

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v2, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v2

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    and-int/lit8 v5, v2, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit8 v4, v4, 0x13

    const/16 v5, 0x12

    if-ne v4, v5, :cond_5

    invoke-virtual {v3}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v3}, LfC;->R()V

    goto/16 :goto_9

    :cond_5
    :goto_3
    move-object v4, v1

    check-cast v4, Lht;

    iget v5, v4, Lht;->b:I

    iget-object v4, v4, Lht;->c:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const/4 v7, 0x1

    sub-int/2addr v5, v7

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v8

    move v9, v5

    :goto_4
    if-ge v9, v8, :cond_6

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_6
    const/4 v8, 0x0

    move v9, v8

    :goto_5
    if-ge v9, v5, :cond_7

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_7
    sget v4, LOL;->y:I

    invoke-static {v3, v4}, Lsh2;->a(LXB;I)LF92;

    move-result-object v20

    const/4 v4, 0x0

    sget v5, LNL;->a:F

    invoke-static {v4, v5, v7}, Landroidx/compose/foundation/layout/b;->b(FFI)Lh11;

    move-result-object v4

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v4, v9}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v4

    sget-object v9, LLh;->e:LHh;

    sget-object v10, LyV0;->l:LCn;

    const/16 v11, 0x36

    invoke-static {v9, v10, v3, v11}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v9

    iget-wide v10, v3, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v3, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v13, v3, LfC;->S:Z

    if-eqz v13, :cond_8

    invoke-virtual {v3, v12}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_8
    invoke-virtual {v3}, LfC;->m0()V

    :goto_6
    sget-object v12, LTB;->f:LAb;

    invoke-static {v3, v9, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->e:LAb;

    invoke-static {v3, v11, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->g:LAb;

    iget-boolean v11, v3, LfC;->S:Z

    if-nez v11, :cond_9

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_a

    :cond_9
    invoke-static {v10, v3, v10, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_a
    sget-object v9, LTB;->d:LAb;

    invoke-static {v3, v4, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v4, 0x179d7d93

    invoke-virtual {v3, v4}, LfC;->Y(I)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v4

    move v9, v8

    :goto_7
    if-ge v9, v4, :cond_10

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lkotlin/Pair;

    invoke-virtual {v3, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_b

    sget-object v11, LWB;->a:LZ81;

    if-ne v12, v11, :cond_c

    :cond_b
    new-instance v12, Lt7;

    const/16 v11, 0x11

    invoke-direct {v12, v10, v11}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v3, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v12, Lkotlin/jvm/functions/Function1;

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v12}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v12

    invoke-static {v12, v5, v5}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v12

    sget-object v13, LyV0;->f:LDn;

    invoke-static {v8, v13}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v13

    iget-wide v14, v3, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v3, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v8, v3, LfC;->S:Z

    if-eqz v8, :cond_d

    invoke-virtual {v3, v7}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_d
    invoke-virtual {v3}, LfC;->m0()V

    :goto_8
    sget-object v7, LTB;->f:LAb;

    invoke-static {v3, v13, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v3, v15, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->g:LAb;

    iget-boolean v8, v3, LfC;->S:Z

    if-nez v8, :cond_e

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v8, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_f

    :cond_e
    invoke-static {v14, v3, v14, v7}, LLz;->s(ILfC;ILAb;)V

    :cond_f
    sget-object v7, LTB;->d:LAb;

    invoke-static {v3, v12, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v7, v10, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    const/4 v8, 0x3

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/b;->t(Lh11;I)Lh11;

    move-result-object v10

    move v12, v5

    move-object v11, v6

    iget-wide v5, v0, LTK;->d:J

    new-instance v13, LJ62;

    invoke-direct {v13, v8}, LJ62;-><init>(I)V

    const/16 v23, 0x0

    const v24, 0xfdf8

    move-object/from16 v21, v3

    move-object v3, v7

    const-wide/16 v7, 0x0

    move v14, v9

    const/4 v9, 0x0

    move/from16 v17, v4

    move-object v4, v10

    move-object v15, v11

    const-wide/16 v10, 0x0

    move/from16 v18, v12

    const/4 v12, 0x0

    move/from16 v22, v14

    move-object/from16 v19, v15

    const-wide/16 v14, 0x0

    const/16 v25, 0x0

    const/16 v16, 0x0

    move/from16 v26, v17

    const/16 v17, 0x0

    move/from16 v27, v18

    const/16 v18, 0x0

    move-object/from16 v28, v19

    const/16 v19, 0x0

    move/from16 v29, v22

    const/16 v22, 0x30

    const/4 v0, 0x1

    invoke-static/range {v3 .. v24}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v3, v21

    invoke-virtual {v3, v0}, LfC;->p(Z)V

    add-int/lit8 v9, v29, 0x1

    const/4 v8, 0x0

    move v7, v0

    move/from16 v4, v26

    move/from16 v5, v27

    move-object/from16 v6, v28

    move-object/from16 v0, p0

    goto/16 :goto_7

    :cond_10
    move v0, v7

    move v4, v8

    invoke-virtual {v3, v4}, LfC;->p(Z)V

    invoke-virtual {v3, v0}, LfC;->p(Z)V

    :goto_9
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_11

    new-instance v3, LVK;

    const/4 v4, 0x2

    move-object/from16 v5, p0

    invoke-direct {v3, v5, v1, v2, v4}, LVK;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v3, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_11
    return-void
.end method

.method public static final j(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V
    .locals 28

    move-wide/from16 v1, p1

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v10, p9

    move/from16 v0, p11

    move-object/from16 v12, p10

    check-cast v12, LfC;

    const v3, -0x19e570ba

    invoke-virtual {v12, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v0, 0x6

    if-nez v3, :cond_1

    move-object/from16 v3, p0

    invoke-virtual {v12, v3}, LfC;->f(Ljava/lang/Object;)Z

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
    move-object/from16 v3, p0

    move v5, v0

    :goto_1
    and-int/lit8 v9, v0, 0x30

    if-nez v9, :cond_3

    invoke-virtual {v12, v1, v2}, LfC;->e(J)Z

    move-result v9

    if-eqz v9, :cond_2

    const/16 v9, 0x20

    goto :goto_2

    :cond_2
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v5, v9

    :cond_3
    and-int/lit16 v9, v0, 0x180

    if-nez v9, :cond_5

    move-object/from16 v9, p3

    invoke-virtual {v12, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x100

    goto :goto_3

    :cond_4
    const/16 v11, 0x80

    :goto_3
    or-int/2addr v5, v11

    goto :goto_4

    :cond_5
    move-object/from16 v9, p3

    :goto_4
    and-int/lit16 v11, v0, 0xc00

    if-nez v11, :cond_7

    move-object/from16 v11, p4

    invoke-virtual {v12, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_6

    const/16 v13, 0x800

    goto :goto_5

    :cond_6
    const/16 v13, 0x400

    :goto_5
    or-int/2addr v5, v13

    goto :goto_6

    :cond_7
    move-object/from16 v11, p4

    :goto_6
    and-int/lit16 v13, v0, 0x6000

    if-nez v13, :cond_9

    invoke-virtual {v12, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    const/16 v13, 0x4000

    goto :goto_7

    :cond_8
    const/16 v13, 0x2000

    :goto_7
    or-int/2addr v5, v13

    :cond_9
    const/high16 v13, 0x30000

    and-int/2addr v13, v0

    if-nez v13, :cond_b

    invoke-virtual {v12, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_a

    const/high16 v13, 0x20000

    goto :goto_8

    :cond_a
    const/high16 v13, 0x10000

    :goto_8
    or-int/2addr v5, v13

    :cond_b
    const/high16 v13, 0x180000

    and-int/2addr v13, v0

    if-nez v13, :cond_e

    const/high16 v13, 0x200000

    and-int/2addr v13, v0

    if-nez v13, :cond_c

    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    goto :goto_9

    :cond_c
    invoke-virtual {v12, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    :goto_9
    if-eqz v13, :cond_d

    const/high16 v13, 0x100000

    goto :goto_a

    :cond_d
    const/high16 v13, 0x80000

    :goto_a
    or-int/2addr v5, v13

    :cond_e
    const/high16 v13, 0xc00000

    and-int/2addr v13, v0

    if-nez v13, :cond_10

    move-object/from16 v13, p8

    invoke-virtual {v12, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_f

    const/high16 v14, 0x800000

    goto :goto_b

    :cond_f
    const/high16 v14, 0x400000

    :goto_b
    or-int/2addr v5, v14

    goto :goto_c

    :cond_10
    move-object/from16 v13, p8

    :goto_c
    const/high16 v14, 0x6000000

    and-int/2addr v14, v0

    if-nez v14, :cond_12

    invoke-virtual {v12, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_11

    const/high16 v14, 0x4000000

    goto :goto_d

    :cond_11
    const/high16 v14, 0x2000000

    :goto_d
    or-int/2addr v5, v14

    :cond_12
    const v14, 0x2492493

    and-int/2addr v14, v5

    const v15, 0x2492492

    if-ne v14, v15, :cond_14

    invoke-virtual {v12}, LfC;->A()Z

    move-result v14

    if-nez v14, :cond_13

    goto :goto_e

    :cond_13
    invoke-virtual {v12}, LfC;->R()V

    goto/16 :goto_13

    :cond_14
    :goto_e
    invoke-virtual {v6, v1, v2}, Lgt;->a(J)Ljt;

    move-result-object v14

    iget v15, v14, Ljt;->a:I

    iget v4, v7, Lzx0;->a:I

    sub-int/2addr v15, v4

    mul-int/lit8 v15, v15, 0xc

    iget v4, v14, Ljt;->b:I

    add-int/2addr v15, v4

    const/4 v4, 0x1

    sub-int/2addr v15, v4

    if-gez v15, :cond_15

    const/4 v15, 0x0

    :cond_15
    const/4 v4, 0x2

    invoke-static {v15, v12, v4}, LyM0;->a(ILXB;I)LxM0;

    move-result-object v3

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v12, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v12, v15}, LfC;->d(I)Z

    move-result v17

    or-int v16, v16, v17

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v7, LWB;->a:LZ81;

    move/from16 v20, v5

    const/4 v5, 0x0

    if-nez v16, :cond_16

    if-ne v0, v7, :cond_17

    :cond_16
    new-instance v0, LfL;

    invoke-direct {v0, v3, v15, v5}, LfL;-><init>(LxM0;ILyF;)V

    invoke-virtual {v12, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {v12, v4, v0}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_18

    invoke-static {v12}, LGz0;->H(LXB;)LSG;

    move-result-object v0

    new-instance v4, LUC;

    invoke-direct {v4, v0}, LUC;-><init>(LSG;)V

    invoke-virtual {v12, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v0, v4

    :cond_18
    check-cast v0, LUC;

    iget-object v0, v0, LUC;->a:LSG;

    const/4 v4, 0x0

    new-array v11, v4, [Ljava/lang/Object;

    sget-object v13, LQC;->B:LQC;

    const/16 v15, 0xc00

    const/16 v16, 0x6

    move-object/from16 v18, v12

    const/4 v12, 0x0

    move-object/from16 v21, v14

    move-object/from16 v14, v18

    invoke-static/range {v11 .. v16}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v14

    check-cast v11, LV31;

    invoke-static {v12}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v13

    sget-object v14, LLh;->c:LW81;

    sget-object v15, LyV0;->n:LBn;

    invoke-static {v14, v15, v12, v4}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v9, v12, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v9

    sget-object v10, Le11;->a:Le11;

    move-object/from16 v16, v14

    invoke-static {v12, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    sget-object v17, LUB;->S8:LTB;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    move-object/from16 v17, v15

    iget-boolean v15, v12, LfC;->S:Z

    if-eqz v15, :cond_19

    invoke-virtual {v12, v6}, LfC;->k(Lte0;)V

    goto :goto_f

    :cond_19
    invoke-virtual {v12}, LfC;->m0()V

    :goto_f
    sget-object v15, LTB;->f:LAb;

    invoke-static {v12, v5, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v12, v9, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->g:LAb;

    move-object/from16 v18, v15

    iget-boolean v15, v12, LfC;->S:Z

    if-nez v15, :cond_1a

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v22, v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v15, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1b

    goto :goto_10

    :cond_1a
    move-object/from16 v22, v5

    :goto_10
    invoke-static {v4, v12, v4, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_1b
    sget-object v4, LTB;->d:LAb;

    invoke-static {v12, v14, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v5, LNL;->c:F

    const/4 v14, 0x0

    move-object/from16 v19, v9

    const/4 v15, 0x2

    invoke-static {v10, v5, v14, v15}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v9

    move-object v15, v10

    invoke-virtual {v3}, LxM0;->d()Z

    move-result v10

    invoke-virtual {v3}, LxM0;->c()Z

    move-result v23

    invoke-interface {v11}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Ljava/lang/Boolean;

    invoke-virtual/range {v24 .. v24}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v24

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v14, "yMMMM"

    move-object/from16 v26, v9

    iget-object v9, v8, LbL;->a:Ljava/util/LinkedHashMap;

    invoke-static {v1, v2, v14, v13, v9}, Lgw2;->s(JLjava/lang/String;Ljava/util/Locale;Ljava/util/LinkedHashMap;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_1c

    const-string v9, "-"

    :cond_1c
    move-object v13, v9

    invoke-virtual {v12, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v12, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v9, v14

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v9, :cond_1d

    if-ne v14, v7, :cond_1e

    :cond_1d
    new-instance v14, LhL;

    const/4 v9, 0x0

    invoke-direct {v14, v0, v3, v9}, LhL;-><init>(LSG;LxM0;I)V

    invoke-virtual {v12, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v14, Lte0;

    invoke-virtual {v12, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v12, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v27

    or-int v9, v9, v27

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v9, :cond_1f

    if-ne v1, v7, :cond_20

    :cond_1f
    new-instance v1, LhL;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v3, v2}, LhL;-><init>(LSG;LxM0;I)V

    invoke-virtual {v12, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_20
    check-cast v1, Lte0;

    invoke-virtual {v12, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v2, :cond_21

    if-ne v9, v7, :cond_22

    :cond_21
    new-instance v9, Lma;

    const/4 v2, 0x6

    invoke-direct {v9, v11, v2}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v12, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_22
    check-cast v9, Lte0;

    const/high16 v2, 0xe000000

    and-int v2, v20, v2

    move-object/from16 v7, v19

    or-int/lit8 v19, v2, 0x6

    move/from16 v25, v2

    move-object v2, v7

    move-object/from16 v7, v16

    move-object/from16 v16, v9

    move-object/from16 v9, v26

    move-object/from16 v26, v3

    move-object v3, v15

    move-object v15, v1

    move-object/from16 v1, v18

    move-object/from16 v18, v12

    move/from16 v12, v24

    move-object/from16 v24, v11

    move/from16 v11, v23

    move-object/from16 v23, v0

    move-object/from16 v0, v17

    move-object/from16 v17, p9

    invoke-static/range {v9 .. v19}, LNL;->h(Lh11;ZZZLjava/lang/String;Lte0;Lte0;Lte0;LTK;LXB;I)V

    move-object/from16 v10, v17

    move-object/from16 v12, v18

    sget-object v9, LyV0;->b:LDn;

    const/4 v11, 0x0

    invoke-static {v11, v9}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v9

    iget-wide v13, v12, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v12, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v15, v12, LfC;->S:Z

    if-eqz v15, :cond_23

    invoke-virtual {v12, v6}, LfC;->k(Lte0;)V

    goto :goto_11

    :cond_23
    invoke-virtual {v12}, LfC;->m0()V

    :goto_11
    invoke-static {v12, v9, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v9, v22

    invoke-static {v12, v13, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v13, v12, LfC;->S:Z

    if-nez v13, :cond_24

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    invoke-static {v13, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_25

    :cond_24
    invoke-static {v11, v12, v11, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_25
    invoke-static {v12, v14, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v11, 0x0

    const/4 v15, 0x2

    invoke-static {v3, v5, v11, v15}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v5

    const/4 v11, 0x0

    invoke-static {v7, v0, v12, v11}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v0

    iget-wide v13, v12, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v12, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v13, v12, LfC;->S:Z

    if-eqz v13, :cond_26

    invoke-virtual {v12, v6}, LfC;->k(Lte0;)V

    goto :goto_12

    :cond_26
    invoke-virtual {v12}, LfC;->m0()V

    :goto_12
    invoke-static {v12, v0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v11, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v0, v12, LfC;->S:Z

    if-nez v0, :cond_27

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    :cond_27
    invoke-static {v7, v12, v7, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_28
    invoke-static {v12, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v20, 0x18

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v20, 0x9

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    move-object/from16 v6, p5

    invoke-static {v10, v6, v12, v0}, LNL;->i(LTK;Lgt;LXB;I)V

    shl-int/lit8 v0, v20, 0x3

    and-int/lit8 v0, v0, 0x70

    move/from16 v5, v20

    and-int/lit16 v1, v5, 0x380

    or-int/2addr v0, v1

    and-int/lit16 v1, v5, 0x1c00

    or-int/2addr v0, v1

    const v1, 0xe000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    const/high16 v1, 0x70000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    const/high16 v1, 0x380000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    const/high16 v1, 0x1c00000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    or-int v13, v0, v25

    move-object/from16 v4, p0

    move-object/from16 v5, p3

    move-object v15, v3

    move-object v7, v6

    move-object v9, v8

    move-object v11, v10

    move-object/from16 v3, v26

    const/4 v0, 0x0

    const/4 v14, 0x1

    move-object/from16 v6, p4

    move-object/from16 v8, p6

    move-object/from16 v10, p8

    invoke-static/range {v3 .. v13}, LNL;->f(LxM0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    move-object v5, v3

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    invoke-interface/range {v24 .. v24}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    invoke-static {v15}, LR81;->t(Lh11;)Lh11;

    move-result-object v13

    const/16 v1, 0xf

    invoke-static {v0, v1}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v2

    invoke-static {v0, v14}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v3

    invoke-virtual {v2, v3}, Lo10;->a(Lo10;)Lo10;

    move-result-object v15

    invoke-static {v0, v1}, Lj10;->g(Llf2;I)LP30;

    move-result-object v1

    const/4 v2, 0x3

    invoke-static {v0, v2}, Lj10;->e(Llf2;I)LP30;

    move-result-object v0

    invoke-virtual {v1, v0}, LP30;->a(LP30;)LP30;

    move-result-object v16

    new-instance v0, LkL;

    move-wide/from16 v1, p1

    move-object/from16 v9, p5

    move-object/from16 v6, p6

    move-object/from16 v8, p8

    move-object/from16 v10, p9

    move-object/from16 v7, v21

    move-object/from16 v4, v23

    move-object/from16 v3, v24

    invoke-direct/range {v0 .. v10}, LkL;-><init>(JLV31;LSG;LxM0;LBx0;Ljt;LjP1;Lgt;LTK;)V

    const v1, 0x4726a972

    invoke-static {v1, v0, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const v7, 0x30db0

    const/16 v8, 0x10

    const/4 v4, 0x0

    move v0, v11

    move-object v6, v12

    move-object v1, v13

    move-object v2, v15

    move-object/from16 v3, v16

    invoke-static/range {v0 .. v8}, Lsh0;->c(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    :goto_13
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_29

    new-instance v0, LlL;

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, LlL;-><init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_29
    return-void
.end method

.method public static final k(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V
    .locals 16

    move/from16 v4, p3

    move-object/from16 v9, p8

    move/from16 v0, p12

    move-object/from16 v1, p11

    check-cast v1, LfC;

    const v2, -0x355e6715    # -5295221.5f

    invoke-virtual {v1, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v0, 0x6

    move-object/from16 v6, p0

    if-nez v2, :cond_1

    invoke-virtual {v1, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v0

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    and-int/lit8 v3, v0, 0x30

    move-wide/from16 v7, p1

    if-nez v3, :cond_3

    invoke-virtual {v1, v7, v8}, LfC;->e(J)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v0, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v1, v4}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v3, v0, 0xc00

    move-object/from16 v5, p4

    if-nez v3, :cond_7

    invoke-virtual {v1, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v0, 0x6000

    move-object/from16 v10, p5

    if-nez v3, :cond_9

    invoke-virtual {v1, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v2, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v0

    move-object/from16 v11, p6

    if-nez v3, :cond_b

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v2, v3

    :cond_b
    const/high16 v3, 0x180000

    and-int/2addr v3, v0

    move-object/from16 v12, p7

    if-nez v3, :cond_d

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    const/high16 v3, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v3, 0x80000

    :goto_7
    or-int/2addr v2, v3

    :cond_d
    const/high16 v3, 0xc00000

    and-int/2addr v3, v0

    if-nez v3, :cond_10

    const/high16 v3, 0x1000000

    and-int/2addr v3, v0

    if-nez v3, :cond_e

    invoke-virtual {v1, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_8

    :cond_e
    invoke-virtual {v1, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    :goto_8
    if-eqz v3, :cond_f

    const/high16 v3, 0x800000

    goto :goto_9

    :cond_f
    const/high16 v3, 0x400000

    :goto_9
    or-int/2addr v2, v3

    :cond_10
    const/high16 v3, 0x6000000

    and-int/2addr v3, v0

    move-object/from16 v14, p9

    if-nez v3, :cond_12

    invoke-virtual {v1, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_11

    const/high16 v3, 0x4000000

    goto :goto_a

    :cond_11
    const/high16 v3, 0x2000000

    :goto_a
    or-int/2addr v2, v3

    :cond_12
    const/high16 v3, 0x30000000

    and-int/2addr v3, v0

    move-object/from16 v15, p10

    if-nez v3, :cond_14

    invoke-virtual {v1, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    const/high16 v3, 0x20000000

    goto :goto_b

    :cond_13
    const/high16 v3, 0x10000000

    :goto_b
    or-int/2addr v2, v3

    :cond_14
    const v3, 0x12492493

    and-int/2addr v3, v2

    const v13, 0x12492492

    if-ne v3, v13, :cond_16

    invoke-virtual {v1}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_15

    goto :goto_c

    :cond_15
    invoke-virtual {v1}, LfC;->R()V

    move-object v12, v1

    goto :goto_d

    :cond_16
    :goto_c
    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v1, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcR;

    const/16 v13, 0x30

    int-to-float v13, v13

    invoke-interface {v3, v13}, LcR;->G(F)I

    move-result v3

    neg-int v3, v3

    new-instance v13, LLU;

    invoke-direct {v13, v4}, LLU;-><init>(I)V

    sget-object v0, LqL;->l:LqL;

    move/from16 p11, v2

    const/4 v2, 0x0

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v2, v0}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    invoke-virtual {v1, v3}, LfC;->d(I)Z

    move-result v2

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_17

    sget-object v2, LWB;->a:LZ81;

    if-ne v4, v2, :cond_18

    :cond_17
    new-instance v4, Lt8;

    const/4 v2, 0x4

    invoke-direct {v4, v3, v2}, Lt8;-><init>(II)V

    invoke-virtual {v1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    check-cast v4, Lkotlin/jvm/functions/Function1;

    new-instance v5, LBL;

    move-object v2, v13

    move-object v13, v9

    move-object/from16 v9, p4

    invoke-direct/range {v5 .. v15}, LBL;-><init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;)V

    const v3, -0x1b67ab35

    invoke-static {v3, v5, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v11

    shr-int/lit8 v3, p11, 0x6

    and-int/lit8 v3, v3, 0xe

    const v5, 0x186000

    or-int v13, v3, v5

    const/16 v14, 0x28

    const/4 v8, 0x0

    const-string v9, "DatePickerDisplayModeAnimation"

    const/4 v10, 0x0

    move-object v6, v0

    move-object v12, v1

    move-object v5, v2

    move-object v7, v4

    invoke-static/range {v5 .. v14}, Lfc;->b(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;LXB;II)V

    :goto_d
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_19

    new-instance v0, LCL;

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, LCL;-><init>(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_19
    return-void
.end method

.method public static final l(Lh11;ZZLte0;ZLjava/lang/String;LTK;LwB;LXB;I)V
    .locals 17

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v0, p2

    move/from16 v5, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    move-object/from16 v6, p7

    move/from16 v7, p9

    move-object/from16 v13, p8

    check-cast v13, LfC;

    const v8, 0xe37f0f0

    invoke-virtual {v13, v8}, LfC;->a0(I)LfC;

    and-int/lit8 v8, v7, 0x6

    if-nez v8, :cond_1

    invoke-virtual {v13, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int/2addr v8, v7

    goto :goto_1

    :cond_1
    move v8, v7

    :goto_1
    and-int/lit8 v9, v7, 0x30

    const/16 v10, 0x20

    if-nez v9, :cond_3

    invoke-virtual {v13, v2}, LfC;->g(Z)Z

    move-result v9

    if-eqz v9, :cond_2

    move v9, v10

    goto :goto_2

    :cond_2
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v8, v9

    :cond_3
    and-int/lit16 v9, v7, 0x180

    const/16 v11, 0x100

    if-nez v9, :cond_5

    invoke-virtual {v13, v0}, LfC;->g(Z)Z

    move-result v9

    if-eqz v9, :cond_4

    move v9, v11

    goto :goto_3

    :cond_4
    const/16 v9, 0x80

    :goto_3
    or-int/2addr v8, v9

    :cond_5
    and-int/lit16 v9, v7, 0xc00

    if-nez v9, :cond_7

    move-object/from16 v9, p3

    invoke-virtual {v13, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_6

    const/16 v12, 0x800

    goto :goto_4

    :cond_6
    const/16 v12, 0x400

    :goto_4
    or-int/2addr v8, v12

    goto :goto_5

    :cond_7
    move-object/from16 v9, p3

    :goto_5
    and-int/lit16 v12, v7, 0x6000

    if-nez v12, :cond_9

    invoke-virtual {v13, v5}, LfC;->g(Z)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x4000

    goto :goto_6

    :cond_8
    const/16 v12, 0x2000

    :goto_6
    or-int/2addr v8, v12

    :cond_9
    const/high16 v12, 0x30000

    and-int/2addr v12, v7

    if-nez v12, :cond_b

    invoke-virtual {v13, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    const/high16 v12, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v12, 0x10000

    :goto_7
    or-int/2addr v8, v12

    :cond_b
    const/high16 v12, 0x180000

    and-int/2addr v12, v7

    if-nez v12, :cond_d

    invoke-virtual {v13, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_c

    const/high16 v12, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v12, 0x80000

    :goto_8
    or-int/2addr v8, v12

    :cond_d
    const/high16 v12, 0xc00000

    and-int/2addr v12, v7

    if-nez v12, :cond_f

    invoke-virtual {v13, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    const/high16 v12, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v12, 0x400000

    :goto_9
    or-int/2addr v8, v12

    :cond_f
    const v12, 0x492493

    and-int/2addr v12, v8

    const v15, 0x492492

    if-ne v12, v15, :cond_11

    invoke-virtual {v13}, LfC;->A()Z

    move-result v12

    if-nez v12, :cond_10

    goto :goto_a

    :cond_10
    invoke-virtual {v13}, LfC;->R()V

    goto/16 :goto_12

    :cond_11
    :goto_a
    and-int/lit16 v12, v8, 0x380

    if-ne v12, v11, :cond_12

    const/4 v11, 0x1

    goto :goto_b

    :cond_12
    const/4 v11, 0x0

    :goto_b
    and-int/lit8 v12, v8, 0x70

    if-ne v12, v10, :cond_13

    const/4 v10, 0x1

    goto :goto_c

    :cond_13
    const/4 v10, 0x0

    :goto_c
    or-int/2addr v10, v11

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LWB;->a:LZ81;

    if-nez v10, :cond_14

    if-ne v11, v12, :cond_16

    :cond_14
    if-eqz v0, :cond_15

    if-nez v2, :cond_15

    sget v10, LOL;->e:F

    iget-wide v14, v4, LTK;->u:J

    new-instance v11, LFp;

    new-instance v0, LAX1;

    invoke-direct {v0, v14, v15}, LAX1;-><init>(J)V

    invoke-direct {v11, v10, v0}, LFp;-><init>(FLAX1;)V

    goto :goto_d

    :cond_15
    const/4 v11, 0x0

    :goto_d
    invoke-virtual {v13, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v11, LFp;

    const/high16 v0, 0x70000

    and-int/2addr v0, v8

    const/high16 v10, 0x20000

    if-ne v0, v10, :cond_17

    const/4 v0, 0x1

    goto :goto_e

    :cond_17
    const/4 v0, 0x0

    :goto_e
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_18

    if-ne v10, v12, :cond_19

    :cond_18
    new-instance v10, La7;

    const/4 v0, 0x5

    invoke-direct {v10, v3, v0}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v13, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_19
    check-cast v10, Lkotlin/jvm/functions/Function1;

    const/4 v0, 0x1

    invoke-static {v1, v0, v10}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    sget v10, LOL;->C:I

    invoke-static {v13, v10}, LgT1;->a(LXB;I)LAS1;

    move-result-object v10

    shr-int/lit8 v12, v8, 0x3

    and-int/lit8 v14, v12, 0xe

    if-eqz v2, :cond_1b

    if-eqz v5, :cond_1a

    move-object v15, v0

    iget-wide v0, v4, LTK;->l:J

    goto :goto_f

    :cond_1a
    move-object v15, v0

    iget-wide v0, v4, LTK;->m:J

    goto :goto_f

    :cond_1b
    move-object v15, v0

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-wide v0, Lzz;->f:J

    :goto_f
    const/16 v2, 0x64

    const/4 v3, 0x6

    move/from16 v16, v8

    const/4 v5, 0x0

    const/4 v7, 0x0

    invoke-static {v2, v7, v5, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v8

    invoke-static {v0, v1, v8, v13, v7}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v7, v0, Lzz;->a:J

    shr-int/lit8 v0, v16, 0x6

    if-eqz p1, :cond_1c

    if-eqz p4, :cond_1c

    iget-wide v2, v4, LTK;->j:J

    :goto_10
    move/from16 p8, v0

    const/4 v0, 0x0

    const/16 v1, 0x64

    const/4 v4, 0x6

    const/4 v5, 0x0

    goto :goto_11

    :cond_1c
    if-eqz p1, :cond_1d

    if-nez p4, :cond_1d

    iget-wide v2, v4, LTK;->k:J

    goto :goto_10

    :cond_1d
    if-eqz p2, :cond_1e

    iget-wide v2, v4, LTK;->i:J

    goto :goto_10

    :cond_1e
    if-eqz p4, :cond_1f

    iget-wide v2, v4, LTK;->g:J

    goto :goto_10

    :cond_1f
    iget-wide v2, v4, LTK;->h:J

    goto :goto_10

    :goto_11
    invoke-static {v1, v0, v5, v4}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v2, v3, v1, v13, v0}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    new-instance v2, LnL;

    const/4 v3, 0x1

    invoke-direct {v2, v6, v3}, LnL;-><init>(LwB;I)V

    const v3, -0x5dc4f2fa

    invoke-static {v3, v2, v13}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    and-int/lit8 v3, p8, 0x70

    or-int/2addr v3, v14

    and-int/lit16 v4, v12, 0x1c00

    or-int v14, v3, v4

    move-object v4, v15

    const/16 v15, 0x580

    move/from16 v5, p4

    move-object v12, v2

    move-object v3, v9

    move-object v6, v10

    move/from16 v2, p1

    move-wide v9, v0

    invoke-static/range {v2 .. v15}, LG32;->b(ZLte0;Lh11;ZLAS1;JJLFp;LwB;LXB;II)V

    :goto_12
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_20

    new-instance v0, LDL;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LDL;-><init>(Lh11;ZZLte0;ZLjava/lang/String;LTK;LwB;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_20
    return-void
.end method

.method public static final m(Lh11;JLkotlin/jvm/functions/Function1;LjP1;Lgt;LBx0;LTK;LXB;I)V
    .locals 19

    move/from16 v9, p9

    move-object/from16 v0, p8

    check-cast v0, LfC;

    const v1, -0x4cb48864

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v9, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v9

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v2, v9

    :goto_1
    and-int/lit8 v3, v9, 0x30

    move-wide/from16 v12, p1

    if-nez v3, :cond_3

    invoke-virtual {v0, v12, v13}, LfC;->e(J)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v9, 0x180

    move-object/from16 v4, p3

    if-nez v3, :cond_5

    invoke-virtual {v0, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v3, v9, 0xc00

    move-object/from16 v5, p4

    if-nez v3, :cond_7

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v9, 0x6000

    move-object/from16 v6, p5

    if-nez v3, :cond_9

    invoke-virtual {v0, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v2, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v9

    move-object/from16 v7, p6

    if-nez v3, :cond_b

    invoke-virtual {v0, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v2, v3

    :cond_b
    const/high16 v3, 0x180000

    and-int/2addr v3, v9

    move-object/from16 v8, p7

    if-nez v3, :cond_d

    invoke-virtual {v0, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    const/high16 v3, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v3, 0x80000

    :goto_7
    or-int/2addr v2, v3

    :cond_d
    const v3, 0x92493

    and-int/2addr v2, v3

    const v3, 0x92492

    if-ne v2, v3, :cond_f

    invoke-virtual {v0}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual {v0}, LfC;->R()V

    goto :goto_9

    :cond_f
    :goto_8
    sget v2, LOL;->z:I

    invoke-static {v0, v2}, Lsh2;->a(LXB;I)LF92;

    move-result-object v2

    new-instance v10, LyL;

    move-object/from16 v16, v1

    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move-object v11, v6

    move-object v14, v7

    move-object v15, v8

    invoke-direct/range {v10 .. v18}, LyL;-><init>(Lgt;JLBx0;LTK;Lh11;Lkotlin/jvm/functions/Function1;LjP1;)V

    const v1, 0x4d99a88d    # 3.22245024E8f

    invoke-static {v1, v10, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v3, 0x30

    invoke-static {v2, v1, v0, v3}, LV82;->a(LF92;LwB;LXB;I)V

    :goto_9
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_10

    new-instance v0, LIL;

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v0 .. v9}, LIL;-><init>(Lh11;JLkotlin/jvm/functions/Function1;LjP1;Lgt;LBx0;LTK;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public static final n(Lte0;ZLh11;LwB;LXB;I)V
    .locals 16

    move/from16 v2, p1

    move-object/from16 v4, p3

    move/from16 v5, p5

    move-object/from16 v10, p4

    check-cast v10, LfC;

    const v0, 0x186ad492

    invoke-virtual {v10, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v5, 0x6

    move-object/from16 v1, p0

    if-nez v0, :cond_1

    invoke-virtual {v10, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v5

    goto :goto_1

    :cond_1
    move v0, v5

    :goto_1
    and-int/lit8 v3, v5, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v10, v2}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    or-int/lit16 v0, v0, 0x180

    and-int/lit16 v3, v5, 0xc00

    if-nez v3, :cond_5

    invoke-virtual {v10, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x800

    goto :goto_3

    :cond_4
    const/16 v3, 0x400

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    and-int/lit16 v3, v0, 0x493

    const/16 v6, 0x492

    if-ne v3, v6, :cond_7

    invoke-virtual {v10}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v10}, LfC;->R()V

    move-object/from16 v3, p2

    goto :goto_5

    :cond_7
    :goto_4
    sget-object v3, LTJ1;->a:LSJ1;

    sget-object v6, LLr;->a:Ltk1;

    sget-object v6, LIE;->a:LYC;

    invoke-virtual {v10, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lzz;

    iget-wide v8, v6, Lzz;->a:J

    const/16 v11, 0xd

    const-wide/16 v6, 0x0

    invoke-static/range {v6 .. v11}, LLr;->b(JJLXB;I)LKr;

    move-result-object v6

    new-instance v7, LJL;

    invoke-direct {v7, v4, v2}, LJL;-><init>(LwB;Z)V

    const v8, 0x71309fb5

    invoke-static {v8, v7, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v12

    and-int/lit8 v7, v0, 0xe

    const/high16 v8, 0x301b0000

    or-int/2addr v7, v8

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int v14, v7, v0

    const/16 v15, 0x184

    sget-object v7, Le11;->a:Le11;

    const/4 v8, 0x0

    const/4 v11, 0x0

    move-object v9, v3

    move-object v13, v10

    move-object v10, v6

    move-object v6, v1

    invoke-static/range {v6 .. v15}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    move-object v10, v13

    move-object v3, v7

    :goto_5
    invoke-virtual {v10}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_8

    new-instance v0, Lob2;

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v5}, Lob2;-><init>(Lte0;ZLh11;LwB;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final o(Ljava/lang/Long;LjP1;LfC;II)LQL;
    .locals 12

    sget-object v7, LXK;->b:LBx0;

    invoke-static {p2}, Lbv2;->t(LXB;)Ljava/util/Locale;

    move-result-object v10

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    sget-object v4, LAb;->M:LAb;

    new-instance v5, Le3;

    const/16 v6, 0xd

    invoke-direct {v5, v6, p1, v10}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v4, v5}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v11

    and-int/lit8 v4, p3, 0xe

    xor-int/lit8 v4, v4, 0x6

    const/4 v5, 0x4

    const/4 v6, 0x1

    if-le v4, v5, :cond_0

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    :cond_0
    and-int/lit8 v4, p3, 0x6

    if-ne v4, v5, :cond_2

    :cond_1
    move v4, v6

    goto :goto_0

    :cond_2
    move v4, v1

    :goto_0
    and-int/lit8 v5, p3, 0x70

    xor-int/lit8 v5, v5, 0x30

    const/16 v8, 0x20

    if-le v5, v8, :cond_3

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    :cond_3
    and-int/lit8 v5, p3, 0x30

    if-ne v5, v8, :cond_5

    :cond_4
    move v5, v6

    goto :goto_1

    :cond_5
    move v5, v1

    :goto_1
    or-int/2addr v4, v5

    invoke-virtual {p2, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    and-int/lit16 v5, p3, 0x1c00

    xor-int/lit16 v5, v5, 0xc00

    const/16 v8, 0x800

    const/4 v9, 0x0

    if-le v5, v8, :cond_6

    invoke-virtual {p2, v9}, LfC;->d(I)Z

    move-result v5

    if-nez v5, :cond_7

    :cond_6
    and-int/lit16 v5, p3, 0xc00

    if-ne v5, v8, :cond_8

    :cond_7
    move v5, v6

    goto :goto_2

    :cond_8
    move v5, v1

    :goto_2
    or-int/2addr v4, v5

    const v5, 0xe000

    and-int/2addr v5, p3

    xor-int/lit16 v5, v5, 0x6000

    const/16 v8, 0x4000

    if-le v5, v8, :cond_9

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    :cond_9
    and-int/lit16 v0, p3, 0x6000

    if-ne v0, v8, :cond_b

    :cond_a
    move v1, v6

    :cond_b
    or-int v0, v4, v1

    invoke-virtual {p2, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_c

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_d

    :cond_c
    new-instance v4, LCb;

    move-object v6, p0

    move-object v5, p0

    move v8, v9

    move-object v9, p1

    invoke-direct/range {v4 .. v10}, LCb;-><init>(Ljava/lang/Long;Ljava/lang/Long;LBx0;ILjP1;Ljava/util/Locale;)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v4

    :cond_d
    check-cast v1, Lte0;

    const/4 v4, 0x0

    const/4 v5, 0x4

    move-object v3, p2

    move-object v0, v2

    move-object v2, v1

    move-object v1, v11

    invoke-static/range {v0 .. v5}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LQL;

    iget-object v0, p0, LQL;->c:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-object p0
.end method
