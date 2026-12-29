.class public final LH21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final a:Lza0;


# direct methods
.method public constructor <init>(Lza0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH21;->a:Lza0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LH21;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LH21;

    iget-object v1, p0, LH21;->a:Lza0;

    iget-object p1, p1, LH21;->a:Lza0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LH21;->a:Lza0;

    invoke-virtual {v0}, Lza0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final maxIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 6

    invoke-static {p1}, Lrh0;->w(LTy0;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, LH21;->a:Lza0;

    iget-object v1, v0, Lza0;->f:Lxa0;

    const/4 v2, 0x1

    invoke-static {v2, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const/4 v4, 0x2

    invoke-static {v4, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_1

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSy0;

    :cond_1
    const/4 v4, 0x0

    const/16 v5, 0xd

    invoke-static {p3, v4, v5}, LtE;->b(III)J

    move-result-wide v4

    invoke-virtual {v1, v2, v3, v4, v5}, Lxa0;->a(LSy0;LSy0;J)V

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Ls00;->a:Ls00;

    :cond_2
    iget v1, v0, Lza0;->c:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v1

    iget v2, v0, Lza0;->e:F

    invoke-interface {p1, v2}, LcR;->G(F)I

    move-result p1

    iget-object v0, v0, Lza0;->f:Lxa0;

    invoke-static {p2, p3, v1, p1, v0}, Lza0;->f(Ljava/util/List;IIILxa0;)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 10

    invoke-static {p1}, Lrh0;->w(LTy0;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, LH21;->a:Lza0;

    iget-object v1, v0, Lza0;->f:Lxa0;

    const/4 v2, 0x1

    invoke-static {v2, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const/4 v4, 0x2

    invoke-static {v4, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_1

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSy0;

    :cond_1
    const/4 v4, 0x7

    const/4 v5, 0x0

    invoke-static {v5, p3, v4}, LtE;->b(III)J

    move-result-wide v6

    invoke-virtual {v1, v2, v3, v6, v7}, Lxa0;->a(LSy0;LSy0;J)V

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Ls00;->a:Ls00;

    :cond_2
    iget v0, v0, Lza0;->c:F

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result p1

    move-object v0, p2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    move v1, v5

    move v2, v1

    move v3, v2

    move v4, v3

    :goto_1
    if-ge v1, v0, :cond_5

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSy0;

    invoke-interface {v6, p3}, LSy0;->N(I)I

    move-result v6

    add-int/2addr v6, p1

    add-int/lit8 v7, v1, 0x1

    sub-int v8, v7, v3

    const v9, 0x7fffffff

    if-eq v8, v9, :cond_4

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v8

    if-ne v7, v8, :cond_3

    goto :goto_2

    :cond_3
    add-int/2addr v4, v6

    goto :goto_3

    :cond_4
    :goto_2
    add-int/2addr v4, v6

    sub-int/2addr v4, p1

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    move v3, v1

    move v4, v5

    :goto_3
    move v1, v7

    goto :goto_1

    :cond_5
    return v2
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 54

    move-object/from16 v6, p1

    move-wide/from16 v0, p3

    invoke-static {v6}, Lrh0;->w(LTy0;)Ljava/util/ArrayList;

    move-result-object v2

    move-object/from16 v13, p0

    iget-object v3, v13, LH21;->a:Lza0;

    iget-object v4, v3, Lza0;->f:Lxa0;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    const/16 v7, 0x1d

    sget-object v14, Lt00;->a:Lt00;

    const/4 v15, 0x0

    if-nez v5, :cond_0

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lva0;->a:Lva0;

    sget-object v0, Lva0;->a:Lva0;

    :cond_0
    move-object v2, v14

    goto/16 :goto_1e

    :cond_1
    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_2

    new-instance v0, LEb;

    invoke-direct {v0, v7}, LEb;-><init>(I)V

    invoke-interface {v6, v15, v15, v14, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v7, 0x1

    invoke-static {v7, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    const/16 v16, 0x0

    if-eqz v8, :cond_3

    invoke-static {v8}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LiX0;

    goto :goto_0

    :cond_3
    move-object/from16 v8, v16

    :goto_0
    const/4 v9, 0x2

    invoke-static {v9, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_4

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiX0;

    goto :goto_1

    :cond_4
    move-object/from16 v2, v16

    :goto_1
    invoke-interface {v5}, Ljava/util/List;->size()I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LIJ0;->a:LIJ0;

    invoke-static {v0, v1, v10}, LU51;->o(JLIJ0;)J

    move-result-wide v11

    move/from16 p2, v9

    const/16 v9, 0xa

    invoke-static {v9, v11, v12}, LU51;->p(IJ)J

    move-result-wide v11

    invoke-static {v11, v12}, LU51;->J(J)J

    move-result-wide v11

    if-eqz v8, :cond_5

    new-instance v9, Lwa0;

    invoke-direct {v9, v4, v3, v15}, Lwa0;-><init>(Lxa0;Lza0;I)V

    invoke-static {v8, v3, v11, v12, v9}, Lje0;->F(LiX0;Lza0;JLkotlin/jvm/functions/Function1;)V

    :cond_5
    if-eqz v2, :cond_6

    new-instance v8, Lwa0;

    invoke-direct {v8, v4, v3, v7}, Lwa0;-><init>(Lxa0;Lza0;I)V

    invoke-static {v2, v3, v11, v12, v8}, Lje0;->F(LiX0;Lza0;JLkotlin/jvm/functions/Function1;)V

    :cond_6
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    iget v4, v3, Lza0;->c:F

    iget v5, v3, Lza0;->e:F

    invoke-static {v0, v1, v10}, LU51;->o(JLIJ0;)J

    move-result-wide v19

    iget-object v0, v3, Lza0;->f:Lxa0;

    new-instance v1, LX31;

    const/16 v8, 0x10

    new-array v9, v8, [LoX0;

    invoke-direct {v1, v9}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-static/range {v19 .. v20}, LqE;->h(J)I

    move-result v9

    invoke-static/range {v19 .. v20}, LqE;->j(J)I

    move-result v10

    invoke-static/range {v19 .. v20}, LqE;->g(J)I

    move-result v11

    sget-object v12, Lxx0;->a:Lp31;

    new-instance v12, Lp31;

    invoke-direct {v12}, Lp31;-><init>()V

    move/from16 v28, v7

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6, v4}, LcR;->f0(F)F

    move-result v4

    move/from16 v26, v9

    float-to-double v8, v4

    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v8

    double-to-float v4, v8

    float-to-int v4, v4

    invoke-interface {v6, v5}, LcR;->f0(F)F

    move-result v5

    float-to-double v8, v5

    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v8

    double-to-float v5, v8

    float-to-int v5, v5

    move-object/from16 v29, v14

    move/from16 v8, v26

    invoke-static {v15, v8, v15, v11}, LtE;->a(IIII)J

    move-result-wide v13

    const/16 v9, 0xe

    invoke-static {v9, v13, v14}, LU51;->p(IJ)J

    move-result-wide v17

    move-object v9, v0

    move-object/from16 p4, v1

    invoke-static/range {v17 .. v18}, LU51;->J(J)J

    move-result-wide v0

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-nez v17, :cond_7

    move-object/from16 v15, v16

    goto :goto_3

    :cond_7
    :try_start_0
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, LiX0;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-object/from16 v17, v16

    :goto_2
    move-object/from16 v15, v17

    :goto_3
    const/16 v31, 0x0

    move-wide/from16 v32, v13

    if-eqz v15, :cond_9

    invoke-static {v15}, LY51;->D(LSy0;)LeK1;

    move-result-object v14

    invoke-static {v14}, LY51;->E(LeK1;)F

    move-result v14

    cmpg-float v14, v14, v31

    if-nez v14, :cond_8

    invoke-static {v15}, LY51;->D(LSy0;)LeK1;

    invoke-interface {v15, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v14

    invoke-virtual {v14}, Leo1;->l0()I

    move-result v13

    move-object/from16 v35, v2

    invoke-virtual {v14}, Leo1;->i0()I

    move-result v2

    invoke-static {v13, v2}, Ltx0;->a(II)J

    move-result-wide v17

    :goto_4
    move-object v13, v3

    move/from16 v21, v4

    move-wide/from16 v2, v17

    goto :goto_5

    :cond_8
    move-object/from16 v35, v2

    const v2, 0x7fffffff

    invoke-interface {v15, v2}, LSy0;->L(I)I

    move-result v13

    invoke-interface {v15, v13}, LSy0;->E(I)I

    move-result v2

    invoke-static {v13, v2}, Ltx0;->a(II)J

    move-result-wide v17

    move-object/from16 v14, v16

    goto :goto_4

    :goto_5
    new-instance v4, Ltx0;

    invoke-direct {v4, v2, v3}, Ltx0;-><init>(J)V

    goto :goto_6

    :cond_9
    move-object/from16 v35, v2

    move-object v13, v3

    move/from16 v21, v4

    move-object/from16 v4, v16

    move-object v14, v4

    :goto_6
    const/16 v47, 0x20

    if-eqz v4, :cond_a

    iget-wide v2, v4, Ltx0;->a:J

    shr-long v2, v2, v47

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_7

    :cond_a
    move-object/from16 v2, v16

    :goto_7
    const-wide v48, 0xffffffffL

    move-object/from16 v50, v2

    if-eqz v4, :cond_b

    iget-wide v2, v4, Ltx0;->a:J

    and-long v2, v2, v48

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object/from16 p3, v2

    :goto_8
    const/16 v3, 0x10

    goto :goto_9

    :cond_b
    move-object/from16 p3, v16

    goto :goto_8

    :goto_9
    new-array v2, v3, [I

    new-array v3, v3, [I

    move-object/from16 v51, v13

    new-instance v13, Lq31;

    invoke-direct {v13}, Lq31;-><init>()V

    new-instance v36, LQh;

    move/from16 v22, v5

    move-object/from16 v18, v9

    move-object/from16 v17, v36

    invoke-direct/range {v17 .. v22}, LQh;-><init>(Lxa0;JII)V

    move/from16 v5, v21

    move/from16 v9, v22

    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->hasNext()Z

    move-result v37

    invoke-static {v8, v11}, Ltx0;->a(II)J

    move-result-wide v39

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v38, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    move-object/from16 v41, v4

    invoke-virtual/range {v36 .. v46}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v4

    move-object/from16 v17, v2

    iget-boolean v2, v4, LTp;->c:Z

    if-eqz v2, :cond_d

    if-eqz v41, :cond_c

    move/from16 v23, v28

    goto :goto_a

    :cond_c
    const/16 v23, 0x0

    :goto_a
    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v24, -0x1

    move-object/from16 v22, v4

    move/from16 v26, v8

    move-object/from16 v21, v36

    invoke-virtual/range {v21 .. v27}, LQh;->a(LTp;ZIIII)LC90;

    goto :goto_b

    :cond_d
    move-object/from16 v22, v4

    :goto_b
    move/from16 v21, v5

    move/from16 v25, v8

    move/from16 v23, v9

    move v2, v10

    move v10, v11

    move/from16 v26, v10

    move-object/from16 v27, v13

    move-object v5, v15

    move-object/from16 v4, v22

    const/4 v6, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v39, 0x0

    const/16 v43, 0x0

    move-object v15, v3

    move-object v3, v14

    move-object/from16 v14, v17

    move-object/from16 v17, p3

    move-object/from16 p3, v50

    :goto_c
    iget-boolean v4, v4, LTp;->c:Z

    if-nez v4, :cond_19

    if-eqz v5, :cond_19

    invoke-static/range {p3 .. p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-static/range {v17 .. v17}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 p3, v4

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    move-result v4

    move/from16 v17, v13

    add-int v13, v22, p3

    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    move-result v44

    sub-int v4, v25, p3

    add-int/lit8 v6, v9, 0x1

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v12, v9, v3}, Lp31;->i(ILjava/lang/Object;)V

    invoke-interface {v5}, LSy0;->t()Ljava/lang/Object;

    sub-int v38, v6, v24

    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_e

    move-object/from16 v5, v16

    goto :goto_e

    :cond_e
    :try_start_1
    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiX0;
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_d

    :catch_1
    move-object/from16 v3, v16

    :goto_d
    move-object v5, v3

    :goto_e
    if-eqz v5, :cond_10

    invoke-static {v5}, LY51;->D(LSy0;)LeK1;

    move-result-object v3

    invoke-static {v3}, LY51;->E(LeK1;)F

    move-result v3

    cmpg-float v3, v3, v31

    if-nez v3, :cond_f

    invoke-static {v5}, LY51;->D(LSy0;)LeK1;

    invoke-interface {v5, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v3

    invoke-virtual {v3}, Leo1;->l0()I

    move-result v9

    move-wide/from16 v52, v0

    invoke-virtual {v3}, Leo1;->i0()I

    move-result v0

    invoke-static {v9, v0}, Ltx0;->a(II)J

    move-result-wide v0

    goto :goto_f

    :cond_f
    move-wide/from16 v52, v0

    const v0, 0x7fffffff

    invoke-interface {v5, v0}, LSy0;->L(I)I

    move-result v1

    invoke-interface {v5, v1}, LSy0;->E(I)I

    move-result v0

    invoke-static {v1, v0}, Ltx0;->a(II)J

    move-result-wide v0

    move-object/from16 v3, v16

    :goto_f
    new-instance v9, Ltx0;

    invoke-direct {v9, v0, v1}, Ltx0;-><init>(J)V

    goto :goto_10

    :cond_10
    move-wide/from16 v52, v0

    move-object/from16 v3, v16

    move-object v9, v3

    :goto_10
    if-eqz v9, :cond_11

    iget-wide v0, v9, Ltx0;->a:J

    shr-long v0, v0, v47

    long-to-int v0, v0

    add-int v0, v0, v21

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_11

    :cond_11
    move-object/from16 v0, v16

    :goto_11
    move-object/from16 p3, v0

    if-eqz v9, :cond_12

    iget-wide v0, v9, Ltx0;->a:J

    and-long v0, v0, v48

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_12

    :cond_12
    move-object/from16 v0, v16

    :goto_12
    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->hasNext()Z

    move-result v37

    move/from16 v42, v39

    invoke-static {v4, v10}, Ltx0;->a(II)J

    move-result-wide v39

    if-nez v9, :cond_13

    move-object/from16 v22, v0

    move-object/from16 v25, v3

    move-object/from16 v41, v16

    goto :goto_13

    :cond_13
    invoke-static/range {p3 .. p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    move-object/from16 v22, v0

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v1, v0}, Ltx0;->a(II)J

    move-result-wide v0

    move-object/from16 v25, v3

    new-instance v3, Ltx0;

    invoke-direct {v3, v0, v1}, Ltx0;-><init>(J)V

    move-object/from16 v41, v3

    :goto_13
    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-virtual/range {v36 .. v46}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v0

    iget-boolean v1, v0, LTp;->b:Z

    if-eqz v1, :cond_18

    invoke-static {v2, v13}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    move-result v1

    add-int v40, v43, v44

    move/from16 v39, v42

    move/from16 v42, v38

    if-eqz v9, :cond_14

    move/from16 v38, v28

    :goto_14
    move-object/from16 v37, v0

    move/from16 v41, v4

    goto :goto_15

    :cond_14
    const/16 v38, 0x0

    goto :goto_14

    :goto_15
    invoke-virtual/range {v36 .. v42}, LQh;->a(LTp;ZIIII)LC90;

    move/from16 v42, v39

    add-int/lit8 v13, v17, 0x1

    array-length v0, v15

    const-string v2, "copyOf(...)"

    if-ge v0, v13, :cond_15

    array-length v0, v15

    mul-int/lit8 v0, v0, 0x3

    div-int/lit8 v0, v0, 0x2

    invoke-static {v13, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v15, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v15

    invoke-static {v15, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_15
    aput v44, v15, v17

    add-int/lit8 v13, v17, 0x1

    sub-int v0, v26, v40

    sub-int v10, v0, v23

    add-int/lit8 v0, v11, 0x1

    array-length v3, v14

    if-ge v3, v0, :cond_16

    array-length v3, v14

    mul-int/lit8 v3, v3, 0x3

    div-int/lit8 v3, v3, 0x2

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v14, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v14

    invoke-static {v14, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_16
    aput v6, v14, v11

    add-int/lit8 v11, v11, 0x1

    if-eqz p3, :cond_17

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    sub-int v0, v0, v21

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_16

    :cond_17
    move-object/from16 v0, v16

    :goto_16
    add-int/lit8 v39, v42, 0x1

    add-int v43, v40, v23

    move v2, v1

    move/from16 v24, v6

    move/from16 v41, v8

    const/4 v1, 0x0

    const/16 v44, 0x0

    goto :goto_17

    :cond_18
    move-object/from16 v37, v0

    move/from16 v41, v4

    move-object/from16 v0, p3

    move v1, v13

    move/from16 v13, v17

    move/from16 v39, v42

    :goto_17
    move-object/from16 p3, v0

    move v9, v6

    move-object/from16 v17, v22

    move-object/from16 v3, v25

    move-object/from16 v4, v37

    move/from16 v25, v41

    move/from16 v6, v44

    move/from16 v22, v1

    move-wide/from16 v0, v52

    goto/16 :goto_c

    :cond_19
    move/from16 v17, v13

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v8, v0, [Leo1;

    const/4 v1, 0x0

    :goto_18
    if-ge v1, v0, :cond_1a

    invoke-virtual {v12, v1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v8, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_18

    :cond_1a
    new-array v0, v11, [I

    new-array v13, v11, [I

    move v1, v2

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v18, 0x0

    :goto_19
    if-ge v12, v11, :cond_1e

    aget v10, v14, v12

    if-ltz v12, :cond_1d

    move/from16 v2, v17

    if-ge v12, v2, :cond_1d

    aget v3, v15, v12

    move-object/from16 v4, v27

    invoke-virtual {v4, v12}, Lq31;->b(I)Z

    move-result v5

    if-eqz v5, :cond_1b

    move/from16 v17, v2

    const v5, 0x7fffffff

    goto :goto_1a

    :cond_1b
    invoke-static/range {v32 .. v33}, LqE;->g(J)I

    move-result v3

    const v5, 0x7fffffff

    if-ne v3, v5, :cond_1c

    move/from16 v17, v2

    move v3, v5

    goto :goto_1a

    :cond_1c
    invoke-static/range {v32 .. v33}, LqE;->g(J)I

    move-result v3

    sub-int v3, v3, v18

    move/from16 v17, v2

    :goto_1a
    invoke-static/range {v32 .. v33}, LqE;->i(J)I

    move-result v2

    move-object/from16 v27, v4

    move v4, v3

    invoke-static/range {v32 .. v33}, LqE;->h(J)I

    move-result v3

    move-object/from16 v6, p1

    move/from16 v34, v5

    move-object/from16 v22, v14

    move/from16 v5, v21

    move-object/from16 v14, p4

    move/from16 v21, v17

    move/from16 v17, v11

    move-object v11, v0

    move-object/from16 v0, v51

    invoke-static/range {v0 .. v12}, La61;->t0(LdK1;IIIIILpX0;Ljava/util/List;[Leo1;II[II)LoX0;

    move-result-object v2

    invoke-interface {v2}, LoX0;->getWidth()I

    move-result v3

    invoke-interface {v2}, LoX0;->getHeight()I

    move-result v4

    aput v4, v13, v12

    add-int v18, v18, v4

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v14, v2}, LX31;->b(Ljava/lang/Object;)V

    add-int/lit8 v12, v12, 0x1

    move v9, v10

    move-object v0, v11

    move/from16 v11, v17

    move/from16 v17, v21

    move-object/from16 v14, v22

    move/from16 v21, v5

    goto :goto_19

    :cond_1d
    const-string v0, "Index must be between 0 and size"

    invoke-static {v0}, LFB1;->G0(Ljava/lang/String;)V

    throw v16

    :cond_1e
    move-object/from16 v6, p1

    move-object/from16 v14, p4

    move-object v11, v0

    move-object/from16 v0, v51

    iget v2, v14, LX31;->c:I

    if-nez v2, :cond_1f

    const/4 v15, 0x0

    const/16 v30, 0x0

    goto :goto_1b

    :cond_1f
    move v15, v1

    move/from16 v30, v18

    :goto_1b
    iget-object v0, v0, Lza0;->b:LKh;

    invoke-interface {v0}, LKh;->d()F

    move-result v1

    invoke-interface {v6, v1}, LcR;->G(F)I

    move-result v1

    iget v2, v14, LX31;->c:I

    add-int/lit8 v2, v2, -0x1

    mul-int/2addr v2, v1

    add-int v2, v2, v30

    invoke-static/range {v19 .. v20}, LqE;->i(J)I

    move-result v1

    invoke-static/range {v19 .. v20}, LqE;->g(J)I

    move-result v3

    if-ge v2, v1, :cond_20

    move v2, v1

    :cond_20
    if-le v2, v3, :cond_21

    goto :goto_1c

    :cond_21
    move v3, v2

    :goto_1c
    invoke-interface {v0, v6, v3, v13, v11}, LKh;->f(LcR;I[I[I)V

    invoke-static/range {v19 .. v20}, LqE;->j(J)I

    move-result v0

    invoke-static/range {v19 .. v20}, LqE;->h(J)I

    move-result v1

    if-ge v15, v0, :cond_22

    move v15, v0

    :cond_22
    if-le v15, v1, :cond_23

    goto :goto_1d

    :cond_23
    move v1, v15

    :goto_1d
    new-instance v0, Lk0;

    const/16 v2, 0x11

    invoke-direct {v0, v14, v2}, Lk0;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v2, v29

    invoke-interface {v6, v1, v3, v2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :goto_1e
    new-instance v0, LEb;

    invoke-direct {v0, v7}, LEb;-><init>(I)V

    const/4 v1, 0x0

    invoke-interface {v6, v1, v1, v2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0
.end method

.method public final minIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 6

    invoke-static {p1}, Lrh0;->w(LTy0;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, LH21;->a:Lza0;

    iget-object v1, v0, Lza0;->f:Lxa0;

    const/4 v2, 0x1

    invoke-static {v2, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSy0;

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const/4 v4, 0x2

    invoke-static {v4, p2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_1

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSy0;

    :cond_1
    const/4 v4, 0x0

    const/16 v5, 0xd

    invoke-static {p3, v4, v5}, LtE;->b(III)J

    move-result-wide v4

    invoke-virtual {v1, v2, v3, v4, v5}, Lxa0;->a(LSy0;LSy0;J)V

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Ls00;->a:Ls00;

    :cond_2
    iget v1, v0, Lza0;->c:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v1

    iget v2, v0, Lza0;->e:F

    invoke-interface {p1, v2}, LcR;->G(F)I

    move-result p1

    iget-object v0, v0, Lza0;->f:Lxa0;

    invoke-static {p2, p3, v1, p1, v0}, Lza0;->f(Ljava/util/List;IIILxa0;)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 38

    move-object/from16 v0, p1

    move/from16 v1, p3

    invoke-static {v0}, Lrh0;->w(LTy0;)Ljava/util/ArrayList;

    move-result-object v2

    move-object/from16 v3, p0

    iget-object v4, v3, LH21;->a:Lza0;

    iget-object v5, v4, Lza0;->f:Lxa0;

    const/4 v6, 0x1

    invoke-static {v6, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    if-eqz v7, :cond_0

    invoke-static {v7}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LSy0;

    goto :goto_0

    :cond_0
    const/4 v7, 0x0

    :goto_0
    const/4 v9, 0x2

    invoke-static {v9, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    if-eqz v10, :cond_1

    invoke-static {v10}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LSy0;

    goto :goto_1

    :cond_1
    const/4 v10, 0x0

    :goto_1
    const/4 v11, 0x7

    const/4 v12, 0x0

    invoke-static {v12, v1, v11}, LtE;->b(III)J

    move-result-wide v13

    invoke-virtual {v5, v7, v10, v13, v14}, Lxa0;->a(LSy0;LSy0;J)V

    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_2

    sget-object v2, Ls00;->a:Ls00;

    :cond_2
    iget v5, v4, Lza0;->c:F

    invoke-interface {v0, v5}, LcR;->G(F)I

    move-result v17

    iget v5, v4, Lza0;->e:F

    invoke-interface {v0, v5}, LcR;->G(F)I

    move-result v18

    iget-object v14, v4, Lza0;->f:Lxa0;

    invoke-static {v12, v12}, Ltx0;->a(II)J

    move-result-wide v4

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    return v12

    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    new-array v7, v0, [I

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v10

    new-array v11, v10, [I

    move-object/from16 v19, v2

    check-cast v19, Ljava/util/Collection;

    invoke-interface/range {v19 .. v19}, Ljava/util/Collection;->size()I

    move-result v13

    move v15, v12

    :goto_2
    if-ge v15, v13, :cond_4

    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v8, v16

    check-cast v8, LSy0;

    move/from16 v20, v9

    invoke-interface {v8, v1}, LSy0;->L(I)I

    move-result v9

    aput v9, v7, v15

    invoke-interface {v8, v9}, LSy0;->E(I)I

    move-result v8

    aput v8, v11, v15

    add-int/lit8 v15, v15, 0x1

    move/from16 v9, v20

    goto :goto_2

    :cond_4
    move/from16 v20, v9

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    const v9, 0x7fffffff

    if-ge v9, v8, :cond_5

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lva0;->a:Lva0;

    :cond_5
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    if-lt v9, v8, :cond_6

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lva0;->a:Lva0;

    :cond_6
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    move v13, v12

    move v15, v13

    :goto_3
    if-ge v13, v0, :cond_7

    aget v16, v7, v13

    add-int v15, v15, v16

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v13

    sub-int/2addr v13, v6

    mul-int v13, v13, v17

    add-int/2addr v13, v15

    if-eqz v10, :cond_22

    aget v15, v11, v12

    sub-int/2addr v10, v6

    if-gt v6, v10, :cond_9

    move v9, v6

    move/from16 v21, v12

    :goto_4
    aget v12, v11, v9

    if-ge v15, v12, :cond_8

    move v15, v12

    :cond_8
    if-eq v9, v10, :cond_a

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_9
    move/from16 v21, v12

    :cond_a
    if-eqz v0, :cond_21

    aget v9, v7, v21

    sub-int/2addr v0, v6

    if-gt v6, v0, :cond_c

    move v10, v6

    :goto_5
    aget v12, v7, v10

    if-ge v9, v12, :cond_b

    move v9, v12

    :cond_b
    if-eq v10, v0, :cond_c

    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_c
    move v0, v13

    :goto_6
    if-gt v9, v0, :cond_20

    if-ne v15, v1, :cond_d

    goto/16 :goto_17

    :cond_d
    add-int v10, v9, v0

    div-int/lit8 v10, v10, 0x2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_e

    move-object/from16 v34, v2

    move-wide v2, v4

    move-wide/from16 v36, v2

    move-object/from16 v32, v7

    goto/16 :goto_15

    :cond_e
    move/from16 v12, v21

    const v13, 0x7fffffff

    invoke-static {v12, v10, v12, v13}, LtE;->a(IIII)J

    move-result-wide v15

    new-instance v21, LQh;

    move-object/from16 v13, v21

    invoke-direct/range {v13 .. v18}, LQh;-><init>(Lxa0;JII)V

    invoke-static {v12, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LSy0;

    if-eqz v13, :cond_f

    aget v15, v11, v12

    goto :goto_7

    :cond_f
    move v15, v12

    :goto_7
    if-eqz v13, :cond_10

    aget v16, v7, v12

    move/from16 v12, v16

    :cond_10
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-le v3, v6, :cond_11

    move/from16 v22, v6

    :goto_8
    const v3, 0x7fffffff

    goto :goto_9

    :cond_11
    const/16 v22, 0x0

    goto :goto_8

    :goto_9
    invoke-static {v10, v3}, Ltx0;->a(II)J

    move-result-wide v24

    move-object/from16 v32, v7

    if-nez v13, :cond_12

    const/16 v26, 0x0

    goto :goto_a

    :cond_12
    invoke-static {v12, v15}, Ltx0;->a(II)J

    move-result-wide v6

    new-instance v13, Ltx0;

    invoke-direct {v13, v6, v7}, Ltx0;-><init>(J)V

    move-object/from16 v26, v13

    :goto_a
    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v23, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    invoke-virtual/range {v21 .. v31}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v6

    iget-boolean v6, v6, LTp;->c:Z

    if-eqz v6, :cond_13

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lva0;->a:Lva0;

    move-object/from16 v34, v2

    move-wide v2, v4

    move-wide/from16 v36, v2

    goto/16 :goto_15

    :cond_13
    invoke-interface/range {v19 .. v19}, Ljava/util/Collection;->size()I

    move-result v6

    move/from16 v22, v10

    move/from16 v24, v27

    move/from16 v7, v29

    const/4 v13, 0x0

    const/16 v23, 0x0

    const/16 v33, 0x0

    :goto_b
    if-ge v13, v6, :cond_1b

    sub-int v12, v22, v12

    add-int/lit8 v3, v13, 0x1

    invoke-static {v7, v15}, Ljava/lang/Math;->max(II)I

    move-result v29

    invoke-static {v3, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LSy0;

    if-eqz v7, :cond_14

    aget v15, v11, v3

    goto :goto_c

    :cond_14
    const/4 v15, 0x0

    :goto_c
    if-eqz v7, :cond_15

    aget v22, v32, v3

    add-int v22, v22, v17

    move-object/from16 v34, v2

    move/from16 v2, v22

    goto :goto_d

    :cond_15
    move-object/from16 v34, v2

    const/4 v2, 0x0

    :goto_d
    add-int/lit8 v13, v13, 0x2

    move/from16 v35, v3

    invoke-interface/range {v34 .. v34}, Ljava/util/List;->size()I

    move-result v3

    if-ge v13, v3, :cond_16

    const/16 v22, 0x1

    goto :goto_e

    :cond_16
    const/16 v22, 0x0

    :goto_e
    sub-int v23, v35, v33

    move/from16 v27, v24

    const v3, 0x7fffffff

    invoke-static {v12, v3}, Ltx0;->a(II)J

    move-result-wide v24

    if-nez v7, :cond_17

    move-wide/from16 v36, v4

    const/16 v26, 0x0

    goto :goto_f

    :cond_17
    move-wide/from16 v36, v4

    invoke-static {v2, v15}, Ltx0;->a(II)J

    move-result-wide v3

    new-instance v5, Ltx0;

    invoke-direct {v5, v3, v4}, Ltx0;-><init>(J)V

    move-object/from16 v26, v5

    :goto_f
    const/16 v30, 0x0

    const/16 v31, 0x0

    invoke-virtual/range {v21 .. v31}, LQh;->b(ZIJLtx0;IIIZZ)LTp;

    move-result-object v3

    iget-boolean v4, v3, LTp;->b:Z

    if-eqz v4, :cond_1a

    add-int v29, v29, v18

    add-int v25, v29, v28

    move/from16 v24, v27

    move/from16 v27, v23

    if-eqz v7, :cond_18

    const/16 v23, 0x1

    :goto_10
    move-object/from16 v22, v3

    move/from16 v26, v12

    goto :goto_11

    :cond_18
    const/16 v23, 0x0

    goto :goto_10

    :goto_11
    invoke-virtual/range {v21 .. v27}, LQh;->a(LTp;ZIIII)LC90;

    move-object/from16 v3, v22

    move/from16 v27, v24

    sub-int v2, v2, v17

    add-int/lit8 v24, v27, 0x1

    iget-boolean v3, v3, LTp;->c:Z

    if-eqz v3, :cond_19

    move/from16 v28, v25

    move/from16 v2, v35

    goto :goto_14

    :cond_19
    move/from16 v22, v10

    move/from16 v28, v25

    move/from16 v33, v35

    const/4 v7, 0x0

    :goto_12
    move v12, v2

    goto :goto_13

    :cond_1a
    move/from16 v26, v12

    move/from16 v22, v26

    move/from16 v24, v27

    move/from16 v7, v29

    goto :goto_12

    :goto_13
    move-object/from16 v2, v34

    move/from16 v13, v35

    move/from16 v23, v13

    move-wide/from16 v4, v36

    goto/16 :goto_b

    :cond_1b
    move-object/from16 v34, v2

    move-wide/from16 v36, v4

    move/from16 v2, v23

    :goto_14
    sub-int v3, v28, v18

    invoke-static {v3, v2}, Ltx0;->a(II)J

    move-result-wide v2

    :goto_15
    const/16 v4, 0x20

    shr-long v4, v2, v4

    long-to-int v15, v4

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    if-gt v15, v1, :cond_1f

    if-ge v2, v8, :cond_1c

    goto :goto_16

    :cond_1c
    if-ge v15, v1, :cond_1e

    add-int/lit8 v0, v10, -0x1

    :cond_1d
    move-object/from16 v3, p0

    move v13, v10

    move-object/from16 v7, v32

    move-object/from16 v2, v34

    move-wide/from16 v4, v36

    const/4 v6, 0x1

    const/16 v21, 0x0

    goto/16 :goto_6

    :cond_1e
    return v10

    :cond_1f
    :goto_16
    add-int/lit8 v9, v10, 0x1

    if-le v9, v0, :cond_1d

    return v9

    :cond_20
    :goto_17
    return v13

    :cond_21
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_22
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "MultiContentMeasurePolicyImpl(measurePolicy="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LH21;->a:Lza0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
