.class public final Lvi;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:F


# virtual methods
.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    const p1, 0x7fffffff

    if-eq p3, p1, :cond_0

    int-to-float p1, p3

    iget p2, p0, Lvi;->a:F

    div-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    const p1, 0x7fffffff

    if-eq p3, p1, :cond_0

    int-to-float p1, p3

    iget p2, p0, Lvi;->a:F

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 7

    const/4 v0, 0x1

    invoke-virtual {p0, p3, p4, v0}, Lvi;->s0(JZ)J

    move-result-wide v1

    const-wide/16 v3, 0x0

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    const/4 v6, 0x0

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p3, p4, v0}, Lvi;->r0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p3, p4, v0}, Lvi;->u0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p3, p4, v0}, Lvi;->t0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p0, p3, p4, v6}, Lvi;->s0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {p0, p3, p4, v6}, Lvi;->r0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {p0, p3, p4, v6}, Lvi;->u0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_0

    :cond_6
    invoke-virtual {p0, p3, p4, v6}, Lvi;->t0(JZ)J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_0

    :cond_7
    move-wide v1, v3

    :goto_0
    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_b

    const/16 p3, 0x20

    shr-long p3, v1, p3

    long-to-int p3, p3

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int p4, v1

    if-ltz p3, :cond_8

    move v1, v0

    goto :goto_1

    :cond_8
    move v1, v6

    :goto_1
    if-ltz p4, :cond_9

    goto :goto_2

    :cond_9
    move v0, v6

    :goto_2
    and-int/2addr v0, v1

    if-nez v0, :cond_a

    const-string v0, "width and height must be >= 0"

    invoke-static {v0}, Luw0;->a(Ljava/lang/String;)V

    :cond_a
    invoke-static {p3, p3, p4, p4}, LtE;->h(IIII)J

    move-result-wide p3

    :cond_b
    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lui;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, Lui;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    const p1, 0x7fffffff

    if-eq p3, p1, :cond_0

    int-to-float p1, p3

    iget p2, p0, Lvi;->a:F

    div-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    const p1, 0x7fffffff

    if-eq p3, p1, :cond_0

    int-to-float p1, p3

    iget p2, p0, Lvi;->a:F

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1
.end method

.method public final r0(JZ)J
    .locals 4

    invoke-static {p1, p2}, LqE;->g(J)I

    move-result v0

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_1

    int-to-float v1, v0

    iget v2, p0, Lvi;->a:F

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v1, :cond_1

    if-eqz p3, :cond_0

    invoke-static {v1, v0, p1, p2}, Lbz0;->K(IIJ)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    int-to-long p1, v1

    const/16 p3, 0x20

    shl-long/2addr p1, p3

    int-to-long v0, v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_1
    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public final s0(JZ)J
    .locals 4

    invoke-static {p1, p2}, LqE;->h(J)I

    move-result v0

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_1

    int-to-float v1, v0

    iget v2, p0, Lvi;->a:F

    div-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v1, :cond_1

    if-eqz p3, :cond_0

    invoke-static {v0, v1, p1, p2}, Lbz0;->K(IIJ)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    int-to-long p1, v0

    const/16 p3, 0x20

    shl-long/2addr p1, p3

    int-to-long v0, v1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_1
    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public final t0(JZ)J
    .locals 4

    invoke-static {p1, p2}, LqE;->i(J)I

    move-result v0

    int-to-float v1, v0

    iget v2, p0, Lvi;->a:F

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v1, :cond_1

    if-eqz p3, :cond_0

    invoke-static {v1, v0, p1, p2}, Lbz0;->K(IIJ)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    int-to-long p1, v1

    const/16 p3, 0x20

    shl-long/2addr p1, p3

    int-to-long v0, v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_1
    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public final u0(JZ)J
    .locals 4

    invoke-static {p1, p2}, LqE;->j(J)I

    move-result v0

    int-to-float v1, v0

    iget v2, p0, Lvi;->a:F

    div-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v1, :cond_1

    if-eqz p3, :cond_0

    invoke-static {v0, v1, p1, p2}, Lbz0;->K(IIJ)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    int-to-long p1, v0

    const/16 p3, 0x20

    shl-long/2addr p1, p3

    int-to-long v0, v1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_1
    const-wide/16 p1, 0x0

    return-wide p1
.end method
