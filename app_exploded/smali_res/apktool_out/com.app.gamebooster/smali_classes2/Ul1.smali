.class public final LUl1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:F

.field public b:LLl1;


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 4

    iget-object v0, p0, LUl1;->b:LLl1;

    const v1, 0x7fffffff

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    if-eq v2, v1, :cond_0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget v2, p0, LUl1;->a:F

    mul-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eq v0, v1, :cond_1

    move v2, v0

    goto :goto_1

    :cond_1
    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v2

    :goto_1
    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v3

    if-eq v0, v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v0

    :goto_2
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    invoke-static {v2, v0, v3, p3}, LtE;->a(IIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lui;

    const/4 v1, 0x4

    invoke-direct {v0, p2, v1}, Lui;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
