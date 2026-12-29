.class public abstract LIh1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x4

    int-to-float v0, v0

    sput v0, LIh1;->a:F

    sget-object v0, LMg2;->a:Lcg0;

    sget-wide v0, LMg2;->l:J

    invoke-static {v0, v1}, LyB2;->l(J)V

    const-wide v2, 0xff00000000L

    and-long/2addr v2, v0

    invoke-static {v0, v1}, LM92;->c(J)F

    move-result v0

    const/4 v1, 0x2

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-static {v0, v2, v3}, LyB2;->Q(FJ)J

    move-result-wide v0

    sput-wide v0, LIh1;->b:J

    return-void
.end method

.method public static final a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLPp2;LDG0;LdG0;ZIILAS1;LF72;LXB;I)V
    .locals 36

    move/from16 v4, p8

    move-object/from16 v5, p16

    move/from16 v0, p18

    move-object/from16 v1, p17

    check-cast v1, LfC;

    const v2, -0x5d9b0e30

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

    move-object/from16 v7, p1

    if-nez v3, :cond_3

    invoke-virtual {v1, v7}, LfC;->h(Ljava/lang/Object;)Z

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

    const/16 v8, 0x80

    const/16 v9, 0x100

    if-nez v3, :cond_5

    move-object/from16 v3, p2

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    move v10, v9

    goto :goto_3

    :cond_4
    move v10, v8

    :goto_3
    or-int/2addr v2, v10

    goto :goto_4

    :cond_5
    move-object/from16 v3, p2

    :goto_4
    or-int/lit16 v10, v2, 0x6c00

    const/high16 v11, 0x30000

    and-int/2addr v11, v0

    if-nez v11, :cond_6

    const v10, 0x16c00

    or-int/2addr v10, v2

    :cond_6
    const/high16 v2, 0x180000

    and-int/2addr v2, v0

    if-nez v2, :cond_8

    move-object/from16 v2, p5

    invoke-virtual {v1, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    const/high16 v11, 0x100000

    goto :goto_5

    :cond_7
    const/high16 v11, 0x80000

    :goto_5
    or-int/2addr v10, v11

    goto :goto_6

    :cond_8
    move-object/from16 v2, p5

    :goto_6
    const/high16 v11, 0xc00000

    and-int/2addr v11, v0

    if-nez v11, :cond_a

    move-object/from16 v11, p6

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    const/high16 v12, 0x800000

    goto :goto_7

    :cond_9
    const/high16 v12, 0x400000

    :goto_7
    or-int/2addr v10, v12

    goto :goto_8

    :cond_a
    move-object/from16 v11, p6

    :goto_8
    const/high16 v12, 0x36000000

    or-int/2addr v10, v12

    invoke-virtual {v1, v4}, LfC;->g(Z)Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0x800

    goto :goto_9

    :cond_b
    const/16 v12, 0x400

    :goto_9
    const v13, 0xc301b6

    or-int/2addr v12, v13

    move-object/from16 v15, p9

    invoke-virtual {v1, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_c

    const/16 v13, 0x4000

    goto :goto_a

    :cond_c
    const/16 v13, 0x2000

    :goto_a
    or-int/2addr v12, v13

    const/high16 v13, 0x32180000

    or-int/2addr v12, v13

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_d

    move v8, v9

    :cond_d
    const/16 v9, 0x16

    or-int/2addr v8, v9

    const v9, 0x12492493

    and-int/2addr v10, v9

    const v13, 0x12492492

    if-ne v10, v13, :cond_f

    and-int/2addr v9, v12

    if-ne v9, v13, :cond_f

    and-int/lit16 v8, v8, 0x93

    const/16 v9, 0x92

    if-ne v8, v9, :cond_f

    invoke-virtual {v1}, LfC;->A()Z

    move-result v8

    if-nez v8, :cond_e

    goto :goto_b

    :cond_e
    invoke-virtual {v1}, LfC;->R()V

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v12, p11

    move/from16 v14, p13

    move/from16 v15, p14

    move-object/from16 v16, p15

    move-object v2, v1

    goto/16 :goto_12

    :cond_f
    :goto_b
    invoke-virtual {v1}, LfC;->T()V

    and-int/lit8 v8, v0, 0x1

    if-eqz v8, :cond_11

    invoke-virtual {v1}, LfC;->y()Z

    move-result v8

    if-eqz v8, :cond_10

    goto :goto_c

    :cond_10
    invoke-virtual {v1}, LfC;->R()V

    move/from16 v8, p3

    move-object/from16 v9, p4

    move-object/from16 v11, p11

    move/from16 v13, p13

    move/from16 v14, p14

    move-object/from16 v19, p15

    goto :goto_e

    :cond_11
    :goto_c
    sget-object v8, LV82;->a:LYC;

    invoke-virtual {v1, v8}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LF92;

    const/4 v9, 0x1

    if-eqz p12, :cond_12

    move v10, v9

    goto :goto_d

    :cond_12
    const v10, 0x7fffffff

    :goto_d
    sget-object v12, LBh1;->a:LBh1;

    const/4 v12, 0x3

    invoke-static {v1, v12}, LgT1;->a(LXB;I)LAS1;

    move-result-object v12

    sget-object v13, LdG0;->g:LdG0;

    move v14, v9

    move-object/from16 v19, v12

    move-object v11, v13

    move-object v9, v8

    move v8, v14

    move v13, v10

    :goto_e
    invoke-virtual {v1}, LfC;->q()V

    const v10, 0x1cf6244

    invoke-virtual {v1, v10}, LfC;->Y(I)V

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v12, LWB;->a:LZ81;

    if-ne v10, v12, :cond_13

    invoke-static {v1}, Lvk;->d(LfC;)Lt31;

    move-result-object v10

    :cond_13
    check-cast v10, Ls31;

    const/4 v12, 0x0

    invoke-virtual {v1, v12}, LfC;->p(Z)V

    const v12, 0x1cf7a22

    invoke-virtual {v1, v12}, LfC;->Y(I)V

    invoke-virtual {v9}, LF92;->b()J

    move-result-wide v16

    const-wide/16 v20, 0x10

    cmp-long v12, v16, v20

    if-eqz v12, :cond_14

    :goto_f
    move-wide/from16 v21, v16

    const/4 v12, 0x0

    goto :goto_11

    :cond_14
    const/4 v12, 0x0

    invoke-static {v10, v1, v12}, Lsh0;->x(LSx0;LXB;I)LV31;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    if-nez v8, :cond_15

    iget-wide v2, v5, LF72;->c:J

    :goto_10
    move-wide/from16 v16, v2

    goto :goto_f

    :cond_15
    if-eqz v4, :cond_16

    iget-wide v2, v5, LF72;->d:J

    goto :goto_10

    :cond_16
    if-eqz v12, :cond_17

    iget-wide v2, v5, LF72;->a:J

    goto :goto_10

    :cond_17
    iget-wide v2, v5, LF72;->b:J

    goto :goto_10

    :goto_11
    invoke-virtual {v1, v12}, LfC;->p(Z)V

    new-instance v20, LF92;

    const-wide/16 v30, 0x0

    const v32, 0xfffffe

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    invoke-direct/range {v20 .. v32}, LF92;-><init>(JJLoc0;LIb0;JIJI)V

    move-object/from16 v2, v20

    invoke-virtual {v9, v2}, LF92;->d(LF92;)LF92;

    move-result-object v2

    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v1, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcR;

    sget-object v12, LA92;->a:LYC;

    iget-object v0, v5, LF72;->k:Lz92;

    invoke-virtual {v12, v0}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    move-object v12, v0

    new-instance v0, LEh1;

    move-object/from16 v17, p6

    move-object/from16 v18, p7

    move-object/from16 v33, v1

    move-object/from16 v20, v9

    move-object/from16 v16, v10

    move-object/from16 v34, v12

    move-object/from16 v1, p2

    move-object/from16 v10, p10

    move/from16 v12, p12

    move-object v9, v2

    move-object/from16 v2, p5

    invoke-direct/range {v0 .. v19}, LEh1;-><init>(Lh11;Lkotlin/jvm/functions/Function2;LcR;ZLF72;LB82;Lkotlin/jvm/functions/Function1;ZLF92;LDG0;LdG0;ZIILPp2;Ls31;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;)V

    const v1, 0x6d21a690

    move-object/from16 v2, v33

    invoke-static {v1, v0, v2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    move-object/from16 v12, v34

    invoke-static {v12, v0, v2, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    move v4, v8

    move-object v12, v11

    move v15, v14

    move-object/from16 v16, v19

    move-object/from16 v5, v20

    move v14, v13

    :goto_12
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_18

    move-object v1, v0

    new-instance v0, LFh1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v13, p12

    move-object/from16 v17, p16

    move/from16 v18, p18

    move-object/from16 v35, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v18}, LFh1;-><init>(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLPp2;LDG0;LdG0;ZIILAS1;LF72;I)V

    move-object/from16 v1, v35

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_18
    return-void
.end method

.method public static final b(Lkotlin/jvm/functions/Function2;LHe0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;LwB;Lkotlin/jvm/functions/Function2;Lrk1;LXB;II)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v14, p14

    move/from16 v15, p15

    sget-object v0, LyV0;->f:LDn;

    move-object/from16 v16, v0

    sget-object v0, LyV0;->b:LDn;

    move-object/from16 v17, v0

    move-object/from16 v0, p13

    check-cast v0, LfC;

    const v13, 0x53f0cda1

    invoke-virtual {v0, v13}, LfC;->a0(I)LfC;

    and-int/lit8 v13, v14, 0x6

    move/from16 p13, v13

    sget-object v13, Le11;->a:Le11;

    if-nez p13, :cond_1

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_0

    const/16 v19, 0x4

    goto :goto_0

    :cond_0
    const/16 v19, 0x2

    :goto_0
    or-int v19, v14, v19

    goto :goto_1

    :cond_1
    move/from16 v19, v14

    :goto_1
    and-int/lit8 v20, v14, 0x30

    const/16 v21, 0x10

    const/16 v22, 0x20

    if-nez v20, :cond_3

    invoke-virtual {v0, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_2

    move/from16 v20, v22

    goto :goto_2

    :cond_2
    move/from16 v20, v21

    :goto_2
    or-int v19, v19, v20

    :cond_3
    and-int/lit16 v12, v14, 0x180

    const/16 v20, 0x80

    const/16 v23, 0x100

    if-nez v12, :cond_5

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    move/from16 v12, v23

    goto :goto_3

    :cond_4
    move/from16 v12, v20

    :goto_3
    or-int v19, v19, v12

    :cond_5
    and-int/lit16 v12, v14, 0xc00

    const/16 v24, 0x400

    move/from16 v25, v12

    if-nez v25, :cond_7

    invoke-virtual {v0, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_6

    const/16 v25, 0x800

    goto :goto_4

    :cond_6
    move/from16 v25, v24

    :goto_4
    or-int v19, v19, v25

    :cond_7
    and-int/lit16 v12, v14, 0x6000

    if-nez v12, :cond_9

    invoke-virtual {v0, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x4000

    goto :goto_5

    :cond_8
    const/16 v12, 0x2000

    :goto_5
    or-int v19, v19, v12

    :cond_9
    const/high16 v12, 0x30000

    and-int/2addr v12, v14

    if-nez v12, :cond_b

    invoke-virtual {v0, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    const/high16 v12, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v12, 0x10000

    :goto_6
    or-int v19, v19, v12

    :cond_b
    const/high16 v12, 0x180000

    and-int/2addr v12, v14

    if-nez v12, :cond_d

    invoke-virtual {v0, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_c

    const/high16 v12, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v12, 0x80000

    :goto_7
    or-int v19, v19, v12

    :cond_d
    const/high16 v12, 0xc00000

    and-int/2addr v12, v14

    if-nez v12, :cond_f

    invoke-virtual {v0, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    const/high16 v12, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v12, 0x400000

    :goto_8
    or-int v19, v19, v12

    :cond_f
    const/high16 v12, 0x6000000

    and-int/2addr v12, v14

    move/from16 v26, v12

    if-nez v26, :cond_11

    invoke-virtual {v0, v8}, LfC;->g(Z)Z

    move-result v26

    if-eqz v26, :cond_10

    const/high16 v26, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v26, 0x2000000

    :goto_9
    or-int v19, v19, v26

    :cond_11
    const/high16 v26, 0x30000000

    and-int v26, v14, v26

    if-nez v26, :cond_13

    invoke-virtual {v0, v9}, LfC;->c(F)Z

    move-result v26

    if-eqz v26, :cond_12

    const/high16 v26, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v26, 0x10000000

    :goto_a
    or-int v19, v19, v26

    :cond_13
    and-int/lit8 v26, v15, 0x6

    if-nez v26, :cond_15

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_14

    const/16 v26, 0x4

    goto :goto_b

    :cond_14
    const/16 v26, 0x2

    :goto_b
    or-int v26, v15, v26

    goto :goto_c

    :cond_15
    move/from16 v26, v15

    :goto_c
    and-int/lit8 v28, v15, 0x30

    if-nez v28, :cond_17

    invoke-virtual {v0, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_16

    move/from16 v21, v22

    :cond_16
    or-int v26, v26, v21

    :cond_17
    and-int/lit16 v12, v15, 0x180

    if-nez v12, :cond_19

    move-object/from16 v12, p11

    invoke-virtual {v0, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_18

    move/from16 v20, v23

    :cond_18
    or-int v26, v26, v20

    goto :goto_d

    :cond_19
    move-object/from16 v12, p11

    :goto_d
    and-int/lit16 v14, v15, 0xc00

    if-nez v14, :cond_1b

    move-object/from16 v14, p12

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_1a

    const/16 v24, 0x800

    :cond_1a
    or-int v26, v26, v24

    :goto_e
    move/from16 v15, v26

    goto :goto_f

    :cond_1b
    move-object/from16 v14, p12

    goto :goto_e

    :goto_f
    const v20, 0x12492493

    and-int v12, v19, v20

    const v3, 0x12492492

    if-ne v12, v3, :cond_1d

    and-int/lit16 v3, v15, 0x493

    const/16 v12, 0x492

    if-ne v3, v12, :cond_1d

    invoke-virtual {v0}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_1c

    goto :goto_10

    :cond_1c
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v4, p2

    move-object/from16 v12, p11

    move-object v6, v1

    move v7, v9

    goto/16 :goto_2b

    :cond_1d
    :goto_10
    and-int/lit8 v3, v15, 0xe

    const/4 v12, 0x4

    if-ne v3, v12, :cond_1e

    const/4 v3, 0x1

    goto :goto_11

    :cond_1e
    const/4 v3, 0x0

    :goto_11
    const/high16 v12, 0xe000000

    and-int v12, v19, v12

    move/from16 v18, v3

    const/high16 v3, 0x4000000

    if-ne v12, v3, :cond_1f

    const/4 v3, 0x1

    goto :goto_12

    :cond_1f
    const/4 v3, 0x0

    :goto_12
    or-int v3, v18, v3

    const/high16 v12, 0x70000000

    and-int v12, v19, v12

    move/from16 v18, v3

    const/high16 v3, 0x20000000

    if-ne v12, v3, :cond_20

    const/4 v3, 0x1

    goto :goto_13

    :cond_20
    const/4 v3, 0x0

    :goto_13
    or-int v3, v18, v3

    and-int/lit16 v12, v15, 0x1c00

    move/from16 v18, v3

    const/16 v3, 0x800

    if-ne v12, v3, :cond_21

    const/4 v3, 0x1

    goto :goto_14

    :cond_21
    const/4 v3, 0x0

    :goto_14
    or-int v3, v18, v3

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v3, :cond_22

    sget-object v3, LWB;->a:LZ81;

    if-ne v12, v3, :cond_23

    :cond_22
    new-instance v12, LKh1;

    invoke-direct {v12, v10, v8, v9, v14}, LKh1;-><init>(Lkotlin/jvm/functions/Function1;ZFLrk1;)V

    invoke-virtual {v0, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_23
    check-cast v12, LKh1;

    sget-object v3, LTC;->n:LD02;

    invoke-virtual {v0, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LbJ0;

    iget-wide v8, v0, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v0, v13}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    sget-object v18, LUB;->S8:LTB;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v18, v15

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v1, v0, LfC;->S:Z

    if-eqz v1, :cond_24

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_15

    :cond_24
    invoke-virtual {v0}, LfC;->m0()V

    :goto_15
    sget-object v1, LTB;->f:LAb;

    invoke-static {v0, v12, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v12, LTB;->e:LAb;

    invoke-static {v0, v9, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->g:LAb;

    iget-boolean v2, v0, LfC;->S:Z

    if-nez v2, :cond_25

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v2, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_26

    :cond_25
    invoke-static {v8, v0, v8, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_26
    sget-object v2, LTB;->d:LAb;

    invoke-static {v0, v10, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v7, v18, 0x3

    and-int/lit8 v7, v7, 0xe

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v11, v0, v7}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const v7, 0xeec5941

    invoke-virtual {v0, v7}, LfC;->Y(I)V

    if-eqz v4, :cond_2a

    const-string v7, "Leading"

    invoke-static {v13, v7}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v7

    sget-object v8, LS72;->i:Lh11;

    invoke-interface {v7, v8}, Lh11;->then(Lh11;)Lh11;

    move-result-object v7

    move-object/from16 v8, v16

    const/4 v10, 0x0

    invoke-static {v10, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v5, v0, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v0, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_27

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_16

    :cond_27
    invoke-virtual {v0}, LfC;->m0()V

    :goto_16
    invoke-static {v0, v11, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v6, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v6, v0, LfC;->S:Z

    if-nez v6, :cond_28

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_29

    :cond_28
    invoke-static {v5, v0, v5, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_29
    invoke-static {v0, v7, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v5, v19, 0xc

    and-int/lit8 v5, v5, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, v0, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_17
    const/4 v10, 0x0

    goto :goto_18

    :cond_2a
    move-object/from16 v8, v16

    goto :goto_17

    :goto_18
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    const v5, 0xeec7ce4

    invoke-virtual {v0, v5}, LfC;->Y(I)V

    if-eqz p4, :cond_2e

    const-string v5, "Trailing"

    invoke-static {v13, v5}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v5

    sget-object v6, LS72;->i:Lh11;

    invoke-interface {v5, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v5

    invoke-static {v10, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    iget-wide v7, v0, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v0, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_2b

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_19

    :cond_2b
    invoke-virtual {v0}, LfC;->m0()V

    :goto_19
    invoke-static {v0, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v8, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v6, v0, LfC;->S:Z

    if-nez v6, :cond_2c

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2d

    :cond_2c
    invoke-static {v7, v0, v7, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_2d
    invoke-static {v0, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v5, v19, 0xf

    and-int/lit8 v5, v5, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v6, p4

    invoke-interface {v6, v0, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    const/4 v10, 0x0

    goto :goto_1a

    :cond_2e
    move-object/from16 v6, p4

    :goto_1a
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    invoke-static {v14, v3}, LH02;->j(Lrk1;LbJ0;)F

    move-result v5

    invoke-static {v14, v3}, LH02;->i(Lrk1;LbJ0;)F

    move-result v3

    if-eqz v4, :cond_2f

    sget v7, LS72;->c:F

    sub-float/2addr v5, v7

    int-to-float v7, v10

    cmpg-float v8, v5, v7

    if-gez v8, :cond_2f

    move v5, v7

    :cond_2f
    move/from16 v24, v5

    if-eqz v6, :cond_30

    sget v5, LS72;->c:F

    sub-float/2addr v3, v5

    int-to-float v5, v10

    cmpg-float v7, v3, v5

    if-gez v7, :cond_30

    move v3, v5

    :cond_30
    const v5, 0xeecf47a

    invoke-virtual {v0, v5}, LfC;->Y(I)V

    const/4 v5, 0x0

    if-eqz p5, :cond_34

    const-string v7, "Prefix"

    invoke-static {v13, v7}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v7

    sget v8, LS72;->f:F

    const/4 v10, 0x2

    invoke-static {v7, v8, v5, v10}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v7

    invoke-static {v7}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v23

    sget v26, LS72;->e:F

    const/16 v27, 0x0

    const/16 v28, 0xa

    const/16 v25, 0x0

    invoke-static/range {v23 .. v28}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v7

    move-object/from16 v8, v17

    const/4 v10, 0x0

    invoke-static {v10, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v5, v0, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v0, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_31

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_1b

    :cond_31
    invoke-virtual {v0}, LfC;->m0()V

    :goto_1b
    invoke-static {v0, v11, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v6, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v6, v0, LfC;->S:Z

    if-nez v6, :cond_32

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_33

    :cond_32
    invoke-static {v5, v0, v5, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_33
    invoke-static {v0, v7, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v5, v19, 0x12

    and-int/lit8 v5, v5, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v6, p5

    invoke-interface {v6, v0, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_1c
    const/4 v10, 0x0

    goto :goto_1d

    :cond_34
    move-object/from16 v6, p5

    move-object/from16 v8, v17

    goto :goto_1c

    :goto_1d
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    const v5, 0xeed2338

    invoke-virtual {v0, v5}, LfC;->Y(I)V

    if-eqz p6, :cond_38

    const-string v5, "Suffix"

    invoke-static {v13, v5}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v5

    sget v7, LS72;->f:F

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v5, v7, v10, v11}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v5

    invoke-static {v5}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v25

    sget v26, LS72;->e:F

    const/16 v29, 0x0

    const/16 v30, 0xa

    const/16 v27, 0x0

    move/from16 v28, v3

    invoke-static/range {v25 .. v30}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v3

    const/4 v5, 0x0

    invoke-static {v5, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v7

    iget-wide v10, v0, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v11, v0, LfC;->S:Z

    if-eqz v11, :cond_35

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_1e

    :cond_35
    invoke-virtual {v0}, LfC;->m0()V

    :goto_1e
    invoke-static {v0, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v10, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v7, v0, LfC;->S:Z

    if-nez v7, :cond_36

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v7, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_37

    :cond_36
    invoke-static {v5, v0, v5, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_37
    invoke-static {v0, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v3, v19, 0x15

    and-int/lit8 v3, v3, 0xe

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v7, p6

    invoke-interface {v7, v0, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_1f
    const/4 v5, 0x0

    goto :goto_20

    :cond_38
    move-object/from16 v7, p6

    move/from16 v28, v3

    goto :goto_1f

    :goto_20
    invoke-virtual {v0, v5}, LfC;->p(Z)V

    sget v3, LS72;->f:F

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v13, v3, v10, v11}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v29

    if-nez v6, :cond_39

    move/from16 v30, v24

    goto :goto_21

    :cond_39
    int-to-float v11, v5

    move/from16 v30, v11

    :goto_21
    if-nez v7, :cond_3a

    move/from16 v32, v28

    goto :goto_22

    :cond_3a
    int-to-float v11, v5

    move/from16 v32, v11

    :goto_22
    const/16 v33, 0x0

    const/16 v34, 0xa

    const/16 v31, 0x0

    invoke-static/range {v29 .. v34}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v5

    const v11, 0xeed7a49

    invoke-virtual {v0, v11}, LfC;->Y(I)V

    if-eqz p1, :cond_3b

    const-string v11, "Hint"

    invoke-static {v13, v11}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v11

    invoke-interface {v11, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v11

    shr-int/lit8 v16, v19, 0x3

    and-int/lit8 v16, v16, 0x70

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    move-object/from16 v4, p1

    invoke-interface {v4, v11, v0, v10}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_23
    const/4 v10, 0x0

    goto :goto_24

    :cond_3b
    move-object/from16 v4, p1

    goto :goto_23

    :goto_24
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    const-string v10, "TextField"

    invoke-static {v13, v10}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v10

    invoke-interface {v10, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v5

    const/4 v10, 0x1

    invoke-static {v10, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v6, v0, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v0, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_3c

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_25

    :cond_3c
    invoke-virtual {v0}, LfC;->m0()V

    :goto_25
    invoke-static {v0, v11, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v7, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v7, v0, LfC;->S:Z

    if-nez v7, :cond_3d

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v7, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3e

    :cond_3d
    invoke-static {v6, v0, v6, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_3e
    invoke-static {v0, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v5, v19, 0x3

    and-int/lit8 v5, v5, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v6, p0

    invoke-interface {v6, v0, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    const v5, 0xeeda5b9

    invoke-virtual {v0, v5}, LfC;->Y(I)V

    if-eqz p2, :cond_42

    sget v5, LS72;->g:F

    move/from16 v7, p8

    invoke-static {v3, v5, v7}, LeM;->a0(FFF)F

    move-result v3

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v13, v3, v10, v11}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v3

    invoke-static {v3}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v3

    const-string v5, "Label"

    invoke-static {v3, v5}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v3

    const/4 v5, 0x0

    invoke-static {v5, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    move-object v5, v11

    iget-wide v10, v0, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v4, v0, LfC;->S:Z

    if-eqz v4, :cond_3f

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_26

    :cond_3f
    invoke-virtual {v0}, LfC;->m0()V

    :goto_26
    invoke-static {v0, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v11, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v4, v0, LfC;->S:Z

    if-nez v4, :cond_40

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_41

    :cond_40
    invoke-static {v10, v0, v10, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_41
    invoke-static {v0, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v3, v19, 0x9

    and-int/lit8 v3, v3, 0xe

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v4, p2

    invoke-interface {v4, v0, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_27
    const/4 v10, 0x0

    goto :goto_28

    :cond_42
    move-object/from16 v4, p2

    move/from16 v7, p8

    goto :goto_27

    :goto_28
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    const v3, 0xeedebc6

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    if-eqz p11, :cond_46

    const-string v3, "Supporting"

    invoke-static {v13, v3}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v3

    sget v5, LS72;->h:F

    const/4 v11, 0x0

    const/4 v13, 0x2

    invoke-static {v3, v5, v11, v13}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v3

    invoke-static {v3}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v3

    invoke-static {}, LTA1;->p()Ltk1;

    move-result-object v5

    invoke-static {v3, v5}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v3

    invoke-static {v10, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    iget-wide v10, v0, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v11, v0, LfC;->S:Z

    if-eqz v11, :cond_43

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_29

    :cond_43
    invoke-virtual {v0}, LfC;->m0()V

    :goto_29
    invoke-static {v0, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v10, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v1, v0, LfC;->S:Z

    if-nez v1, :cond_44

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_45

    :cond_44
    invoke-static {v8, v0, v8, v9}, LLz;->s(ILfC;ILAb;)V

    :cond_45
    invoke-static {v0, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v1, v18, 0x6

    and-int/lit8 v1, v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v12, p11

    invoke-interface {v12, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    const/4 v10, 0x0

    goto :goto_2a

    :cond_46
    move-object/from16 v12, p11

    const/4 v5, 0x1

    :goto_2a
    invoke-virtual {v0, v10}, LfC;->p(Z)V

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    :goto_2b
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_47

    move-object v1, v0

    new-instance v0, LGh1;

    move-object/from16 v2, p1

    move-object/from16 v5, p4

    move/from16 v8, p7

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v15, p15

    move-object/from16 v35, v1

    move-object v3, v4

    move-object v1, v6

    move v9, v7

    move-object v13, v14

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v14, p14

    invoke-direct/range {v0 .. v15}, LGh1;-><init>(Lkotlin/jvm/functions/Function2;LHe0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;LwB;Lkotlin/jvm/functions/Function2;Lrk1;II)V

    move-object/from16 v1, v35

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_47
    return-void
.end method

.method public static final c(IIIIIIIIFJFLrk1;)I
    .locals 1

    const/4 v0, 0x0

    invoke-static {p8, p5, v0}, LeM;->b0(FII)I

    move-result v0

    filled-new-array {p6, p2, p3, v0}, [I

    move-result-object p2

    invoke-static {p4, p2}, LHP;->G(I[I)I

    move-result p2

    check-cast p12, Ltk1;

    iget p3, p12, Ltk1;->b:F

    mul-float/2addr p3, p11

    int-to-float p4, p5

    const/high16 p5, 0x40000000    # 2.0f

    div-float/2addr p4, p5

    invoke-static {p3, p4}, Ljava/lang/Math;->max(FF)F

    move-result p4

    invoke-static {p3, p4, p8}, LeM;->a0(FFF)F

    move-result p3

    iget p4, p12, Ltk1;->d:F

    mul-float/2addr p4, p11

    int-to-float p2, p2

    add-float/2addr p3, p2

    add-float/2addr p3, p4

    invoke-static {p9, p10}, LqE;->i(J)I

    move-result p2

    invoke-static {p3}, Lfk0;->l0(F)I

    move-result p3

    invoke-static {p1, p3}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    add-int/2addr p0, p7

    invoke-static {p2, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method public static final d(IIIIIIIFJFLrk1;)I
    .locals 0

    add-int/2addr p2, p3

    add-int/2addr p4, p2

    add-int/2addr p6, p2

    const/4 p2, 0x0

    invoke-static {p7, p5, p2}, LeM;->b0(FII)I

    move-result p2

    invoke-static {p6, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {p4, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    add-int/2addr p2, p0

    add-int/2addr p2, p1

    sget-object p0, LbJ0;->a:LbJ0;

    check-cast p11, Ltk1;

    invoke-virtual {p11, p0}, Ltk1;->a(LbJ0;)F

    move-result p1

    invoke-virtual {p11, p0}, Ltk1;->b(LbJ0;)F

    move-result p0

    add-float/2addr p0, p1

    mul-float/2addr p0, p10

    int-to-float p1, p5

    add-float/2addr p1, p0

    mul-float/2addr p1, p7

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p0

    invoke-static {p8, p9}, LqE;->j(J)I

    move-result p1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {p2, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method public static final e(ZIILeo1;Leo1;)I
    .locals 0

    if-eqz p0, :cond_0

    iget p0, p4, Leo1;->b:I

    sub-int/2addr p1, p0

    int-to-float p0, p1

    const/high16 p1, 0x40000000    # 2.0f

    div-float/2addr p0, p1

    const/4 p1, 0x1

    int-to-float p1, p1

    const/4 p2, 0x0

    add-float/2addr p1, p2

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p2

    :cond_0
    sget p0, LS72;->b:F

    if-eqz p3, :cond_1

    iget p0, p3, Leo1;->b:I

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    div-int/lit8 p0, p0, 0x2

    invoke-static {p2, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method
