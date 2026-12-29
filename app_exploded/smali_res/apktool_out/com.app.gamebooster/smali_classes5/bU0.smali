.class public final LbU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYI0;


# instance fields
.field public final a:LaU0;


# direct methods
.method public constructor <init>(LaU0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbU0;->a:LaU0;

    return-void
.end method


# virtual methods
.method public final A(LYI0;J)J
    .locals 10

    instance-of v0, p1, LbU0;

    iget-object v1, p0, LbU0;->a:LaU0;

    const-wide v2, 0xffffffffL

    const/16 v4, 0x20

    if-eqz v0, :cond_1

    check-cast p1, LbU0;

    iget-object p1, p1, LbU0;->a:LaU0;

    iget-object v0, p1, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->d1()V

    iget-object v5, v1, LaU0;->o:Lk91;

    invoke-virtual {v5, v0}, Lk91;->Q0(Lk91;)Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    const/4 v5, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0, v5}, LaU0;->M0(LaU0;Z)J

    move-result-wide v6

    invoke-static {p2, p3}, LFB1;->A0(J)J

    move-result-wide p1

    invoke-static {v6, v7, p1, p2}, Lyx0;->c(JJ)J

    move-result-wide p1

    invoke-virtual {v1, v0, v5}, LaU0;->M0(LaU0;Z)J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Lyx0;->b(JJ)J

    move-result-wide p1

    shr-long v0, p1, v4

    long-to-int p3, v0

    int-to-float p3, p3

    and-long/2addr p1, v2

    long-to-int p1, p1

    int-to-float p1, p1

    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long p2, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v0, p1

    shl-long p1, p2, v4

    and-long/2addr v0, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_0
    invoke-static {p1}, LH02;->A(LaU0;)LaU0;

    move-result-object v0

    invoke-virtual {p1, v0, v5}, LaU0;->M0(LaU0;Z)J

    move-result-wide v6

    iget-wide v8, v0, LaU0;->p:J

    invoke-static {v6, v7, v8, v9}, Lyx0;->c(JJ)J

    move-result-wide v6

    invoke-static {p2, p3}, LFB1;->A0(J)J

    move-result-wide p1

    invoke-static {v6, v7, p1, p2}, Lyx0;->c(JJ)J

    move-result-wide p1

    invoke-static {v1}, LH02;->A(LaU0;)LaU0;

    move-result-object p3

    invoke-virtual {v1, p3, v5}, LaU0;->M0(LaU0;Z)J

    move-result-wide v5

    iget-wide v7, p3, LaU0;->p:J

    invoke-static {v5, v6, v7, v8}, Lyx0;->c(JJ)J

    move-result-wide v5

    invoke-static {p1, p2, v5, v6}, Lyx0;->b(JJ)J

    move-result-wide p1

    shr-long v5, p1, v4

    long-to-int v1, v5

    int-to-float v1, v1

    and-long/2addr p1, v2

    long-to-int p1, p1

    int-to-float p1, p1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v5, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long v4, v5, v4

    and-long/2addr p1, v2

    or-long/2addr p1, v4

    iget-object p3, p3, LaU0;->o:Lk91;

    iget-object p3, p3, Lk91;->q:Lk91;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->q:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p3, v0, p1, p2}, Lk91;->A(LYI0;J)J

    move-result-wide p1

    return-wide p1

    :cond_1
    invoke-static {v1}, LH02;->A(LaU0;)LaU0;

    move-result-object v0

    iget-object v1, v0, LaU0;->o:Lk91;

    iget-object v5, v0, LaU0;->r:LbU0;

    invoke-virtual {p0, v5, p2, p3}, LbU0;->A(LYI0;J)J

    move-result-wide p2

    iget-wide v5, v0, LaU0;->p:J

    shr-long v7, v5, v4

    long-to-int v0, v7

    int-to-float v0, v0

    and-long/2addr v5, v2

    long-to-int v5, v5

    int-to-float v5, v5

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v6, v0

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v8, v0

    shl-long v4, v6, v4

    and-long/2addr v2, v8

    or-long/2addr v2, v4

    invoke-static {p2, p3, v2, v3}, Lsd1;->f(JJ)J

    move-result-wide p2

    invoke-virtual {v1}, Lk91;->f()LYI0;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move-object v1, v0

    :goto_0
    const-wide/16 v2, 0x0

    check-cast v1, Lk91;

    invoke-virtual {v1, p1, v2, v3}, Lk91;->A(LYI0;J)J

    move-result-wide v0

    invoke-static {p2, p3, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final C(LYI0;Z)LiE1;
    .locals 1

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0, p1, p2}, Lk91;->C(LYI0;Z)LiE1;

    move-result-object p1

    return-object p1
.end method

.method public final F(J)J
    .locals 3

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {p0}, LbU0;->a()J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lsd1;->g(JJ)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, Lk91;->F(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final K([F)V
    .locals 1

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0, p1}, Lk91;->K([F)V

    return-void
.end method

.method public final O(J)J
    .locals 4

    iget-object p1, p0, LbU0;->a:LaU0;

    iget-object p1, p1, LaU0;->o:Lk91;

    invoke-virtual {p0}, LbU0;->a()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lk91;->O(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final T()LYI0;
    .locals 1

    invoke-virtual {p0}, LbU0;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    iget-object v0, v0, Lk91;->q:Lk91;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, LaU0;->r:LbU0;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final W(J)J
    .locals 3

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {p0}, LbU0;->a()J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lsd1;->g(JJ)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, Lk91;->W(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()J
    .locals 7

    iget-object v0, p0, LbU0;->a:LaU0;

    invoke-static {v0}, LH02;->A(LaU0;)LaU0;

    move-result-object v1

    iget-object v2, v1, LaU0;->r:LbU0;

    const-wide/16 v3, 0x0

    invoke-virtual {p0, v2, v3, v4}, LbU0;->A(LYI0;J)J

    move-result-wide v5

    iget-object v0, v0, LaU0;->o:Lk91;

    iget-object v1, v1, LaU0;->o:Lk91;

    invoke-virtual {v0, v1, v3, v4}, Lk91;->A(LYI0;J)J

    move-result-wide v0

    invoke-static {v5, v6, v0, v1}, Lsd1;->f(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public final f()LYI0;
    .locals 1

    invoke-virtual {p0}, LbU0;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->q:Lk91;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, LaU0;->r:LbU0;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final k()Z
    .locals 1

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->k()Z

    move-result v0

    return v0
.end method

.method public final m(LYI0;[F)V
    .locals 1

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0, p1, p2}, Lk91;->m(LYI0;[F)V

    return-void
.end method

.method public final o()J
    .locals 7

    iget-object v0, p0, LbU0;->a:LaU0;

    iget v1, v0, Leo1;->a:I

    iget v0, v0, Leo1;->b:I

    int-to-long v1, v1

    const/16 v3, 0x20

    shl-long/2addr v1, v3

    int-to-long v3, v0

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    or-long v0, v1, v3

    return-wide v0
.end method

.method public final q(J)J
    .locals 2

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0, p1, p2}, Lk91;->q(J)J

    move-result-wide p1

    invoke-virtual {p0}, LbU0;->a()J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final x(LYI0;J)J
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, LbU0;->A(LYI0;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final y(J)J
    .locals 2

    iget-object v0, p0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0, p1, p2}, Lk91;->y(J)J

    move-result-wide p1

    invoke-virtual {p0}, LbU0;->a()J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide p1

    return-wide p1
.end method
