.class public final LzJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ12;
.implements LpX0;


# instance fields
.field public final synthetic a:LCJ0;

.field public final synthetic b:LHJ0;


# direct methods
.method public constructor <init>(LHJ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzJ0;->b:LHJ0;

    iget-object p1, p1, LHJ0;->h:LCJ0;

    iput-object p1, p0, LzJ0;->a:LCJ0;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 6

    iget-object v0, p0, LzJ0;->a:LCJ0;

    const/4 v4, 0x0

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, LCJ0;->j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-virtual {v0}, LCJ0;->getDensity()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    iget v0, v0, LCJ0;->c:F

    return v0
.end method

.method public final e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;
    .locals 10

    iget-object v0, p0, LzJ0;->b:LHJ0;

    iget-object v1, v0, LHJ0;->j:LO31;

    iget-object v2, v0, LHJ0;->l:LO31;

    iget-object v3, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v0, LHJ0;->g:LO31;

    invoke-virtual {v4, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v5, :cond_0

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v6

    check-cast v6, LC31;

    iget-object v6, v6, LC31;->b:Ljava/lang/Object;

    check-cast v6, LX31;

    invoke-virtual {v6, v5}, LX31;->j(Ljava/lang/Object;)I

    move-result v6

    iget v7, v0, LHJ0;->d:I

    if-ge v6, v7, :cond_0

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v5, v0, LHJ0;->m:LX31;

    iget v6, v5, LX31;->c:I

    iget v7, v0, LHJ0;->e:I

    if-lt v6, v7, :cond_1

    goto :goto_0

    :cond_1
    const-string v6, "Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list."

    invoke-static {v6}, Lsw0;->a(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v4, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    iget v7, v5, LX31;->c:I

    iget v8, v0, LHJ0;->e:I

    if-ne v7, v8, :cond_2

    invoke-virtual {v5, p1}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v5, v5, LX31;->a:[Ljava/lang/Object;

    aget-object v7, v5, v8

    aput-object p1, v5, v8

    :goto_1
    iget v5, v0, LHJ0;->e:I

    const/4 v7, 0x1

    add-int/2addr v5, v7

    iput v5, v0, LHJ0;->e:I

    invoke-virtual {v1, p1}, LO31;->b(Ljava/lang/Object;)Z

    move-result v5

    const/4 v8, 0x0

    if-nez v5, :cond_7

    if-nez v6, :cond_7

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, LHJ0;->h()V

    invoke-virtual {v4, p1}, LO31;->c(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    invoke-virtual {v2, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_5

    invoke-virtual {v0, p1}, LHJ0;->m(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v5

    check-cast v5, LC31;

    iget-object v5, v5, LC31;->b:Ljava/lang/Object;

    check-cast v5, LX31;

    invoke-virtual {v5, v4}, LX31;->j(Ljava/lang/Object;)I

    move-result v5

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v3

    check-cast v3, LC31;

    iget-object v3, v3, LC31;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    iget v3, v3, LX31;->c:I

    invoke-virtual {v0, v5, v3}, LHJ0;->j(II)V

    iget v3, v0, LHJ0;->o:I

    add-int/2addr v3, v7

    iput v3, v0, LHJ0;->o:I

    goto :goto_2

    :cond_4
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v4

    check-cast v4, LC31;

    iget-object v4, v4, LC31;->b:Ljava/lang/Object;

    check-cast v4, LX31;

    iget v4, v4, LX31;->c:I

    new-instance v5, Landroidx/compose/ui/node/LayoutNode;

    const/4 v6, 0x2

    invoke-direct {v5, v6}, Landroidx/compose/ui/node/LayoutNode;-><init>(I)V

    iput-boolean v7, v3, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-virtual {v3, v4, v5}, Landroidx/compose/ui/node/LayoutNode;->D(ILandroidx/compose/ui/node/LayoutNode;)V

    iput-boolean v8, v3, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget v3, v0, LHJ0;->o:I

    add-int/2addr v3, v7

    iput v3, v0, LHJ0;->o:I

    move-object v4, v5

    :goto_2
    invoke-virtual {v1, p1, v4}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_5
    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0, v4, p1, v8, p2}, LHJ0;->l(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V

    :cond_6
    :goto_3
    invoke-virtual {v0, p1}, LHJ0;->d(Ljava/lang/Object;)LW12;

    move-result-object p2

    invoke-virtual {v2, p1, p2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_5

    :cond_7
    if-nez v5, :cond_8

    if-eqz v6, :cond_8

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v5

    check-cast v5, LC31;

    iget-object v5, v5, LC31;->b:Ljava/lang/Object;

    check-cast v5, LX31;

    invoke-virtual {v5, v6}, LX31;->j(Ljava/lang/Object;)I

    move-result v5

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v9

    check-cast v9, LC31;

    iget-object v9, v9, LC31;->b:Ljava/lang/Object;

    check-cast v9, LX31;

    iget v9, v9, LX31;->c:I

    invoke-virtual {v0, v5, v9}, LHJ0;->j(II)V

    iget v5, v0, LHJ0;->o:I

    add-int/2addr v5, v7

    iput v5, v0, LHJ0;->o:I

    invoke-virtual {v4, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, p1, v6}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LHJ0;->d(Ljava/lang/Object;)LW12;

    move-result-object v4

    invoke-virtual {v2, p1, v4}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {v0}, LHJ0;->h()V

    :cond_8
    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x0

    if-eqz v2, :cond_9

    iget-object v4, v0, LHJ0;->f:LO31;

    invoke-virtual {v4, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LAJ0;

    goto :goto_4

    :cond_9
    move-object v4, v3

    :goto_4
    if-eqz v4, :cond_a

    iget-boolean v5, v4, LAJ0;->d:Z

    if-ne v5, v7, :cond_a

    invoke-virtual {v0, v2, p1, v8, p2}, LHJ0;->l(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V

    :cond_a
    if-eqz v4, :cond_b

    iget-object v3, v4, LAJ0;->f:LQm1;

    :cond_b
    if-eqz v3, :cond_c

    invoke-virtual {v0, v4, v7}, LHJ0;->b(LAJ0;Z)V

    :cond_c
    :goto_5
    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_e

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p1, p1, LyJ0;->p:LmX0;

    invoke-virtual {p1}, LmX0;->t0()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_6
    if-ge v8, p2, :cond_d

    move-object v0, p1

    check-cast v0, LC31;

    invoke-virtual {v0, v8}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LmX0;

    iget-object v0, v0, LmX0;->f:LyJ0;

    iput-boolean v7, v0, LyJ0;->b:Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_6

    :cond_d
    return-object p1

    :cond_e
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-virtual {v0}, LCJ0;->getDensity()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    iget v0, v0, LCJ0;->b:F

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    iget-object v0, v0, LCJ0;->a:LbJ0;

    return-object v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;
    .locals 6

    iget-object v0, p0, LzJ0;->a:LCJ0;

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, LCJ0;->j0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final z()Z
    .locals 1

    iget-object v0, p0, LzJ0;->a:LCJ0;

    invoke-virtual {v0}, LCJ0;->z()Z

    move-result v0

    return v0
.end method
