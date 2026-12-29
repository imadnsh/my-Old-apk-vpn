.class public interface abstract Lkm1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lkm1;LiE1;)V
    .locals 5

    sget-object v0, Ljm1;->a:Ljm1;

    check-cast p0, Lia;

    iget v1, p1, LiE1;->a:F

    iget v2, p1, LiE1;->d:F

    iget v3, p1, LiE1;->c:F

    iget v4, p1, LiE1;->b:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    const-string v1, "Invalid rectangle, make sure no value is NaN"

    invoke-static {v1}, Lka;->c(Ljava/lang/String;)V

    :cond_1
    iget-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    if-nez v1, :cond_2

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    :cond_2
    iget-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, LiE1;->a:F

    invoke-virtual {v1, p1, v4, v3, v2}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p1, p0, Lia;->a:Landroid/graphics/Path;

    iget-object p0, p0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lka;->b(Ljm1;)Landroid/graphics/Path$Direction;

    move-result-object v0

    invoke-virtual {p1, p0, v0}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    return-void
.end method

.method public static b(Lia;Lkm1;)V
    .locals 3

    iget-object p0, p0, Lia;->a:Landroid/graphics/Path;

    instance-of v0, p1, Lia;

    if-eqz v0, :cond_0

    check-cast p1, Lia;

    iget-object p1, p1, Lia;->a:Landroid/graphics/Path;

    const-wide/16 v0, 0x0

    long-to-int v2, v0

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-virtual {p0, p1, v2, v0}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;FF)V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Unable to obtain android.graphics.Path"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static c(Lkm1;LMJ1;)V
    .locals 13

    sget-object v0, Ljm1;->a:Ljm1;

    check-cast p0, Lia;

    iget-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    if-nez v1, :cond_0

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    :cond_0
    iget-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget v2, p1, LMJ1;->a:F

    iget-wide v3, p1, LMJ1;->h:J

    iget-wide v5, p1, LMJ1;->g:J

    iget-wide v7, p1, LMJ1;->f:J

    iget-wide v9, p1, LMJ1;->e:J

    iget v11, p1, LMJ1;->b:F

    iget v12, p1, LMJ1;->c:F

    iget p1, p1, LMJ1;->d:F

    invoke-virtual {v1, v2, v11, v12, p1}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p1, p0, Lia;->c:[F

    if-nez p1, :cond_1

    const/16 p1, 0x8

    new-array p1, p1, [F

    iput-object p1, p0, Lia;->c:[F

    :cond_1
    iget-object p1, p0, Lia;->c:[F

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v1, 0x20

    shr-long v11, v9, v1

    long-to-int v2, v11

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v11, 0x0

    aput v2, p1, v11

    const-wide v11, 0xffffffffL

    and-long/2addr v9, v11

    long-to-int v2, v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v9, 0x1

    aput v2, p1, v9

    shr-long v9, v7, v1

    long-to-int v2, v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v9, 0x2

    aput v2, p1, v9

    and-long/2addr v7, v11

    long-to-int v2, v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v7, 0x3

    aput v2, p1, v7

    shr-long v7, v5, v1

    long-to-int v2, v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v7, 0x4

    aput v2, p1, v7

    and-long/2addr v5, v11

    long-to-int v2, v5

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v5, 0x5

    aput v2, p1, v5

    shr-long v1, v3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const/4 v2, 0x6

    aput v1, p1, v2

    and-long v1, v3, v11

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const/4 v2, 0x7

    aput v1, p1, v2

    iget-object p1, p0, Lia;->a:Landroid/graphics/Path;

    iget-object v1, p0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p0, p0, Lia;->c:[F

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lka;->b(Ljm1;)Landroid/graphics/Path$Direction;

    move-result-object v0

    invoke-virtual {p1, v1, p0, v0}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    return-void
.end method
