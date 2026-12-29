.class public final Ly01;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LNC;
.implements LnJ0;


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 4

    sget-object v0, LTx0;->a:LD02;

    invoke-static {p0, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGV;

    iget v0, v0, LGV;->a:F

    const/4 v1, 0x0

    int-to-float v2, v1

    cmpg-float v3, v0, v2

    if-gez v3, :cond_0

    move v0, v2

    :cond_0
    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result p3

    if-nez p3, :cond_1

    invoke-static {v0, v2}, LGV;->a(FF)I

    move-result p3

    if-lez p3, :cond_1

    const/4 p3, 0x1

    goto :goto_0

    :cond_1
    move p3, v1

    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result p4

    if-nez p4, :cond_2

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v1

    :cond_2
    if-eqz p3, :cond_3

    iget p4, p2, Leo1;->a:I

    invoke-static {p4, v1}, Ljava/lang/Math;->max(II)I

    move-result p4

    goto :goto_1

    :cond_3
    iget p4, p2, Leo1;->a:I

    :goto_1
    if-eqz p3, :cond_4

    iget p3, p2, Leo1;->b:I

    invoke-static {p3, v1}, Ljava/lang/Math;->max(II)I

    move-result p3

    goto :goto_2

    :cond_4
    iget p3, p2, Leo1;->b:I

    :goto_2
    new-instance v0, Lgc;

    invoke-direct {v0, p2, p4, p3}, Lgc;-><init>(Leo1;II)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p4, p3, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
