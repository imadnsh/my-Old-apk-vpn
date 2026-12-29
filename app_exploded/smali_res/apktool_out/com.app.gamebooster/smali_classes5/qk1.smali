.class public final Lqk1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:F

.field public b:F

.field public c:F

.field public d:F

.field public e:Z


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 5

    iget v0, p0, Lqk1;->a:F

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    iget v1, p0, Lqk1;->c:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v1

    add-int/2addr v1, v0

    iget v0, p0, Lqk1;->b:F

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    iget v2, p0, Lqk1;->d:F

    invoke-interface {p1, v2}, LcR;->G(F)I

    move-result v2

    add-int/2addr v2, v0

    neg-int v0, v1

    neg-int v3, v2

    invoke-static {v0, v3, p3, p4}, LtE;->i(IIJ)J

    move-result-wide v3

    invoke-interface {p2, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v0, p2, Leo1;->a:I

    add-int/2addr v0, v1

    invoke-static {v0, p3, p4}, LtE;->g(IJ)I

    move-result v0

    iget v1, p2, Leo1;->b:I

    add-int/2addr v1, v2

    invoke-static {v1, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, LS;

    const/16 v1, 0x18

    invoke-direct {p4, v1, p0, p2}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v0, p3, p2, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
