.class public final Lij2;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()Lkj2;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lnj2;

    invoke-virtual {v0}, Lnj2;->h()Lkj2;

    move-result-object v0

    return-object v0
.end method

.method public final c(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lnj2;

    invoke-static {v0, p1}, Lnj2;->g(Lnj2;Lus;)V

    return-void
.end method

.method public final d(Lkj2;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lnj2;

    invoke-static {v0, p1}, Lnj2;->f(Lnj2;Lkj2;)V

    return-void
.end method

.method public final e(Lmj2;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lnj2;

    invoke-static {v0, p1}, Lnj2;->e(Lnj2;Lmj2;)V

    return-void
.end method
