.class public final LkX0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/compose/ui/node/LayoutNode;

.field public final b:LHS;

.field public c:Z

.field public d:Z

.field public final e:LbA2;

.field public final f:LX31;

.field public final g:J

.field public final h:LX31;

.field public i:LqE;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    new-instance p1, LHS;

    const/16 v0, 0x1d

    invoke-direct {p1, v0}, LHS;-><init>(I)V

    iput-object p1, p0, LkX0;->b:LHS;

    new-instance p1, LbA2;

    const/16 v0, 0x19

    invoke-direct {p1, v0}, LbA2;-><init>(I)V

    iput-object p1, p0, LkX0;->e:LbA2;

    new-instance p1, LX31;

    const/16 v0, 0x10

    new-array v1, v0, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {p1, v1}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LkX0;->f:LX31;

    const-wide/16 v1, 0x1

    iput-wide v1, p0, LkX0;->g:J

    new-instance p1, LX31;

    new-array v0, v0, [LjX0;

    invoke-direct {p1, v0}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LkX0;->h:LX31;

    return-void
.end method

.method public static b(Landroidx/compose/ui/node/LayoutNode;LqE;)Z
    .locals 5

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    if-eqz p1, :cond_2

    if-eqz v0, :cond_1

    iget-object v0, v1, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v3, p1, LqE;->a:J

    invoke-virtual {v0, v3, v4}, LeU0;->A0(J)Z

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v2

    goto :goto_1

    :cond_2
    iget-object p1, v1, LyJ0;->q:LeU0;

    if-eqz p1, :cond_3

    iget-object v1, p1, LeU0;->m:LqE;

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v0, v1, LqE;->a:J

    invoke-virtual {p1, v0, v1}, LeU0;->A0(J)Z

    move-result p1

    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz p1, :cond_6

    if-eqz v0, :cond_6

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x3

    if-nez v1, :cond_4

    invoke-static {v0, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return p1

    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->t()LtJ0;

    move-result-object v1

    sget-object v4, LtJ0;->a:LtJ0;

    if-ne v1, v4, :cond_5

    invoke-static {v0, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return p1

    :cond_5
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->t()LtJ0;

    move-result-object p0

    sget-object v1, LtJ0;->b:LtJ0;

    if-ne p0, v1, :cond_6

    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    :cond_6
    return p1
.end method

.method public static c(Landroidx/compose/ui/node/LayoutNode;LqE;)Z
    .locals 4

    if-eqz p1, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v1, LtJ0;->c:LtJ0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-wide v1, p1, LqE;->a:J

    invoke-virtual {v0, v1, v2}, LmX0;->A0(J)Z

    move-result p1

    goto :goto_1

    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p1, p1, LyJ0;->p:LmX0;

    iget-boolean v0, p1, LmX0;->j:Z

    if-eqz v0, :cond_2

    iget-wide v0, p1, Leo1;->d:J

    new-instance p1, LqE;

    invoke-direct {p1, v0, v1}, LqE;-><init>(J)V

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_4

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v1, LtJ0;->c:LtJ0;

    if-ne v0, v1, :cond_3

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-wide v1, p1, LqE;->a:J

    invoke-virtual {v0, v1, v2}, LmX0;->A0(J)Z

    move-result p1

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz p1, :cond_6

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v1

    sget-object v2, LtJ0;->a:LtJ0;

    const/4 v3, 0x0

    if-ne v1, v2, :cond_5

    const/4 p0, 0x3

    invoke-static {v0, v3, p0}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return p1

    :cond_5
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object p0

    sget-object v1, LtJ0;->b:LtJ0;

    if-ne p0, v1, :cond_6

    invoke-virtual {v0, v3}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_6
    return p1
.end method

.method public static h(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->t()LtJ0;

    move-result-object v0

    sget-object v1, LtJ0;->c:LtJ0;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p0, p0, LyJ0;->q:LeU0;

    if-eqz p0, :cond_1

    iget-object p0, p0, LeU0;->q:LvJ0;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, LvJ0;->e()Z

    move-result p0

    if-ne p0, v2, :cond_1

    :cond_0
    return v2

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static i(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v0

    sget-object v1, LtJ0;->c:LtJ0;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-object v0, v0, LmX0;->w:LvJ0;

    invoke-virtual {v0}, LvJ0;->e()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->d:LrJ0;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    sget-object v1, LrJ0;->a:LrJ0;

    if-ne v0, v1, :cond_4

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_4
    :goto_1
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a(Z)V
    .locals 7

    const/4 v0, 0x1

    iget-object v1, p0, LkX0;->e:LbA2;

    if-eqz p1, :cond_0

    iget-object p1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast p1, LX31;

    iget-object v2, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget v3, v2, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v3, :cond_0

    invoke-virtual {p1}, LX31;->h()V

    invoke-virtual {p1, v2}, LX31;->b(Ljava/lang/Object;)V

    iput-boolean v0, v2, Landroidx/compose/ui/node/LayoutNode;->P:Z

    :cond_0
    iget-object p1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast p1, LX31;

    iget v2, p1, LX31;->c:I

    if-eqz v2, :cond_6

    sget-object v3, Lmb0;->e:Lmb0;

    iget-object v4, p1, LX31;->a:[Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-static {v4, v3, v5, v2}, Lli;->L0([Ljava/lang/Object;Ljava/util/Comparator;II)V

    iget v2, p1, LX31;->c:I

    iget-object v3, v1, LbA2;->b:Ljava/lang/Object;

    check-cast v3, [Landroidx/compose/ui/node/LayoutNode;

    if-eqz v3, :cond_1

    array-length v4, v3

    if-ge v4, v2, :cond_2

    :cond_1
    const/16 v3, 0x10

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v3

    new-array v3, v3, [Landroidx/compose/ui/node/LayoutNode;

    :cond_2
    const/4 v4, 0x0

    iput-object v4, v1, LbA2;->b:Ljava/lang/Object;

    :goto_0
    if-ge v5, v2, :cond_3

    iget-object v6, p1, LX31;->a:[Ljava/lang/Object;

    aget-object v6, v6, v5

    aput-object v6, v3, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, LX31;->h()V

    sub-int/2addr v2, v0

    :goto_1
    const/4 p1, -0x1

    if-ge p1, v2, :cond_5

    aget-object p1, v3, v2

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean v0, p1, Landroidx/compose/ui/node/LayoutNode;->P:Z

    if-eqz v0, :cond_4

    invoke-static {p1}, LbA2;->J(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_4
    aput-object v4, v3, v2

    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    :cond_5
    iput-object v3, v1, LbA2;->b:Ljava/lang/Object;

    :cond_6
    return-void
.end method

.method public final d()V
    .locals 8

    iget-object v0, p0, LkX0;->h:LX31;

    iget v1, v0, LX31;->c:I

    if-eqz v1, :cond_3

    iget-object v2, v0, LX31;->a:[Ljava/lang/Object;

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v2, v3

    check-cast v4, LjX0;

    iget-object v5, v4, LjX0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-boolean v6, v4, LjX0;->c:Z

    iget-object v7, v4, LjX0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v5

    if-eqz v5, :cond_1

    iget-boolean v4, v4, LjX0;->b:Z

    const/4 v5, 0x2

    if-nez v4, :cond_0

    invoke-static {v7, v6, v5}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    goto :goto_1

    :cond_0
    invoke-static {v7, v6, v5}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, LX31;->h()V

    :cond_3
    return-void
.end method

.method public final e(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 5

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p1

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_2

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object v3

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    iget-boolean v3, v2, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v3, :cond_1

    iget-object v3, p0, LkX0;->b:LHS;

    invoke-virtual {v3, v2}, LHS;->u(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->M()V

    :cond_0
    invoke-virtual {p0, v2}, LkX0;->e(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final f(Landroidx/compose/ui/node/LayoutNode;Z)V
    .locals 1

    iget-boolean v0, p0, LkX0;->c:Z

    if-nez v0, :cond_0

    const-string v0, "forceMeasureTheSubtree should be executed during the measureAndLayout pass"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    if-eqz p2, :cond_1

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_2

    const-string v0, "node not yet measured"

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {p0, p1, p2}, LkX0;->g(Landroidx/compose/ui/node/LayoutNode;Z)V

    return-void
.end method

.method public final g(Landroidx/compose/ui/node/LayoutNode;Z)V
    .locals 8

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_8

    aget-object v4, v1, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    const/4 v5, 0x1

    if-nez p2, :cond_0

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v6

    sget-object v7, LtJ0;->a:LtJ0;

    if-eq v6, v7, :cond_1

    iget-object v6, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v6, v6, LyJ0;->p:LmX0;

    iget-object v6, v6, LmX0;->w:LvJ0;

    invoke-virtual {v6}, LvJ0;->e()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_7

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->t()LtJ0;

    move-result-object v6

    sget-object v7, LtJ0;->a:LtJ0;

    if-eq v6, v7, :cond_1

    iget-object v6, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v6, v6, LyJ0;->q:LeU0;

    if-eqz v6, :cond_7

    iget-object v6, v6, LeU0;->q:LvJ0;

    if-eqz v6, :cond_7

    invoke-virtual {v6}, LvJ0;->e()Z

    move-result v6

    if-ne v6, v5, :cond_7

    :cond_1
    :goto_1
    invoke-static {v4}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v6

    iget-object v7, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v6, :cond_3

    if-nez p2, :cond_3

    iget-boolean v6, v7, LyJ0;->e:Z

    if-eqz v6, :cond_2

    iget-object v6, p0, LkX0;->b:LHS;

    invoke-virtual {v6, v4}, LHS;->u(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {p0, v4, v5, v2}, LkX0;->m(Landroidx/compose/ui/node/LayoutNode;ZZ)Z

    goto :goto_2

    :cond_2
    invoke-virtual {p0, v4, v5}, LkX0;->f(Landroidx/compose/ui/node/LayoutNode;Z)V

    :cond_3
    :goto_2
    if-eqz p2, :cond_4

    iget-boolean v5, v7, LyJ0;->e:Z

    goto :goto_3

    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v5

    :goto_3
    if-eqz v5, :cond_5

    invoke-virtual {p0, v4, p2, v2}, LkX0;->m(Landroidx/compose/ui/node/LayoutNode;ZZ)Z

    :cond_5
    if-eqz p2, :cond_6

    iget-boolean v5, v7, LyJ0;->e:Z

    goto :goto_4

    :cond_6
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v5

    :goto_4
    if-nez v5, :cond_7

    invoke-virtual {p0, v4, p2}, LkX0;->g(Landroidx/compose/ui/node/LayoutNode;Z)V

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_8
    if-eqz p2, :cond_9

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    goto :goto_5

    :cond_9
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    :goto_5
    if-eqz v0, :cond_a

    invoke-virtual {p0, p1, p2, v2}, LkX0;->m(Landroidx/compose/ui/node/LayoutNode;ZZ)Z

    :cond_a
    return-void
.end method

.method public final j(Lu8;)Z
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, LkX0;->b:LHS;

    iget-object v2, v1, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v3

    if-nez v3, :cond_0

    const-string v3, "performMeasureAndLayout called with unattached root"

    invoke-static {v3}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "performMeasureAndLayout called with unplaced root"

    invoke-static {v3}, Lsw0;->a(Ljava/lang/String;)V

    :cond_1
    iget-boolean v3, v1, LkX0;->c:Z

    if-eqz v3, :cond_2

    const-string v3, "performMeasureAndLayout called during measure layout"

    invoke-static {v3}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    iget-object v3, v1, LkX0;->i:LqE;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_d

    iput-boolean v5, v1, LkX0;->c:Z

    iput-boolean v5, v1, LkX0;->d:Z

    :try_start_0
    invoke-virtual {v0}, LHS;->J()Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v6, v0, LHS;->a:Ljava/lang/Object;

    check-cast v6, LK71;

    if-eqz v3, :cond_b

    move v3, v4

    :cond_3
    :goto_0
    :try_start_1
    iget-object v7, v0, LHS;->c:Ljava/lang/Object;

    check-cast v7, LK71;

    iget-object v8, v0, LHS;->b:Ljava/lang/Object;

    check-cast v8, LK71;

    iget-object v9, v6, LK71;->b:Ljava/lang/Object;

    check-cast v9, LFX1;

    invoke-virtual {v9}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_5

    iget-object v7, v6, LK71;->b:Ljava/lang/Object;

    check-cast v7, LFX1;

    invoke-virtual {v7}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v6, v7}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v8, v7, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v8, :cond_4

    move v8, v5

    goto :goto_1

    :cond_4
    move v8, v4

    :goto_1
    move v9, v4

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_5
    iget-object v9, v8, LK71;->b:Ljava/lang/Object;

    check-cast v9, LFX1;

    invoke-virtual {v9}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_7

    iget-object v7, v8, LK71;->b:Ljava/lang/Object;

    check-cast v7, LFX1;

    invoke-virtual {v7}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v8, v7}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v8, v7, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v8, :cond_6

    move v8, v5

    goto :goto_2

    :cond_6
    move v8, v4

    :goto_2
    move v9, v5

    goto :goto_3

    :cond_7
    iget-object v8, v7, LK71;->b:Ljava/lang/Object;

    check-cast v8, LFX1;

    invoke-virtual {v8}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_a

    iget-object v8, v7, LK71;->b:Ljava/lang/Object;

    check-cast v8, LFX1;

    invoke-virtual {v8}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v7, v8}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move v9, v5

    move-object v7, v8

    move v8, v4

    :goto_3
    invoke-virtual {v1, v7, v8, v9}, LkX0;->m(Landroidx/compose/ui/node/LayoutNode;ZZ)Z

    move-result v8

    if-nez v9, :cond_9

    iget-object v9, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v9, v9, LyJ0;->f:Z

    if-eqz v9, :cond_8

    sget-object v9, Ljz0;->b:Ljz0;

    invoke-virtual {v0, v7, v9}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :cond_8
    invoke-virtual {v7}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v9

    if-eqz v9, :cond_9

    sget-object v9, Ljz0;->d:Ljz0;

    invoke-virtual {v0, v7, v9}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :cond_9
    if-ne v7, v2, :cond_3

    if-eqz v8, :cond_3

    move v3, v5

    goto/16 :goto_0

    :cond_a
    if-eqz p1, :cond_c

    invoke-virtual/range {p1 .. p1}, Lu8;->invoke()Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :cond_b
    move v3, v4

    :cond_c
    :goto_4
    iput-boolean v4, v1, LkX0;->c:Z

    iput-boolean v4, v1, LkX0;->d:Z

    goto :goto_6

    :goto_5
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    iput-boolean v4, v1, LkX0;->c:Z

    iput-boolean v4, v1, LkX0;->d:Z

    throw v0

    :cond_d
    move v3, v4

    :goto_6
    iget-object v0, v1, LkX0;->f:LX31;

    iget-object v2, v0, LX31;->a:[Ljava/lang/Object;

    iget v6, v0, LX31;->c:I

    move v7, v4

    :goto_7
    if-ge v7, v6, :cond_19

    aget-object v8, v2, v7

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    iget-object v8, v8, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v9, v8, LqN;->d:Ljava/lang/Object;

    check-cast v9, LCw0;

    const/high16 v10, 0x400000

    invoke-static {v10}, Lm91;->h(I)Z

    move-result v11

    if-eqz v11, :cond_e

    iget-object v12, v9, LCw0;->R:Lw52;

    goto :goto_8

    :cond_e
    iget-object v12, v9, LCw0;->R:Lw52;

    invoke-virtual {v12}, Lg11;->getParent$ui()Lg11;

    move-result-object v12

    if-nez v12, :cond_f

    goto/16 :goto_f

    :cond_f
    :goto_8
    sget-object v13, Lk91;->M:LBI1;

    invoke-virtual {v9, v11}, Lk91;->W0(Z)Lg11;

    move-result-object v9

    :goto_9
    if-eqz v9, :cond_18

    invoke-virtual {v9}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v11

    and-int/2addr v11, v10

    if-eqz v11, :cond_18

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v10

    if-eqz v11, :cond_17

    const/4 v11, 0x0

    move-object v13, v9

    move-object v14, v11

    :goto_a
    if-eqz v13, :cond_17

    instance-of v15, v13, LTI0;

    if-eqz v15, :cond_10

    check-cast v13, LTI0;

    iget-object v15, v8, LqN;->d:Ljava/lang/Object;

    check-cast v15, LCw0;

    invoke-interface {v13, v15}, LTI0;->N(LYI0;)V

    goto :goto_e

    :cond_10
    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v15

    and-int/2addr v15, v10

    if-eqz v15, :cond_16

    instance-of v15, v13, LLQ;

    if-eqz v15, :cond_16

    move-object v15, v13

    check-cast v15, LLQ;

    iget-object v15, v15, LLQ;->b:Lg11;

    :goto_b
    if-eqz v15, :cond_15

    invoke-virtual {v15}, Lg11;->getKindSet$ui()I

    move-result v16

    and-int v16, v16, v10

    if-eqz v16, :cond_14

    add-int/lit8 v4, v4, 0x1

    if-ne v4, v5, :cond_11

    move-object v13, v15

    goto :goto_c

    :cond_11
    if-nez v14, :cond_12

    new-instance v14, LX31;

    const/16 v10, 0x10

    new-array v10, v10, [Lg11;

    invoke-direct {v14, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_12
    if-eqz v13, :cond_13

    invoke-virtual {v14, v13}, LX31;->b(Ljava/lang/Object;)V

    move-object v13, v11

    :cond_13
    invoke-virtual {v14, v15}, LX31;->b(Ljava/lang/Object;)V

    :cond_14
    :goto_c
    invoke-virtual {v15}, Lg11;->getChild$ui()Lg11;

    move-result-object v15

    const/high16 v10, 0x400000

    goto :goto_b

    :cond_15
    if-ne v4, v5, :cond_16

    :goto_d
    const/4 v4, 0x0

    const/high16 v10, 0x400000

    goto :goto_a

    :cond_16
    :goto_e
    invoke-static {v14}, LIK1;->M(LX31;)Lg11;

    move-result-object v13

    goto :goto_d

    :cond_17
    if-eq v9, v12, :cond_18

    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    const/4 v4, 0x0

    const/high16 v10, 0x400000

    goto :goto_9

    :cond_18
    :goto_f
    add-int/lit8 v7, v7, 0x1

    const/4 v4, 0x0

    goto/16 :goto_7

    :cond_19
    invoke-virtual {v0}, LX31;->h()V

    return v3
.end method

.method public final k(Landroidx/compose/ui/node/LayoutNode;J)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-wide/from16 v2, p2

    iget-boolean v4, v0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    iget-object v5, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v4, :cond_0

    return-void

    :cond_0
    iget-object v4, v1, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const-string v6, "measureAndLayout called on root"

    invoke-static {v6}, Lsw0;->a(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v6

    if-nez v6, :cond_2

    const-string v6, "performMeasureAndLayout called with unattached root"

    invoke-static {v6}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, "performMeasureAndLayout called with unplaced root"

    invoke-static {v4}, Lsw0;->a(Ljava/lang/String;)V

    :cond_3
    iget-boolean v4, v1, LkX0;->c:Z

    if-eqz v4, :cond_4

    const-string v4, "performMeasureAndLayout called during measure layout"

    invoke-static {v4}, Lsw0;->a(Ljava/lang/String;)V

    :cond_4
    iget-object v4, v1, LkX0;->i:LqE;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v4, :cond_b

    iput-boolean v6, v1, LkX0;->c:Z

    iput-boolean v7, v1, LkX0;->d:Z

    :try_start_0
    iget-object v4, v1, LkX0;->b:LHS;

    iget-object v8, v4, LHS;->a:Ljava/lang/Object;

    check-cast v8, LK71;

    invoke-virtual {v8, v0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v8, v4, LHS;->b:Ljava/lang/Object;

    check-cast v8, LK71;

    invoke-virtual {v8, v0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v4, v4, LHS;->c:Ljava/lang/Object;

    check-cast v4, LK71;

    invoke-virtual {v4, v0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    new-instance v4, LqE;

    invoke-direct {v4, v2, v3}, LqE;-><init>(J)V

    invoke-static {v0, v4}, LkX0;->b(Landroidx/compose/ui/node/LayoutNode;LqE;)Z

    move-result v4

    if-nez v4, :cond_5

    iget-boolean v4, v5, LyJ0;->f:Z

    if-eqz v4, :cond_6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_5
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object v4

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->M()V

    :cond_6
    invoke-virtual/range {p0 .. p1}, LkX0;->e(Landroidx/compose/ui/node/LayoutNode;)V

    iget-object v4, v0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v8, LtJ0;->c:LtJ0;

    if-ne v4, v8, :cond_7

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_7
    iget-object v4, v5, LyJ0;->p:LmX0;

    invoke-virtual {v4, v2, v3}, LmX0;->A0(J)Z

    move-result v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v2, :cond_9

    if-eqz v3, :cond_9

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v2

    sget-object v4, LtJ0;->a:LtJ0;

    if-ne v2, v4, :cond_8

    const/4 v2, 0x3

    invoke-static {v3, v7, v2}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    goto :goto_1

    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v2

    sget-object v4, LtJ0;->b:LtJ0;

    if-ne v2, v4, :cond_9

    invoke-virtual {v3, v7}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_9
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->U()V

    iget-object v2, v1, LkX0;->e:LbA2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v3, :cond_a

    iget-object v2, v2, LbA2;->a:Ljava/lang/Object;

    check-cast v2, LX31;

    invoke-virtual {v2, v0}, LX31;->b(Ljava/lang/Object;)V

    iput-boolean v6, v0, Landroidx/compose/ui/node/LayoutNode;->P:Z

    :cond_a
    invoke-virtual {v1}, LkX0;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v7, v1, LkX0;->c:Z

    iput-boolean v7, v1, LkX0;->d:Z

    goto :goto_3

    :goto_2
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    iput-boolean v7, v1, LkX0;->c:Z

    iput-boolean v7, v1, LkX0;->d:Z

    throw v0

    :cond_b
    :goto_3
    iget-object v0, v1, LkX0;->f:LX31;

    iget-object v2, v0, LX31;->a:[Ljava/lang/Object;

    iget v3, v0, LX31;->c:I

    move v4, v7

    :goto_4
    if-ge v4, v3, :cond_17

    aget-object v5, v2, v4

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v8, v5, LqN;->d:Ljava/lang/Object;

    check-cast v8, LCw0;

    const/high16 v9, 0x400000

    invoke-static {v9}, Lm91;->h(I)Z

    move-result v10

    if-eqz v10, :cond_c

    iget-object v11, v8, LCw0;->R:Lw52;

    goto :goto_5

    :cond_c
    iget-object v11, v8, LCw0;->R:Lw52;

    invoke-virtual {v11}, Lg11;->getParent$ui()Lg11;

    move-result-object v11

    if-nez v11, :cond_d

    goto/16 :goto_c

    :cond_d
    :goto_5
    sget-object v12, Lk91;->M:LBI1;

    invoke-virtual {v8, v10}, Lk91;->W0(Z)Lg11;

    move-result-object v8

    :goto_6
    if-eqz v8, :cond_16

    invoke-virtual {v8}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v10

    and-int/2addr v10, v9

    if-eqz v10, :cond_16

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v9

    if-eqz v10, :cond_15

    const/4 v10, 0x0

    move-object v12, v8

    move-object v13, v10

    :goto_7
    if-eqz v12, :cond_15

    instance-of v14, v12, LTI0;

    if-eqz v14, :cond_e

    check-cast v12, LTI0;

    iget-object v14, v5, LqN;->d:Ljava/lang/Object;

    check-cast v14, LCw0;

    invoke-interface {v12, v14}, LTI0;->N(LYI0;)V

    goto :goto_b

    :cond_e
    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/2addr v14, v9

    if-eqz v14, :cond_14

    instance-of v14, v12, LLQ;

    if-eqz v14, :cond_14

    move-object v14, v12

    check-cast v14, LLQ;

    iget-object v14, v14, LLQ;->b:Lg11;

    move v15, v7

    :goto_8
    if-eqz v14, :cond_13

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v16

    and-int v16, v16, v9

    if-eqz v16, :cond_12

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v6, :cond_f

    move-object v12, v14

    goto :goto_9

    :cond_f
    if-nez v13, :cond_10

    new-instance v13, LX31;

    const/16 v7, 0x10

    new-array v7, v7, [Lg11;

    invoke-direct {v13, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_10
    if-eqz v12, :cond_11

    invoke-virtual {v13, v12}, LX31;->b(Ljava/lang/Object;)V

    move-object v12, v10

    :cond_11
    invoke-virtual {v13, v14}, LX31;->b(Ljava/lang/Object;)V

    :cond_12
    :goto_9
    invoke-virtual {v14}, Lg11;->getChild$ui()Lg11;

    move-result-object v14

    const/4 v7, 0x0

    goto :goto_8

    :cond_13
    if-ne v15, v6, :cond_14

    :goto_a
    const/4 v7, 0x0

    goto :goto_7

    :cond_14
    :goto_b
    invoke-static {v13}, LIK1;->M(LX31;)Lg11;

    move-result-object v12

    goto :goto_a

    :cond_15
    if-eq v8, v11, :cond_16

    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    const/4 v7, 0x0

    goto :goto_6

    :cond_16
    :goto_c
    add-int/lit8 v4, v4, 0x1

    const/4 v7, 0x0

    goto/16 :goto_4

    :cond_17
    invoke-virtual {v0}, LX31;->h()V

    return-void
.end method

.method public final l()V
    .locals 5

    iget-object v0, p0, LkX0;->b:LHS;

    invoke-virtual {v0}, LHS;->J()Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "performMeasureAndLayout called with unattached root"

    invoke-static {v2}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "performMeasureAndLayout called with unplaced root"

    invoke-static {v2}, Lsw0;->a(Ljava/lang/String;)V

    :cond_1
    iget-boolean v2, p0, LkX0;->c:Z

    if-eqz v2, :cond_2

    const-string v2, "performMeasureAndLayout called during measure layout"

    invoke-static {v2}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    iget-object v2, p0, LkX0;->i:LqE;

    if-eqz v2, :cond_5

    const/4 v2, 0x1

    iput-boolean v2, p0, LkX0;->c:Z

    const/4 v3, 0x0

    iput-boolean v3, p0, LkX0;->d:Z

    :try_start_0
    iget-object v4, v0, LHS;->c:Ljava/lang/Object;

    check-cast v4, LK71;

    iget-object v4, v4, LK71;->b:Ljava/lang/Object;

    check-cast v4, LFX1;

    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v0, v0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LFX1;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, v1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_3

    invoke-virtual {p0, v1, v2}, LkX0;->o(Landroidx/compose/ui/node/LayoutNode;Z)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_3
    invoke-virtual {p0, v1}, LkX0;->n(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_4
    :goto_0
    invoke-virtual {p0, v1, v3}, LkX0;->o(Landroidx/compose/ui/node/LayoutNode;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v3, p0, LkX0;->c:Z

    iput-boolean v3, p0, LkX0;->d:Z

    return-void

    :goto_1
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    iput-boolean v3, p0, LkX0;->c:Z

    iput-boolean v3, p0, LkX0;->d:Z

    throw v0

    :cond_5
    return-void
.end method

.method public final m(Landroidx/compose/ui/node/LayoutNode;ZZ)Z
    .locals 5

    iget-boolean v0, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    iget-object v1, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_2

    iget-object v0, v1, LyJ0;->p:LmX0;

    iget-boolean v0, v0, LmX0;->s:Z

    if-nez v0, :cond_2

    invoke-static {p1}, LkX0;->i(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p1}, LkX0;->h(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, v1, LyJ0;->p:LmX0;

    iget-object v0, v0, LmX0;->w:LvJ0;

    invoke-virtual {v0}, LvJ0;->e()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, v1, LyJ0;->q:LeU0;

    if-eqz v0, :cond_1

    iget-object v0, v0, LeU0;->q:LvJ0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvJ0;->e()Z

    move-result v0

    if-ne v0, v3, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    return v2

    :cond_2
    :goto_1
    iget-object v0, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    if-ne p1, v0, :cond_3

    iget-object v4, p0, LkX0;->i:LqE;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    :goto_2
    if-eqz p2, :cond_6

    iget-boolean p2, v1, LyJ0;->e:Z

    if-eqz p2, :cond_4

    invoke-static {p1, v4}, LkX0;->b(Landroidx/compose/ui/node/LayoutNode;LqE;)Z

    move-result v2

    :cond_4
    if-eqz p3, :cond_e

    if-nez v2, :cond_5

    iget-boolean p2, v1, LyJ0;->f:Z

    if-eqz p2, :cond_e

    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object p2

    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_e

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->M()V

    goto/16 :goto_5

    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p2

    if-eqz p2, :cond_7

    invoke-static {p1, v4}, LkX0;->c(Landroidx/compose/ui/node/LayoutNode;LqE;)Z

    move-result p2

    goto :goto_3

    :cond_7
    move p2, v2

    :goto_3
    if-eqz p3, :cond_d

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result p3

    if-eqz p3, :cond_d

    if-eq p1, v0, :cond_8

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p3

    if-eqz p3, :cond_d

    invoke-virtual {p3}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p3

    if-ne p3, v3, :cond_d

    iget-object p3, v1, LyJ0;->p:LmX0;

    iget-boolean p3, p3, LmX0;->s:Z

    if-eqz p3, :cond_d

    :cond_8
    if-ne p1, v0, :cond_c

    iget-object p3, p1, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v0, LtJ0;->c:LtJ0;

    if-ne p3, v0, :cond_9

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->g()V

    :cond_9
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p3

    if-eqz p3, :cond_a

    iget-object p3, p3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p3, p3, LqN;->d:Ljava/lang/Object;

    check-cast p3, LCw0;

    if-eqz p3, :cond_a

    iget-object p3, p3, LYT0;->l:LZT0;

    if-nez p3, :cond_b

    :cond_a
    invoke-static {p1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p3

    invoke-interface {p3}, LJj1;->getPlacementScope()Ldo1;

    move-result-object p3

    :cond_b
    iget-object v0, v1, LyJ0;->p:LmX0;

    invoke-static {p3, v0, v2, v2}, Ldo1;->q(Ldo1;Leo1;II)V

    goto :goto_4

    :cond_c
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->U()V

    :goto_4
    iget-object p3, p0, LkX0;->e:LbA2;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p1, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v0, :cond_d

    iget-object p3, p3, LbA2;->a:Ljava/lang/Object;

    check-cast p3, LX31;

    invoke-virtual {p3, p1}, LX31;->b(Ljava/lang/Object;)V

    iput-boolean v3, p1, Landroidx/compose/ui/node/LayoutNode;->P:Z

    :cond_d
    move v2, p2

    :cond_e
    :goto_5
    invoke-virtual {p0}, LkX0;->d()V

    return v2
.end method

.method public final n(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 5

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p1

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_3

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v3

    sget-object v4, LtJ0;->a:LtJ0;

    if-eq v3, v4, :cond_0

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v3, v3, LyJ0;->p:LmX0;

    iget-object v3, v3, LmX0;->w:LvJ0;

    invoke-virtual {v3}, LvJ0;->e()Z

    move-result v3

    if-eqz v3, :cond_2

    :cond_0
    invoke-static {v2}, Laz0;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    invoke-virtual {p0, v2, v3}, LkX0;->o(Landroidx/compose/ui/node/LayoutNode;Z)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, v2}, LkX0;->n(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final o(Landroidx/compose/ui/node/LayoutNode;Z)V
    .locals 1

    iget-boolean v0, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    if-ne p1, v0, :cond_1

    iget-object v0, p0, LkX0;->i:LqE;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz p2, :cond_2

    invoke-static {p1, v0}, LkX0;->b(Landroidx/compose/ui/node/LayoutNode;LqE;)Z

    return-void

    :cond_2
    invoke-static {p1, v0}, LkX0;->c(Landroidx/compose/ui/node/LayoutNode;LqE;)Z

    return-void
.end method

.method public final p(Landroidx/compose/ui/node/LayoutNode;Z)Z
    .locals 4

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->d:LrJ0;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    const/4 v2, 0x1

    if-eq v0, v2, :cond_6

    const/4 v3, 0x2

    if-eq v0, v3, :cond_5

    const/4 v3, 0x3

    if-eq v0, v3, :cond_5

    const/4 v3, 0x4

    if-ne v0, v3, :cond_4

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    iget-object p2, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p2, p2, LyJ0;->p:LmX0;

    iput-boolean v2, p2, LmX0;->t:Z

    iget-boolean p2, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p2

    if-nez p2, :cond_2

    invoke-static {p1}, LkX0;->i(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result p2

    if-eqz p2, :cond_6

    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p2

    if-ne p2, v2, :cond_3

    goto :goto_0

    :cond_3
    iget-object p2, p0, LkX0;->b:LHS;

    sget-object v0, Ljz0;->c:Ljz0;

    invoke-virtual {p2, p1, v0}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :goto_0
    iget-boolean p1, p0, LkX0;->d:Z

    if-nez p1, :cond_6

    return v2

    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_5
    new-instance v0, LjX0;

    invoke-direct {v0, p1, v1, p2}, LjX0;-><init>(Landroidx/compose/ui/node/LayoutNode;ZZ)V

    iget-object p1, p0, LkX0;->h:LX31;

    invoke-virtual {p1, v0}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_1
    return v1
.end method

.method public final q(J)V
    .locals 2

    iget-object v0, p0, LkX0;->i:LqE;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-wide v0, v0, LqE;->a:J

    invoke-static {v0, v1, p1, p2}, LqE;->b(JJ)Z

    move-result v0

    :goto_0
    if-nez v0, :cond_4

    iget-boolean v0, p0, LkX0;->c:Z

    if-eqz v0, :cond_1

    const-string v0, "updateRootConstraints called while measuring"

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :cond_1
    new-instance v0, LqE;

    invoke-direct {v0, p1, p2}, LqE;-><init>(J)V

    iput-object v0, p0, LkX0;->i:LqE;

    iget-object p1, p0, LkX0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object p2, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    const/4 v1, 0x1

    if-eqz p2, :cond_2

    iput-boolean v1, v0, LyJ0;->e:Z

    :cond_2
    iget-object v0, v0, LyJ0;->p:LmX0;

    iput-boolean v1, v0, LmX0;->t:Z

    if-eqz p2, :cond_3

    sget-object p2, Ljz0;->a:Ljz0;

    goto :goto_1

    :cond_3
    sget-object p2, Ljz0;->c:Ljz0;

    :goto_1
    iget-object v0, p0, LkX0;->b:LHS;

    invoke-virtual {v0, p1, p2}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :cond_4
    return-void
.end method
