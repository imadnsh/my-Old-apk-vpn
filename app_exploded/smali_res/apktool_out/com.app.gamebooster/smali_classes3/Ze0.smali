.class public final LZe0;
.super LAU1;
.source "SourceFile"


# direct methods
.method public constructor <init>(LlM;LZe0;IZ)V
    .locals 7

    sget-object v3, LW81;->c:LTd;

    sget-object v4, Lvg1;->g:Lo41;

    sget-object v6, LIX1;->j9:Ltd1;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, LAU1;-><init>(LlM;LAU1;LUd;Lo41;ILIX1;)V

    const/4 p1, 0x1

    iput-boolean p1, v0, LYe0;->n:Z

    iput-boolean p4, v0, LYe0;->v:Z

    const/4 p1, 0x0

    iput-boolean p1, v0, LYe0;->w:Z

    return-void
.end method


# virtual methods
.method public final J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 0

    const-string p5, "newOwner"

    invoke-static {p3, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "kind"

    invoke-static {p1, p5}, LxM;->r(ILjava/lang/String;)V

    const-string p5, "annotations"

    invoke-static {p2, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LZe0;

    check-cast p4, LZe0;

    iget-boolean p5, p0, LYe0;->v:Z

    invoke-direct {p2, p3, p4, p1, p5}, LZe0;-><init>(LlM;LZe0;IZ)V

    return-object p2
.end method

.method public final K0(LXe0;)LYe0;
    .locals 9

    invoke-super {p0, p1}, LYe0;->K0(LXe0;)LYe0;

    move-result-object p1

    check-cast p1, LZe0;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    instance-of v2, v0, Ljava/util/Collection;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMl2;

    check-cast v2, LQl2;

    invoke-virtual {v2}, LQl2;->getType()LtI0;

    move-result-object v2

    const-string v3, "getType(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LGa2;->C(LtI0;)Lo41;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMl2;

    check-cast v5, LQl2;

    invoke-virtual {v5}, LQl2;->getType()LtI0;

    move-result-object v5

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5}, LGa2;->C(LtI0;)Lo41;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr v0, v3

    const/4 v3, 0x1

    if-nez v0, :cond_6

    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v2, v5}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_4

    goto/16 :goto_3

    :cond_4
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Pair;

    iget-object v7, v6, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v7, Lo41;

    iget-object v6, v6, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v6, LMl2;

    check-cast v6, LmM;

    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v6

    invoke-static {v7, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    :cond_6
    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMl2;

    move-object v6, v5

    check-cast v6, LmM;

    invoke-virtual {v6}, LmM;->getName()Lo41;

    move-result-object v6

    const-string v7, "getName(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v7, v5, LMl2;->g:I

    sub-int v8, v7, v0

    if-ltz v8, :cond_7

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo41;

    if-eqz v8, :cond_7

    move-object v6, v8

    :cond_7
    invoke-virtual {v5, p1, v6, v7}, LMl2;->H0(LZe0;Lo41;I)LMl2;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    sget-object v0, LQg2;->b:LQg2;

    invoke-virtual {p1, v0}, LYe0;->N0(LQg2;)LXe0;

    move-result-object v0

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_a

    :cond_9
    move v3, v5

    goto :goto_2

    :cond_a
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lo41;

    if-nez v4, :cond_b

    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, LXe0;->v:Ljava/lang/Boolean;

    iput-object v1, v0, LXe0;->g:Ljava/util/List;

    invoke-virtual {p1}, LAU1;->T0()LAU1;

    move-result-object v1

    iput-object v1, v0, LXe0;->e:LWe0;

    invoke-super {p1, v0}, LYe0;->K0(LXe0;)LYe0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_c
    :goto_3
    return-object p1
.end method

.method public final isExternal()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final u()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
