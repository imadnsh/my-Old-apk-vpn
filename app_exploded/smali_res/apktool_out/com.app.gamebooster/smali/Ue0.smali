.class public final LUe0;
.super LFg0;
.source "SourceFile"


# virtual methods
.method public final h()Ljava/util/List;
    .locals 3

    iget-object v0, p0, LFg0;->b:LO;

    check-cast v0, LSe0;

    iget-object v1, v0, LSe0;->g:Lgf0;

    sget-object v2, Lcf0;->c:Lcf0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LH02;->q(LSe0;Z)LZe0;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v2, Lff0;->c:Lff0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    invoke-static {v0, v1}, LH02;->q(LSe0;Z)LZe0;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method
