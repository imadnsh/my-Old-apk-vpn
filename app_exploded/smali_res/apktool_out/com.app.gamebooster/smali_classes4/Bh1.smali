.class public final LBh1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LBh1;

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LBh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LBh1;->a:LBh1;

    const/16 v0, 0x38

    int-to-float v0, v0

    sput v0, LBh1;->b:F

    const/16 v0, 0x118

    int-to-float v0, v0

    sput v0, LBh1;->c:F

    const/4 v0, 0x1

    int-to-float v0, v0

    sput v0, LBh1;->d:F

    const/4 v0, 0x2

    int-to-float v0, v0

    sput v0, LBh1;->e:F

    return-void
.end method


# virtual methods
.method public final a(ZZLSx0;Lh11;LF72;LAS1;FFLXB;II)V
    .locals 23

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v10, p10

    move/from16 v11, p11

    move-object/from16 v0, p9

    check-cast v0, LfC;

    const v1, 0x3db82288

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v2}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v10

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v1, v5

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v1, v5

    and-int/lit8 v5, v11, 0x8

    if-eqz v5, :cond_4

    or-int/lit16 v1, v1, 0xc00

    :cond_3
    move-object/from16 v8, p4

    goto :goto_4

    :cond_4
    and-int/lit16 v8, v10, 0xc00

    if-nez v8, :cond_3

    move-object/from16 v8, p4

    invoke-virtual {v0, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    const/16 v9, 0x800

    goto :goto_3

    :cond_5
    const/16 v9, 0x400

    :goto_3
    or-int/2addr v1, v9

    :goto_4
    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    const/16 v9, 0x4000

    goto :goto_5

    :cond_6
    const/16 v9, 0x2000

    :goto_5
    or-int/2addr v1, v9

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    const/high16 v9, 0x20000

    goto :goto_6

    :cond_7
    const/high16 v9, 0x10000

    :goto_6
    or-int/2addr v1, v9

    const/high16 v9, 0x180000

    and-int/2addr v9, v10

    if-nez v9, :cond_a

    and-int/lit8 v9, v11, 0x40

    if-nez v9, :cond_8

    move/from16 v9, p7

    invoke-virtual {v0, v9}, LfC;->c(F)Z

    move-result v12

    if-eqz v12, :cond_9

    const/high16 v12, 0x100000

    goto :goto_7

    :cond_8
    move/from16 v9, p7

    :cond_9
    const/high16 v12, 0x80000

    :goto_7
    or-int/2addr v1, v12

    goto :goto_8

    :cond_a
    move/from16 v9, p7

    :goto_8
    const/high16 v12, 0xc00000

    and-int/2addr v12, v10

    if-nez v12, :cond_d

    and-int/lit16 v12, v11, 0x80

    if-nez v12, :cond_b

    move/from16 v12, p8

    invoke-virtual {v0, v12}, LfC;->c(F)Z

    move-result v13

    if-eqz v13, :cond_c

    const/high16 v13, 0x800000

    goto :goto_9

    :cond_b
    move/from16 v12, p8

    :cond_c
    const/high16 v13, 0x400000

    :goto_9
    or-int/2addr v1, v13

    goto :goto_a

    :cond_d
    move/from16 v12, p8

    :goto_a
    const v13, 0x2492493

    and-int/2addr v13, v1

    const v14, 0x2492492

    if-ne v13, v14, :cond_f

    invoke-virtual {v0}, LfC;->A()Z

    move-result v13

    if-nez v13, :cond_e

    goto :goto_b

    :cond_e
    invoke-virtual {v0}, LfC;->R()V

    move-object v13, v0

    move-object v5, v8

    move v8, v9

    move v9, v12

    goto/16 :goto_17

    :cond_f
    :goto_b
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v13, v10, 0x1

    const v14, -0x1c00001

    const v15, -0x380001

    if-eqz v13, :cond_14

    invoke-virtual {v0}, LfC;->y()Z

    move-result v13

    if-eqz v13, :cond_10

    goto :goto_c

    :cond_10
    invoke-virtual {v0}, LfC;->R()V

    and-int/lit8 v5, v11, 0x40

    if-eqz v5, :cond_11

    and-int/2addr v1, v15

    :cond_11
    and-int/lit16 v5, v11, 0x80

    if-eqz v5, :cond_12

    and-int/2addr v1, v14

    :cond_12
    move-object v5, v8

    move v8, v9

    :cond_13
    move v9, v12

    goto :goto_f

    :cond_14
    :goto_c
    if-eqz v5, :cond_15

    sget-object v5, Le11;->a:Le11;

    goto :goto_d

    :cond_15
    move-object v5, v8

    :goto_d
    and-int/lit8 v8, v11, 0x40

    if-eqz v8, :cond_16

    and-int/2addr v1, v15

    sget v8, LBh1;->e:F

    goto :goto_e

    :cond_16
    move v8, v9

    :goto_e
    and-int/lit16 v9, v11, 0x80

    if-eqz v9, :cond_13

    and-int/2addr v1, v14

    sget v9, LBh1;->d:F

    :goto_f
    invoke-virtual {v0}, LfC;->q()V

    const/4 v12, 0x6

    shr-int/2addr v1, v12

    and-int/lit8 v1, v1, 0xe

    invoke-static {v4, v0, v1}, Lsh0;->x(LSx0;LXB;I)LV31;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    sget v13, LS72;->b:F

    if-nez v2, :cond_17

    iget-wide v13, v6, LF72;->n:J

    goto :goto_10

    :cond_17
    if-eqz v3, :cond_18

    iget-wide v13, v6, LF72;->o:J

    goto :goto_10

    :cond_18
    if-eqz v1, :cond_19

    iget-wide v13, v6, LF72;->l:J

    goto :goto_10

    :cond_19
    iget-wide v13, v6, LF72;->m:J

    :goto_10
    const/16 v15, 0x96

    const/4 v12, 0x0

    if-eqz v2, :cond_1a

    move/from16 p9, v1

    const v1, 0x3cfa90ae

    invoke-virtual {v0, v1}, LfC;->Y(I)V

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v15, v1, v12, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    const/16 v2, 0x30

    invoke-static {v13, v14, v3, v0, v2}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v3

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    goto :goto_11

    :cond_1a
    move/from16 p9, v1

    const/4 v1, 0x0

    const/16 v2, 0x30

    const v3, 0x3cfc4441

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    new-instance v3, Lzz;

    invoke-direct {v3, v13, v14}, Lzz;-><init>(J)V

    invoke-static {v3, v0}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v3

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    :goto_11
    if-eqz p1, :cond_1c

    const v13, 0x3cfdda29

    invoke-virtual {v0, v13}, LfC;->Y(I)V

    if-eqz p9, :cond_1b

    move v13, v8

    :goto_12
    const/4 v14, 0x6

    goto :goto_13

    :cond_1b
    move v13, v9

    goto :goto_12

    :goto_13
    invoke-static {v15, v1, v12, v14}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v16

    sget-object v17, LYb;->a:LMY1;

    move-object/from16 v17, v12

    new-instance v12, LGV;

    invoke-direct {v12, v13}, LGV;-><init>(F)V

    sget-object v13, Lsh0;->d:Lnf2;

    const/16 v18, 0x180

    const/16 v19, 0x8

    move/from16 v20, v15

    const/4 v15, 0x0

    move/from16 v21, v14

    move-object/from16 v14, v16

    const-string v16, "DpAnimation"

    move-object/from16 p7, v3

    move-object/from16 v2, v17

    move/from16 v3, v21

    move-object/from16 v17, v0

    move/from16 v0, v20

    invoke-static/range {v12 .. v19}, LYb;->b(Ljava/lang/Object;Lmf2;Lid;Ljava/lang/Float;Ljava/lang/String;LXB;II)Ld02;

    move-result-object v12

    move-object/from16 v13, v17

    invoke-virtual {v13, v1}, LfC;->p(Z)V

    goto :goto_14

    :cond_1c
    move-object v13, v0

    move-object/from16 p7, v3

    move-object v2, v12

    move v0, v15

    const/4 v3, 0x6

    const v12, 0x3d010a74

    invoke-virtual {v13, v12}, LfC;->Y(I)V

    new-instance v12, LGV;

    invoke-direct {v12, v9}, LGV;-><init>(F)V

    invoke-static {v12, v13}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v12

    invoke-virtual {v13, v1}, LfC;->p(Z)V

    :goto_14
    invoke-interface {v12}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LGV;

    iget v12, v12, LGV;->a:F

    invoke-interface/range {p7 .. p7}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lzz;

    iget-wide v14, v14, Lzz;->a:J

    new-instance v0, LFp;

    new-instance v1, LAX1;

    invoke-direct {v1, v14, v15}, LAX1;-><init>(J)V

    invoke-direct {v0, v12, v1}, LFp;-><init>(FLAX1;)V

    invoke-static {v0, v13}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v0

    if-nez p1, :cond_1d

    iget-wide v14, v6, LF72;->g:J

    :goto_15
    const/16 v1, 0x96

    const/4 v12, 0x0

    goto :goto_16

    :cond_1d
    if-eqz p2, :cond_1e

    iget-wide v14, v6, LF72;->h:J

    goto :goto_15

    :cond_1e
    if-eqz p9, :cond_1f

    iget-wide v14, v6, LF72;->e:J

    goto :goto_15

    :cond_1f
    iget-wide v14, v6, LF72;->f:J

    goto :goto_15

    :goto_16
    invoke-static {v1, v12, v2, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v14, v15, v1, v13, v2}, LgV1;->a(JLlf2;LXB;I)Ld02;

    move-result-object v20

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFp;

    iget v1, v0, LFp;->a:F

    iget-object v0, v0, LFp;->b:LAX1;

    invoke-static {v5, v1, v0, v7}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v0

    new-instance v16, LqK0;

    const/16 v17, 0x0

    const/16 v18, 0x4

    const-class v19, Ld02;

    const-string v21, "value"

    const-string v22, "getValue()Ljava/lang/Object;"

    invoke-direct/range {v16 .. v22}, LqK0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v16

    new-instance v2, LI72;

    invoke-direct {v2, v1}, LI72;-><init>(LqK0;)V

    new-instance v1, Le3;

    const/16 v3, 0x14

    invoke-direct {v1, v3, v7, v2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v1}, Luh0;->s(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v13, v1}, Lbq;->a(Lh11;LXB;I)V

    :goto_17
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_20

    new-instance v0, Lzh1;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    invoke-direct/range {v0 .. v11}, Lzh1;-><init>(LBh1;ZZLSx0;Lh11;LF72;LAS1;FFII)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_20
    return-void
.end method

.method public final b(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLPp2;LSx0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;Lrk1;LwB;LXB;I)V
    .locals 33

    move/from16 v15, p15

    move-object/from16 v0, p14

    check-cast v0, LfC;

    const v1, -0x14e35297

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v15, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v15

    goto :goto_1

    :cond_1
    move-object/from16 v1, p1

    move v4, v15

    :goto_1
    and-int/lit8 v5, v15, 0x30

    if-nez v5, :cond_3

    move-object/from16 v5, p2

    invoke-virtual {v0, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v4, v8

    goto :goto_3

    :cond_3
    move-object/from16 v5, p2

    :goto_3
    and-int/lit16 v8, v15, 0x180

    const/16 v10, 0x100

    if-nez v8, :cond_5

    move/from16 v8, p3

    invoke-virtual {v0, v8}, LfC;->g(Z)Z

    move-result v11

    if-eqz v11, :cond_4

    move v11, v10

    goto :goto_4

    :cond_4
    const/16 v11, 0x80

    :goto_4
    or-int/2addr v4, v11

    goto :goto_5

    :cond_5
    move/from16 v8, p3

    :goto_5
    and-int/lit16 v11, v15, 0xc00

    const/16 v12, 0x400

    const/16 v13, 0x800

    if-nez v11, :cond_7

    move/from16 v11, p4

    invoke-virtual {v0, v11}, LfC;->g(Z)Z

    move-result v14

    if-eqz v14, :cond_6

    move v14, v13

    goto :goto_6

    :cond_6
    move v14, v12

    :goto_6
    or-int/2addr v4, v14

    goto :goto_7

    :cond_7
    move/from16 v11, p4

    :goto_7
    and-int/lit16 v14, v15, 0x6000

    const/16 v16, 0x2000

    const/16 v17, 0x4000

    if-nez v14, :cond_9

    move-object/from16 v14, p5

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_8

    move/from16 v18, v17

    goto :goto_8

    :cond_8
    move/from16 v18, v16

    :goto_8
    or-int v4, v4, v18

    goto :goto_9

    :cond_9
    move-object/from16 v14, p5

    :goto_9
    const/high16 v18, 0x30000

    and-int v18, v15, v18

    const/high16 v19, 0x10000

    move-object/from16 v2, p6

    if-nez v18, :cond_b

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_a

    const/high16 v18, 0x20000

    goto :goto_a

    :cond_a
    move/from16 v18, v19

    :goto_a
    or-int v4, v4, v18

    :cond_b
    const/high16 v18, 0x180000

    and-int v18, v15, v18

    move/from16 v3, p7

    if-nez v18, :cond_d

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v20

    if-eqz v20, :cond_c

    const/high16 v20, 0x100000

    goto :goto_b

    :cond_c
    const/high16 v20, 0x80000

    :goto_b
    or-int v4, v4, v20

    :cond_d
    const/high16 v20, 0xc00000

    and-int v21, v15, v20

    move-object/from16 v6, p8

    if-nez v21, :cond_f

    invoke-virtual {v0, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_e

    const/high16 v22, 0x800000

    goto :goto_c

    :cond_e
    const/high16 v22, 0x400000

    :goto_c
    or-int v4, v4, v22

    :cond_f
    const/high16 v22, 0x6000000

    and-int v22, v15, v22

    move-object/from16 v7, p9

    if-nez v22, :cond_11

    invoke-virtual {v0, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_10

    const/high16 v23, 0x4000000

    goto :goto_d

    :cond_10
    const/high16 v23, 0x2000000

    :goto_d
    or-int v4, v4, v23

    :cond_11
    const/high16 v23, 0x30000000

    and-int v23, v15, v23

    const/4 v9, 0x0

    if-nez v23, :cond_13

    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_12

    const/high16 v23, 0x20000000

    goto :goto_e

    :cond_12
    const/high16 v23, 0x10000000

    :goto_e
    or-int v4, v4, v23

    :cond_13
    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_14

    const/16 v18, 0x4

    goto :goto_f

    :cond_14
    const/16 v18, 0x2

    :goto_f
    const/high16 v23, 0xd80000

    or-int v18, v23, v18

    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_15

    const/16 v21, 0x20

    goto :goto_10

    :cond_15
    const/16 v21, 0x10

    :goto_10
    or-int v18, v18, v21

    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_16

    move v9, v10

    goto :goto_11

    :cond_16
    const/16 v9, 0x80

    :goto_11
    or-int v9, v18, v9

    move-object/from16 v10, p10

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_17

    move v12, v13

    :cond_17
    or-int/2addr v9, v12

    move-object/from16 v12, p11

    invoke-virtual {v0, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_18

    move/from16 v16, v17

    :cond_18
    or-int v9, v9, v16

    or-int v9, v9, v19

    const v13, 0x12492493

    and-int/2addr v13, v4

    move-object/from16 v29, v0

    const v0, 0x12492492

    if-ne v13, v0, :cond_1a

    const v0, 0x492493

    and-int/2addr v0, v9

    const v13, 0x492492

    if-ne v0, v13, :cond_1a

    invoke-virtual/range {v29 .. v29}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_19

    goto :goto_12

    :cond_19
    invoke-virtual/range {v29 .. v29}, LfC;->R()V

    move-object/from16 v13, p12

    goto/16 :goto_15

    :cond_1a
    :goto_12
    invoke-virtual/range {v29 .. v29}, LfC;->T()V

    and-int/lit8 v0, v15, 0x1

    const v13, -0x70001

    if-eqz v0, :cond_1c

    invoke-virtual/range {v29 .. v29}, LfC;->y()Z

    move-result v0

    if-eqz v0, :cond_1b

    goto :goto_13

    :cond_1b
    invoke-virtual/range {v29 .. v29}, LfC;->R()V

    and-int v0, v9, v13

    move-object/from16 v26, p12

    goto :goto_14

    :cond_1c
    :goto_13
    sget v0, LS72;->b:F

    move/from16 p14, v13

    new-instance v13, Ltk1;

    invoke-direct {v13, v0, v0, v0, v0}, Ltk1;-><init>(FFFF)V

    and-int v0, v9, p14

    move-object/from16 v26, v13

    :goto_14
    invoke-virtual/range {v29 .. v29}, LfC;->q()V

    shl-int/lit8 v9, v4, 0x3

    and-int/lit8 v13, v9, 0x70

    or-int/lit8 v13, v13, 0x6

    and-int/lit16 v9, v9, 0x380

    or-int/2addr v9, v13

    shr-int/lit8 v13, v4, 0x3

    move/from16 p12, v0

    and-int/lit16 v0, v13, 0x1c00

    or-int/2addr v0, v9

    shr-int/lit8 v9, v4, 0x9

    const v16, 0xe000

    and-int v17, v9, v16

    or-int v0, v0, v17

    const/high16 v17, 0x70000

    and-int v17, v9, v17

    or-int v0, v0, v17

    const/high16 v17, 0x380000

    and-int v18, v9, v17

    or-int v0, v0, v18

    shl-int/lit8 v18, p12, 0x15

    const/high16 v19, 0x1c00000

    and-int v19, v18, v19

    or-int v0, v0, v19

    const/high16 v19, 0xe000000

    and-int v19, v18, v19

    or-int v0, v0, v19

    const/high16 v19, 0x70000000

    and-int v18, v18, v19

    or-int v30, v0, v18

    shr-int/lit8 v0, p12, 0x9

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v18, v4, 0x6

    and-int/lit8 v18, v18, 0x70

    or-int v0, v0, v18

    and-int/lit16 v4, v4, 0x380

    or-int/2addr v0, v4

    and-int/lit16 v4, v9, 0x1c00

    or-int/2addr v0, v4

    and-int v4, v13, v16

    or-int/2addr v0, v4

    shl-int/lit8 v4, p12, 0x6

    and-int v4, v4, v17

    or-int/2addr v0, v4

    or-int v31, v0, v20

    move-object/from16 v28, p13

    move-object/from16 v16, v1

    move-object/from16 v25, v2

    move/from16 v24, v3

    move-object/from16 v17, v5

    move-object/from16 v19, v6

    move-object/from16 v20, v7

    move/from16 v23, v8

    move-object/from16 v21, v10

    move/from16 v22, v11

    move-object/from16 v27, v12

    move-object/from16 v18, v14

    invoke-static/range {v16 .. v31}, LS72;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function2;LPp2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLSx0;Lrk1;LF72;LwB;LXB;II)V

    move-object/from16 v13, v26

    :goto_15
    invoke-virtual/range {v29 .. v29}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_1d

    move-object v1, v0

    new-instance v0, LAh1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v14, p13

    move-object/from16 v32, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v15}, LAh1;-><init>(LBh1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLPp2;LSx0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;Lrk1;LwB;I)V

    move-object/from16 v1, v32

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1d
    return-void
.end method
