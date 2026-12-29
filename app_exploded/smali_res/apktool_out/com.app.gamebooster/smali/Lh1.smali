.class public final LLh1;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:F

.field public final d:F

.field public final e:F

.field public f:LEp;

.field public final g:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;IFFFFLEp;)V
    .locals 0

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, LLh1;->a:Landroid/content/Context;

    iput p2, p0, LLh1;->b:I

    iput p3, p0, LLh1;->c:F

    iput p4, p0, LLh1;->d:F

    iput p6, p0, LLh1;->e:F

    iput-object p7, p0, LLh1;->f:LEp;

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 p2, 0x3f000000    # 0.5f

    mul-float/2addr p5, p2

    invoke-static {p5}, Lth0;->X(F)F

    move-result p3

    cmpl-float p4, p3, p2

    const/4 p5, 0x0

    if-lez p4, :cond_0

    sub-float/2addr p3, p2

    const p2, 0x3f13cd36

    div-float/2addr p3, p2

    goto :goto_0

    :cond_0
    move p3, p5

    :goto_0
    cmpl-float p2, p3, p5

    if-lez p2, :cond_1

    new-instance p2, Landroid/graphics/BlurMaskFilter;

    sget-object p4, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {p2, p3, p4}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    :cond_1
    iput-object p1, p0, LLh1;->g:Landroid/graphics/Paint;

    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "canvas"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    int-to-float v3, v3

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    iget-object v4, v0, LLh1;->f:LEp;

    if-eqz v4, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v5

    iget-object v6, v0, LLh1;->a:Landroid/content/Context;

    invoke-virtual {v4, v5, v6, v2, v3}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v2

    iget-object v3, v2, LXC;->d:LAG;

    iget-object v4, v2, LXC;->c:LAG;

    iget-object v5, v2, LXC;->b:LAG;

    iget-object v2, v2, LXC;->a:LAG;

    new-instance v6, LXC;

    new-instance v7, LAG;

    iget v8, v2, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    iget v2, v2, LAG;->b:F

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    invoke-direct {v7, v8, v2}, LAG;-><init>(FF)V

    new-instance v2, LAG;

    iget v8, v5, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    iget v5, v5, LAG;->b:F

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    invoke-direct {v2, v8, v5}, LAG;-><init>(FF)V

    new-instance v5, LAG;

    iget v8, v4, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    iget v4, v4, LAG;->b:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    invoke-direct {v5, v8, v4}, LAG;-><init>(FF)V

    new-instance v4, LAG;

    iget v8, v3, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    iget v3, v3, LAG;->b:F

    invoke-static {v3}, Lth0;->X(F)F

    move-result v3

    invoke-direct {v4, v8, v3}, LAG;-><init>(FF)V

    invoke-direct {v6, v7, v2, v5, v4}, LXC;-><init>(LAG;LAG;LAG;LAG;)V

    goto :goto_0

    :cond_0
    const/4 v6, 0x0

    :goto_0
    iget v2, v0, LLh1;->e:F

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    new-instance v3, Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    neg-float v4, v2

    invoke-virtual {v3, v4, v4}, Landroid/graphics/RectF;->inset(FF)V

    iget v4, v0, LLh1;->c:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    iget v5, v0, LLh1;->d:F

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    invoke-virtual {v3, v4, v5}, Landroid/graphics/RectF;->offset(FF)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    move-result v4

    iget-object v5, v0, LLh1;->g:Landroid/graphics/Paint;

    if-eqz v6, :cond_1

    iget-object v7, v6, LXC;->a:LAG;

    invoke-virtual {v6}, LXC;->a()Z

    move-result v8

    const/4 v9, 0x1

    if-ne v8, v9, :cond_1

    new-instance v8, Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v10

    invoke-direct {v8, v10}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    const v10, 0x3ecccccd    # 0.4f

    invoke-virtual {v8, v10, v10}, Landroid/graphics/RectF;->inset(FF)V

    new-instance v10, Landroid/graphics/Path;

    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    iget v11, v7, LAG;->a:F

    iget v12, v7, LAG;->b:F

    iget-object v13, v6, LXC;->b:LAG;

    iget v14, v13, LAG;->a:F

    iget v15, v13, LAG;->b:F

    move/from16 v16, v9

    iget-object v9, v6, LXC;->d:LAG;

    iget v0, v9, LAG;->a:F

    move/from16 v17, v0

    iget v0, v9, LAG;->b:F

    iget-object v6, v6, LXC;->c:LAG;

    move/from16 v18, v0

    iget v0, v6, LAG;->a:F

    move/from16 v19, v0

    iget v0, v6, LAG;->b:F

    move/from16 v20, v0

    const/16 v0, 0x8

    move/from16 v21, v11

    new-array v11, v0, [F

    const/16 v22, 0x0

    aput v21, v11, v22

    aput v12, v11, v16

    const/4 v12, 0x2

    aput v14, v11, v12

    const/4 v14, 0x3

    aput v15, v11, v14

    const/4 v15, 0x4

    aput v17, v11, v15

    const/16 v17, 0x5

    aput v18, v11, v17

    const/16 v18, 0x6

    aput v19, v11, v18

    const/16 v19, 0x7

    aput v20, v11, v19

    move/from16 v20, v12

    sget-object v12, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v10, v8, v11, v12}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    invoke-virtual {v1, v10}, Landroid/graphics/Canvas;->clipOutPath(Landroid/graphics/Path;)Z

    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    iget v10, v7, LAG;->a:F

    invoke-static {v10, v2}, Lje0;->f(FF)F

    move-result v10

    iget v7, v7, LAG;->b:F

    invoke-static {v7, v2}, Lje0;->f(FF)F

    move-result v7

    iget v11, v13, LAG;->a:F

    invoke-static {v11, v2}, Lje0;->f(FF)F

    move-result v11

    iget v13, v13, LAG;->b:F

    invoke-static {v13, v2}, Lje0;->f(FF)F

    move-result v13

    move/from16 v21, v14

    iget v14, v9, LAG;->a:F

    invoke-static {v14, v2}, Lje0;->f(FF)F

    move-result v14

    iget v9, v9, LAG;->b:F

    invoke-static {v9, v2}, Lje0;->f(FF)F

    move-result v9

    move/from16 v23, v15

    iget v15, v6, LAG;->a:F

    invoke-static {v15, v2}, Lje0;->f(FF)F

    move-result v15

    iget v6, v6, LAG;->b:F

    invoke-static {v6, v2}, Lje0;->f(FF)F

    move-result v2

    new-array v0, v0, [F

    aput v10, v0, v22

    aput v7, v0, v16

    aput v11, v0, v20

    aput v13, v0, v21

    aput v14, v0, v23

    aput v9, v0, v17

    aput v15, v0, v18

    aput v2, v0, v19

    invoke-virtual {v8, v3, v0, v12}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    invoke-virtual {v1, v8, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_1

    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->clipOutRect(Landroid/graphics/Rect;)Z

    invoke-virtual {v1, v3, v5}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    :goto_1
    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-void
.end method

.method public final getOpacity()I
    .locals 3

    iget-object v0, p0, LLh1;->g:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    move-result v0

    const/16 v1, 0xff

    if-ne v0, v1, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    const/4 v2, 0x1

    if-gt v2, v0, :cond_1

    if-ge v0, v1, :cond_1

    const/4 v0, -0x3

    return v0

    :cond_1
    const/4 v0, -0x2

    return v0
.end method

.method public final setAlpha(I)V
    .locals 2

    int-to-float p1, p1

    const/high16 v0, 0x437f0000    # 255.0f

    div-float/2addr p1, v0

    iget v1, p0, LLh1;->b:I

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, v0

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result p1

    iget-object v0, p0, LLh1;->g:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    iget-object v0, p0, LLh1;->g:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
