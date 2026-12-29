.class public final LjL0;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LlL0;


# direct methods
.method public synthetic constructor <init>(LlL0;I)V
    .locals 0

    iput p2, p0, LjL0;->a:I

    iput-object p1, p0, LjL0;->b:LlL0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, LjL0;->a:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const-string v4, "name"

    iget-object v5, v0, LjL0;->b:LlL0;

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lo41;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v3, v5, LlL0;->g:LwR0;

    invoke-virtual {v3, v1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2, v3}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-virtual {v5, v1, v2}, LlL0;->n(Lo41;Ljava/util/ArrayList;)V

    invoke-virtual {v5}, LlL0;->q()LlM;

    move-result-object v1

    sget v3, LGR;->a:I

    sget-object v3, Lmx;->e:Lmx;

    invoke-static {v1, v3}, LGR;->m(LlM;Lmx;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, v5, LlL0;->b:LTs;

    iget-object v3, v1, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    iget-object v3, v3, LsA0;->r:LTk1;

    invoke-virtual {v3, v1, v2}, LTk1;->f(LTs;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    :goto_0
    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lo41;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Ljava/util/LinkedHashSet;

    iget-object v6, v5, LlL0;->f:LsR0;

    invoke-virtual {v6, v1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Collection;

    invoke-direct {v4, v6}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LAU1;

    invoke-static {v9, v2}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_1

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    check-cast v10, Ljava/util/List;

    invoke-interface {v10, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v7

    if-eq v7, v3, :cond_3

    check-cast v6, Ljava/util/Collection;

    sget-object v7, LC10;->p:LC10;

    invoke-static {v6, v7}, LGa2;->f0(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object v7

    invoke-interface {v4, v6}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    invoke-interface {v4, v7}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    goto :goto_2

    :cond_4
    invoke-virtual {v5, v4, v1}, LlL0;->m(Ljava/util/LinkedHashSet;Lo41;)V

    iget-object v1, v5, LlL0;->b:LTs;

    iget-object v2, v1, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->r:LTk1;

    invoke-virtual {v2, v1, v4}, LTk1;->f(LTs;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lo41;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v5, LlL0;->c:LlL0;

    if-eqz v4, :cond_5

    iget-object v2, v4, LlL0;->g:LwR0;

    invoke-virtual {v2, v1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lzt1;

    goto/16 :goto_c

    :cond_5
    iget-object v4, v5, LlL0;->e:LvR0;

    invoke-virtual {v4}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LsM;

    invoke-interface {v4, v1}, LsM;->b(Lo41;)LtF1;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_16

    iget-object v6, v1, LtF1;->a:Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->isEnumConstant()Z

    move-result v7

    if-nez v7, :cond_16

    new-instance v7, LYE1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1}, LtF1;->b()Ljava/lang/reflect/Member;

    move-result-object v8

    check-cast v8, Ljava/lang/reflect/Field;

    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v8

    invoke-static {v8}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result v8

    xor-int/lit8 v12, v8, 0x1

    iget-object v8, v5, LlL0;->b:LTs;

    invoke-static {v8, v1}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v10

    iget-object v9, v8, LTs;->b:Ljava/lang/Object;

    check-cast v9, LsA0;

    invoke-virtual {v5}, LlL0;->q()LlM;

    move-result-object v11

    sget-object v13, LN01;->a:LZ81;

    invoke-virtual {v1}, LvF1;->e()LO3;

    move-result-object v13

    invoke-static {v13}, LpY0;->K(LO3;)LJR;

    move-result-object v13

    move-object v14, v11

    move-object v11, v13

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v13

    iget-object v15, v9, LsA0;->j:LU81;

    invoke-virtual {v15, v1}, LU81;->m(LlA0;)LsK1;

    move-result-object v15

    invoke-virtual {v1}, LtF1;->b()Ljava/lang/reflect/Member;

    move-result-object v16

    check-cast v16, Ljava/lang/reflect/Field;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v16

    invoke-static/range {v16 .. v16}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result v16

    move/from16 v17, v2

    const/4 v2, 0x0

    if-eqz v16, :cond_6

    invoke-virtual {v1}, LtF1;->b()Ljava/lang/reflect/Member;

    move-result-object v16

    check-cast v16, Ljava/lang/reflect/Field;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v16

    invoke-static/range {v16 .. v16}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v16

    if-eqz v16, :cond_6

    move/from16 v16, v3

    move-object v3, v9

    move-object v9, v14

    move-object v14, v15

    move/from16 v15, v16

    goto :goto_3

    :cond_6
    move/from16 v16, v3

    move-object v3, v9

    move-object v9, v14

    move-object v14, v15

    move v15, v2

    :goto_3
    invoke-static/range {v9 .. v15}, LrA0;->P0(LlM;LSK0;LJR;ZLo41;LsK1;Z)LrA0;

    move-result-object v9

    iput-object v9, v7, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {v9, v4, v4, v4, v4}, LBt1;->L0(LCt1;LIt1;Ly60;Ly60;)V

    iget-object v9, v8, LTs;->e:Ljava/lang/Object;

    check-cast v9, LjU;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    move-result-object v6

    const-string v10, "getGenericType(...)"

    invoke-static {v6, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v10, v6, Ljava/lang/Class;

    if-eqz v10, :cond_7

    move-object v11, v6

    check-cast v11, Ljava/lang/Class;

    invoke-virtual {v11}, Ljava/lang/Class;->isPrimitive()Z

    move-result v12

    if-eqz v12, :cond_7

    new-instance v6, LyF1;

    invoke-direct {v6, v11}, LyF1;-><init>(Ljava/lang/Class;)V

    goto :goto_6

    :cond_7
    instance-of v11, v6, Ljava/lang/reflect/GenericArrayType;

    if-nez v11, :cond_a

    if-eqz v10, :cond_8

    move-object v10, v6

    check-cast v10, Ljava/lang/Class;

    invoke-virtual {v10}, Ljava/lang/Class;->isArray()Z

    move-result v10

    if-eqz v10, :cond_8

    goto :goto_5

    :cond_8
    instance-of v10, v6, Ljava/lang/reflect/WildcardType;

    if-eqz v10, :cond_9

    new-instance v10, LDF1;

    check-cast v6, Ljava/lang/reflect/WildcardType;

    invoke-direct {v10, v6}, LDF1;-><init>(Ljava/lang/reflect/WildcardType;)V

    :goto_4
    move-object v6, v10

    goto :goto_6

    :cond_9
    new-instance v10, LpF1;

    invoke-direct {v10, v6}, LpF1;-><init>(Ljava/lang/reflect/Type;)V

    goto :goto_4

    :cond_a
    :goto_5
    new-instance v10, LhF1;

    invoke-direct {v10, v6}, LhF1;-><init>(Ljava/lang/reflect/Type;)V

    goto :goto_4

    :goto_6
    sget-object v10, LSg2;->b:LSg2;

    const/4 v11, 0x7

    invoke-static {v10, v2, v4, v11}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v10

    invoke-virtual {v9, v6, v10}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v19

    invoke-static/range {v19 .. v19}, LhI0;->G(LtI0;)Z

    move-result v6

    if-nez v6, :cond_b

    invoke-static/range {v19 .. v19}, LhI0;->H(LtI0;)Z

    move-result v6

    if-eqz v6, :cond_c

    :cond_b
    invoke-virtual {v1}, LtF1;->b()Ljava/lang/reflect/Member;

    move-result-object v6

    check-cast v6, Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-virtual {v1}, LtF1;->b()Ljava/lang/reflect/Member;

    move-result-object v6

    check-cast v6, Ljava/lang/reflect/Field;

    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v6

    :cond_c
    iget-object v6, v7, LYE1;->a:Ljava/lang/Object;

    move-object/from16 v18, v6

    check-cast v18, LBt1;

    invoke-virtual {v5}, LlL0;->p()LhK0;

    move-result-object v21

    const/16 v22, 0x0

    sget-object v20, Ls00;->a:Ls00;

    move-object/from16 v23, v20

    invoke-virtual/range {v18 .. v23}, LBt1;->O0(LtI0;Ljava/util/List;LhK0;LhK0;Ljava/util/List;)V

    invoke-virtual {v5}, LlL0;->q()LlM;

    move-result-object v6

    instance-of v9, v6, Ldx;

    if-eqz v9, :cond_d

    check-cast v6, Ldx;

    goto :goto_7

    :cond_d
    move-object v6, v4

    :goto_7
    if-eqz v6, :cond_e

    iget-object v9, v3, LsA0;->x:Ly42;

    iget-object v10, v7, LYE1;->a:Ljava/lang/Object;

    check-cast v10, LBt1;

    check-cast v9, LsC;

    invoke-virtual {v9, v6, v10, v8}, LsC;->h(Ldx;LBt1;LTs;)LBt1;

    move-result-object v6

    iput-object v6, v7, LYE1;->a:Ljava/lang/Object;

    :cond_e
    iget-object v6, v7, LYE1;->a:Ljava/lang/Object;

    move-object v8, v6

    check-cast v8, LPl2;

    check-cast v6, LBt1;

    invoke-virtual {v6}, LQl2;->getType()LtI0;

    move-result-object v6

    if-eqz v8, :cond_15

    if-eqz v6, :cond_14

    sget v9, LGR;->a:I

    invoke-interface {v8}, LPl2;->H()Z

    move-result v9

    if-nez v9, :cond_12

    invoke-static {v6}, Lpe0;->C(LtI0;)Z

    move-result v9

    if-eqz v9, :cond_f

    goto :goto_9

    :cond_f
    invoke-static {v6}, LUg2;->b(LtI0;)Z

    move-result v9

    if-eqz v9, :cond_10

    goto :goto_8

    :cond_10
    invoke-static {v8}, LIR;->e(LlM;)LhI0;

    move-result-object v8

    invoke-static {v6}, LhI0;->G(LtI0;)Z

    move-result v9

    if-nez v9, :cond_11

    sget-object v9, LvI0;->a:LL81;

    invoke-virtual {v8}, LhI0;->v()LKU1;

    move-result-object v10

    invoke-virtual {v9, v10, v6}, LL81;->a(LtI0;LtI0;)Z

    move-result v10

    if-nez v10, :cond_11

    const-string v10, "Number"

    invoke-virtual {v8, v10}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object v10

    invoke-interface {v10}, Ldx;->h()LKU1;

    move-result-object v10

    invoke-virtual {v9, v10, v6}, LL81;->a(LtI0;LtI0;)Z

    move-result v10

    if-nez v10, :cond_11

    invoke-virtual {v8}, LhI0;->e()LKU1;

    move-result-object v8

    invoke-virtual {v9, v8, v6}, LL81;->a(LtI0;LtI0;)Z

    move-result v8

    if-nez v8, :cond_11

    invoke-static {v6}, Lik2;->a(LtI0;)Z

    move-result v6

    if-eqz v6, :cond_12

    :cond_11
    :goto_8
    iget-object v6, v7, LYE1;->a:Ljava/lang/Object;

    check-cast v6, LBt1;

    new-instance v8, LiL0;

    invoke-direct {v8, v5, v1, v7, v2}, LiL0;-><init>(LlL0;LtF1;LYE1;I)V

    invoke-virtual {v6, v4, v8}, LBt1;->M0(LuR0;Lte0;)V

    :cond_12
    :goto_9
    iget-object v1, v3, LsA0;->g:LeZ;

    iget-object v3, v7, LYE1;->a:Ljava/lang/Object;

    check-cast v3, Lzt1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_13

    iget-object v1, v7, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Lzt1;

    goto :goto_c

    :cond_13
    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v3, 0x6

    packed-switch v3, :pswitch_data_1

    const-string v4, "fqName"

    aput-object v4, v1, v2

    goto :goto_a

    :pswitch_2
    const-string v4, "javaClass"

    aput-object v4, v1, v2

    goto :goto_a

    :pswitch_3
    const-string v4, "field"

    aput-object v4, v1, v2

    goto :goto_a

    :pswitch_4
    const-string v4, "element"

    aput-object v4, v1, v2

    goto :goto_a

    :pswitch_5
    const-string v4, "descriptor"

    aput-object v4, v1, v2

    goto :goto_a

    :pswitch_6
    const-string v4, "member"

    aput-object v4, v1, v2

    :goto_a
    const-string v2, "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1"

    aput-object v2, v1, v16

    packed-switch v3, :pswitch_data_2

    const-string v2, "getClassResolvedFromSource"

    aput-object v2, v1, v17

    goto :goto_b

    :pswitch_7
    const-string v2, "recordClass"

    aput-object v2, v1, v17

    goto :goto_b

    :pswitch_8
    const-string v2, "recordField"

    aput-object v2, v1, v17

    goto :goto_b

    :pswitch_9
    const-string v2, "recordConstructor"

    aput-object v2, v1, v17

    goto :goto_b

    :pswitch_a
    const-string v2, "recordMethod"

    aput-object v2, v1, v17

    :goto_b
    const-string v2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_14
    const/16 v1, 0x42

    invoke-static {v1}, LGR;->a(I)V

    throw v4

    :cond_15
    const/16 v1, 0x41

    invoke-static {v1}, LGR;->a(I)V

    throw v4

    :cond_16
    move-object v1, v4

    :goto_c
    return-object v1

    :pswitch_b
    move-object/from16 v1, p1

    check-cast v1, Lo41;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v5, LlL0;->c:LlL0;

    if-eqz v2, :cond_17

    iget-object v2, v2, LlL0;->f:LsR0;

    invoke-virtual {v2, v1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    goto :goto_e

    :cond_17
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v3, v5, LlL0;->e:LvR0;

    invoke-virtual {v3}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LsM;

    invoke-interface {v3, v1}, LsM;->f(Lo41;)Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_18
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_19

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LwF1;

    invoke-virtual {v5, v4}, LlL0;->t(LwF1;)LoA0;

    move-result-object v4

    invoke-virtual {v5, v4}, LlL0;->r(LoA0;)Z

    move-result v6

    if-eqz v6, :cond_18

    iget-object v6, v5, LlL0;->b:LTs;

    iget-object v6, v6, LTs;->b:Ljava/lang/Object;

    check-cast v6, LsA0;

    iget-object v6, v6, LsA0;->g:LeZ;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_19
    invoke-virtual {v5, v1, v2}, LlL0;->j(Lo41;Ljava/util/ArrayList;)V

    move-object v1, v2

    :goto_e
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_5
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method
