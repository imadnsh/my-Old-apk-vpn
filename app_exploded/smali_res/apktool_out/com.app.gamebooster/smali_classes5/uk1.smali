.class public final Luk1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:Lrk1;


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 9

    iget-object v0, p0, Luk1;->a:Lrk1;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v1

    check-cast v0, Ltk1;

    invoke-virtual {v0, v1}, Ltk1;->a(LbJ0;)F

    move-result v0

    iget-object v1, p0, Luk1;->a:Lrk1;

    check-cast v1, Ltk1;

    iget v2, v1, Ltk1;->b:F

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v3

    invoke-virtual {v1, v3}, Ltk1;->b(LbJ0;)F

    move-result v1

    iget-object v3, p0, Luk1;->a:Lrk1;

    check-cast v3, Ltk1;

    iget v3, v3, Ltk1;->d:F

    const/4 v4, 0x0

    int-to-float v5, v4

    invoke-static {v0, v5}, LGV;->a(FF)I

    move-result v6

    const/4 v7, 0x1

    if-ltz v6, :cond_0

    move v6, v7

    goto :goto_0

    :cond_0
    move v6, v4

    :goto_0
    invoke-static {v2, v5}, LGV;->a(FF)I

    move-result v8

    if-ltz v8, :cond_1

    move v8, v7

    goto :goto_1

    :cond_1
    move v8, v4

    :goto_1
    and-int/2addr v6, v8

    invoke-static {v1, v5}, LGV;->a(FF)I

    move-result v8

    if-ltz v8, :cond_2

    move v8, v7

    goto :goto_2

    :cond_2
    move v8, v4

    :goto_2
    and-int/2addr v6, v8

    invoke-static {v3, v5}, LGV;->a(FF)I

    move-result v5

    if-ltz v5, :cond_3

    move v4, v7

    :cond_3
    and-int/2addr v4, v6

    if-nez v4, :cond_4

    const-string v4, "Padding must be non-negative"

    invoke-static {v4}, Lqw0;->a(Ljava/lang/String;)V

    :cond_4
    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v1

    add-int/2addr v1, v0

    invoke-interface {p1, v2}, LcR;->G(F)I

    move-result v2

    invoke-interface {p1, v3}, LcR;->G(F)I

    move-result v3

    add-int/2addr v3, v2

    neg-int v4, v1

    neg-int v5, v3

    invoke-static {v4, v5, p3, p4}, LtE;->i(IIJ)J

    move-result-wide v4

    invoke-interface {p2, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v4, p2, Leo1;->a:I

    add-int/2addr v4, v1

    invoke-static {v4, p3, p4}, LtE;->g(IJ)I

    move-result v1

    iget v4, p2, Leo1;->b:I

    add-int/2addr v4, v3

    invoke-static {v4, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, LZw0;

    const/4 v3, 0x1

    invoke-direct {p4, p2, v0, v2, v3}, LZw0;-><init>(Leo1;III)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v1, p3, p2, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
