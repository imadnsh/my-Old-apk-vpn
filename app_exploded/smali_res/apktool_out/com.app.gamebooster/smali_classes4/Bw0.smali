.class public final LBw0;
.super LaU0;
.source "SourceFile"


# virtual methods
.method public final E(I)I
    .locals 3

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->minIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final K0()V
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, LeU0;->y0()V

    return-void
.end method

.method public final L(I)I
    .locals 3

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->minIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final N(I)I
    .locals 3

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->maxIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 6

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v1, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v1

    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, v2, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->q:LeU0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v5, LtJ0;->c:LtJ0;

    iput-object v5, v4, LeU0;->j:LtJ0;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, p0, v0, p1, p2}, LnX0;->measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;

    move-result-object p1

    invoke-static {p0, p1}, LaU0;->J0(LaU0;LoX0;)V

    return-object p0
.end method

.method public final c(I)I
    .locals 3

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->maxIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final u0(LXk0;)I
    .locals 6

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v0, LeU0;->q:LvJ0;

    iget-object v2, v0, LeU0;->f:LyJ0;

    iget-object v3, v2, LyJ0;->d:LrJ0;

    sget-object v4, LrJ0;->b:LrJ0;

    const/4 v5, 0x1

    if-ne v3, v4, :cond_0

    iput-boolean v5, v1, LvJ0;->d:Z

    iget-boolean v3, v1, LvJ0;->b:Z

    if-eqz v3, :cond_1

    iput-boolean v5, v2, LyJ0;->f:Z

    iput-boolean v5, v2, LyJ0;->g:Z

    goto :goto_0

    :cond_0
    iput-boolean v5, v1, LvJ0;->e:Z

    :cond_1
    :goto_0
    invoke-virtual {v0}, LeU0;->J()LCw0;

    move-result-object v2

    iget-object v2, v2, LCw0;->S:LBw0;

    if-eqz v2, :cond_2

    iput-boolean v5, v2, LYT0;->k:Z

    :cond_2
    invoke-virtual {v0}, LeU0;->w()V

    invoke-virtual {v0}, LeU0;->J()LCw0;

    move-result-object v0

    iget-object v0, v0, LCw0;->S:LBw0;

    if-eqz v0, :cond_3

    const/4 v2, 0x0

    iput-boolean v2, v0, LYT0;->k:Z

    :cond_3
    iget-object v0, v1, LvJ0;->g:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_1

    :cond_4
    const/high16 v0, -0x80000000

    :goto_1
    iget-object v1, p0, LaU0;->t:LA31;

    invoke-virtual {v1, v0, p1}, LA31;->g(ILjava/lang/Object;)V

    return v0
.end method
