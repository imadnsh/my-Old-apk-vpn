.class public final LnM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGL0;


# instance fields
.field public final synthetic a:LxM0;

.field public final synthetic b:Z

.field public final synthetic c:Lrk1;

.field public final synthetic d:Lte0;

.field public final synthetic e:LKh;

.field public final synthetic f:LIh;

.field public final synthetic g:LSG;

.field public final synthetic h:Lxh1;

.field public final synthetic i:Ll7;

.field public final synthetic j:Ln7;


# direct methods
.method public constructor <init>(LxM0;ZLrk1;LcF0;LKh;LIh;LSG;Lqi0;Lxh1;Ll7;Ln7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnM0;->a:LxM0;

    iput-boolean p2, p0, LnM0;->b:Z

    iput-object p3, p0, LnM0;->c:Lrk1;

    iput-object p4, p0, LnM0;->d:Lte0;

    iput-object p5, p0, LnM0;->e:LKh;

    iput-object p6, p0, LnM0;->f:LIh;

    iput-object p7, p0, LnM0;->g:LSG;

    iput-object p9, p0, LnM0;->h:Lxh1;

    iput-object p10, p0, LnM0;->i:Ll7;

    iput-object p11, p0, LnM0;->j:Ln7;

    return-void
.end method


# virtual methods
.method public final a(LHL0;J)LoX0;
    .locals 60

    move-object/from16 v1, p0

    move-object/from16 v11, p1

    move-wide/from16 v2, p2

    const-wide/16 v4, 0x0

    invoke-static {v4, v5, v4, v5}, LGx0;->a(JJ)Z

    move-result v0

    iget-object v6, v11, LHL0;->b:LZ12;

    iget-object v7, v1, LnM0;->a:LxM0;

    iget-object v8, v7, LxM0;->s:LV31;

    invoke-interface {v8}, Ld02;->getValue()Ljava/lang/Object;

    iget-boolean v8, v7, LxM0;->b:Z

    const/16 v17, 0x1

    if-nez v8, :cond_1

    invoke-interface {v6}, LTy0;->z()Z

    move-result v8

    if-eqz v8, :cond_0

    goto :goto_0

    :cond_0
    const/16 v26, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move/from16 v26, v17

    :goto_1
    iget-boolean v8, v1, LnM0;->b:Z

    if-eqz v8, :cond_2

    sget-object v10, LFg1;->a:LFg1;

    goto :goto_2

    :cond_2
    sget-object v10, LFg1;->b:LFg1;

    :goto_2
    invoke-static {v2, v3, v10}, LQF0;->r(JLFg1;)V

    iget-object v10, v1, LnM0;->c:Lrk1;

    if-eqz v8, :cond_3

    invoke-interface {v6}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v12

    move-object v13, v10

    check-cast v13, Ltk1;

    invoke-virtual {v13, v12}, Ltk1;->a(LbJ0;)F

    move-result v12

    invoke-interface {v6, v12}, LcR;->G(F)I

    move-result v12

    goto :goto_3

    :cond_3
    invoke-interface {v6}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v12

    invoke-static {v10, v12}, LH02;->j(Lrk1;LbJ0;)F

    move-result v12

    invoke-interface {v6, v12}, LcR;->G(F)I

    move-result v12

    :goto_3
    if-eqz v8, :cond_4

    invoke-interface {v6}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v13

    move-object v14, v10

    check-cast v14, Ltk1;

    invoke-virtual {v14, v13}, Ltk1;->b(LbJ0;)F

    move-result v13

    invoke-interface {v6, v13}, LcR;->G(F)I

    move-result v13

    goto :goto_4

    :cond_4
    invoke-interface {v6}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v13

    invoke-static {v10, v13}, LH02;->i(Lrk1;LbJ0;)F

    move-result v13

    invoke-interface {v6, v13}, LcR;->G(F)I

    move-result v13

    :goto_4
    check-cast v10, Ltk1;

    iget v14, v10, Ltk1;->b:F

    invoke-interface {v6, v14}, LcR;->G(F)I

    move-result v14

    iget v10, v10, Ltk1;->d:F

    invoke-interface {v6, v10}, LcR;->G(F)I

    move-result v10

    add-int/2addr v10, v14

    add-int v15, v12, v13

    if-eqz v8, :cond_5

    move/from16 v16, v10

    goto :goto_5

    :cond_5
    move/from16 v16, v15

    :goto_5
    if-eqz v8, :cond_6

    move/from16 v32, v14

    goto :goto_6

    :cond_6
    if-nez v8, :cond_7

    move/from16 v32, v12

    goto :goto_6

    :cond_7
    move/from16 v32, v13

    :goto_6
    sub-int v19, v16, v32

    neg-int v13, v15

    neg-int v4, v10

    invoke-static {v13, v4, v2, v3}, LtE;->i(IIJ)J

    move-result-wide v4

    iget-object v13, v1, LnM0;->d:Lte0;

    invoke-interface {v13}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LkM0;

    iget-object v9, v13, LkM0;->c:LPK0;

    move/from16 v29, v0

    invoke-static {v4, v5}, LqE;->h(J)I

    move-result v0

    invoke-static {v4, v5}, LqE;->g(J)I

    move-result v2

    iget-object v3, v9, LPK0;->a:LLl1;

    invoke-virtual {v3, v0}, LLl1;->i(I)V

    iget-object v0, v9, LPK0;->b:LLl1;

    invoke-virtual {v0, v2}, LLl1;->i(I)V

    iget-object v0, v1, LnM0;->f:LIh;

    const-string v18, "null verticalArrangement when isVertical == true"

    iget-object v2, v1, LnM0;->e:LKh;

    if-eqz v8, :cond_9

    if-eqz v2, :cond_8

    invoke-interface {v2}, LKh;->d()F

    move-result v3

    goto :goto_7

    :cond_8
    invoke-static/range {v18 .. v18}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :cond_9
    if-eqz v0, :cond_5d

    invoke-interface {v0}, LIh;->d()F

    move-result v3

    :goto_7
    invoke-interface {v6, v3}, LcR;->G(F)I

    move-result v9

    iget-object v3, v13, LkM0;->b:LjM0;

    invoke-virtual {v3}, LjM0;->g0()LH9;

    move-result-object v3

    iget v3, v3, LH9;->b:I

    if-eqz v8, :cond_a

    invoke-static/range {p2 .. p3}, LqE;->g(J)I

    move-result v22

    sub-int v22, v22, v10

    :goto_8
    move-object/from16 v23, v0

    move/from16 v24, v3

    move/from16 v0, v22

    move-object/from16 v22, v2

    goto :goto_9

    :cond_a
    invoke-static/range {p2 .. p3}, LqE;->h(J)I

    move-result v22

    sub-int v22, v22, v15

    goto :goto_8

    :goto_9
    int-to-long v2, v12

    const/16 v12, 0x20

    shl-long/2addr v2, v12

    move-wide/from16 v27, v2

    int-to-long v2, v14

    const-wide v30, 0xffffffffL

    and-long v2, v2, v30

    or-long v2, v27, v2

    move v12, v15

    move-wide v14, v2

    new-instance v2, LmM0;

    iget-object v11, v1, LnM0;->j:Ln7;

    iget-object v3, v1, LnM0;->a:LxM0;

    move-object/from16 v16, v3

    move-wide v3, v4

    const/16 v25, 0x0

    iget-boolean v5, v1, LnM0;->b:Z

    move/from16 v27, v10

    iget-object v10, v1, LnM0;->i:Ll7;

    move/from16 v36, v0

    move-object/from16 v37, v6

    move-object v0, v7

    move/from16 v43, v8

    move/from16 v39, v12

    move-object v6, v13

    move/from16 v13, v19

    move-object/from16 v42, v22

    move/from16 v8, v24

    move/from16 v38, v27

    move/from16 v12, v32

    move-object/from16 v7, p1

    invoke-direct/range {v2 .. v16}, LmM0;-><init>(JZLkM0;LHL0;IILl7;Ln7;IIJLxM0;)V

    move v10, v8

    move-wide/from16 v58, v3

    move-object v3, v2

    move v2, v9

    move-wide/from16 v8, v58

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v4

    if-eqz v4, :cond_b

    invoke-virtual {v4}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v5

    goto :goto_a

    :cond_b
    const/4 v5, 0x0

    :goto_a
    invoke-static {v4}, LeM;->c0(LOW1;)LOW1;

    move-result-object v7

    :try_start_0
    iget-object v14, v0, LxM0;->e:LzK0;

    iget-object v15, v14, LzK0;->b:LLl1;

    invoke-virtual {v15}, LLl1;->h()I

    move-result v15

    iget-object v11, v14, LzK0;->e:Ljava/lang/Object;

    invoke-static {v6, v11, v15}, LH02;->w(LEL0;Ljava/lang/Object;I)I

    move-result v11

    if-eq v15, v11, :cond_c

    move/from16 v30, v2

    iget-object v2, v14, LzK0;->b:LLl1;

    invoke-virtual {v2, v11}, LLl1;->i(I)V

    iget-object v2, v14, LzK0;->f:LJL0;

    invoke-virtual {v2, v15}, LJL0;->b(I)V

    goto :goto_b

    :catchall_0
    move-exception v0

    goto/16 :goto_4b

    :cond_c
    move/from16 v30, v2

    :goto_b
    iget-object v2, v14, LzK0;->c:LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v4, v7, v5}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v4, v0, LxM0;->r:LPL0;

    iget-object v5, v0, LxM0;->o:LxZ1;

    invoke-static {v6, v4, v5}, LR81;->p(LEL0;LPL0;LxZ1;)Ljava/util/List;

    move-result-object v4

    invoke-interface/range {v37 .. v37}, LTy0;->z()Z

    move-result v5

    if-nez v5, :cond_e

    if-nez v26, :cond_d

    goto :goto_c

    :cond_d
    iget-object v5, v0, LxM0;->w:LbA2;

    iget-object v5, v5, LbA2;->b:Ljava/lang/Object;

    check-cast v5, Ljd;

    iget-object v5, v5, Ljd;->b:LOl1;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    goto :goto_d

    :cond_e
    :goto_c
    iget v5, v0, LxM0;->h:F

    :goto_d
    iget-object v6, v0, LxM0;->n:LBL0;

    invoke-interface/range {v37 .. v37}, LTy0;->z()Z

    move-result v24

    iget-object v14, v0, LxM0;->v:LV31;

    if-ltz v12, :cond_f

    goto :goto_e

    :cond_f
    const-string v7, "invalid beforeContentPadding"

    invoke-static {v7}, Lvw0;->a(Ljava/lang/String;)V

    :goto_e
    if-ltz v13, :cond_10

    goto :goto_f

    :cond_10
    const-string v7, "invalid afterContentPadding"

    invoke-static {v7}, Lvw0;->a(Ljava/lang/String;)V

    :goto_f
    sget-object v15, Lt00;->a:Lt00;

    iget-object v7, v3, LmM0;->c:LkM0;

    move/from16 v31, v13

    move v13, v10

    iget-object v10, v1, LnM0;->g:LSG;

    move-object/from16 v45, v14

    sget-object v14, Ls00;->a:Ls00;

    if-gtz v13, :cond_13

    invoke-static {v8, v9}, LqE;->j(J)I

    move-result v19

    invoke-static {v8, v9}, LqE;->i(J)I

    move-result v20

    new-instance v21, Ljava/util/ArrayList;

    invoke-direct/range {v21 .. v21}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v7, LkM0;->d:LH9;

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v25, 0x1

    move-object/from16 v22, v2

    move-object/from16 v23, v3

    move-object/from16 v18, v6

    invoke-virtual/range {v18 .. v28}, LBL0;->e(IILjava/util/ArrayList;LH9;LA;ZIZII)V

    move-object/from16 v21, v18

    if-nez v24, :cond_11

    invoke-virtual/range {v21 .. v21}, LBL0;->d()J

    if-nez v29, :cond_11

    const-wide/16 v4, 0x0

    long-to-int v2, v4

    invoke-static {v2, v8, v9}, LtE;->g(IJ)I

    move-result v19

    long-to-int v2, v4

    invoke-static {v2, v8, v9}, LtE;->f(IJ)I

    move-result v20

    :cond_11
    new-instance v2, LEb;

    const/16 v4, 0x1d

    invoke-direct {v2, v4}, LEb;-><init>(I)V

    add-int v4, v19, v39

    move-wide/from16 v5, p2

    invoke-static {v4, v5, v6}, LtE;->g(IJ)I

    move-result v4

    add-int v7, v20, v38

    invoke-static {v7, v5, v6}, LtE;->f(IJ)I

    move-result v5

    move-object/from16 v6, v37

    invoke-interface {v6, v4, v5, v15, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v7

    neg-int v15, v12

    add-int v16, v36, v31

    if-eqz v43, :cond_12

    sget-object v2, LFg1;->a:LFg1;

    :goto_10
    move-object/from16 v18, v2

    goto :goto_11

    :cond_12
    sget-object v2, LFg1;->b:LFg1;

    goto :goto_10

    :goto_11
    new-instance v2, LoM0;

    const/4 v9, 0x0

    const/16 v17, 0x0

    const/4 v4, 0x0

    move-object v5, v4

    const/4 v4, 0x0

    move-object v8, v5

    const/4 v5, 0x0

    move-object/from16 v37, v6

    const/4 v6, 0x0

    move-object v11, v8

    const/4 v8, 0x0

    iget-wide v12, v3, LmM0;->e:J

    move-object/from16 v40, v0

    move-object v3, v11

    move/from16 v20, v30

    move/from16 v19, v31

    move-object/from16 v0, v37

    move-object/from16 v11, p1

    invoke-direct/range {v2 .. v20}, LoM0;-><init>(LpM0;IZFLoX0;FZLSG;LcR;JLjava/util/List;IIILFg1;II)V

    goto/16 :goto_4a

    :cond_13
    move-object/from16 v40, v0

    move-object/from16 v21, v6

    move-object/from16 v50, v10

    move-object/from16 v19, v14

    move/from16 v10, v30

    move/from16 v41, v31

    move-object/from16 v0, v37

    move-object/from16 v6, p1

    move-object/from16 v37, v15

    const-wide/16 v14, 0x0

    if-lt v11, v13, :cond_14

    add-int/lit8 v11, v13, -0x1

    const/4 v2, 0x0

    :cond_14
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v20

    sub-int v2, v2, v20

    if-nez v11, :cond_15

    if-gez v2, :cond_15

    add-int v20, v20, v2

    const/4 v2, 0x0

    :cond_15
    new-instance v14, LRh;

    invoke-direct {v14}, LRh;-><init>()V

    neg-int v15, v12

    if-gez v10, :cond_16

    move/from16 v22, v10

    :goto_12
    move/from16 v25, v2

    goto :goto_13

    :cond_16
    const/16 v22, 0x0

    goto :goto_12

    :goto_13
    add-int v2, v15, v22

    add-int v22, v25, v2

    move-object/from16 v51, v0

    move/from16 v25, v5

    move/from16 v5, v22

    move/from16 v22, v11

    const/4 v11, 0x0

    :goto_14
    iget-wide v0, v3, LmM0;->e:J

    if-gez v5, :cond_17

    if-lez v22, :cond_17

    move-object/from16 v27, v7

    add-int/lit8 v7, v22, -0x1

    invoke-virtual {v3, v7, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v14, v1, v0}, LRh;->add(ILjava/lang/Object;)V

    iget v1, v0, LpM0;->o:I

    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    move-result v11

    iget v0, v0, LpM0;->n:I

    add-int/2addr v5, v0

    move/from16 v22, v7

    move-object/from16 v7, v27

    goto :goto_14

    :cond_17
    move-object/from16 v27, v7

    if-ge v5, v2, :cond_18

    sub-int v5, v2, v5

    sub-int v20, v20, v5

    move v5, v2

    :cond_18
    move/from16 v7, v20

    sub-int/2addr v5, v2

    const/16 v44, 0x0

    add-int v16, v36, v41

    move/from16 v52, v10

    if-gez v16, :cond_19

    const/4 v10, 0x0

    :goto_15
    move/from16 v20, v11

    goto :goto_16

    :cond_19
    move/from16 v10, v16

    goto :goto_15

    :goto_16
    neg-int v11, v5

    move/from16 v32, v5

    move v5, v11

    move/from16 v53, v15

    move/from16 v33, v22

    const/4 v11, 0x0

    const/16 v28, 0x0

    :goto_17
    iget v15, v14, LRh;->c:I

    if-ge v11, v15, :cond_1b

    if-lt v5, v10, :cond_1a

    invoke-virtual {v14, v11}, LRh;->b(I)Ljava/lang/Object;

    move/from16 v28, v17

    goto :goto_17

    :cond_1a
    add-int/lit8 v33, v33, 0x1

    invoke-virtual {v14, v11}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LpM0;

    iget v15, v15, LpM0;->n:I

    add-int/2addr v5, v15

    add-int/lit8 v11, v11, 0x1

    goto :goto_17

    :cond_1b
    move/from16 v11, v20

    move/from16 v54, v28

    move/from16 v15, v33

    :goto_18
    if-ge v15, v13, :cond_1d

    if-lt v5, v10, :cond_1c

    if-lez v5, :cond_1c

    invoke-virtual {v14}, LRh;->isEmpty()Z

    move-result v20

    if-eqz v20, :cond_1d

    :cond_1c
    move/from16 v20, v10

    goto :goto_19

    :cond_1d
    move/from16 v55, v13

    move/from16 v10, v36

    goto :goto_1b

    :goto_19
    invoke-virtual {v3, v15, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v10

    move/from16 v55, v13

    iget v13, v10, LpM0;->n:I

    add-int/2addr v5, v13

    if-gt v5, v2, :cond_1e

    move/from16 v28, v2

    add-int/lit8 v2, v55, -0x1

    if-eq v15, v2, :cond_1f

    add-int/lit8 v2, v15, 0x1

    sub-int v32, v32, v13

    move/from16 v22, v2

    move/from16 v54, v17

    goto :goto_1a

    :cond_1e
    move/from16 v28, v2

    :cond_1f
    iget v2, v10, LpM0;->o:I

    invoke-static {v11, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {v14, v10}, LRh;->addLast(Ljava/lang/Object;)V

    move v11, v2

    :goto_1a
    add-int/lit8 v15, v15, 0x1

    move/from16 v10, v20

    move/from16 v2, v28

    move/from16 v13, v55

    goto :goto_18

    :goto_1b
    if-ge v5, v10, :cond_22

    sub-int v2, v10, v5

    sub-int v32, v32, v2

    add-int/2addr v5, v2

    move v13, v11

    move/from16 v11, v32

    :goto_1c
    if-ge v11, v12, :cond_20

    if-lez v22, :cond_20

    move/from16 v20, v2

    add-int/lit8 v2, v22, -0x1

    move/from16 v28, v5

    invoke-virtual {v3, v2, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v5

    move/from16 v22, v2

    const/4 v2, 0x0

    invoke-virtual {v14, v2, v5}, LRh;->add(ILjava/lang/Object;)V

    iget v2, v5, LpM0;->o:I

    invoke-static {v13, v2}, Ljava/lang/Math;->max(II)I

    move-result v13

    iget v2, v5, LpM0;->n:I

    add-int/2addr v11, v2

    move/from16 v2, v20

    move/from16 v5, v28

    goto :goto_1c

    :cond_20
    move/from16 v20, v2

    move/from16 v28, v5

    add-int v2, v7, v20

    if-gez v11, :cond_21

    add-int/2addr v2, v11

    add-int v5, v28, v11

    move v11, v5

    move/from16 v32, v12

    move/from16 v12, v22

    const/4 v5, 0x0

    goto :goto_1d

    :cond_21
    move v5, v11

    move/from16 v32, v12

    move/from16 v12, v22

    move/from16 v11, v28

    goto :goto_1d

    :cond_22
    move v2, v7

    move v13, v11

    move v11, v5

    move/from16 v5, v32

    move/from16 v32, v12

    move/from16 v12, v22

    :goto_1d
    invoke-static/range {v25 .. v25}, Ljava/lang/Math;->round(F)I

    move-result v20

    move/from16 v22, v13

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->signum(I)I

    move-result v13

    move/from16 v36, v15

    invoke-static {v2}, Ljava/lang/Integer;->signum(I)I

    move-result v15

    if-ne v13, v15, :cond_23

    invoke-static/range {v25 .. v25}, Ljava/lang/Math;->round(F)I

    move-result v13

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v15

    if-lt v13, v15, :cond_23

    int-to-float v13, v2

    goto :goto_1e

    :cond_23
    move/from16 v13, v25

    :goto_1e
    sub-float v15, v25, v13

    const/16 v20, 0x0

    if-eqz v24, :cond_24

    if-le v2, v7, :cond_24

    cmpg-float v25, v15, v20

    if-gtz v25, :cond_24

    sub-int/2addr v2, v7

    int-to-float v2, v2

    add-float v20, v2, v15

    :cond_24
    move/from16 v15, v20

    if-ltz v5, :cond_25

    goto :goto_1f

    :cond_25
    const-string v2, "negative currentFirstItemScrollOffset"

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1f
    neg-int v2, v5

    invoke-virtual {v14}, LRh;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    if-gtz v32, :cond_26

    if-gez v52, :cond_27

    :cond_26
    move/from16 v20, v2

    goto :goto_21

    :cond_27
    move/from16 v20, v2

    move-object v2, v7

    :goto_20
    move/from16 v25, v5

    const/4 v5, 0x0

    goto :goto_23

    :goto_21
    invoke-virtual {v14}, LRh;->a()I

    move-result v2

    move-object/from16 v25, v7

    const/4 v7, 0x0

    :goto_22
    if-ge v7, v2, :cond_28

    invoke-virtual {v14, v7}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v28

    move/from16 v33, v2

    move-object/from16 v2, v28

    check-cast v2, LpM0;

    iget v2, v2, LpM0;->n:I

    if-eqz v5, :cond_28

    if-gt v2, v5, :cond_28

    move/from16 v28, v2

    invoke-static {v14}, LUv2;->H(Ljava/util/List;)I

    move-result v2

    if-eq v7, v2, :cond_28

    sub-int v5, v5, v28

    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v14, v7}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, LpM0;

    move/from16 v2, v33

    goto :goto_22

    :cond_28
    move-object/from16 v2, v25

    goto :goto_20

    :goto_23
    invoke-static {v5, v12}, Ljava/lang/Math;->max(II)I

    move-result v7

    add-int/lit8 v12, v12, -0x1

    if-gt v7, v12, :cond_2a

    move-object/from16 v5, v44

    :goto_24
    if-nez v5, :cond_29

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :cond_29
    move/from16 v56, v13

    invoke-virtual {v3, v12, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v13

    invoke-interface {v5, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v12, v7, :cond_2b

    add-int/lit8 v12, v12, -0x1

    move/from16 v13, v56

    goto :goto_24

    :cond_2a
    move/from16 v56, v13

    move-object/from16 v5, v44

    :cond_2b
    move-object v12, v4

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v13

    add-int/lit8 v13, v13, -0x1

    if-ltz v13, :cond_2f

    :goto_25
    add-int/lit8 v28, v13, -0x1

    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    if-ge v13, v7, :cond_2d

    if-nez v5, :cond_2c

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :cond_2c
    invoke-virtual {v3, v13, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v13

    invoke-interface {v5, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2d
    if-gez v28, :cond_2e

    goto :goto_26

    :cond_2e
    move/from16 v13, v28

    goto :goto_25

    :cond_2f
    :goto_26
    if-nez v5, :cond_30

    move-object/from16 v5, v19

    :cond_30
    move-object v7, v5

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v13

    move/from16 v28, v22

    move-object/from16 v22, v12

    move/from16 v12, v28

    move-object/from16 v28, v7

    const/4 v7, 0x0

    :goto_27
    if-ge v7, v13, :cond_31

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v33

    move/from16 v34, v7

    move-object/from16 v7, v33

    check-cast v7, LpM0;

    iget v7, v7, LpM0;->o:I

    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    move-result v12

    add-int/lit8 v7, v34, 0x1

    goto :goto_27

    :cond_31
    invoke-static {v14}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    iget v7, v7, LpM0;->a:I

    add-int/lit8 v13, v55, -0x1

    invoke-static {v7, v13}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v14}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LpM0;

    iget v13, v13, LpM0;->a:I

    add-int/lit8 v13, v13, 0x1

    if-gt v13, v7, :cond_33

    move-object/from16 v33, v44

    :goto_28
    if-nez v33, :cond_32

    new-instance v33, Ljava/util/ArrayList;

    invoke-direct/range {v33 .. v33}, Ljava/util/ArrayList;-><init>()V

    :cond_32
    move/from16 v34, v12

    move/from16 v57, v15

    move-object/from16 v12, v33

    invoke-virtual {v3, v13, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v15

    invoke-interface {v12, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v13, v7, :cond_34

    add-int/lit8 v13, v13, 0x1

    move-object/from16 v33, v12

    move/from16 v12, v34

    move/from16 v15, v57

    goto :goto_28

    :cond_33
    move/from16 v34, v12

    move/from16 v57, v15

    move-object/from16 v12, v44

    :cond_34
    if-eqz v12, :cond_35

    invoke-static {v12}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LpM0;

    iget v13, v13, LpM0;->a:I

    if-le v13, v7, :cond_35

    invoke-static {v12}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    iget v7, v7, LpM0;->a:I

    :cond_35
    invoke-interface/range {v22 .. v22}, Ljava/util/Collection;->size()I

    move-result v13

    move-object v15, v12

    const/4 v12, 0x0

    :goto_29
    if-ge v12, v13, :cond_38

    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Ljava/lang/Number;

    move-object/from16 v33, v4

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-le v4, v7, :cond_37

    if-nez v15, :cond_36

    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    :cond_36
    invoke-virtual {v3, v4, v0, v1}, LmM0;->F0(IJ)LpM0;

    move-result-object v4

    invoke-interface {v15, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_37
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v4, v33

    goto :goto_29

    :cond_38
    if-nez v15, :cond_39

    move-object/from16 v15, v19

    :cond_39
    move-object v0, v15

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v1

    move/from16 v12, v34

    const/4 v4, 0x0

    :goto_2a
    if-ge v4, v1, :cond_3a

    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    iget v7, v7, LpM0;->o:I

    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    move-result v12

    add-int/lit8 v4, v4, 0x1

    goto :goto_2a

    :cond_3a
    invoke-virtual {v14}, LRh;->first()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3b

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3b

    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3b

    move/from16 v1, v17

    goto :goto_2b

    :cond_3b
    const/4 v1, 0x0

    :goto_2b
    if-eqz v43, :cond_3c

    move v4, v12

    goto :goto_2c

    :cond_3c
    move v4, v11

    :goto_2c
    invoke-static {v4, v8, v9}, LtE;->g(IJ)I

    move-result v13

    if-eqz v43, :cond_3d

    move v12, v11

    :cond_3d
    invoke-static {v12, v8, v9}, LtE;->f(IJ)I

    move-result v12

    if-eqz v43, :cond_3e

    move v4, v12

    goto :goto_2d

    :cond_3e
    move v4, v13

    :goto_2d
    invoke-static {v4, v10}, Ljava/lang/Math;->min(II)I

    move-result v7

    if-ge v11, v7, :cond_3f

    move/from16 v7, v17

    goto :goto_2e

    :cond_3f
    const/4 v7, 0x0

    :goto_2e
    if-eqz v7, :cond_41

    if-nez v20, :cond_40

    goto :goto_2f

    :cond_40
    const-string v19, "non-zero itemsScrollOffset"

    invoke-static/range {v19 .. v19}, Lvw0;->c(Ljava/lang/String;)V

    :cond_41
    :goto_2f
    move-object/from16 v19, v0

    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v14}, LRh;->a()I

    move-result v22

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v33

    add-int v33, v33, v22

    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v22

    move/from16 v46, v1

    add-int v1, v22, v33

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz v7, :cond_4a

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_42

    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_42

    goto :goto_30

    :cond_42
    const-string v1, "no extra items"

    invoke-static {v1}, Lvw0;->a(Ljava/lang/String;)V

    :goto_30
    invoke-virtual {v14}, LRh;->a()I

    move-result v1

    new-array v5, v1, [I

    const/4 v7, 0x0

    :goto_31
    if-ge v7, v1, :cond_43

    invoke-virtual {v14, v7}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LpM0;

    iget v15, v15, LpM0;->m:I

    aput v15, v5, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_31

    :cond_43
    new-array v7, v1, [I

    if-eqz v43, :cond_45

    move-object/from16 v1, v42

    if-eqz v1, :cond_44

    invoke-interface {v1, v6, v4, v5, v7}, LKh;->f(LcR;I[I[I)V

    move-object v1, v2

    move-object/from16 v23, v3

    goto :goto_32

    :cond_44
    invoke-static/range {v18 .. v18}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :cond_45
    if-eqz v23, :cond_49

    sget-object v6, LbJ0;->a:LbJ0;

    move-object v1, v2

    move-object/from16 v2, v23

    move-object/from16 v23, v3

    move-object/from16 v3, p1

    invoke-interface/range {v2 .. v7}, LIh;->e(LcR;I[ILbJ0;[I)V

    :goto_32
    invoke-static {v7}, Lli;->x0([I)LBx0;

    move-result-object v2

    iget v3, v2, Lzx0;->a:I

    iget v4, v2, Lzx0;->b:I

    iget v2, v2, Lzx0;->c:I

    if-lez v2, :cond_46

    if-le v3, v4, :cond_47

    :cond_46
    if-gez v2, :cond_48

    if-gt v4, v3, :cond_48

    :cond_47
    :goto_33
    aget v5, v7, v3

    invoke-virtual {v14, v3}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LpM0;

    invoke-virtual {v6, v5, v13, v12}, LpM0;->b(III)V

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v3, v4, :cond_48

    add-int/2addr v3, v2

    goto :goto_33

    :cond_48
    move-object/from16 v42, v1

    move-object/from16 v2, v27

    goto :goto_37

    :cond_49
    const-string v0, "null horizontalArrangement when isVertical == false"

    invoke-static {v0}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :cond_4a
    move-object v1, v2

    move-object/from16 v23, v3

    move-object/from16 v2, v27

    invoke-interface/range {v28 .. v28}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v6, v20

    const/4 v4, 0x0

    :goto_34
    if-ge v4, v3, :cond_4b

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    move-object/from16 v42, v1

    iget v1, v7, LpM0;->n:I

    sub-int/2addr v6, v1

    invoke-virtual {v7, v6, v13, v12}, LpM0;->b(III)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v1, v42

    goto :goto_34

    :cond_4b
    move-object/from16 v42, v1

    invoke-virtual {v14}, LRh;->a()I

    move-result v1

    move/from16 v3, v20

    const/4 v4, 0x0

    :goto_35
    if-ge v4, v1, :cond_4c

    invoke-virtual {v14, v4}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LpM0;

    invoke-virtual {v5, v3, v13, v12}, LpM0;->b(III)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v5, v5, LpM0;->n:I

    add-int/2addr v3, v5

    add-int/lit8 v4, v4, 0x1

    goto :goto_35

    :cond_4c
    invoke-interface/range {v19 .. v19}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v4, 0x0

    :goto_36
    if-ge v4, v1, :cond_4d

    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LpM0;

    invoke-virtual {v5, v3, v13, v12}, LpM0;->b(III)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v5, v5, LpM0;->n:I

    add-int/2addr v3, v5

    add-int/lit8 v4, v4, 0x1

    goto :goto_36

    :cond_4d
    :goto_37
    iget-object v1, v2, LkM0;->d:LH9;

    move/from16 v4, v25

    const/16 v25, 0x1

    move-object/from16 v22, v1

    move/from16 v27, v4

    move/from16 v28, v11

    move/from16 v20, v12

    move/from16 v19, v13

    move-object/from16 v18, v21

    move-object/from16 v21, v0

    invoke-virtual/range {v18 .. v28}, LBL0;->e(IILjava/util/ArrayList;LH9;LA;ZIZII)V

    move/from16 v0, v20

    move-object/from16 v1, v21

    move-object/from16 v3, v23

    move/from16 v5, v28

    if-nez v24, :cond_51

    invoke-virtual/range {v18 .. v18}, LBL0;->d()J

    if-nez v29, :cond_51

    if-eqz v43, :cond_4e

    move v6, v0

    :goto_38
    const-wide/16 v11, 0x0

    goto :goto_39

    :cond_4e
    move v6, v13

    goto :goto_38

    :goto_39
    long-to-int v7, v11

    invoke-static {v13, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-static {v7, v8, v9}, LtE;->g(IJ)I

    move-result v13

    long-to-int v7, v11

    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v0, v8, v9}, LtE;->f(IJ)I

    move-result v12

    if-eqz v43, :cond_4f

    move v0, v12

    goto :goto_3a

    :cond_4f
    move v0, v13

    :goto_3a
    if-eq v0, v6, :cond_50

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v9, 0x0

    :goto_3b
    if-ge v9, v6, :cond_50

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LpM0;

    iput v0, v7, LpM0;->q:I

    add-int/lit8 v9, v9, 0x1

    goto :goto_3b

    :cond_50
    move/from16 v34, v12

    :goto_3c
    move/from16 v33, v13

    goto :goto_3d

    :cond_51
    move/from16 v34, v0

    goto :goto_3c

    :goto_3d
    invoke-virtual {v14}, LRh;->j()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    if-eqz v0, :cond_52

    iget v9, v0, LpM0;->a:I

    move/from16 v28, v9

    goto :goto_3e

    :cond_52
    const/16 v28, 0x0

    :goto_3e
    invoke-virtual {v14}, LRh;->m()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    if-eqz v0, :cond_53

    iget v9, v0, LpM0;->a:I

    move/from16 v29, v9

    goto :goto_3f

    :cond_53
    const/16 v29, 0x0

    :goto_3f
    iget-object v0, v2, LkM0;->b:LjM0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v31, Lux0;->a:Lo31;

    new-instance v0, Lk0;

    const/16 v2, 0x19

    invoke-direct {v0, v3, v2}, Lk0;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v2, p0

    iget-object v6, v2, LnM0;->h:Lxh1;

    move-object/from16 v35, v0

    move-object/from16 v30, v1

    move-object/from16 v27, v6

    invoke-static/range {v27 .. v35}, Lbv2;->i(Lxh1;IILjava/util/ArrayList;Lo31;IIILkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v47

    if-eqz v46, :cond_55

    invoke-static/range {v30 .. v30}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    if-eqz v0, :cond_54

    iget v0, v0, LpM0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_40

    :cond_54
    move-object/from16 v0, v44

    goto :goto_40

    :cond_55
    invoke-virtual {v14}, LRh;->j()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    if-eqz v0, :cond_54

    iget v0, v0, LpM0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :goto_40
    if-eqz v46, :cond_57

    invoke-static/range {v30 .. v30}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpM0;

    if-eqz v1, :cond_56

    iget v1, v1, LpM0;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    :goto_41
    move/from16 v15, v36

    :goto_42
    move/from16 v13, v55

    goto :goto_43

    :cond_56
    move/from16 v15, v36

    move-object/from16 v11, v44

    goto :goto_42

    :cond_57
    invoke-virtual {v14}, LRh;->m()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpM0;

    if-eqz v1, :cond_56

    iget v1, v1, LpM0;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    goto :goto_41

    :goto_43
    if-lt v15, v13, :cond_59

    if-le v5, v10, :cond_58

    goto :goto_44

    :cond_58
    const/4 v5, 0x0

    goto :goto_45

    :cond_59
    :goto_44
    move/from16 v5, v17

    :goto_45
    new-instance v44, LvK0;

    const/16 v49, 0x1

    move/from16 v48, v24

    move-object/from16 v46, v30

    invoke-direct/range {v44 .. v49}, LvK0;-><init>(LV31;Ljava/util/ArrayList;Ljava/util/List;ZI)V

    move-object/from16 v7, v44

    move-object/from16 v1, v46

    move-object/from16 v6, v47

    add-int v8, v33, v39

    move-wide/from16 v9, p2

    invoke-static {v8, v9, v10}, LtE;->g(IJ)I

    move-result v8

    add-int v12, v34, v38

    invoke-static {v12, v9, v10}, LtE;->f(IJ)I

    move-result v9

    move-object/from16 v12, v37

    move-object/from16 v10, v51

    invoke-interface {v10, v8, v9, v12, v7}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v7

    if-eqz v0, :cond_5a

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_46

    :cond_5a
    const/4 v9, 0x0

    :goto_46
    if-eqz v11, :cond_5b

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_47

    :cond_5b
    const/4 v0, 0x0

    :goto_47
    invoke-static {v9, v0, v1, v6}, Lpe0;->d0(IILjava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    move-result-object v14

    if-eqz v43, :cond_5c

    sget-object v0, LFg1;->a:LFg1;

    :goto_48
    move-object/from16 v18, v0

    goto :goto_49

    :cond_5c
    sget-object v0, LFg1;->b:LFg1;

    goto :goto_48

    :goto_49
    new-instance v2, LoM0;

    iget-wide v0, v3, LmM0;->e:J

    move-object/from16 v11, p1

    move-object/from16 v37, v10

    move/from16 v17, v13

    move/from16 v19, v41

    move-object/from16 v3, v42

    move-object/from16 v10, v50

    move/from16 v20, v52

    move/from16 v15, v53

    move/from16 v9, v54

    move/from16 v6, v56

    move/from16 v8, v57

    move-wide v12, v0

    invoke-direct/range {v2 .. v20}, LoM0;-><init>(LpM0;IZFLoX0;FZLSG;LcR;JLjava/util/List;IIILFg1;II)V

    :goto_4a
    invoke-interface/range {v37 .. v37}, LTy0;->z()Z

    move-result v0

    move-object/from16 v3, v40

    const/4 v1, 0x0

    invoke-virtual {v3, v2, v0, v1}, LxM0;->g(LoM0;ZZ)V

    iget-object v0, v3, LxM0;->a:LQO;

    return-object v2

    :goto_4b
    invoke-static {v4, v7, v5}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0

    :cond_5d
    const-string v0, "null horizontalAlignment when isVertical == false"

    invoke-static {v0}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0
.end method
