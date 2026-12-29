.class public Lus0;
.super Les0;
.source "SourceFile"


# virtual methods
.method public bridge synthetic c(Ljava/lang/Object;)Les0;
    .locals 0

    invoke-virtual {p0, p1}, Lus0;->g(Ljava/lang/Object;)Lus0;

    move-result-object p1

    return-object p1
.end method

.method public g(Ljava/lang/Object;)Lus0;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1}, Les0;->a(Ljava/lang/Object;)V

    return-object p0
.end method

.method public h()Lvs0;
    .locals 3

    iget v0, p0, Les0;->b:I

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    iget-object v2, p0, Les0;->a:[Ljava/lang/Object;

    invoke-static {v0, v2}, Lvs0;->n(I[Ljava/lang/Object;)Lvs0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v2

    iput v2, p0, Les0;->b:I

    iput-boolean v1, p0, Les0;->c:Z

    return-object v0

    :cond_0
    iget-object v0, p0, Les0;->a:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget v1, Lvs0;->c:I

    new-instance v1, LjV1;

    invoke-direct {v1, v0}, LjV1;-><init>(Ljava/lang/Object;)V

    return-object v1

    :cond_1
    sget v0, Lvs0;->c:I

    sget-object v0, LmG1;->j:LmG1;

    return-object v0
.end method
