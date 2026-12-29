.class public LMx;
.super Lj0;
.source "SourceFile"


# instance fields
.field public y:LUp1;


# virtual methods
.method public final D0(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final E0(Landroid/view/KeyEvent;)V
    .locals 0

    iget-object p1, p0, Lj0;->i:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final V()V
    .locals 1

    invoke-super {p0}, Lj0;->V()V

    iget-object v0, p0, LMx;->y:LUp1;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, LMx;->y:LUp1;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lj0;->y0(Z)V

    :cond_0
    return-void
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 11

    invoke-super {p0, p1, p2, p3, p4}, Lj0;->m(LLp1;LNp1;J)V

    sget-object v0, LNp1;->b:LNp1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-ne p2, v0, :cond_6

    iget-object p2, p0, LMx;->y:LUp1;

    if-nez p2, :cond_0

    const/4 p2, 0x1

    invoke-static {p1, p2}, Lc62;->e(LLp1;Z)Z

    move-result p2

    if-eqz p2, :cond_8

    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUp1;

    invoke-virtual {p1}, LUp1;->a()V

    iput-object p1, p0, LMx;->y:LUp1;

    iget-boolean p2, p0, Lj0;->h:Z

    if-eqz p2, :cond_8

    iget-wide p1, p1, LUp1;->c:J

    invoke-virtual {p0, p1, p2, v2}, Lj0;->A0(JZ)V

    return-void

    :cond_0
    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_4

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    invoke-static {v4}, LpY0;->h(LUp1;)Z

    move-result v4

    if-nez v4, :cond_3

    sget-object p2, LTC;->s:LD02;

    invoke-static {p0, p2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LBn2;

    invoke-interface {p2}, LBn2;->d()J

    move-result-wide v3

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iget-object p2, p2, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {p2, v3, v4}, LcR;->m0(J)J

    move-result-wide v3

    const/16 p2, 0x20

    shr-long v5, v3, p2

    long-to-int v0, v5

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    shr-long v5, p3, p2

    long-to-int v5, v5

    int-to-float v5, v5

    sub-float/2addr v0, v5

    const/4 v5, 0x0

    invoke-static {v5, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v0, v6

    const-wide v7, 0xffffffffL

    and-long/2addr v3, v7

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    and-long v9, p3, v7

    long-to-int v4, v9

    int-to-float v4, v4

    sub-float/2addr v3, v4

    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    move-result v3

    div-float/2addr v3, v6

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v4, v0

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v9, v0

    shl-long v3, v4, p2

    and-long v5, v9, v7

    or-long/2addr v3, v5

    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    move v0, v2

    :goto_1
    if-ge v0, p2, :cond_8

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    invoke-virtual {v5}, LUp1;->b()Z

    move-result v6

    if-nez v6, :cond_2

    invoke-static {v5, p3, p4, v3, v4}, LpY0;->x(LUp1;JJ)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    iput-object v1, p0, LMx;->y:LUp1;

    invoke-virtual {p0, v2}, Lj0;->y0(Z)V

    return-void

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_4
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUp1;

    invoke-virtual {p1}, LUp1;->a()V

    iget-boolean p1, p0, Lj0;->h:Z

    if-eqz p1, :cond_5

    iget-wide p1, p2, LUp1;->c:J

    invoke-virtual {p0, p1, p2, v2}, Lj0;->z0(JZ)V

    iget-object p1, p0, Lj0;->i:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_5
    iput-object v1, p0, LMx;->y:LUp1;

    return-void

    :cond_6
    sget-object p3, LNp1;->c:LNp1;

    if-ne p2, p3, :cond_8

    iget-object p2, p0, LMx;->y:LUp1;

    if-eqz p2, :cond_8

    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    move p3, v2

    :goto_3
    if-ge p3, p2, :cond_8

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LUp1;

    invoke-virtual {p4}, LUp1;->b()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, LMx;->y:LUp1;

    invoke-virtual {p4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_7

    iput-object v1, p0, LMx;->y:LUp1;

    invoke-virtual {p0, v2}, Lj0;->y0(Z)V

    return-void

    :cond_7
    add-int/lit8 p3, p3, 0x1

    goto :goto_3

    :cond_8
    return-void
.end method

.method public final v0()LZ32;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
