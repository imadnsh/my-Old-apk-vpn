.class public final Ldf1;
.super LW91;
.source "SourceFile"


# virtual methods
.method public final c()Llv2;
    .locals 4

    iget-boolean v0, p0, LW91;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LW91;->c:Ljava/lang/Object;

    check-cast v0, Lpv2;

    iget-object v0, v0, Lpv2;->j:LpE;

    iget-boolean v0, v0, LpE;->c:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot set backoff criteria on an idle mode job"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    new-instance v0, Lef1;

    iget-object v1, p0, LW91;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/UUID;

    iget-object v2, p0, LW91;->c:Ljava/lang/Object;

    check-cast v2, Lpv2;

    iget-object v3, p0, LW91;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-direct {v0, v1, v2, v3}, Llv2;-><init>(Ljava/util/UUID;Lpv2;Ljava/util/LinkedHashSet;)V

    return-object v0
.end method

.method public final e()LW91;
    .locals 0

    return-object p0
.end method
