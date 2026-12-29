.class public final Lcom/adapty/ui/internal/ui/element/LinearProgressElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LiE1;",
        "rect",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "cornerRadius",
        "LcR;",
        "density",
        "Lkm1;",
        "buildProgressPath",
        "(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$buildProgressPath(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElementKt;->buildProgressPath(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;

    move-result-object p0

    return-object p0
.end method

.method private static final buildProgressPath(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    invoke-static {}, Lka;->a()Lia;

    move-result-object v2

    if-nez p1, :cond_0

    invoke-static {v2, v0}, Lkm1;->a(Lkm1;LiE1;)V

    return-object v2

    :cond_0
    iget v3, v0, LiE1;->c:F

    iget v4, v0, LiE1;->a:F

    sub-float/2addr v3, v4

    iget v4, v0, LiE1;->d:F

    iget v5, v0, LiE1;->b:F

    sub-float/2addr v4, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v3

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr v3, v4

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopLeft()F

    move-result v4

    invoke-interface {v1, v4}, LcR;->f0(F)F

    move-result v4

    cmpl-float v5, v4, v3

    if-lez v5, :cond_1

    move v4, v3

    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getTopRight()F

    move-result v5

    invoke-interface {v1, v5}, LcR;->f0(F)F

    move-result v5

    cmpl-float v6, v5, v3

    if-lez v6, :cond_2

    move v5, v3

    :cond_2
    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomRight()F

    move-result v6

    invoke-interface {v1, v6}, LcR;->f0(F)F

    move-result v6

    cmpl-float v7, v6, v3

    if-lez v7, :cond_3

    move v6, v3

    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;->getBottomLeft()F

    move-result v7

    invoke-interface {v1, v7}, LcR;->f0(F)F

    move-result v1

    cmpl-float v7, v1, v3

    if-lez v7, :cond_4

    goto :goto_0

    :cond_4
    move v3, v1

    :goto_0
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v7, v1

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v9, v1

    const/16 v1, 0x20

    shl-long/2addr v7, v1

    const-wide v11, 0xffffffffL

    and-long/2addr v9, v11

    or-long v18, v7, v9

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v7, v4

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    shl-long/2addr v7, v1

    and-long/2addr v4, v11

    or-long v20, v7, v4

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v6, v6

    shl-long/2addr v4, v1

    and-long/2addr v6, v11

    or-long v22, v4, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v6, v3

    shl-long v3, v4, v1

    and-long v5, v6, v11

    or-long v24, v3, v5

    new-instance v13, LMJ1;

    iget v14, v0, LiE1;->a:F

    iget v15, v0, LiE1;->b:F

    iget v1, v0, LiE1;->c:F

    iget v0, v0, LiE1;->d:F

    move/from16 v17, v0

    move/from16 v16, v1

    invoke-direct/range {v13 .. v25}, LMJ1;-><init>(FFFFJJJJ)V

    invoke-static {v2, v13}, Lkm1;->c(Lkm1;LMJ1;)V

    return-object v2
.end method
