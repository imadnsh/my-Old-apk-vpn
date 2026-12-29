.class public final Lm5;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-virtual {v0}, Lo5;->u()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-virtual {v0}, Lo5;->v()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/util/Map;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0}, Lo5;->q(Lo5;)LQV0;

    move-result-object v0

    invoke-virtual {v0, p1}, LQV0;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method public final e(Le5;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->o(Lo5;Le5;)V

    return-void
.end method

.method public final f(Lp5;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->m(Lo5;Lp5;)V

    return-void
.end method

.method public final g(Lr5;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->n(Lo5;Lr5;)V

    return-void
.end method

.method public final h(Lbu;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->g(Lo5;Lbu;)V

    return-void
.end method

.method public final i(LBY;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->f(Lo5;LBY;)V

    return-void
.end method

.method public final j(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->s(Lo5;Ljava/lang/String;)V

    return-void
.end method

.method public final k(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->h(Lo5;Lus;)V

    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->p(Lo5;Ljava/lang/String;)V

    return-void
.end method

.method public final m(LMY0;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->r(Lo5;LMY0;)V

    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->i(Lo5;Ljava/lang/String;)V

    return-void
.end method

.method public final o()V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0}, Lo5;->j(Lo5;)V

    return-void
.end method

.method public final p(LkR1;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->t(Lo5;LkR1;)V

    return-void
.end method

.method public final q(LA02;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->e(Lo5;LA02;)V

    return-void
.end method

.method public final r(Lrs;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->l(Lo5;Lrs;)V

    return-void
.end method

.method public final s(I)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lo5;

    invoke-static {v0, p1}, Lo5;->k(Lo5;I)V

    return-void
.end method
