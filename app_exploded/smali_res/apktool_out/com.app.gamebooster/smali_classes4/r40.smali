.class public abstract Lr40;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    sget-object v0, Lnj1;->c:Lnj1;

    sget-object v1, Lnj1;->b:Lnj1;

    sget-object v2, Lnj1;->e:Lnj1;

    sget-object v3, Lnj1;->f:Lnj1;

    sget-object v4, Lnj1;->g:Lnj1;

    sget-object v5, Lnj1;->h:Lnj1;

    filled-new-array/range {v0 .. v5}, [Lnj1;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lr40;->a:Ljava/util/List;

    return-void
.end method

.method public static final a(LXB;I)V
    .locals 5

    check-cast p0, LfC;

    const v0, 0x5a6ac156

    invoke-virtual {p0, v0}, LfC;->a0(I)LfC;

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    move v1, v0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    and-int/lit8 v2, p1, 0x1

    invoke-virtual {p0, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Le11;->a:Le11;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    sget v2, Lv30;->e:F

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {v1, v2, v4, v3}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v1

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    sget-object v1, Ln30;->b:LxO0;

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-static {v0, v1, v2, v3}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object v0

    invoke-static {v0, p0, v3}, Lbq;->a(Lh11;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LfC;->R()V

    :goto_1
    invoke-virtual {p0}, LfC;->r()LND1;

    move-result-object p0

    if-eqz p0, :cond_2

    new-instance v0, LIG;

    invoke-direct {v0, p1}, LIG;-><init>(I)V

    iput-object v0, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_2
    return-void
.end method

.method public static final b(Lh11;LXi1;Lkotlin/jvm/functions/Function1;Lte0;Ljava/lang/String;Ljava/lang/String;LXB;I)V
    .locals 81

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    const-string v4, "uiState"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onIntent"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "onRequestHideOverlay"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v11, p6

    check-cast v11, LfC;

    const v4, -0x31553d29

    invoke-virtual {v11, v4}, LfC;->a0(I)LfC;

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int v4, p7, v4

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    const/16 v7, 0x20

    goto :goto_1

    :cond_1
    const/16 v7, 0x10

    :goto_1
    or-int/2addr v4, v7

    invoke-virtual {v11, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x100

    goto :goto_2

    :cond_2
    const/16 v7, 0x80

    :goto_2
    or-int/2addr v4, v7

    move-object/from16 v7, p4

    invoke-virtual {v11, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    const/16 v9, 0x4000

    goto :goto_3

    :cond_3
    const/16 v9, 0x2000

    :goto_3
    or-int/2addr v4, v9

    move-object/from16 v9, p5

    invoke-virtual {v11, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/high16 v10, 0x20000

    goto :goto_4

    :cond_4
    const/high16 v10, 0x10000

    :goto_4
    or-int/2addr v4, v10

    const v10, 0x12493

    and-int/2addr v10, v4

    const v12, 0x12492

    if-eq v10, v12, :cond_5

    const/4 v10, 0x1

    goto :goto_5

    :cond_5
    const/4 v10, 0x0

    :goto_5
    and-int/lit8 v12, v4, 0x1

    invoke-virtual {v11, v12, v10}, LfC;->O(IZ)Z

    move-result v10

    if-eqz v10, :cond_27

    invoke-static {v11}, Lbz0;->V(LXB;)LN30;

    move-result-object v10

    invoke-static {v11}, Luh0;->N(LXB;)LHN1;

    move-result-object v12

    sget-object v15, LTC;->h:LD02;

    invoke-virtual {v11, v15}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LcR;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v9, LWB;->a:LZ81;

    if-ne v6, v9, :cond_6

    invoke-static {v11}, Lvk;->d(LfC;)Lt31;

    move-result-object v6

    :cond_6
    check-cast v6, Ls31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_7

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v6

    invoke-virtual {v11, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v9, :cond_8

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v8}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v8

    invoke-virtual {v11, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v27, v8

    check-cast v27, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v9, :cond_9

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v8}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v8

    invoke-virtual {v11, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v8, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v19, v6

    const-wide/16 v5, 0x0

    if-ne v14, v9, :cond_a

    new-instance v14, Lyx0;

    invoke-direct {v14, v5, v6}, Lyx0;-><init>(J)V

    invoke-static {v14}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v14

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    move-object/from16 v28, v14

    check-cast v28, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_b

    new-instance v14, LGx0;

    invoke-direct {v14, v5, v6}, LGx0;-><init>(J)V

    invoke-static {v14}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v14

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    move-object/from16 v29, v14

    check-cast v29, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_c

    new-instance v14, LGx0;

    invoke-direct {v14, v5, v6}, LGx0;-><init>(J)V

    invoke-static {v14}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v14

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v14, LV31;

    iget-object v5, v2, LXi1;->k:Ljava/util/List;

    check-cast v5, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v21, v5

    move-object v5, v13

    check-cast v5, Lnj1;

    sget-object v7, Lr40;->a:Ljava/util/List;

    invoke-interface {v7, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_d
    move-object/from16 v7, p4

    move-object/from16 v5, v21

    goto :goto_6

    :cond_e
    invoke-static {v6}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    iget-object v7, v2, LXi1;->j:Ljava/util/List;

    check-cast v7, Ljava/lang/Iterable;

    instance-of v13, v7, Ljava/util/Collection;

    move/from16 v21, v13

    if-eqz v21, :cond_f

    move-object/from16 v21, v7

    check-cast v21, Ljava/util/Collection;

    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->isEmpty()Z

    move-result v21

    if-eqz v21, :cond_f

    const/4 v5, 0x0

    :goto_7
    const/16 v23, 0x0

    goto :goto_9

    :cond_f
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    const/16 v21, 0x0

    :cond_10
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_12

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v22

    const/16 v23, 0x0

    move-object/from16 v13, v22

    check-cast v13, Lnj1;

    invoke-interface {v5, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_10

    add-int/lit8 v21, v21, 0x1

    if-ltz v21, :cond_11

    goto :goto_8

    :cond_11
    invoke-static {}, LUv2;->o0()V

    throw v23

    :cond_12
    move/from16 v5, v21

    goto :goto_7

    :goto_9
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v13, 0x4

    invoke-static {v13, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    if-le v5, v7, :cond_13

    move/from16 v30, v7

    goto :goto_a

    :cond_13
    move/from16 v30, v5

    :goto_a
    const/16 v13, 0xf4

    int-to-float v13, v13

    invoke-interface {v15, v13}, LcR;->G(F)I

    const/16 v13, 0x8

    int-to-float v13, v13

    invoke-interface {v15, v13}, LcR;->G(F)I

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v15

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_14

    new-instance v13, Lcb;

    const/4 v1, 0x4

    invoke-direct {v13, v14, v1}, Lcb;-><init>(LV31;I)V

    invoke-virtual {v11, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    check-cast v13, Lkotlin/jvm/functions/Function1;

    invoke-static {v15, v13}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget-object v13, LyV0;->b:LDn;

    const/4 v14, 0x0

    invoke-static {v14, v13}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v13

    iget-wide v14, v11, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v11, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v21, LUB;->S8:LTB;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v21, v9

    sget-object v9, LTB;->b:LQC;

    invoke-virtual {v11}, LfC;->c0()V

    move/from16 v22, v5

    iget-boolean v5, v11, LfC;->S:Z

    if-eqz v5, :cond_15

    invoke-virtual {v11, v9}, LfC;->k(Lte0;)V

    goto :goto_b

    :cond_15
    invoke-virtual {v11}, LfC;->m0()V

    :goto_b
    sget-object v5, LTB;->f:LAb;

    invoke-static {v11, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->e:LAb;

    invoke-static {v11, v15, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    sget-object v15, LTB;->g:LAb;

    invoke-static {v11, v14, v15}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v14, LTB;->h:Li3;

    invoke-static {v11, v14}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {v11, v1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, Le11;->a:Le11;

    move-object/from16 v24, v6

    move/from16 v18, v7

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v7

    move-object/from16 v31, v1

    const/16 v1, 0xe

    invoke-static {v7, v12, v1}, Luh0;->V(Lh11;LHN1;I)Lh11;

    move-result-object v7

    sget-object v12, LLh;->c:LW81;

    sget-object v1, LyV0;->n:LBn;

    move-object/from16 v20, v8

    const/4 v6, 0x0

    invoke-static {v12, v1, v11, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v8

    move-object/from16 v26, v7

    iget-wide v6, v11, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v7

    move-object/from16 v37, v12

    move-object/from16 v12, v26

    invoke-static {v11, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v3, v11, LfC;->S:Z

    if-eqz v3, :cond_16

    invoke-virtual {v11, v9}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_16
    invoke-virtual {v11}, LfC;->m0()V

    :goto_c
    invoke-static {v11, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v7, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v11, v15, v11, v14}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v11, v12, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v3, 0x7f13021b

    invoke-static {v11, v3}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v3

    sget-object v6, LO30;->a:LO30;

    move/from16 v7, v22

    invoke-static {v10, v6}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v22

    move v12, v7

    sget-wide v7, Li30;->g:J

    sget v35, Lv30;->e:F

    const/16 v36, 0x7

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    invoke-static/range {v31 .. v36}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v26

    move-object/from16 v39, v31

    move/from16 v38, v35

    const/high16 v31, 0x3f800000    # 1.0f

    const/16 v25, 0x0

    move-object/from16 v32, v6

    move-object/from16 v6, v26

    const v26, 0xfff8

    move-object/from16 v34, v9

    move-object/from16 v33, v10

    const-wide/16 v9, 0x0

    move-object/from16 v35, v23

    move-object/from16 v23, v11

    const/4 v11, 0x0

    move/from16 v36, v12

    move-object/from16 v40, v13

    const-wide/16 v12, 0x0

    move-object/from16 v41, v14

    const/4 v14, 0x0

    move-object/from16 v42, v15

    const/4 v15, 0x0

    const/16 v43, 0x100

    const/16 v44, 0x1

    const-wide/16 v16, 0x0

    move/from16 v45, v18

    const/16 v18, 0x0

    move-object/from16 v46, v19

    const/16 v19, 0x0

    move-object/from16 v47, v20

    const/16 v20, 0x0

    move-object/from16 v48, v21

    const/16 v21, 0x0

    move-object/from16 v49, v24

    const/16 v24, 0x1b0

    move-object/from16 v31, v0

    move/from16 p6, v4

    move-object v4, v5

    move-object/from16 v55, v32

    move-object/from16 v50, v33

    move-object/from16 v54, v37

    move-object/from16 v2, v40

    move-object/from16 v53, v41

    move-object/from16 v0, v42

    move-object/from16 v51, v46

    move-object/from16 v52, v47

    move-object/from16 v57, v48

    move-object v5, v3

    move-object/from16 v3, v34

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-wide v14, v7

    move-object/from16 v11, v23

    sget v5, Lv30;->d:F

    invoke-static {v5}, LLh;->g(F)LJh;

    move-result-object v5

    const/4 v6, 0x6

    invoke-static {v5, v1, v11, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v7, v11, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v8

    move-object/from16 v9, v39

    invoke-static {v11, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v12, v11, LfC;->S:Z

    if-eqz v12, :cond_17

    invoke-virtual {v11, v3}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_17
    invoke-virtual {v11}, LfC;->m0()V

    :goto_d
    invoke-static {v11, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v8, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v5, v53

    invoke-static {v7, v11, v0, v11, v5}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v7, v31

    invoke-static {v11, v10, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v8, 0x7f13021c

    invoke-static {v11, v8}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v8

    const v10, 0x7f13021d

    invoke-static {v11, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v12, p1

    move v13, v6

    move-object v6, v8

    iget-boolean v8, v12, LXi1;->p:Z

    move/from16 v13, p6

    and-int/lit16 v13, v13, 0x380

    move-object/from16 v41, v5

    const/16 v5, 0x100

    if-ne v13, v5, :cond_18

    const/16 v17, 0x1

    goto :goto_e

    :cond_18
    const/16 v17, 0x0

    :goto_e
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v17, :cond_1a

    move-wide/from16 v17, v14

    move-object/from16 v14, v57

    if-ne v5, v14, :cond_19

    goto :goto_f

    :cond_19
    move-object/from16 v12, p3

    move-object/from16 v31, v9

    move-object/from16 v9, p2

    goto :goto_10

    :cond_1a
    move-wide/from16 v17, v14

    move-object/from16 v14, v57

    :goto_f
    new-instance v5, LS;

    const/16 v15, 0x9

    move-object/from16 v12, p3

    move-object/from16 v31, v9

    move-object/from16 v9, p2

    invoke-direct {v5, v15, v9, v12}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v11, v5}, LfC;->j0(Ljava/lang/Object;)V

    :goto_10
    check-cast v5, Lkotlin/jvm/functions/Function1;

    const/4 v12, 0x0

    move v15, v13

    const/16 v13, 0x11

    move-object/from16 v19, v7

    move-object v7, v10

    move-object v10, v5

    const/4 v5, 0x0

    const/4 v9, 0x0

    move-object/from16 v42, v0

    move-object/from16 v40, v2

    move v2, v15

    move-object/from16 v59, v19

    move-object/from16 v60, v31

    move-object/from16 v58, v41

    move-object/from16 v15, p1

    move-object/from16 v0, p2

    move-object/from16 v31, v4

    const/16 v4, 0x100

    invoke-static/range {v5 .. v13}, Lrh0;->c(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LXB;II)V

    const v5, 0x7f13020e

    invoke-static {v11, v5}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    const v5, 0x7f13020f

    invoke-static {v11, v5}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    iget-boolean v8, v15, LXi1;->n:Z

    if-ne v2, v4, :cond_1b

    const/4 v13, 0x1

    goto :goto_11

    :cond_1b
    const/4 v13, 0x0

    :goto_11
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v13, :cond_1c

    if-ne v2, v14, :cond_1d

    :cond_1c
    new-instance v2, Ln40;

    const/4 v4, 0x0

    invoke-direct {v2, v0, v4}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v11, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1d
    move-object v10, v2

    check-cast v10, Lkotlin/jvm/functions/Function1;

    const/4 v12, 0x0

    const/16 v13, 0x11

    const/4 v5, 0x0

    const/4 v9, 0x0

    invoke-static/range {v5 .. v13}, Lrh0;->c(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LXB;II)V

    const/4 v2, 0x1

    invoke-virtual {v11, v2}, LfC;->p(Z)V

    sget v4, Lv30;->h:F

    move-object/from16 v5, v60

    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v6

    invoke-static {v11, v6}, LGz0;->q(LXB;Lh11;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v7

    sget-object v8, Lr30;->f:LSJ1;

    invoke-static {v7, v8}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v7

    move-object/from16 v9, v54

    const/4 v10, 0x0

    invoke-static {v9, v1, v11, v10}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v12

    move-object/from16 v34, v3

    iget-wide v2, v11, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v11, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v10, v11, LfC;->S:Z

    if-eqz v10, :cond_1e

    move-object/from16 v10, v34

    invoke-virtual {v11, v10}, LfC;->k(Lte0;)V

    :goto_12
    move-object/from16 v13, v31

    goto :goto_13

    :cond_1e
    move-object/from16 v10, v34

    invoke-virtual {v11}, LfC;->m0()V

    goto :goto_12

    :goto_13
    invoke-static {v11, v12, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v12, v40

    invoke-static {v11, v3, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v37, v9

    move-object/from16 v3, v42

    move-object/from16 v9, v58

    invoke-static {v2, v11, v3, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v2, v59

    invoke-static {v11, v7, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v19

    new-instance v7, LqJ1;

    const/4 v6, 0x0

    invoke-direct {v7, v6}, LqJ1;-><init>(I)V

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v14, :cond_1f

    new-instance v6, Lab;

    const/4 v0, 0x5

    move-object/from16 v48, v14

    move-object/from16 v14, v51

    invoke-direct {v6, v14, v0}, Lab;-><init>(LV31;I)V

    invoke-virtual {v11, v6}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_14

    :cond_1f
    move-object/from16 v48, v14

    move-object/from16 v14, v51

    :goto_14
    move-object/from16 v23, v6

    check-cast v23, Lte0;

    const/16 v24, 0xb

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v22, v7

    invoke-static/range {v19 .. v24}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v0

    const/4 v6, 0x0

    move/from16 p6, v4

    move/from16 v7, v38

    const/4 v4, 0x1

    invoke-static {v0, v6, v7, v4}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v0

    sget-object v4, LLh;->f:LHh;

    sget-object v6, LyV0;->l:LCn;

    move-object/from16 v19, v14

    const/16 v14, 0x36

    move-object/from16 v31, v5

    invoke-static {v4, v6, v11, v14}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v5

    iget-wide v14, v11, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v11, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v11}, LfC;->c0()V

    move-object/from16 v32, v4

    iget-boolean v4, v11, LfC;->S:Z

    if-eqz v4, :cond_20

    invoke-virtual {v11, v10}, LfC;->k(Lte0;)V

    goto :goto_15

    :cond_20
    invoke-virtual {v11}, LfC;->m0()V

    :goto_15
    invoke-static {v11, v5, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v15, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v14, v11, v3, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v11, v0, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f130210

    invoke-static {v11, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v0, v50

    move-object/from16 v4, v55

    invoke-static {v0, v4}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v22

    const/high16 v56, 0x3f800000    # 1.0f

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object v14, v6

    const/4 v6, 0x0

    move-object/from16 v41, v9

    move-object/from16 v34, v10

    const-wide/16 v9, 0x0

    move-object/from16 v23, v11

    const/4 v11, 0x0

    move-object/from16 v40, v12

    move-object v15, v13

    const-wide/16 v12, 0x0

    move-object/from16 v21, v14

    const/4 v14, 0x0

    move-object/from16 v24, v15

    const/4 v15, 0x0

    move/from16 v38, v7

    const/16 v33, 0x0

    move-wide/from16 v79, v17

    move-object/from16 v18, v8

    move-wide/from16 v7, v79

    const-wide/16 v16, 0x0

    move-object/from16 v35, v18

    const/16 v18, 0x0

    move-object/from16 v46, v19

    const/16 v19, 0x0

    const/16 v39, 0x36

    const/16 v20, 0x0

    move-object/from16 v42, v21

    const/16 v21, 0x0

    move-object/from16 v43, v24

    const/16 v24, 0x180

    move-object/from16 v50, v31

    move-object/from16 v31, v1

    move-object/from16 v1, v50

    move-object/from16 v50, v0

    move-object/from16 v0, v35

    move/from16 v61, v38

    move-object/from16 v62, v42

    move-object/from16 v63, v48

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-wide/from16 v17, v7

    move-object/from16 v11, v23

    const v15, 0x7f080164

    const/4 v6, 0x0

    invoke-static {v15, v11, v6}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v5

    const v6, 0x7f1300b3

    invoke-static {v11, v6}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    const/16 v7, 0xc

    int-to-float v7, v7

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v8

    invoke-interface/range {v46 .. v46}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const/high16 v35, 0x42b40000    # 90.0f

    if-eqz v9, :cond_21

    move/from16 v9, v35

    goto :goto_16

    :cond_21
    const/4 v9, 0x0

    :goto_16
    invoke-static {v8, v9}, LpY0;->E(Lh11;F)Lh11;

    move-result-object v8

    sget-wide v9, Li30;->d:J

    move-object/from16 v23, v11

    new-instance v11, LPo;

    const/4 v12, 0x5

    invoke-direct {v11, v9, v10, v12}, LPo;-><init>(JI)V

    const/16 v14, 0x38

    move v13, v7

    move-object v7, v8

    const/4 v8, 0x0

    move-wide/from16 v19, v9

    const/4 v9, 0x0

    const/4 v10, 0x0

    move/from16 v16, v13

    const v13, 0x180008

    move/from16 v64, v16

    move-wide/from16 v65, v19

    move-object/from16 v12, v23

    invoke-static/range {v5 .. v14}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    move-object v11, v12

    move/from16 v38, v13

    const/4 v5, 0x1

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    invoke-interface/range {v46 .. v46}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    sget-object v14, LPY;->a:LRH;

    const/16 v13, 0xdc

    const/4 v6, 0x2

    const/4 v10, 0x0

    invoke-static {v13, v10, v14, v6}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v7

    invoke-static {v7, v6}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v7

    const/16 v8, 0x118

    invoke-static {v8, v10, v14, v6}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v9

    const/16 v5, 0xe

    invoke-static {v9, v5}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v9

    invoke-virtual {v7, v9}, Lo10;->a(Lo10;)Lo10;

    move-result-object v16

    const/16 v5, 0xb4

    const/4 v7, 0x6

    const/4 v9, 0x0

    invoke-static {v5, v10, v9, v7}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v8

    invoke-static {v8, v6}, Lj10;->e(Llf2;I)LP30;

    move-result-object v8

    move-object/from16 v20, v14

    const/16 v14, 0xf

    invoke-static {v9, v14}, Lj10;->g(Llf2;I)LP30;

    move-result-object v5

    invoke-virtual {v8, v5}, LP30;->a(LP30;)LP30;

    move-result-object v22

    move-object/from16 v59, v2

    new-instance v2, Lo40;

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move/from16 v71, p6

    move-object/from16 v68, v3

    move-object/from16 v70, v4

    move-object/from16 v10, v27

    move-object/from16 v8, v28

    move-object/from16 v9, v29

    move-object/from16 v72, v32

    move-object/from16 v14, v34

    move-object/from16 v67, v40

    move-object/from16 v15, v43

    move-object/from16 v7, v50

    move-object/from16 v69, v59

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    invoke-direct/range {v2 .. v10}, Lo40;-><init>(Ljava/lang/String;Ljava/lang/String;LXi1;Lkotlin/jvm/functions/Function1;LN30;LV31;LV31;LV31;)V

    move-object v3, v2

    move-object v2, v7

    const v4, -0x5d68d98a

    invoke-static {v4, v3, v11}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v10

    move v3, v13

    const/16 v13, 0x12

    const/4 v6, 0x0

    const/4 v9, 0x0

    move v5, v12

    const v12, 0x186006

    move-object/from16 v7, v16

    move-object/from16 v8, v22

    invoke-static/range {v5 .. v13}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    move/from16 v27, v12

    const/4 v4, 0x1

    invoke-virtual {v11, v4}, LfC;->p(Z)V

    move/from16 v5, v71

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v5

    invoke-static {v11, v5}, LGz0;->q(LXB;Lh11;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v5

    invoke-static {v5, v0}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    move-object/from16 v5, v31

    move-object/from16 v9, v37

    const/4 v6, 0x0

    invoke-static {v9, v5, v11, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v7, v11, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v11, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v9, v11, LfC;->S:Z

    if-eqz v9, :cond_22

    invoke-virtual {v11, v14}, LfC;->k(Lte0;)V

    goto :goto_17

    :cond_22
    invoke-virtual {v11}, LfC;->m0()V

    :goto_17
    invoke-static {v11, v5, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v5, v67

    invoke-static {v11, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v9, v41

    move-object/from16 v8, v68

    invoke-static {v7, v11, v8, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v7, v69

    invoke-static {v11, v0, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v39

    new-instance v0, LqJ1;

    invoke-direct {v0, v6}, LqJ1;-><init>(I)V

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    move-object/from16 v12, v63

    if-ne v10, v12, :cond_23

    new-instance v10, Lab;

    const/4 v12, 0x6

    move-object/from16 v13, v52

    invoke-direct {v10, v13, v12}, Lab;-><init>(LV31;I)V

    invoke-virtual {v11, v10}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_18

    :cond_23
    move-object/from16 v13, v52

    :goto_18
    move-object/from16 v43, v10

    check-cast v43, Lte0;

    const/16 v44, 0xb

    const/16 v40, 0x0

    const/16 v41, 0x0

    move-object/from16 v42, v0

    invoke-static/range {v39 .. v44}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v0

    move/from16 v10, v61

    const/4 v12, 0x0

    invoke-static {v0, v12, v10, v4}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v0

    move-object/from16 v3, v62

    move-object/from16 v10, v72

    const/16 v4, 0x36

    invoke-static {v10, v3, v11, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v10

    move-object/from16 v47, v13

    iget-wide v12, v11, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v11, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v6, v11, LfC;->S:Z

    if-eqz v6, :cond_24

    invoke-virtual {v11, v14}, LfC;->k(Lte0;)V

    goto :goto_19

    :cond_24
    invoke-virtual {v11}, LfC;->m0()V

    :goto_19
    invoke-static {v11, v10, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v11, v8, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v11, v0, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f130211

    invoke-static {v11, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v6, v70

    invoke-static {v2, v6}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v6, 0x0

    move-object/from16 v41, v9

    const-wide/16 v9, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object/from16 v23, v12

    const/16 v19, 0xf

    const-wide/16 v12, 0x0

    move-object/from16 v34, v14

    const/4 v14, 0x0

    move-object/from16 v43, v15

    const/4 v15, 0x0

    move-object/from16 v59, v7

    move-object/from16 v42, v8

    move-wide/from16 v7, v17

    const/16 v33, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    move/from16 v21, v19

    const/16 v19, 0x0

    move-object/from16 v24, v20

    const/16 v20, 0x0

    move/from16 v29, v21

    const/16 v21, 0x0

    move-object/from16 v31, v24

    const/16 v24, 0x180

    move-object/from16 v74, v5

    move-object/from16 v78, v31

    move-object/from16 v76, v41

    move-object/from16 v75, v42

    move-object/from16 v73, v43

    move-object/from16 v77, v59

    move-object v5, v0

    move-object/from16 v0, v34

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v11, v23

    sget v5, Lv30;->c:F

    invoke-static {v5}, LLh;->g(F)LJh;

    move-result-object v5

    invoke-static {v5, v3, v11, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    iget-wide v4, v11, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v11, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v7, v11, LfC;->S:Z

    if-eqz v7, :cond_25

    invoke-virtual {v11, v0}, LfC;->k(Lte0;)V

    :goto_1a
    move-object/from16 v15, v73

    goto :goto_1b

    :cond_25
    invoke-virtual {v11}, LfC;->m0()V

    goto :goto_1a

    :goto_1b
    invoke-static {v11, v3, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v12, v74

    invoke-static {v11, v5, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v8, v75

    move-object/from16 v9, v76

    invoke-static {v4, v11, v8, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v7, v77

    invoke-static {v11, v6, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v45 .. v45}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v3}, [Ljava/lang/Object;

    move-result-object v0

    sget-object v3, LP8;->c:LYC;

    invoke-virtual {v11, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/res/Resources;

    const/4 v4, 0x2

    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const v5, 0x7f130212

    invoke-virtual {v3, v5, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    sget-object v0, LO30;->d:LO30;

    invoke-static {v2, v0}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v22

    sget-wide v7, Li30;->e:J

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v6, 0x0

    const-wide/16 v9, 0x0

    move-object/from16 v23, v11

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x180

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v11, v23

    const v0, 0x7f080164

    const/4 v2, 0x0

    invoke-static {v0, v11, v2}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v5

    const v0, 0x7f1300b2

    invoke-static {v11, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    move/from16 v13, v64

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    invoke-interface/range {v47 .. v47}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_26

    move/from16 v3, v35

    goto :goto_1c

    :cond_26
    move/from16 v3, v33

    :goto_1c
    invoke-static {v0, v3}, LpY0;->E(Lh11;F)Lh11;

    move-result-object v7

    move-object/from16 v23, v11

    new-instance v11, LPo;

    move-wide/from16 v8, v65

    const/4 v0, 0x5

    invoke-direct {v11, v8, v9, v0}, LPo;-><init>(JI)V

    const/16 v14, 0x38

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v12, v23

    move/from16 v13, v38

    invoke-static/range {v5 .. v14}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    move-object v11, v12

    const/4 v5, 0x1

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    invoke-interface/range {v47 .. v47}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v3, v78

    const/16 v6, 0xdc

    invoke-static {v6, v2, v3, v4}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v6

    invoke-static {v6, v4}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v6

    const/16 v7, 0x118

    invoke-static {v7, v2, v3, v4}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    const/16 v7, 0xe

    invoke-static {v3, v7}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v3

    invoke-virtual {v6, v3}, Lo10;->a(Lo10;)Lo10;

    move-result-object v8

    const/16 v3, 0xb4

    const/4 v9, 0x0

    const/4 v13, 0x6

    invoke-static {v3, v2, v9, v13}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v2

    invoke-static {v2, v4}, Lj10;->e(Llf2;I)LP30;

    move-result-object v2

    const/16 v3, 0xf

    invoke-static {v9, v3}, Lj10;->g(Llf2;I)LP30;

    move-result-object v3

    invoke-virtual {v2, v3}, LP30;->a(LP30;)LP30;

    move-result-object v9

    new-instance v2, Lp40;

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    move v14, v5

    move/from16 v3, v36

    move/from16 v4, v45

    move-object/from16 v5, v49

    invoke-direct/range {v2 .. v7}, Lp40;-><init>(IILjava/util/ArrayList;LXi1;Lkotlin/jvm/functions/Function1;)V

    const v3, -0x32e6502b

    invoke-static {v3, v2, v11}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v10

    const/16 v13, 0x12

    const/4 v6, 0x0

    move-object v7, v8

    move-object v8, v9

    const/4 v9, 0x0

    move v5, v0

    move/from16 v12, v27

    invoke-static/range {v5 .. v13}, Lsh0;->d(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    invoke-virtual {v11, v14}, LfC;->p(Z)V

    sget v0, Lv30;->g:F

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v11, v0}, LGz0;->q(LXB;Lh11;)V

    invoke-virtual {v11, v14}, LfC;->p(Z)V

    invoke-virtual {v11, v14}, LfC;->p(Z)V

    goto :goto_1d

    :cond_27
    invoke-virtual {v11}, LfC;->R()V

    :goto_1d
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_28

    new-instance v0, Lq40;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lq40;-><init>(Lh11;LXi1;Lkotlin/jvm/functions/Function1;Lte0;Ljava/lang/String;Ljava/lang/String;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_28
    return-void
.end method

.method public static final c(Lh11;ZLN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 9

    move-object v6, p5

    check-cast v6, LfC;

    const p5, 0x1f268adf

    invoke-virtual {v6, p5}, LfC;->a0(I)LfC;

    invoke-virtual {v6, p1}, LfC;->g(Z)Z

    move-result p5

    if-eqz p5, :cond_0

    const/16 p5, 0x20

    goto :goto_0

    :cond_0
    const/16 p5, 0x10

    :goto_0
    or-int/2addr p5, p6

    invoke-virtual {v6, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x100

    goto :goto_1

    :cond_1
    const/16 v0, 0x80

    :goto_1
    or-int/2addr p5, v0

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v6, v0}, LfC;->d(I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x800

    goto :goto_2

    :cond_2
    const/16 v0, 0x400

    :goto_2
    or-int/2addr p5, v0

    invoke-virtual {v6, p4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/16 v0, 0x4000

    goto :goto_3

    :cond_3
    const/16 v0, 0x2000

    :goto_3
    or-int/2addr p5, v0

    and-int/lit16 v0, p5, 0x2493

    const/16 v1, 0x2492

    const/4 v2, 0x0

    if-eq v0, v1, :cond_4

    const/4 v0, 0x1

    goto :goto_4

    :cond_4
    move v0, v2

    :goto_4
    and-int/lit8 v1, p5, 0x1

    invoke-virtual {v6, v1, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, LPY;->a:LRH;

    const/16 v1, 0xb4

    const/4 v3, 0x2

    invoke-static {v1, v2, v0, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v1, v3}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v1

    const/16 v4, 0xf0

    invoke-static {v4, v2, v0, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    const/16 v4, 0xe

    invoke-static {v0, v4}, Lj10;->c(Llf2;I)Lo10;

    move-result-object v0

    invoke-virtual {v1, v0}, Lo10;->a(Lo10;)Lo10;

    move-result-object v0

    const/16 v1, 0x8c

    const/4 v5, 0x0

    const/4 v7, 0x6

    invoke-static {v1, v2, v5, v7}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v1, v3}, Lj10;->e(Llf2;I)LP30;

    move-result-object v1

    const/16 v2, 0xf

    invoke-static {v5, v2}, Lj10;->g(Llf2;I)LP30;

    move-result-object v2

    invoke-virtual {v1, v2}, LP30;->a(LP30;)LP30;

    move-result-object v3

    new-instance v1, LFL0;

    invoke-direct {v1, p0, p2, p3, p4}, LFL0;-><init>(Lh11;LN30;LJg1;Lkotlin/jvm/functions/Function1;)V

    const v2, -0x99f3af9

    invoke-static {v2, v1, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    shr-int/lit8 p5, p5, 0x3

    and-int/2addr p5, v4

    const v1, 0x30c00

    or-int v7, p5, v1

    const/16 v8, 0x12

    const/4 v1, 0x0

    const/4 v4, 0x0

    move-object v2, v0

    move v0, p1

    invoke-static/range {v0 .. v8}, Lsh0;->c(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    goto :goto_5

    :cond_5
    move v0, p1

    invoke-virtual {v6}, LfC;->R()V

    :goto_5
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v1

    if-eqz v1, :cond_6

    move-object p1, p0

    new-instance p0, Lh40;

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move p2, v0

    invoke-direct/range {p0 .. p6}, Lh40;-><init>(Lh11;ZLN30;LJg1;Lkotlin/jvm/functions/Function1;I)V

    iput-object p0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final d(Lh11;LN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v9, p4

    check-cast v9, LfC;

    const v0, -0x25277851

    invoke-virtual {v9, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p5, v0

    move-object/from16 v5, p1

    invoke-virtual {v9, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    goto :goto_1

    :cond_1
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-virtual {v9, v2}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    invoke-virtual {v9, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x800

    goto :goto_3

    :cond_3
    const/16 v2, 0x400

    :goto_3
    or-int/2addr v0, v2

    and-int/lit16 v2, v0, 0x493

    const/16 v6, 0x492

    const/4 v12, 0x0

    if-eq v2, v6, :cond_4

    const/4 v2, 0x1

    goto :goto_4

    :cond_4
    move v2, v12

    :goto_4
    and-int/lit8 v6, v0, 0x1

    invoke-virtual {v9, v6, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_15

    sget-object v2, Lr30;->e:LSJ1;

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v14, LWB;->a:LZ81;

    if-ne v6, v14, :cond_5

    invoke-static {v9}, Lvk;->d(LfC;)Lt31;

    move-result-object v6

    :cond_5
    move-object/from16 v16, v6

    check-cast v16, Ls31;

    const/16 v6, 0xf4

    int-to-float v6, v6

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v15

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v14, :cond_6

    new-instance v6, Ly2;

    const/16 v7, 0x17

    invoke-direct {v6, v7}, Ly2;-><init>(I)V

    invoke-virtual {v9, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    move-object/from16 v20, v6

    check-cast v20, Lte0;

    const/16 v21, 0x1c

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v15 .. v21}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v6

    sget-object v7, LyV0;->b:LDn;

    invoke-static {v12, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v7

    iget-wide v11, v9, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v9, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v9}, LfC;->c0()V

    iget-boolean v12, v9, LfC;->S:Z

    if-eqz v12, :cond_7

    invoke-virtual {v9, v11}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v9}, LfC;->m0()V

    :goto_5
    sget-object v12, LTB;->f:LAb;

    invoke-static {v9, v7, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v9, v10, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v10, LTB;->g:LAb;

    invoke-static {v9, v8, v10}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v9, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v15, LTB;->d:LAb;

    invoke-static {v9, v6, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v18, v14

    sget-wide v13, Li30;->b:J

    const v6, 0x3f3d70a4    # 0.74f

    invoke-static {v6, v13, v14}, Lzz;->b(FJ)J

    move-result-wide v13

    sget-object v6, LeM;->d:Lcl0;

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, v13, v14, v6}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v1

    const/4 v6, 0x1

    int-to-float v13, v6

    sget-object v14, Ln30;->a:LxO0;

    invoke-static {v1, v13, v14, v2}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v1

    const/4 v2, 0x0

    sget v13, Lv30;->d:F

    invoke-static {v1, v2, v13, v6}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v1

    sget-object v2, LLh;->c:LW81;

    sget-object v6, LyV0;->n:LBn;

    const/4 v13, 0x0

    invoke-static {v2, v6, v9, v13}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v2

    iget-wide v13, v9, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v9, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v9}, LfC;->c0()V

    iget-boolean v14, v9, LfC;->S:Z

    if-eqz v14, :cond_8

    invoke-virtual {v9, v11}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_8
    invoke-virtual {v9}, LfC;->m0()V

    :goto_6
    invoke-static {v9, v2, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9, v13, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v9, v10, v9, v8}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v9, v1, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, 0x7f130217

    invoke-static {v9, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    sget-object v1, LJg1;->c:LJg1;

    if-ne v3, v1, :cond_9

    const/4 v7, 0x1

    goto :goto_7

    :cond_9
    const/4 v7, 0x0

    :goto_7
    and-int/lit16 v1, v0, 0x1c00

    const/16 v2, 0x800

    if-ne v1, v2, :cond_a

    const/4 v15, 0x1

    goto :goto_8

    :cond_a
    const/4 v15, 0x0

    :goto_8
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v11, v18

    if-nez v15, :cond_b

    if-ne v2, v11, :cond_c

    :cond_b
    new-instance v2, Ll40;

    const/4 v8, 0x0

    invoke-direct {v2, v4, v8}, Ll40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v9, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    move-object v8, v2

    check-cast v8, Lte0;

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v10, v0, 0xe

    invoke-static/range {v5 .. v10}, Lr40;->e(LN30;Ljava/lang/String;ZLte0;LXB;I)V

    const/4 v15, 0x0

    invoke-static {v9, v15}, Lr40;->a(LXB;I)V

    const v0, 0x7f13021e

    invoke-static {v9, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    sget-object v0, LJg1;->b:LJg1;

    if-ne v3, v0, :cond_d

    const/4 v7, 0x1

    :goto_9
    const/16 v2, 0x800

    goto :goto_a

    :cond_d
    const/4 v7, 0x0

    goto :goto_9

    :goto_a
    if-ne v1, v2, :cond_e

    const/16 v16, 0x1

    goto :goto_b

    :cond_e
    const/16 v16, 0x0

    :goto_b
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v16, :cond_f

    if-ne v0, v11, :cond_10

    :cond_f
    new-instance v0, Ll40;

    const/4 v2, 0x1

    invoke-direct {v0, v4, v2}, Ll40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v9, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    move-object v8, v0

    check-cast v8, Lte0;

    move-object/from16 v5, p1

    invoke-static/range {v5 .. v10}, Lr40;->e(LN30;Ljava/lang/String;ZLte0;LXB;I)V

    const/4 v15, 0x0

    invoke-static {v9, v15}, Lr40;->a(LXB;I)V

    const v0, 0x7f13021f

    invoke-static {v9, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    sget-object v0, LJg1;->a:LJg1;

    if-ne v3, v0, :cond_11

    const/4 v7, 0x1

    :goto_c
    const/16 v2, 0x800

    goto :goto_d

    :cond_11
    move v7, v15

    goto :goto_c

    :goto_d
    if-ne v1, v2, :cond_12

    const/4 v12, 0x1

    goto :goto_e

    :cond_12
    move v12, v15

    :goto_e
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v12, :cond_13

    if-ne v0, v11, :cond_14

    :cond_13
    new-instance v0, Ll40;

    const/4 v1, 0x2

    invoke-direct {v0, v4, v1}, Ll40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v9, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    move-object v8, v0

    check-cast v8, Lte0;

    move-object/from16 v5, p1

    invoke-static/range {v5 .. v10}, Lr40;->e(LN30;Ljava/lang/String;ZLte0;LXB;I)V

    const/4 v6, 0x1

    invoke-virtual {v9, v6}, LfC;->p(Z)V

    invoke-virtual {v9, v6}, LfC;->p(Z)V

    goto :goto_f

    :cond_15
    invoke-virtual {v9}, LfC;->R()V

    :goto_f
    invoke-virtual {v9}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_16

    new-instance v0, Lcn;

    const/4 v6, 0x1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, Lcn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_16
    return-void
.end method

.method public static final e(LN30;Ljava/lang/String;ZLte0;LXB;I)V
    .locals 28

    move-object/from16 v1, p0

    move/from16 v3, p2

    move/from16 v5, p5

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v2, 0x671c753e

    invoke-virtual {v0, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v5, 0x6

    const/4 v4, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v5

    goto :goto_1

    :cond_1
    move v2, v5

    :goto_1
    and-int/lit8 v6, v5, 0x30

    const/16 v7, 0x10

    if-nez v6, :cond_3

    move-object/from16 v6, p1

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    move v8, v7

    :goto_2
    or-int/2addr v2, v8

    goto :goto_3

    :cond_3
    move-object/from16 v6, p1

    :goto_3
    and-int/lit16 v8, v5, 0x180

    if-nez v8, :cond_5

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_4

    :cond_4
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v2, v8

    :cond_5
    and-int/lit16 v8, v5, 0xc00

    move-object/from16 v13, p3

    if-nez v8, :cond_7

    invoke-virtual {v0, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/16 v8, 0x800

    goto :goto_5

    :cond_6
    const/16 v8, 0x400

    :goto_5
    or-int/2addr v2, v8

    :cond_7
    and-int/lit16 v8, v2, 0x493

    const/16 v9, 0x492

    const/4 v15, 0x1

    if-eq v8, v9, :cond_8

    move v8, v15

    goto :goto_6

    :cond_8
    const/4 v8, 0x0

    :goto_6
    and-int/lit8 v9, v2, 0x1

    invoke-virtual {v0, v9, v8}, LfC;->O(IZ)Z

    move-result v8

    if-eqz v8, :cond_a

    sget-object v8, Le11;->a:Le11;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    const/4 v12, 0x0

    const/16 v14, 0xf

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v9 .. v14}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v8

    int-to-float v7, v7

    int-to-float v4, v4

    invoke-static {v8, v7, v4}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v4

    sget-object v7, LLh;->f:LHh;

    sget-object v8, LyV0;->l:LCn;

    const/16 v9, 0x36

    invoke-static {v7, v8, v0, v9}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v7

    iget-wide v8, v0, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v0, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v11, v0, LfC;->S:Z

    if-eqz v11, :cond_9

    invoke-virtual {v0, v10}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_9
    invoke-virtual {v0}, LfC;->m0()V

    :goto_7
    sget-object v10, LTB;->f:LAb;

    invoke-static {v0, v7, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v0, v9, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    sget-object v8, LTB;->g:LAb;

    invoke-static {v0, v7, v8}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->h:Li3;

    invoke-static {v0, v7}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v7, LTB;->d:LAb;

    invoke-static {v0, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LO30;->e:LO30;

    invoke-static {v1, v4}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v23

    sget-wide v8, Li30;->g:J

    shr-int/lit8 v4, v2, 0x3

    and-int/lit8 v4, v4, 0xe

    or-int/lit16 v4, v4, 0x180

    const/16 v26, 0x0

    const v27, 0xfffa

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    move/from16 v16, v15

    const/4 v15, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v19, v17

    const-wide/16 v17, 0x0

    move/from16 v20, v19

    const/16 v19, 0x0

    move/from16 v21, v20

    const/16 v20, 0x0

    move/from16 v22, v21

    const/16 v21, 0x0

    move/from16 v24, v22

    const/16 v22, 0x0

    move/from16 v25, v24

    move-object/from16 v24, v0

    move/from16 v0, v25

    move/from16 v25, v4

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v4, v24

    shr-int/lit8 v2, v2, 0x6

    and-int/lit8 v2, v2, 0xe

    invoke-static {v3, v4, v2}, Lth0;->b(ZLXB;I)V

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    goto :goto_8

    :cond_a
    move-object v4, v0

    invoke-virtual {v4}, LfC;->R()V

    :goto_8
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v0, Lm40;

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    invoke-direct/range {v0 .. v5}, Lm40;-><init>(LN30;Ljava/lang/String;ZLte0;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final f(Ljava/lang/String;Ljava/lang/String;IILJg1;LXB;I)V
    .locals 39

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v12, p5

    check-cast v12, LfC;

    const v0, -0x39abc9c3

    invoke-virtual {v12, v0}, LfC;->a0(I)LfC;

    move-object/from16 v1, p0

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    or-int v0, p6, v0

    move-object/from16 v15, p1

    invoke-virtual {v12, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    invoke-virtual {v12, v3}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    invoke-virtual {v12, v4}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x800

    goto :goto_3

    :cond_3
    const/16 v5, 0x400

    :goto_3
    or-int/2addr v0, v5

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v12, v5}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x4000

    goto :goto_4

    :cond_4
    const/16 v5, 0x2000

    :goto_4
    or-int/2addr v0, v5

    and-int/lit16 v5, v0, 0x2493

    const/16 v6, 0x2492

    const/4 v7, 0x1

    if-eq v5, v6, :cond_5

    move v5, v7

    goto :goto_5

    :cond_5
    const/4 v5, 0x0

    :goto_5
    and-int/lit8 v6, v0, 0x1

    invoke-virtual {v12, v6, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_10

    invoke-static {v12}, Lbz0;->V(LXB;)LN30;

    move-result-object v5

    sget-object v6, LP8;->b:LD02;

    invoke-virtual {v12, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v16, v6

    check-cast v16, Landroid/content/Context;

    sget-object v6, LP8;->a:LYC;

    invoke-virtual {v12, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/res/Configuration;

    iget v6, v6, Landroid/content/res/Configuration;->orientation:I

    if-ne v6, v7, :cond_6

    move v6, v7

    goto :goto_6

    :cond_6
    const/4 v6, 0x0

    :goto_6
    sget-object v9, Lr30;->e:LSJ1;

    int-to-float v10, v3

    const/high16 v11, 0x42c80000    # 100.0f

    div-float/2addr v10, v11

    const/4 v11, 0x0

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v10, v11, v13}, Lfk0;->q(FFF)F

    move-result v10

    add-int/lit8 v14, v4, -0x50

    int-to-float v14, v14

    const/16 v8, 0x78

    int-to-float v8, v8

    div-float/2addr v14, v8

    invoke-static {v14, v11, v13}, Lfk0;->q(FFF)F

    move-result v8

    const v14, 0x3ea3d70a    # 0.32f

    mul-float/2addr v8, v14

    const v14, 0x3f2e147b    # 0.68f

    add-float/2addr v8, v14

    invoke-static {v8, v14, v13}, Lfk0;->q(FFF)F

    move-result v8

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    move-result v14

    if-eqz v14, :cond_9

    if-eq v14, v7, :cond_8

    if-ne v14, v2, :cond_7

    move/from16 v17, v6

    goto :goto_7

    :cond_7
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_8
    const/16 v17, 0x0

    goto :goto_7

    :cond_9
    move/from16 v17, v7

    :goto_7
    const/high16 v6, 0x429c0000    # 78.0f

    mul-float/2addr v6, v8

    const/high16 v14, 0x41f00000    # 30.0f

    mul-float/2addr v14, v8

    const/high16 v18, 0x41a00000    # 20.0f

    mul-float v18, v18, v8

    const/high16 v19, 0x41000000    # 8.0f

    mul-float v19, v19, v8

    const/high16 v20, 0x40000000    # 2.0f

    mul-float v20, v20, v8

    const/4 v7, 0x0

    int-to-float v2, v7

    sget-object v7, LO30;->c:LO30;

    invoke-static {v5, v7}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v22

    const v5, 0x3f8ccccd    # 1.1f

    cmpl-float v7, v8, v5

    if-lez v7, :cond_a

    move v8, v5

    :cond_a
    const/high16 v5, 0x41400000    # 12.0f

    mul-float/2addr v8, v5

    move-object v5, v12

    const-wide v11, 0x100000000L

    invoke-static {v8, v11, v12}, LyB2;->Q(FJ)J

    move-result-wide v25

    const/16 v35, 0x0

    const v36, 0xfffffd

    const-wide/16 v23, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    const/16 v34, 0x0

    invoke-static/range {v22 .. v36}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v22

    sget-object v8, Le11;->a:Le11;

    invoke-static {v8, v13}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v11

    const/16 v12, 0x6c

    int-to-float v12, v12

    invoke-static {v11, v12}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v11

    invoke-static {v11, v9}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v9

    sget-object v11, LyV0;->b:LDn;

    const/4 v12, 0x0

    invoke-static {v12, v11}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    move-object v12, v5

    move-object/from16 v23, v8

    iget-wide v7, v12, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v12, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    sget-object v24, LUB;->S8:LTB;

    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v24, v6

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v5, v12, LfC;->S:Z

    if-eqz v5, :cond_b

    invoke-virtual {v12, v6}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_b
    invoke-virtual {v12}, LfC;->m0()V

    :goto_8
    sget-object v5, LTB;->f:LAb;

    invoke-static {v12, v11, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v11, LTB;->e:LAb;

    invoke-static {v12, v8, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    sget-object v8, LTB;->g:LAb;

    invoke-static {v12, v7, v8}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->h:Li3;

    invoke-static {v12, v7}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v26, v6

    sget-object v6, LTB;->d:LAb;

    invoke-static {v12, v9, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTA1;->b:LTA1;

    const v13, 0x7f0801b1

    move/from16 v28, v0

    const/4 v0, 0x0

    invoke-static {v13, v12, v0}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v13

    move-object/from16 v29, v7

    sget-object v7, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v30, v5

    move-object v5, v13

    const/16 v13, 0x61b8

    move/from16 v31, v14

    const/16 v14, 0x68

    move-object/from16 v32, v6

    const/4 v6, 0x0

    move-object/from16 v33, v8

    const/4 v8, 0x0

    move-object/from16 v34, v9

    sget-object v9, LaF;->a:LTA1;

    move/from16 v35, v10

    const/4 v10, 0x0

    move-object/from16 v36, v11

    const/4 v11, 0x0

    move/from16 v21, v2

    move-object/from16 v38, v23

    move-object/from16 v3, v26

    move-object/from16 v1, v29

    move-object/from16 v4, v30

    move-object/from16 v2, v34

    move-object/from16 v15, v36

    const/4 v0, 0x0

    invoke-static/range {v5 .. v14}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    if-eqz v17, :cond_c

    sget-object v5, LyV0;->e:LDn;

    goto :goto_9

    :cond_c
    sget-object v5, LyV0;->f:LDn;

    :goto_9
    invoke-virtual {v2, v5}, LTA1;->e(Lp7;)Lh11;

    move-result-object v2

    sget v5, Lv30;->f:F

    const/4 v6, 0x2

    invoke-static {v2, v5, v0, v6}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v0

    const/high16 v2, 0x70000000

    const/high16 v5, 0xc00000

    if-eqz v17, :cond_e

    const v6, -0x701f8f7b

    invoke-virtual {v12, v6}, LfC;->Y(I)V

    invoke-static/range {v19 .. v19}, LLh;->g(F)LJh;

    move-result-object v6

    sget-object v7, LyV0;->n:LBn;

    const/16 v8, 0x30

    invoke-static {v6, v7, v12, v8}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v6

    iget-wide v7, v12, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v12, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v9, v12, LfC;->S:Z

    if-eqz v9, :cond_d

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_d
    invoke-virtual {v12}, LfC;->m0()V

    :goto_a
    invoke-static {v12, v6, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v8, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v6, v33

    invoke-static {v7, v12, v6, v12, v1}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v7, v32

    invoke-static {v12, v0, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move/from16 v7, v24

    move/from16 v8, v31

    move/from16 v13, v35

    const/4 v0, 0x0

    invoke-static {v7, v8, v13, v12, v0}, Lr40;->i(FFFLXB;I)V

    shr-int/lit8 v1, v28, 0x3

    and-int/lit8 v1, v1, 0xe

    or-int/2addr v1, v5

    shl-int/lit8 v3, v28, 0x1b

    and-int/2addr v2, v3

    or-int v17, v1, v2

    move-object/from16 v14, p0

    move-object/from16 v5, p1

    move-object/from16 v6, v16

    move/from16 v9, v18

    move/from16 v11, v19

    move/from16 v10, v20

    move-object/from16 v15, v22

    move-object/from16 v16, v12

    move/from16 v12, v21

    invoke-static/range {v5 .. v17}, Lr40;->h(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;LXB;I)V

    move v9, v8

    move-object/from16 v12, v16

    move v8, v7

    invoke-static {v8, v9, v13, v12, v0}, Lr40;->i(FFFLXB;I)V

    const/4 v10, 0x1

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    move v0, v10

    goto/16 :goto_c

    :cond_e
    move/from16 p5, v2

    move/from16 v17, v5

    move-object/from16 v11, v16

    move/from16 v14, v18

    move/from16 v2, v19

    move/from16 v10, v20

    move-object/from16 v16, v22

    move/from16 v8, v24

    move/from16 v9, v31

    move-object/from16 v7, v32

    move-object/from16 v6, v33

    move/from16 v13, v35

    const/16 v37, 0x1

    const v5, -0x700c9c58    # -2.4000036E-29f

    invoke-virtual {v12, v5}, LfC;->Y(I)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    sget-object v5, LLh;->d:LHh;

    move/from16 v18, v10

    sget-object v10, LyV0;->l:LCn;

    move-object/from16 v19, v11

    const/16 v11, 0x36

    invoke-static {v5, v10, v12, v11}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v5

    iget-wide v10, v12, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v12, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v12}, LfC;->c0()V

    move/from16 v20, v14

    iget-boolean v14, v12, LfC;->S:Z

    if-eqz v14, :cond_f

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_b

    :cond_f
    invoke-virtual {v12}, LfC;->m0()V

    :goto_b
    invoke-static {v12, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v11, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10, v12, v6, v12, v1}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v12, v0, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v0, 0x0

    invoke-static {v8, v9, v13, v12, v0}, Lr40;->i(FFFLXB;I)V

    move-object/from16 v1, v38

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v3

    invoke-static {v12, v3}, LGz0;->q(LXB;Lh11;)V

    shr-int/lit8 v3, v28, 0x3

    and-int/lit8 v3, v3, 0xe

    or-int v3, v3, v17

    shl-int/lit8 v4, v28, 0x1b

    and-int v4, v4, p5

    or-int v17, v3, v4

    move-object/from16 v14, p0

    move-object/from16 v5, p1

    move v11, v2

    move v7, v8

    move v8, v9

    move-object/from16 v15, v16

    move/from16 v10, v18

    move-object/from16 v6, v19

    move/from16 v9, v20

    move v2, v0

    move-object/from16 v16, v12

    move/from16 v12, v21

    move/from16 v0, v37

    invoke-static/range {v5 .. v17}, Lr40;->h(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;LXB;I)V

    move-object/from16 v12, v16

    invoke-static {v1, v11}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v1

    invoke-static {v12, v1}, LGz0;->q(LXB;Lh11;)V

    invoke-static {v7, v8, v13, v12, v2}, Lr40;->i(FFFLXB;I)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    invoke-virtual {v12, v2}, LfC;->p(Z)V

    :goto_c
    invoke-virtual {v12, v0}, LfC;->p(Z)V

    goto :goto_d

    :cond_10
    invoke-virtual {v12}, LfC;->R()V

    :goto_d
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_11

    new-instance v0, Liq;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Liq;-><init>(Ljava/lang/String;Ljava/lang/String;IILJg1;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_11
    return-void
.end method

.method public static final g(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;LXB;I)V
    .locals 41

    move/from16 v0, p2

    move-object/from16 v7, p4

    move-object/from16 v5, p5

    check-cast v5, LfC;

    const v1, -0x358a854e    # -4021932.5f

    invoke-virtual {v5, v1}, LfC;->a0(I)LfC;

    move-object/from16 v2, p1

    invoke-virtual {v5, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0x20

    goto :goto_0

    :cond_0
    const/16 v1, 0x10

    :goto_0
    or-int v1, p6, v1

    invoke-virtual {v5, v0}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v3, 0x100

    goto :goto_1

    :cond_1
    const/16 v3, 0x80

    :goto_1
    or-int/2addr v1, v3

    move-object/from16 v4, p3

    invoke-virtual {v5, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x800

    goto :goto_2

    :cond_2
    const/16 v3, 0x400

    :goto_2
    or-int/2addr v1, v3

    invoke-virtual {v5, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    const/16 v3, 0x4000

    goto :goto_3

    :cond_3
    const/16 v3, 0x2000

    :goto_3
    or-int/2addr v1, v3

    and-int/lit16 v3, v1, 0x2493

    const/16 v6, 0x2492

    if-eq v3, v6, :cond_4

    const/4 v3, 0x1

    goto :goto_4

    :cond_4
    const/4 v3, 0x0

    :goto_4
    and-int/lit8 v6, v1, 0x1

    invoke-virtual {v5, v6, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-static {v5}, Lbz0;->V(LXB;)LN30;

    move-result-object v3

    iget v2, v7, Lzx0;->a:I

    iget v6, v7, Lzx0;->b:I

    const/high16 v10, 0x3f800000    # 1.0f

    move-object/from16 v11, p0

    invoke-static {v11, v10}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v12

    sget-object v13, LLh;->a:LV81;

    sget v13, Lv30;->c:F

    invoke-static {v13}, LLh;->g(F)LJh;

    move-result-object v13

    sget-object v14, LyV0;->n:LBn;

    const/4 v15, 0x6

    invoke-static {v13, v14, v5, v15}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v13

    iget-wide v8, v5, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v5}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v5, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, LTB;->b:LQC;

    invoke-virtual {v5}, LfC;->c0()V

    iget-boolean v15, v5, LfC;->S:Z

    if-eqz v15, :cond_5

    invoke-virtual {v5, v14}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_5
    invoke-virtual {v5}, LfC;->m0()V

    :goto_5
    sget-object v15, LTB;->f:LAb;

    invoke-static {v5, v13, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->e:LAb;

    invoke-static {v5, v9, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v9, LTB;->g:LAb;

    invoke-static {v5, v8, v9}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v5, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v10, LTB;->d:LAb;

    invoke-static {v5, v12, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v12, Le11;->a:Le11;

    move/from16 v30, v1

    move/from16 v31, v2

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    sget-object v1, LLh;->f:LHh;

    sget-object v4, LyV0;->l:LCn;

    move/from16 v32, v6

    const/16 v6, 0x36

    invoke-static {v1, v4, v5, v6}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v1

    iget-wide v6, v5, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v5}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v5, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {v5}, LfC;->c0()V

    iget-boolean v7, v5, LfC;->S:Z

    if-eqz v7, :cond_6

    invoke-virtual {v5, v14}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v5}, LfC;->m0()V

    :goto_6
    invoke-static {v5, v1, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5, v6, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v5, v9, v5, v8}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v5, v2, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LO30;->e:LO30;

    invoke-static {v3, v1}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v25

    move-object v2, v10

    sget-wide v10, Li30;->g:J

    shr-int/lit8 v4, v30, 0x3

    const/16 v6, 0xe

    and-int/2addr v4, v6

    or-int/lit16 v4, v4, 0x180

    const/16 v28, 0x0

    const v29, 0xfffa

    move-object v7, v9

    const/4 v9, 0x0

    move-object/from16 v20, v12

    move-object/from16 v19, v13

    const-wide/16 v12, 0x0

    move-object/from16 v21, v14

    const/4 v14, 0x0

    move-object/from16 v22, v15

    const/16 v23, 0x1

    const-wide/16 v15, 0x0

    const/16 v24, 0x6

    const/16 v17, 0x0

    const/high16 v26, 0x3f800000    # 1.0f

    const/16 v18, 0x0

    move-object/from16 v27, v19

    move-object/from16 v33, v20

    const-wide/16 v19, 0x0

    move-object/from16 v34, v21

    const/16 v21, 0x0

    move-object/from16 v35, v22

    const/16 v22, 0x0

    move/from16 v36, v23

    const/16 v23, 0x0

    move/from16 v37, v24

    const/16 v24, 0x0

    move-object/from16 v39, v2

    move-object/from16 v26, v5

    move-object/from16 v38, v8

    move-object/from16 v5, v27

    move-object/from16 v6, v33

    move-object/from16 v2, v34

    move-object/from16 v8, p1

    move/from16 v27, v4

    move-object/from16 v4, v35

    invoke-static/range {v8 .. v29}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v8, v26

    const/16 v9, 0x24

    int-to-float v9, v9

    invoke-static {v6, v9}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v9

    sget v12, Lr30;->c:F

    invoke-static {v12}, LTJ1;->a(F)LSJ1;

    move-result-object v13

    invoke-static {v9, v13}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v9

    const v13, 0x3dcccccd    # 0.1f

    invoke-static {v13, v10, v11}, Lzz;->b(FJ)J

    move-result-wide v13

    invoke-static {v12}, LTJ1;->a(F)LSJ1;

    move-result-object v15

    invoke-static {v9, v13, v14, v15}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v9

    const/4 v14, 0x1

    int-to-float v13, v14

    sget-object v14, Ln30;->a:LxO0;

    invoke-static {v12}, LTJ1;->a(F)LSJ1;

    move-result-object v12

    invoke-static {v9, v13, v14, v12}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v9

    const/16 v12, 0xe

    int-to-float v12, v12

    const/4 v13, 0x6

    int-to-float v14, v13

    invoke-static {v9, v12, v14}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v9

    sget-object v12, LyV0;->f:LDn;

    const/4 v14, 0x0

    invoke-static {v14, v12}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v12

    iget-wide v14, v8, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v8, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v13, v8, LfC;->S:Z

    if-eqz v13, :cond_7

    invoke-virtual {v8, v2}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_7
    invoke-virtual {v8}, LfC;->m0()V

    :goto_7
    invoke-static {v8, v12, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8, v15, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v2, v38

    invoke-static {v14, v8, v7, v8, v2}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v2, v39

    invoke-static {v8, v9, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "%"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v1}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v25

    const/16 v28, 0x0

    const v29, 0xfffa

    const/4 v9, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v40, 0x6

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x180

    move-object/from16 v26, v8

    move-object v8, v2

    invoke-static/range {v8 .. v29}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v5, v26

    const/4 v14, 0x1

    invoke-virtual {v5, v14}, LfC;->p(Z)V

    invoke-virtual {v5, v14}, LfC;->p(Z)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v6, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v1

    const/16 v2, 0x12

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v4

    shr-int/lit8 v1, v30, 0x6

    and-int/lit8 v2, v1, 0xe

    or-int/lit16 v2, v2, 0x6000

    and-int/lit8 v1, v1, 0x70

    or-int v6, v2, v1

    move-object/from16 v1, p3

    move/from16 v2, v31

    move/from16 v3, v32

    invoke-static/range {v0 .. v6}, Luh0;->b(ILkotlin/jvm/functions/Function1;IILh11;LXB;I)V

    invoke-virtual {v5, v14}, LfC;->p(Z)V

    goto :goto_8

    :cond_8
    invoke-virtual {v5}, LfC;->R()V

    :goto_8
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_9

    new-instance v0, LuB;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LuB;-><init>(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final h(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;LXB;I)V
    .locals 35

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v12, p12

    move-object/from16 v0, p11

    check-cast v0, LfC;

    const v10, -0x17450e47

    invoke-virtual {v0, v10}, LfC;->a0(I)LfC;

    and-int/lit8 v10, v12, 0x6

    if-nez v10, :cond_1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_0

    const/4 v10, 0x4

    goto :goto_0

    :cond_0
    const/4 v10, 0x2

    :goto_0
    or-int/2addr v10, v12

    goto :goto_1

    :cond_1
    move v10, v12

    :goto_1
    and-int/lit8 v14, v12, 0x30

    if-nez v14, :cond_3

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2

    const/16 v14, 0x20

    goto :goto_2

    :cond_2
    const/16 v14, 0x10

    :goto_2
    or-int/2addr v10, v14

    :cond_3
    and-int/lit16 v14, v12, 0x180

    if-nez v14, :cond_5

    invoke-virtual {v0, v3}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_4

    const/16 v14, 0x100

    goto :goto_3

    :cond_4
    const/16 v14, 0x80

    :goto_3
    or-int/2addr v10, v14

    :cond_5
    and-int/lit16 v14, v12, 0xc00

    if-nez v14, :cond_7

    invoke-virtual {v0, v4}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_6

    const/16 v14, 0x800

    goto :goto_4

    :cond_6
    const/16 v14, 0x400

    :goto_4
    or-int/2addr v10, v14

    :cond_7
    and-int/lit16 v14, v12, 0x6000

    if-nez v14, :cond_9

    invoke-virtual {v0, v5}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_8

    const/16 v14, 0x4000

    goto :goto_5

    :cond_8
    const/16 v14, 0x2000

    :goto_5
    or-int/2addr v10, v14

    :cond_9
    const/high16 v14, 0x30000

    and-int/2addr v14, v12

    if-nez v14, :cond_b

    invoke-virtual {v0, v6}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_a

    const/high16 v14, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v14, 0x10000

    :goto_6
    or-int/2addr v10, v14

    :cond_b
    const/high16 v14, 0x180000

    and-int/2addr v14, v12

    if-nez v14, :cond_d

    invoke-virtual {v0, v7}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_c

    const/high16 v14, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v14, 0x80000

    :goto_7
    or-int/2addr v10, v14

    :cond_d
    const/high16 v14, 0xc00000

    and-int/2addr v14, v12

    if-nez v14, :cond_f

    invoke-virtual {v0, v8}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_e

    const/high16 v14, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v14, 0x400000

    :goto_8
    or-int/2addr v10, v14

    :cond_f
    const/high16 v14, 0x6000000

    and-int/2addr v14, v12

    if-nez v14, :cond_11

    invoke-virtual {v0, v9}, LfC;->c(F)Z

    move-result v14

    if-eqz v14, :cond_10

    const/high16 v14, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v14, 0x2000000

    :goto_9
    or-int/2addr v10, v14

    :cond_11
    const/high16 v14, 0x30000000

    and-int/2addr v14, v12

    if-nez v14, :cond_13

    move-object/from16 v14, p9

    invoke-virtual {v0, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_12

    const/high16 v15, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v15, 0x10000000

    :goto_a
    or-int/2addr v10, v15

    :goto_b
    move-object/from16 v15, p10

    goto :goto_c

    :cond_13
    move-object/from16 v14, p9

    goto :goto_b

    :goto_c
    invoke-virtual {v0, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_14

    const/16 v23, 0x4

    goto :goto_d

    :cond_14
    const/16 v23, 0x2

    :goto_d
    const v16, 0x12492493

    and-int v11, v10, v16

    const v13, 0x12492492

    move/from16 v24, v10

    if-ne v11, v13, :cond_16

    and-int/lit8 v11, v23, 0x3

    const/4 v13, 0x2

    if-eq v11, v13, :cond_15

    goto :goto_e

    :cond_15
    const/4 v11, 0x0

    goto :goto_f

    :cond_16
    :goto_e
    const/4 v11, 0x1

    :goto_f
    and-int/lit8 v13, v24, 0x1

    invoke-virtual {v0, v13, v11}, LfC;->O(IZ)Z

    move-result v11

    if-eqz v11, :cond_1e

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v3}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v13

    invoke-static {v13, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v13

    sget-object v10, LTJ1;->a:LSJ1;

    invoke-static {v13, v10}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v10

    sget-wide v3, Li30;->b:J

    invoke-static {v9, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v3

    sget-object v13, LeM;->d:Lcl0;

    invoke-static {v10, v3, v4, v13}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v3

    invoke-static {v3, v7, v8}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v3

    sget-object v4, LyV0;->l:LCn;

    sget-object v10, LLh;->a:LV81;

    const/16 v13, 0x36

    invoke-static {v10, v4, v0, v13}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    iget-wide v7, v0, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v13, v0, LfC;->S:Z

    if-eqz v13, :cond_17

    invoke-virtual {v0, v10}, LfC;->k(Lte0;)V

    goto :goto_10

    :cond_17
    invoke-virtual {v0}, LfC;->m0()V

    :goto_10
    sget-object v10, LTB;->f:LAb;

    invoke-static {v0, v4, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v0, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v7, LTB;->g:LAb;

    invoke-static {v0, v4, v7}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {v0, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v4, LTB;->d:LAb;

    invoke-static {v0, v3, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1c

    const v3, 0x427fa1a6

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    invoke-static {v11, v5}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v14

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LWB;->a:LZ81;

    if-ne v3, v4, :cond_18

    new-instance v3, LEb;

    const/16 v7, 0x17

    invoke-direct {v3, v7}, LEb;-><init>(I)V

    invoke-virtual {v0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    move-object v13, v3

    check-cast v13, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v7, v24, 0xe

    const/4 v8, 0x4

    if-ne v7, v8, :cond_19

    const/4 v7, 0x1

    goto :goto_11

    :cond_19
    const/4 v7, 0x0

    :goto_11
    or-int/2addr v3, v7

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_1a

    if-ne v7, v4, :cond_1b

    :cond_1a
    new-instance v7, Li40;

    const/4 v3, 0x0

    invoke-direct {v7, v2, v1, v3}, Li40;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v7, Lkotlin/jvm/functions/Function1;

    const/16 v17, 0x6

    const/16 v18, 0x0

    move-object/from16 v16, v0

    move-object v15, v7

    invoke-static/range {v13 .. v18}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LfC;->p(Z)V

    goto :goto_12

    :cond_1c
    const/4 v3, 0x0

    const v4, 0x428aa513

    invoke-virtual {v0, v4}, LfC;->Y(I)V

    const v4, 0x7f080193

    invoke-static {v4, v0, v3}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v13

    invoke-static {v11, v5}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v15

    sget-wide v3, Li30;->g:J

    const v7, 0x3f666666    # 0.9f

    mul-float/2addr v7, v9

    invoke-static {v7, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v3

    new-instance v7, LPo;

    const/4 v8, 0x5

    invoke-direct {v7, v3, v4, v8}, LPo;-><init>(JI)V

    const/16 v21, 0x38

    const/16 v22, 0x38

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v20, v0

    move-object/from16 v19, v7

    invoke-static/range {v13 .. v22}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LfC;->p(Z)V

    :goto_12
    invoke-static {v11, v6}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v3

    invoke-static {v0, v3}, LGz0;->q(LXB;Lh11;)V

    sget-wide v3, Li30;->g:J

    const v7, 0x3ecccccd    # 0.4f

    cmpg-float v8, v9, v7

    if-gez v8, :cond_1d

    goto :goto_13

    :cond_1d
    move v7, v9

    :goto_13
    invoke-static {v7, v3, v4}, Lzz;->b(FJ)J

    move-result-wide v15

    shr-int/lit8 v3, v24, 0x1b

    and-int/lit8 v32, v3, 0xe

    shl-int/lit8 v3, v23, 0x12

    const/high16 v4, 0x380000

    and-int/2addr v3, v4

    or-int/lit16 v3, v3, 0xc30

    const v34, 0xd7fa

    const/4 v14, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x2

    const/16 v27, 0x0

    const/16 v28, 0x1

    const/16 v29, 0x0

    move-object/from16 v13, p9

    move-object/from16 v30, p10

    move-object/from16 v31, v0

    move/from16 v33, v3

    invoke-static/range {v13 .. v34}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LfC;->p(Z)V

    goto :goto_14

    :cond_1e
    invoke-virtual {v0}, LfC;->R()V

    :goto_14
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_1f

    new-instance v0, Lj40;

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    invoke-direct/range {v0 .. v12}, Lj40;-><init>(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;I)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1f
    return-void
.end method

.method public static final i(FFFLXB;I)V
    .locals 7

    check-cast p3, LfC;

    const v0, -0x7216f3fa

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p3, p0}, LfC;->c(F)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {p3, p1}, LfC;->c(F)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    goto :goto_1

    :cond_1
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    invoke-virtual {p3, p2}, LfC;->c(F)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v2, v3, :cond_3

    move v2, v5

    goto :goto_3

    :cond_3
    move v2, v4

    :goto_3
    and-int/2addr v0, v5

    invoke-virtual {p3, v0, v2}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Le11;->a:Le11;

    invoke-static {v0, p0}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    sget-object v2, LTJ1;->a:LSJ1;

    invoke-static {v0, v2}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    sget-wide v2, Li30;->b:J

    invoke-static {p2, v2, v3}, Lzz;->b(FJ)J

    move-result-wide v2

    sget-object v6, LeM;->d:Lcl0;

    invoke-static {v0, v2, v3, v6}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    const/16 v2, 0x8

    int-to-float v2, v2

    const/4 v3, 0x0

    invoke-static {v0, v2, v3, v1}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v0

    sget-object v1, LLh;->a:LV81;

    sget-object v2, LyV0;->k:LCn;

    invoke-static {v1, v2, p3, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v1

    iget-wide v2, p3, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {p3}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {p3, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {p3}, LfC;->c0()V

    iget-boolean v6, p3, LfC;->S:Z

    if-eqz v6, :cond_4

    invoke-virtual {p3, v4}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_4
    invoke-virtual {p3}, LfC;->m0()V

    :goto_4
    sget-object v4, LTB;->f:LAb;

    invoke-static {p3, v1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p3, v3, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {p3, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {p3, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {p3, v0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p3, v5}, LfC;->p(Z)V

    goto :goto_5

    :cond_5
    invoke-virtual {p3}, LfC;->R()V

    :goto_5
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_6

    new-instance v0, Lk40;

    invoke-direct {v0, p0, p1, p2, p4}, Lk40;-><init>(FFFI)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method
