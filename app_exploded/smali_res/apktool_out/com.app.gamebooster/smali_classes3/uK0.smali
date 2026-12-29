.class public final LuK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGL0;


# instance fields
.field public final synthetic a:LHK0;

.field public final synthetic b:Lrk1;

.field public final synthetic c:Lte0;

.field public final synthetic d:LIi0;

.field public final synthetic e:LKh;

.field public final synthetic f:LSG;

.field public final synthetic g:Lxh1;


# direct methods
.method public constructor <init>(LHK0;Lrk1;LcF0;LIi0;LKh;LIh;LSG;Lqi0;Lxh1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuK0;->a:LHK0;

    iput-object p2, p0, LuK0;->b:Lrk1;

    iput-object p3, p0, LuK0;->c:Lte0;

    iput-object p4, p0, LuK0;->d:LIi0;

    iput-object p5, p0, LuK0;->e:LKh;

    iput-object p7, p0, LuK0;->f:LSG;

    iput-object p9, p0, LuK0;->g:Lxh1;

    return-void
.end method


# virtual methods
.method public final a(LHL0;J)LoX0;
    .locals 64

    move-object/from16 v1, p0

    move-object/from16 v11, p1

    move-wide/from16 v12, p2

    const-wide/16 v14, 0x0

    invoke-static {v14, v15, v14, v15}, LGx0;->a(JJ)Z

    move-result v0

    iget-object v2, v11, LHL0;->b:LZ12;

    iget-object v3, v1, LuK0;->a:LHK0;

    iget-object v4, v3, LHK0;->s:LV31;

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    iget-boolean v4, v3, LHK0;->b:Z

    const/16 v16, 0x1

    if-nez v4, :cond_1

    invoke-interface {v2}, LTy0;->z()Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    const/16 v25, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move/from16 v25, v16

    :goto_1
    sget-object v4, LFg1;->a:LFg1;

    invoke-static {v12, v13, v4}, LQF0;->r(JLFg1;)V

    invoke-interface {v2}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v6

    iget-object v7, v1, LuK0;->b:Lrk1;

    move-object v8, v7

    check-cast v8, Ltk1;

    invoke-virtual {v8, v6}, Ltk1;->a(LbJ0;)F

    move-result v6

    invoke-interface {v2, v6}, LcR;->G(F)I

    move-result v6

    invoke-interface {v2}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v8

    move-object v9, v7

    check-cast v9, Ltk1;

    invoke-virtual {v9, v8}, Ltk1;->b(LbJ0;)F

    move-result v8

    invoke-interface {v2, v8}, LcR;->G(F)I

    move-result v8

    check-cast v7, Ltk1;

    iget v9, v7, Ltk1;->b:F

    invoke-interface {v2, v9}, LcR;->G(F)I

    move-result v9

    iget v7, v7, Ltk1;->d:F

    invoke-interface {v2, v7}, LcR;->G(F)I

    move-result v7

    add-int/2addr v7, v9

    add-int/2addr v8, v6

    sub-int v20, v7, v9

    neg-int v10, v8

    neg-int v14, v7

    invoke-static {v10, v14, v12, v13}, LtE;->i(IIJ)J

    move-result-wide v14

    iget-object v10, v1, LuK0;->c:Lte0;

    invoke-interface {v10}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LpK0;

    iget-object v5, v10, LpK0;->b:LoK0;

    iget-object v5, v5, LoK0;->f:LCK0;

    move/from16 v36, v0

    iget-object v0, v1, LuK0;->d:LIi0;

    move-object/from16 v18, v3

    iget-object v3, v0, LIi0;->d:LAK0;

    move-object/from16 v19, v4

    if-eqz v3, :cond_2

    iget-wide v3, v0, LIi0;->b:J

    invoke-static {v3, v4, v14, v15}, LqE;->b(JJ)Z

    move-result v3

    if-eqz v3, :cond_2

    iget v3, v0, LIi0;->c:F

    invoke-interface {v2}, LcR;->getDensity()F

    move-result v4

    cmpg-float v3, v3, v4

    if-nez v3, :cond_2

    iget-object v0, v0, LIi0;->d:LAK0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    iput-wide v14, v0, LIi0;->b:J

    invoke-interface {v2}, LcR;->getDensity()F

    move-result v3

    iput v3, v0, LIi0;->c:F

    iget-object v3, v0, LIi0;->a:Lca;

    new-instance v4, LqE;

    invoke-direct {v4, v14, v15}, LqE;-><init>(J)V

    invoke-virtual {v3, v11, v4}, Lca;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LAK0;

    iput-object v3, v0, LIi0;->d:LAK0;

    move-object v0, v3

    :goto_2
    iget-object v3, v0, LAK0;->a:[I

    array-length v3, v3

    iget v4, v5, LCK0;->a:I

    if-eq v3, v4, :cond_3

    iput v3, v5, LCK0;->a:I

    iget-object v4, v5, LCK0;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    move-object/from16 v31, v0

    new-instance v0, LyV0;

    move/from16 v24, v3

    const/4 v3, 0x0

    invoke-direct {v0, v3, v3}, LyV0;-><init>(II)V

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v5, LCK0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    goto :goto_3

    :cond_3
    move-object/from16 v31, v0

    move/from16 v24, v3

    const/4 v3, 0x0

    :goto_3
    iget-object v0, v1, LuK0;->e:LKh;

    invoke-interface {v0}, LKh;->d()F

    move-result v4

    invoke-interface {v2, v4}, LcR;->G(F)I

    move-result v21

    iget-object v4, v10, LpK0;->b:LoK0;

    invoke-virtual {v4}, LoK0;->g0()LH9;

    move-result-object v4

    iget v4, v4, LH9;->b:I

    invoke-static {v12, v13}, LqE;->g(J)I

    move-result v17

    sub-int v11, v17, v7

    move/from16 v32, v4

    int-to-long v3, v6

    const/16 v6, 0x20

    shl-long/2addr v3, v6

    move-object v6, v2

    move-wide/from16 v22, v3

    int-to-long v2, v9

    const-wide v26, 0xffffffffL

    and-long v2, v2, v26

    or-long v2, v22, v2

    new-instance v37, LsK0;

    move-object v4, v6

    iget-object v6, v1, LuK0;->a:LHK0;

    move-object/from16 v22, v0

    move-object/from16 v44, v4

    move-object/from16 v35, v5

    move/from16 v45, v7

    move/from16 v46, v8

    move v7, v9

    move-object/from16 v0, v18

    move/from16 v8, v20

    move/from16 v5, v21

    move-object/from16 v4, p1

    move-wide/from16 v62, v2

    move-object v3, v10

    move-wide/from16 v9, v62

    move-object/from16 v2, v37

    move-object/from16 v37, v19

    invoke-direct/range {v2 .. v10}, LsK0;-><init>(LpK0;LHL0;ILHK0;IIJ)V

    new-instance v30, LtK0;

    move-object/from16 v34, v2

    move/from16 v33, v21

    invoke-direct/range {v30 .. v35}, LtK0;-><init>(LAK0;IILsK0;LCK0;)V

    move-object/from16 v6, v30

    move/from16 v4, v32

    move-object/from16 v5, v34

    move-object/from16 v2, v35

    iget-object v9, v6, LtK0;->f:Ljava/lang/Object;

    check-cast v9, LCK0;

    new-instance v10, LS;

    move/from16 v30, v8

    const/16 v8, 0xf

    invoke-direct {v10, v8, v2, v6}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lk0;

    move-object/from16 v31, v10

    const/16 v10, 0x15

    invoke-direct {v8, v2, v10}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v10

    const/16 v17, 0x0

    if-eqz v10, :cond_4

    invoke-virtual {v10}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v18

    move-object/from16 v32, v8

    move-object/from16 v8, v18

    :goto_4
    move-object/from16 v18, v9

    goto :goto_5

    :cond_4
    move-object/from16 v32, v8

    move-object/from16 v8, v17

    goto :goto_4

    :goto_5
    invoke-static {v10}, LeM;->c0(LOW1;)LOW1;

    move-result-object v9

    move/from16 v35, v11

    :try_start_0
    iget-object v11, v0, LHK0;->d:LzK0;

    move-object/from16 v34, v6

    iget-object v6, v11, LzK0;->b:LLl1;

    invoke-virtual {v6}, LLl1;->h()I

    move-result v6

    move/from16 v47, v7

    iget-object v7, v11, LzK0;->e:Ljava/lang/Object;

    invoke-static {v3, v7, v6}, LH02;->w(LEL0;Ljava/lang/Object;I)I

    move-result v7

    if-eq v6, v7, :cond_5

    iget-object v12, v11, LzK0;->b:LLl1;

    invoke-virtual {v12, v7}, LLl1;->i(I)V

    iget-object v12, v11, LzK0;->f:LJL0;

    invoke-virtual {v12, v6}, LJL0;->b(I)V

    :cond_5
    if-lt v7, v4, :cond_7

    if-gtz v4, :cond_6

    goto :goto_6

    :cond_6
    add-int/lit8 v6, v4, -0x1

    invoke-virtual {v2, v6}, LCK0;->e(I)I

    move-result v2

    const/4 v6, 0x0

    goto :goto_7

    :catchall_0
    move-exception v0

    goto/16 :goto_45

    :cond_7
    :goto_6
    invoke-virtual {v2, v7}, LCK0;->e(I)I

    move-result v2

    iget-object v6, v11, LzK0;->c:LLl1;

    invoke-virtual {v6}, LLl1;->h()I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_7
    invoke-static {v10, v9, v8}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v7, v0, LHK0;->q:LPL0;

    iget-object v8, v0, LHK0;->n:LxZ1;

    invoke-static {v3, v7, v8}, LR81;->p(LEL0;LPL0;LxZ1;)Ljava/util/List;

    move-result-object v3

    invoke-interface/range {v44 .. v44}, LTy0;->z()Z

    move-result v7

    if-nez v7, :cond_9

    if-nez v25, :cond_8

    goto :goto_8

    :cond_8
    iget-object v7, v0, LHK0;->v:LbA2;

    iget-object v7, v7, LbA2;->b:Ljava/lang/Object;

    check-cast v7, Ljd;

    iget-object v7, v7, Ljd;->b:LOl1;

    invoke-virtual {v7}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    goto :goto_9

    :cond_9
    :goto_8
    iget v7, v0, LHK0;->g:F

    :goto_9
    iget-object v8, v0, LHK0;->m:LBL0;

    invoke-interface/range {v44 .. v44}, LTy0;->z()Z

    move-result v23

    iget-object v9, v0, LHK0;->c:LwK0;

    iget-object v10, v0, LHK0;->r:LV31;

    if-ltz v47, :cond_a

    goto :goto_a

    :cond_a
    const-string v11, "negative beforeContentPadding"

    invoke-static {v11}, Lvw0;->a(Ljava/lang/String;)V

    :goto_a
    if-ltz v30, :cond_b

    goto :goto_b

    :cond_b
    const-string v11, "negative afterContentPadding"

    invoke-static {v11}, Lvw0;->a(Ljava/lang/String;)V

    :goto_b
    sget-object v11, Lt00;->a:Lt00;

    iget-object v12, v5, LsK0;->c:LpK0;

    move-object v13, v10

    iget-object v10, v1, LuK0;->f:LSG;

    sget-object v38, Ls00;->a:Ls00;

    if-gtz v4, :cond_d

    invoke-static {v14, v15}, LqE;->j(J)I

    move-result v18

    invoke-static {v14, v15}, LqE;->i(J)I

    move-result v19

    new-instance v20, Ljava/util/ArrayList;

    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v12, LpK0;->c:LH9;

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v21, v2

    move-object/from16 v22, v5

    move-object/from16 v17, v8

    invoke-virtual/range {v17 .. v27}, LBL0;->e(IILjava/util/ArrayList;LH9;LA;ZIZII)V

    move-object/from16 v5, v17

    if-nez v23, :cond_c

    invoke-virtual {v5}, LBL0;->d()J

    if-nez v36, :cond_c

    const-wide/16 v2, 0x0

    long-to-int v4, v2

    invoke-static {v4, v14, v15}, LtE;->g(IJ)I

    move-result v18

    long-to-int v2, v2

    invoke-static {v2, v14, v15}, LtE;->f(IJ)I

    move-result v19

    :cond_c
    new-instance v2, LEb;

    const/16 v3, 0x1d

    invoke-direct {v2, v3}, LEb;-><init>(I)V

    add-int v3, v18, v46

    move-wide/from16 v4, p2

    invoke-static {v3, v4, v5}, LtE;->g(IJ)I

    move-result v3

    add-int v6, v19, v45

    invoke-static {v6, v4, v5}, LtE;->f(IJ)I

    move-result v4

    move-object/from16 v5, v44

    invoke-interface {v5, v3, v4, v11, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v7

    move/from16 v8, v47

    neg-int v2, v8

    add-int v17, v35, v30

    move/from16 v16, v2

    new-instance v2, LwK0;

    const/4 v9, 0x0

    const/16 v18, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object/from16 v11, p1

    move-object/from16 v47, v0

    move/from16 v12, v24

    move/from16 v20, v30

    move-object/from16 v13, v31

    move-object/from16 v14, v32

    move/from16 v21, v33

    move-object/from16 v19, v37

    move-object/from16 v15, v38

    move-object/from16 v0, v44

    invoke-direct/range {v2 .. v21}, LwK0;-><init>(LyK0;IZFLoX0;FZLSG;LcR;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIILFg1;II)V

    goto/16 :goto_44

    :cond_d
    move/from16 v20, v2

    move/from16 v21, v6

    move/from16 v27, v7

    move-object/from16 v50, v10

    move-object/from16 v49, v13

    move/from16 v26, v24

    move-object/from16 v13, v31

    move-object/from16 v48, v32

    move/from16 v10, v33

    move-object/from16 v19, v38

    move-object v7, v5

    move-object/from16 v24, v8

    move/from16 v8, v47

    move-object/from16 v47, v0

    move-object/from16 v0, v44

    move/from16 v44, v30

    invoke-static/range {v27 .. v27}, Ljava/lang/Math;->round(F)I

    move-result v30

    sub-int v21, v21, v30

    if-nez v20, :cond_e

    if-gez v21, :cond_e

    add-int v30, v30, v21

    const/16 v21, 0x0

    :cond_e
    move/from16 v51, v10

    new-instance v10, LRh;

    invoke-direct {v10}, LRh;-><init>()V

    move-object/from16 v52, v13

    neg-int v13, v8

    if-gez v51, :cond_f

    move/from16 v31, v51

    :goto_c
    move/from16 v53, v13

    goto :goto_d

    :cond_f
    const/16 v31, 0x0

    goto :goto_c

    :goto_d
    add-int v13, v53, v31

    add-int v21, v21, v13

    move-object/from16 v54, v0

    move/from16 v0, v21

    :goto_e
    if-gez v0, :cond_10

    if-lez v20, :cond_10

    move-object/from16 v55, v11

    add-int/lit8 v11, v20, -0x1

    move-object/from16 v5, v34

    invoke-virtual {v5, v11}, LtK0;->h(I)LyK0;

    move-result-object v6

    move/from16 v20, v11

    const/4 v11, 0x0

    invoke-virtual {v10, v11, v6}, LRh;->add(ILjava/lang/Object;)V

    iget v6, v6, LyK0;->g:I

    add-int/2addr v0, v6

    move-object/from16 v11, v55

    goto :goto_e

    :cond_10
    move-object/from16 v55, v11

    move-object/from16 v5, v34

    if-ge v0, v13, :cond_11

    sub-int v0, v13, v0

    sub-int v30, v30, v0

    move v0, v13

    :cond_11
    move/from16 v6, v30

    sub-int/2addr v0, v13

    add-int v11, v35, v44

    move/from16 v56, v11

    if-gez v11, :cond_12

    const/4 v11, 0x0

    :cond_12
    neg-int v1, v0

    move/from16 v21, v0

    move-object/from16 v32, v12

    move/from16 v31, v20

    const/4 v0, 0x0

    const/16 v30, 0x0

    :goto_f
    iget v12, v10, LRh;->c:I

    if-ge v0, v12, :cond_14

    if-lt v1, v11, :cond_13

    invoke-virtual {v10, v0}, LRh;->b(I)Ljava/lang/Object;

    move/from16 v30, v16

    goto :goto_f

    :cond_13
    add-int/lit8 v31, v31, 0x1

    invoke-virtual {v10, v0}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LyK0;

    iget v12, v12, LyK0;->g:I

    add-int/2addr v1, v12

    add-int/lit8 v0, v0, 0x1

    goto :goto_f

    :cond_14
    move/from16 v0, v30

    move/from16 v12, v31

    :goto_10
    if-ge v12, v4, :cond_16

    if-lt v1, v11, :cond_15

    if-lez v1, :cond_15

    invoke-virtual {v10}, LRh;->isEmpty()Z

    move-result v30

    if-eqz v30, :cond_16

    :cond_15
    move/from16 v57, v0

    goto :goto_12

    :cond_16
    move/from16 v57, v0

    :goto_11
    move/from16 v0, v35

    goto :goto_14

    :goto_12
    invoke-virtual {v5, v12}, LtK0;->h(I)LyK0;

    move-result-object v0

    move/from16 v30, v11

    iget v11, v0, LyK0;->g:I

    move/from16 v31, v11

    iget-object v11, v0, LyK0;->b:[LxK0;

    move/from16 v33, v12

    array-length v12, v11

    if-nez v12, :cond_17

    goto :goto_11

    :cond_17
    add-int v1, v1, v31

    if-gt v1, v13, :cond_18

    invoke-static {v11}, Lli;->G0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LxK0;

    iget v11, v11, LxK0;->a:I

    add-int/lit8 v12, v4, -0x1

    if-eq v11, v12, :cond_18

    add-int/lit8 v12, v33, 0x1

    sub-int v21, v21, v31

    move/from16 v20, v12

    move/from16 v0, v16

    goto :goto_13

    :cond_18
    invoke-virtual {v10, v0}, LRh;->addLast(Ljava/lang/Object;)V

    move/from16 v0, v57

    :goto_13
    add-int/lit8 v12, v33, 0x1

    move/from16 v11, v30

    goto :goto_10

    :goto_14
    if-ge v1, v0, :cond_1b

    sub-int v11, v0, v1

    sub-int v21, v21, v11

    add-int/2addr v1, v11

    move/from16 v12, v21

    :goto_15
    if-ge v12, v8, :cond_19

    if-lez v20, :cond_19

    add-int/lit8 v13, v20, -0x1

    move/from16 v20, v1

    invoke-virtual {v5, v13}, LtK0;->h(I)LyK0;

    move-result-object v1

    move/from16 v31, v8

    const/4 v8, 0x0

    invoke-virtual {v10, v8, v1}, LRh;->add(ILjava/lang/Object;)V

    iget v1, v1, LyK0;->g:I

    add-int/2addr v12, v1

    move/from16 v1, v20

    move/from16 v8, v31

    move/from16 v20, v13

    goto :goto_15

    :cond_19
    move/from16 v20, v1

    move/from16 v31, v8

    add-int/2addr v11, v6

    if-gez v12, :cond_1a

    add-int/2addr v11, v12

    add-int v1, v20, v12

    const/4 v12, 0x0

    goto :goto_16

    :cond_1a
    move/from16 v1, v20

    goto :goto_16

    :cond_1b
    move/from16 v31, v8

    move v11, v6

    move/from16 v12, v21

    :goto_16
    invoke-static/range {v27 .. v27}, Ljava/lang/Math;->round(F)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->signum(I)I

    move-result v8

    invoke-static {v11}, Ljava/lang/Integer;->signum(I)I

    move-result v13

    if-ne v8, v13, :cond_1c

    invoke-static/range {v27 .. v27}, Ljava/lang/Math;->round(F)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    move-result v8

    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    move-result v13

    if-lt v8, v13, :cond_1c

    int-to-float v8, v11

    goto :goto_17

    :cond_1c
    move/from16 v8, v27

    :goto_17
    sub-float v13, v27, v8

    const/16 v20, 0x0

    if-eqz v23, :cond_1d

    if-le v11, v6, :cond_1d

    cmpg-float v21, v13, v20

    if-gtz v21, :cond_1d

    sub-int/2addr v11, v6

    int-to-float v6, v11

    add-float v20, v6, v13

    :cond_1d
    move/from16 v6, v20

    if-ltz v12, :cond_1e

    goto :goto_18

    :cond_1e
    const-string v11, "negative initial offset"

    invoke-static {v11}, Lvw0;->a(Ljava/lang/String;)V

    :goto_18
    neg-int v11, v12

    invoke-virtual {v10}, LRh;->j()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LyK0;

    move/from16 v35, v6

    if-eqz v13, :cond_1f

    iget-object v6, v13, LyK0;->b:[LxK0;

    invoke-static {v6}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LxK0;

    if-eqz v6, :cond_1f

    iget v6, v6, LxK0;->a:I

    goto :goto_19

    :cond_1f
    const/4 v6, 0x0

    :goto_19
    invoke-virtual {v10}, LRh;->m()Ljava/lang/Object;

    move-result-object v20

    move/from16 v58, v8

    move-object/from16 v8, v20

    check-cast v8, LyK0;

    if-eqz v8, :cond_21

    iget-object v8, v8, LyK0;->b:[LxK0;

    move/from16 v20, v11

    array-length v11, v8

    if-nez v11, :cond_20

    move-object/from16 v8, v17

    goto :goto_1a

    :cond_20
    array-length v11, v8

    add-int/lit8 v11, v11, -0x1

    aget-object v8, v8, v11

    :goto_1a
    if-eqz v8, :cond_22

    iget v8, v8, LxK0;->a:I

    goto :goto_1b

    :cond_21
    move/from16 v20, v11

    :cond_22
    const/4 v8, 0x0

    :goto_1b
    move-object v11, v3

    check-cast v11, Ljava/util/Collection;

    move-object/from16 v21, v11

    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->size()I

    move-result v11

    move/from16 v27, v12

    move-object/from16 v30, v17

    const/4 v12, 0x0

    :goto_1c
    if-ge v12, v11, :cond_25

    invoke-interface {v3, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Ljava/lang/Number;

    move/from16 v34, v11

    invoke-virtual/range {v33 .. v33}, Ljava/lang/Number;->intValue()I

    move-result v11

    if-ltz v11, :cond_24

    if-ge v11, v6, :cond_24

    move/from16 v33, v6

    move-object/from16 v6, v18

    move/from16 v18, v12

    iget v12, v6, LCK0;->a:I

    invoke-virtual {v6, v11}, LCK0;->l(I)I

    move-result v12

    move/from16 v38, v11

    const/4 v11, 0x0

    invoke-virtual {v5, v11, v12}, LtK0;->c(II)J

    move-result-wide v41

    const/16 v39, 0x0

    iget v11, v7, LsK0;->e:I

    move-object/from16 v37, v7

    move/from16 v43, v11

    move/from16 v40, v12

    invoke-virtual/range {v37 .. v43}, LsK0;->F0(IIIJI)LxK0;

    move-result-object v7

    move-object/from16 v11, v37

    if-nez v30, :cond_23

    new-instance v30, Ljava/util/ArrayList;

    invoke-direct/range {v30 .. v30}, Ljava/util/ArrayList;-><init>()V

    :cond_23
    move-object/from16 v12, v30

    invoke-interface {v12, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v30, v12

    goto :goto_1d

    :cond_24
    move/from16 v33, v6

    move-object v11, v7

    move-object/from16 v6, v18

    move/from16 v18, v12

    :goto_1d
    add-int/lit8 v12, v18, 0x1

    move-object/from16 v18, v6

    move-object v7, v11

    move/from16 v6, v33

    move/from16 v11, v34

    goto :goto_1c

    :cond_25
    move/from16 v33, v6

    move-object v11, v7

    move-object/from16 v6, v18

    if-nez v30, :cond_26

    move-object/from16 v7, v19

    goto :goto_1e

    :cond_26
    move-object/from16 v7, v30

    :goto_1e
    const/4 v12, -0x1

    if-eqz v23, :cond_32

    if-eqz v9, :cond_32

    iget-object v9, v9, LwK0;->m:Ljava/lang/Object;

    move-object/from16 v18, v9

    check-cast v18, Ljava/util/Collection;

    invoke-interface/range {v18 .. v18}, Ljava/util/Collection;->isEmpty()Z

    move-result v18

    if-nez v18, :cond_32

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v18

    add-int/lit8 v18, v18, -0x1

    move-object/from16 v30, v13

    move/from16 v13, v18

    :goto_1f
    if-ge v12, v13, :cond_29

    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    move/from16 v34, v12

    move-object/from16 v12, v18

    check-cast v12, LxK0;

    iget v12, v12, LxK0;->a:I

    if-le v12, v8, :cond_28

    if-eqz v13, :cond_27

    add-int/lit8 v12, v13, -0x1

    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LxK0;

    iget v12, v12, LxK0;->a:I

    if-gt v12, v8, :cond_28

    :cond_27
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LxK0;

    goto :goto_20

    :cond_28
    add-int/lit8 v13, v13, -0x1

    move/from16 v12, v34

    goto :goto_1f

    :cond_29
    move/from16 v34, v12

    move-object/from16 v12, v17

    :goto_20
    invoke-static {v9}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LxK0;

    invoke-static {v10}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LyK0;

    if-eqz v13, :cond_2a

    iget v13, v13, LyK0;->a:I

    add-int/lit8 v13, v13, 0x1

    goto :goto_21

    :cond_2a
    const/4 v13, 0x0

    :goto_21
    if-eqz v12, :cond_31

    iget v12, v12, LxK0;->a:I

    iget v9, v9, LxK0;->a:I

    move/from16 v59, v8

    add-int/lit8 v8, v4, -0x1

    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    if-gt v12, v8, :cond_30

    move-object/from16 v9, v17

    :goto_22
    move-object/from16 v18, v7

    if-eqz v9, :cond_2d

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v2, 0x0

    :goto_23
    if-ge v2, v7, :cond_2d

    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v37

    move/from16 v38, v2

    move-object/from16 v2, v37

    check-cast v2, LyK0;

    iget-object v2, v2, LyK0;->b:[LxK0;

    move/from16 v37, v7

    array-length v7, v2

    move-object/from16 v39, v2

    const/4 v2, 0x0

    :goto_24
    if-ge v2, v7, :cond_2c

    move/from16 v40, v2

    aget-object v2, v39, v40

    iget v2, v2, LxK0;->a:I

    if-ne v2, v12, :cond_2b

    goto :goto_25

    :cond_2b
    add-int/lit8 v2, v40, 0x1

    goto :goto_24

    :cond_2c
    add-int/lit8 v2, v38, 0x1

    move/from16 v7, v37

    goto :goto_23

    :cond_2d
    if-nez v9, :cond_2e

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    :cond_2e
    invoke-virtual {v5, v13}, LtK0;->h(I)LyK0;

    move-result-object v2

    add-int/lit8 v13, v13, 0x1

    invoke-interface {v9, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_25
    if-eq v12, v8, :cond_2f

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v7, v18

    goto :goto_22

    :cond_2f
    move-object/from16 v38, v9

    goto :goto_27

    :cond_30
    move-object/from16 v18, v7

    goto :goto_26

    :cond_31
    move-object/from16 v18, v7

    move/from16 v59, v8

    goto :goto_26

    :cond_32
    move-object/from16 v18, v7

    move/from16 v59, v8

    move/from16 v34, v12

    move-object/from16 v30, v13

    :goto_26
    move-object/from16 v38, v17

    :goto_27
    if-nez v38, :cond_33

    move-object/from16 v2, v19

    goto :goto_28

    :cond_33
    move-object/from16 v2, v38

    :goto_28
    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_29
    if-ge v8, v7, :cond_39

    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    add-int/lit8 v12, v59, 0x1

    if-gt v12, v9, :cond_38

    if-ge v9, v4, :cond_38

    if-eqz v23, :cond_36

    move-object v12, v2

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_2a
    if-ge v13, v12, :cond_36

    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v60, v2

    move-object/from16 v2, v21

    check-cast v2, LyK0;

    iget-object v2, v2, LyK0;->b:[LxK0;

    move-object/from16 v21, v3

    array-length v3, v2

    move-object/from16 v37, v2

    const/4 v2, 0x0

    :goto_2b
    if-ge v2, v3, :cond_35

    move/from16 v38, v2

    aget-object v2, v37, v38

    iget v2, v2, LxK0;->a:I

    if-ne v2, v9, :cond_34

    goto :goto_2c

    :cond_34
    add-int/lit8 v2, v38, 0x1

    goto :goto_2b

    :cond_35
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v3, v21

    move-object/from16 v2, v60

    goto :goto_2a

    :cond_36
    move-object/from16 v60, v2

    move-object/from16 v21, v3

    iget v2, v6, LCK0;->a:I

    invoke-virtual {v6, v9}, LCK0;->l(I)I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v5, v3, v2}, LtK0;->c(II)J

    move-result-wide v41

    const/16 v39, 0x0

    iget v3, v11, LsK0;->e:I

    move/from16 v40, v2

    move/from16 v43, v3

    move/from16 v38, v9

    move-object/from16 v37, v11

    invoke-virtual/range {v37 .. v43}, LsK0;->F0(IIIJI)LxK0;

    move-result-object v2

    if-nez v17, :cond_37

    new-instance v17, Ljava/util/ArrayList;

    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    :cond_37
    move-object/from16 v3, v17

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v17, v3

    goto :goto_2d

    :cond_38
    move-object/from16 v60, v2

    move-object/from16 v21, v3

    :goto_2c
    move-object/from16 v37, v11

    :goto_2d
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v3, v21

    move-object/from16 v11, v37

    move-object/from16 v2, v60

    goto/16 :goto_29

    :cond_39
    move-object/from16 v60, v2

    move-object/from16 v37, v11

    if-nez v17, :cond_3a

    move-object/from16 v2, v19

    goto :goto_2e

    :cond_3a
    move-object/from16 v2, v17

    :goto_2e
    if-gtz v31, :cond_3c

    if-gez v51, :cond_3b

    goto :goto_2f

    :cond_3b
    move/from16 v12, v27

    move-object/from16 v3, v30

    goto :goto_31

    :cond_3c
    :goto_2f
    invoke-virtual {v10}, LRh;->a()I

    move-result v3

    move/from16 v12, v27

    move-object/from16 v13, v30

    const/4 v6, 0x0

    :goto_30
    if-ge v6, v3, :cond_3d

    invoke-virtual {v10, v6}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LyK0;

    iget v7, v7, LyK0;->g:I

    if-eqz v12, :cond_3d

    if-gt v7, v12, :cond_3d

    invoke-static {v10}, LUv2;->H(Ljava/util/List;)I

    move-result v8

    if-eq v6, v8, :cond_3d

    sub-int/2addr v12, v7

    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v10, v6}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v13, v7

    check-cast v13, LyK0;

    goto :goto_30

    :cond_3d
    move-object v3, v13

    :goto_31
    invoke-static {v14, v15}, LqE;->h(J)I

    move-result v6

    invoke-static {v1, v14, v15}, LtE;->f(IJ)I

    move-result v7

    invoke-interface/range {v60 .. v60}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_3e

    goto :goto_32

    :cond_3e
    move-object/from16 v8, v60

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8, v10}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v10

    :goto_32
    invoke-static {v7, v0}, Ljava/lang/Math;->min(II)I

    move-result v8

    if-ge v1, v8, :cond_3f

    move/from16 v8, v16

    goto :goto_33

    :cond_3f
    const/4 v8, 0x0

    :goto_33
    if-eqz v8, :cond_41

    if-nez v20, :cond_40

    goto :goto_34

    :cond_40
    const-string v9, "non-zero firstLineScrollOffset"

    invoke-static {v9}, Lvw0;->c(Ljava/lang/String;)V

    :cond_41
    :goto_34
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v9

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_35
    if-ge v11, v9, :cond_42

    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move/from16 v27, v1

    move-object/from16 v1, v17

    check-cast v1, LyK0;

    iget-object v1, v1, LyK0;->b:[LxK0;

    array-length v1, v1

    add-int/2addr v13, v1

    add-int/lit8 v11, v11, 0x1

    move/from16 v1, v27

    goto :goto_35

    :cond_42
    move/from16 v27, v1

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v13}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz v8, :cond_4b

    invoke-interface/range {v18 .. v18}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_43

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_43

    goto :goto_36

    :cond_43
    const-string v2, "no items"

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_36
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v2

    new-array v8, v2, [I

    const/4 v9, 0x0

    :goto_37
    if-ge v9, v2, :cond_44

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LyK0;

    iget v11, v11, LyK0;->f:I

    aput v11, v8, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_37

    :cond_44
    new-array v2, v2, [I

    move-object/from16 v11, p1

    move-object/from16 v9, v22

    invoke-interface {v9, v11, v7, v8, v2}, LKh;->f(LcR;I[I[I)V

    invoke-static {v2}, Lli;->x0([I)LBx0;

    move-result-object v8

    iget v9, v8, Lzx0;->a:I

    iget v13, v8, Lzx0;->b:I

    iget v8, v8, Lzx0;->c:I

    if-lez v8, :cond_45

    if-le v9, v13, :cond_46

    :cond_45
    if-gez v8, :cond_4a

    if-gt v13, v9, :cond_4a

    :cond_46
    move-object/from16 v17, v2

    :goto_38
    aget v2, v17, v9

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v60, v3

    move-object/from16 v3, v18

    check-cast v3, LyK0;

    invoke-virtual {v3, v2, v6, v7}, LyK0;->a(III)[LxK0;

    move-result-object v2

    array-length v3, v2

    move-object/from16 v18, v2

    const/4 v2, 0x0

    :goto_39
    if-ge v2, v3, :cond_47

    move/from16 v19, v2

    aget-object v2, v18, v19

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v19, 0x1

    goto :goto_39

    :cond_47
    if-eq v9, v13, :cond_48

    add-int/2addr v9, v8

    move-object/from16 v3, v60

    goto :goto_38

    :cond_48
    :goto_3a
    move/from16 v61, v4

    :cond_49
    move-object/from16 v2, v32

    goto/16 :goto_40

    :cond_4a
    move-object/from16 v60, v3

    goto :goto_3a

    :cond_4b
    move-object/from16 v11, p1

    move-object/from16 v60, v3

    move-object/from16 v3, v18

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    if-ltz v3, :cond_4d

    move/from16 v8, v20

    :goto_3b
    add-int/lit8 v9, v3, -0x1

    move-object/from16 v13, v18

    invoke-interface {v13, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxK0;

    move/from16 v61, v4

    iget v4, v3, LxK0;->l:I

    sub-int/2addr v8, v4

    invoke-virtual {v3, v8, v6, v7}, LxK0;->j(III)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-gez v9, :cond_4c

    goto :goto_3c

    :cond_4c
    move v3, v9

    move-object/from16 v18, v13

    move/from16 v4, v61

    goto :goto_3b

    :cond_4d
    move/from16 v61, v4

    :goto_3c
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v8, v20

    const/4 v4, 0x0

    :goto_3d
    if-ge v4, v3, :cond_4f

    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LyK0;

    invoke-virtual {v9, v8, v6, v7}, LyK0;->a(III)[LxK0;

    move-result-object v13

    move/from16 v17, v3

    array-length v3, v13

    move/from16 v18, v4

    const/4 v4, 0x0

    :goto_3e
    if-ge v4, v3, :cond_4e

    move/from16 v19, v3

    aget-object v3, v13, v4

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    move/from16 v3, v19

    goto :goto_3e

    :cond_4e
    iget v3, v9, LyK0;->g:I

    add-int/2addr v8, v3

    add-int/lit8 v4, v18, 0x1

    move/from16 v3, v17

    goto :goto_3d

    :cond_4f
    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_3f
    if-ge v4, v3, :cond_49

    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LxK0;

    invoke-virtual {v9, v8, v6, v7}, LxK0;->j(III)V

    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v9, v9, LxK0;->l:I

    add-int/2addr v8, v9

    add-int/lit8 v4, v4, 0x1

    goto :goto_3f

    :goto_40
    iget-object v3, v2, LpK0;->c:LH9;

    move-object/from16 v20, v1

    move-object/from16 v21, v3

    move/from16 v18, v6

    move/from16 v19, v7

    move-object/from16 v17, v24

    move/from16 v24, v26

    move-object/from16 v22, v37

    move/from16 v26, v12

    invoke-virtual/range {v17 .. v27}, LBL0;->e(IILjava/util/ArrayList;LH9;LA;ZIZII)V

    move-object/from16 v8, v20

    move-object/from16 v1, v22

    move/from16 v4, v26

    move/from16 v3, v27

    if-nez v23, :cond_51

    invoke-virtual/range {v17 .. v17}, LBL0;->d()J

    if-nez v36, :cond_51

    const-wide/16 v9, 0x0

    long-to-int v12, v9

    invoke-static {v6, v12}, Ljava/lang/Math;->max(II)I

    move-result v6

    invoke-static {v6, v14, v15}, LtE;->g(IJ)I

    move-result v6

    long-to-int v9, v9

    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    invoke-static {v9, v14, v15}, LtE;->f(IJ)I

    move-result v9

    if-eq v9, v7, :cond_50

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v10, 0x0

    :goto_41
    if-ge v10, v7, :cond_50

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LxK0;

    iput v9, v12, LxK0;->m:I

    add-int/lit8 v10, v10, 0x1

    goto :goto_41

    :cond_50
    move v7, v9

    :cond_51
    move/from16 v32, v6

    iget-object v2, v2, LpK0;->b:LoK0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v30, Lux0;->a:Lo31;

    new-instance v2, LS;

    const/16 v6, 0x10

    invoke-direct {v2, v6, v5, v1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, p0

    iget-object v5, v1, LuK0;->g:Lxh1;

    move-object/from16 v34, v2

    move-object/from16 v26, v5

    move-object/from16 v29, v8

    move/from16 v27, v33

    move/from16 v28, v59

    move/from16 v33, v7

    invoke-static/range {v26 .. v34}, Lbv2;->i(Lxh1;IILjava/util/ArrayList;Lo31;IIILkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v41

    move/from16 v6, v27

    move/from16 v8, v28

    add-int/lit8 v2, v61, -0x1

    if-ne v8, v2, :cond_53

    if-le v3, v0, :cond_52

    goto :goto_42

    :cond_52
    const/4 v5, 0x0

    goto :goto_43

    :cond_53
    :goto_42
    move/from16 v5, v16

    :goto_43
    new-instance v38, LvK0;

    const/16 v43, 0x0

    move/from16 v42, v23

    move-object/from16 v40, v29

    move-object/from16 v39, v49

    invoke-direct/range {v38 .. v43}, LvK0;-><init>(LV31;Ljava/util/ArrayList;Ljava/util/List;ZI)V

    move-object/from16 v3, v38

    move-object/from16 v0, v40

    move-object/from16 v2, v41

    add-int v7, v32, v46

    move-wide/from16 v12, p2

    invoke-static {v7, v12, v13}, LtE;->g(IJ)I

    move-result v7

    add-int v9, v33, v45

    invoke-static {v9, v12, v13}, LtE;->f(IJ)I

    move-result v9

    move-object/from16 v10, v54

    move-object/from16 v12, v55

    invoke-interface {v10, v7, v9, v12, v3}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v7

    invoke-static {v6, v8, v0, v2}, Lpe0;->d0(IILjava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    move-result-object v15

    sget-object v19, LFg1;->a:LFg1;

    new-instance v2, LwK0;

    move/from16 v12, v24

    move/from16 v8, v35

    move/from16 v20, v44

    move-object/from16 v14, v48

    move/from16 v21, v51

    move-object/from16 v13, v52

    move/from16 v16, v53

    move/from16 v17, v56

    move/from16 v9, v57

    move/from16 v6, v58

    move-object/from16 v3, v60

    move/from16 v18, v61

    move-object/from16 v44, v10

    move-object/from16 v10, v50

    invoke-direct/range {v2 .. v21}, LwK0;-><init>(LyK0;IZFLoX0;FZLSG;LcR;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIILFg1;II)V

    :goto_44
    invoke-interface/range {v44 .. v44}, LTy0;->z()Z

    move-result v0

    move-object/from16 v4, v47

    const/4 v3, 0x0

    invoke-virtual {v4, v2, v0, v3}, LHK0;->f(LwK0;ZZ)V

    iget-object v0, v4, LHK0;->a:LQO;

    return-object v2

    :goto_45
    invoke-static {v10, v9, v8}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0
.end method
