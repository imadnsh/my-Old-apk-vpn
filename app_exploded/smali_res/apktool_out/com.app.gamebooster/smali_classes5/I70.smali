.class public final LI70;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:LbU;

.field public b:F


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 4

    invoke-static {p3, p4}, LqE;->d(J)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LI70;->a:LbU;

    sget-object v1, LbU;->a:LbU;

    if-eq v0, v1, :cond_2

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, LI70;->b:F

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v1

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v2

    if-ge v0, v1, :cond_0

    move v0, v1

    :cond_0
    if-le v0, v2, :cond_1

    goto :goto_0

    :cond_1
    move v2, v0

    :goto_0
    move v0, v2

    goto :goto_1

    :cond_2
    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v2

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v0

    :goto_1
    invoke-static {p3, p4}, LqE;->c(J)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, p0, LI70;->a:LbU;

    sget-object v3, LbU;->b:LbU;

    if-eq v1, v3, :cond_5

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v1

    int-to-float v1, v1

    iget v3, p0, LI70;->b:F

    mul-float/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v3

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    if-ge v1, v3, :cond_3

    move v1, v3

    :cond_3
    if-le v1, p3, :cond_4

    goto :goto_2

    :cond_4
    move p3, v1

    :goto_2
    move p4, p3

    goto :goto_3

    :cond_5
    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v1

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    move p4, p3

    move p3, v1

    :goto_3
    invoke-static {v2, v0, p3, p4}, LtE;->a(IIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lui;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, Lui;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
