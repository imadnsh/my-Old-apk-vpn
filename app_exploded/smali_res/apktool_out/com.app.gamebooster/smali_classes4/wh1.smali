.class public final Lwh1;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LEp;

.field public final c:F

.field public d:F

.field public e:Lyh1;

.field public f:I

.field public g:F

.field public final h:Landroid/graphics/Paint;

.field public i:LXC;

.field public final j:Landroid/graphics/RectF;

.field public final k:Landroid/graphics/Path;


# direct methods
.method public constructor <init>(Landroid/content/Context;LEp;)V
    .locals 3

    sget-object v0, Lyh1;->b:Lyh1;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, Lwh1;->a:Landroid/content/Context;

    iput-object p2, p0, Lwh1;->b:LEp;

    const p1, 0x3f4ccccd    # 0.8f

    iput p1, p0, Lwh1;->c:F

    const/4 p1, 0x0

    iput p1, p0, Lwh1;->d:F

    iput-object v0, p0, Lwh1;->e:Lyh1;

    const/high16 p2, -0x1000000

    iput p2, p0, Lwh1;->f:I

    iput p1, p0, Lwh1;->g:F

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-static {v0, p1}, Lwh1;->b(Lyh1;F)Landroid/graphics/DashPathEffect;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    iput-object v1, p0, Lwh1;->h:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lwh1;->j:Landroid/graphics/RectF;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lwh1;->k:Landroid/graphics/Path;

    return-void
.end method

.method public static a(FFF)F
    .locals 2

    const/4 v0, 0x0

    cmpg-float v1, p0, v0

    if-nez v1, :cond_0

    return v0

    :cond_0
    const/high16 v0, 0x3f000000    # 0.5f

    mul-float/2addr p1, v0

    add-float/2addr p1, p0

    add-float/2addr p1, p2

    return p1
.end method

.method public static b(Lyh1;F)Landroid/graphics/DashPathEffect;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq p0, v4, :cond_1

    if-ne p0, v3, :cond_0

    new-instance p0, Landroid/graphics/DashPathEffect;

    new-array v1, v1, [F

    aput p1, v1, v0

    aput p1, v1, v4

    aput p1, v1, v3

    aput p1, v1, v2

    invoke-direct {p0, v1, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    new-instance p0, Landroid/graphics/DashPathEffect;

    int-to-float v6, v2

    mul-float/2addr p1, v6

    new-array v1, v1, [F

    aput p1, v1, v0

    aput p1, v1, v4

    aput p1, v1, v3

    aput p1, v1, v2

    invoke-direct {p0, v1, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 14

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lwh1;->g:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lwh1;->k:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    iget-object v2, p0, Lwh1;->b:LEp;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v3

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    move-result v4

    int-to-float v4, v4

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    move-result v5

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    iget-object v6, p0, Lwh1;->a:Landroid/content/Context;

    invoke-virtual {v2, v3, v6, v4, v5}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v2

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    iput-object v2, p0, Lwh1;->i:LXC;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v2

    iget-object v3, p0, Lwh1;->j:Landroid/graphics/RectF;

    invoke-virtual {v3, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget v2, v3, Landroid/graphics/RectF;->top:F

    iget v4, p0, Lwh1;->g:F

    const/high16 v5, 0x3f000000    # 0.5f

    mul-float/2addr v4, v5

    iget v5, p0, Lwh1;->d:F

    add-float/2addr v4, v5

    iget v5, p0, Lwh1;->c:F

    sub-float/2addr v4, v5

    sub-float/2addr v2, v4

    iput v2, v3, Landroid/graphics/RectF;->top:F

    iget v2, v3, Landroid/graphics/RectF;->bottom:F

    add-float/2addr v2, v4

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    iget v2, v3, Landroid/graphics/RectF;->left:F

    sub-float/2addr v2, v4

    iput v2, v3, Landroid/graphics/RectF;->left:F

    iget v2, v3, Landroid/graphics/RectF;->right:F

    add-float/2addr v4, v2

    iput v4, v3, Landroid/graphics/RectF;->right:F

    iget-object v2, p0, Lwh1;->i:LXC;

    iget-object v4, p0, Lwh1;->h:Landroid/graphics/Paint;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, LXC;->a()Z

    move-result v2

    const/4 v5, 0x1

    if-ne v2, v5, :cond_6

    iget-object v2, p0, Lwh1;->i:LXC;

    if-eqz v2, :cond_2

    iget-object v2, v2, LXC;->a:LAG;

    invoke-virtual {v2}, LAG;->a()LAG;

    move-result-object v2

    goto :goto_1

    :cond_2
    new-instance v2, LAG;

    invoke-direct {v2, v1, v1}, LAG;-><init>(FF)V

    :goto_1
    iget-object v6, p0, Lwh1;->i:LXC;

    if-eqz v6, :cond_3

    iget-object v6, v6, LXC;->b:LAG;

    invoke-virtual {v6}, LAG;->a()LAG;

    move-result-object v6

    goto :goto_2

    :cond_3
    new-instance v6, LAG;

    invoke-direct {v6, v1, v1}, LAG;-><init>(FF)V

    :goto_2
    iget-object v7, p0, Lwh1;->i:LXC;

    if-eqz v7, :cond_4

    iget-object v7, v7, LXC;->c:LAG;

    invoke-virtual {v7}, LAG;->a()LAG;

    move-result-object v7

    goto :goto_3

    :cond_4
    new-instance v7, LAG;

    invoke-direct {v7, v1, v1}, LAG;-><init>(FF)V

    :goto_3
    iget-object v8, p0, Lwh1;->i:LXC;

    if-eqz v8, :cond_5

    iget-object v1, v8, LXC;->d:LAG;

    invoke-virtual {v1}, LAG;->a()LAG;

    move-result-object v1

    goto :goto_4

    :cond_5
    new-instance v8, LAG;

    invoke-direct {v8, v1, v1}, LAG;-><init>(FF)V

    move-object v1, v8

    :goto_4
    iget v8, v2, LAG;->a:F

    iget v9, p0, Lwh1;->g:F

    iget v10, p0, Lwh1;->d:F

    invoke-static {v8, v9, v10}, Lwh1;->a(FFF)F

    move-result v8

    iget v2, v2, LAG;->b:F

    iget v9, p0, Lwh1;->g:F

    iget v10, p0, Lwh1;->d:F

    invoke-static {v2, v9, v10}, Lwh1;->a(FFF)F

    move-result v2

    iget v9, v6, LAG;->a:F

    iget v10, p0, Lwh1;->g:F

    iget v11, p0, Lwh1;->d:F

    invoke-static {v9, v10, v11}, Lwh1;->a(FFF)F

    move-result v9

    iget v6, v6, LAG;->b:F

    iget v10, p0, Lwh1;->g:F

    iget v11, p0, Lwh1;->d:F

    invoke-static {v6, v10, v11}, Lwh1;->a(FFF)F

    move-result v6

    iget v10, v1, LAG;->a:F

    iget v11, p0, Lwh1;->g:F

    iget v12, p0, Lwh1;->d:F

    invoke-static {v10, v11, v12}, Lwh1;->a(FFF)F

    move-result v10

    iget v1, v1, LAG;->b:F

    iget v11, p0, Lwh1;->g:F

    iget v12, p0, Lwh1;->d:F

    invoke-static {v1, v11, v12}, Lwh1;->a(FFF)F

    move-result v1

    iget v11, v7, LAG;->a:F

    iget v12, p0, Lwh1;->g:F

    iget v13, p0, Lwh1;->d:F

    invoke-static {v11, v12, v13}, Lwh1;->a(FFF)F

    move-result v11

    iget v7, v7, LAG;->b:F

    iget v12, p0, Lwh1;->g:F

    iget v13, p0, Lwh1;->d:F

    invoke-static {v7, v12, v13}, Lwh1;->a(FFF)F

    move-result v7

    const/16 v12, 0x8

    new-array v12, v12, [F

    const/4 v13, 0x0

    aput v8, v12, v13

    aput v2, v12, v5

    const/4 v2, 0x2

    aput v9, v12, v2

    const/4 v2, 0x3

    aput v6, v12, v2

    const/4 v2, 0x4

    aput v10, v12, v2

    const/4 v2, 0x5

    aput v1, v12, v2

    const/4 v1, 0x6

    aput v11, v12, v1

    const/4 v1, 0x7

    aput v7, v12, v1

    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v3, v12, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    invoke-virtual {p1, v0, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void

    :cond_6
    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    invoke-virtual {p1, v0, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public final getOpacity()I
    .locals 3

    iget-object v0, p0, Lwh1;->h:Landroid/graphics/Paint;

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

    iget v1, p0, Lwh1;->f:I

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, v0

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result p1

    iget-object v0, p0, Lwh1;->h:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    iget-object v0, p0, Lwh1;->h:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
