.class public final LNV;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lze2;
.implements LTI0;


# instance fields
.field public a:LNV;

.field public b:LNV;

.field public c:J


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 1

    sget-object v0, LwN;->e:LwN;

    return-object v0
.end method

.method public final f(J)V
    .locals 0

    iput-wide p1, p0, LNV;->c:J

    return-void
.end method

.method public final onDetach()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LNV;->b:LNV;

    iput-object v0, p0, LNV;->a:LNV;

    return-void
.end method

.method public final r0(LOw2;)Z
    .locals 1

    iget-object v0, p0, LNV;->a:LNV;

    if-nez v0, :cond_1

    iget-object v0, p0, LNV;->b:LNV;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LNV;->r0(LOw2;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    invoke-virtual {v0, p1}, LNV;->r0(LOw2;)Z

    move-result p1

    return p1
.end method

.method public final s0(LOw2;)V
    .locals 1

    iget-object v0, p0, LNV;->b:LNV;

    if-nez v0, :cond_1

    iget-object v0, p0, LNV;->a:LNV;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LNV;->s0(LOw2;)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v0, p1}, LNV;->s0(LOw2;)V

    return-void
.end method

.method public final t0(LOw2;)V
    .locals 1

    iget-object v0, p0, LNV;->b:LNV;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LNV;->t0(LOw2;)V

    :cond_0
    iget-object v0, p0, LNV;->a:LNV;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LNV;->t0(LOw2;)V

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, LNV;->a:LNV;

    return-void
.end method

.method public final u0(LOw2;)V
    .locals 4

    iget-object v0, p0, LNV;->a:LNV;

    if-eqz v0, :cond_0

    invoke-static {p1}, Lth0;->A(LOw2;)J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lsh0;->g(LNV;J)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    move-object v1, v0

    goto :goto_1

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lc3;

    const/4 v3, 0x3

    invoke-direct {v2, v1, p0, p1, v3}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p0, v2}, LGz0;->e0(Lze2;Lkotlin/jvm/functions/Function1;)V

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Lze2;

    :goto_0
    check-cast v1, LNV;

    :goto_1
    if-eqz v1, :cond_2

    if-nez v0, :cond_2

    invoke-virtual {v1, p1}, LNV;->s0(LOw2;)V

    invoke-virtual {v1, p1}, LNV;->u0(LOw2;)V

    iget-object v0, p0, LNV;->b:LNV;

    if-eqz v0, :cond_8

    invoke-virtual {v0, p1}, LNV;->t0(LOw2;)V

    goto :goto_2

    :cond_2
    if-nez v1, :cond_4

    if-eqz v0, :cond_4

    iget-object v2, p0, LNV;->b:LNV;

    if-eqz v2, :cond_3

    invoke-virtual {v2, p1}, LNV;->s0(LOw2;)V

    invoke-virtual {v2, p1}, LNV;->u0(LOw2;)V

    :cond_3
    invoke-virtual {v0, p1}, LNV;->t0(LOw2;)V

    goto :goto_2

    :cond_4
    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    if-eqz v1, :cond_5

    invoke-virtual {v1, p1}, LNV;->s0(LOw2;)V

    invoke-virtual {v1, p1}, LNV;->u0(LOw2;)V

    :cond_5
    if-eqz v0, :cond_8

    invoke-virtual {v0, p1}, LNV;->t0(LOw2;)V

    goto :goto_2

    :cond_6
    if-eqz v1, :cond_7

    invoke-virtual {v1, p1}, LNV;->u0(LOw2;)V

    goto :goto_2

    :cond_7
    iget-object v0, p0, LNV;->b:LNV;

    if-eqz v0, :cond_8

    invoke-virtual {v0, p1}, LNV;->u0(LOw2;)V

    :cond_8
    :goto_2
    iput-object v1, p0, LNV;->a:LNV;

    return-void
.end method

.method public final v0(LOw2;)V
    .locals 1

    iget-object v0, p0, LNV;->b:LNV;

    if-nez v0, :cond_1

    iget-object v0, p0, LNV;->a:LNV;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LNV;->v0(LOw2;)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v0, p1}, LNV;->v0(LOw2;)V

    return-void
.end method
