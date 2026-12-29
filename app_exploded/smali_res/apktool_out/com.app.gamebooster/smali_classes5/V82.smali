.class public abstract LV82;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Llm1;->q:Llm1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LV82;->a:LYC;

    return-void
.end method

.method public static final a(LF92;LwB;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, -0x1b6f9f5f

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_2

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    :cond_2
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_4

    invoke-virtual {p2}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_3

    :cond_4
    :goto_2
    sget-object v1, LV82;->a:LYC;

    invoke-virtual {p2, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF92;

    invoke-virtual {v2, p0}, LF92;->d(LF92;)LF92;

    move-result-object v2

    invoke-virtual {v1, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    and-int/lit8 v0, v0, 0x70

    const/16 v2, 0x8

    or-int/2addr v0, v2

    invoke-static {v1, p1, p2, v0}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_3
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_5

    new-instance v0, LVK;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, p3, v1}, LVK;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static final b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V
    .locals 31

    move/from16 v0, p19

    move/from16 v1, p20

    move/from16 v2, p21

    move-object/from16 v3, p18

    check-cast v3, LfC;

    const v4, -0x7a7e7926

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v0, 0x6

    if-nez v4, :cond_1

    move-object/from16 v4, p0

    invoke-virtual {v3, v4}, LfC;->f(Ljava/lang/Object;)Z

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
    move-object/from16 v4, p0

    move v5, v0

    :goto_1
    and-int/lit8 v6, v2, 0x2

    if-eqz v6, :cond_3

    or-int/lit8 v5, v5, 0x30

    :cond_2
    move-object/from16 v9, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v9, v0, 0x30

    if-nez v9, :cond_2

    move-object/from16 v9, p1

    invoke-virtual {v3, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x20

    goto :goto_2

    :cond_4
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v5, v10

    :goto_3
    and-int/lit8 v10, v2, 0x4

    if-eqz v10, :cond_6

    or-int/lit16 v5, v5, 0x180

    :cond_5
    move-wide/from16 v11, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v11, v0, 0x180

    if-nez v11, :cond_5

    move-wide/from16 v11, p2

    invoke-virtual {v3, v11, v12}, LfC;->e(J)Z

    move-result v13

    if-eqz v13, :cond_7

    const/16 v13, 0x100

    goto :goto_4

    :cond_7
    const/16 v13, 0x80

    :goto_4
    or-int/2addr v5, v13

    :goto_5
    and-int/lit8 v13, v2, 0x8

    if-eqz v13, :cond_8

    or-int/lit16 v5, v5, 0xc00

    move-wide/from16 v8, p4

    goto :goto_7

    :cond_8
    and-int/lit16 v7, v0, 0xc00

    move-wide/from16 v8, p4

    if-nez v7, :cond_a

    invoke-virtual {v3, v8, v9}, LfC;->e(J)Z

    move-result v16

    if-eqz v16, :cond_9

    const/16 v16, 0x800

    goto :goto_6

    :cond_9
    const/16 v16, 0x400

    :goto_6
    or-int v5, v5, v16

    :cond_a
    :goto_7
    const v16, 0x36000

    or-int v17, v5, v16

    and-int/lit8 v18, v2, 0x40

    const/high16 v19, 0x80000

    const/high16 v20, 0x100000

    const/high16 v21, 0x180000

    if-eqz v18, :cond_c

    const v17, 0x1b6000

    or-int v17, v5, v17

    :cond_b
    move-object/from16 v5, p6

    goto :goto_9

    :cond_c
    and-int v5, v0, v21

    if-nez v5, :cond_b

    move-object/from16 v5, p6

    invoke-virtual {v3, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_d

    move/from16 v22, v20

    goto :goto_8

    :cond_d
    move/from16 v22, v19

    :goto_8
    or-int v17, v17, v22

    :goto_9
    const/high16 v22, 0xc00000

    or-int v22, v17, v22

    and-int/lit16 v7, v2, 0x100

    if-eqz v7, :cond_e

    const/high16 v22, 0x6c00000

    or-int v22, v17, v22

    move-object/from16 v14, p9

    goto :goto_b

    :cond_e
    const/high16 v17, 0x6000000

    and-int v17, v0, v17

    move-object/from16 v14, p9

    if-nez v17, :cond_10

    invoke-virtual {v3, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_f

    const/high16 v24, 0x4000000

    goto :goto_a

    :cond_f
    const/high16 v24, 0x2000000

    :goto_a
    or-int v22, v22, v24

    :cond_10
    :goto_b
    and-int/lit16 v15, v2, 0x200

    const/high16 v25, 0x30000000

    if-eqz v15, :cond_11

    or-int v22, v22, v25

    move-object/from16 v0, p10

    goto :goto_d

    :cond_11
    and-int v25, v0, v25

    move-object/from16 v0, p10

    if-nez v25, :cond_13

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_12

    const/high16 v25, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v25, 0x10000000

    :goto_c
    or-int v22, v22, v25

    :cond_13
    :goto_d
    or-int/lit8 v25, v1, 0x6

    and-int/lit16 v0, v2, 0x800

    if-eqz v0, :cond_14

    or-int/lit8 v25, v1, 0x36

    move/from16 v26, v0

    :goto_e
    move/from16 v0, v25

    goto :goto_10

    :cond_14
    and-int/lit8 v26, v1, 0x30

    if-nez v26, :cond_16

    move/from16 v26, v0

    move/from16 v0, p13

    invoke-virtual {v3, v0}, LfC;->d(I)Z

    move-result v27

    if-eqz v27, :cond_15

    const/16 v23, 0x20

    goto :goto_f

    :cond_15
    const/16 v23, 0x10

    :goto_f
    or-int v25, v25, v23

    goto :goto_e

    :cond_16
    move/from16 v26, v0

    move/from16 v0, p13

    goto :goto_e

    :goto_10
    or-int/lit16 v4, v0, 0x180

    move/from16 v23, v4

    and-int/lit16 v4, v2, 0x2000

    if-eqz v4, :cond_17

    or-int/lit16 v0, v0, 0xd80

    move/from16 v17, v0

    move/from16 v0, p15

    goto :goto_12

    :cond_17
    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_19

    move/from16 v0, p15

    invoke-virtual {v3, v0}, LfC;->d(I)Z

    move-result v25

    if-eqz v25, :cond_18

    const/16 v17, 0x800

    goto :goto_11

    :cond_18
    const/16 v17, 0x400

    :goto_11
    or-int v17, v23, v17

    goto :goto_12

    :cond_19
    move/from16 v0, p15

    move/from16 v17, v23

    :goto_12
    or-int v16, v17, v16

    and-int v17, v1, v21

    const/high16 v21, 0x10000

    if-nez v17, :cond_1b

    and-int v17, v2, v21

    move-object/from16 v0, p17

    if-nez v17, :cond_1a

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_1a

    move/from16 v19, v20

    :cond_1a
    or-int v16, v16, v19

    goto :goto_13

    :cond_1b
    move-object/from16 v0, p17

    :goto_13
    const v17, 0x12492493

    and-int v0, v22, v17

    const v1, 0x12492492

    if-ne v0, v1, :cond_1d

    const v0, 0x92493

    and-int v0, v16, v0

    const v1, 0x92492

    if-ne v0, v1, :cond_1d

    invoke-virtual {v3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_14

    :cond_1c
    invoke-virtual {v3}, LfC;->R()V

    move-object/from16 v1, p10

    move/from16 v20, p13

    move/from16 v15, p14

    move/from16 v16, p15

    move/from16 v17, p16

    move-object/from16 v18, p17

    move-object v0, v3

    move-object v7, v5

    move-wide v5, v8

    move-wide v10, v11

    move-object/from16 v3, p1

    move-wide/from16 v8, p7

    move-wide/from16 v12, p11

    goto/16 :goto_20

    :cond_1d
    :goto_14
    invoke-virtual {v3}, LfC;->T()V

    and-int/lit8 v0, p19, 0x1

    const v1, -0x380001

    if-eqz v0, :cond_20

    invoke-virtual {v3}, LfC;->y()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_15

    :cond_1e
    invoke-virtual {v3}, LfC;->R()V

    and-int v0, v2, v21

    if-eqz v0, :cond_1f

    and-int v16, v16, v1

    :cond_1f
    move-object/from16 v0, p1

    move-object/from16 v6, p10

    move/from16 v1, p13

    move/from16 v7, p14

    move/from16 v4, p15

    move/from16 v17, p16

    move-object/from16 v18, p17

    move-wide v10, v11

    move/from16 v19, v16

    move-wide/from16 v12, p7

    move-wide/from16 v15, p11

    goto :goto_1c

    :cond_20
    :goto_15
    if-eqz v6, :cond_21

    sget-object v0, Le11;->a:Le11;

    goto :goto_16

    :cond_21
    move-object/from16 v0, p1

    :goto_16
    if-eqz v10, :cond_22

    sget-wide v10, Lzz;->g:J

    goto :goto_17

    :cond_22
    move-wide v10, v11

    :goto_17
    if-eqz v13, :cond_23

    sget-wide v8, LM92;->c:J

    :cond_23
    const/4 v6, 0x0

    if-eqz v18, :cond_24

    move-object v5, v6

    :cond_24
    sget-wide v12, LM92;->c:J

    if-eqz v7, :cond_25

    move-object v14, v6

    :cond_25
    if-eqz v15, :cond_26

    goto :goto_18

    :cond_26
    move-object/from16 v6, p10

    :goto_18
    const/4 v7, 0x1

    if-eqz v26, :cond_27

    move v15, v7

    goto :goto_19

    :cond_27
    move/from16 v15, p13

    :goto_19
    if-eqz v4, :cond_28

    const v4, 0x7fffffff

    goto :goto_1a

    :cond_28
    move/from16 v4, p15

    :goto_1a
    and-int v17, v2, v21

    if-eqz v17, :cond_29

    move/from16 p18, v1

    sget-object v1, LV82;->a:LYC;

    invoke-virtual {v3, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF92;

    and-int v16, v16, p18

    move-object/from16 v18, v1

    :goto_1b
    move/from16 v17, v7

    move v1, v15

    move/from16 v19, v16

    move-wide v15, v12

    goto :goto_1c

    :cond_29
    move-object/from16 v18, p17

    goto :goto_1b

    :goto_1c
    invoke-virtual {v3}, LfC;->q()V

    move-object/from16 p18, v0

    const v0, -0x6cf36ecd

    invoke-virtual {v3, v0}, LfC;->Y(I)V

    const-wide/16 v20, 0x10

    cmp-long v0, v10, v20

    move/from16 p1, v0

    if-eqz p1, :cond_2a

    move/from16 v20, v1

    move-wide/from16 v23, v10

    const/4 v0, 0x0

    goto :goto_1f

    :cond_2a
    const v0, -0x6cf36bc8

    invoke-virtual {v3, v0}, LfC;->Y(I)V

    invoke-virtual/range {v18 .. v18}, LF92;->b()J

    move-result-wide v23

    cmp-long v0, v23, v20

    if-eqz v0, :cond_2b

    move/from16 v20, v1

    :goto_1d
    const/4 v0, 0x0

    goto :goto_1e

    :cond_2b
    sget-object v0, LIE;->a:LYC;

    invoke-virtual {v3, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    move/from16 v20, v1

    iget-wide v0, v0, Lzz;->a:J

    move-wide/from16 v23, v0

    goto :goto_1d

    :goto_1e
    invoke-virtual {v3, v0}, LfC;->p(Z)V

    :goto_1f
    invoke-virtual {v3, v0}, LfC;->p(Z)V

    if-eqz v6, :cond_2c

    iget v0, v6, LJ62;->a:I

    :cond_2c
    const/4 v1, 0x0

    const v21, 0xfd6f50

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    move/from16 p12, v0

    move-object/from16 p16, v1

    move-object/from16 p6, v5

    move-wide/from16 p4, v8

    move-wide/from16 p7, v12

    move-object/from16 p11, v14

    move-wide/from16 p13, v15

    move-object/from16 p1, v18

    move/from16 p17, v21

    move-wide/from16 p2, v23

    move-wide/from16 p9, v25

    move-object/from16 p15, v27

    invoke-static/range {p1 .. p17}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v0

    move-object/from16 v1, p1

    and-int/lit8 v18, v22, 0x7e

    move-object/from16 p3, v0

    shr-int/lit8 v0, v19, 0x6

    and-int/lit16 v0, v0, 0x1c00

    or-int v0, v18, v0

    shl-int/lit8 v18, v19, 0x9

    const v19, 0xe000

    and-int v19, v18, v19

    or-int v0, v0, v19

    const/high16 v19, 0x70000

    and-int v19, v18, v19

    or-int v0, v0, v19

    const/high16 v19, 0x380000

    and-int v19, v18, v19

    or-int v0, v0, v19

    const/high16 v19, 0x1c00000

    and-int v18, v18, v19

    or-int v0, v0, v18

    move-object/from16 p1, p0

    move-object/from16 p2, p18

    move/from16 p9, v0

    move-object/from16 p8, v3

    move/from16 p6, v4

    move/from16 p5, v7

    move/from16 p7, v17

    move/from16 p4, v20

    invoke-static/range {p1 .. p9}, LUv2;->d(Ljava/lang/String;Lh11;LF92;IZIILXB;I)V

    move-object/from16 v3, p2

    move-object/from16 v0, p8

    move-object/from16 v18, v1

    move-object v1, v6

    move-wide/from16 v29, v15

    move/from16 v16, v4

    move v15, v7

    move-object v7, v5

    move-wide v5, v8

    move-wide v8, v12

    move-wide/from16 v12, v29

    :goto_20
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_2d

    move-object v4, v0

    new-instance v0, LU82;

    move/from16 v19, p19

    move/from16 v21, v2

    move-object v2, v3

    move-object/from16 v28, v4

    move-wide v3, v10

    move-object v10, v14

    move/from16 v14, v20

    move/from16 v20, p20

    move-object v11, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v21}, LU82;-><init>(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;III)V

    move-object/from16 v4, v28

    iput-object v0, v4, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_2d
    return-void
.end method
