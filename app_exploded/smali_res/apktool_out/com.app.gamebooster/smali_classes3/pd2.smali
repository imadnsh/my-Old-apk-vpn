.class public final Lpd2;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(Ljava/lang/Iterable;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0, p1}, Lqd2;->h(Lqd2;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final c()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-virtual {v0}, Lqd2;->k()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final d()V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0}, Lqd2;->g(Lqd2;)V

    return-void
.end method

.method public final e(LBY;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0, p1}, Lqd2;->f(Lqd2;LBY;)V

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0, p1}, Lqd2;->j(Lqd2;Ljava/lang/String;)V

    return-void
.end method

.method public final g(Lrd2;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0, p1}, Lqd2;->i(Lqd2;Lrd2;)V

    return-void
.end method

.method public final h(LA02;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lqd2;

    invoke-static {v0, p1}, Lqd2;->e(Lqd2;LA02;)V

    return-void
.end method
