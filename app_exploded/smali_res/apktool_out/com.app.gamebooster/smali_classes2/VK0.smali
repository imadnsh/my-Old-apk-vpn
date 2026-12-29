.class public final LVK0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LTs;

.field public final c:LYK0;


# direct methods
.method public constructor <init>(LTs;LYK0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LVK0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVK0;->b:LTs;

    iput-object p2, p0, LVK0;->c:LYK0;

    return-void
.end method

.method public constructor <init>(LYK0;LTs;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LVK0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVK0;->c:LYK0;

    iput-object p2, p0, LVK0;->b:LTs;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 29

    move-object/from16 v0, p0

    iget v1, v0, LVK0;->a:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LVK0;->b:LTs;

    iget-object v2, v1, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->x:Ly42;

    iget-object v3, v0, LVK0;->c:LYK0;

    iget-object v3, v3, LYK0;->n:Ldx;

    check-cast v2, LsC;

    invoke-virtual {v2, v3, v1}, LsC;->f(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    return-object v1

    :pswitch_0
    sget-object v6, LW81;->c:LTd;

    iget-object v1, v0, LVK0;->c:LYK0;

    iget-object v14, v1, LYK0;->o:LnF1;

    iget-object v15, v1, LlL0;->b:LTs;

    iget-object v2, v1, LYK0;->n:Ldx;

    iget-object v3, v14, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v3

    const-string v4, "getDeclaredConstructors(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object v3

    sget-object v4, LiF1;->b:LiF1;

    new-instance v5, LU70;

    const/4 v7, 0x0

    invoke-direct {v5, v3, v7, v4}, LU70;-><init>(LpQ1;ZLkotlin/jvm/functions/Function1;)V

    sget-object v3, LjF1;->b:LjF1;

    invoke-static {v5, v3}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v3

    invoke-static {v3}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v8, 0x1

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LqF1;

    invoke-static {v15, v5}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v9

    iget-object v10, v15, LTs;->b:Ljava/lang/Object;

    check-cast v10, LsA0;

    iget-object v11, v10, LsA0;->j:LU81;

    invoke-virtual {v11, v5}, LU81;->m(LlA0;)LsK1;

    move-result-object v11

    invoke-static {v2, v9, v7, v11}, LeA0;->Y0(Ldx;LUd;ZLsK1;)LeA0;

    move-result-object v9

    invoke-interface {v2}, Ldx;->i()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v11

    iget-object v12, v15, LTs;->d:Ljava/lang/Object;

    new-instance v13, LCK0;

    invoke-direct {v13, v15, v9, v5, v11}, LCK0;-><init>(LTs;LnM;LQA0;I)V

    new-instance v11, LTs;

    invoke-direct {v11, v10, v13, v12}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    iget-object v10, v5, LqF1;->a:Ljava/lang/reflect/Constructor;

    invoke-virtual {v10}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v12

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    array-length v13, v12

    if-nez v13, :cond_0

    sget-object v8, Ls00;->a:Ls00;

    goto :goto_1

    :cond_0
    invoke-virtual {v10}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v16

    if-eqz v16, :cond_1

    invoke-virtual {v13}, Ljava/lang/Class;->getModifiers()I

    move-result v13

    invoke-static {v13}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v13

    if-nez v13, :cond_1

    array-length v13, v12

    invoke-static {v12, v8, v13}, Lli;->o0([Ljava/lang/Object;II)[Ljava/lang/Object;

    move-result-object v8

    move-object v12, v8

    check-cast v12, [Ljava/lang/reflect/Type;

    :cond_1
    invoke-virtual {v10}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    move-result-object v8

    array-length v13, v8

    array-length v7, v12

    if-lt v13, v7, :cond_4

    array-length v7, v8

    array-length v13, v12

    if-le v7, v13, :cond_2

    array-length v7, v8

    array-length v13, v12

    sub-int/2addr v7, v13

    array-length v13, v8

    invoke-static {v8, v7, v13}, Lli;->o0([Ljava/lang/Object;II)[Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, [[Ljava/lang/annotation/Annotation;

    :cond_2
    invoke-virtual {v10}, Ljava/lang/reflect/Constructor;->isVarArgs()Z

    move-result v7

    invoke-virtual {v5, v12, v8, v7}, LvF1;->d([Ljava/lang/reflect/Type;[[Ljava/lang/annotation/Annotation;Z)Ljava/util/ArrayList;

    move-result-object v8

    :goto_1
    invoke-static {v11, v9, v8}, LlL0;->u(LTs;LYe0;Ljava/util/List;)LOp;

    move-result-object v7

    invoke-interface {v2}, Ldx;->i()Ljava/util/List;

    move-result-object v8

    const-string v10, "getDeclaredTypeParameters(...)"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/util/Collection;

    invoke-virtual {v5}, LqF1;->getTypeParameters()Ljava/util/ArrayList;

    move-result-object v10

    new-instance v12, Ljava/util/ArrayList;

    const/16 v13, 0xa

    invoke-static {v10, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LBF1;

    move-object/from16 v17, v1

    iget-object v1, v11, LTs;->c:Ljava/lang/Object;

    check-cast v1, LGg2;

    invoke-interface {v1, v13}, LGg2;->h(LBF1;)LEg2;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v17

    goto :goto_2

    :cond_3
    move-object/from16 v17, v1

    invoke-static {v12, v8}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    iget-object v8, v7, LOp;->c:Ljava/lang/Object;

    check-cast v8, Ljava/util/List;

    invoke-virtual {v5}, LvF1;->e()LO3;

    move-result-object v5

    invoke-static {v5}, LpY0;->K(LO3;)LJR;

    move-result-object v5

    invoke-virtual {v9, v8, v5, v1}, LYw;->W0(Ljava/util/List;LJR;Ljava/util/List;)V

    const/4 v1, 0x0

    invoke-virtual {v9, v1}, LeA0;->P0(Z)V

    iget-boolean v1, v7, LOp;->b:Z

    invoke-virtual {v9, v1}, LeA0;->Q0(Z)V

    invoke-interface {v2}, Ldx;->h()LKU1;

    move-result-object v1

    invoke-virtual {v9, v1}, LYe0;->R0(LKU1;)V

    iget-object v1, v11, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->g:LeZ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v17

    const/4 v7, 0x0

    goto/16 :goto_0

    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Illegal generic signature: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    move-object/from16 v17, v1

    invoke-virtual {v14}, LnF1;->g()Z

    move-result v1

    iget-object v3, v14, LnF1;->a:Ljava/lang/Class;

    const-string v5, "PROTECTED_AND_PACKAGE"

    const-string v7, "getVisibility(...)"

    const/4 v9, 0x6

    iget-object v10, v0, LVK0;->b:LTs;

    const/4 v11, 0x0

    if-eqz v1, :cond_b

    iget-object v1, v15, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->j:LU81;

    invoke-virtual {v1, v14}, LU81;->m(LlA0;)LsK1;

    move-result-object v1

    invoke-static {v2, v6, v8, v1}, LeA0;->Y0(Ldx;LUd;ZLsK1;)LeA0;

    move-result-object v1

    invoke-virtual {v14}, LnF1;->f()Ljava/util/ArrayList;

    move-result-object v12

    new-instance v13, Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v8

    invoke-direct {v13, v8}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v8, LSg2;->b:LSg2;

    const/4 v0, 0x0

    invoke-static {v8, v0, v11, v9}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v8

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v16

    move-object v12, v5

    move v5, v0

    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_6

    add-int/lit8 v19, v5, 0x1

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v0, v20

    check-cast v0, LzF1;

    iget-object v9, v15, LTs;->e:Ljava/lang/Object;

    check-cast v9, LjU;

    invoke-virtual {v0}, LzF1;->f()LMA0;

    move-result-object v11

    invoke-virtual {v9, v11, v8}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v9

    move-object v11, v2

    new-instance v2, LMl2;

    move-object/from16 v22, v7

    invoke-virtual {v0}, LvF1;->c()Lo41;

    move-result-object v7

    move-object/from16 v23, v1

    iget-object v1, v15, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->j:LU81;

    invoke-virtual {v1, v0}, LU81;->m(LlA0;)LsK1;

    move-result-object v0

    move-object v1, v4

    const/4 v4, 0x0

    move-object/from16 v24, v8

    move-object v8, v9

    const/4 v9, 0x0

    move-object/from16 v25, v10

    const/4 v10, 0x0

    move-object/from16 v26, v11

    const/4 v11, 0x0

    move-object/from16 v27, v12

    const/4 v12, 0x0

    move-object/from16 v18, v13

    move-object v13, v0

    move-object/from16 v0, v18

    move-object/from16 v18, v3

    move-object/from16 v20, v14

    move-object/from16 v21, v15

    move-object/from16 v15, v22

    move-object/from16 v3, v23

    move-object/from16 v28, v25

    move-object/from16 v14, v27

    invoke-direct/range {v2 .. v13}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v13, v0

    move-object v4, v1

    move-object v1, v3

    move-object v12, v14

    move-object v7, v15

    move-object/from16 v3, v18

    move/from16 v5, v19

    move-object/from16 v14, v20

    move-object/from16 v15, v21

    move-object/from16 v8, v24

    move-object/from16 v2, v26

    move-object/from16 v10, v28

    const/4 v0, 0x0

    const/4 v9, 0x6

    const/4 v11, 0x0

    goto :goto_3

    :cond_6
    move-object/from16 v26, v2

    move-object/from16 v18, v3

    move-object/from16 v28, v10

    move-object/from16 v20, v14

    move-object/from16 v21, v15

    move v2, v0

    move-object v3, v1

    move-object v1, v4

    move-object v15, v7

    move-object v14, v12

    move-object v0, v13

    invoke-virtual {v3, v2}, LeA0;->Q0(Z)V

    invoke-interface/range {v26 .. v26}, Ldx;->getVisibility()LJR;

    move-result-object v4

    invoke-static {v4, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, LkA0;->b:LJR;

    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    sget-object v4, LkA0;->c:LJR;

    invoke-static {v4, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_7
    invoke-virtual {v3, v0, v4}, LYw;->V0(Ljava/util/List;LJR;)V

    invoke-virtual {v3, v2}, LeA0;->P0(Z)V

    invoke-interface/range {v26 .. v26}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-virtual {v3, v0}, LYe0;->R0(LKU1;)V

    const/4 v0, 0x2

    invoke-static {v3, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYw;

    invoke-static {v5, v0}, La61;->x(LWe0;I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    move-object/from16 v0, v28

    goto :goto_5

    :cond_a
    :goto_4
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, v28

    iget-object v2, v0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->g:LeZ;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_5

    :cond_b
    move-object/from16 v26, v2

    move-object/from16 v18, v3

    move-object v1, v4

    move-object v0, v10

    move-object/from16 v20, v14

    move-object/from16 v21, v15

    move-object v14, v5

    move-object v15, v7

    :goto_5
    iget-object v2, v0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->x:Ly42;

    check-cast v2, LsC;

    move-object/from16 v3, v26

    invoke-virtual {v2, v3, v1, v0}, LsC;->a(Ldx;Ljava/util/ArrayList;LTs;)V

    iget-object v2, v0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->r:LTk1;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_15

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Class;->isAnnotation()Z

    move-result v1

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Class;->isInterface()Z

    if-nez v1, :cond_c

    const/4 v11, 0x0

    goto/16 :goto_e

    :cond_c
    move-object/from16 v4, v21

    iget-object v5, v4, LTs;->b:Ljava/lang/Object;

    check-cast v5, LsA0;

    iget-object v7, v4, LTs;->e:Ljava/lang/Object;

    check-cast v7, LjU;

    iget-object v5, v5, LsA0;->j:LU81;

    move-object/from16 v8, v20

    invoke-virtual {v5, v8}, LU81;->m(LlA0;)LsK1;

    move-result-object v5

    const/4 v9, 0x1

    invoke-static {v3, v6, v9, v5}, LeA0;->Y0(Ldx;LUd;ZLsK1;)LeA0;

    move-result-object v5

    if-eqz v1, :cond_13

    invoke-virtual {v8}, LnF1;->d()Ljava/util/Collection;

    move-result-object v1

    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v6

    invoke-direct {v8, v6}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v6, LSg2;->b:LSg2;

    const/4 v10, 0x6

    const/4 v11, 0x0

    invoke-static {v6, v9, v11, v10}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v6

    check-cast v1, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v16, v13

    check-cast v16, LwF1;

    invoke-virtual/range {v16 .. v16}, LvF1;->c()Lo41;

    move-result-object v11

    sget-object v9, LKC0;->b:Lo41;

    invoke-static {v11, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_d
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_7
    const/4 v9, 0x1

    const/4 v11, 0x0

    goto :goto_6

    :cond_e
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    invoke-static {v10}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    move-object v11, v1

    check-cast v11, LwF1;

    if-eqz v11, :cond_10

    invoke-virtual {v11}, LwF1;->f()LAF1;

    move-result-object v1

    instance-of v9, v1, LhF1;

    if-eqz v9, :cond_f

    new-instance v9, Lkotlin/Pair;

    check-cast v1, LhF1;

    const/4 v10, 0x1

    invoke-virtual {v7, v1, v6, v10}, LjU;->x(LhF1;LOA0;Z)Llk2;

    move-result-object v13

    iget-object v1, v1, LhF1;->b:LAF1;

    invoke-virtual {v7, v1, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v1

    invoke-direct {v9, v13, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_8

    :cond_f
    const/4 v10, 0x1

    new-instance v9, Lkotlin/Pair;

    invoke-virtual {v7, v1, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v1

    const/4 v13, 0x0

    invoke-direct {v9, v1, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_8
    iget-object v1, v9, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LtI0;

    iget-object v9, v9, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v13, v9

    check-cast v13, LtI0;

    move/from16 v18, v10

    const/4 v10, 0x0

    move-object/from16 v26, v3

    move-object v9, v5

    move-object v5, v12

    move/from16 v3, v18

    move-object v12, v1

    move-object v1, v7

    move-object/from16 v7, v17

    invoke-virtual/range {v7 .. v13}, LYK0;->v(Ljava/util/ArrayList;LeA0;ILwF1;LtI0;LtI0;)V

    goto :goto_9

    :cond_10
    move-object/from16 v26, v3

    move-object v9, v5

    move-object v1, v7

    move-object v5, v12

    move-object/from16 v7, v17

    const/4 v3, 0x1

    :goto_9
    if-eqz v11, :cond_11

    move/from16 v16, v3

    goto :goto_a

    :cond_11
    const/16 v16, 0x0

    :goto_a
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v10, 0x0

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_12

    add-int/lit8 v17, v10, 0x1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LwF1;

    invoke-virtual {v11}, LwF1;->f()LAF1;

    move-result-object v12

    invoke-virtual {v1, v12, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v12

    add-int v10, v10, v16

    const/4 v13, 0x0

    invoke-virtual/range {v7 .. v13}, LYK0;->v(Ljava/util/ArrayList;LeA0;ILwF1;LtI0;LtI0;)V

    move/from16 v10, v17

    goto :goto_b

    :cond_12
    :goto_c
    const/4 v1, 0x0

    goto :goto_d

    :cond_13
    move-object/from16 v26, v3

    move v3, v9

    move-object v9, v5

    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    goto :goto_c

    :goto_d
    invoke-virtual {v9, v1}, LeA0;->Q0(Z)V

    invoke-interface/range {v26 .. v26}, Ldx;->getVisibility()LJR;

    move-result-object v1

    invoke-static {v1, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, LkA0;->b:LJR;

    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    sget-object v1, LkA0;->c:LJR;

    invoke-static {v1, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_14
    invoke-virtual {v9, v8, v1}, LYw;->V0(Ljava/util/List;LJR;)V

    invoke-virtual {v9, v3}, LeA0;->P0(Z)V

    invoke-interface/range {v26 .. v26}, Ldx;->h()LKU1;

    move-result-object v1

    invoke-virtual {v9, v1}, LYe0;->R0(LKU1;)V

    iget-object v1, v4, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->g:LeZ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v11, v9

    :goto_e
    invoke-static {v11}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Ljava/util/Collection;

    goto :goto_f

    :cond_15
    move-object v4, v1

    :goto_f
    invoke-virtual {v2, v0, v4}, LTk1;->f(LTs;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
