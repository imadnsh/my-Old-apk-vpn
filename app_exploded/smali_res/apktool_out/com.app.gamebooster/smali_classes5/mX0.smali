.class public final LmX0;
.super Leo1;
.source "SourceFile"

# interfaces
.implements LiX0;
.implements Lu7;
.implements Ld21;


# instance fields
.field public A:J

.field public final B:LlX0;

.field public final C:LlX0;

.field public D:F

.field public E:Z

.field public F:Lkotlin/jvm/functions/Function1;

.field public G:J

.field public H:F

.field public final I:LlX0;

.field public J:Z

.field public final f:LyJ0;

.field public g:Z

.field public h:I

.field public i:I

.field public j:Z

.field public k:Z

.field public l:LtJ0;

.field public m:J

.field public n:Lkotlin/jvm/functions/Function1;

.field public o:F

.field public p:Z

.field public q:Ljava/lang/Object;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public final w:LvJ0;

.field public final x:LX31;

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(LyJ0;)V
    .locals 4

    invoke-direct {p0}, Leo1;-><init>()V

    iput-object p1, p0, LmX0;->f:LyJ0;

    const p1, 0x7fffffff

    iput p1, p0, LmX0;->h:I

    iput p1, p0, LmX0;->i:I

    sget-object p1, LtJ0;->c:LtJ0;

    iput-object p1, p0, LmX0;->l:LtJ0;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LmX0;->m:J

    const/4 p1, 0x1

    iput-boolean p1, p0, LmX0;->p:Z

    new-instance v2, LvJ0;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, LvJ0;-><init>(Lu7;I)V

    iput-object v2, p0, LmX0;->w:LvJ0;

    new-instance v2, LX31;

    const/16 v3, 0x10

    new-array v3, v3, [LmX0;

    invoke-direct {v2, v3}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v2, p0, LmX0;->x:LX31;

    iput-boolean p1, p0, LmX0;->y:Z

    const/4 p1, 0x0

    const/16 v2, 0xf

    invoke-static {p1, p1, v2}, LtE;->b(III)J

    move-result-wide v2

    iput-wide v2, p0, LmX0;->A:J

    new-instance p1, LlX0;

    const/4 v2, 0x1

    invoke-direct {p1, p0, v2}, LlX0;-><init>(LmX0;I)V

    iput-object p1, p0, LmX0;->B:LlX0;

    new-instance p1, LlX0;

    const/4 v2, 0x0

    invoke-direct {p1, p0, v2}, LlX0;-><init>(LmX0;I)V

    iput-object p1, p0, LmX0;->C:LlX0;

    iput-wide v0, p0, LmX0;->G:J

    new-instance p1, LlX0;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LlX0;-><init>(LmX0;I)V

    iput-object p1, p0, LmX0;->I:LlX0;

    return-void
.end method


# virtual methods
.method public final A0(J)Z
    .locals 10

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    :try_start_0
    iget-boolean v3, v1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v3, :cond_0

    const-string v3, "measure is called on a deactivated node"

    invoke-static {v3}, Lsw0;->a(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_0
    :goto_0
    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v3

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    iget-boolean v5, v2, Landroidx/compose/ui/node/LayoutNode;->F:Z

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-nez v5, :cond_2

    if-eqz v4, :cond_1

    iget-boolean v4, v4, Landroidx/compose/ui/node/LayoutNode;->F:Z

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    move v4, v7

    goto :goto_2

    :cond_2
    :goto_1
    move v4, v6

    :goto_2
    iput-boolean v4, v2, Landroidx/compose/ui/node/LayoutNode;->F:Z

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v4

    if-nez v4, :cond_4

    iget-wide v4, p0, Leo1;->d:J

    invoke-static {v4, v5, p1, p2}, LqE;->b(JJ)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_3

    :cond_3
    check-cast v3, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3, v2, v7}, Landroidx/compose/ui/platform/AndroidComposeView;->i(Landroidx/compose/ui/node/LayoutNode;Z)V

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->a0()V

    return v7

    :cond_4
    :goto_3
    iget-object v3, p0, LmX0;->w:LvJ0;

    iput-boolean v7, v3, LvJ0;->d:Z

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v3

    iget-object v4, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    move v5, v7

    :goto_4
    if-ge v5, v3, :cond_5

    aget-object v8, v4, v5

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    iget-object v8, v8, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v8, v8, LyJ0;->p:LmX0;

    iget-object v8, v8, LmX0;->w:LvJ0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_5
    iput-boolean v6, p0, LmX0;->j:Z

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v3

    iget-wide v3, v3, Leo1;->c:J

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    iget-object v5, v0, LyJ0;->d:LrJ0;

    sget-object v8, LrJ0;->e:LrJ0;

    if-ne v5, v8, :cond_6

    goto :goto_5

    :cond_6
    const-string v5, "layout state is not idle before measure starts"

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :goto_5
    iput-wide p1, p0, LmX0;->A:J

    sget-object p1, LrJ0;->a:LrJ0;

    iput-object p1, v0, LyJ0;->d:LrJ0;

    iput-boolean v7, p0, LmX0;->t:Z

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p2

    invoke-interface {p2}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object p2

    iget-object v5, p0, LmX0;->B:LlX0;

    iget-object v9, p2, LMj1;->c:LLj1;

    iget-object p2, p2, LMj1;->a:LnX1;

    invoke-virtual {p2, v2, v9, v5}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iget-object p2, v0, LyJ0;->d:LrJ0;

    if-ne p2, p1, :cond_7

    iput-boolean v6, p0, LmX0;->u:Z

    iput-boolean v6, p0, LmX0;->v:Z

    iput-object v8, v0, LyJ0;->d:LrJ0;

    :cond_7
    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p1

    iget-wide p1, p1, Leo1;->c:J

    invoke-static {p1, p2, v3, v4}, LGx0;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p1

    iget p1, p1, Leo1;->a:I

    iget p2, p0, Leo1;->a:I

    if-ne p1, p2, :cond_9

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p1

    iget p1, p1, Leo1;->b:I

    iget p2, p0, Leo1;->b:I

    if-eq p1, p2, :cond_8

    goto :goto_6

    :cond_8
    move v6, v7

    :cond_9
    :goto_6
    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p1

    iget p1, p1, Leo1;->a:I

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p2

    iget p2, p2, Leo1;->b:I

    int-to-long v2, p1

    const/16 p1, 0x20

    shl-long/2addr v2, p1

    int-to-long p1, p2

    const-wide v4, 0xffffffffL

    and-long/2addr p1, v4

    or-long/2addr p1, v2

    invoke-virtual {p0, p1, p2}, Leo1;->r0(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v6

    :goto_7
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final E(I)I
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LeU0;->E(I)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0}, LmX0;->x0()V

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-interface {v0, p1}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public final J()LCw0;
    .locals 1

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    return-object v0
.end method

.method public final L(I)I
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LeU0;->L(I)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0}, LmX0;->x0()V

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-interface {v0, p1}, LSy0;->L(I)I

    move-result p1

    return p1
.end method

.method public final M()I
    .locals 1

    iget v0, p0, LmX0;->i:I

    return v0
.end method

.method public final N(I)I
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LeU0;->N(I)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0}, LmX0;->x0()V

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-interface {v0, p1}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 4

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v3, LtJ0;->c:LtJ0;

    if-ne v2, v3, :cond_0

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_0
    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, LyJ0;->q:LeU0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v3, v1, LeU0;->j:LtJ0;

    invoke-virtual {v1, p1, p2}, LeU0;->P(J)Leo1;

    :cond_1
    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, p0, LmX0;->l:LtJ0;

    if-eq v2, v3, :cond_3

    iget-boolean v0, v0, Landroidx/compose/ui/node/LayoutNode;->F:Z

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_3
    :goto_0
    iget-object v0, v1, LyJ0;->d:LrJ0;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_5

    const/4 v2, 0x2

    if-ne v0, v2, :cond_4

    sget-object v0, LtJ0;->b:LtJ0;

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, LyJ0;->d:LrJ0;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    sget-object v0, LtJ0;->a:LtJ0;

    :goto_1
    iput-object v0, p0, LmX0;->l:LtJ0;

    goto :goto_2

    :cond_6
    iput-object v3, p0, LmX0;->l:LtJ0;

    :goto_2
    invoke-virtual {p0, p1, p2}, LmX0;->A0(J)Z

    return-object p0
.end method

.method public final V(Lt7;)V
    .locals 4

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v3, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v3, v3, LyJ0;->p:LmX0;

    invoke-virtual {p1, v3}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final a()LvJ0;
    .locals 1

    iget-object v0, p0, LmX0;->w:LvJ0;

    return-object v0
.end method

.method public final c(I)I
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LeU0;->c(I)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0}, LmX0;->x0()V

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-interface {v0, p1}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public final g0()V
    .locals 3

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-static {v0, v1, v2}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void
.end method

.method public final i0()I
    .locals 1

    iget-object v0, p0, LmX0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Leo1;->i0()I

    move-result v0

    return v0
.end method

.method public final j()Lu7;
    .locals 1

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LyJ0;->p:LmX0;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final l0()I
    .locals 1

    iget-object v0, p0, LmX0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Leo1;->l0()I

    move-result v0

    return v0
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 8

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x1

    :try_start_0
    iput-boolean v3, p0, LmX0;->s:Z

    iget-wide v4, p0, LmX0;->m:J

    invoke-static {p1, p2, v4, v5}, Lyx0;->a(JJ)Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    iget-boolean v4, p0, LmX0;->J:Z

    if-eqz v4, :cond_3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    :goto_0
    iget-boolean v4, v0, LyJ0;->k:Z

    if-nez v4, :cond_1

    iget-boolean v4, v0, LyJ0;->j:Z

    if-nez v4, :cond_1

    iget-boolean v4, p0, LmX0;->J:Z

    if-eqz v4, :cond_2

    :cond_1
    iput-boolean v3, p0, LmX0;->u:Z

    iput-boolean v5, p0, LmX0;->J:Z

    :cond_2
    invoke-virtual {p0}, LmX0;->w0()V

    :cond_3
    iget-object v4, v0, LyJ0;->q:LeU0;

    if-eqz v4, :cond_5

    iget-object v6, v4, LeU0;->f:LyJ0;

    iget-object v4, v4, LeU0;->p:LcU0;

    sget-object v7, LcU0;->c:LcU0;

    if-ne v4, v7, :cond_5

    iget-object v4, v6, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v4}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_1

    :cond_4
    iput-boolean v3, v6, LyJ0;->c:Z

    :cond_5
    :goto_1
    iget-object v4, v0, LyJ0;->q:LeU0;

    if-eqz v4, :cond_9

    invoke-virtual {v4}, LeU0;->t0()Z

    move-result v4

    if-ne v4, v3, :cond_9

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v3

    iget-object v3, v3, Lk91;->q:Lk91;

    if-eqz v3, :cond_6

    iget-object v3, v3, LYT0;->l:LZT0;

    if-nez v3, :cond_7

    :cond_6
    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v3

    invoke-interface {v3}, LJj1;->getPlacementScope()Ldo1;

    move-result-object v3

    :cond_7
    iget-object v4, v0, LyJ0;->q:LeU0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_8

    iget-object v2, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iput v5, v2, LyJ0;->h:I

    :cond_8
    const v2, 0x7fffffff

    iput v2, v4, LeU0;->i:I

    const/16 v2, 0x20

    shr-long v5, p1, v2

    long-to-int v2, v5

    const-wide v5, 0xffffffffL

    and-long/2addr v5, p1

    long-to-int v5, v5

    invoke-static {v3, v4, v2, v5}, Ldo1;->m(Ldo1;Leo1;II)V

    :cond_9
    iget-object v0, v0, LyJ0;->q:LeU0;

    if-eqz v0, :cond_a

    iget-boolean v0, v0, LeU0;->k:Z

    if-nez v0, :cond_a

    const-string v0, "Error: Placement happened before lookahead."

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_a
    invoke-virtual {p0, p1, p2, p3, p4}, LmX0;->z0(JFLkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_2
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final requestLayout()V
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LmX0;->q:Ljava/lang/Object;

    return-object v0
.end method

.method public final t0()Ljava/util/List;
    .locals 9

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->i0()V

    iget-boolean v1, p0, LmX0;->y:Z

    iget-object v2, p0, LmX0;->x:LX31;

    if-nez v1, :cond_0

    invoke-virtual {v2}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v1

    iget-object v3, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v1, :cond_2

    aget-object v6, v3, v5

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    iget v7, v2, LX31;->c:I

    if-gt v7, v5, :cond_1

    iget-object v6, v6, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v6, v6, LyJ0;->p:LmX0;

    invoke-virtual {v2, v6}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v6, v6, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v6, v6, LyJ0;->p:LmX0;

    iget-object v7, v2, LX31;->a:[Ljava/lang/Object;

    aget-object v8, v7, v5

    aput-object v6, v7, v5

    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget v1, v2, LX31;->c:I

    invoke-virtual {v2, v0, v1}, LX31;->m(II)V

    iput-boolean v4, p0, LmX0;->y:Z

    invoke-virtual {v2}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final u0()V
    .locals 6

    iget-boolean v0, p0, LmX0;->r:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, LmX0;->r:Z

    iget-object v2, p0, LmX0;->f:LyJ0;

    iget-object v3, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-nez v0, :cond_1

    iget-object v0, v4, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    invoke-virtual {v0}, Lk91;->f1()V

    invoke-static {v3}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getRectManager()LkE1;

    move-result-object v0

    iget-object v2, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0, v2, v1}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    const/4 v2, 0x6

    if-eqz v0, :cond_0

    invoke-static {v3, v1, v2}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    goto :goto_0

    :cond_0
    iget-object v0, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    if-eqz v0, :cond_1

    invoke-static {v3, v1, v2}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_1
    :goto_0
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    iget-object v1, v4, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    iget-object v1, v1, Lk91;->p:Lk91;

    :goto_1
    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    if-eqz v0, :cond_3

    iget-boolean v2, v0, Lk91;->K:Z

    if-eqz v2, :cond_2

    invoke-virtual {v0}, Lk91;->b1()V

    :cond_2
    iget-object v0, v0, Lk91;->p:Lk91;

    goto :goto_1

    :cond_3
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v0, :cond_5

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result v4

    const v5, 0x7fffffff

    if-eq v4, v5, :cond_4

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->p:LmX0;

    invoke-virtual {v4}, LmX0;->u0()V

    invoke-static {v3}, Landroidx/compose/ui/node/LayoutNode;->Z(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    return-void
.end method

.method public final v(Z)V
    .locals 2

    iget-object v0, p0, LmX0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v1

    iget-boolean v1, v1, LYT0;->i:Z

    if-eq p1, v1, :cond_0

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    iput-boolean p1, v0, LYT0;->i:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LmX0;->J:Z

    :cond_0
    return-void
.end method

.method public final v0()V
    .locals 5

    iget-boolean v0, p0, LmX0;->r:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, LmX0;->r:Z

    iget-object v1, p0, LmX0;->f:LyJ0;

    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getRectManager()LkE1;

    move-result-object v2

    invoke-virtual {v2, v1}, LkE1;->g(Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    iget-object v3, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v3, v3, LqN;->d:Ljava/lang/Object;

    check-cast v3, LCw0;

    iget-object v3, v3, Lk91;->p:Lk91;

    :goto_0
    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lk91;->h1()V

    invoke-virtual {v2}, Lk91;->m1()V

    iget-object v2, v2, Lk91;->p:Lk91;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v1

    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    :goto_1
    if-ge v0, v1, :cond_1

    aget-object v3, v2, v0

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v3, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v3, v3, LyJ0;->p:LmX0;

    invoke-virtual {v3}, LmX0;->v0()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final w()V
    .locals 11

    const/4 v0, 0x1

    iput-boolean v0, p0, LmX0;->z:Z

    iget-object v0, p0, LmX0;->w:LvJ0;

    invoke-virtual {v0}, LvJ0;->h()V

    iget-boolean v1, p0, LmX0;->u:Z

    iget-object v2, p0, LmX0;->f:LyJ0;

    const/4 v3, 0x0

    if-eqz v1, :cond_4

    iget-object v1, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v1

    iget-object v4, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    move v5, v3

    :goto_0
    if-ge v5, v1, :cond_4

    aget-object v6, v4, v5

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v7

    iget-object v8, v6, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v7, :cond_3

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v7

    sget-object v9, LtJ0;->a:LtJ0;

    if-ne v7, v9, :cond_3

    iget-object v7, v8, LyJ0;->p:LmX0;

    iget-boolean v9, v7, LmX0;->j:Z

    if-eqz v9, :cond_0

    iget-wide v9, v7, Leo1;->d:J

    new-instance v7, LqE;

    invoke-direct {v7, v9, v10}, LqE;-><init>(J)V

    goto :goto_1

    :cond_0
    const/4 v7, 0x0

    :goto_1
    if-eqz v7, :cond_2

    iget-object v9, v6, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v10, LtJ0;->c:LtJ0;

    if-ne v9, v10, :cond_1

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_1
    iget-object v6, v8, LyJ0;->p:LmX0;

    iget-wide v7, v7, LqE;->a:J

    invoke-virtual {v6, v7, v8}, LmX0;->A0(J)Z

    move-result v6

    goto :goto_2

    :cond_2
    move v6, v3

    :goto_2
    if-eqz v6, :cond_3

    iget-object v6, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v7, 0x7

    invoke-static {v6, v3, v7}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_4
    iget-boolean v1, p0, LmX0;->v:Z

    if-nez v1, :cond_5

    invoke-virtual {p0}, LmX0;->J()LCw0;

    move-result-object v1

    iget-boolean v1, v1, LYT0;->k:Z

    if-nez v1, :cond_6

    iget-boolean v1, p0, LmX0;->u:Z

    if-eqz v1, :cond_6

    :cond_5
    iput-boolean v3, p0, LmX0;->u:Z

    iget-object v1, v2, LyJ0;->d:LrJ0;

    sget-object v4, LrJ0;->c:LrJ0;

    iput-object v4, v2, LyJ0;->d:LrJ0;

    invoke-virtual {v2, v3}, LyJ0;->g(Z)V

    iget-object v4, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v4}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v5

    invoke-interface {v5}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v5

    iget-object v6, v5, LMj1;->e:LLj1;

    iget-object v5, v5, LMj1;->a:LnX1;

    iget-object v7, p0, LmX0;->C:LlX0;

    invoke-virtual {v5, v4, v6, v7}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iput-object v1, v2, LyJ0;->d:LrJ0;

    iput-boolean v3, p0, LmX0;->v:Z

    :cond_6
    iget-boolean v1, v0, LvJ0;->b:Z

    if-eqz v1, :cond_7

    invoke-virtual {v0}, LvJ0;->e()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {v0}, LvJ0;->g()V

    :cond_7
    iput-boolean v3, p0, LmX0;->z:Z

    return-void
.end method

.method public final w0()V
    .locals 8

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget v1, v0, LyJ0;->l:I

    if-lez v1, :cond_2

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_2

    aget-object v4, v1, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v6, v5, LyJ0;->j:Z

    iget-object v7, v5, LyJ0;->p:LmX0;

    if-nez v6, :cond_0

    iget-boolean v5, v5, LyJ0;->k:Z

    if-eqz v5, :cond_1

    :cond_0
    iget-boolean v5, v7, LmX0;->u:Z

    if-nez v5, :cond_1

    invoke-virtual {v4, v2}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_1
    invoke-virtual {v7}, LmX0;->w0()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final x0()V
    .locals 4

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v2, 0x0

    const/4 v3, 0x7

    invoke-static {v1, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v2, v0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v3, LtJ0;->c:LtJ0;

    if-ne v2, v3, :cond_2

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v2, LyJ0;->d:LrJ0;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_0

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    goto :goto_0

    :cond_0
    sget-object v1, LtJ0;->b:LtJ0;

    goto :goto_0

    :cond_1
    sget-object v1, LtJ0;->a:LtJ0;

    :goto_0
    iput-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    :cond_2
    return-void
.end method

.method public final y0()V
    .locals 7

    const/4 v0, 0x1

    iput-boolean v0, p0, LmX0;->E:Z

    iget-object v1, p0, LmX0;->f:LyJ0;

    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-virtual {p0}, LmX0;->J()LCw0;

    move-result-object v3

    iget v3, v3, Lk91;->A:F

    iget-object v1, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v4

    iget-object v5, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v5, v5, LqN;->d:Ljava/lang/Object;

    check-cast v5, LCw0;

    :goto_0
    if-eq v4, v5, :cond_0

    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    invoke-static {v4, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LpJ0;

    iget v6, v4, Lk91;->A:F

    add-float/2addr v3, v6

    iget-object v4, v4, Lk91;->p:Lk91;

    goto :goto_0

    :cond_0
    iget v4, p0, LmX0;->D:F

    cmpg-float v4, v3, v4

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    iput v3, p0, LmX0;->D:F

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->R()V

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->E()V

    :cond_3
    :goto_1
    invoke-virtual {p0}, LmX0;->J()LCw0;

    move-result-object v3

    iget-boolean v3, v3, LYT0;->k:Z

    const/4 v4, 0x0

    if-nez v3, :cond_8

    iget-boolean v3, p0, LmX0;->r:Z

    if-eqz v3, :cond_4

    iget-object v5, p0, LmX0;->w:LvJ0;

    invoke-virtual {v5}, LvJ0;->d()Z

    move-result v5

    if-eqz v5, :cond_5

    :cond_4
    invoke-virtual {p0}, LmX0;->u0()V

    :cond_5
    if-nez v3, :cond_7

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->E()V

    :cond_6
    iget-boolean v1, p0, LmX0;->g:Z

    if-eqz v1, :cond_8

    if-eqz v2, :cond_8

    invoke-virtual {v2, v4}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    goto :goto_2

    :cond_7
    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    invoke-virtual {v1}, Lk91;->f1()V

    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    iget-object v1, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v2, p0, LmX0;->g:Z

    if-nez v2, :cond_b

    iget-object v2, v1, LyJ0;->d:LrJ0;

    sget-object v3, LrJ0;->c:LrJ0;

    if-ne v2, v3, :cond_b

    iget v2, p0, LmX0;->i:I

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_9

    goto :goto_3

    :cond_9
    const-string v2, "Place was called on a node which was placed already"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :goto_3
    iget v2, v1, LyJ0;->i:I

    iput v2, p0, LmX0;->i:I

    add-int/2addr v2, v0

    iput v2, v1, LyJ0;->i:I

    goto :goto_4

    :cond_a
    iput v4, p0, LmX0;->i:I

    :cond_b
    :goto_4
    invoke-virtual {p0}, LmX0;->w()V

    return-void
.end method

.method public final z0(JFLkotlin/jvm/functions/Function1;)V
    .locals 5

    iget-object v0, p0, LmX0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-boolean v1, v1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v1, :cond_0

    const-string v1, "place is called on a deactivated node"

    invoke-static {v1}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    sget-object v1, LrJ0;->c:LrJ0;

    iput-object v1, v0, LyJ0;->d:LrJ0;

    iput-wide p1, p0, LmX0;->m:J

    iput p3, p0, LmX0;->o:F

    iput-object p4, p0, LmX0;->n:Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x0

    iput-boolean v1, p0, LmX0;->E:Z

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v3

    iget-boolean v4, p0, LmX0;->u:Z

    if-nez v4, :cond_1

    iget-boolean v4, p0, LmX0;->r:Z

    if-eqz v4, :cond_1

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v1

    iget-wide v2, v1, Leo1;->e:J

    invoke-static {p1, p2, v2, v3}, Lyx0;->c(JJ)J

    move-result-wide p1

    invoke-virtual {v1, p1, p2, p3, p4}, Lk91;->k1(JFLkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0}, LmX0;->y0()V

    goto :goto_0

    :cond_1
    iget-object v4, p0, LmX0;->w:LvJ0;

    iput-boolean v1, v4, LvJ0;->e:Z

    invoke-virtual {v0, v1}, LyJ0;->f(Z)V

    iput-object p4, p0, LmX0;->F:Lkotlin/jvm/functions/Function1;

    iput-wide p1, p0, LmX0;->G:J

    iput p3, p0, LmX0;->H:F

    invoke-interface {v3}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object p1

    iget-object p2, p1, LMj1;->f:LLj1;

    iget-object p1, p1, LMj1;->a:LnX1;

    iget-object p3, p0, LmX0;->I:LlX0;

    invoke-virtual {p1, v2, p2, p3}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    :goto_0
    sget-object p1, LrJ0;->e:LrJ0;

    iput-object p1, v0, LyJ0;->d:LrJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object p1

    iget-boolean p1, p1, LYT0;->k:Z

    if-eqz p1, :cond_3

    iget-boolean p1, v0, LyJ0;->k:Z

    if-nez p1, :cond_2

    iget-boolean p1, v0, LyJ0;->j:Z

    if-eqz p1, :cond_3

    :cond_2
    invoke-virtual {p0}, LmX0;->requestLayout()V

    :cond_3
    const/4 p1, 0x1

    iput-boolean p1, p0, LmX0;->k:Z

    return-void
.end method
