.class public final Ln2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Ln2;->a:I

    iput-object p2, p0, Ln2;->b:Ljava/lang/Object;

    iput-object p3, p0, Ln2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LoM;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Ln2;->a:I

    iput-object p1, p0, Ln2;->c:Ljava/lang/Object;

    iput-object p2, p0, Ln2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 37

    move-object/from16 v0, p0

    iget v1, v0, Ln2;->a:I

    const-string v2, "additionalAnnotations"

    const-string v3, "<this>"

    const-string v4, "getContainingDeclaration(...)"

    const/4 v5, 0x2

    sget-object v6, Ls00;->a:Ls00;

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/16 v9, 0xa

    const/4 v10, 0x0

    iget-object v11, v0, Ln2;->b:Ljava/lang/Object;

    iget-object v12, v0, Ln2;->c:Ljava/lang/Object;

    packed-switch v1, :pswitch_data_0

    check-cast v11, Lrg2;

    check-cast v12, LCu1;

    iget-object v1, v11, Lrg2;->a:LBL0;

    iget-object v2, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->e:Ljava/lang/Object;

    check-cast v2, LBd;

    iget-object v1, v1, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    invoke-interface {v2, v12, v1}, LLd;->h(LCu1;Lq41;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_0
    move-object v15, v11

    check-cast v15, LZf2;

    move-object v14, v12

    check-cast v14, LYw;

    new-instance v16, LZf2;

    iget-object v12, v15, LZf2;->E:LV02;

    iget-object v13, v15, LZf2;->F:Lag2;

    move-object v1, v14

    check-cast v1, LA;

    invoke-virtual {v1}, LA;->getAnnotations()LUd;

    move-result-object v1

    move-object v2, v14

    check-cast v2, LYe0;

    invoke-virtual {v2}, LYe0;->b()I

    move-result v3

    const-string v4, "getKind(...)"

    invoke-static {v3, v4}, LxM;->w(ILjava/lang/String;)V

    iget-object v4, v15, LZf2;->F:Lag2;

    move-object v5, v4

    check-cast v5, LoM;

    invoke-virtual {v5}, LoM;->getSource()LIX1;

    move-result-object v5

    const-string v6, "getSource(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v17, v3

    move-object/from16 v18, v5

    move-object/from16 v11, v16

    move-object/from16 v16, v1

    invoke-direct/range {v11 .. v18}, LZf2;-><init>(LV02;Lag2;LYw;LYf2;LUd;ILIX1;)V

    move-object/from16 v16, v11

    sget-object v1, LZf2;->H:LTh1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v1, v4

    check-cast v1, LlS;

    invoke-virtual {v1}, LlS;->H0()Ldx;

    move-result-object v3

    if-nez v3, :cond_0

    move-object v1, v10

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LlS;->I0()LKU1;

    move-result-object v1

    invoke-static {v1}, LQg2;->d(LtI0;)LQg2;

    move-result-object v1

    :goto_0
    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    iget-object v3, v2, LYe0;->k:LhK0;

    if-eqz v3, :cond_2

    invoke-virtual {v3, v1}, LhK0;->I0(LQg2;)LhK0;

    move-result-object v10

    :cond_2
    move-object/from16 v18, v10

    invoke-virtual {v2}, LYe0;->f0()Ljava/util/List;

    move-result-object v2

    const-string v3, "getContextReceiverParameters(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v2, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LhK0;

    invoke-virtual {v5, v1}, LhK0;->I0(LQg2;)LhK0;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    check-cast v4, LlS;

    invoke-virtual {v4}, LlS;->i()Ljava/util/List;

    move-result-object v20

    invoke-virtual {v15}, LYe0;->z()Ljava/util/List;

    move-result-object v21

    iget-object v1, v15, LYe0;->h:LtI0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v23, LN01;->b:LN01;

    iget-object v2, v4, LlS;->g:LJR;

    const/16 v17, 0x0

    move-object/from16 v22, v1

    move-object/from16 v24, v2

    move-object/from16 v19, v3

    invoke-virtual/range {v16 .. v24}, LYe0;->M0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;)V

    move-object/from16 v10, v16

    :goto_2
    return-object v10

    :pswitch_1
    check-cast v11, LC81;

    check-cast v12, LzI0;

    iget-object v1, v11, LC81;->e:Ljava/lang/Object;

    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v6, v1

    :goto_3
    check-cast v6, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v6, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llk2;

    invoke-virtual {v3, v12}, Llk2;->x0(LzI0;)Llk2;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_5
    return-object v1

    :pswitch_2
    check-cast v11, LzI0;

    check-cast v12, LRM0;

    iget-object v1, v12, LRM0;->c:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LxI0;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "type"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LtI0;

    return-object v1

    :pswitch_3
    check-cast v11, LTs;

    check-cast v12, LgL0;

    iget-object v1, v11, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->b:LOw2;

    iget-object v2, v12, LgL0;->o:LaL0;

    iget-object v2, v2, LVj1;->f:LRc0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "packageFqName"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v10

    :pswitch_4
    check-cast v11, LbL0;

    check-cast v12, LxF1;

    new-instance v1, LaL0;

    iget-object v2, v11, LbL0;->a:LTs;

    invoke-direct {v1, v2, v12}, LaL0;-><init>(LTs;LxF1;)V

    return-object v1

    :pswitch_5
    check-cast v11, LBF0;

    check-cast v12, Lte0;

    iget-object v1, v11, LBF0;->a:LtI0;

    invoke-virtual {v1}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    goto/16 :goto_8

    :cond_6
    sget-object v2, LOM0;->b:LOM0;

    new-instance v3, LAF0;

    invoke-direct {v3, v11, v8}, LAF0;-><init>(LBF0;I)V

    invoke-static {v2, v3}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v2

    check-cast v1, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-static {v1, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v6, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v7, 0x1

    if-ltz v7, :cond_c

    check-cast v3, LIg2;

    invoke-virtual {v3}, LIg2;->c()Z

    move-result v9

    if-eqz v9, :cond_7

    sget-object v3, LGF0;->c:LGF0;

    goto :goto_7

    :cond_7
    new-instance v9, LBF0;

    invoke-virtual {v3}, LIg2;->b()LtI0;

    move-result-object v13

    const-string v14, "getType(...)"

    invoke-static {v13, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v12, :cond_8

    move-object v14, v10

    goto :goto_6

    :cond_8
    new-instance v14, LSY0;

    invoke-direct {v14, v11, v7, v2}, LSY0;-><init>(LBF0;ILkotlin/Lazy;)V

    :goto_6
    invoke-direct {v9, v13, v14}, LBF0;-><init>(LtI0;Lte0;)V

    invoke-virtual {v3}, LIg2;->a()LRl2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_b

    if-eq v3, v8, :cond_a

    if-ne v3, v5, :cond_9

    new-instance v3, LGF0;

    sget-object v7, LIF0;->c:LIF0;

    invoke-direct {v3, v7, v9}, LGF0;-><init>(LIF0;LzF0;)V

    goto :goto_7

    :cond_9
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_a
    new-instance v3, LGF0;

    sget-object v7, LIF0;->b:LIF0;

    invoke-direct {v3, v7, v9}, LGF0;-><init>(LIF0;LzF0;)V

    goto :goto_7

    :cond_b
    sget-object v3, LGF0;->c:LGF0;

    invoke-static {v9}, Lgw2;->I(LzF0;)LGF0;

    move-result-object v3

    :goto_7
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v7, v4

    goto :goto_5

    :cond_c
    invoke-static {}, LUv2;->p0()V

    throw v10

    :cond_d
    :goto_8
    return-object v6

    :pswitch_6
    check-cast v11, LvE0;

    check-cast v12, Ljava/lang/String;

    iget-object v1, v11, LvE0;->g:LrE0;

    iget-object v2, v11, LvE0;->h:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "signature"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "<init>"

    invoke-virtual {v12, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-virtual {v1}, LrE0;->o()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    move-object v5, v3

    check-cast v5, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_e
    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_13

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LzE;

    invoke-interface {v10}, LzE;->T()Z

    move-result v11

    if-eqz v11, :cond_10

    invoke-interface {v10}, LzE;->f()LAx;

    move-result-object v11

    invoke-static {v11, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, Lxw0;->d(LlM;)Z

    move-result v11

    if-eqz v11, :cond_10

    invoke-static {v10}, LtK1;->c(LWe0;)LR81;

    move-result-object v11

    invoke-virtual {v11}, LR81;->j()Ljava/lang/String;

    move-result-object v11

    const-string v13, "constructor-impl"

    invoke-static {v11, v13, v7}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v13

    if-eqz v13, :cond_f

    const-string v13, ")V"

    invoke-static {v11, v13, v7}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v13

    if-eqz v13, :cond_f

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "V"

    invoke-static {v11, v14}, Lx12;->S0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v10}, LzE;->f()LAx;

    move-result-object v10

    invoke-static {v10, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10}, LIR;->f(Lzx;)Lkx;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10}, Lkx;->b()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lox;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_a

    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid signature of "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_10
    invoke-static {v10}, LtK1;->c(LWe0;)LR81;

    move-result-object v10

    invoke-virtual {v10}, LR81;->j()Ljava/lang/String;

    move-result-object v10

    :goto_a
    invoke-static {v10, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_9

    :cond_11
    invoke-static {v12}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v3

    invoke-virtual {v1, v3}, LrE0;->p(Lo41;)Ljava/util/Collection;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_12
    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LWe0;

    invoke-static {v7}, LtK1;->c(LWe0;)LR81;

    move-result-object v7

    invoke-virtual {v7}, LR81;->j()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_13
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v8, :cond_15

    move-object v13, v3

    check-cast v13, Ljava/lang/Iterable;

    sget-object v17, LC10;->l:LC10;

    const/16 v18, 0x1e

    const-string v14, "\n"

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v3

    new-instance v4, LpI0;

    const-string v5, "\' (JVM signature: "

    const-string v6, ") not resolved in "

    const-string v7, "Function \'"

    invoke-static {v7, v12, v5, v2, v6}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x3a

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    const-string v1, " no members found"

    goto :goto_c

    :cond_14
    const-string v1, "\n"

    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_c
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v4, v1}, LpI0;-><init>(Ljava/lang/String;)V

    throw v4

    :cond_15
    invoke-static {v6}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWe0;

    return-object v1

    :pswitch_7
    check-cast v11, LUK0;

    check-cast v12, Ldx;

    new-instance v1, LUK0;

    iget-object v2, v11, LUK0;->j:LTs;

    iget-object v3, v2, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    new-instance v13, LsA0;

    iget-object v14, v3, LsA0;->a:LV02;

    iget-object v15, v3, LsA0;->b:LOw2;

    iget-object v5, v3, LsA0;->c:Lty2;

    iget-object v6, v3, LsA0;->d:LbS;

    iget-object v7, v3, LsA0;->e:Lbz2;

    iget-object v8, v3, LsA0;->f:LO10;

    iget-object v9, v3, LsA0;->h:LwN;

    iget-object v10, v3, LsA0;->i:LTk1;

    move-object/from16 v16, v5

    iget-object v5, v3, LsA0;->j:LU81;

    move-object/from16 v22, v5

    iget-object v5, v3, LsA0;->k:LQU1;

    move-object/from16 v23, v5

    iget-object v5, v3, LsA0;->l:LyV0;

    move-object/from16 v24, v5

    iget-object v5, v3, LsA0;->m:LV81;

    move-object/from16 v25, v5

    iget-object v5, v3, LsA0;->n:LyV0;

    move-object/from16 v26, v5

    iget-object v5, v3, LsA0;->o:Ls11;

    move-object/from16 v27, v5

    iget-object v5, v3, LsA0;->p:LQF1;

    move-object/from16 v28, v5

    iget-object v5, v3, LsA0;->q:LOd;

    move-object/from16 v29, v5

    iget-object v5, v3, LsA0;->r:LTk1;

    move-object/from16 v30, v5

    iget-object v5, v3, LsA0;->s:LTA1;

    move-object/from16 v31, v5

    iget-object v5, v3, LsA0;->t:LyV0;

    move-object/from16 v32, v5

    iget-object v5, v3, LsA0;->u:LK81;

    move-object/from16 v33, v5

    iget-object v5, v3, LsA0;->v:LiV1;

    iget-object v3, v3, LsA0;->w:LW81;

    move-object/from16 v35, v3

    move-object/from16 v34, v5

    move-object/from16 v17, v6

    move-object/from16 v18, v7

    move-object/from16 v19, v8

    move-object/from16 v20, v9

    move-object/from16 v21, v10

    invoke-direct/range {v13 .. v35}, LsA0;-><init>(LV02;LOw2;Lty2;LbS;Lbz2;LO10;LwN;LTk1;LU81;LQU1;LyV0;LV81;LyV0;Ls11;LQF1;LOd;LTk1;LTA1;LyV0;LK81;LiV1;LW81;)V

    new-instance v3, LTs;

    iget-object v5, v2, LTs;->c:Ljava/lang/Object;

    check-cast v5, LGg2;

    iget-object v2, v2, LTs;->d:Ljava/lang/Object;

    invoke-direct {v3, v13, v5, v2}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    invoke-virtual {v11}, Lex;->f()LlM;

    move-result-object v2

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v11, LUK0;->h:LnF1;

    invoke-direct {v1, v3, v2, v4, v12}, LUK0;-><init>(LTs;LlM;LnF1;Ldx;)V

    return-object v1

    :pswitch_8
    check-cast v11, LTC0;

    check-cast v12, LyR0;

    invoke-virtual {v11}, LTC0;->c()LPC0;

    move-result-object v1

    iget-object v1, v1, LPC0;->a:Lt11;

    sget-object v2, LMC0;->d:LY81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LMC0;->h:Lkx;

    new-instance v3, LTs;

    invoke-virtual {v11}, LTC0;->c()LPC0;

    move-result-object v4

    iget-object v4, v4, LPC0;->a:Lt11;

    invoke-direct {v3, v12, v4}, LTs;-><init>(LyR0;Ls11;)V

    invoke-static {v1, v2, v3}, Lqh2;->K(Ls11;Lkx;LTs;)Ldx;

    move-result-object v1

    invoke-interface {v1}, Ldx;->h()LKU1;

    move-result-object v1

    return-object v1

    :pswitch_9
    check-cast v11, LQC0;

    check-cast v12, LyR0;

    new-instance v1, LTC0;

    invoke-virtual {v11}, LhI0;->l()Lt11;

    move-result-object v2

    const-string v3, "getBuiltInsModule(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Li2;

    const/16 v4, 0x13

    invoke-direct {v3, v11, v4}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v1, v2, v12, v3}, LTC0;-><init>(Lt11;LyR0;Li2;)V

    return-object v1

    :pswitch_a
    check-cast v11, LMC0;

    move-object v7, v12

    check-cast v7, LyR0;

    new-instance v1, Lgx;

    iget-object v2, v11, LMC0;->b:Lkotlin/jvm/functions/Function1;

    iget-object v3, v11, LMC0;->a:Lt11;

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LlM;

    sget-object v4, LMC0;->g:Lo41;

    move-object v5, v4

    sget-object v4, LN01;->e:LN01;

    move-object v6, v5

    sget-object v5, Lmx;->b:Lmx;

    iget-object v3, v3, Lt11;->e:LhI0;

    invoke-virtual {v3}, LhI0;->e()LKU1;

    move-result-object v3

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    move-object/from16 v36, v6

    move-object v6, v3

    move-object/from16 v3, v36

    invoke-direct/range {v1 .. v7}, Lgx;-><init>(LlM;Lo41;LN01;Lmx;Ljava/util/Collection;LV02;)V

    new-instance v2, LPy;

    invoke-direct {v2, v7, v1}, LFg0;-><init>(LyR0;LO;)V

    sget-object v3, Ly00;->a:Ly00;

    invoke-virtual {v1, v2, v3, v10}, Lgx;->l0(LaZ0;Ljava/util/Set;LYw;)V

    return-object v1

    :pswitch_b
    check-cast v11, LTs;

    check-cast v12, LZz0;

    iget-object v1, v11, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->o:Ls11;

    invoke-interface {v1}, Ls11;->e()LhI0;

    move-result-object v1

    iget-object v2, v12, LZz0;->a:LRc0;

    invoke-virtual {v1, v2}, LhI0;->j(LRc0;)Ldx;

    move-result-object v1

    invoke-interface {v1}, Ldx;->h()LKU1;

    move-result-object v1

    const-string v2, "getDefaultType(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :pswitch_c
    new-instance v1, LxW1;

    invoke-direct {v1}, LxW1;-><init>()V

    check-cast v12, LYe0;

    invoke-virtual {v12}, LYe0;->g()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LWe0;

    move-object v4, v11

    check-cast v4, LQg2;

    invoke-interface {v3, v4}, LWe0;->c(LQg2;)LWe0;

    move-result-object v3

    invoke-virtual {v1, v3}, LxW1;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_16
    return-object v1

    :pswitch_d
    check-cast v11, LXR;

    check-cast v12, Lfu1;

    iget-object v1, v11, LXR;->l:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->e:Ljava/lang/Object;

    check-cast v1, LBd;

    iget-object v2, v11, LXR;->u:LRu1;

    invoke-interface {v1, v2, v12}, LLd;->c(LG;Lfu1;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_e
    check-cast v11, LTs;

    check-cast v12, LUd;

    invoke-static {v11, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v11, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->q:LOd;

    iget-object v2, v11, LTs;->d:Ljava/lang/Object;

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSA0;

    invoke-virtual {v1, v2, v12}, LOd;->b(LSA0;LUd;)LSA0;

    move-result-object v1

    return-object v1

    :pswitch_f
    check-cast v11, LTs;

    check-cast v12, Lpx;

    invoke-interface {v12}, Lrd;->getAnnotations()LUd;

    move-result-object v1

    invoke-static {v11, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v11, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v2, v2, LsA0;->q:LOd;

    iget-object v3, v11, LTs;->d:Ljava/lang/Object;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSA0;

    invoke-virtual {v2, v3, v1}, LOd;->b(LSA0;LUd;)LSA0;

    move-result-object v1

    return-object v1

    :pswitch_10
    check-cast v11, Ljava/lang/Class;

    check-cast v12, Ljava/util/Map;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v1, 0x40

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v12}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    sget-object v6, LHd;->b:LHd;

    const/16 v7, 0x30

    const-string v3, ", "

    const-string v4, "("

    const-string v5, ")"

    invoke-static/range {v1 .. v7}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_11
    sget-object v1, Ldg2;->b:LhJ1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ldg2;->c:Ldg2;

    check-cast v12, Lp2;

    invoke-virtual {v12}, Lp2;->o()Lig2;

    move-result-object v2

    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    new-instance v4, LDM0;

    new-instance v6, Li2;

    invoke-direct {v6, v0, v5}, Li2;-><init>(Ljava/lang/Object;I)V

    sget-object v5, LyR0;->e:LpR0;

    const-string v8, "NO_LOCKS"

    invoke-static {v5, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5, v6}, LDM0;-><init>(LV02;Lte0;)V

    invoke-static {v4, v1, v2, v3, v7}, Lje0;->R(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
