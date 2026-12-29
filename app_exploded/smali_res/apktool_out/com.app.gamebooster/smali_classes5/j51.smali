.class public final Lj51;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()Lm51;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lk51;

    invoke-virtual {v0}, Lk51;->h()Lm51;

    move-result-object v0

    return-object v0
.end method

.method public final c()Lo51;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lk51;

    invoke-virtual {v0}, Lk51;->i()Lo51;

    move-result-object v0

    return-object v0
.end method

.method public final d(Lm51;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lk51;

    invoke-static {v0, p1}, Lk51;->e(Lk51;Lm51;)V

    return-void
.end method

.method public final e(Lo51;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lk51;

    invoke-static {v0, p1}, Lk51;->f(Lk51;Lo51;)V

    return-void
.end method
