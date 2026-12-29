.class public final Lgs1;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(Lus;)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lhs1;

    invoke-static {v0, p1}, Lhs1;->f(Lhs1;Lus;)V

    return-void
.end method

.method public final c(I)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lhs1;

    invoke-static {v0, p1}, Lhs1;->e(Lhs1;I)V

    return-void
.end method
