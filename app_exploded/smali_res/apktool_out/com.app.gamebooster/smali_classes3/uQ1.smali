.class public abstract LuQ1;
.super LvQ1;


# direct methods
.method public static f0(Ljava/util/Iterator;)LpQ1;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Loi;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Loi;-><init>(Ljava/lang/Object;I)V

    new-instance p0, LQD;

    invoke-direct {p0, v0}, LQD;-><init>(LpQ1;)V

    return-object p0
.end method

.method public static g0(LpQ1;)I
    .locals 2

    invoke-interface {p0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, LUv2;->o0()V

    const/4 p0, 0x0

    throw p0

    :cond_1
    return v0
.end method

.method public static h0(LpQ1;I)LpQ1;
    .locals 2

    if-ltz p1, :cond_2

    if-nez p1, :cond_0

    return-object p0

    :cond_0
    instance-of v0, p0, LLX;

    if-eqz v0, :cond_1

    check-cast p0, LLX;

    invoke-interface {p0, p1}, LLX;->a(I)LpQ1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, LGX;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LGX;-><init>(LpQ1;II)V

    return-object v0

    :cond_2
    const-string p0, "Requested element count "

    const-string v0, " is less than zero."

    invoke-static {p1, p0, v0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;
    .locals 2

    const-string v0, "predicate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LU70;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1, p1}, LU70;-><init>(LpQ1;ZLkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public static j0(LpQ1;)Ljava/lang/Object;
    .locals 1

    invoke-interface {p0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final k0(LpQ1;)LU80;
    .locals 4

    new-instance v0, LNL1;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LNL1;-><init>(I)V

    instance-of v1, p0, LPd2;

    if-eqz v1, :cond_0

    check-cast p0, LPd2;

    new-instance v1, LU80;

    iget-object v2, p0, LPd2;->a:LpQ1;

    iget-object p0, p0, LPd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-direct {v1, v2, p0, v0}, LU80;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-object v1

    :cond_0
    new-instance v1, LU80;

    new-instance v2, LxG1;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LxG1;-><init>(I)V

    invoke-direct {v1, p0, v2, v0}, LU80;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-object v1
.end method

.method public static l0(Lte0;)LpQ1;
    .locals 3

    new-instance v0, LB70;

    new-instance v1, LZV;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LZV;-><init>(Lte0;I)V

    invoke-direct {v0, p0, v1}, LB70;-><init>(Lte0;Lkotlin/jvm/functions/Function1;)V

    new-instance p0, LQD;

    invoke-direct {p0, v0}, LQD;-><init>(LpQ1;)V

    return-object p0
.end method

.method public static m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;
    .locals 3

    const-string v0, "nextFunction"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p0, :cond_0

    sget-object p0, Lx00;->a:Lx00;

    return-object p0

    :cond_0
    new-instance v0, LB70;

    new-instance v1, LKN1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1, p1}, LB70;-><init>(Lte0;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public static n0(LpQ1;Ljava/lang/String;LEb;I)Ljava/lang/String;
    .locals 4

    and-int/lit8 p3, p3, 0x20

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const-string p3, "<this>"

    invoke-static {p0, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, ""

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    invoke-interface {p0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x1

    add-int/2addr v1, v3

    if-le v1, v3, :cond_1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    :cond_1
    invoke-static {p3, v2, p2}, LsC2;->h(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transform"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LPd2;

    invoke-direct {v0, p0, p1}, LPd2;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public static p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;
    .locals 2

    new-instance v0, LPd2;

    invoke-direct {v0, p0, p1}, LPd2;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;)V

    new-instance p0, LNL1;

    const/16 p1, 0x12

    invoke-direct {p0, p1}, LNL1;-><init>(I)V

    new-instance p1, LU70;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1, p0}, LU70;-><init>(LpQ1;ZLkotlin/jvm/functions/Function1;)V

    return-object p1
.end method

.method public static q0(Loi;I)LpQ1;
    .locals 2

    if-ltz p1, :cond_2

    if-nez p1, :cond_0

    sget-object p0, Lx00;->a:Lx00;

    return-object p0

    :cond_0
    instance-of v0, p0, LLX;

    if-eqz v0, :cond_1

    check-cast p0, LLX;

    invoke-interface {p0, p1}, LLX;->b(I)LpQ1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, LGX;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LGX;-><init>(LpQ1;II)V

    return-object v0

    :cond_2
    const-string p0, "Requested element count "

    const-string v0, " is less than zero."

    invoke-static {p1, p0, v0}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static r0(LpQ1;)Ljava/util/List;
    .locals 2

    invoke-interface {p0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, Ls00;->a:Ls00;

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method public static s0(LpQ1;)Ljava/util/Set;
    .locals 2

    invoke-interface {p0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, Ly00;->a:Ly00;

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v1
.end method
