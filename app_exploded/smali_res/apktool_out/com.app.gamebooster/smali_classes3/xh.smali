.class public final Lxh;
.super LG;
.source "SourceFile"


# virtual methods
.method public final c(III)V
    .locals 3

    invoke-virtual {p0}, Lxh;->p()Ljava/util/ArrayList;

    move-result-object v0

    if-le p1, p2, :cond_0

    move v1, p2

    goto :goto_0

    :cond_0
    sub-int v1, p2, p3

    :goto_0
    const/4 v2, 0x1

    if-ne p3, v2, :cond_3

    add-int/lit8 p3, p2, 0x1

    if-eq p1, p3, :cond_2

    add-int/lit8 p3, p2, -0x1

    if-ne p1, p3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-void

    :cond_2
    :goto_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {v0, p2, p3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_3
    add-int/2addr p3, p1

    invoke-virtual {v0, p1, p3}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object p1

    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-static {p2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-interface {p1}, Ljava/util/List;->clear()V

    invoke-interface {v0, v1, p2}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    return-void
.end method

.method public final d(II)V
    .locals 2

    invoke-virtual {p0}, Lxh;->p()Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x1

    if-ne p2, v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    add-int/2addr p2, p1

    invoke-virtual {v0, p1, p2}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->clear()V

    return-void
.end method

.method public final f(ILjava/lang/Object;)V
    .locals 2

    check-cast p2, LzZ;

    iget-object v0, p0, LG;->d:Ljava/lang/Object;

    const-string v1, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LIZ;

    iget v0, v0, LIZ;->a:I

    if-lez v0, :cond_1

    instance-of v1, p2, LIZ;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, LIZ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v0, v0, -0x1

    iput v0, v1, LIZ;->a:I

    :cond_0
    invoke-virtual {p0}, Lxh;->p()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Too many embedded views for the current surface. The maximum depth is: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p0, LG;->b:Ljava/lang/Object;

    invoke-static {p2, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LIZ;

    iget p2, p2, LIZ;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final k()V
    .locals 2

    iget-object v0, p0, LG;->b:Ljava/lang/Object;

    const-string v1, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LIZ;

    iget-object v0, v0, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public final bridge synthetic m(ILjava/lang/Object;)V
    .locals 0

    check-cast p2, LzZ;

    return-void
.end method

.method public final p()Ljava/util/ArrayList;
    .locals 2

    iget-object v0, p0, LG;->d:Ljava/lang/Object;

    check-cast v0, LzZ;

    instance-of v1, v0, LIZ;

    if-eqz v1, :cond_0

    check-cast v0, LIZ;

    iget-object v0, v0, LIZ;->b:Ljava/util/ArrayList;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Current node cannot accept children"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
