.class public abstract LIR;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "value"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    return-void
.end method

.method public static final a(LMl2;)Z
    .locals 2

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/util/Collection;

    sget-object v0, LZ81;->d:LZ81;

    sget-object v1, LHR;->b:LHR;

    invoke-static {p0, v0, v1}, Laz0;->r(Ljava/util/Collection;LdJ;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object p0

    const-string v0, "ifAny(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public static b(Lmt;Lkotlin/jvm/functions/Function1;)Lmt;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/util/Collection;

    new-instance v1, LeZ;

    const/16 v2, 0x13

    invoke-direct {v1, v2}, LeZ;-><init>(I)V

    new-instance v2, LcJ;

    invoke-direct {v2, v0, p1}, LcJ;-><init>(LYE1;Lkotlin/jvm/functions/Function1;)V

    invoke-static {p0, v1, v2}, Laz0;->i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lmt;

    return-object p0
.end method

.method public static final c(LnM;)LRc0;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->h(LlM;)LSc0;

    move-result-object p0

    invoke-virtual {p0}, LSc0;->d()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, LSc0;->g()LRc0;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v1
.end method

.method public static final d(LId;)Ldx;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LId;->getType()LtI0;

    move-result-object p0

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_0

    check-cast p0, Ldx;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final e(LlM;)LhI0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->j(LlM;)Ls11;

    move-result-object p0

    invoke-interface {p0}, Ls11;->e()LhI0;

    move-result-object p0

    return-object p0
.end method

.method public static final f(Lzx;)Lkx;
    .locals 3

    if-eqz p0, :cond_1

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    if-eqz v0, :cond_1

    instance-of v1, v0, LUj1;

    const-string v2, "getName(...)"

    if-eqz v1, :cond_0

    new-instance v1, Lkx;

    check-cast v0, LUj1;

    check-cast v0, LVj1;

    iget-object v0, v0, LVj1;->f:LRc0;

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v0, p0}, Lkx;-><init>(LRc0;Lo41;)V

    return-object v1

    :cond_0
    instance-of v1, v0, LAx;

    if-eqz v1, :cond_1

    check-cast v0, Lzx;

    invoke-static {v0}, LIR;->f(Lzx;)Lkx;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Lkx;->d(Lo41;)Lkx;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final g(LlM;)LRc0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGR;->h(LlM;)LRc0;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    invoke-static {v0}, LGR;->g(LlM;)LSc0;

    move-result-object v0

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object p0

    invoke-virtual {v0, p0}, LSc0;->a(Lo41;)LSc0;

    move-result-object p0

    invoke-virtual {p0}, LSc0;->g()LRc0;

    move-result-object p0

    return-object p0
.end method

.method public static final h(LlM;)LSc0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGR;->g(LlM;)LSc0;

    move-result-object p0

    const-string v0, "getFqName(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final i(Ls11;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LeM;->c:LyE;

    invoke-interface {p0, v0}, Ls11;->n0(LyE;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0
.end method

.method public static final j(LlM;)Ls11;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGR;->d(LlM;)Ls11;

    move-result-object p0

    const-string v0, "getContainingModule(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final k(Lmt;)Lmt;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ltt1;

    if-eqz v0, :cond_0

    check-cast p0, Ltt1;

    check-cast p0, Lut1;

    invoke-virtual {p0}, Lut1;->H0()Lzt1;

    move-result-object p0

    const-string v0, "getCorrespondingProperty(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    return-object p0
.end method

.method public static final l(Lmt;)LU80;
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v1, v0, [Lmt;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    invoke-static {v1}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object v1

    invoke-interface {p0}, Lmt;->g()Ljava/util/Collection;

    move-result-object p0

    const-string v3, "getOverriddenDescriptors(...)"

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p0

    new-instance v3, LMH;

    invoke-direct {v3, v0}, LMH;-><init>(I)V

    new-instance v4, LU80;

    sget-object v5, LxQ1;->b:LxQ1;

    invoke-direct {v4, p0, v3, v5}, LU80;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    const/4 p0, 0x2

    new-array p0, p0, [LpQ1;

    aput-object v1, p0, v2

    aput-object v4, p0, v0

    invoke-static {p0}, Lli;->b0([Ljava/lang/Object;)LpQ1;

    move-result-object p0

    invoke-static {p0}, LuQ1;->k0(LpQ1;)LU80;

    move-result-object p0

    return-object p0
.end method
