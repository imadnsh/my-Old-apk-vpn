.class public final LJk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGL0;


# instance fields
.field public final synthetic a:LXk1;

.field public final synthetic b:Ltk1;

.field public final synthetic c:F

.field public final synthetic d:Lwk1;

.field public final synthetic e:Lte0;

.field public final synthetic f:Lte0;

.field public final synthetic g:LCn;

.field public final synthetic h:I

.field public final synthetic i:LMW1;

.field public final synthetic j:LSG;


# direct methods
.method public constructor <init>(LXk1;Ltk1;FLwk1;LcF0;Lte0;LCn;ILMW1;LSG;)V
    .locals 1

    sget-object v0, LFg1;->a:LFg1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJk1;->a:LXk1;

    iput-object p2, p0, LJk1;->b:Ltk1;

    iput p3, p0, LJk1;->c:F

    iput-object p4, p0, LJk1;->d:Lwk1;

    iput-object p5, p0, LJk1;->e:Lte0;

    iput-object p6, p0, LJk1;->f:Lte0;

    iput-object p7, p0, LJk1;->g:LCn;

    iput p8, p0, LJk1;->h:I

    iput-object p9, p0, LJk1;->i:LMW1;

    iput-object p10, p0, LJk1;->j:LSG;

    return-void
.end method


# virtual methods
.method public final a(LHL0;J)LoX0;
    .locals 54

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v13, p2

    iget-object v0, v1, LJk1;->a:LXk1;

    iget-object v3, v0, LXk1;->D:LV31;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    sget-object v15, LFg1;->b:LFg1;

    sget-object v3, LFg1;->a:LFg1;

    invoke-static {v13, v14, v15}, LQF0;->r(JLFg1;)V

    iget-object v3, v2, LHL0;->b:LZ12;

    invoke-interface {v3}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v4

    iget-object v5, v1, LJk1;->b:Ltk1;

    invoke-static {v5, v4}, LH02;->j(Lrk1;LbJ0;)F

    move-result v4

    invoke-interface {v3, v4}, LcR;->G(F)I

    move-result v4

    invoke-interface {v3}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v6

    invoke-static {v5, v6}, LH02;->i(Lrk1;LbJ0;)F

    move-result v6

    invoke-interface {v3, v6}, LcR;->G(F)I

    move-result v6

    iget v7, v5, Ltk1;->b:F

    invoke-interface {v3, v7}, LcR;->G(F)I

    move-result v7

    iget v5, v5, Ltk1;->d:F

    invoke-interface {v3, v5}, LcR;->G(F)I

    move-result v5

    add-int/2addr v5, v7

    add-int/2addr v6, v4

    sub-int v8, v6, v4

    neg-int v9, v6

    neg-int v10, v5

    invoke-static {v9, v10, v13, v14}, LtE;->i(IIJ)J

    move-result-wide v9

    iput-object v2, v0, LXk1;->q:LcR;

    iget v11, v1, LJk1;->c:F

    invoke-interface {v3, v11}, LcR;->G(F)I

    move-result v11

    invoke-static {v13, v14}, LqE;->h(J)I

    move-result v12

    sub-int/2addr v12, v6

    move/from16 v16, v5

    move/from16 v17, v6

    int-to-long v5, v4

    const/16 v18, 0x20

    shl-long v5, v5, v18

    move-wide/from16 v18, v5

    int-to-long v5, v7

    const-wide v20, 0xffffffffL

    and-long v5, v5, v20

    or-long v5, v18, v5

    iget-object v7, v1, LJk1;->d:Lwk1;

    iget v7, v7, Lwk1;->a:F

    move-wide/from16 v18, v5

    iget-object v5, v2, LHL0;->b:LZ12;

    invoke-interface {v5, v7}, LcR;->G(F)I

    move-result v5

    if-gez v5, :cond_0

    const/4 v5, 0x0

    :cond_0
    invoke-static {v9, v10}, LqE;->g(J)I

    move-result v7

    const/4 v6, 0x5

    move-wide/from16 v21, v9

    invoke-static {v5, v7, v6}, LtE;->b(III)J

    move-result-wide v9

    iput-wide v9, v0, LXk1;->A:J

    iget-object v7, v1, LJk1;->e:Lte0;

    invoke-interface {v7}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LIk1;

    add-int v9, v12, v4

    add-int/2addr v9, v8

    iget-object v10, v1, LJk1;->i:LMW1;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v6

    move-object/from16 v24, v15

    if-eqz v6, :cond_1

    invoke-virtual {v6}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v25

    move-object/from16 v15, v25

    goto :goto_0

    :cond_1
    const/4 v15, 0x0

    :goto_0
    invoke-static {v6}, LeM;->c0(LOW1;)LOW1;

    move-result-object v2

    move/from16 v26, v11

    :try_start_0
    iget-object v11, v0, LXk1;->d:LjG0;

    move/from16 v27, v12

    iget-object v12, v11, LjG0;->c:Ljava/lang/Object;

    check-cast v12, LLl1;

    invoke-virtual {v12}, LLl1;->h()I

    move-result v12

    move-object/from16 v28, v3

    iget-object v3, v11, LjG0;->e:Ljava/lang/Object;

    invoke-static {v7, v3, v12}, LH02;->w(LEL0;Ljava/lang/Object;I)I

    move-result v3

    if-eq v12, v3, :cond_2

    iget-object v13, v11, LjG0;->c:Ljava/lang/Object;

    check-cast v13, LLl1;

    invoke-virtual {v13, v3}, LLl1;->i(I)V

    iget-object v13, v11, LjG0;->f:Ljava/lang/Object;

    check-cast v13, LJL0;

    invoke-virtual {v13, v12}, LJL0;->b(I)V

    :cond_2
    iget-object v12, v11, LjG0;->c:Ljava/lang/Object;

    check-cast v12, LLl1;

    invoke-virtual {v12}, LLl1;->h()I

    iget-object v11, v11, LjG0;->d:Ljava/lang/Object;

    check-cast v11, LKl1;

    invoke-virtual {v11}, LKl1;->h()F

    move-result v11

    invoke-virtual {v0}, LXk1;->m()I

    invoke-interface {v10, v9, v5, v4, v8}, LMW1;->h(IIII)I

    move-result v10

    int-to-float v10, v10

    add-int v13, v5, v26

    int-to-float v12, v13

    mul-float/2addr v11, v12

    sub-float/2addr v10, v11

    invoke-static {v10}, Lfk0;->l0(F)I

    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    invoke-static {v6, v2, v15}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v2, v0, LXk1;->B:LPL0;

    iget-object v6, v0, LXk1;->w:LxZ1;

    invoke-static {v7, v2, v6}, LR81;->p(LEL0;LPL0;LxZ1;)Ljava/util/List;

    move-result-object v14

    sget-object v2, Lxx0;->a:Lp31;

    new-instance v12, Lp31;

    invoke-direct {v12}, Lp31;-><init>()V

    iget-object v2, v1, LJk1;->f:Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v15

    iget-object v2, v0, LXk1;->C:LV31;

    if-ltz v4, :cond_3

    goto :goto_1

    :cond_3
    const-string v6, "negative beforeContentPadding"

    invoke-static {v6}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1
    if-ltz v8, :cond_4

    goto :goto_2

    :cond_4
    const-string v6, "negative afterContentPadding"

    invoke-static {v6}, Lvw0;->a(Ljava/lang/String;)V

    :goto_2
    if-gez v13, :cond_5

    const/4 v6, 0x0

    goto :goto_3

    :cond_5
    move v6, v13

    :goto_3
    iget v11, v1, LJk1;->h:I

    if-le v11, v15, :cond_6

    move v11, v15

    :cond_6
    move-object/from16 v29, v2

    invoke-static/range {v21 .. v22}, LqE;->g(J)I

    move-result v2

    move/from16 v30, v3

    const/4 v3, 0x5

    invoke-static {v5, v2, v3}, LtE;->b(III)J

    move-result-wide v2

    move/from16 v23, v13

    sget-object v13, Lt00;->a:Lt00;

    move-object/from16 v31, v0

    move/from16 v32, v9

    iget-object v9, v1, LJk1;->i:LMW1;

    move-wide/from16 v33, v2

    move v3, v5

    move v5, v8

    move v8, v11

    iget-object v11, v1, LJk1;->j:LSG;

    if-gtz v15, :cond_7

    neg-int v6, v4

    add-int v7, v27, v5

    invoke-static/range {v21 .. v22}, LqE;->j(J)I

    move-result v2

    invoke-static/range {v21 .. v22}, LqE;->i(J)I

    move-result v4

    new-instance v10, LEb;

    const/16 v12, 0x1d

    invoke-direct {v10, v12}, LEb;-><init>(I)V

    add-int v2, v2, v17

    move-wide/from16 v14, p2

    invoke-static {v2, v14, v15}, LtE;->g(IJ)I

    move-result v2

    add-int v4, v4, v16

    invoke-static {v4, v14, v15}, LtE;->f(IJ)I

    move-result v4

    move-object/from16 v12, v28

    invoke-interface {v12, v2, v4, v13, v10}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v10

    new-instance v2, LKk1;

    move/from16 v4, v26

    move-wide/from16 v13, v33

    const/16 v20, 0x0

    move-object/from16 v12, p1

    invoke-direct/range {v2 .. v14}, LKk1;-><init>(IIIIIILMW1;LoX0;LSG;LcR;J)V

    move/from16 v0, v20

    goto/16 :goto_38

    :cond_7
    move v2, v5

    move-wide/from16 v35, v21

    move/from16 v5, v26

    const/16 v20, 0x0

    move-object/from16 v21, v11

    move v11, v3

    move/from16 v3, v30

    :goto_4
    if-lez v3, :cond_8

    if-lez v10, :cond_8

    add-int/lit8 v3, v3, -0x1

    sub-int/2addr v10, v6

    goto :goto_4

    :cond_8
    mul-int/lit8 v10, v10, -0x1

    if-lt v3, v15, :cond_9

    add-int/lit8 v3, v15, -0x1

    move/from16 v10, v20

    :cond_9
    const/16 v26, 0x1

    new-instance v0, LRh;

    invoke-direct {v0}, LRh;-><init>()V

    move-object/from16 v22, v13

    neg-int v13, v4

    if-gez v5, :cond_a

    move/from16 v30, v5

    :goto_5
    move/from16 v37, v13

    goto :goto_6

    :cond_a
    move/from16 v30, v20

    goto :goto_5

    :goto_6
    add-int v13, v37, v30

    add-int/2addr v10, v13

    move-object/from16 v38, v9

    move-object/from16 v30, v14

    move v14, v10

    move/from16 v10, v20

    :goto_7
    iget-object v9, v1, LJk1;->g:LCn;

    if-gez v14, :cond_b

    if-lez v3, :cond_b

    add-int/lit8 v3, v3, -0x1

    move/from16 v39, v10

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v40, v4

    move/from16 v45, v8

    move-object/from16 v44, v29

    move/from16 v43, v32

    move-wide/from16 v41, v35

    move-object/from16 v46, v38

    move/from16 v1, v39

    move/from16 v29, v6

    move-object v6, v7

    move-wide/from16 v7, v18

    move/from16 v19, v2

    move/from16 v18, v15

    move/from16 v15, v20

    move-object/from16 v2, p1

    move/from16 v20, v5

    move-wide/from16 v4, v33

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v9

    invoke-virtual {v0, v15, v9}, LRh;->add(ILjava/lang/Object;)V

    iget v2, v9, LqX0;->h:I

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v10

    add-int v14, v14, v29

    move-object/from16 v1, p0

    move/from16 v2, v19

    move/from16 v5, v20

    move/from16 v4, v40

    move/from16 v20, v15

    move/from16 v15, v18

    move-wide/from16 v18, v7

    move/from16 v8, v45

    move-object v7, v6

    move/from16 v6, v29

    move-object/from16 v29, v44

    goto :goto_7

    :cond_b
    move/from16 v40, v4

    move/from16 v45, v8

    move v1, v10

    move-object/from16 v44, v29

    move/from16 v43, v32

    move-wide/from16 v41, v35

    move-object/from16 v46, v38

    move/from16 v29, v6

    move-object v6, v7

    move-wide/from16 v7, v18

    move/from16 v19, v2

    move/from16 v18, v15

    move/from16 v15, v20

    move/from16 v20, v5

    move-wide/from16 v4, v33

    if-ge v14, v13, :cond_c

    move v14, v13

    :cond_c
    sub-int/2addr v14, v13

    add-int v32, v27, v19

    if-gez v32, :cond_d

    move v2, v15

    goto :goto_8

    :cond_d
    move/from16 v2, v32

    :goto_8
    neg-int v10, v14

    move/from16 v39, v1

    move/from16 v35, v3

    move/from16 v33, v15

    move v15, v10

    move/from16 v10, v33

    :goto_9
    iget v1, v0, LRh;->c:I

    if-ge v10, v1, :cond_f

    if-lt v15, v2, :cond_e

    invoke-virtual {v0, v10}, LRh;->b(I)Ljava/lang/Object;

    move/from16 v33, v26

    goto :goto_9

    :cond_e
    add-int/lit8 v35, v35, 0x1

    add-int v15, v15, v29

    add-int/lit8 v10, v10, 0x1

    goto :goto_9

    :cond_f
    move/from16 v1, v18

    move/from16 v18, v33

    move/from16 v10, v35

    move/from16 v33, v3

    move v3, v15

    move/from16 v15, v39

    :goto_a
    if-ge v10, v1, :cond_14

    if-lt v3, v2, :cond_10

    if-lez v3, :cond_10

    invoke-virtual {v0}, LRh;->isEmpty()Z

    move-result v35

    if-eqz v35, :cond_11

    :cond_10
    move/from16 v35, v3

    move v3, v10

    goto :goto_b

    :cond_11
    move v2, v10

    move/from16 v36, v14

    move/from16 v13, v27

    move v14, v3

    goto :goto_e

    :goto_b
    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v36, v14

    move/from16 v14, v35

    move/from16 v35, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v10

    move v2, v3

    add-int/lit8 v3, v1, -0x1

    if-ne v2, v3, :cond_12

    move/from16 v38, v11

    goto :goto_c

    :cond_12
    move/from16 v38, v29

    :goto_c
    add-int v14, v14, v38

    if-gt v14, v13, :cond_13

    if-eq v2, v3, :cond_13

    add-int/lit8 v10, v2, 0x1

    sub-int v3, v36, v29

    move/from16 v33, v10

    move/from16 v18, v26

    goto :goto_d

    :cond_13
    iget v3, v10, LqX0;->h:I

    invoke-static {v15, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {v0, v10}, LRh;->addLast(Ljava/lang/Object;)V

    move v15, v3

    move/from16 v3, v36

    :goto_d
    add-int/lit8 v10, v2, 0x1

    move v2, v14

    move v14, v3

    move v3, v2

    move/from16 v2, v35

    goto :goto_a

    :cond_14
    move v2, v10

    move/from16 v36, v14

    move v14, v3

    move/from16 v13, v27

    :goto_e
    if-ge v14, v13, :cond_17

    sub-int v3, v13, v14

    sub-int v10, v36, v3

    add-int/2addr v14, v3

    move v3, v15

    move v15, v10

    move/from16 v10, v40

    :goto_f
    if-ge v15, v10, :cond_15

    if-lez v33, :cond_15

    add-int/lit8 v33, v33, -0x1

    move/from16 v40, v10

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v38, v2

    move/from16 v27, v14

    move/from16 v35, v15

    move/from16 v14, v40

    move-object/from16 v2, p1

    move v15, v3

    move/from16 v3, v33

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v10

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v10}, LRh;->add(ILjava/lang/Object;)V

    iget v2, v10, LqX0;->h:I

    invoke-static {v15, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int v15, v35, v29

    move v10, v14

    move/from16 v14, v27

    move v3, v2

    move/from16 v2, v38

    goto :goto_f

    :cond_15
    move/from16 v38, v2

    move/from16 v27, v14

    move/from16 v35, v15

    move v15, v3

    move v14, v10

    if-gez v35, :cond_16

    add-int v3, v27, v35

    move/from16 v27, v15

    const/4 v2, 0x0

    move v15, v3

    goto :goto_10

    :cond_16
    move/from16 v2, v27

    move/from16 v27, v15

    move v15, v2

    move/from16 v2, v35

    goto :goto_10

    :cond_17
    move/from16 v38, v2

    move/from16 v35, v14

    move/from16 v14, v40

    move/from16 v27, v15

    move/from16 v15, v35

    move/from16 v2, v36

    :goto_10
    if-ltz v2, :cond_18

    goto :goto_11

    :cond_18
    const-string v3, "invalid currentFirstPageScrollOffset"

    invoke-static {v3}, Lvw0;->a(Ljava/lang/String;)V

    :goto_11
    neg-int v3, v2

    invoke-virtual {v0}, LRh;->first()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LqX0;

    if-gtz v14, :cond_19

    if-gez v20, :cond_1a

    :cond_19
    move/from16 v35, v2

    goto :goto_12

    :cond_1a
    move/from16 v35, v3

    move/from16 v40, v14

    move/from16 v14, v29

    move/from16 v29, v2

    goto :goto_14

    :goto_12
    invoke-virtual {v0}, LRh;->a()I

    move-result v2

    move-object/from16 v36, v10

    move/from16 v10, v35

    move/from16 v35, v3

    const/4 v3, 0x0

    :goto_13
    if-ge v3, v2, :cond_1b

    if-eqz v10, :cond_1b

    move/from16 v40, v14

    move/from16 v14, v29

    if-gt v14, v10, :cond_1c

    move/from16 v29, v2

    invoke-static {v0}, LUv2;->H(Ljava/util/List;)I

    move-result v2

    if-eq v3, v2, :cond_1c

    sub-int/2addr v10, v14

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v0, v3}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v36, v2

    check-cast v36, LqX0;

    move/from16 v2, v29

    move/from16 v29, v14

    move/from16 v14, v40

    goto :goto_13

    :cond_1b
    move/from16 v40, v14

    move/from16 v14, v29

    :cond_1c
    move/from16 v29, v10

    move-object/from16 v10, v36

    :goto_14
    sget-object v2, LFg1;->a:LFg1;

    sub-int v2, v33, v45

    const/4 v3, 0x0

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/lit8 v3, v33, -0x1

    if-gt v2, v3, :cond_1e

    const/16 v33, 0x0

    :goto_15
    if-nez v33, :cond_1d

    new-instance v33, Ljava/util/ArrayList;

    invoke-direct/range {v33 .. v33}, Ljava/util/ArrayList;-><init>()V

    :cond_1d
    move/from16 v36, v14

    move-object/from16 v14, v33

    sget-object v33, LFg1;->a:LFg1;

    move-object/from16 v33, v10

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move-object/from16 v39, v33

    move/from16 v33, v13

    move-object/from16 v13, v39

    move-object/from16 v39, v0

    move/from16 v0, v45

    move/from16 v45, v15

    move v15, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v10

    invoke-interface {v14, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v3, v15, :cond_1f

    add-int/lit8 v3, v3, -0x1

    move-object v10, v13

    move v2, v15

    move/from16 v13, v33

    move/from16 v15, v45

    move/from16 v45, v0

    move-object/from16 v33, v14

    move/from16 v14, v36

    move-object/from16 v0, v39

    goto :goto_15

    :cond_1e
    move-object/from16 v39, v0

    move/from16 v33, v13

    move/from16 v36, v14

    move/from16 v0, v45

    move-object v13, v10

    move/from16 v45, v15

    move v15, v2

    const/4 v14, 0x0

    :cond_1f
    move-object/from16 v47, v30

    check-cast v47, Ljava/util/Collection;

    invoke-interface/range {v47 .. v47}, Ljava/util/Collection;->size()I

    move-result v2

    move-object v3, v14

    const/4 v14, 0x0

    :goto_16
    if-ge v14, v2, :cond_22

    move-object/from16 v10, v30

    invoke-interface {v10, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Ljava/lang/Number;

    move/from16 v48, v2

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-ge v2, v15, :cond_21

    if-nez v3, :cond_20

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :cond_20
    sget-object v30, LFg1;->a:LFg1;

    move-object/from16 v30, v10

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v49, v14

    move-object/from16 v14, v30

    move/from16 v30, v15

    move-object v15, v3

    move v3, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v3

    invoke-interface {v15, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v3, v15

    goto :goto_17

    :cond_21
    move/from16 v49, v14

    move/from16 v30, v15

    move-object v14, v10

    :goto_17
    add-int/lit8 v2, v49, 0x1

    move/from16 v15, v30

    move-object/from16 v30, v14

    move v14, v2

    move/from16 v2, v48

    goto :goto_16

    :cond_22
    move-object/from16 v14, v30

    sget-object v15, Ls00;->a:Ls00;

    if-nez v3, :cond_23

    move-object v2, v15

    goto :goto_18

    :cond_23
    move-object v2, v3

    :goto_18
    move-object/from16 v30, v2

    check-cast v30, Ljava/util/Collection;

    invoke-interface/range {v30 .. v30}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v10, v27

    move-object/from16 v27, v15

    move v15, v10

    const/4 v10, 0x0

    :goto_19
    if-ge v10, v3, :cond_24

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v48

    move-object/from16 v49, v2

    move-object/from16 v2, v48

    check-cast v2, LqX0;

    iget v2, v2, LqX0;->h:I

    invoke-static {v15, v2}, Ljava/lang/Math;->max(II)I

    move-result v15

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v2, v49

    goto :goto_19

    :cond_24
    move-object/from16 v49, v2

    invoke-virtual/range {v39 .. v39}, LRh;->last()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LqX0;

    iget v2, v2, LqX0;->a:I

    sget-object v3, LFg1;->a:LFg1;

    sub-int v3, v1, v2

    add-int/lit8 v3, v3, -0x1

    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    add-int/2addr v3, v2

    add-int/lit8 v2, v2, 0x1

    if-gt v2, v3, :cond_27

    const/4 v10, 0x0

    :goto_1a
    if-nez v10, :cond_25

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_25
    sget-object v48, LFg1;->a:LFg1;

    move-object/from16 v48, v10

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v50, v0

    move-object/from16 v0, v48

    move/from16 v48, v15

    move v15, v3

    move v3, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v10

    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v3, v15, :cond_26

    add-int/lit8 v2, v3, 0x1

    move-object v10, v0

    move v3, v15

    move/from16 v15, v48

    move/from16 v0, v50

    goto :goto_1a

    :cond_26
    move-object v10, v0

    goto :goto_1b

    :cond_27
    move/from16 v50, v0

    move/from16 v48, v15

    move v15, v3

    const/4 v10, 0x0

    :goto_1b
    invoke-interface/range {v47 .. v47}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_1c
    if-ge v2, v0, :cond_2a

    invoke-interface {v14, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    move/from16 v47, v0

    add-int/lit8 v0, v15, 0x1

    if-gt v0, v3, :cond_29

    if-ge v3, v1, :cond_29

    if-nez v10, :cond_28

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_28
    move-object v0, v10

    sget-object v10, LFg1;->a:LFg1;

    invoke-interface/range {v28 .. v28}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move/from16 v51, v2

    move-object/from16 v2, p1

    invoke-static/range {v2 .. v12}, Lgw2;->v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;

    move-result-object v3

    move-object v2, v9

    move-object/from16 v9, v24

    move-wide/from16 v52, v4

    move/from16 v5, v23

    move-wide/from16 v23, v52

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v10, v0

    goto :goto_1d

    :cond_29
    move/from16 v51, v2

    move-object v2, v9

    move-object/from16 v9, v24

    move-wide/from16 v52, v4

    move/from16 v5, v23

    move-wide/from16 v23, v52

    :goto_1d
    add-int/lit8 v0, v51, 0x1

    move-wide/from16 v52, v23

    move/from16 v23, v5

    move-wide/from16 v4, v52

    move-object/from16 v24, v9

    move-object v9, v2

    move v2, v0

    move/from16 v0, v47

    goto :goto_1c

    :cond_2a
    move-object/from16 v9, v24

    move-wide/from16 v52, v4

    move/from16 v5, v23

    move-wide/from16 v23, v52

    if-nez v10, :cond_2b

    move-object/from16 v10, v27

    :cond_2b
    move-object v0, v10

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v2

    move/from16 v15, v48

    const/4 v6, 0x0

    :goto_1e
    if-ge v6, v2, :cond_2c

    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LqX0;

    iget v3, v3, LqX0;->h:I

    invoke-static {v15, v3}, Ljava/lang/Math;->max(II)I

    move-result v15

    add-int/lit8 v6, v6, 0x1

    goto :goto_1e

    :cond_2c
    invoke-virtual/range {v39 .. v39}, LRh;->first()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v13, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2d

    invoke-interface/range {v49 .. v49}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2d

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2d

    move/from16 v8, v26

    goto :goto_1f

    :cond_2d
    const/4 v8, 0x0

    :goto_1f
    sget-object v2, LFg1;->a:LFg1;

    move-wide/from16 v2, v41

    move/from16 v12, v45

    invoke-static {v12, v2, v3}, LtE;->g(IJ)I

    move-result v4

    invoke-static {v15, v2, v3}, LtE;->f(IJ)I

    move-result v14

    move/from16 v15, v33

    invoke-static {v4, v15}, Ljava/lang/Math;->min(II)I

    move-result v2

    if-ge v12, v2, :cond_2e

    move/from16 v6, v26

    goto :goto_20

    :cond_2e
    const/4 v6, 0x0

    :goto_20
    if-eqz v6, :cond_30

    if-nez v35, :cond_2f

    goto :goto_21

    :cond_2f
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "non-zero pagesScrollOffset="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move/from16 v3, v35

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lvw0;->c(Ljava/lang/String;)V

    goto :goto_22

    :cond_30
    :goto_21
    move/from16 v3, v35

    :goto_22
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual/range {v39 .. v39}, LRh;->a()I

    move-result v7

    invoke-interface/range {v49 .. v49}, Ljava/util/List;->size()I

    move-result v33

    add-int v33, v33, v7

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v7

    add-int v7, v7, v33

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz v6, :cond_37

    invoke-interface/range {v49 .. v49}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_31

    goto :goto_23

    :cond_31
    const-string v0, "No extra pages"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_23
    invoke-virtual/range {v39 .. v39}, LRh;->a()I

    move-result v0

    new-array v5, v0, [I

    const/4 v6, 0x0

    :goto_24
    if-ge v6, v0, :cond_32

    aput v11, v5, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_24

    :cond_32
    new-array v7, v0, [I

    move/from16 v3, v20

    move-object/from16 v0, v28

    invoke-interface {v0, v3}, LcR;->X(I)F

    move-result v6

    move-object/from16 v20, v2

    new-instance v2, LJh;

    move/from16 v25, v3

    const/4 v0, 0x0

    const/4 v3, 0x0

    invoke-direct {v2, v6, v3, v0}, LJh;-><init>(FZLEg;)V

    sget-object v3, LFg1;->a:LFg1;

    sget-object v6, LbJ0;->a:LbJ0;

    move-object/from16 v3, p1

    move-object/from16 v0, v20

    move/from16 v20, v25

    invoke-virtual/range {v2 .. v7}, LJh;->e(LcR;I[ILbJ0;[I)V

    invoke-static {v7}, Lli;->x0([I)LBx0;

    move-result-object v2

    iget v3, v2, Lzx0;->a:I

    iget v5, v2, Lzx0;->b:I

    iget v2, v2, Lzx0;->c:I

    if-lez v2, :cond_33

    if-le v3, v5, :cond_34

    :cond_33
    if-gez v2, :cond_36

    if-gt v5, v3, :cond_36

    :cond_34
    :goto_25
    aget v6, v7, v3

    move/from16 v25, v2

    move-object/from16 v2, v39

    invoke-virtual {v2, v3}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v30

    move-object/from16 v35, v7

    move-object/from16 v7, v30

    check-cast v7, LqX0;

    invoke-virtual {v7, v6, v4, v14}, LqX0;->b(III)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v3, v5, :cond_35

    add-int v3, v3, v25

    move-object/from16 v39, v2

    move/from16 v2, v25

    move-object/from16 v7, v35

    goto :goto_25

    :cond_35
    move-object/from16 v39, v2

    :cond_36
    move-object/from16 v6, v28

    goto/16 :goto_29

    :cond_37
    move-object v7, v0

    move-object v0, v2

    move/from16 v35, v3

    move-object/from16 v6, v28

    move-object/from16 v2, v39

    invoke-interface/range {v30 .. v30}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v28, v5

    move/from16 v25, v35

    const/4 v5, 0x0

    :goto_26
    if-ge v5, v3, :cond_38

    move/from16 v30, v3

    move-object/from16 v3, v49

    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v39

    move-object/from16 v3, v39

    check-cast v3, LqX0;

    move/from16 v39, v5

    sub-int v5, v25, v28

    invoke-virtual {v3, v5, v4, v14}, LqX0;->b(III)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v39, 0x1

    move/from16 v25, v5

    move v5, v3

    move/from16 v3, v30

    goto :goto_26

    :cond_38
    invoke-virtual {v2}, LRh;->a()I

    move-result v3

    move-object/from16 v25, v7

    move/from16 v5, v35

    const/4 v7, 0x0

    :goto_27
    if-ge v7, v3, :cond_39

    invoke-virtual {v2, v7}, LRh;->get(I)Ljava/lang/Object;

    move-result-object v30

    move-object/from16 v39, v2

    move-object/from16 v2, v30

    check-cast v2, LqX0;

    invoke-virtual {v2, v5, v4, v14}, LqX0;->b(III)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int v5, v5, v28

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v2, v39

    goto :goto_27

    :cond_39
    move-object/from16 v39, v2

    invoke-interface/range {v25 .. v25}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_28
    if-ge v3, v2, :cond_3a

    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LqX0;

    invoke-virtual {v7, v5, v4, v14}, LqX0;->b(III)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int v5, v5, v28

    add-int/lit8 v3, v3, 0x1

    goto :goto_28

    :cond_3a
    :goto_29
    if-eqz v8, :cond_3b

    move-object v3, v0

    :goto_2a
    move/from16 v30, v4

    goto :goto_2c

    :cond_3b
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v5, 0x0

    :goto_2b
    if-ge v5, v3, :cond_3d

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LqX0;

    move/from16 v25, v3

    iget v3, v8, LqX0;->a:I

    invoke-virtual/range {v39 .. v39}, LRh;->first()Ljava/lang/Object;

    move-result-object v28

    move/from16 v30, v4

    move-object/from16 v4, v28

    check-cast v4, LqX0;

    iget v4, v4, LqX0;->a:I

    if-lt v3, v4, :cond_3c

    iget v3, v8, LqX0;->a:I

    invoke-virtual/range {v39 .. v39}, LRh;->last()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LqX0;

    iget v4, v4, LqX0;->a:I

    if-gt v3, v4, :cond_3c

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3c
    add-int/lit8 v5, v5, 0x1

    move/from16 v3, v25

    move/from16 v4, v30

    goto :goto_2b

    :cond_3d
    move-object v3, v2

    goto :goto_2a

    :goto_2c
    invoke-interface/range {v49 .. v49}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3e

    move-object/from16 v2, v27

    goto :goto_2e

    :cond_3e
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_2d
    if-ge v5, v4, :cond_40

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LqX0;

    iget v8, v8, LqX0;->a:I

    invoke-virtual/range {v39 .. v39}, LRh;->first()Ljava/lang/Object;

    move-result-object v25

    move/from16 v28, v4

    move-object/from16 v4, v25

    check-cast v4, LqX0;

    iget v4, v4, LqX0;->a:I

    if-ge v8, v4, :cond_3f

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3f
    add-int/lit8 v5, v5, 0x1

    move/from16 v4, v28

    goto :goto_2d

    :cond_40
    :goto_2e
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_42

    move-object/from16 v4, v27

    :cond_41
    move-object/from16 v27, v2

    goto :goto_30

    :cond_42
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_2f
    if-ge v7, v5, :cond_41

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, LqX0;

    iget v10, v10, LqX0;->a:I

    invoke-virtual/range {v39 .. v39}, LRh;->last()Ljava/lang/Object;

    move-result-object v25

    move-object/from16 v27, v2

    move-object/from16 v2, v25

    check-cast v2, LqX0;

    iget v2, v2, LqX0;->a:I

    if-le v10, v2, :cond_43

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_43
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v2, v27

    goto :goto_2f

    :goto_30
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_44

    move-object/from16 v35, v3

    move-object/from16 v28, v9

    move-object/from16 v39, v13

    move/from16 v8, v19

    move/from16 v10, v40

    move/from16 v2, v43

    const/16 v33, 0x0

    move-object/from16 v19, v4

    move-object/from16 v4, v46

    goto/16 :goto_32

    :cond_44
    const/4 v2, 0x0

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LqX0;

    iget v7, v7, LqX0;->j:I

    move-object/from16 v25, v5

    move/from16 v8, v19

    move/from16 v10, v40

    move/from16 v2, v43

    move-object/from16 v19, v4

    move-object/from16 v4, v46

    invoke-interface {v4, v2, v11, v10, v8}, LMW1;->h(IIII)I

    move-result v5

    int-to-float v5, v5

    int-to-float v7, v7

    sub-float/2addr v7, v5

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v5

    neg-float v5, v5

    invoke-static {v3}, LUv2;->H(Ljava/util/List;)I

    move-result v7

    move/from16 v28, v5

    move/from16 v5, v26

    if-gt v5, v7, :cond_46

    move/from16 v5, v28

    move-object/from16 v28, v9

    move v9, v5

    const/4 v5, 0x1

    :goto_31
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v33

    move-object/from16 v35, v3

    move-object/from16 v3, v33

    check-cast v3, LqX0;

    iget v3, v3, LqX0;->j:I

    move-object/from16 v39, v13

    invoke-interface {v4, v2, v11, v10, v8}, LMW1;->h(IIII)I

    move-result v13

    int-to-float v13, v13

    int-to-float v3, v3

    sub-float/2addr v3, v13

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    neg-float v3, v3

    invoke-static {v9, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v13

    if-gez v13, :cond_45

    move v9, v3

    move-object/from16 v25, v33

    :cond_45
    if-eq v5, v7, :cond_47

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v3, v35

    move-object/from16 v13, v39

    goto :goto_31

    :cond_46
    move-object/from16 v35, v3

    move-object/from16 v28, v9

    move-object/from16 v39, v13

    :cond_47
    move-object/from16 v33, v25

    :goto_32
    move-object/from16 v3, v33

    check-cast v3, LqX0;

    invoke-interface {v4, v2, v11, v10, v8}, LMW1;->h(IIII)I

    move-result v2

    if-eqz v3, :cond_48

    iget v5, v3, LqX0;->j:I

    goto :goto_33

    :cond_48
    const/4 v5, 0x0

    :goto_33
    if-nez v36, :cond_49

    const/4 v2, 0x0

    :goto_34
    move v13, v2

    goto :goto_35

    :cond_49
    sub-int/2addr v2, v5

    int-to-float v2, v2

    move/from16 v13, v36

    int-to-float v5, v13

    div-float/2addr v2, v5

    const/high16 v5, -0x41000000    # -0.5f

    const/high16 v7, 0x3f000000    # 0.5f

    invoke-static {v2, v5, v7}, Lfk0;->q(FFF)F

    move-result v2

    goto :goto_34

    :goto_35
    new-instance v2, LS;

    const/16 v5, 0x19

    move-object/from16 v7, v44

    invoke-direct {v2, v5, v7, v0}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    add-int v0, v30, v17

    move-wide/from16 v9, p2

    invoke-static {v0, v9, v10}, LtE;->g(IJ)I

    move-result v0

    add-int v14, v14, v16

    invoke-static {v14, v9, v10}, LtE;->f(IJ)I

    move-result v5

    move-object/from16 v7, v22

    invoke-interface {v6, v0, v5, v7, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v17

    move/from16 v2, v38

    if-lt v2, v1, :cond_4b

    if-le v12, v15, :cond_4a

    goto :goto_36

    :cond_4a
    const/4 v15, 0x0

    goto :goto_37

    :cond_4b
    :goto_36
    const/4 v15, 0x1

    :goto_37
    new-instance v2, LKk1;

    move-object/from16 v22, p1

    move-object v12, v3

    move-object/from16 v16, v4

    move v4, v11

    move/from16 v5, v20

    move-object/from16 v7, v28

    move/from16 v14, v29

    move/from16 v9, v32

    move-object/from16 v3, v35

    move-object/from16 v11, v39

    move/from16 v10, v50

    const/4 v0, 0x0

    move-object/from16 v28, v6

    move v6, v8

    move-object/from16 v20, v19

    move-object/from16 v19, v27

    move/from16 v8, v37

    invoke-direct/range {v2 .. v24}, LKk1;-><init>(Ljava/util/List;IIILFg1;IIILqX0;LqX0;FIZLMW1;LoX0;ZLjava/util/List;Ljava/util/List;LSG;LcR;J)V

    move-object/from16 v12, v22

    :goto_38
    invoke-interface/range {v28 .. v28}, LTy0;->z()Z

    move-result v1

    move-object/from16 v3, v31

    invoke-virtual {v3, v2, v1, v0}, LXk1;->h(LKk1;ZZ)V

    iget-object v0, v3, LXk1;->v:LAk1;

    iget-object v1, v2, LKk1;->a:Ljava/util/List;

    const-string v3, "compose:pager:cache_window:keepAroundItems"

    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_1
    invoke-virtual {v0}, LAk1;->a()Z

    move-result v3

    if-eqz v3, :cond_4d

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4d

    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LqX0;

    iget v3, v3, LqX0;->a:I

    invoke-static {v1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LqX0;

    iget v1, v1, LqX0;->a:I

    iget v4, v0, LAk1;->c:I

    :goto_39
    if-ge v4, v3, :cond_4c

    invoke-virtual {v12, v4}, LHL0;->a(I)Ljava/util/List;

    add-int/lit8 v4, v4, 0x1

    goto :goto_39

    :catchall_0
    move-exception v0

    goto :goto_3b

    :cond_4c
    const/16 v26, 0x1

    add-int/lit8 v1, v1, 0x1

    iget v0, v0, LAk1;->d:I

    if-gt v1, v0, :cond_4d

    :goto_3a
    invoke-virtual {v12, v1}, LHL0;->a(I)Ljava/util/List;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eq v1, v0, :cond_4d

    add-int/lit8 v1, v1, 0x1

    goto :goto_3a

    :cond_4d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v2

    :goto_3b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :catchall_1
    move-exception v0

    invoke-static {v6, v2, v15}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0
.end method
