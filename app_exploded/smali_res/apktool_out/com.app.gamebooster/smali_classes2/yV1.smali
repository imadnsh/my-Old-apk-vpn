.class public final LyV1;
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
.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    check-cast p1, LpX0;

    invoke-virtual {p0, p1}, LyV1;->r0(LpX0;)J

    move-result-wide v0

    invoke-static {v0, v1}, LqE;->e(J)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result p1

    return p1

    :cond_0
    iget-boolean p1, p0, LyV1;->e:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p3, v0, v1}, LtE;->g(IJ)I

    move-result p3

    :goto_0
    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    invoke-static {p1, v0, v1}, LtE;->f(IJ)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    check-cast p1, LpX0;

    invoke-virtual {p0, p1}, LyV1;->r0(LpX0;)J

    move-result-wide v0

    invoke-static {v0, v1}, LqE;->f(J)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result p1

    return p1

    :cond_0
    iget-boolean p1, p0, LyV1;->e:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p3, v0, v1}, LtE;->f(IJ)I

    move-result p3

    :goto_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    invoke-static {p1, v0, v1}, LtE;->g(IJ)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 6

    invoke-virtual {p0, p1}, LyV1;->r0(LpX0;)J

    move-result-wide v0

    iget-boolean v2, p0, LyV1;->e:Z

    if-eqz v2, :cond_0

    invoke-static {p3, p4, v0, v1}, LtE;->e(JJ)J

    move-result-wide p3

    goto :goto_4

    :cond_0
    iget v2, p0, LyV1;->a:F

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {v0, v1}, LqE;->j(J)I

    move-result v2

    goto :goto_0

    :cond_1
    invoke-static {p3, p4}, LqE;->j(J)I

    move-result v2

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result v3

    if-le v2, v3, :cond_2

    move v2, v3

    :cond_2
    :goto_0
    iget v3, p0, LyV1;->c:F

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_3

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result v3

    goto :goto_1

    :cond_3
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v3

    invoke-static {v0, v1}, LqE;->j(J)I

    move-result v4

    if-ge v3, v4, :cond_4

    move v3, v4

    :cond_4
    :goto_1
    iget v4, p0, LyV1;->b:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-static {v0, v1}, LqE;->i(J)I

    move-result v4

    goto :goto_2

    :cond_5
    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v4

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result v5

    if-le v4, v5, :cond_6

    move v4, v5

    :cond_6
    :goto_2
    iget v5, p0, LyV1;->d:F

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_7

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result p3

    goto :goto_3

    :cond_7
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    invoke-static {v0, v1}, LqE;->i(J)I

    move-result p4

    if-ge p3, p4, :cond_8

    move p3, p4

    :cond_8
    :goto_3
    invoke-static {v2, v3, v4, p3}, LtE;->a(IIII)J

    move-result-wide p3

    :goto_4
    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lui;

    const/4 v1, 0x5

    invoke-direct {v0, p2, v1}, Lui;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    check-cast p1, LpX0;

    invoke-virtual {p0, p1}, LyV1;->r0(LpX0;)J

    move-result-wide v0

    invoke-static {v0, v1}, LqE;->e(J)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {v0, v1}, LqE;->g(J)I

    move-result p1

    return p1

    :cond_0
    iget-boolean p1, p0, LyV1;->e:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p3, v0, v1}, LtE;->g(IJ)I

    move-result p3

    :goto_0
    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    invoke-static {p1, v0, v1}, LtE;->f(IJ)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 2

    check-cast p1, LpX0;

    invoke-virtual {p0, p1}, LyV1;->r0(LpX0;)J

    move-result-wide v0

    invoke-static {v0, v1}, LqE;->f(J)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {v0, v1}, LqE;->h(J)I

    move-result p1

    return p1

    :cond_0
    iget-boolean p1, p0, LyV1;->e:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p3, v0, v1}, LtE;->f(IJ)I

    move-result p3

    :goto_0
    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    invoke-static {p1, v0, v1}, LtE;->g(IJ)I

    move-result p1

    return p1
.end method

.method public final r0(LpX0;)J
    .locals 6

    iget v0, p0, LyV1;->c:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    const v1, 0x7fffffff

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget v0, p0, LyV1;->c:F

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    if-gez v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :cond_1
    :goto_0
    iget v3, p0, LyV1;->d:F

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_2

    iget v3, p0, LyV1;->d:F

    invoke-interface {p1, v3}, LcR;->G(F)I

    move-result v3

    if-gez v3, :cond_3

    move v3, v2

    goto :goto_1

    :cond_2
    move v3, v1

    :cond_3
    :goto_1
    iget v4, p0, LyV1;->a:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_6

    iget v4, p0, LyV1;->a:F

    invoke-interface {p1, v4}, LcR;->G(F)I

    move-result v4

    if-gez v4, :cond_4

    move v4, v2

    :cond_4
    if-le v4, v0, :cond_5

    move v4, v0

    :cond_5
    if-eq v4, v1, :cond_6

    goto :goto_2

    :cond_6
    move v4, v2

    :goto_2
    iget v5, p0, LyV1;->b:F

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_9

    iget v5, p0, LyV1;->b:F

    invoke-interface {p1, v5}, LcR;->G(F)I

    move-result p1

    if-gez p1, :cond_7

    move p1, v2

    :cond_7
    if-le p1, v3, :cond_8

    move p1, v3

    :cond_8
    if-eq p1, v1, :cond_9

    move v2, p1

    :cond_9
    invoke-static {v4, v0, v2, v3}, LtE;->a(IIII)J

    move-result-wide v0

    return-wide v0
.end method
