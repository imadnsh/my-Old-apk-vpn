.class public LZi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lpy1;
.implements LfE1;
.implements Lt41;
.implements LW01;
.implements Lom2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LZi1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 3

    new-instance v0, Ls12;

    const-class v1, Landroid/net/Uri;

    const-class v2, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {p1, v1, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ls12;-><init>(LV01;I)V

    return-object v0
.end method

.method public c(LUd;LUd;)V
    .locals 2

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LId;

    invoke-interface {v1}, LId;->b()LRc0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LId;

    invoke-interface {p2}, LId;->b()LRc0;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-void
.end method

.method public d(LRQ1;Ldg2;ZIZ)LKU1;
    .locals 8

    new-instance v0, LIZ1;

    sget-object v1, LRl2;->c:LRl2;

    iget-object v2, p1, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Lag2;

    move-object v3, v2

    check-cast v3, LlS;

    invoke-virtual {v3}, LlS;->J0()LKU1;

    move-result-object v3

    invoke-direct {v0, v3, v1}, LIZ1;-><init>(LtI0;LRl2;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1, p4}, LZi1;->e(LIg2;LRQ1;LEg2;I)LIg2;

    move-result-object p4

    invoke-virtual {p4}, LIg2;->b()LtI0;

    move-result-object v0

    const-string v3, "getType(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, Lpe0;->C(LtI0;)Z

    move-result v3

    if-eqz v3, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p4}, LIg2;->a()LRl2;

    invoke-virtual {v0}, LtI0;->getAnnotations()LUd;

    move-result-object p4

    invoke-static {p2}, LYd;->a(Ldg2;)LUd;

    move-result-object v3

    invoke-virtual {p0, p4, v3}, LZi1;->c(LUd;LUd;)V

    invoke-static {v0}, Lpe0;->C(LtI0;)Z

    move-result p4

    if-eqz p4, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-static {v0}, Lpe0;->C(LtI0;)Z

    move-result p4

    if-eqz p4, :cond_2

    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object p4

    goto/16 :goto_3

    :cond_2
    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object p4

    sget-object v3, Ldg2;->b:LhJ1;

    const-string v4, "other"

    invoke-static {p4, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lej;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {p4}, Lej;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_3

    move-object p4, p2

    goto/16 :goto_3

    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iget-object v3, v3, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    const-string v5, "<get-values>(...)"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    iget-object v6, p2, Lej;->a:Lai;

    invoke-virtual {v6, v5}, Lai;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LXd;

    iget-object v7, p4, Lej;->a:Lai;

    invoke-virtual {v7, v5}, Lai;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LXd;

    if-nez v6, :cond_6

    if-eqz v5, :cond_5

    if-nez v6, :cond_4

    goto :goto_2

    :cond_4
    new-instance v7, LXd;

    iget-object v5, v5, LXd;->a:LUd;

    iget-object v6, v6, LXd;->a:LUd;

    invoke-static {v5, v6}, LHP;->r(LUd;LUd;)LUd;

    move-result-object v5

    invoke-direct {v7, v5}, LXd;-><init>(LUd;)V

    move-object v5, v7

    goto :goto_2

    :cond_5
    move-object v5, v1

    goto :goto_2

    :cond_6
    if-nez v5, :cond_7

    goto :goto_1

    :cond_7
    new-instance v7, LXd;

    iget-object v6, v6, LXd;->a:LUd;

    iget-object v5, v5, LXd;->a:LUd;

    invoke-static {v6, v5}, LHP;->r(LUd;LUd;)LUd;

    move-result-object v5

    invoke-direct {v7, v5}, LXd;-><init>(LUd;)V

    move-object v6, v7

    :goto_1
    move-object v5, v6

    :goto_2
    invoke-static {v4, v5}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    goto :goto_0

    :cond_8
    invoke-static {v4}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object p4

    :goto_3
    const/4 v3, 0x1

    invoke-static {v0, v1, p4, v3}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v0

    :goto_4
    invoke-static {v0, p3}, LUg2;->i(LKU1;Z)LKU1;

    move-result-object p4

    if-eqz p5, :cond_9

    check-cast v2, LlS;

    iget-object p5, v2, LlS;->i:Lj2;

    const-string v0, "getTypeConstructor(...)"

    invoke-static {p5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LRQ1;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    sget-object v0, LZY0;->b:LZY0;

    invoke-static {v0, p2, p5, p1, p3}, Lje0;->R(LaZ0;Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object p1

    invoke-static {p4, p1}, LU51;->N(LKU1;LKU1;)LKU1;

    move-result-object p1

    return-object p1

    :cond_9
    return-object p4
.end method

.method public e(LIg2;LRQ1;LEg2;I)LIg2;
    .locals 13

    move/from16 v7, p4

    iget-object v1, p2, LRQ1;->b:Ljava/lang/Object;

    check-cast v1, Lag2;

    const/16 v2, 0x64

    if-gt v7, v2, :cond_1e

    invoke-virtual {p1}, LIg2;->c()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static/range {p3 .. p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static/range {p3 .. p3}, LUg2;->j(LEg2;)LIZ1;

    move-result-object v1

    return-object v1

    :cond_0
    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object v2

    const-string v3, "getType(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v4

    const-string v5, "constructor"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v4}, Lig2;->c()Lzx;

    move-result-object v4

    instance-of v5, v4, LEg2;

    const/4 v8, 0x0

    if-eqz v5, :cond_1

    iget-object v5, p2, LRQ1;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/Map;

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIg2;

    goto :goto_0

    :cond_1
    move-object v4, v8

    :goto_0
    if-nez v4, :cond_c

    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    invoke-static {v1}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v9

    invoke-static {v9}, Lpe0;->C(LtI0;)Z

    move-result v1

    if-nez v1, :cond_b

    sget-object v1, LOF1;->y:LOF1;

    invoke-static {v9, v1, v8}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_3

    :cond_2
    invoke-virtual {v9}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v2

    invoke-interface {v1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    invoke-virtual {v9}, LtI0;->l0()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    instance-of v4, v2, LEg2;

    if-eqz v4, :cond_3

    goto/16 :goto_3

    :cond_3
    instance-of v4, v2, Lag2;

    const/4 v5, 0x0

    if-eqz v4, :cond_7

    check-cast v2, Lag2;

    invoke-virtual {p2, v2}, LRQ1;->m(Lag2;)Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v1, LIZ1;

    sget-object v3, LRl2;->c:LRl2;

    sget-object v4, LW10;->f:LW10;

    check-cast v2, LmM;

    invoke-virtual {v2}, LmM;->getName()Lo41;

    move-result-object v2

    iget-object v2, v2, Lo41;->a:Ljava/lang/String;

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v2

    invoke-direct {v1, v2, v3}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v1

    :cond_4
    invoke-virtual {v9}, LtI0;->l0()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-static {v3, v10}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v4, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v11, v5, 0x1

    if-ltz v5, :cond_5

    check-cast v10, LIg2;

    invoke-interface {v1}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEg2;

    add-int/lit8 v12, v7, 0x1

    invoke-virtual {p0, v10, p2, v5, v12}, LZi1;->e(LIg2;LRQ1;LEg2;I)LIg2;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v5, v11

    goto :goto_1

    :cond_5
    invoke-static {}, LUv2;->p0()V

    throw v8

    :cond_6
    invoke-static {p2, v2, v4}, La61;->D(LRQ1;Lag2;Ljava/util/List;)LRQ1;

    move-result-object v1

    invoke-virtual {v9}, LtI0;->o0()Ldg2;

    move-result-object v2

    invoke-virtual {v9}, LtI0;->t0()Z

    move-result v3

    add-int/lit8 v4, v7, 0x1

    const/4 v5, 0x0

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, LZi1;->d(LRQ1;Ldg2;ZIZ)LKU1;

    move-result-object v1

    invoke-virtual {p0, v9, p2, v7}, LZi1;->g(LKU1;LRQ1;I)LKU1;

    move-result-object v2

    invoke-static {v1, v2}, LU51;->N(LKU1;LKU1;)LKU1;

    move-result-object v1

    new-instance v2, LIZ1;

    invoke-virtual {p1}, LIg2;->a()LRl2;

    move-result-object v3

    invoke-direct {v2, v1, v3}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v2

    :cond_7
    invoke-virtual {p0, v9, p2, v7}, LZi1;->g(LKU1;LRQ1;I)LKU1;

    move-result-object v1

    invoke-static {v1}, LQg2;->d(LtI0;)LQg2;

    invoke-virtual {v1}, LtI0;->l0()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v6, v5, 0x1

    if-ltz v5, :cond_9

    check-cast v4, LIg2;

    invoke-virtual {v4}, LIg2;->c()Z

    move-result v7

    if-nez v7, :cond_8

    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v7, LOF1;->x:LOF1;

    invoke-static {v4, v7, v8}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v4

    if-nez v4, :cond_8

    invoke-virtual {v9}, LtI0;->l0()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIg2;

    invoke-virtual {v9}, LtI0;->r0()Lig2;

    move-result-object v4

    invoke-interface {v4}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEg2;

    :cond_8
    move v5, v6

    goto :goto_2

    :cond_9
    invoke-static {}, LUv2;->p0()V

    throw v8

    :cond_a
    new-instance v2, LIZ1;

    invoke-virtual {p1}, LIg2;->a()LRl2;

    move-result-object v3

    invoke-direct {v2, v1, v3}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v2

    :cond_b
    :goto_3
    return-object p1

    :cond_c
    invoke-virtual {v4}, LIg2;->c()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-static/range {p3 .. p3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static/range {p3 .. p3}, LUg2;->j(LEg2;)LIZ1;

    move-result-object v1

    return-object v1

    :cond_d
    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v3

    invoke-virtual {v3}, LtI0;->v0()Llk2;

    move-result-object v3

    invoke-virtual {v4}, LIg2;->a()LRl2;

    move-result-object v4

    const-string v5, "getProjectionKind(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LIg2;->a()LRl2;

    move-result-object v6

    invoke-static {v6, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "typeAlias"

    if-ne v6, v4, :cond_e

    goto :goto_4

    :cond_e
    sget-object v7, LRl2;->c:LRl2;

    if-ne v6, v7, :cond_f

    goto :goto_4

    :cond_f
    if-ne v4, v7, :cond_10

    move-object v4, v6

    goto :goto_4

    :cond_10
    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_4
    if-eqz p3, :cond_11

    invoke-interface/range {p3 .. p3}, LEg2;->s()LRl2;

    move-result-object v6

    if-nez v6, :cond_12

    :cond_11
    sget-object v6, LRl2;->c:LRl2;

    :cond_12
    if-ne v6, v4, :cond_13

    goto :goto_5

    :cond_13
    sget-object v7, LRl2;->c:LRl2;

    if-ne v6, v7, :cond_14

    goto :goto_5

    :cond_14
    if-ne v4, v7, :cond_15

    move-object v4, v7

    goto :goto_5

    :cond_15
    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_5
    invoke-virtual {v2}, LtI0;->getAnnotations()LUd;

    move-result-object v1

    invoke-virtual {v3}, LtI0;->getAnnotations()LUd;

    move-result-object v5

    invoke-virtual {p0, v1, v5}, LZi1;->c(LUd;LUd;)V

    invoke-static {v3}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v1

    invoke-virtual {v2}, LtI0;->t0()Z

    move-result v3

    invoke-static {v1, v3}, LUg2;->i(LKU1;Z)LKU1;

    move-result-object v1

    invoke-virtual {v2}, LtI0;->o0()Ldg2;

    move-result-object v2

    invoke-static {v1}, Lpe0;->C(LtI0;)Z

    move-result v3

    if-eqz v3, :cond_16

    goto/16 :goto_a

    :cond_16
    invoke-static {v1}, Lpe0;->C(LtI0;)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v1}, LtI0;->o0()Ldg2;

    move-result-object v2

    goto/16 :goto_9

    :cond_17
    invoke-virtual {v1}, LtI0;->o0()Ldg2;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Ldg2;->b:LhJ1;

    const-string v6, "other"

    invoke-static {v3, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lej;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_18

    invoke-virtual {v3}, Lej;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_18

    goto/16 :goto_9

    :cond_18
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iget-object v5, v5, LhJ1;->a:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    const-string v7, "<get-values>(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    iget-object v9, v2, Lej;->a:Lai;

    invoke-virtual {v9, v7}, Lai;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LXd;

    iget-object v10, v3, Lej;->a:Lai;

    invoke-virtual {v10, v7}, Lai;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LXd;

    if-nez v9, :cond_1b

    if-eqz v7, :cond_1a

    if-nez v9, :cond_19

    goto :goto_8

    :cond_19
    new-instance v10, LXd;

    iget-object v7, v7, LXd;->a:LUd;

    iget-object v9, v9, LXd;->a:LUd;

    invoke-static {v7, v9}, LHP;->r(LUd;LUd;)LUd;

    move-result-object v7

    invoke-direct {v10, v7}, LXd;-><init>(LUd;)V

    move-object v7, v10

    goto :goto_8

    :cond_1a
    move-object v7, v8

    goto :goto_8

    :cond_1b
    if-nez v7, :cond_1c

    goto :goto_7

    :cond_1c
    new-instance v10, LXd;

    iget-object v9, v9, LXd;->a:LUd;

    iget-object v7, v7, LXd;->a:LUd;

    invoke-static {v9, v7}, LHP;->r(LUd;LUd;)LUd;

    move-result-object v7

    invoke-direct {v10, v7}, LXd;-><init>(LUd;)V

    move-object v9, v10

    :goto_7
    move-object v7, v9

    :goto_8
    invoke-static {v6, v7}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    goto :goto_6

    :cond_1d
    invoke-static {v6}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object v2

    :goto_9
    const/4 v3, 0x1

    invoke-static {v1, v8, v2, v3}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v1

    :goto_a
    new-instance v2, LIZ1;

    invoke-direct {v2, v1, v4}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v2

    :cond_1e
    new-instance v2, Ljava/lang/AssertionError;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Too deep recursion while expanding type alias "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v1, LmM;

    invoke-virtual {v1}, LmM;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v2
.end method

.method public f(Lxq1;II)V
    .locals 0

    return-void
.end method

.method public g(LKU1;LRQ1;I)LKU1;
    .locals 8

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {p1}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v3, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v6, v3, 0x1

    if-ltz v3, :cond_1

    check-cast v4, LIg2;

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEg2;

    add-int/lit8 v5, p3, 0x1

    invoke-virtual {p0, v4, p2, v3, v5}, LZi1;->e(LIg2;LRQ1;LEg2;I)LIg2;

    move-result-object v3

    invoke-virtual {v3}, LIg2;->c()Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    new-instance v5, LIZ1;

    invoke-virtual {v3}, LIg2;->a()LRl2;

    move-result-object v7

    invoke-virtual {v3}, LIg2;->b()LtI0;

    move-result-object v3

    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v4

    invoke-virtual {v4}, LtI0;->t0()Z

    move-result v4

    invoke-static {v3, v4}, LUg2;->h(LtI0;Z)LtI0;

    move-result-object v3

    invoke-direct {v5, v3, v7}, LIZ1;-><init>(LtI0;LRl2;)V

    move-object v3, v5

    :goto_1
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v3, v6

    goto :goto_0

    :cond_1
    invoke-static {}, LUv2;->p0()V

    throw v5

    :cond_2
    const/4 p2, 0x2

    invoke-static {p1, v2, v5, p2}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, LZi1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "topDidDisappear"

    return-object v0

    :pswitch_0
    const-string v0, "topDidAppear"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public h()Ljava/lang/String;
    .locals 1

    iget v0, p0, LZi1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "onDidDisappear"

    return-object v0

    :pswitch_0
    const-string v0, "onDidAppear"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public i()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public k()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public o(Ljava/lang/UnsatisfiedLinkError;[LtX1;)Z
    .locals 7

    instance-of v0, p1, LsX1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LrX1;

    if-eqz v0, :cond_1

    :goto_0
    return v1

    :cond_1
    move-object v0, p1

    check-cast v0, LsX1;

    iget-object v0, v0, LsX1;->a:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Reunpacking NonApk UnpackingSoSources due to "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    if-nez v0, :cond_2

    const-string p1, ""

    goto :goto_1

    :cond_2
    const-string p1, ", retrying for specific library "

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "SoLoader"

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    array-length p1, p2

    move v3, v1

    :goto_2
    if-ge v3, p1, :cond_5

    aget-object v4, p2, v3

    instance-of v5, v4, LHj2;

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    check-cast v4, LHj2;

    instance-of v5, v4, LKl;

    if-eqz v5, :cond_4

    goto :goto_3

    :cond_4
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Runpacking "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, LcU;->b()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v5, 0x2

    invoke-virtual {v4, v5}, LHj2;->d(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v3, "Encountered an exception while reunpacking "

    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, LcU;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " for library "

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ": "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v2, p2, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v1

    :cond_5
    const/4 p1, 0x1

    return p1
.end method

.method public q(JLpd;Lpd;Lpd;)Lpd;
    .locals 0

    return-object p5
.end method

.method public t(JLpd;Lpd;Lpd;)Lpd;
    .locals 4

    const/4 p5, 0x0

    int-to-long v0, p5

    const-wide/32 v2, 0xf4240

    mul-long/2addr v0, v2

    cmp-long p1, p1, v0

    if-gez p1, :cond_0

    return-object p3

    :cond_0
    return-object p4
.end method
