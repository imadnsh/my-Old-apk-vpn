.class public final Lz7;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()Z
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-virtual {v0}, LA7;->h()Z

    move-result v0

    return v0
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-virtual {v0}, LA7;->k()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-virtual {v0}, LA7;->l()Z

    move-result v0

    return v0
.end method

.method public final e(Z)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-static {v0, p1}, LA7;->g(LA7;Z)V

    return-void
.end method

.method public final f(Z)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-static {v0, p1}, LA7;->e(LA7;Z)V

    return-void
.end method

.method public final g(Z)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LA7;

    invoke-static {v0, p1}, LA7;->f(LA7;Z)V

    return-void
.end method
