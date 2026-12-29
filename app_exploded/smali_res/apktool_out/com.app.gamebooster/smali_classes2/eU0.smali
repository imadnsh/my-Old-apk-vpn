.class public final LeU0;
.super Leo1;
.source "SourceFile"

# interfaces
.implements LiX0;
.implements Lu7;
.implements Ld21;


# instance fields
.field public A:Z

.field public final f:LyJ0;

.field public g:Z

.field public h:I

.field public i:I

.field public j:LtJ0;

.field public k:Z

.field public l:Z

.field public m:LqE;

.field public n:J

.field public o:Lkotlin/jvm/functions/Function1;

.field public p:LcU0;

.field public final q:LvJ0;

.field public final r:LX31;

.field public s:Z

.field public t:Z

.field public final u:LdU0;

.field public v:Z

.field public w:Ljava/lang/Object;

.field public x:J

.field public final y:LdU0;

.field public final z:LdU0;


# direct methods
.method public constructor <init>(LyJ0;)V
    .locals 3

    invoke-direct {p0}, Leo1;-><init>()V

    iput-object p1, p0, LeU0;->f:LyJ0;

    const v0, 0x7fffffff

    iput v0, p0, LeU0;->h:I

    iput v0, p0, LeU0;->i:I

    sget-object v0, LtJ0;->c:LtJ0;

    iput-object v0, p0, LeU0;->j:LtJ0;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LeU0;->n:J

    sget-object v0, LcU0;->c:LcU0;

    iput-object v0, p0, LeU0;->p:LcU0;

    new-instance v0, LvJ0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LvJ0;-><init>(Lu7;I)V

    iput-object v0, p0, LeU0;->q:LvJ0;

    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v1, v1, [LeU0;

    invoke-direct {v0, v1}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v0, p0, LeU0;->r:LX31;

    const/4 v0, 0x1

    iput-boolean v0, p0, LeU0;->s:Z

    new-instance v1, LdU0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LdU0;-><init>(LeU0;I)V

    iput-object v1, p0, LeU0;->u:LdU0;

    iput-boolean v0, p0, LeU0;->v:Z

    iget-object p1, p1, LyJ0;->p:LmX0;

    iget-object p1, p1, LmX0;->q:Ljava/lang/Object;

    iput-object p1, p0, LeU0;->w:Ljava/lang/Object;

    const/4 p1, 0x0

    const/16 v0, 0xf

    invoke-static {p1, p1, v0}, LtE;->b(III)J

    move-result-wide v0

    iput-wide v0, p0, LeU0;->x:J

    new-instance p1, LdU0;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LdU0;-><init>(LeU0;I)V

    iput-object p1, p0, LeU0;->y:LdU0;

    new-instance p1, LdU0;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LdU0;-><init>(LeU0;I)V

    iput-object p1, p0, LeU0;->z:LdU0;

    return-void
.end method


# virtual methods
.method public final A0(J)Z
    .locals 12

    iget-object v0, p0, LeU0;->f:LyJ0;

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

    goto/16 :goto_9

    :cond_0
    :goto_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    iget-boolean v4, v2, Landroidx/compose/ui/node/LayoutNode;->F:Z

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-nez v4, :cond_2

    if-eqz v3, :cond_1

    iget-boolean v3, v3, Landroidx/compose/ui/node/LayoutNode;->F:Z

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    move v3, v6

    goto :goto_2

    :cond_2
    :goto_1
    move v3, v5

    :goto_2
    iput-boolean v3, v2, Landroidx/compose/ui/node/LayoutNode;->F:Z

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v3, v3, LyJ0;->e:Z

    if-nez v3, :cond_6

    iget-object v3, p0, LeU0;->m:LqE;

    if-nez v3, :cond_3

    move v3, v6

    goto :goto_3

    :cond_3
    iget-wide v3, v3, LqE;->a:J

    invoke-static {v3, v4, p1, p2}, LqE;->b(JJ)Z

    move-result v3

    :goto_3
    if-nez v3, :cond_4

    goto :goto_4

    :cond_4
    iget-object p1, v2, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p1, :cond_5

    check-cast p1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1, v2, v5}, Landroidx/compose/ui/platform/AndroidComposeView;->i(Landroidx/compose/ui/node/LayoutNode;Z)V

    :cond_5
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->a0()V

    return v6

    :cond_6
    :goto_4
    new-instance v3, LqE;

    invoke-direct {v3, p1, p2}, LqE;-><init>(J)V

    iput-object v3, p0, LeU0;->m:LqE;

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    iget-object v3, p0, LeU0;->q:LvJ0;

    iput-boolean v6, v3, LvJ0;->d:Z

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v2

    iget-object v3, v2, LX31;->a:[Ljava/lang/Object;

    iget v2, v2, LX31;->c:I

    move v4, v6

    :goto_5
    if-ge v4, v2, :cond_7

    aget-object v7, v3, v4

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v7, v7, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, v7, LeU0;->q:LvJ0;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_7
    iget-boolean v2, p0, LeU0;->l:Z

    const-wide v3, 0xffffffffL

    const/16 v7, 0x20

    if-eqz v2, :cond_8

    iget-wide v8, p0, Leo1;->c:J

    goto :goto_6

    :cond_8
    const/high16 v2, -0x80000000

    int-to-long v8, v2

    shl-long v10, v8, v7

    and-long/2addr v8, v3

    or-long/2addr v8, v10

    :goto_6
    iput-boolean v5, p0, LeU0;->l:Z

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v2

    invoke-virtual {v2}, Lk91;->S0()LaU0;

    move-result-object v2

    if-eqz v2, :cond_9

    move v10, v5

    goto :goto_7

    :cond_9
    move v10, v6

    :goto_7
    if-nez v10, :cond_a

    const-string v10, "Lookahead result from lookaheadRemeasure cannot be null"

    invoke-static {v10}, Lsw0;->b(Ljava/lang/String;)V

    :cond_a
    invoke-virtual {v0, p1, p2}, LyJ0;->c(J)V

    iget p1, v2, Leo1;->a:I

    iget p2, v2, Leo1;->b:I

    int-to-long v10, p1

    shl-long/2addr v10, v7

    int-to-long p1, p2

    and-long/2addr p1, v3

    or-long/2addr p1, v10

    invoke-virtual {p0, p1, p2}, Leo1;->r0(J)V

    shr-long p1, v8, v7

    long-to-int p1, p1

    iget p2, v2, Leo1;->a:I

    if-ne p1, p2, :cond_c

    and-long p1, v8, v3

    long-to-int p1, p1

    iget p2, v2, Leo1;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq p1, p2, :cond_b

    goto :goto_8

    :cond_b
    return v6

    :cond_c
    :goto_8
    return v5

    :goto_9
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final E(I)I
    .locals 1

    invoke-virtual {p0}, LeU0;->x0()V

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public final J()LCw0;
    .locals 1

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    return-object v0
.end method

.method public final L(I)I
    .locals 1

    invoke-virtual {p0}, LeU0;->x0()V

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, LSy0;->L(I)I

    move-result p1

    return p1
.end method

.method public final M()I
    .locals 1

    iget v0, p0, LeU0;->i:I

    return v0
.end method

.method public final N(I)I
    .locals 1

    invoke-virtual {p0}, LeU0;->x0()V

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 5

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v1, v1, LyJ0;->d:LrJ0;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    sget-object v3, LrJ0;->b:LrJ0;

    if-eq v1, v3, :cond_2

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v1, LyJ0;->d:LrJ0;

    :cond_1
    sget-object v1, LrJ0;->d:LrJ0;

    if-ne v2, v1, :cond_3

    :cond_2
    const/4 v1, 0x0

    iput-boolean v1, v0, LyJ0;->b:Z

    :cond_3
    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_9

    iget-object v2, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v3, p0, LeU0;->j:LtJ0;

    sget-object v4, LtJ0;->c:LtJ0;

    if-eq v3, v4, :cond_5

    iget-boolean v1, v1, Landroidx/compose/ui/node/LayoutNode;->F:Z

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    const-string v1, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_5
    :goto_1
    iget-object v1, v2, LyJ0;->d:LrJ0;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_8

    const/4 v3, 0x1

    if-eq v1, v3, :cond_8

    const/4 v3, 0x2

    if-eq v1, v3, :cond_7

    const/4 v3, 0x3

    if-ne v1, v3, :cond_6

    goto :goto_2

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v2, LyJ0;->d:LrJ0;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_2
    sget-object v1, LtJ0;->b:LtJ0;

    goto :goto_3

    :cond_8
    sget-object v1, LtJ0;->a:LtJ0;

    :goto_3
    iput-object v1, p0, LeU0;->j:LtJ0;

    goto :goto_4

    :cond_9
    sget-object v1, LtJ0;->c:LtJ0;

    iput-object v1, p0, LeU0;->j:LtJ0;

    :goto_4
    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v2, LtJ0;->c:LtJ0;

    if-ne v1, v2, :cond_a

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_a
    invoke-virtual {p0, p1, p2}, LeU0;->A0(J)Z

    return-object p0
.end method

.method public final V(Lt7;)V
    .locals 4

    iget-object v0, p0, LeU0;->f:LyJ0;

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

    iget-object v3, v3, LyJ0;->q:LeU0;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, v3}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final a()LvJ0;
    .locals 1

    iget-object v0, p0, LeU0;->q:LvJ0;

    return-object v0
.end method

.method public final c(I)I
    .locals 1

    invoke-virtual {p0}, LeU0;->x0()V

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public final g0()V
    .locals 3

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-static {v0, v1, v2}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void
.end method

.method public final i0()I
    .locals 1

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Leo1;->i0()I

    move-result v0

    return v0
.end method

.method public final j()Lu7;
    .locals 1

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LyJ0;->q:LeU0;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final l0()I
    .locals 1

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Leo1;->l0()I

    move-result v0

    return v0
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-virtual {p0, p1, p2, p4}, LeU0;->z0(JLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final requestLayout()V
    .locals 2

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LeU0;->w:Ljava/lang/Object;

    return-object v0
.end method

.method public final t0()Z
    .locals 2

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-boolean v0, v0, LyJ0;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final u0(Z)V
    .locals 4

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LeU0;->t0()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    if-nez p1, :cond_1

    invoke-virtual {p0}, LeU0;->t0()Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LcU0;->c:LcU0;

    iput-object p1, p0, LeU0;->p:LcU0;

    iget-object p1, p0, LeU0;->f:LyJ0;

    iget-object p1, p1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p1

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_2

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v2, LyJ0;->q:LeU0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LeU0;->u0(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public final v(Z)V
    .locals 3

    iget-object v0, p0, LeU0;->f:LyJ0;

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v1

    invoke-virtual {v1}, Lk91;->S0()LaU0;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-boolean v1, v1, LYT0;->i:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-boolean p1, v0, LYT0;->i:Z

    :cond_1
    return-void
.end method

.method public final v0()V
    .locals 7

    iget-object v0, p0, LeU0;->p:LcU0;

    iget-object v1, p0, LeU0;->f:LyJ0;

    iget-boolean v2, v1, LyJ0;->c:Z

    iget-object v3, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v2, :cond_0

    sget-object v2, LcU0;->b:LcU0;

    iput-object v2, p0, LeU0;->p:LcU0;

    goto :goto_0

    :cond_0
    sget-object v2, LcU0;->a:LcU0;

    iput-object v2, p0, LeU0;->p:LcU0;

    :goto_0
    sget-object v2, LcU0;->a:LcU0;

    if-eq v0, v2, :cond_1

    iget-boolean v0, v1, LyJ0;->e:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x6

    const/4 v1, 0x1

    invoke-static {v3, v1, v0}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_1
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_4

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->q:LeU0;

    if-eqz v4, :cond_3

    iget v5, v4, LeU0;->i:I

    const v6, 0x7fffffff

    if-eq v5, v6, :cond_2

    invoke-virtual {v4}, LeU0;->v0()V

    invoke-static {v3}, Landroidx/compose/ui/node/LayoutNode;->Z(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Error: Child node\'s lookahead pass delegate cannot be null when in a lookahead scope."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    return-void
.end method

.method public final w()V
    .locals 10

    const/4 v0, 0x1

    iput-boolean v0, p0, LeU0;->t:Z

    iget-object v0, p0, LeU0;->q:LvJ0;

    invoke-virtual {v0}, LvJ0;->h()V

    iget-object v1, p0, LeU0;->f:LyJ0;

    iget-boolean v2, v1, LyJ0;->f:Z

    iget-object v3, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v2

    iget-object v5, v2, LX31;->a:[Ljava/lang/Object;

    iget v2, v2, LX31;->c:I

    move v6, v4

    :goto_0
    if-ge v6, v2, :cond_2

    aget-object v7, v5, v6

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    iget-object v8, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v9, v8, LyJ0;->e:Z

    if-eqz v9, :cond_1

    invoke-virtual {v7}, Landroidx/compose/ui/node/LayoutNode;->t()LtJ0;

    move-result-object v7

    sget-object v9, LtJ0;->a:LtJ0;

    if-ne v7, v9, :cond_1

    iget-object v7, v8, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v8, LyJ0;->q:LeU0;

    if-eqz v8, :cond_0

    iget-object v8, v8, LeU0;->m:LqE;

    goto :goto_1

    :cond_0
    const/4 v8, 0x0

    :goto_1
    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v8, v8, LqE;->a:J

    invoke-virtual {v7, v8, v9}, LeU0;->A0(J)Z

    move-result v7

    if-eqz v7, :cond_1

    const/4 v7, 0x7

    invoke-static {v3, v4, v7}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, LeU0;->J()LCw0;

    move-result-object v2

    iget-object v2, v2, LCw0;->S:LBw0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean v5, v1, LyJ0;->g:Z

    if-nez v5, :cond_3

    iget-boolean v5, v2, LYT0;->k:Z

    if-nez v5, :cond_5

    iget-boolean v5, v1, LyJ0;->f:Z

    if-eqz v5, :cond_5

    :cond_3
    iput-boolean v4, v1, LyJ0;->f:Z

    iget-object v5, v1, LyJ0;->d:LrJ0;

    sget-object v6, LrJ0;->d:LrJ0;

    iput-object v6, v1, LyJ0;->d:LrJ0;

    invoke-virtual {v1, v4}, LyJ0;->i(Z)V

    invoke-static {v3}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v6

    invoke-interface {v6}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v6

    iget-object v7, v6, LMj1;->h:LLj1;

    iget-object v6, v6, LMj1;->a:LnX1;

    iget-object v8, p0, LeU0;->u:LdU0;

    invoke-virtual {v6, v3, v7, v8}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iput-object v5, v1, LyJ0;->d:LrJ0;

    iget-boolean v3, v1, LyJ0;->m:Z

    if-eqz v3, :cond_4

    iget-boolean v2, v2, LYT0;->k:Z

    if-eqz v2, :cond_4

    invoke-virtual {p0}, LeU0;->requestLayout()V

    :cond_4
    iput-boolean v4, v1, LyJ0;->g:Z

    :cond_5
    iget-boolean v1, v0, LvJ0;->b:Z

    if-eqz v1, :cond_6

    invoke-virtual {v0}, LvJ0;->e()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v0}, LvJ0;->g()V

    :cond_6
    iput-boolean v4, p0, LeU0;->t:Z

    return-void
.end method

.method public final w0()V
    .locals 7

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget v1, v0, LyJ0;->o:I

    if-lez v1, :cond_3

    iget-object v0, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_3

    aget-object v4, v1, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v6, v5, LyJ0;->m:Z

    if-nez v6, :cond_0

    iget-boolean v6, v5, LyJ0;->n:Z

    if-eqz v6, :cond_1

    :cond_0
    iget-boolean v6, v5, LyJ0;->f:Z

    if-nez v6, :cond_1

    invoke-virtual {v4, v2}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    :cond_1
    iget-object v4, v5, LyJ0;->q:LeU0;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, LeU0;->w0()V

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final x0()V
    .locals 4

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v2, 0x0

    const/4 v3, 0x7

    invoke-static {v1, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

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
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, LeU0;->A:Z

    iget-object v1, p0, LeU0;->f:LyJ0;

    iget-object v2, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    iget-object v3, p0, LeU0;->p:LcU0;

    sget-object v4, LcU0;->a:LcU0;

    const/4 v5, 0x0

    if-eq v3, v4, :cond_0

    iget-boolean v4, v1, LyJ0;->c:Z

    if-eqz v4, :cond_1

    :cond_0
    sget-object v4, LcU0;->b:LcU0;

    if-eq v3, v4, :cond_2

    iget-boolean v1, v1, LyJ0;->c:Z

    if-eqz v1, :cond_2

    :cond_1
    invoke-virtual {p0}, LeU0;->v0()V

    iget-boolean v1, p0, LeU0;->g:Z

    if-eqz v1, :cond_2

    if-eqz v2, :cond_2

    invoke-virtual {v2, v5}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    :cond_2
    if-eqz v2, :cond_5

    iget-object v1, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v2, p0, LeU0;->g:Z

    if-nez v2, :cond_6

    iget-object v2, v1, LyJ0;->d:LrJ0;

    sget-object v3, LrJ0;->c:LrJ0;

    if-eq v2, v3, :cond_3

    sget-object v3, LrJ0;->d:LrJ0;

    if-ne v2, v3, :cond_6

    :cond_3
    iget v2, p0, LeU0;->i:I

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_4

    goto :goto_0

    :cond_4
    const-string v2, "Place was called on a node which was placed already"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget v2, v1, LyJ0;->h:I

    iput v2, p0, LeU0;->i:I

    add-int/2addr v2, v0

    iput v2, v1, LyJ0;->h:I

    goto :goto_1

    :cond_5
    iput v5, p0, LeU0;->i:I

    :cond_6
    :goto_1
    invoke-virtual {p0}, LeU0;->w()V

    return-void
.end method

.method public final z0(JLkotlin/jvm/functions/Function1;)V
    .locals 9

    iget-object v0, p0, LeU0;->f:LyJ0;

    iget-object v1, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    if-eqz v4, :cond_0

    iget-object v4, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->d:LrJ0;

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    sget-object v5, LrJ0;->d:LrJ0;

    const/4 v6, 0x0

    if-ne v4, v5, :cond_1

    iput-boolean v6, v0, LyJ0;->c:Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    :goto_1
    iget-boolean v4, v2, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v4, :cond_2

    const-string v4, "place is called on a deactivated node"

    invoke-static {v4}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    iput-object v5, v0, LyJ0;->d:LrJ0;

    const/4 v4, 0x1

    iput-boolean v4, p0, LeU0;->k:Z

    iput-boolean v6, p0, LeU0;->A:Z

    iget-wide v7, p0, LeU0;->n:J

    invoke-static {p1, p2, v7, v8}, Lyx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_5

    iget-boolean v5, v0, LyJ0;->n:Z

    if-nez v5, :cond_3

    iget-boolean v5, v0, LyJ0;->m:Z

    if-eqz v5, :cond_4

    :cond_3
    iput-boolean v4, v0, LyJ0;->f:Z

    :cond_4
    invoke-virtual {p0}, LeU0;->w0()V

    :cond_5
    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v5

    iput-wide p1, p0, LeU0;->n:J

    iget-boolean v7, v0, LyJ0;->f:Z

    if-nez v7, :cond_7

    iget-object v7, p0, LeU0;->p:LcU0;

    sget-object v8, LcU0;->c:LcU0;

    if-eq v7, v8, :cond_6

    goto :goto_2

    :cond_6
    move v4, v6

    :goto_2
    if-eqz v4, :cond_7

    invoke-virtual {v0}, LyJ0;->a()Lk91;

    move-result-object v2

    invoke-virtual {v2}, Lk91;->S0()LaU0;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v4, v2, Leo1;->e:J

    invoke-static {p1, p2, v4, v5}, Lyx0;->c(JJ)J

    move-result-wide p1

    invoke-virtual {v2, p1, p2}, LaU0;->L0(J)V

    invoke-virtual {p0}, LeU0;->y0()V

    goto :goto_3

    :cond_7
    invoke-virtual {v0, v6}, LyJ0;->h(Z)V

    iget-object p1, p0, LeU0;->q:LvJ0;

    iput-boolean v6, p1, LvJ0;->e:Z

    invoke-interface {v5}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object p1

    iget-object p2, p0, LeU0;->z:LdU0;

    iget-object v4, p1, LMj1;->g:LLj1;

    iget-object p1, p1, LMj1;->a:LnX1;

    invoke-virtual {p1, v2, v4, p2}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    :goto_3
    iput-object p3, p0, LeU0;->o:Lkotlin/jvm/functions/Function1;

    sget-object p1, LrJ0;->e:LrJ0;

    iput-object p1, v0, LyJ0;->d:LrJ0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_4
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    throw v3
.end method
