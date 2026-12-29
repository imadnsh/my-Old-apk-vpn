.class public final Lis0;
.super Les0;
.source "SourceFile"


# virtual methods
.method public final c(Ljava/lang/Object;)Les0;
    .locals 0

    invoke-virtual {p0, p1}, Les0;->a(Ljava/lang/Object;)V

    return-object p0
.end method

.method public final g()LgG1;
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Les0;->c:Z

    iget-object v0, p0, Les0;->a:[Ljava/lang/Object;

    iget v1, p0, Les0;->b:I

    invoke-static {v1, v0}, Lns0;->m(I[Ljava/lang/Object;)LgG1;

    move-result-object v0

    return-object v0
.end method
