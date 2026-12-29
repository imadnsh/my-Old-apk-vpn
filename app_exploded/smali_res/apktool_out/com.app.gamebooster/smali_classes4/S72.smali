.class public abstract LS72;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:F

.field public static final i:Lh11;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0, v0, v0, v0}, LtE;->a(IIII)J

    move-result-wide v0

    sput-wide v0, LS72;->a:J

    const/16 v0, 0x10

    int-to-float v0, v0

    sput v0, LS72;->b:F

    const/16 v1, 0xc

    int-to-float v1, v1

    sput v1, LS72;->c:F

    const/4 v1, 0x4

    int-to-float v1, v1

    sput v1, LS72;->d:F

    const/4 v1, 0x2

    int-to-float v1, v1

    sput v1, LS72;->e:F

    const/16 v1, 0x18

    int-to-float v1, v1

    sput v1, LS72;->f:F

    sput v0, LS72;->g:F

    sput v0, LS72;->h:F

    const/16 v0, 0x30

    int-to-float v0, v0

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, v0, v0}, Landroidx/compose/foundation/layout/b;->a(Lh11;FF)Lh11;

    move-result-object v0

    sput-object v0, LS72;->i:Lh11;

    return-void
.end method

.method public static final a(Ljava/lang/String;Lkotlin/jvm/functions/Function2;LPp2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLSx0;Lrk1;LF72;LwB;LXB;II)V
    .locals 43

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p4

    move-object/from16 v2, p5

    move/from16 v12, p7

    move/from16 v13, p8

    move-object/from16 v14, p9

    move-object/from16 v15, p10

    move-object/from16 v5, p11

    move-object/from16 v6, p12

    move/from16 v7, p14

    move/from16 v8, p15

    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    move-object/from16 v11, p13

    check-cast v11, LfC;

    const v9, 0x5a44f6ef

    invoke-virtual {v11, v9}, LfC;->a0(I)LfC;

    and-int/lit8 v9, v7, 0x6

    const/16 v16, 0x4

    move/from16 p13, v9

    if-nez p13, :cond_1

    sget-object v9, LA82;->a:LA82;

    invoke-virtual {v11, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_0

    move/from16 v9, v16

    goto :goto_0

    :cond_0
    const/4 v9, 0x2

    :goto_0
    or-int/2addr v9, v7

    goto :goto_1

    :cond_1
    move v9, v7

    :goto_1
    and-int/lit8 v17, v7, 0x30

    const/16 v18, 0x10

    move/from16 v19, v9

    if-nez v17, :cond_3

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_2

    const/16 v17, 0x20

    goto :goto_2

    :cond_2
    move/from16 v17, v18

    :goto_2
    or-int v17, v19, v17

    goto :goto_3

    :cond_3
    move/from16 v17, v19

    :goto_3
    and-int/lit16 v9, v7, 0x180

    const/16 v20, 0x80

    const/16 v21, 0x100

    if-nez v9, :cond_5

    move-object/from16 v9, p1

    invoke-virtual {v11, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_4

    move/from16 v22, v21

    goto :goto_4

    :cond_4
    move/from16 v22, v20

    :goto_4
    or-int v17, v17, v22

    goto :goto_5

    :cond_5
    move-object/from16 v9, p1

    :goto_5
    and-int/lit16 v9, v7, 0xc00

    const/16 v22, 0x400

    move/from16 v24, v9

    if-nez v24, :cond_7

    invoke-virtual {v11, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_6

    const/16 v24, 0x800

    goto :goto_6

    :cond_6
    move/from16 v24, v22

    :goto_6
    or-int v17, v17, v24

    :cond_7
    and-int/lit16 v9, v7, 0x6000

    const/16 v25, 0x2000

    const/16 v26, 0x4000

    if-nez v9, :cond_9

    invoke-virtual {v11, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8

    move/from16 v9, v26

    goto :goto_7

    :cond_8
    move/from16 v9, v25

    :goto_7
    or-int v17, v17, v9

    :cond_9
    const/high16 v9, 0x30000

    and-int v27, v7, v9

    const/high16 v28, 0x10000

    const/high16 v29, 0x20000

    if-nez v27, :cond_b

    invoke-virtual {v11, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_a

    move/from16 v27, v29

    goto :goto_8

    :cond_a
    move/from16 v27, v28

    :goto_8
    or-int v17, v17, v27

    :cond_b
    const/high16 v27, 0x180000

    and-int v30, v7, v27

    const/high16 v31, 0x80000

    const/high16 v32, 0x100000

    move/from16 v33, v9

    const/4 v9, 0x0

    if-nez v30, :cond_d

    invoke-virtual {v11, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_c

    move/from16 v30, v32

    goto :goto_9

    :cond_c
    move/from16 v30, v31

    :goto_9
    or-int v17, v17, v30

    :cond_d
    const/high16 v30, 0xc00000

    and-int v34, v7, v30

    const/high16 v35, 0x400000

    const/high16 v36, 0x800000

    if-nez v34, :cond_f

    invoke-virtual {v11, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_e

    move/from16 v34, v36

    goto :goto_a

    :cond_e
    move/from16 v34, v35

    :goto_a
    or-int v17, v17, v34

    :cond_f
    const/high16 v34, 0x6000000

    and-int v34, v7, v34

    if-nez v34, :cond_11

    invoke-virtual {v11, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_10

    const/high16 v34, 0x4000000

    goto :goto_b

    :cond_10
    const/high16 v34, 0x2000000

    :goto_b
    or-int v17, v17, v34

    :cond_11
    const/high16 v34, 0x30000000

    and-int v34, v7, v34

    if-nez v34, :cond_13

    invoke-virtual {v11, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_12

    const/high16 v34, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v34, 0x10000000

    :goto_c
    or-int v17, v17, v34

    :cond_13
    move/from16 v9, v17

    and-int/lit8 v17, v8, 0x6

    if-nez v17, :cond_15

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_14

    goto :goto_d

    :cond_14
    const/16 v16, 0x2

    :goto_d
    or-int v16, v8, v16

    goto :goto_e

    :cond_15
    move/from16 v16, v8

    :goto_e
    and-int/lit8 v17, v8, 0x30

    move/from16 v0, p6

    if-nez v17, :cond_17

    invoke-virtual {v11, v0}, LfC;->g(Z)Z

    move-result v17

    if-eqz v17, :cond_16

    const/16 v18, 0x20

    :cond_16
    or-int v16, v16, v18

    :cond_17
    and-int/lit16 v0, v8, 0x180

    if-nez v0, :cond_19

    invoke-virtual {v11, v12}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_18

    move/from16 v20, v21

    :cond_18
    or-int v16, v16, v20

    :cond_19
    and-int/lit16 v0, v8, 0xc00

    if-nez v0, :cond_1b

    invoke-virtual {v11, v13}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_1a

    const/16 v22, 0x800

    :cond_1a
    or-int v16, v16, v22

    :cond_1b
    and-int/lit16 v0, v8, 0x6000

    if-nez v0, :cond_1d

    invoke-virtual {v11, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    move/from16 v25, v26

    :cond_1c
    or-int v16, v16, v25

    :cond_1d
    and-int v0, v8, v33

    if-nez v0, :cond_1f

    invoke-virtual {v11, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1e

    move/from16 v28, v29

    :cond_1e
    or-int v16, v16, v28

    :cond_1f
    and-int v0, v8, v27

    if-nez v0, :cond_21

    invoke-virtual {v11, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    move/from16 v31, v32

    :cond_20
    or-int v16, v16, v31

    :cond_21
    and-int v0, v8, v30

    if-nez v0, :cond_23

    invoke-virtual {v11, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    move/from16 v35, v36

    :cond_22
    or-int v16, v16, v35

    :cond_23
    move/from16 v0, v16

    const v16, 0x12492493

    move/from16 v25, v0

    and-int v0, v9, v16

    const v2, 0x12492492

    if-ne v0, v2, :cond_25

    const v0, 0x492493

    and-int v0, v25, v0

    const v2, 0x492492

    if-ne v0, v2, :cond_25

    invoke-virtual {v11}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_24

    goto :goto_f

    :cond_24
    invoke-virtual {v11}, LfC;->R()V

    move-object v3, v5

    move-object v13, v6

    move-object v4, v11

    goto/16 :goto_34

    :cond_25
    :goto_f
    and-int/lit8 v0, v9, 0x70

    const/16 v2, 0x20

    if-ne v0, v2, :cond_26

    const/4 v0, 0x1

    goto :goto_10

    :cond_26
    const/4 v0, 0x0

    :goto_10
    and-int/lit16 v2, v9, 0x1c00

    move/from16 v16, v0

    const/16 v0, 0x800

    if-ne v2, v0, :cond_27

    const/4 v0, 0x1

    goto :goto_11

    :cond_27
    const/4 v0, 0x0

    :goto_11
    or-int v0, v16, v0

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    move/from16 v16, v0

    sget-object v0, LWB;->a:LZ81;

    const/4 v12, 0x6

    if-nez v16, :cond_28

    if-ne v2, v0, :cond_29

    :cond_28
    new-instance v2, Lwd;

    const/4 v4, 0x0

    invoke-direct {v2, v12, v1, v4}, Lwd;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    invoke-interface {v3, v2}, LPp2;->a(Lwd;)LMd2;

    move-result-object v2

    invoke-virtual {v11, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_29
    check-cast v2, LMd2;

    iget-object v2, v2, LMd2;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    shr-int/lit8 v4, v25, 0xc

    and-int/lit8 v4, v4, 0xe

    invoke-static {v14, v11, v4}, Lsh0;->x(LSx0;LXB;I)LV31;

    move-result-object v4

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v24

    if-eqz v24, :cond_2a

    sget-object v4, LMw0;->a:LMw0;

    goto :goto_12

    :cond_2a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_2b

    sget-object v4, LMw0;->b:LMw0;

    goto :goto_12

    :cond_2b
    sget-object v4, LMw0;->c:LMw0;

    :goto_12
    if-nez p7, :cond_2c

    iget-wide v12, v5, LF72;->z:J

    goto :goto_13

    :cond_2c
    if-eqz p8, :cond_2d

    iget-wide v12, v5, LF72;->A:J

    goto :goto_13

    :cond_2d
    if-eqz v24, :cond_2e

    iget-wide v12, v5, LF72;->x:J

    goto :goto_13

    :cond_2e
    iget-wide v12, v5, LF72;->y:J

    :goto_13
    sget-object v1, Lsh2;->a:LD02;

    invoke-virtual {v11, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lrh2;

    iget-object v5, v1, Lrh2;->j:LF92;

    iget-object v1, v1, Lrh2;->l:LF92;

    move-object/from16 v29, v1

    move-object/from16 v28, v2

    invoke-virtual {v5}, LF92;->b()J

    move-result-wide v1

    move-object/from16 v30, v5

    sget-wide v5, Lzz;->g:J

    invoke-static {v1, v2, v5, v6}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_2f

    invoke-virtual/range {v29 .. v29}, LF92;->b()J

    move-result-wide v1

    invoke-static {v1, v2, v5, v6}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_30

    :cond_2f
    invoke-virtual/range {v30 .. v30}, LF92;->b()J

    move-result-wide v1

    invoke-static {v1, v2, v5, v6}, Lzz;->c(JJ)Z

    move-result v1

    if-nez v1, :cond_31

    invoke-virtual/range {v29 .. v29}, LF92;->b()J

    move-result-wide v1

    invoke-static {v1, v2, v5, v6}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_31

    :cond_30
    const/4 v1, 0x1

    goto :goto_14

    :cond_31
    const/4 v1, 0x0

    :goto_14
    invoke-virtual/range {v29 .. v29}, LF92;->b()J

    move-result-wide v5

    const-wide/16 v16, 0x10

    if-eqz v1, :cond_33

    cmp-long v2, v5, v16

    if-eqz v2, :cond_32

    goto :goto_15

    :cond_32
    move-wide v5, v12

    :cond_33
    :goto_15
    invoke-virtual/range {v30 .. v30}, LF92;->b()J

    move-result-wide v18

    if-eqz v1, :cond_35

    cmp-long v2, v18, v16

    if-eqz v2, :cond_34

    goto :goto_16

    :cond_34
    move-wide/from16 v31, v12

    goto :goto_17

    :cond_35
    :goto_16
    move-wide/from16 v31, v18

    :goto_17
    if-eqz p3, :cond_36

    const/4 v2, 0x1

    :goto_18
    move/from16 v33, v1

    goto :goto_19

    :cond_36
    const/4 v2, 0x0

    goto :goto_18

    :goto_19
    const-string v1, "TextFieldInputState"

    move/from16 v34, v2

    const/16 v2, 0x30

    invoke-static {v4, v1, v11, v2}, Lfe2;->d(Ljava/lang/Object;Ljava/lang/String;LXB;I)Lde2;

    move-result-object v1

    iget-object v4, v1, Lde2;->d:LOl1;

    sget-object v20, Lsh0;->b:Lnf2;

    invoke-virtual {v1}, Lde2;->c()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, LMw0;

    move/from16 v35, v2

    const v2, -0x796609df

    invoke-virtual {v11, v2}, LfC;->Y(I)V

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/16 v36, 0x0

    const/high16 v37, 0x3f800000    # 1.0f

    if-eqz v2, :cond_39

    move-object/from16 v16, v1

    const/4 v1, 0x1

    if-eq v2, v1, :cond_38

    const/4 v1, 0x2

    if-ne v2, v1, :cond_37

    :goto_1a
    move/from16 v1, v37

    :goto_1b
    const/4 v2, 0x0

    goto :goto_1c

    :cond_37
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_38
    move/from16 v1, v36

    goto :goto_1b

    :cond_39
    move-object/from16 v16, v1

    goto :goto_1a

    :goto_1c
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMw0;

    move-object/from16 v18, v1

    const v1, -0x796609df

    invoke-virtual {v11, v1}, LfC;->Y(I)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_3a

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3c

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3b

    :cond_3a
    move/from16 v1, v37

    :goto_1d
    const/4 v2, 0x0

    goto :goto_1e

    :cond_3b
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_3c
    move/from16 v1, v36

    goto :goto_1d

    :goto_1e
    invoke-virtual {v11, v2}, LfC;->p(Z)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, Lde2;->f()LXd2;

    const v2, 0x4c116805    # 3.8117396E7f

    invoke-virtual {v11, v2}, LfC;->Y(I)V

    const/16 v2, 0x96

    move-object/from16 v17, v1

    const/4 v1, 0x0

    move-object/from16 v38, v4

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v2, v3, v1, v4}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v19

    invoke-virtual {v11, v3}, LfC;->p(Z)V

    const/high16 v22, 0x30000

    move-object/from16 v21, v18

    move-object/from16 v18, v17

    move-object/from16 v17, v21

    move-object/from16 v21, v11

    invoke-static/range {v16 .. v22}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v3

    move-object/from16 v4, v21

    sget-object v11, Lh3;->n:Lh3;

    invoke-virtual/range {v16 .. v16}, Lde2;->c()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, LMw0;

    const v1, 0x55952420

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_3f

    const/4 v1, 0x1

    if-eq v2, v1, :cond_3e

    const/4 v1, 0x2

    if-ne v2, v1, :cond_3d

    :goto_1f
    move/from16 v1, v36

    :goto_20
    const/4 v2, 0x0

    goto :goto_21

    :cond_3d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_3e
    if-eqz v34, :cond_3f

    goto :goto_1f

    :cond_3f
    move/from16 v1, v37

    goto :goto_20

    :goto_21
    invoke-virtual {v4, v2}, LfC;->p(Z)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMw0;

    move-object/from16 v18, v1

    const v1, 0x55952420

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_42

    const/4 v2, 0x1

    if-eq v1, v2, :cond_41

    const/4 v2, 0x2

    if-ne v1, v2, :cond_40

    :goto_22
    move/from16 v1, v36

    :goto_23
    const/4 v2, 0x0

    goto :goto_24

    :cond_40
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_41
    if-eqz v34, :cond_42

    goto :goto_22

    :cond_42
    move/from16 v1, v37

    goto :goto_23

    :goto_24
    invoke-virtual {v4, v2}, LfC;->p(Z)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, Lde2;->f()LXd2;

    move-result-object v2

    invoke-virtual {v11, v2, v4, v10}, Lh3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Lf80;

    move-object/from16 v21, v4

    move-object/from16 v17, v18

    move-object/from16 v18, v1

    invoke-static/range {v16 .. v22}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, Lde2;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMw0;

    const v10, 0x433c6eba

    invoke-virtual {v4, v10}, LfC;->Y(I)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_43

    const/4 v11, 0x1

    if-eq v2, v11, :cond_45

    const/4 v11, 0x2

    if-ne v2, v11, :cond_44

    :cond_43
    move/from16 v2, v37

    :goto_25
    const/4 v11, 0x0

    goto :goto_26

    :cond_44
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_45
    if-eqz v34, :cond_43

    move/from16 v2, v36

    goto :goto_25

    :goto_26
    invoke-virtual {v4, v11}, LfC;->p(Z)V

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v17

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMw0;

    invoke-virtual {v4, v10}, LfC;->Y(I)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_46

    const/4 v11, 0x1

    if-eq v2, v11, :cond_48

    const/4 v11, 0x2

    if-ne v2, v11, :cond_47

    :cond_46
    move/from16 v36, v37

    :goto_27
    const/4 v2, 0x0

    goto :goto_28

    :cond_47
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_48
    if-eqz v34, :cond_46

    goto :goto_27

    :goto_28
    invoke-virtual {v4, v2}, LfC;->p(Z)V

    invoke-static/range {v36 .. v36}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v18

    invoke-virtual/range {v16 .. v16}, Lde2;->f()LXd2;

    const v10, -0x6f581a62

    invoke-virtual {v4, v10}, LfC;->Y(I)V

    move-wide/from16 v36, v5

    const/4 v5, 0x0

    const/16 v10, 0x96

    const/4 v11, 0x6

    invoke-static {v10, v2, v5, v11}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v19

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    move-object/from16 v21, v4

    invoke-static/range {v16 .. v22}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v2

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMw0;

    const v6, -0x66748bf

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    sget-object v10, LR72;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v10, v5

    const/4 v11, 0x1

    if-ne v5, v11, :cond_49

    move-wide/from16 v17, v36

    :goto_29
    const/4 v11, 0x0

    goto :goto_2a

    :cond_49
    move-wide/from16 v17, v31

    goto :goto_29

    :goto_2a
    invoke-virtual {v4, v11}, LfC;->p(Z)V

    invoke-static/range {v17 .. v18}, Lzz;->f(J)LNz;

    move-result-object v5

    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v11, :cond_4a

    if-ne v6, v0, :cond_4b

    :cond_4a
    sget-object v6, Li3;->E:Li3;

    new-instance v11, Lt7;

    const/16 v7, 0xc

    invoke-direct {v11, v5, v7}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance v5, Lnf2;

    invoke-direct {v5, v6, v11}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v4, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_4b
    move-object/from16 v20, v6

    check-cast v20, Lmf2;

    invoke-virtual/range {v16 .. v16}, Lde2;->c()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMw0;

    const v6, -0x66748bf

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v10, v5

    const/4 v11, 0x1

    if-ne v5, v11, :cond_4c

    move-wide/from16 v40, v12

    move-wide/from16 v11, v36

    :goto_2b
    const/4 v5, 0x0

    goto :goto_2c

    :cond_4c
    move-wide/from16 v40, v12

    move-wide/from16 v11, v31

    goto :goto_2b

    :goto_2c
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    new-instance v7, Lzz;

    invoke-direct {v7, v11, v12}, Lzz;-><init>(J)V

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LMw0;

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v10, v6

    const/4 v11, 0x1

    if-ne v6, v11, :cond_4d

    move-wide/from16 v10, v36

    goto :goto_2d

    :cond_4d
    move-wide/from16 v10, v31

    :goto_2d
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    new-instance v6, Lzz;

    invoke-direct {v6, v10, v11}, Lzz;-><init>(J)V

    invoke-virtual/range {v16 .. v16}, Lde2;->f()LXd2;

    const v10, 0x5b1c500c

    invoke-virtual {v4, v10}, LfC;->Y(I)V

    const/16 v10, 0x96

    const/4 v11, 0x6

    const/4 v12, 0x0

    invoke-static {v10, v5, v12, v11}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v19

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    move-object/from16 v21, v4

    move-object/from16 v18, v6

    move-object/from16 v17, v7

    invoke-static/range {v16 .. v22}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v11

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LMw0;

    const v6, 0x3cff1b76

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    invoke-static/range {v40 .. v41}, Lzz;->f(J)LNz;

    move-result-object v5

    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_4e

    if-ne v10, v0, :cond_4f

    :cond_4e
    sget-object v7, Li3;->E:Li3;

    new-instance v10, Lt7;

    const/16 v12, 0xc

    invoke-direct {v10, v5, v12}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance v5, Lnf2;

    invoke-direct {v5, v7, v10}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v4, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v5

    :cond_4f
    move-object/from16 v20, v10

    check-cast v20, Lmf2;

    invoke-virtual/range {v16 .. v16}, Lde2;->c()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMw0;

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    new-instance v7, Lzz;

    move-wide/from16 v12, v40

    invoke-direct {v7, v12, v13}, Lzz;-><init>(J)V

    invoke-virtual/range {v38 .. v38}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LMw0;

    invoke-virtual {v4, v6}, LfC;->Y(I)V

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    new-instance v6, Lzz;

    invoke-direct {v6, v12, v13}, Lzz;-><init>(J)V

    invoke-virtual/range {v16 .. v16}, Lde2;->f()LXd2;

    const v10, -0x206794ff

    invoke-virtual {v4, v10}, LfC;->Y(I)V

    const/16 v10, 0x96

    const/4 v12, 0x6

    const/4 v13, 0x0

    invoke-static {v10, v5, v13, v12}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v19

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    move-object/from16 v21, v4

    move-object/from16 v18, v6

    move-object/from16 v17, v7

    invoke-static/range {v16 .. v22}, Lfe2;->c(Lde2;Ljava/lang/Object;Ljava/lang/Object;Lf80;Lmf2;LXB;I)LZd2;

    move-result-object v4

    move-object/from16 v12, v21

    iget-object v3, v3, LZd2;->h:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v3, -0x95b99d5

    invoke-virtual {v12, v3}, LfC;->Y(I)V

    if-nez p3, :cond_50

    move-object/from16 v3, p11

    move-object/from16 v13, p12

    move v14, v5

    move v10, v7

    move/from16 v17, v9

    move-object/from16 v5, v30

    const/4 v11, 0x0

    goto :goto_2e

    :cond_50
    move-object v8, v4

    new-instance v4, LN72;

    move-object/from16 v3, p11

    move-object/from16 v13, p12

    move v14, v5

    move/from16 v17, v9

    move-object/from16 v6, v29

    move-object/from16 v5, v30

    move/from16 v10, v33

    move-object/from16 v9, p3

    invoke-direct/range {v4 .. v11}, LN72;-><init>(LF92;LF92;FLZd2;Lkotlin/jvm/functions/Function2;ZLZd2;)V

    move v10, v7

    const v6, -0x49b4cc60

    invoke-static {v6, v4, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    move-object v11, v4

    :goto_2e
    invoke-virtual {v12, v14}, LfC;->p(Z)V

    if-nez p7, :cond_51

    iget-wide v6, v3, LF72;->D:J

    goto :goto_2f

    :cond_51
    if-eqz p8, :cond_52

    iget-wide v6, v3, LF72;->E:J

    goto :goto_2f

    :cond_52
    if-eqz v24, :cond_53

    iget-wide v6, v3, LF72;->B:J

    goto :goto_2f

    :cond_53
    iget-wide v6, v3, LF72;->C:J

    :goto_2f
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_54

    sget-object v4, LU81;->l:LU81;

    new-instance v8, LP72;

    const/4 v9, 0x0

    invoke-direct {v8, v1, v9}, LP72;-><init>(LZd2;I)V

    invoke-static {v8, v4}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v4

    invoke-virtual {v12, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_54
    check-cast v4, Ld02;

    const v8, -0x95b1996

    invoke-virtual {v12, v8}, LfC;->Y(I)V

    if-eqz p4, :cond_55

    invoke-virtual/range {v28 .. v28}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_55

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_55

    new-instance v4, LO72;

    move-object/from16 v9, p4

    move-object v8, v5

    move-object v5, v1

    invoke-direct/range {v4 .. v9}, LO72;-><init>(LZd2;JLF92;Lkotlin/jvm/functions/Function2;)V

    const v1, -0x275ecc34

    invoke-static {v1, v4, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    move-object/from16 v16, v5

    goto :goto_30

    :cond_55
    const/16 v16, 0x0

    :goto_30
    invoke-virtual {v12, v14}, LfC;->p(Z)V

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_56

    sget-object v1, LU81;->l:LU81;

    new-instance v4, LP72;

    const/4 v5, 0x1

    invoke-direct {v4, v2, v5}, LP72;-><init>(LZd2;I)V

    invoke-static {v4, v1}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v1

    invoke-virtual {v12, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_56
    check-cast v1, Ld02;

    const v1, -0x95ab8ec

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    const v1, -0x95a706c

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    const v1, -0x95a2632

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    const v1, -0x95a02f1

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    if-nez p7, :cond_57

    iget-wide v1, v3, LF72;->H:J

    :goto_31
    move-wide v5, v1

    goto :goto_32

    :cond_57
    if-eqz p8, :cond_58

    iget-wide v1, v3, LF72;->I:J

    goto :goto_31

    :cond_58
    if-eqz v24, :cond_59

    iget-wide v1, v3, LF72;->F:J

    goto :goto_31

    :cond_59
    iget-wide v1, v3, LF72;->G:J

    goto :goto_31

    :goto_32
    const v1, -0x959ddf6

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    if-nez p5, :cond_5a

    const/16 v26, 0x0

    goto :goto_33

    :cond_5a
    new-instance v4, LOr;

    const/4 v9, 0x1

    move-object/from16 v8, p5

    move-object/from16 v7, v29

    invoke-direct/range {v4 .. v9}, LOr;-><init>(JLjava/lang/Object;LGe0;I)V

    const v1, 0x4b52a37d    # 1.3804413E7f

    invoke-static {v1, v4, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    move-object/from16 v26, v5

    :goto_33
    invoke-virtual {v12, v14}, LfC;->p(Z)V

    const v1, -0x21cc046f

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5b

    new-instance v1, LoV1;

    const-wide/16 v4, 0x0

    invoke-direct {v1, v4, v5}, LoV1;-><init>(J)V

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v12, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5b
    check-cast v1, LV31;

    new-instance v2, Ld3;

    const/4 v4, 0x4

    invoke-direct {v2, v1, v15, v13, v4}, Ld3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v4, 0x96014d9

    invoke-static {v4, v2, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    invoke-virtual {v12, v10}, LfC;->c(F)Z

    move-result v4

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_5c

    if-ne v5, v0, :cond_5d

    :cond_5c
    new-instance v5, LL72;

    invoke-direct {v5, v10, v1}, LL72;-><init>(FLV31;)V

    invoke-virtual {v12, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5d
    move-object/from16 v24, v5

    check-cast v24, Lkotlin/jvm/functions/Function1;

    shr-int/lit8 v0, v17, 0x3

    and-int/lit8 v0, v0, 0x70

    const/16 v27, 0x6

    or-int/lit8 v0, v0, 0x6

    shl-int/lit8 v1, v25, 0x15

    const/high16 v4, 0xe000000

    and-int/2addr v1, v4

    or-int v29, v0, v1

    shr-int/lit8 v0, v25, 0x6

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit8 v30, v0, 0x30

    const/16 v39, 0x0

    move-object/from16 v19, v39

    move-object/from16 v20, v39

    move-object/from16 v21, v39

    move/from16 v22, p6

    move-object/from16 v25, v2

    move/from16 v23, v10

    move-object/from16 v17, v11

    move-object/from16 v28, v12

    move-object/from16 v27, v15

    move-object/from16 v18, v39

    move-object/from16 v15, p1

    invoke-static/range {v15 .. v30}, LIh1;->b(Lkotlin/jvm/functions/Function2;LHe0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;LwB;Lkotlin/jvm/functions/Function2;Lrk1;LXB;II)V

    move-object/from16 v4, v28

    invoke-virtual {v4, v14}, LfC;->p(Z)V

    :goto_34
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_5e

    move-object v1, v0

    new-instance v0, LQ72;

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v42, v1

    move-object v12, v3

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v15}, LQ72;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;LPp2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLSx0;Lrk1;LF72;LwB;II)V

    move-object/from16 v1, v42

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5e
    return-void
.end method

.method public static final b(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 12

    move/from16 v5, p5

    move-object/from16 v10, p4

    check-cast v10, LfC;

    const v0, 0x480b140c

    invoke-virtual {v10, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v10, p0, p1}, LfC;->e(J)Z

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
    and-int/lit8 v1, v5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v10, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v10, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {v10}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v10}, LfC;->R()V

    goto :goto_5

    :cond_7
    :goto_4
    and-int/lit16 v11, v0, 0x3fe

    move-wide v6, p0

    move-object v8, p2

    move-object v9, p3

    invoke-static/range {v6 .. v11}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_5
    invoke-virtual {v10}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_8

    new-instance v0, Lev1;

    const/4 v6, 0x1

    move-wide v1, p0

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v6}, Lev1;-><init>(JLjava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final c(LSy0;)Ljava/lang/Object;
    .locals 2

    invoke-interface {p0}, LSy0;->t()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LiJ0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, LiJ0;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    iget-object p0, p0, LiJ0;->a:Ljava/lang/Object;

    return-object p0

    :cond_1
    return-object v1
.end method
