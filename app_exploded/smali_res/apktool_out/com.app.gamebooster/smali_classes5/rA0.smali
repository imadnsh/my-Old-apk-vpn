.class public LrA0;
.super LBt1;
.source "SourceFile"

# interfaces
.implements LdA0;


# instance fields
.field public final B:Z

.field public final C:Lkotlin/Pair;


# direct methods
.method public constructor <init>(LlM;LUd;LN01;LJR;ZLo41;LIX1;Lzt1;IZLkotlin/Pair;)V
    .locals 15

    const/4 v0, 0x0

    if-eqz p1, :cond_6

    if-eqz p2, :cond_5

    if-eqz p3, :cond_4

    if-eqz p4, :cond_3

    if-eqz p6, :cond_2

    if-eqz p7, :cond_1

    if-eqz p9, :cond_0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v0, p0

    move-object/from16 v1, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v9, p7

    move-object/from16 v2, p8

    move/from16 v8, p9

    invoke-direct/range {v0 .. v14}, LBt1;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;ILIX1;ZZZZZ)V

    move/from16 v0, p10

    iput-boolean v0, p0, LrA0;->B:Z

    move-object/from16 v0, p11

    iput-object v0, p0, LrA0;->C:Lkotlin/Pair;

    return-void

    :cond_0
    const/4 v2, 0x6

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_1
    const/4 v2, 0x5

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_2
    const/4 v2, 0x4

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_3
    const/4 v2, 0x3

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_4
    const/4 v2, 0x2

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_5
    const/4 v2, 0x1

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0

    :cond_6
    const/4 v2, 0x0

    invoke-static {v2}, LrA0;->t0(I)V

    throw v0
.end method

.method public static P0(LlM;LSK0;LJR;ZLo41;LsK1;Z)LrA0;
    .locals 12

    sget-object v3, LN01;->b:LN01;

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    if-eqz p4, :cond_0

    new-instance v0, LrA0;

    const/4 v9, 0x1

    const/4 v11, 0x0

    const/4 v8, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v10, p6

    invoke-direct/range {v0 .. v11}, LrA0;-><init>(LlM;LUd;LN01;LJR;ZLo41;LIX1;Lzt1;IZLkotlin/Pair;)V

    return-object v0

    :cond_0
    const/16 p0, 0xb

    invoke-static {p0}, LrA0;->t0(I)V

    throw v0

    :cond_1
    const/4 p0, 0x7

    invoke-static {p0}, LrA0;->t0(I)V

    throw v0
.end method

.method public static synthetic t0(I)V
    .locals 7

    const/16 v0, 0x15

    if-eq p0, v0, :cond_0

    const-string v1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v1, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v2, 0x2

    if-eq p0, v0, :cond_1

    const/4 v3, 0x3

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor"

    const/4 v5, 0x0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v6, "containingDeclaration"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_1
    const-string v6, "inType"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_2
    aput-object v4, v3, v5

    goto :goto_2

    :pswitch_3
    const-string v6, "enhancedReturnType"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_4
    const-string v6, "enhancedValueParameterTypes"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_5
    const-string v6, "newName"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_6
    const-string v6, "newVisibility"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_7
    const-string v6, "newModality"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_8
    const-string v6, "newOwner"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_9
    const-string v6, "kind"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_a
    const-string v6, "source"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_b
    const-string v6, "name"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_c
    const-string v6, "visibility"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_d
    const-string v6, "modality"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_e
    const-string v6, "annotations"

    aput-object v6, v3, v5

    :goto_2
    const-string v5, "enhance"

    const/4 v6, 0x1

    if-eq p0, v0, :cond_2

    aput-object v4, v3, v6

    goto :goto_3

    :cond_2
    aput-object v5, v3, v6

    :goto_3
    packed-switch p0, :pswitch_data_1

    const-string v4, "<init>"

    aput-object v4, v3, v2

    goto :goto_4

    :pswitch_f
    const-string v4, "setInType"

    aput-object v4, v3, v2

    goto :goto_4

    :pswitch_10
    aput-object v5, v3, v2

    goto :goto_4

    :pswitch_11
    const-string v4, "createSubstitutedCopy"

    aput-object v4, v3, v2

    goto :goto_4

    :pswitch_12
    const-string v4, "create"

    aput-object v4, v3, v2

    :goto_4
    :pswitch_13
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    if-eq p0, v0, :cond_3

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_9
        :pswitch_5
        :pswitch_a
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x7
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_10
        :pswitch_10
        :pswitch_13
        :pswitch_f
    .end packed-switch
.end method


# virtual methods
.method public final J0(LlM;LN01;LJR;Lzt1;ILo41;)LBt1;
    .locals 13

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    if-eqz p2, :cond_3

    if-eqz p3, :cond_2

    if-eqz p5, :cond_1

    if-eqz p6, :cond_0

    new-instance v1, LrA0;

    invoke-virtual {p0}, LA;->getAnnotations()LUd;

    move-result-object v3

    iget-boolean v11, p0, LrA0;->B:Z

    iget-object v12, p0, LrA0;->C:Lkotlin/Pair;

    iget-boolean v6, p0, LBt1;->g:Z

    sget-object v8, LIX1;->j9:Ltd1;

    move-object v2, p1

    move-object v4, p2

    move-object/from16 v5, p3

    move-object/from16 v9, p4

    move/from16 v10, p5

    move-object/from16 v7, p6

    invoke-direct/range {v1 .. v12}, LrA0;-><init>(LlM;LUd;LN01;LJR;ZLo41;LIX1;Lzt1;IZLkotlin/Pair;)V

    return-object v1

    :cond_0
    const/16 p1, 0x11

    invoke-static {p1}, LrA0;->t0(I)V

    throw v0

    :cond_1
    const/16 p1, 0x10

    invoke-static {p1}, LrA0;->t0(I)V

    throw v0

    :cond_2
    const/16 p1, 0xf

    invoke-static {p1}, LrA0;->t0(I)V

    throw v0

    :cond_3
    const/16 p1, 0xe

    invoke-static {p1}, LrA0;->t0(I)V

    throw v0

    :cond_4
    const/16 p1, 0xd

    invoke-static {p1}, LrA0;->t0(I)V

    throw v0
.end method

.method public final N0(LtI0;)V
    .locals 0

    return-void
.end method

.method public final X()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final isConst()Z
    .locals 3

    invoke-virtual {p0}, LQl2;->getType()LtI0;

    move-result-object v0

    iget-boolean v1, p0, LrA0;->B:Z

    if-eqz v1, :cond_4

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LhI0;->G(LtI0;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lik2;->a(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    invoke-static {v0}, LUg2;->e(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    invoke-static {v0}, LhI0;->H(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_2
    sget-object v1, Lvg2;->a:LWd;

    sget-object v1, LKC0;->p:LRc0;

    const-string v2, "ENHANCED_NULLABILITY_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1}, La61;->Q(LxI0;LRc0;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {v0}, LhI0;->H(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public final n(LaS;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LrA0;->C:Lkotlin/Pair;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LaS;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final q0(LtI0;Ljava/util/ArrayList;LtI0;Lkotlin/Pair;)LdA0;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual {v0}, LBt1;->a()Lzt1;

    move-result-object v2

    const/4 v3, 0x0

    if-ne v2, v0, :cond_0

    move-object v12, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LBt1;->a()Lzt1;

    move-result-object v2

    move-object v12, v2

    :goto_0
    new-instance v14, LrA0;

    invoke-virtual {v0}, LoM;->f()LlM;

    move-result-object v5

    invoke-virtual {v0}, LA;->getAnnotations()LUd;

    move-result-object v6

    invoke-virtual {v0}, LBt1;->k()LN01;

    move-result-object v7

    invoke-virtual {v0}, LBt1;->getVisibility()LJR;

    move-result-object v8

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v10

    invoke-virtual {v0}, LoM;->getSource()LIX1;

    move-result-object v11

    invoke-virtual {v0}, LBt1;->b()I

    move-result v13

    move-object v4, v14

    iget-boolean v14, v0, LrA0;->B:Z

    iget-boolean v9, v0, LBt1;->g:Z

    move-object/from16 v15, p4

    invoke-direct/range {v4 .. v15}, LrA0;-><init>(LlM;LUd;LN01;LJR;ZLo41;LIX1;Lzt1;IZLkotlin/Pair;)V

    iget-object v2, v0, LBt1;->x:LCt1;

    if-eqz v2, :cond_2

    new-instance v13, LCt1;

    invoke-virtual {v2}, LA;->getAnnotations()LUd;

    move-result-object v15

    invoke-virtual {v2}, Lut1;->k()LN01;

    move-result-object v16

    invoke-virtual {v2}, Lut1;->getVisibility()LJR;

    move-result-object v17

    iget-boolean v5, v2, Lut1;->f:Z

    iget-boolean v6, v2, Lut1;->g:Z

    iget-boolean v7, v2, Lut1;->j:Z

    invoke-virtual {v0}, LBt1;->b()I

    move-result v21

    if-nez v12, :cond_1

    move-object/from16 v22, v3

    goto :goto_1

    :cond_1
    invoke-interface {v12}, Lzt1;->getGetter()LCt1;

    move-result-object v8

    move-object/from16 v22, v8

    :goto_1
    invoke-virtual {v2}, LoM;->getSource()LIX1;

    move-result-object v23

    move-object v14, v4

    move/from16 v18, v5

    move/from16 v19, v6

    move/from16 v20, v7

    invoke-direct/range {v13 .. v23}, LCt1;-><init>(Lzt1;LUd;LN01;LJR;ZZZILCt1;LIX1;)V

    iget-object v2, v2, Lut1;->m:LWe0;

    iput-object v2, v13, Lut1;->m:LWe0;

    move-object/from16 v5, p3

    iput-object v5, v13, LCt1;->n:LtI0;

    move-object v2, v13

    goto :goto_2

    :cond_2
    move-object/from16 v5, p3

    move-object v2, v3

    :goto_2
    iget-object v6, v0, LBt1;->y:LIt1;

    if-eqz v6, :cond_5

    new-instance v13, LIt1;

    move-object v7, v6

    check-cast v7, LA;

    invoke-virtual {v7}, LA;->getAnnotations()LUd;

    move-result-object v15

    move-object v7, v6

    check-cast v7, Lut1;

    invoke-virtual {v7}, Lut1;->k()LN01;

    move-result-object v16

    invoke-virtual {v7}, Lut1;->getVisibility()LJR;

    move-result-object v17

    iget-boolean v8, v7, Lut1;->f:Z

    iget-boolean v9, v7, Lut1;->g:Z

    iget-boolean v7, v7, Lut1;->j:Z

    invoke-virtual {v0}, LBt1;->b()I

    move-result v21

    if-nez v12, :cond_3

    move-object/from16 v22, v3

    goto :goto_3

    :cond_3
    invoke-interface {v12}, Lzt1;->getSetter()LIt1;

    move-result-object v10

    move-object/from16 v22, v10

    :goto_3
    move-object v10, v6

    check-cast v10, LoM;

    invoke-virtual {v10}, LoM;->getSource()LIX1;

    move-result-object v23

    move-object v14, v4

    move/from16 v20, v7

    move/from16 v18, v8

    move/from16 v19, v9

    invoke-direct/range {v13 .. v23}, LIt1;-><init>(Lzt1;LUd;LN01;LJR;ZZZILIt1;LIX1;)V

    iget-object v7, v13, Lut1;->m:LWe0;

    iput-object v7, v13, Lut1;->m:LWe0;

    invoke-virtual {v6}, LIt1;->z()Ljava/util/List;

    move-result-object v6

    const/4 v7, 0x0

    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LMl2;

    if-eqz v6, :cond_4

    iput-object v6, v13, LIt1;->n:LMl2;

    goto :goto_4

    :cond_4
    const/4 v1, 0x6

    invoke-static {v1}, LIt1;->t0(I)V

    throw v3

    :cond_5
    move-object v13, v3

    :goto_4
    iget-object v6, v0, LBt1;->z:Ly60;

    iget-object v7, v0, LBt1;->A:Ly60;

    invoke-virtual {v4, v2, v13, v6, v7}, LBt1;->L0(LCt1;LIt1;Ly60;Ly60;)V

    iget-object v2, v0, LBt1;->i:Lte0;

    if-eqz v2, :cond_6

    iget-object v6, v0, LBt1;->h:LuR0;

    invoke-virtual {v4, v6, v2}, LBt1;->M0(LuR0;Lte0;)V

    :cond_6
    invoke-virtual {v0}, LBt1;->g()Ljava/util/Collection;

    move-result-object v2

    invoke-virtual {v4, v2}, LBt1;->j0(Ljava/util/Collection;)V

    if-nez v1, :cond_7

    :goto_5
    move-object v8, v3

    goto :goto_6

    :cond_7
    sget-object v2, LW81;->c:LTd;

    invoke-static {v0, v1, v2}, Lqh2;->A(Lkt;LtI0;LUd;)LhK0;

    move-result-object v3

    goto :goto_5

    :goto_6
    invoke-virtual {v0}, LBt1;->getTypeParameters()Ljava/util/List;

    move-result-object v6

    iget-object v7, v0, LBt1;->u:LhK0;

    sget-object v9, Ls00;->a:Ls00;

    invoke-virtual/range {v4 .. v9}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    return-object v4
.end method
