.class public final LjE0;
.super LKD;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lkx;I)V
    .locals 1

    new-instance v0, Lnx;

    invoke-direct {v0, p1, p2}, Lnx;-><init>(Lkx;I)V

    new-instance p1, LhE0;

    invoke-direct {p1, v0}, LhE0;-><init>(Lnx;)V

    invoke-direct {p0, p1}, LKD;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 8

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ldg2;->c:Ldg2;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LFZ1;->Q:LSc0;

    invoke-virtual {v2}, LSc0;->g()LRc0;

    move-result-object v2

    invoke-virtual {v1, v2}, LhI0;->j(LRc0;)Ldx;

    move-result-object v1

    new-instance v2, LIZ1;

    iget-object v3, p0, LKD;->a:Ljava/lang/Object;

    move-object v4, v3

    check-cast v4, LiE0;

    instance-of v5, v4, LgE0;

    if-eqz v5, :cond_0

    check-cast v3, LgE0;

    iget-object p1, v3, LgE0;->a:LtI0;

    goto :goto_1

    :cond_0
    instance-of v4, v4, LhE0;

    if-eqz v4, :cond_3

    check-cast v3, LhE0;

    iget-object v3, v3, LhE0;->a:Lnx;

    iget-object v4, v3, Lnx;->a:Lkx;

    iget v3, v3, Lnx;->b:I

    invoke-static {p1, v4}, Lqh2;->H(Ls11;Lkx;)Ldx;

    move-result-object v5

    if-nez v5, :cond_1

    sget-object p1, LW10;->d:LW10;

    invoke-virtual {v4}, Lkx;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v3}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-interface {v5}, Ldx;->h()LKU1;

    move-result-object v4

    const-string v5, "getDefaultType(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, LUv2;->e0(LtI0;)Llk2;

    move-result-object v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_2

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object v6

    sget-object v7, LRl2;->c:LRl2;

    invoke-virtual {v6, v4}, LhI0;->h(Llk2;)LKU1;

    move-result-object v4

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    move-object p1, v4

    :goto_1
    invoke-direct {v2, p1}, LIZ1;-><init>(LtI0;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {v0, v1, p1}, Lje0;->P(Ldg2;Ldx;Ljava/util/List;)LKU1;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
