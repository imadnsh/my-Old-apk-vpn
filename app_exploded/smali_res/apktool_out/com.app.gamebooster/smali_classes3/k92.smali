.class public final Lk92;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LOl1;

.field public b:Lwd;

.field public final c:LlX1;


# direct methods
.method public constructor <init>(Lwd;)V
    .locals 16

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    iput-object v1, v0, Lk92;->a:LOl1;

    new-instance v1, LT72;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, LT72;-><init>(I)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lud;

    move-object/from16 v3, p1

    invoke-direct {v2, v3}, Lud;-><init>(Lwd;)V

    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, v2, Lud;->c:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v5, :cond_1

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ltd;

    const/high16 v9, -0x80000000

    invoke-virtual {v8, v9}, Ltd;->a(I)Lvd;

    move-result-object v8

    invoke-virtual {v1, v8}, LT72;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    move-object v10, v8

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_1
    if-ge v11, v10, :cond_0

    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lvd;

    new-instance v13, Ltd;

    iget-object v14, v12, Lvd;->a:Ljava/lang/Object;

    iget v15, v12, Lvd;->b:I

    iget v6, v12, Lvd;->c:I

    iget-object v12, v12, Lvd;->d:Ljava/lang/String;

    invoke-direct {v13, v12, v15, v6, v14}, Ltd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_0
    invoke-static {v9, v3}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v2}, Lud;->e()Lwd;

    move-result-object v1

    iput-object v1, v0, Lk92;->b:Lwd;

    new-instance v1, LlX1;

    invoke-direct {v1}, LlX1;-><init>()V

    iput-object v1, v0, Lk92;->c:LlX1;

    return-void
.end method

.method public static c(Lvd;Le92;)Lvd;
    .locals 2

    iget-object p1, p1, Le92;->b:LS21;

    iget v0, p1, LS21;->f:I

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, LS21;->c(IZ)I

    move-result p1

    iget v0, p0, Lvd;->b:I

    const/4 v1, 0x0

    if-ge v0, p1, :cond_0

    iget v0, p0, Lvd;->c:I

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    const/16 v0, 0xb

    invoke-static {p0, v1, p1, v0}, Lvd;->a(Lvd;Lql1;II)Lvd;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v1
.end method


# virtual methods
.method public final a(LXB;I)V
    .locals 25

    move-object/from16 v0, p0

    move/from16 v1, p2

    move-object/from16 v2, p1

    check-cast v2, LfC;

    const v3, 0x44d294da

    invoke-virtual {v2, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v2, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x2

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    or-int/2addr v3, v1

    and-int/lit8 v6, v3, 0x3

    const/4 v8, 0x0

    if-eq v6, v5, :cond_1

    const/4 v6, 0x1

    goto :goto_1

    :cond_1
    move v6, v8

    :goto_1
    and-int/lit8 v9, v3, 0x1

    invoke-virtual {v2, v9, v6}, LfC;->O(IZ)Z

    move-result v6

    if-eqz v6, :cond_14

    sget-object v6, LTC;->r:LD02;

    invoke-virtual {v2, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lob;

    iget-object v9, v0, Lk92;->b:Lwd;

    iget-object v10, v9, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual {v9, v10}, Lwd;->a(I)Ljava/util/List;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v10

    move v11, v8

    :goto_2
    if-ge v11, v10, :cond_15

    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lvd;

    iget v13, v12, Lvd;->b:I

    iget-object v14, v12, Lvd;->a:Ljava/lang/Object;

    iget v15, v12, Lvd;->c:I

    const/16 p1, 0x4

    if-eq v13, v15, :cond_13

    const v13, 0x2b3dee17

    invoke-virtual {v2, v13}, LfC;->Y(I)V

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    sget-object v15, LWB;->a:LZ81;

    if-ne v13, v15, :cond_2

    invoke-static {v2}, Lvk;->d(LfC;)Lt31;

    move-result-object v13

    :cond_2
    check-cast v13, Ls31;

    move/from16 v16, v5

    new-instance v5, LUN1;

    const/16 v17, 0x1

    const/4 v7, 0x5

    invoke-direct {v5, v7, v0, v12}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v5}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v15, :cond_3

    new-instance v7, LT72;

    const/4 v4, 0x6

    invoke-direct {v7, v4}, LT72;-><init>(I)V

    invoke-virtual {v2, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v8, v7}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    new-instance v5, Lw92;

    new-instance v7, Lzg;

    const/16 v8, 0x15

    invoke-direct {v7, v8, v0, v12}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v5, v7}, Lw92;-><init>(Lzg;)V

    invoke-interface {v4, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    invoke-static {v4, v13}, Lqh2;->V(Lh11;Ls31;)Lh11;

    move-result-object v4

    sget-object v5, LSp1;->a:LZ81;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LyB2;->f:Lpa;

    invoke-static {v4, v5}, LU51;->G(Lh11;Lpa;)Lh11;

    move-result-object v4

    invoke-virtual {v2, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v2, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_4

    if-ne v7, v15, :cond_5

    :cond_4
    new-instance v7, Lj72;

    invoke-direct {v7, v0, v12, v6}, Lj72;-><init>(Lk92;Lvd;Lob;)V

    invoke-virtual {v2, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v7, Lte0;

    invoke-static {v4, v13, v7}, Ls81;->t(Lh11;Ls31;Lte0;)Lh11;

    move-result-object v4

    const/4 v5, 0x0

    invoke-static {v4, v2, v5}, Lbq;->a(Lh11;LXB;I)V

    check-cast v14, LLO0;

    invoke-virtual {v14}, LLO0;->b()Ll92;

    move-result-object v4

    if-eqz v4, :cond_12

    iget-object v5, v4, Ll92;->a:LPX1;

    if-nez v5, :cond_6

    iget-object v5, v4, Ll92;->b:LPX1;

    if-nez v5, :cond_6

    iget-object v5, v4, Ll92;->c:LPX1;

    if-nez v5, :cond_6

    iget-object v4, v4, Ll92;->d:LPX1;

    if-nez v4, :cond_6

    const v4, 0x2aaf473e

    const/4 v5, 0x0

    goto/16 :goto_a

    :cond_6
    const v4, 0x2b4a813f

    invoke-virtual {v2, v4}, LfC;->Y(I)V

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v15, :cond_7

    new-instance v4, LNO0;

    invoke-direct {v4, v13}, LNO0;-><init>(Ls31;)V

    invoke-virtual {v2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v4, LNO0;

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    const/4 v7, 0x0

    if-ne v5, v15, :cond_8

    new-instance v5, Li92;

    invoke-direct {v5, v4, v7}, Li92;-><init>(LNO0;LyF;)V

    invoke-virtual {v2, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v5, Lkotlin/jvm/functions/Function2;

    sget-object v8, LTi2;->a:LTi2;

    invoke-static {v2, v8, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v5, v4, LNO0;->b:LLl1;

    iget-object v8, v4, LNO0;->b:LLl1;

    invoke-virtual {v5}, LLl1;->h()I

    move-result v5

    and-int/lit8 v5, v5, 0x2

    if-eqz v5, :cond_9

    move/from16 v5, v17

    goto :goto_3

    :cond_9
    const/4 v5, 0x0

    :goto_3
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v18

    invoke-virtual {v8}, LLl1;->h()I

    move-result v5

    and-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_a

    move/from16 v5, v17

    goto :goto_4

    :cond_a
    const/4 v5, 0x0

    :goto_4
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v19

    invoke-virtual {v8}, LLl1;->h()I

    move-result v5

    and-int/lit8 v5, v5, 0x4

    if-eqz v5, :cond_b

    move/from16 v5, v17

    goto :goto_5

    :cond_b
    const/4 v5, 0x0

    :goto_5
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v20

    invoke-virtual {v14}, LLO0;->b()Ll92;

    move-result-object v5

    if-eqz v5, :cond_c

    iget-object v5, v5, Ll92;->a:LPX1;

    move-object/from16 v21, v5

    goto :goto_6

    :cond_c
    move-object/from16 v21, v7

    :goto_6
    invoke-virtual {v14}, LLO0;->b()Ll92;

    move-result-object v5

    if-eqz v5, :cond_d

    iget-object v5, v5, Ll92;->b:LPX1;

    move-object/from16 v22, v5

    goto :goto_7

    :cond_d
    move-object/from16 v22, v7

    :goto_7
    invoke-virtual {v14}, LLO0;->b()Ll92;

    move-result-object v5

    if-eqz v5, :cond_e

    iget-object v5, v5, Ll92;->c:LPX1;

    move-object/from16 v23, v5

    goto :goto_8

    :cond_e
    move-object/from16 v23, v7

    :goto_8
    invoke-virtual {v14}, LLO0;->b()Ll92;

    move-result-object v5

    if-eqz v5, :cond_f

    iget-object v7, v5, Ll92;->d:LPX1;

    :cond_f
    move-object/from16 v24, v7

    filled-new-array/range {v18 .. v24}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v2, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_10

    if-ne v8, v15, :cond_11

    :cond_10
    new-instance v8, LUN1;

    invoke-direct {v8, v0, v12, v4}, LUN1;-><init>(Lk92;Lvd;LNO0;)V

    invoke-virtual {v2, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v8, Lkotlin/jvm/functions/Function1;

    shl-int/lit8 v4, v3, 0x6

    and-int/lit16 v4, v4, 0x380

    invoke-virtual {v0, v5, v8, v2, v4}, Lk92;->b([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 v5, 0x0

    :goto_9
    invoke-virtual {v2, v5}, LfC;->p(Z)V

    goto :goto_b

    :cond_12
    const/4 v5, 0x0

    const v4, 0x2aaf473e

    :goto_a
    invoke-virtual {v2, v4}, LfC;->Y(I)V

    goto :goto_9

    :goto_b
    invoke-virtual {v2, v5}, LfC;->p(Z)V

    goto :goto_c

    :cond_13
    move/from16 v16, v5

    move v5, v8

    const v4, 0x2aaf473e

    const/16 v17, 0x1

    invoke-virtual {v2, v4}, LfC;->Y(I)V

    goto :goto_b

    :goto_c
    add-int/lit8 v11, v11, 0x1

    move v8, v5

    move/from16 v5, v16

    goto/16 :goto_2

    :cond_14
    invoke-virtual {v2}, LfC;->R()V

    :cond_15
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v2

    if-eqz v2, :cond_16

    new-instance v3, Lca;

    const/16 v4, 0x12

    invoke-direct {v3, v0, v1, v4}, Lca;-><init>(Ljava/lang/Object;II)V

    iput-object v3, v2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_16
    return-void
.end method

.method public final b([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 7

    check-cast p3, LfC;

    const v0, -0x7c28da43

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x30

    const/16 v1, 0x20

    if-nez v0, :cond_1

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit16 v2, p4, 0x180

    if-nez v2, :cond_3

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    array-length v2, p1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const v3, -0x155b52f2

    invoke-virtual {p3, v3, v2}, LfC;->V(ILjava/lang/Object;)V

    array-length v2, p1

    invoke-virtual {p3, v2}, LfC;->d(I)Z

    move-result v2

    const/4 v3, 0x4

    const/4 v4, 0x0

    if-eqz v2, :cond_4

    move v2, v3

    goto :goto_3

    :cond_4
    move v2, v4

    :goto_3
    or-int/2addr v0, v2

    array-length v2, p1

    move v5, v4

    :goto_4
    if-ge v5, v2, :cond_6

    aget-object v6, p1, v5

    invoke-virtual {p3, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    move v6, v3

    goto :goto_5

    :cond_5
    move v6, v4

    :goto_5
    or-int/2addr v0, v6

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_6
    invoke-virtual {p3, v4}, LfC;->p(Z)V

    and-int/lit8 v2, v0, 0xe

    if-nez v2, :cond_7

    or-int/lit8 v0, v0, 0x2

    :cond_7
    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    const/4 v5, 0x1

    if-eq v2, v3, :cond_8

    move v2, v5

    goto :goto_6

    :cond_8
    move v2, v4

    :goto_6
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {p3, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_c

    new-instance v2, LEH0;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LEH0;-><init>(I)V

    invoke-virtual {v2, p2}, LEH0;->a(Ljava/lang/Object;)V

    invoke-virtual {v2, p1}, LEH0;->b(Ljava/lang/Object;)V

    iget-object v2, v2, LEH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, v0, 0x70

    if-ne v0, v1, :cond_9

    move v4, v5

    :cond_9
    or-int v0, v3, v4

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_a

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_b

    :cond_a
    new-instance v1, Ljn;

    const/4 v0, 0x1

    invoke-direct {v1, p0, p2, v0}, Ljn;-><init>(Lk92;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {p3, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v2, v1, p3}, LGz0;->f([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    goto :goto_7

    :cond_c
    invoke-virtual {p3}, LfC;->R()V

    :goto_7
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_d

    new-instance v0, LKa;

    const/16 v5, 0xb

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_d
    return-void
.end method
