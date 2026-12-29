.class public final LPw0;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public g:Lsr2;

.field public h:LEp;

.field public final i:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;IFFFFLsr2;LEp;)V
    .locals 0

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, LPw0;->a:Landroid/content/Context;

    iput p2, p0, LPw0;->b:I

    iput p3, p0, LPw0;->c:F

    iput p4, p0, LPw0;->d:F

    iput p5, p0, LPw0;->e:F

    iput p6, p0, LPw0;->f:F

    iput-object p7, p0, LPw0;->g:Lsr2;

    iput-object p8, p0, LPw0;->h:LEp;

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
    iput-object p1, p0, LPw0;->i:Landroid/graphics/Paint;

    return-void
.end method

.method public static a(FLjava/lang/Float;)F
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    sub-float/2addr p0, p1

    cmpg-float p1, p0, v0

    if-gez p1, :cond_1

    return v0

    :cond_1
    return p0
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v3, LUv2;->c:[F

    const-string v2, "canvas"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LPw0;->h:LEp;

    iget-object v4, v0, LPw0;->a:Landroid/content/Context;

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v6

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Rect;->width()I

    move-result v7

    int-to-float v7, v7

    invoke-static {v7}, Lth0;->W(F)F

    move-result v7

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v8

    int-to-float v8, v8

    invoke-static {v8}, Lth0;->W(F)F

    move-result v8

    invoke-virtual {v2, v6, v4, v7, v8}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const/4 v6, 0x1

    if-eqz v2, :cond_1

    iget-object v7, v2, LXC;->a:LAG;

    invoke-virtual {v2}, LXC;->a()Z

    move-result v8

    if-ne v8, v6, :cond_1

    new-instance v8, LXC;

    new-instance v9, LAG;

    iget-object v10, v2, LXC;->d:LAG;

    iget-object v11, v2, LXC;->c:LAG;

    iget-object v2, v2, LXC;->b:LAG;

    iget v12, v7, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    iget v7, v7, LAG;->b:F

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    invoke-direct {v9, v12, v7}, LAG;-><init>(FF)V

    new-instance v7, LAG;

    iget v12, v2, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    iget v2, v2, LAG;->b:F

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    invoke-direct {v7, v12, v2}, LAG;-><init>(FF)V

    new-instance v2, LAG;

    iget v12, v11, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    iget v11, v11, LAG;->b:F

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    invoke-direct {v2, v12, v11}, LAG;-><init>(FF)V

    new-instance v11, LAG;

    iget v12, v10, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    iget v10, v10, LAG;->b:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    invoke-direct {v11, v12, v10}, LAG;-><init>(FF)V

    invoke-direct {v8, v9, v7, v2, v11}, LXC;-><init>(LAG;LAG;LAG;LAG;)V

    goto :goto_1

    :cond_1
    const/4 v8, 0x0

    :goto_1
    iget-object v2, v0, LPw0;->g:Lsr2;

    if-eqz v2, :cond_2

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v7

    invoke-virtual {v2, v7, v4}, Lsr2;->V(ILandroid/content/Context;)Landroid/graphics/RectF;

    move-result-object v2

    new-instance v4, Landroid/graphics/RectF;

    iget v7, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    iget v9, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    iget v10, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    invoke-direct {v4, v7, v9, v10, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    goto :goto_2

    :cond_2
    const/4 v4, 0x0

    :goto_2
    new-instance v2, Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v7

    iget v7, v7, Landroid/graphics/Rect;->left:I

    int-to-float v7, v7

    if-eqz v4, :cond_3

    iget v10, v4, Landroid/graphics/RectF;->left:F

    goto :goto_3

    :cond_3
    const/4 v10, 0x0

    :goto_3
    add-float/2addr v7, v10

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v10

    iget v10, v10, Landroid/graphics/Rect;->top:I

    int-to-float v10, v10

    if-eqz v4, :cond_4

    iget v11, v4, Landroid/graphics/RectF;->top:F

    goto :goto_4

    :cond_4
    const/4 v11, 0x0

    :goto_4
    add-float/2addr v10, v11

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v11

    iget v11, v11, Landroid/graphics/Rect;->right:I

    int-to-float v11, v11

    if-eqz v4, :cond_5

    iget v12, v4, Landroid/graphics/RectF;->right:F

    goto :goto_5

    :cond_5
    const/4 v12, 0x0

    :goto_5
    sub-float/2addr v11, v12

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v12

    iget v12, v12, Landroid/graphics/Rect;->bottom:I

    int-to-float v12, v12

    if-eqz v4, :cond_6

    iget v13, v4, Landroid/graphics/RectF;->bottom:F

    goto :goto_6

    :cond_6
    const/4 v13, 0x0

    :goto_6
    sub-float/2addr v12, v13

    invoke-direct {v2, v7, v10, v11, v12}, Landroid/graphics/RectF;-><init>(FFFF)V

    const/4 v7, 0x2

    const/4 v10, 0x0

    if-eqz v8, :cond_f

    iget-object v11, v8, LXC;->c:LAG;

    iget-object v12, v8, LXC;->d:LAG;

    iget-object v13, v8, LXC;->b:LAG;

    iget-object v8, v8, LXC;->a:LAG;

    iget v14, v8, LAG;->a:F

    if-eqz v4, :cond_7

    iget v15, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    goto :goto_7

    :cond_7
    const/4 v15, 0x0

    :goto_7
    invoke-static {v14, v15}, LPw0;->a(FLjava/lang/Float;)F

    move-result v14

    iget v8, v8, LAG;->b:F

    if-eqz v4, :cond_8

    iget v15, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    goto :goto_8

    :cond_8
    const/4 v15, 0x0

    :goto_8
    invoke-static {v8, v15}, LPw0;->a(FLjava/lang/Float;)F

    move-result v8

    iget v15, v13, LAG;->a:F

    if-eqz v4, :cond_9

    iget v5, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    goto :goto_9

    :cond_9
    const/4 v5, 0x0

    :goto_9
    invoke-static {v15, v5}, LPw0;->a(FLjava/lang/Float;)F

    move-result v5

    iget v13, v13, LAG;->b:F

    if-eqz v4, :cond_a

    iget v15, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    goto :goto_a

    :cond_a
    const/4 v15, 0x0

    :goto_a
    invoke-static {v13, v15}, LPw0;->a(FLjava/lang/Float;)F

    move-result v13

    iget v15, v12, LAG;->a:F

    move/from16 v16, v6

    if-eqz v4, :cond_b

    iget v6, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    goto :goto_b

    :cond_b
    const/4 v6, 0x0

    :goto_b
    invoke-static {v15, v6}, LPw0;->a(FLjava/lang/Float;)F

    move-result v6

    iget v12, v12, LAG;->b:F

    if-eqz v4, :cond_c

    iget v15, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    goto :goto_c

    :cond_c
    const/4 v15, 0x0

    :goto_c
    invoke-static {v12, v15}, LPw0;->a(FLjava/lang/Float;)F

    move-result v12

    iget v15, v11, LAG;->a:F

    if-eqz v4, :cond_d

    iget v9, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    goto :goto_d

    :cond_d
    const/4 v9, 0x0

    :goto_d
    invoke-static {v15, v9}, LPw0;->a(FLjava/lang/Float;)F

    move-result v9

    iget v11, v11, LAG;->b:F

    if-eqz v4, :cond_e

    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    goto :goto_e

    :cond_e
    const/4 v4, 0x0

    :goto_e
    invoke-static {v11, v4}, LPw0;->a(FLjava/lang/Float;)F

    move-result v4

    const/16 v11, 0x8

    new-array v11, v11, [F

    aput v14, v11, v10

    aput v8, v11, v16

    aput v5, v11, v7

    const/4 v5, 0x3

    aput v13, v11, v5

    const/4 v5, 0x4

    aput v6, v11, v5

    const/4 v5, 0x5

    aput v12, v11, v5

    const/4 v5, 0x6

    aput v9, v11, v5

    const/4 v5, 0x7

    aput v4, v11, v5

    move-object v5, v11

    goto :goto_f

    :cond_f
    const/4 v5, 0x0

    :goto_f
    iget v4, v0, LPw0;->c:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    iget v6, v0, LPw0;->d:F

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    iget v8, v0, LPw0;->f:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    new-instance v9, Landroid/graphics/RectF;

    invoke-direct {v9, v2}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    int-to-float v7, v7

    mul-float/2addr v7, v8

    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    move-result v11

    cmpl-float v7, v7, v11

    if-lez v7, :cond_10

    invoke-virtual {v9}, Landroid/graphics/RectF;->setEmpty()V

    goto :goto_10

    :cond_10
    invoke-virtual {v9, v8, v8}, Landroid/graphics/RectF;->inset(FF)V

    :goto_10
    invoke-virtual {v9, v4, v6}, Landroid/graphics/RectF;->offset(FF)V

    iget v4, v0, LPw0;->e:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    const/high16 v6, 0x3f000000    # 0.5f

    cmpl-float v7, v4, v6

    if-lez v7, :cond_11

    sub-float/2addr v4, v6

    const v6, 0x3f13cd36

    div-float/2addr v4, v6

    goto :goto_11

    :cond_11
    const/4 v4, 0x0

    :goto_11
    new-instance v6, Landroid/graphics/RectF;

    invoke-direct {v6, v9}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    invoke-virtual {v6, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    neg-float v4, v4

    invoke-virtual {v6, v4, v4}, Landroid/graphics/RectF;->inset(FF)V

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4, v9}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    invoke-virtual {v6, v4}, Landroid/graphics/RectF;->union(Landroid/graphics/RectF;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    move-result v7

    move-object v4, v6

    iget-object v6, v0, LPw0;->i:Landroid/graphics/Paint;

    if-eqz v5, :cond_13

    new-instance v11, Landroid/graphics/Path;

    invoke-direct {v11}, Landroid/graphics/Path;-><init>()V

    sget-object v12, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v11, v2, v5, v12}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    invoke-virtual {v1, v11}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    new-instance v2, Ljava/util/ArrayList;

    array-length v11, v5

    invoke-direct {v2, v11}, Ljava/util/ArrayList;-><init>(I)V

    array-length v11, v5

    :goto_12
    if-ge v10, v11, :cond_12

    aget v12, v5, v10

    neg-float v13, v8

    invoke-static {v12, v13}, Lje0;->f(FF)F

    move-result v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_12

    :cond_12
    invoke-static {v2}, Ltz;->s1(Ljava/util/List;)[F

    move-result-object v5

    move-object v2, v4

    move-object v4, v9

    invoke-static/range {v1 .. v6}, Lb8;->l(Landroid/graphics/Canvas;Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V

    goto :goto_13

    :cond_13
    move-object v5, v4

    move-object v4, v9

    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/RectF;)Z

    move-object v2, v5

    move-object v5, v3

    invoke-static/range {v1 .. v6}, Lb8;->l(Landroid/graphics/Canvas;Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V

    :goto_13
    invoke-virtual {v1, v7}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-void
.end method

.method public final getOpacity()I
    .locals 3

    iget-object v0, p0, LPw0;->i:Landroid/graphics/Paint;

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

    iget v1, p0, LPw0;->b:I

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, v0

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result p1

    iget-object v0, p0, LPw0;->i:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    iget-object v0, p0, LPw0;->i:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
