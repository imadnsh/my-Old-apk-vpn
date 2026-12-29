.class public final Lbw0;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(Ljava/lang/Iterable;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Ldw0;

    invoke-static {v0, p1}, Ldw0;->e(Ldw0;Ljava/lang/Iterable;)V

    return-void
.end method

.method public final c()Lhy0;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Ldw0;

    invoke-virtual {v0}, Ldw0;->f()Lhy0;

    move-result-object v0

    return-object v0
.end method
