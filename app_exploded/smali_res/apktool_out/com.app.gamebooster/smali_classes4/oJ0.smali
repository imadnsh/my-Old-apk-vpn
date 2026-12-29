.class public final LoJ0;
.super LaU0;
.source "SourceFile"


# instance fields
.field public final synthetic u:LpJ0;


# direct methods
.method public constructor <init>(LpJ0;)V
    .locals 0

    iput-object p1, p0, LoJ0;->u:LpJ0;

    invoke-direct {p0, p1}, LaU0;-><init>(Lk91;)V

    return-void
.end method


# virtual methods
.method public final E(I)I
    .locals 2

    iget-object v0, p0, LoJ0;->u:LpJ0;

    iget-object v1, v0, LpJ0;->R:LnJ0;

    iget-object v0, v0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, LnJ0;->minIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final L(I)I
    .locals 2

    iget-object v0, p0, LoJ0;->u:LpJ0;

    iget-object v1, v0, LpJ0;->R:LnJ0;

    iget-object v0, v0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, LnJ0;->minIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final N(I)I
    .locals 2

    iget-object v0, p0, LoJ0;->u:LpJ0;

    iget-object v1, v0, LpJ0;->R:LnJ0;

    iget-object v0, v0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, LnJ0;->maxIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 2

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    new-instance v0, LqE;

    invoke-direct {v0, p1, p2}, LqE;-><init>(J)V

    iget-object v0, p0, LoJ0;->u:LpJ0;

    iget-object v1, v0, LpJ0;->R:LnJ0;

    iget-object v0, v0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1, p2}, LnJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-static {p0, p1}, LaU0;->J0(LaU0;LoX0;)V

    return-object p0
.end method

.method public final c(I)I
    .locals 2

    iget-object v0, p0, LoJ0;->u:LpJ0;

    iget-object v1, v0, LpJ0;->R:LnJ0;

    iget-object v0, v0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, LnJ0;->maxIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final u0(LXk0;)I
    .locals 2

    invoke-static {p0, p1}, Luh0;->f(LYT0;LXk0;)I

    move-result v0

    iget-object v1, p0, LaU0;->t:LA31;

    invoke-virtual {v1, v0, p1}, LA31;->g(ILjava/lang/Object;)V

    return v0
.end method
