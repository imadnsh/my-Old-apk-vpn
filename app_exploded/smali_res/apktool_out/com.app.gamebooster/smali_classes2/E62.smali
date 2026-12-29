.class public final LE62;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lb01;


# virtual methods
.method public final b(I)V
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, LF62;

    invoke-static {v0, p1}, LF62;->e(LF62;I)V

    return-void
.end method
