.class public final LkT;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(Ljava/lang/Iterable;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->s(LnT;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final c()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-virtual {v0}, LnT;->v()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final d()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-virtual {v0}, LnT;->w()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final e(Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0}, LnT;->i(LnT;)LQV0;

    move-result-object v0

    const-string v1, "same_session"

    invoke-virtual {v0, v1, p1}, LQV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final f(LjT;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->m(LnT;LjT;)V

    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->f(LnT;Ljava/lang/String;)V

    return-void
.end method

.method public final h(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->r(LnT;Lus;)V

    return-void
.end method

.method public final i(I)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->j(LnT;I)V

    return-void
.end method

.method public final j(LqT;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->e(LnT;LqT;)V

    return-void
.end method

.method public final k(I)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->o(LnT;I)V

    return-void
.end method

.method public final l(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->k(LnT;Lus;)V

    return-void
.end method

.method public final m(Z)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->n(LnT;Z)V

    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->l(LnT;Ljava/lang/String;)V

    return-void
.end method

.method public final o(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->p(LnT;Ljava/lang/String;)V

    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->q(LnT;Ljava/lang/String;)V

    return-void
.end method

.method public final q(D)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1, p2}, LnT;->h(LnT;D)V

    return-void
.end method

.method public final r(LUb2;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LnT;

    invoke-static {v0, p1}, LnT;->g(LnT;LUb2;)V

    return-void
.end method
