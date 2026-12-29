.class public final LE10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh50;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final b(Lkt;Lkt;Ldx;)I
    .locals 5

    const-string p3, "superDescriptor"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "subDescriptor"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p3, p2, LoA0;

    if-eqz p3, :cond_8

    move-object p3, p2

    check-cast p3, LoA0;

    invoke-virtual {p3}, LYe0;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {p1, p2}, LAj1;->i(Lkt;Lkt;)Lzj1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lzj1;->b()I

    move-result v0

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    if-eqz v0, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-virtual {p3}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    const-string v2, "getValueParameters(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    sget-object v2, LC10;->b:LC10;

    invoke-static {v0, v2}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v0

    iget-object v2, p3, LYe0;->h:LtI0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v3, Loi;

    const/4 v4, 0x5

    invoke-direct {v3, v2, v4}, Loi;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x2

    new-array v4, v2, [LpQ1;

    aput-object v0, v4, v1

    const/4 v0, 0x1

    aput-object v3, v4, v0

    invoke-static {v4}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object v3

    invoke-static {v3}, LuQ1;->k0(LpQ1;)LU80;

    move-result-object v3

    iget-object p3, p3, LYe0;->j:LhK0;

    if-eqz p3, :cond_3

    invoke-virtual {p3}, LhK0;->getType()LtI0;

    move-result-object p3

    goto :goto_1

    :cond_3
    const/4 p3, 0x0

    :goto_1
    invoke-static {p3}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    check-cast p3, Ljava/lang/Iterable;

    invoke-static {p3}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p3

    new-array v2, v2, [LpQ1;

    aput-object v3, v2, v1

    aput-object p3, v2, v0

    invoke-static {v2}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object p3

    invoke-static {p3}, LuQ1;->k0(LpQ1;)LU80;

    move-result-object p3

    new-instance v2, LMX;

    invoke-direct {v2, p3}, LMX;-><init>(LU80;)V

    :cond_4
    invoke-virtual {v2}, LMX;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_5

    invoke-virtual {v2}, LMX;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LtI0;

    invoke-virtual {p3}, LtI0;->l0()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {p3}, LtI0;->v0()Llk2;

    move-result-object p3

    instance-of p3, p3, Lny1;

    if-nez p3, :cond_4

    goto :goto_2

    :cond_5
    new-instance p3, Lmy1;

    invoke-direct {p3}, Lmy1;-><init>()V

    new-instance v2, LQg2;

    invoke-direct {v2, p3}, LQg2;-><init>(LOg2;)V

    invoke-interface {p1, v2}, LM22;->c(LQg2;)LnM;

    move-result-object p1

    check-cast p1, Lkt;

    if-nez p1, :cond_6

    goto :goto_2

    :cond_6
    instance-of p3, p1, LAU1;

    if-eqz p3, :cond_7

    move-object p3, p1

    check-cast p3, LAU1;

    invoke-virtual {p3}, LYe0;->getTypeParameters()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_7

    invoke-interface {p3}, LWe0;->m0()LVe0;

    move-result-object p1

    invoke-interface {p1}, LVe0;->r()LVe0;

    move-result-object p1

    invoke-interface {p1}, LVe0;->build()LWe0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_7
    sget-object p3, LAj1;->c:LAj1;

    invoke-virtual {p3, p1, p2, v1}, LAj1;->n(Lkt;Lkt;Z)Lzj1;

    move-result-object p1

    invoke-virtual {p1}, Lzj1;->b()I

    move-result p1

    const-string p2, "getResult(...)"

    invoke-static {p1, p2}, LxM;->w(ILjava/lang/String;)V

    sget-object p2, LD10;->a:[I

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    aget p1, p2, p1

    if-ne p1, v0, :cond_8

    return v0

    :cond_8
    :goto_2
    const/4 p1, 0x3

    return p1
.end method
