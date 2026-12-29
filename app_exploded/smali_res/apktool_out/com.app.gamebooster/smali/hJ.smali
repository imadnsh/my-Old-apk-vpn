.class public final LhJ;
.super LLg0;
.source "SourceFile"


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LhJ;->d:I

    invoke-direct {p0}, LLg0;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Landroid/content/Context;LAF;)V
    .locals 12

    iget v0, p0, LhJ;->d:I

    const/4 v1, 0x4

    const-string v2, "createBitmap(...)"

    const/4 v3, -0x1

    const-string v4, "text"

    const-string v5, "call to \'resume\' before \'invoke\' with coroutine"

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/high16 v8, -0x80000000

    const/4 v9, 0x0

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, LiJ;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LiJ;

    iget v10, v0, LiJ;->h:I

    and-int v11, v10, v8

    if-eqz v11, :cond_0

    sub-int/2addr v10, v8

    iput v10, v0, LiJ;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LiJ;

    invoke-direct {v0, p0, p2}, LiJ;-><init>(LhJ;LAF;)V

    :goto_0
    iget-object p2, v0, LiJ;->f:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v8, v0, LiJ;->h:I

    if-eqz v8, :cond_2

    if-eq v8, v7, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, LKs2;->a(Landroid/content/Context;)LJs2;

    move-result-object p2

    if-eqz p2, :cond_7

    invoke-virtual {p2}, LJs2;->a()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x41f00000    # 30.0f

    mul-float/2addr v4, p1

    sget-object p1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-static {p1, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    const v6, 0x3e75c28f    # 0.24f

    mul-float/2addr v6, v4

    new-instance v8, Landroid/graphics/Paint;

    invoke-direct {v8, v7}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {v8, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v8, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    new-instance v10, Landroid/graphics/Paint;

    invoke-direct {v10, v7}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {v10, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v10, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    const/high16 p1, -0x1000000

    invoke-virtual {v10, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v10, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    new-instance p1, Landroid/graphics/BlurMaskFilter;

    sget-object v3, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {p1, v6, v3}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {v10, p1}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v8, v5, v9, v3, p1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    const/high16 v3, 0x40000000    # 2.0f

    mul-float/2addr v3, v6

    const/high16 v4, 0x40c00000    # 6.0f

    add-float/2addr v3, v4

    float-to-int v3, v3

    float-to-int v4, v6

    const/4 v6, 0x2

    if-ge v4, v6, :cond_3

    move v4, v6

    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result v6

    mul-int/lit8 v11, v3, 0x2

    add-int/2addr v11, v6

    if-ge v11, v7, :cond_4

    move v11, v7

    :cond_4
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result v6

    add-int/2addr v6, v3

    add-int/2addr v6, v4

    if-ge v6, v7, :cond_5

    move v6, v7

    :cond_5
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v11, v6, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    invoke-static {v6, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/graphics/Canvas;

    invoke-direct {v2, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    int-to-float v3, v3

    iget v4, p1, Landroid/graphics/Rect;->left:I

    int-to-float v4, v4

    sub-float v4, v3, v4

    iget p1, p1, Landroid/graphics/Rect;->top:I

    int-to-float p1, p1

    sub-float/2addr v3, p1

    :goto_1
    if-ge v9, v1, :cond_6

    invoke-virtual {v2, v5, v4, v3, v10}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_6
    invoke-virtual {v2, v5, v4, v3, v8}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :cond_7
    new-instance p1, LfJ;

    const/4 v1, 0x3

    invoke-direct {p1, p2, v6, v1}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    new-instance p2, LwB;

    const v1, 0x75907c95

    invoke-direct {p2, p1, v7, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput v7, v0, LiJ;->h:I

    invoke-static {p2, v0}, LK8;->e0(LwB;LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-void

    :pswitch_0
    instance-of v0, p2, LgJ;

    if-eqz v0, :cond_8

    move-object v0, p2

    check-cast v0, LgJ;

    iget v10, v0, LgJ;->h:I

    and-int v11, v10, v8

    if-eqz v11, :cond_8

    sub-int/2addr v10, v8

    iput v10, v0, LgJ;->h:I

    goto :goto_2

    :cond_8
    new-instance v0, LgJ;

    invoke-direct {v0, p0, p2}, LgJ;-><init>(LhJ;LAF;)V

    :goto_2
    iget-object p2, v0, LgJ;->f:Ljava/lang/Object;

    sget-object v8, LTG;->a:LTG;

    iget v8, v0, LgJ;->h:I

    if-eqz v8, :cond_a

    if-eq v8, v7, :cond_9

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_a
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, LKs2;->a(Landroid/content/Context;)LJs2;

    move-result-object p2

    if-eqz p2, :cond_e

    invoke-virtual {p2}, LJs2;->a()I

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x41c00000    # 24.0f

    mul-float/2addr v4, p1

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1c

    if-lt p1, v6, :cond_b

    sget-object p1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-static {}, Li72;->g()Landroid/graphics/Typeface;

    move-result-object p1

    goto :goto_3

    :cond_b
    sget-object p1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-static {p1, v7}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    :goto_3
    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6, v7}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    invoke-virtual {v6, v3}, Landroid/graphics/Paint;->setColor(I)V

    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v6, v5, v9, v3, p1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result v3

    add-int/lit8 v3, v3, 0x8

    if-ge v3, v7, :cond_c

    move v3, v7

    :cond_c
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result v4

    add-int/lit8 v4, v4, 0x8

    if-ge v4, v7, :cond_d

    move v4, v7

    :cond_d
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v3, v4, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/graphics/Canvas;

    invoke-direct {v2, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    int-to-float v1, v1

    iget v4, p1, Landroid/graphics/Rect;->left:I

    int-to-float v4, v4

    sub-float v4, v1, v4

    iget p1, p1, Landroid/graphics/Rect;->top:I

    int-to-float p1, p1

    sub-float/2addr v1, p1

    invoke-virtual {v2, v5, v4, v1, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    move-object v6, v3

    :cond_e
    new-instance p1, LfJ;

    invoke-direct {p1, p2, v6, v9}, LfJ;-><init>(LJs2;Landroid/graphics/Bitmap;I)V

    new-instance p2, LwB;

    const v1, 0x4584ce77

    invoke-direct {p2, p1, v7, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput v7, v0, LgJ;->h:I

    invoke-static {p2, v0}, LK8;->e0(LwB;LAF;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
