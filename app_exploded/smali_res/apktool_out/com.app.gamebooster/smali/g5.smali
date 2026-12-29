.class public final Lg5;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-virtual {v0}, Li5;->l()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-virtual {v0}, Li5;->m()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/util/Map;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0}, Li5;->h(Li5;)LQV0;

    move-result-object v0

    invoke-virtual {v0, p1}, LQV0;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method public final e(Le5;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->f(Li5;Le5;)V

    return-void
.end method

.method public final f(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->e(Li5;Lus;)V

    return-void
.end method

.method public final g(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->k(Li5;Lus;)V

    return-void
.end method

.method public final h(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->g(Li5;Ljava/lang/String;)V

    return-void
.end method

.method public final i(LMY0;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->i(Li5;LMY0;)V

    return-void
.end method

.method public final j(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Li5;

    invoke-static {v0, p1}, Li5;->j(Li5;Ljava/lang/String;)V

    return-void
.end method
