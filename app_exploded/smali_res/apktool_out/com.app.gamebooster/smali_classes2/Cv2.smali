.class public final LCv2;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:LbU;

.field public b:Z

.field public c:Lkotlin/jvm/functions/Function2;


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 8

    iget-object v0, p0, LCv2;->a:LbU;

    sget-object v1, LbU;->a:LbU;

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v0

    :goto_0
    iget-object v3, p0, LCv2;->a:LbU;

    sget-object v4, LbU;->b:LbU;

    if-eq v3, v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v2

    :goto_1
    iget-object v3, p0, LCv2;->a:LbU;

    const v5, 0x7fffffff

    if-eq v3, v1, :cond_2

    iget-boolean v1, p0, LCv2;->b:Z

    if-eqz v1, :cond_2

    move v1, v5

    goto :goto_2

    :cond_2
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v1

    :goto_2
    iget-object v3, p0, LCv2;->a:LbU;

    if-eq v3, v4, :cond_3

    iget-boolean v3, p0, LCv2;->b:Z

    if-eqz v3, :cond_3

    goto :goto_3

    :cond_3
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v5

    :goto_3
    invoke-static {v0, v1, v2, v5}, LtE;->a(IIII)J

    move-result-wide v0

    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v5

    iget p2, v5, Leo1;->a:I

    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v0

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v1

    invoke-static {p2, v0, v1}, Lfk0;->r(III)I

    move-result v4

    iget p2, v5, Leo1;->b:I

    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v0

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    invoke-static {p2, v0, p3}, Lfk0;->r(III)I

    move-result v6

    new-instance v2, LBv2;

    move-object v3, p0

    move-object v7, p1

    invoke-direct/range {v2 .. v7}, LBv2;-><init>(LCv2;ILeo1;ILpX0;)V

    sget-object p1, Lt00;->a:Lt00;

    invoke-interface {v7, v4, v6, p1, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
