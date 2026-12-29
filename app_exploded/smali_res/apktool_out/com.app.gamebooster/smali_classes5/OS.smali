.class public final LOS;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()LQS;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LPS;

    invoke-virtual {v0}, LPS;->h()LQS;

    move-result-object v0

    return-object v0
.end method

.method public final c(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LPS;

    invoke-static {v0, p1}, LPS;->f(LPS;Ljava/lang/String;)V

    return-void
.end method

.method public final d(LQS;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LPS;

    invoke-static {v0, p1}, LPS;->e(LPS;LQS;)V

    return-void
.end method

.method public final e(LNS;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LPS;

    invoke-static {v0, p1}, LPS;->g(LPS;LNS;)V

    return-void
.end method
