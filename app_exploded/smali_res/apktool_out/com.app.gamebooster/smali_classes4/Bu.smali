.class public final LBu;
.super Lkg2;
.source "SourceFile"


# virtual methods
.method public final g(Lig2;)LIg2;
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LCu;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LCu;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_1

    return-object v1

    :cond_1
    invoke-interface {p1}, LCu;->a()LIg2;

    move-result-object v0

    invoke-virtual {v0}, LIg2;->c()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, LIZ1;

    sget-object v1, LRl2;->e:LRl2;

    invoke-interface {p1}, LCu;->a()LIg2;

    move-result-object p1

    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object p1

    invoke-direct {v0, p1, v1}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v0

    :cond_2
    invoke-interface {p1}, LCu;->a()LIg2;

    move-result-object p1

    return-object p1
.end method
