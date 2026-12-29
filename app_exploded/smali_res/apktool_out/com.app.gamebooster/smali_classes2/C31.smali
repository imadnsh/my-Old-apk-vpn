.class public final LC31;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/List;
.implements LzE0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LC31;->a:I

    iput-object p1, p0, LC31;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final add(ILjava/lang/Object;)V
    .locals 4

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 3
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1, p2}, LX31;->a(ILjava/lang/Object;)V

    return-void

    .line 4
    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    if-ltz p1, :cond_2

    .line 5
    iget v1, v0, LE31;->b:I

    if-gt p1, v1, :cond_2

    add-int/lit8 v1, v1, 0x1

    .line 6
    iget-object v2, v0, LE31;->a:[Ljava/lang/Object;

    .line 7
    array-length v3, v2

    if-ge v3, v1, :cond_0

    .line 8
    invoke-virtual {v0, v1, v2}, LE31;->m(I[Ljava/lang/Object;)V

    .line 9
    :cond_0
    iget-object v1, v0, LE31;->a:[Ljava/lang/Object;

    .line 10
    iget v2, v0, LE31;->b:I

    if-eq p1, v2, :cond_1

    add-int/lit8 v3, p1, 0x1

    .line 11
    invoke-static {v1, v3, v1, p1, v2}, Lli;->j0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 12
    :cond_1
    aput-object p2, v1, p1

    .line 13
    iget p1, v0, LE31;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v0, LE31;->b:I

    return-void

    .line 14
    :cond_2
    const-string p2, "Index "

    const-string v1, " must be in 0.."

    .line 15
    invoke-static {p1, p2, v1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 16
    iget p2, v0, LE31;->b:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LFB1;->G0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final add(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->b(Ljava/lang/Object;)V

    :goto_0
    const/4 p1, 0x1

    return p1

    .line 2
    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final addAll(ILjava/util/Collection;)Z
    .locals 7

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1, p2}, LX31;->e(ILjava/util/Collection;)Z

    move-result p1

    return p1

    .line 2
    :pswitch_0
    const-string v0, "elements"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    const/4 v1, 0x0

    if-ltz p1, :cond_5

    .line 4
    iget v2, v0, LE31;->b:I

    if-gt p1, v2, :cond_5

    .line 5
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    iget v2, v0, LE31;->b:I

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, v2

    .line 7
    iget-object v2, v0, LE31;->a:[Ljava/lang/Object;

    .line 8
    array-length v5, v2

    if-ge v5, v4, :cond_1

    .line 9
    invoke-virtual {v0, v4, v2}, LE31;->m(I[Ljava/lang/Object;)V

    .line 10
    :cond_1
    iget-object v2, v0, LE31;->a:[Ljava/lang/Object;

    .line 11
    iget v4, v0, LE31;->b:I

    if-eq p1, v4, :cond_2

    .line 12
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, p1

    .line 13
    iget v5, v0, LE31;->b:I

    .line 14
    invoke-static {v2, v4, v2, p1, v5}, Lli;->j0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    .line 15
    :cond_2
    move-object v4, p2

    check-cast v4, Ljava/lang/Iterable;

    .line 16
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v6, v3, 0x1

    if-ltz v3, :cond_3

    add-int/2addr v3, p1

    .line 17
    aput-object v5, v2, v3

    move v3, v6

    goto :goto_0

    .line 18
    :cond_3
    invoke-static {}, LUv2;->p0()V

    throw v1

    .line 19
    :cond_4
    iget p1, v0, LE31;->b:I

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    add-int/2addr p2, p1

    iput p2, v0, LE31;->b:I

    const/4 v3, 0x1

    :goto_1
    return v3

    .line 20
    :cond_5
    const-string p2, "Index "

    const-string v2, " must be in 0.."

    .line 21
    invoke-static {p1, p2, v2}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 22
    iget p2, v0, LE31;->b:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LFB1;->G0(Ljava/lang/String;)V

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 3

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 27
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    .line 28
    iget v1, v0, LX31;->c:I

    .line 29
    invoke-virtual {v0, v1, p1}, LX31;->e(ILjava/util/Collection;)Z

    move-result p1

    return p1

    .line 30
    :pswitch_0
    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    check-cast p1, Ljava/lang/Iterable;

    .line 32
    iget v1, v0, LE31;->b:I

    .line 33
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 34
    invoke-virtual {v0, v2}, LE31;->a(Ljava/lang/Object;)V

    goto :goto_0

    .line 35
    :cond_0
    iget p1, v0, LE31;->b:I

    if-eq v1, p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final clear()V
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0}, LX31;->h()V

    return-void

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0}, LE31;->d()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->i(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->g(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final containsAll(Ljava/util/Collection;)Z
    .locals 2

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, LX31;->i(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    :goto_0
    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, LE31;->g(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    goto :goto_2

    :cond_3
    const/4 p1, 0x1

    :goto_2
    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, p0}, LY31;->a(ILjava/util/List;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget-object v0, v0, LX31;->a:[Ljava/lang/Object;

    aget-object p1, v0, p1

    return-object p1

    :pswitch_0
    invoke-static {p1, p0}, LVc1;->a(ILjava/util/List;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->f(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final indexOf(Ljava/lang/Object;)I
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->j(Ljava/lang/Object;)I

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->g(Ljava/lang/Object;)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final isEmpty()Z
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v0, v0, LX31;->c:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0}, LE31;->h()Z

    move-result v0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LB31;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    :pswitch_0
    new-instance v0, LB31;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final lastIndexOf(Ljava/lang/Object;)I
    .locals 4

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v1, v0, LX31;->c:I

    add-int/lit8 v1, v1, -0x1

    iget-object v0, v0, LX31;->a:[Ljava/lang/Object;

    :goto_0
    if-ltz v1, :cond_1

    aget-object v2, v0, v1

    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_1
    const/4 v1, -0x1

    :goto_1
    return v1

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    const/4 v1, -0x1

    if-nez p1, :cond_3

    iget-object p1, v0, LE31;->a:[Ljava/lang/Object;

    iget v0, v0, LE31;->b:I

    add-int/lit8 v0, v0, -0x1

    :goto_2
    if-ge v1, v0, :cond_5

    aget-object v2, p1, v0

    if-nez v2, :cond_2

    :goto_3
    move v1, v0

    goto :goto_5

    :cond_2
    add-int/lit8 v0, v0, -0x1

    goto :goto_2

    :cond_3
    iget-object v2, v0, LE31;->a:[Ljava/lang/Object;

    iget v0, v0, LE31;->b:I

    add-int/lit8 v0, v0, -0x1

    :goto_4
    if-ge v1, v0, :cond_5

    aget-object v3, v2, v0

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v0, v0, -0x1

    goto :goto_4

    :cond_5
    :goto_5
    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final listIterator()Ljava/util/ListIterator;
    .locals 3

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    new-instance v0, LB31;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    .line 2
    :pswitch_0
    new-instance v0, LB31;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final listIterator(I)Ljava/util/ListIterator;
    .locals 2

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 3
    new-instance v0, LB31;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    .line 4
    :pswitch_0
    new-instance v0, LB31;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1, p0}, LB31;-><init>(IILjava/util/List;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 3
    invoke-static {p1, p0}, LY31;->a(ILjava/util/List;)V

    .line 4
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 5
    :pswitch_0
    invoke-static {p1, p0}, LVc1;->a(ILjava/util/List;)V

    .line 6
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->k(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0, p1}, LX31;->k(Ljava/lang/Object;)Z

    move-result p1

    return p1

    .line 2
    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 3

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget v1, v0, LX31;->c:I

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, LX31;->k(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget p1, v0, LX31;->c:I

    if-eq v1, p1, :cond_2

    const/4 p1, 0x1

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x0

    :goto_2
    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    check-cast p1, Ljava/lang/Iterable;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, LE31;->b:I

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, LE31;->j(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_3
    iget p1, v0, LE31;->b:I

    if-eq v1, p1, :cond_4

    const/4 p1, 0x1

    goto :goto_4

    :cond_4
    const/4 p1, 0x0

    :goto_4
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 5

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v1, v0, LX31;->c:I

    add-int/lit8 v2, v1, -0x1

    :goto_0
    const/4 v3, -0x1

    if-ge v3, v2, :cond_1

    iget-object v3, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v3, v3, v2

    invoke-interface {p1, v3}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v0, v2}, LX31;->l(I)Ljava/lang/Object;

    :cond_0
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_1
    iget p1, v0, LX31;->c:I

    if-eq v1, p1, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, LE31;->b:I

    iget-object v2, v0, LE31;->a:[Ljava/lang/Object;

    add-int/lit8 v3, v1, -0x1

    :goto_2
    const/4 v4, -0x1

    if-ge v4, v3, :cond_4

    aget-object v4, v2, v3

    invoke-interface {p1, v4}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {v0, v3}, LE31;->k(I)Ljava/lang/Object;

    :cond_3
    add-int/lit8 v3, v3, -0x1

    goto :goto_2

    :cond_4
    iget p1, v0, LE31;->b:I

    if-eq v1, p1, :cond_5

    const/4 p1, 0x1

    goto :goto_3

    :cond_5
    const/4 p1, 0x0

    :goto_3
    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, p0}, LY31;->a(ILjava/util/List;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget-object v0, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v1, v0, p1

    aput-object p2, v0, p1

    return-object v1

    :pswitch_0
    invoke-static {p1, p0}, LVc1;->a(ILjava/util/List;)V

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    if-ltz p1, :cond_0

    iget v1, v0, LE31;->b:I

    if-ge p1, v1, :cond_0

    iget-object v0, v0, LE31;->a:[Ljava/lang/Object;

    aget-object v1, v0, p1

    aput-object p2, v0, p1

    return-object v1

    :cond_0
    invoke-virtual {v0, p1}, LE31;->n(I)V

    const/4 p1, 0x0

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v0, v0, LX31;->c:I

    return v0

    :pswitch_0
    iget-object v0, p0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LE31;

    iget v0, v0, LE31;->b:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final subList(II)Ljava/util/List;
    .locals 2

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, p2, p0}, LY31;->b(IILjava/util/List;)V

    new-instance v0, LD31;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, LD31;-><init>(Ljava/util/List;III)V

    return-object v0

    :pswitch_0
    invoke-static {p1, p2, p0}, LVc1;->b(IILjava/util/List;)V

    new-instance v0, LD31;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LD31;-><init>(Ljava/util/List;III)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final toArray()[Ljava/lang/Object;
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    invoke-static {p0}, LR81;->T(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v0

    return-object v0

    .line 2
    :pswitch_0
    invoke-static {p0}, LR81;->T(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 1

    iget v0, p0, LC31;->a:I

    packed-switch v0, :pswitch_data_0

    .line 3
    invoke-static {p0, p1}, LR81;->U(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 4
    :pswitch_0
    const-string v0, "array"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, LR81;->U(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
