.class public interface abstract LcR;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public G(F)I
    .locals 1

    invoke-interface {p0, p1}, LcR;->f0(F)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const p1, 0x7fffffff

    return p1

    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1
.end method

.method public I(J)F
    .locals 4

    invoke-static {p1, p2}, LM92;->b(J)J

    move-result-wide v0

    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Only Sp can convert to Px"

    invoke-static {v0}, Luw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0, p1, p2}, LcR;->n(J)F

    move-result p1

    invoke-interface {p0, p1}, LcR;->f0(F)F

    move-result p1

    return p1
.end method

.method public X(I)F
    .locals 1

    int-to-float p1, p1

    invoke-interface {p0}, LcR;->getDensity()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public Y(F)F
    .locals 1

    invoke-interface {p0}, LcR;->getDensity()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public abstract d0()F
.end method

.method public f0(F)F
    .locals 1

    invoke-interface {p0}, LcR;->getDensity()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public abstract getDensity()F
.end method

.method public h(F)J
    .locals 3

    sget-object v0, Lfc0;->a:[F

    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    const v1, 0x3f83d70a    # 1.03f

    cmpl-float v0, v0, v1

    const-wide v1, 0x100000000L

    if-ltz v0, :cond_1

    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    invoke-static {v0}, Lfc0;->a(F)Lec0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lec0;->a(F)F

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    div-float/2addr p1, v0

    :goto_0
    invoke-static {p1, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v0

    return-wide v0

    :cond_1
    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    div-float/2addr p1, v0

    invoke-static {p1, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public i(J)J
    .locals 3

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v2, p1, v0

    if-eqz v2, :cond_0

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-interface {p0, v0}, LcR;->Y(F)F

    move-result v0

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-interface {p0, p1}, LcR;->Y(F)F

    move-result p1

    invoke-static {v0, p1}, Lrh0;->b(FF)J

    move-result-wide p1

    return-wide p1

    :cond_0
    return-wide v0
.end method

.method public m0(J)J
    .locals 4

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v2, p1, v0

    if-eqz v2, :cond_0

    invoke-static {p1, p2}, LJV;->b(J)F

    move-result v0

    invoke-interface {p0, v0}, LcR;->f0(F)F

    move-result v0

    invoke-static {p1, p2}, LJV;->a(J)F

    move-result p1

    invoke-interface {p0, p1}, LcR;->f0(F)F

    move-result p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v0, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    return-wide p1

    :cond_0
    return-wide v0
.end method

.method public n(J)F
    .locals 4

    invoke-static {p1, p2}, LM92;->b(J)J

    move-result-wide v0

    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Only Sp can convert to Px"

    invoke-static {v0}, Luw0;->b(Ljava/lang/String;)V

    :cond_0
    sget-object v0, Lfc0;->a:[F

    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    const v1, 0x3f83d70a    # 1.03f

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_2

    invoke-interface {p0}, LcR;->d0()F

    move-result v0

    invoke-static {v0}, Lfc0;->a(F)Lec0;

    move-result-object v0

    invoke-static {p1, p2}, LM92;->c(J)F

    move-result p1

    if-nez v0, :cond_1

    invoke-interface {p0}, LcR;->d0()F

    move-result p2

    :goto_0
    mul-float/2addr p2, p1

    return p2

    :cond_1
    invoke-interface {v0, p1}, Lec0;->b(F)F

    move-result p1

    return p1

    :cond_2
    invoke-static {p1, p2}, LM92;->c(J)F

    move-result p1

    invoke-interface {p0}, LcR;->d0()F

    move-result p2

    goto :goto_0
.end method

.method public u(F)J
    .locals 2

    invoke-interface {p0, p1}, LcR;->Y(F)F

    move-result p1

    invoke-interface {p0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method
