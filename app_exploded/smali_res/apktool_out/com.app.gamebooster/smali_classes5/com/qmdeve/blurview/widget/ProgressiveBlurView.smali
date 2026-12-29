.class public Lcom/qmdeve/blurview/widget/ProgressiveBlurView;
.super Lcom/qmdeve/blurview/widget/BlurView;
.source "SourceFile"


# static fields
.field public static final DIRECTION_BOTTOM_TO_TOP:I = 0x0

.field public static final DIRECTION_LEFT_TO_RIGHT:I = 0x3

.field public static final DIRECTION_RIGHT_TO_LEFT:I = 0x2

.field public static final DIRECTION_TOP_TO_BOTTOM:I = 0x1


# instance fields
.field private final mBlendPaint:Landroid/graphics/Paint;

.field private mBlurRadius:F

.field private mGradientDirection:I

.field private mOverlayColor:I

.field private final mOverlayPaint:Landroid/graphics/Paint;

.field private final mRectDst:Landroid/graphics/Rect;

.field private final mRectSrc:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectSrc:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectDst:Landroid/graphics/Rect;

    const/4 v0, 0x1

    .line 4
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    .line 5
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlendPaint:Landroid/graphics/Paint;

    .line 6
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayPaint:Landroid/graphics/Paint;

    const/high16 v0, 0x41c80000    # 25.0f

    .line 7
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlurRadius:F

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private createIntensityGradient(II)Landroid/graphics/LinearGradient;
    .locals 10

    const/4 v0, 0x0

    invoke-static {v0, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    move-result v1

    const/16 v2, 0xff

    invoke-static {v2, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    filled-new-array {v1, v0}, [I

    move-result-object v7

    const/4 v0, 0x2

    new-array v8, v0, [F

    fill-array-data v8, :array_0

    iget v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    if-eqz v1, :cond_2

    if-eq v1, v0, :cond_1

    const/4 v0, 0x3

    if-eq v1, v0, :cond_0

    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v6, p2

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v2

    :cond_0
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v5, p1

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v2

    :cond_1
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v3, p1

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v2

    :cond_2
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v4, p2

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v2

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private createOverlayGradient(II)Landroid/graphics/LinearGradient;
    .locals 18

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    iget v3, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    const v4, 0xffffff

    and-int/2addr v4, v3

    iget v5, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    const/4 v6, 0x2

    if-eqz v5, :cond_2

    if-eq v5, v6, :cond_1

    const/4 v7, 0x3

    if-eq v5, v7, :cond_0

    new-instance v8, Landroid/graphics/LinearGradient;

    int-to-float v12, v2

    filled-new-array {v4, v3}, [I

    move-result-object v13

    new-array v14, v6, [F

    fill-array-data v14, :array_0

    sget-object v15, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v8 .. v15}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v8

    :cond_0
    new-instance v9, Landroid/graphics/LinearGradient;

    int-to-float v12, v1

    filled-new-array {v4, v3}, [I

    move-result-object v14

    new-array v15, v6, [F

    fill-array-data v15, :array_1

    sget-object v16, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v16}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v9

    :cond_1
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v1, v1

    filled-new-array {v4, v3}, [I

    move-result-object v3

    new-array v7, v6, [F

    fill-array-data v7, :array_2

    sget-object v8, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v6, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v17, v2

    move v2, v1

    move-object/from16 v1, v17

    invoke-direct/range {v1 .. v8}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v1

    :cond_2
    new-instance v1, Landroid/graphics/LinearGradient;

    int-to-float v2, v2

    filled-new-array {v4, v3}, [I

    move-result-object v7

    new-array v8, v6, [F

    fill-array-data v8, :array_3

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move v4, v2

    move-object v2, v1

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    return-object v2

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private drawPreviewProgressiveBackground(Landroid/graphics/Canvas;)V
    .locals 8

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    new-instance v7, Landroid/graphics/Paint;

    invoke-direct {v7}, Landroid/graphics/Paint;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->createOverlayGradient(II)Landroid/graphics/LinearGradient;

    move-result-object v2

    invoke-virtual {v7, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    int-to-float v5, v0

    int-to-float v6, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    return-void
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->setCornerRadius(F)V

    if-eqz p2, :cond_0

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveDirection:I

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveOverlayColor:I

    const v0, -0x55000001

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveBlurRadius:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41c80000    # 25.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlurRadius:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_0
    iget p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlurRadius:F

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlendPaint:Landroid/graphics/Paint;

    new-instance p2, Landroid/graphics/PorterDuffXfermode;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p2, v0}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    return-void
.end method


# virtual methods
.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 10

    sget-boolean v0, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    if-nez v0, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->drawPreviewProgressiveBackground(Landroid/graphics/Canvas;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getBlurredBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-eqz v1, :cond_4

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    const-string v3, "ProgressiveBlurView.compositeGradient"

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    int-to-float v7, v1

    int-to-float v8, v2

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v4, p1

    :try_start_0
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    move-result p1

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectSrc:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    const/4 v9, 0x0

    invoke-virtual {v3, v9, v9, v5, v6}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectDst:Landroid/graphics/Rect;

    invoke-virtual {v3, v9, v9, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectSrc:Landroid/graphics/Rect;

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mRectDst:Landroid/graphics/Rect;

    const/4 v6, 0x0

    invoke-virtual {v4, v0, v3, v5, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    invoke-direct {p0, v1, v2}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->createIntensityGradient(II)Landroid/graphics/LinearGradient;

    move-result-object v0

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlendPaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v9, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlendPaint:Landroid/graphics/Paint;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    invoke-direct {p0, v1, v2}, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->createOverlayGradient(II)Landroid/graphics/LinearGradient;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayPaint:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v9, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayPaint:Landroid/graphics/Paint;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {v4, p1}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_4
    :goto_0
    return-void
.end method

.method public setBlurRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlurRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mBlurRadius:F

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setCornerRadius(F)V
    .locals 0

    const/4 p1, 0x0

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    return-void
.end method

.method public setGradientDirection(I)V
    .locals 1

    const/4 v0, 0x1

    if-lt p1, v0, :cond_0

    const/4 v0, 0x2

    if-gt p1, v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mGradientDirection:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setOverlayColorRes(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurView;->mOverlayColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
