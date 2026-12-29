.class public final LLS;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(Ljava/lang/Iterable;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LMS;

    invoke-static {v0, p1}, LMS;->e(LMS;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final c()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LMS;

    invoke-virtual {v0}, LMS;->f()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
