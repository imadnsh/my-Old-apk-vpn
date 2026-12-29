.class public LJF1;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public a(Laf0;)LtE0;
    .locals 0

    return-object p1
.end method

.method public b(Ljava/lang/Class;)LXD0;
    .locals 1

    new-instance v0, Lqx;

    invoke-direct {v0, p1}, Lqx;-><init>(Ljava/lang/Class;)V

    return-object v0
.end method

.method public c(Ljava/lang/Class;)LnE0;
    .locals 1

    new-instance v0, Lak1;

    invoke-direct {v0, p1}, Lak1;-><init>(Ljava/lang/Class;)V

    return-object v0
.end method

.method public d(LzF0;)LzF0;
    .locals 3

    move-object v0, p1

    check-cast v0, LLg2;

    new-instance v1, LLg2;

    invoke-interface {p1}, LzF0;->f()LkE0;

    move-result-object v2

    invoke-interface {p1}, LzF0;->j()Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, LLg2;->c:I

    or-int/lit8 v0, v0, 0x2

    invoke-direct {v1, v2, p1, v0}, LLg2;-><init>(LkE0;Ljava/util/List;I)V

    return-object v1
.end method

.method public e(LJ31;)LEE0;
    .locals 0

    return-object p1
.end method

.method public f(LL31;)LIE0;
    .locals 0

    return-object p1
.end method

.method public g(LqK0;)LcF0;
    .locals 0

    return-object p1
.end method

.method public h(LEt1;)LhF0;
    .locals 0

    return-object p1
.end method

.method public i(LGt1;)LmF0;
    .locals 0

    return-object p1
.end method

.method public j(LQe0;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getGenericInterfaces()[Ljava/lang/reflect/Type;

    move-result-object p1

    const/4 v0, 0x0

    aget-object p1, p1, v0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "kotlin.jvm.functions."

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x15

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method public k(LEI0;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0, p1}, LJF1;->j(LQe0;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public l(LXD0;Ljava/util/List;Z)LzF0;
    .locals 2

    new-instance v0, LLg2;

    const-string v1, "classifier"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "arguments"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p1, p2, p3}, LLg2;-><init>(LkE0;Ljava/util/List;I)V

    return-object v0
.end method
