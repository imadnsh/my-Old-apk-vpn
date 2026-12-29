.class public final LLl;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LHW;
.implements LOP1;
.implements LXp1;
.implements Lk11;
.implements LRl1;
.implements LTI0;
.implements LFh0;
.implements LIa0;
.implements LYa0;
.implements Lbb0;
.implements LKj1;
.implements Lrr;


# instance fields
.field public a:Lf11;


# virtual methods
.method public final A(Lk91;)V
    .locals 1

    iget-object p1, p0, LLl;->a:Lf11;

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public final J(LYP1;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LLl;->a:Lf11;

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LMP1;

    invoke-interface {v2}, LMP1;->b()LKP1;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LKP1;

    iget-object v3, v1, LKP1;->a:LO31;

    iget-boolean v4, v2, LKP1;->c:Z

    const/4 v5, 0x1

    if-eqz v4, :cond_0

    iput-boolean v5, v1, LKP1;->c:Z

    :cond_0
    iget-boolean v4, v2, LKP1;->d:Z

    if-eqz v4, :cond_1

    iput-boolean v5, v1, LKP1;->d:Z

    :cond_1
    iget-object v1, v2, LKP1;->a:LO31;

    iget-object v2, v1, LO31;->b:[Ljava/lang/Object;

    iget-object v4, v1, LO31;->c:[Ljava/lang/Object;

    iget-object v1, v1, LO31;->a:[J

    array-length v5, v1

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_8

    const/4 v7, 0x0

    :goto_0
    aget-wide v8, v1, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_7

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    const/4 v12, 0x0

    :goto_1
    if-ge v12, v10, :cond_6

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_5

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v14, v2, v13

    aget-object v13, v4, v13

    check-cast v14, LXP1;

    invoke-virtual {v3, v14}, LO31;->b(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_2

    invoke-virtual {v3, v14, v13}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    instance-of v15, v13, Lz2;

    if-eqz v15, :cond_5

    invoke-virtual {v3, v14}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    invoke-static {v15, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v15, Lz2;

    new-instance v6, Lz2;

    move/from16 v16, v11

    iget-object v11, v15, Lz2;->a:Ljava/lang/String;

    if-nez v11, :cond_3

    move-object v11, v13

    check-cast v11, Lz2;

    iget-object v11, v11, Lz2;->a:Ljava/lang/String;

    :cond_3
    iget-object v15, v15, Lz2;->b:LGe0;

    if-nez v15, :cond_4

    check-cast v13, Lz2;

    iget-object v15, v13, Lz2;->b:LGe0;

    :cond_4
    invoke-direct {v6, v11, v15}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-virtual {v3, v14, v6}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_3

    :cond_5
    :goto_2
    move/from16 v16, v11

    :goto_3
    shr-long v8, v8, v16

    add-int/lit8 v12, v12, 0x1

    move/from16 v11, v16

    goto :goto_1

    :cond_6
    move v6, v11

    if-ne v10, v6, :cond_8

    :cond_7
    if-eq v7, v5, :cond_8

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_8
    return-void
.end method

.method public final N(LYI0;)V
    .locals 0

    return-void
.end method

.method public final V()V
    .locals 12

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lbq1;

    iget-object v0, v0, Lbq1;->d:LTs;

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LZp1;

    iget-object v2, v0, LTs;->e:Ljava/lang/Object;

    check-cast v2, Lbq1;

    sget-object v3, LZp1;->b:LZp1;

    if-ne v1, v3, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    new-instance v1, Laq1;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Laq1;-><init>(Lbq1;I)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x3

    const/4 v9, 0x0

    move-wide v6, v4

    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/view/MotionEvent;->setSource(I)V

    invoke-virtual {v1, v3}, Laq1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Landroid/view/MotionEvent;->recycle()V

    sget-object v1, LZp1;->a:LZp1;

    iput-object v1, v0, LTs;->c:Ljava/lang/Object;

    iput-boolean v4, v2, Lbq1;->c:Z

    const/4 v1, 0x0

    iput-object v1, v0, LTs;->d:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final b()J
    .locals 2

    const/16 v0, 0x80

    invoke-static {p0, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    iget-wide v0, v0, Leo1;->c:J

    invoke-static {v0, v1}, LH02;->c0(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final draw(LKE;)V
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LKu0;

    iget-object v0, v0, LKu0;->a:LIu0;

    check-cast p1, LwJ0;

    invoke-interface {v0, p1}, LIu0;->a(LwJ0;)V

    return-void
.end method

.method public final f(J)V
    .locals 0

    return-void
.end method

.method public final getDensity()LcR;
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    return-object v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    return-object v0
.end method

.method public final j(LcR;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    iget-object p1, p0, LLl;->a:Lf11;

    const-string p2, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LQl1;

    invoke-interface {p1}, LQl1;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final l0()Z
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lbq1;

    iget-object v0, v0, Lbq1;->d:LTs;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    return v0
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 10

    iget-object p3, p0, LLl;->a:Lf11;

    const-string p4, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {p3, p4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Lbq1;

    iget-object p3, p3, Lbq1;->d:LTs;

    iget-object p4, p3, LTs;->e:Ljava/lang/Object;

    check-cast p4, Lbq1;

    iget-object v0, p1, LLp1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    const/4 v5, 0x1

    if-ge v4, v2, :cond_1

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUp1;

    invoke-static {v6}, LpY0;->g(LUp1;)Z

    move-result v7

    if-nez v7, :cond_0

    invoke-static {v6}, LpY0;->i(LUp1;)Z

    move-result v6

    if-nez v6, :cond_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    move v2, v3

    goto :goto_1

    :cond_1
    move v2, v5

    :goto_1
    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v4

    move v6, v3

    :goto_2
    if-ge v6, v4, :cond_3

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LUp1;

    invoke-virtual {v7}, LUp1;->b()Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_3

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_3
    move v4, v5

    goto :goto_4

    :cond_4
    :goto_3
    move v4, v3

    :goto_4
    iget-boolean v6, p4, Lbq1;->c:Z

    if-nez v6, :cond_8

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v6

    move v7, v3

    :goto_5
    if-ge v7, v6, :cond_6

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LUp1;

    invoke-static {v8}, LpY0;->g(LUp1;)Z

    move-result v9

    if-nez v9, :cond_8

    invoke-static {v8}, LpY0;->i(LUp1;)Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_6

    :cond_5
    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_6
    if-eqz v4, :cond_7

    goto :goto_6

    :cond_7
    move v4, v3

    goto :goto_7

    :cond_8
    :goto_6
    move v4, v5

    :goto_7
    iget-object v6, p3, LTs;->c:Ljava/lang/Object;

    check-cast v6, LZp1;

    sget-object v7, LZp1;->c:LZp1;

    if-eq v6, v7, :cond_d

    sget-object v6, LNp1;->a:LNp1;

    if-ne p2, v6, :cond_b

    if-eqz v4, :cond_b

    iput-object p1, p3, LTs;->d:Ljava/lang/Object;

    if-eqz v2, :cond_a

    iget-boolean v6, p4, Lbq1;->c:Z

    if-eqz v6, :cond_9

    goto :goto_8

    :cond_9
    move v6, v3

    goto :goto_9

    :cond_a
    :goto_8
    move v6, v5

    :goto_9
    invoke-virtual {p3, p1, v6}, LTs;->U(LLp1;Z)V

    :cond_b
    sget-object v6, LNp1;->b:LNp1;

    if-ne p2, v6, :cond_c

    if-eqz v2, :cond_c

    iget-object v6, p3, LTs;->d:Ljava/lang/Object;

    check-cast v6, LLp1;

    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_c

    iget-boolean v6, p4, Lbq1;->c:Z

    if-eqz v6, :cond_c

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v6

    move v7, v3

    :goto_a
    if-ge v7, v6, :cond_c

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LUp1;

    invoke-virtual {v8}, LUp1;->a()V

    add-int/lit8 v7, v7, 0x1

    goto :goto_a

    :cond_c
    sget-object v6, LNp1;->c:LNp1;

    if-ne p2, v6, :cond_d

    if-nez v4, :cond_d

    iget-object v4, p3, LTs;->d:Ljava/lang/Object;

    check-cast v4, LLp1;

    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    invoke-virtual {p3, p1, v5}, LTs;->U(LLp1;Z)V

    :cond_d
    sget-object v4, LNp1;->c:LNp1;

    if-ne p2, v4, :cond_12

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result p2

    move v4, v3

    :goto_b
    if-ge v4, p2, :cond_f

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    invoke-static {v5}, LpY0;->i(LUp1;)Z

    move-result v5

    if-nez v5, :cond_e

    goto :goto_c

    :cond_e
    add-int/lit8 v4, v4, 0x1

    goto :goto_b

    :cond_f
    sget-object p2, LZp1;->a:LZp1;

    iput-object p2, p3, LTs;->c:Ljava/lang/Object;

    iget-object p2, p3, LTs;->e:Ljava/lang/Object;

    check-cast p2, Lbq1;

    iput-boolean v3, p2, Lbq1;->c:Z

    const/4 p2, 0x0

    iput-object p2, p3, LTs;->d:Ljava/lang/Object;

    :goto_c
    iget-object p2, p3, LTs;->d:Ljava/lang/Object;

    check-cast p2, LLp1;

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_12

    if-eqz v2, :cond_12

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result p2

    move v2, v3

    :goto_d
    if-ge v2, p2, :cond_11

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    invoke-virtual {v4}, LUp1;->b()Z

    move-result v4

    if-eqz v4, :cond_10

    iget-boolean p2, p4, Lbq1;->c:Z

    if-nez p2, :cond_11

    invoke-virtual {p3, p1}, LTs;->j0(LLp1;)V

    return-void

    :cond_10
    add-int/lit8 v2, v2, 0x1

    goto :goto_d

    :cond_11
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result p1

    :goto_e
    if-ge v3, p1, :cond_12

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LUp1;

    invoke-virtual {p2}, LUp1;->a()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_12
    return-void
.end method

.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlJ0;

    invoke-interface {v0, p1, p2, p3}, LlJ0;->maxIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlJ0;

    invoke-interface {v0, p1, p2, p3}, LlJ0;->maxIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlJ0;

    invoke-interface {v0, p1, p2, p3, p4}, LlJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlJ0;

    invoke-interface {v0, p1, p2, p3}, LlJ0;->minIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlJ0;

    invoke-interface {v0, p1, p2, p3}, LlJ0;->minIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final o(LWa0;)V
    .locals 1

    iget-object p1, p0, LLl;->a:Lf11;

    const-string v0, "applyFocusProperties called on wrong node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public final onAttach()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LLl;->r0(Z)V

    return-void
.end method

.method public final onDensityChange()V
    .locals 1

    iget-object v0, p0, LLl;->a:Lf11;

    instance-of v0, v0, Lbq1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LLl;->V()V

    :cond_0
    return-void
.end method

.method public final onDetach()V
    .locals 0

    invoke-virtual {p0}, LLl;->s0()V

    return-void
.end method

.method public final onMeasureResultChanged()V
    .locals 0

    invoke-static {p0}, Laz0;->u(LHW;)V

    return-void
.end method

.method public final q(Leb0;)V
    .locals 1

    iget-object p1, p0, LLl;->a:Lf11;

    const-string v0, "onFocusEvent called on wrong node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public final r0(Z)V
    .locals 4

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "initializeModifier called on unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, LLl;->a:Lf11;

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/lit8 v1, v1, 0x4

    const/4 v2, 0x2

    if-eqz v1, :cond_1

    if-nez p1, :cond_1

    invoke-static {p0, v2}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v1

    invoke-virtual {v1}, Lk91;->b1()V

    :cond_1
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/2addr v1, v2

    if-eqz v1, :cond_3

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v1, v1, Lw52;->a:Z

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v3, v1

    check-cast v3, LpJ0;

    invoke-virtual {v3, p0}, LpJ0;->v1(LnJ0;)V

    iget-object v1, v1, Lk91;->L:LFj1;

    if-eqz v1, :cond_2

    check-cast v1, Lui0;

    invoke-virtual {v1}, Lui0;->invalidate()V

    :cond_2
    if-nez p1, :cond_3

    invoke-static {p0, v2}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object p1

    invoke-virtual {p1}, Lk91;->b1()V

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_3
    instance-of p1, v0, LEK0;

    if-eqz p1, :cond_4

    move-object p1, v0

    check-cast p1, LEK0;

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget v2, p1, LEK0;->a:I

    packed-switch v2, :pswitch_data_0

    iget-object p1, p1, LEK0;->b:LdO1;

    check-cast p1, LXk1;

    iget-object p1, p1, LXk1;->y:LOl1;

    invoke-virtual {p1, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_0
    iget-object p1, p1, LEK0;->b:LdO1;

    check-cast p1, LxM0;

    iput-object v1, p1, LxM0;->k:Landroidx/compose/ui/node/LayoutNode;

    goto :goto_0

    :pswitch_1
    iget-object p1, p1, LEK0;->b:LdO1;

    check-cast p1, LHK0;

    iput-object v1, p1, LHK0;->j:Landroidx/compose/ui/node/LayoutNode;

    :cond_4
    :goto_0
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result p1

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_5

    instance-of p1, v0, Lbq1;

    if-eqz p1, :cond_5

    check-cast v0, Lbq1;

    iget-object p1, v0, Lbq1;->d:LTs;

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v0

    iput-object v0, p1, LTs;->b:Ljava/lang/Object;

    :cond_5
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result p1

    and-int/lit8 p1, p1, 0x8

    if-eqz p1, :cond_6

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->z()V

    :cond_6
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final s0()V
    .locals 1

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "unInitializeModifier called on unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_1

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->z()V

    :cond_1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LLl;->a:Lf11;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final w()V
    .locals 2

    iget-object v0, p0, LLl;->a:Lf11;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lbq1;

    iget-object v0, v0, Lbq1;->d:LTs;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final y()LeZ;
    .locals 1

    sget-object v0, LeZ;->c:LeZ;

    return-object v0
.end method
