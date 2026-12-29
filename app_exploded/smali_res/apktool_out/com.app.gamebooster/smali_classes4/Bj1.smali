.class public final LBj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lyx;


# instance fields
.field public final a:Ljava/util/Map;

.field public final b:LuI0;


# direct methods
.method public constructor <init>(Ljava/util/HashMap;LuI0;)V
    .locals 1

    const-string v0, "equalityAxioms"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBj1;->a:Ljava/util/Map;

    iput-object p2, p0, LBj1;->b:LuI0;

    return-void
.end method


# virtual methods
.method public final A(Ljg2;I)LEg2;
    .locals 0

    invoke-static {p1, p2}, La61;->L(Ljg2;I)LEg2;

    move-result-object p1

    return-object p1
.end method

.method public final B(LxI0;)Z
    .locals 1

    const-string v0, "$receiver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p1, p1, LD91;

    return p1
.end method

.method public final C(LaJ1;)V
    .locals 0

    invoke-static {p1}, La61;->n0(LaJ1;)V

    return-void
.end method

.method public final D(LaJ1;)LKU1;
    .locals 1

    sget-object v0, Lzu;->a:Lzu;

    invoke-static {p1}, La61;->s(LaJ1;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final E(LxI0;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final F(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->f0(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final G(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->Y(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final H(LxI0;I)LIg2;
    .locals 0

    invoke-static {p1, p2}, La61;->J(LxI0;I)LIg2;

    move-result-object p1

    return-object p1
.end method

.method public final I(LaJ1;)Lcg2;
    .locals 0

    invoke-static {p1}, La61;->m(LaJ1;)Lcg2;

    move-result-object p1

    return-object p1
.end method

.method public final J(LxI0;)LxI0;
    .locals 0

    invoke-static {p0, p1}, La61;->J0(Lyx;LxI0;)LxI0;

    move-result-object p1

    return-object p1
.end method

.method public final K(LxI0;)I
    .locals 0

    invoke-static {p1}, La61;->l(LxI0;)I

    move-result p1

    return p1
.end method

.method public final L(LaJ1;)Z
    .locals 0

    invoke-static {p1}, La61;->a0(LxI0;)Z

    move-result p1

    return p1
.end method

.method public final M(LFu;)LC81;
    .locals 0

    invoke-static {p1}, La61;->G0(LFu;)LC81;

    move-result-object p1

    return-object p1
.end method

.method public final N(LCu;)LIg2;
    .locals 0

    invoke-static {p1}, La61;->y0(LCu;)LIg2;

    move-result-object p1

    return-object p1
.end method

.method public final O(LW80;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->q0(LW80;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final P(LxI0;)LKU1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->p(LxI0;)LW80;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, La61;->q0(LW80;)LKU1;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method

.method public final Q(Ljg2;)Ljava/util/Collection;
    .locals 0

    invoke-static {p1}, La61;->C0(Ljg2;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final R(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->Z(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final S(LaJ1;)Lig2;
    .locals 0

    invoke-static {p1}, La61;->H0(LaJ1;)Lig2;

    move-result-object p1

    return-object p1
.end method

.method public final T(LIg2;)LWg2;
    .locals 0

    invoke-static {p1}, La61;->P(LIg2;)LWg2;

    move-result-object p1

    return-object p1
.end method

.method public final U(LaJ1;)Z
    .locals 0

    invoke-static {p1}, La61;->H0(LaJ1;)Lig2;

    move-result-object p1

    invoke-static {p1}, La61;->c0(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final V(LKU1;)LFu;
    .locals 0

    invoke-static {p0, p1}, La61;->n(Lyx;LMU1;)LFu;

    move-result-object p1

    return-object p1
.end method

.method public final W(LaJ1;)Lxx;
    .locals 0

    invoke-static {p0, p1}, La61;->B0(Lyx;LaJ1;)Lxx;

    move-result-object p1

    return-object p1
.end method

.method public final X(LaJ1;)Ljava/util/Collection;
    .locals 0

    invoke-static {p0, p1}, La61;->x0(Lyx;LaJ1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final Y(LxI0;)Llk2;
    .locals 0

    invoke-static {p1}, La61;->s0(LxI0;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final Z(LaJ1;)LKU1;
    .locals 1

    const/4 v0, 0x1

    invoke-static {p1, v0}, La61;->K0(LaJ1;Z)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final a(LFu;)Z
    .locals 1

    const-string v0, "$receiver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p1, p1, LAu;

    return p1
.end method

.method public final a0(LaJ1;LaJ1;)Z
    .locals 0

    invoke-static {p1, p2}, La61;->T(LaJ1;LaJ1;)Z

    move-result p1

    return p1
.end method

.method public final b(Lcg2;)I
    .locals 3

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LaJ1;

    if-eqz v0, :cond_0

    check-cast p1, LxI0;

    invoke-static {p1}, La61;->l(LxI0;)I

    move-result p1

    return p1

    :cond_0
    instance-of v0, p1, LGh;

    if-eqz v0, :cond_1

    check-cast p1, LGh;

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result p1

    return p1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "unknown type argument list type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b0(Ljg2;Ljg2;)Z
    .locals 2

    const-string v0, "c1"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c2"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lig2;

    const-string v1, "Failed requirement."

    if-eqz v0, :cond_6

    instance-of v0, p2, Lig2;

    if-eqz v0, :cond_5

    invoke-static {p1, p2}, La61;->k(Ljg2;Ljg2;)Z

    move-result v0

    if-nez v0, :cond_4

    check-cast p1, Lig2;

    check-cast p2, Lig2;

    iget-object v0, p0, LBj1;->b:LuI0;

    invoke-interface {v0, p1, p2}, LuI0;->a(Lig2;Lig2;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LBj1;->a:Ljava/util/Map;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lig2;

    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lig2;

    if-eqz v1, :cond_2

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_4
    :goto_1
    const/4 p1, 0x1

    return p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c(LxI0;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->p(LxI0;)LW80;

    return-void
.end method

.method public final c0(LaJ1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, LBj1;->h0(LaJ1;)LFu;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final d(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->d0(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final d0(LIg2;)Z
    .locals 0

    invoke-static {p1}, La61;->l0(LIg2;)Z

    move-result p1

    return p1
.end method

.method public final e(LEg2;)LWg2;
    .locals 1

    const-string v0, "$receiver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LEg2;->s()LRl2;

    move-result-object p1

    const-string v0, "getVariance(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lbv2;->o(LRl2;)LWg2;

    move-result-object p1

    return-object p1
.end method

.method public final e0(LxI0;)LW80;
    .locals 0

    invoke-static {p1}, La61;->p(LxI0;)LW80;

    move-result-object p1

    return-object p1
.end method

.method public final f(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->X(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final f0(LxI0;)Lig2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, LBj1;->P(LxI0;)LKU1;

    move-result-object v0

    :cond_0
    invoke-static {v0}, La61;->H0(LaJ1;)Lig2;

    move-result-object p1

    return-object p1
.end method

.method public final g(LaJ1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBj1;->f0(LxI0;)Lig2;

    move-result-object v0

    invoke-static {v0}, La61;->f0(Ljg2;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, La61;->g0(LxI0;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final g0(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->c0(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final h(LaJ1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->H0(LaJ1;)Lig2;

    move-result-object p1

    invoke-static {p1}, La61;->X(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final h0(LaJ1;)LFu;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->o(LaJ1;)LzQ;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LzQ;->b:LKU1;

    if-nez v0, :cond_1

    :cond_0
    move-object v0, p1

    check-cast v0, LMU1;

    :cond_1
    invoke-static {p0, v0}, La61;->n(Lyx;LMU1;)LFu;

    move-result-object p1

    return-object p1
.end method

.method public final i(Llk2;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBj1;->P(LxI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, La61;->e0(LxI0;)Z

    move-result v0

    invoke-virtual {p0, p1}, LBj1;->v(LxI0;)LKU1;

    move-result-object p1

    invoke-static {p1}, La61;->e0(LxI0;)Z

    move-result p1

    if-eq v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final i0(Ljg2;)Z
    .locals 0

    invoke-static {p1}, La61;->W(Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final j(LaJ1;I)LIg2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-ltz p2, :cond_0

    invoke-static {p1}, La61;->l(LxI0;)I

    move-result v0

    if-ge p2, v0, :cond_0

    invoke-static {p1, p2}, La61;->J(LxI0;I)LIg2;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final j0(LFu;)Z
    .locals 0

    invoke-static {p1}, La61;->i0(LFu;)Z

    move-result p1

    return p1
.end method

.method public final k(LW80;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->I0(LW80;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final k0(Lcg2;I)LIg2;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LMU1;

    if-eqz v0, :cond_0

    check-cast p1, LxI0;

    invoke-static {p1, p2}, La61;->J(LxI0;I)LIg2;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, LGh;

    if-eqz v0, :cond_1

    check-cast p1, LGh;

    invoke-virtual {p1, p2}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "get(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LIg2;

    return-object p1

    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "unknown type argument list type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final l(LFu;)Llk2;
    .locals 0

    invoke-static {p1}, La61;->r0(LFu;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final l0(LxI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LBj1;->P(LxI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, La61;->H0(LaJ1;)Lig2;

    move-result-object v0

    invoke-virtual {p0, p1}, LBj1;->v(LxI0;)LKU1;

    move-result-object p1

    invoke-static {p1}, La61;->H0(LaJ1;)Lig2;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public final m(LW80;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->q0(LW80;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final m0(LxI0;)Z
    .locals 0

    invoke-static {p1}, La61;->e0(LxI0;)Z

    move-result p1

    return p1
.end method

.method public final n(LFu;)Lzu;
    .locals 0

    invoke-static {p1}, La61;->t(LFu;)Lzu;

    move-result-object p1

    return-object p1
.end method

.method public final n0(LaJ1;Ljg2;)V
    .locals 0

    return-void
.end method

.method public final o(LxI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, La61;->o(LaJ1;)LzQ;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final o0(LMU1;LMU1;)Llk2;
    .locals 0

    invoke-static {p0, p1, p2}, La61;->E(Lyx;LaJ1;LaJ1;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final p(LtI0;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final p0()Lgg2;
    .locals 6

    new-instance v0, Lgg2;

    const/4 v1, 0x1

    const/4 v2, 0x1

    sget-object v4, LyI0;->a:LyI0;

    sget-object v5, LzI0;->a:LzI0;

    move-object v3, p0

    invoke-direct/range {v0 .. v5}, Lgg2;-><init>(ZZLyx;LyI0;LzI0;)V

    return-object v0
.end method

.method public final q(LaJ1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->o(LaJ1;)LzQ;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final r(LIg2;)Llk2;
    .locals 0

    invoke-static {p0, p1}, La61;->N(Lyx;LIg2;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final s(LaJ1;)V
    .locals 0

    invoke-static {p1}, La61;->m0(LaJ1;)V

    return-void
.end method

.method public final t(Ljg2;)I
    .locals 0

    invoke-static {p1}, La61;->w0(Ljg2;)I

    move-result p1

    return p1
.end method

.method public final u(LEg2;Ljg2;)Z
    .locals 0

    invoke-static {p1, p2}, La61;->R(LEg2;Ljg2;)Z

    move-result p1

    return p1
.end method

.method public final v(LxI0;)LKU1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, La61;->p(LxI0;)LW80;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, La61;->I0(LW80;)LKU1;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    invoke-static {p1}, La61;->q(LxI0;)LKU1;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method

.method public final w(LaJ1;)LKU1;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, La61;->K0(LaJ1;Z)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final x(Ljava/util/ArrayList;)Llk2;
    .locals 9

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_9

    const/4 v1, 0x1

    if-eq v0, v1, :cond_8

    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    move v5, v4

    move v6, v5

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Llk2;

    if-nez v5, :cond_1

    invoke-static {v7}, Lpe0;->C(LtI0;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    move v5, v4

    goto :goto_2

    :cond_1
    :goto_1
    move v5, v1

    :goto_2
    instance-of v8, v7, LKU1;

    if-eqz v8, :cond_2

    check-cast v7, LKU1;

    goto :goto_3

    :cond_2
    instance-of v6, v7, LW80;

    if-eqz v6, :cond_3

    const-string v6, "<this>"

    invoke-static {v7, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, LW80;

    iget-object v7, v7, LW80;->b:LKU1;

    move v6, v1

    :goto_3
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    if-eqz v5, :cond_5

    sget-object v0, LW10;->x:LW10;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_5
    sget-object v1, LBg2;->a:LBg2;

    if-nez v6, :cond_6

    invoke-virtual {v1, v0}, LBg2;->b(Ljava/util/ArrayList;)LKU1;

    move-result-object p1

    return-object p1

    :cond_6
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llk2;

    invoke-static {v2}, LyB2;->c0(LtI0;)LKU1;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    invoke-virtual {v1, v0}, LBg2;->b(Ljava/util/ArrayList;)LKU1;

    move-result-object p1

    invoke-virtual {v1, v3}, LBg2;->b(Ljava/util/ArrayList;)LKU1;

    move-result-object v0

    invoke-static {p1, v0}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1

    :cond_8
    invoke-static {p1}, Ltz;->i1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Llk2;

    return-object p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Expected some types"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final y(LxI0;)LIZ1;
    .locals 0

    invoke-static {p1}, La61;->r(LxI0;)LIZ1;

    move-result-object p1

    return-object p1
.end method

.method public final z(LW80;)LKU1;
    .locals 0

    invoke-static {p1}, La61;->I0(LW80;)LKU1;

    move-result-object p1

    return-object p1
.end method
