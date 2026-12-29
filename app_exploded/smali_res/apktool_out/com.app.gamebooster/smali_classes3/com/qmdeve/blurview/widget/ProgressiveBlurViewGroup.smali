.class public Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;
.super Lcom/qmdeve/blurview/widget/BlurViewGroup;
.source "SourceFile"


# static fields
.field public static final DIRECTION_BOTTOM_TO_TOP:I = 0x0

.field public static final DIRECTION_LEFT_TO_RIGHT:I = 0x3

.field public static final DIRECTION_RIGHT_TO_LEFT:I = 0x2

.field public static final DIRECTION_TOP_TO_BOTTOM:I = 0x1


# instance fields
.field private final mBlendPaint:Landroid/graphics/Paint;

.field private mBlurRadius:F

.field private mCachedIntensityDirection:I

.field private mCachedIntensityGradient:Landroid/graphics/LinearGradient;

.field private mCachedIntensityHeight:I

.field private mCachedIntensityWidth:I

.field private mCachedOverlayColor:I

.field private mCachedOverlayDirection:I

.field private mCachedOverlayGradient:Landroid/graphics/LinearGradient;

.field private mCachedOverlayHeight:I

.field private mCachedOverlayWidth:I

.field private final mClipPath:Landroid/graphics/Path;

.field private final mClipRect:Landroid/graphics/RectF;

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
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectSrc:Landroid/graphics/Rect;

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectDst:Landroid/graphics/Rect;

    .line 5
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    .line 6
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipPath:Landroid/graphics/Path;

    .line 7
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlendPaint:Landroid/graphics/Paint;

    .line 8
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayPaint:Landroid/graphics/Paint;

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityWidth:I

    .line 10
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityHeight:I

    .line 11
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityDirection:I

    .line 12
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayWidth:I

    .line 13
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayHeight:I

    .line 14
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayDirection:I

    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayColor:I

    .line 16
    iput v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    const v0, -0x55000001

    .line 17
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    const/high16 v0, 0x41c80000    # 25.0f

    .line 18
    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    .line 19
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private clipCanvasWithRoundedCorners(Landroid/graphics/Canvas;II)V
    .locals 6

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    int-to-float p2, p2

    int-to-float p3, p3

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipPath:Landroid/graphics/Path;

    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getTopLeftCornerRadius()F

    move-result v1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getTopRightCornerRadius()F

    move-result v2

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getBottomLeftCornerRadius()F

    move-result v3

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getBottomRightCornerRadius()F

    move-result v4

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipPath:Landroid/graphics/Path;

    invoke-static/range {v0 .. v5}, Lcom/qmdeve/blurview/util/Utils;->roundedRectPath(Landroid/graphics/RectF;FFFFLandroid/graphics/Path;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mClipPath:Landroid/graphics/Path;

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    return-void
.end method

.method private createIntensityGradient(II)Landroid/graphics/LinearGradient;
    .locals 10

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    if-eqz v0, :cond_0

    iget v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityWidth:I

    if-ne v1, p1, :cond_0

    iget v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityHeight:I

    if-ne v1, p2, :cond_0

    iget v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityDirection:I

    iget v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    if-ne v1, v2, :cond_0

    return-object v0

    :cond_0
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

    iget v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    if-eqz v1, :cond_3

    if-eq v1, v0, :cond_2

    const/4 v0, 0x3

    if-eq v1, v0, :cond_1

    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v6, p2

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_1
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v5, p1

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_2
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v3, p1

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_3
    new-instance v2, Landroid/graphics/LinearGradient;

    int-to-float v4, p2

    const/4 v6, 0x0

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v9}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    :goto_0
    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityWidth:I

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityHeight:I

    iget p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityDirection:I

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    return-object p1

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private createOverlayGradient(II)Landroid/graphics/LinearGradient;
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    iget-object v3, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    if-eqz v3, :cond_0

    iget v4, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayWidth:I

    if-ne v4, v1, :cond_0

    iget v4, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayHeight:I

    if-ne v4, v2, :cond_0

    iget v4, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayDirection:I

    iget v5, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    if-ne v4, v5, :cond_0

    iget v4, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayColor:I

    iget v5, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    if-ne v4, v5, :cond_0

    return-object v3

    :cond_0
    iget v3, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    const v4, 0xffffff

    and-int/2addr v4, v3

    iget v5, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    const/4 v6, 0x2

    if-eqz v5, :cond_3

    if-eq v5, v6, :cond_2

    const/4 v7, 0x3

    if-eq v5, v7, :cond_1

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

    iput-object v8, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_1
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

    iput-object v9, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_2
    new-instance v10, Landroid/graphics/LinearGradient;

    int-to-float v11, v1

    filled-new-array {v4, v3}, [I

    move-result-object v15

    new-array v3, v6, [F

    fill-array-data v3, :array_2

    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object/from16 v16, v3

    invoke-direct/range {v10 .. v17}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v10, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    goto :goto_0

    :cond_3
    new-instance v11, Landroid/graphics/LinearGradient;

    int-to-float v13, v2

    filled-new-array {v4, v3}, [I

    move-result-object v16

    new-array v3, v6, [F

    fill-array-data v3, :array_3

    sget-object v18, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v17, v3

    invoke-direct/range {v11 .. v18}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iput-object v11, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    :goto_0
    iput v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayWidth:I

    iput v2, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayHeight:I

    iget v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    iput v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayDirection:I

    iget v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    iput v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayColor:I

    iget-object v1, v0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    return-object v1

    nop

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

.method private drawPreviewProgressiveBackground(Landroid/graphics/Canvas;II)V
    .locals 8

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayPaint:Landroid/graphics/Paint;

    invoke-direct {p0, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->createOverlayGradient(II)Landroid/graphics/LinearGradient;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    int-to-float v5, p2

    int-to-float v6, p3

    iget-object v7, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayPaint:Landroid/graphics/Paint;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    return-void
.end method

.method private drawProgressiveBlur(Landroid/graphics/Canvas;II)V
    .locals 8

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getBlurredBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v1, "ProgressiveBlurViewGroup.compositeGradient"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    int-to-float v5, p2

    int-to-float v6, p3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    :try_start_0
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    move-result p1

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectSrc:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    const/4 v7, 0x0

    invoke-virtual {v1, v7, v7, v3, v4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectDst:Landroid/graphics/Rect;

    invoke-virtual {v1, v7, v7, p2, p3}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectSrc:Landroid/graphics/Rect;

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mRectDst:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v2, v0, v1, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlendPaint:Landroid/graphics/Paint;

    invoke-direct {p0, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->createIntensityGradient(II)Landroid/graphics/LinearGradient;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v7, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlendPaint:Landroid/graphics/Paint;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayPaint:Landroid/graphics/Paint;

    invoke-direct {p0, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->createOverlayGradient(II)Landroid/graphics/LinearGradient;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v7, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayPaint:Landroid/graphics/Paint;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {v2, p1}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method private hasAnyCornerRadius()Z
    .locals 2

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getTopLeftCornerRadius()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getTopRightCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getBottomLeftCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->getBottomRightCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->setCornerRadius(F)V

    const/4 v0, 0x1

    iput v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    const v1, -0x55000001

    iput v1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const/high16 v3, 0x41c80000    # 25.0f

    invoke-static {v2, v3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v2

    iput v2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    if-eqz p2, :cond_0

    sget-object v2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView:[I

    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveDirection:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveOverlayColor:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView_progressiveBlurRadius:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, v3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_0
    iget p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRadius(F)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlendPaint:Landroid/graphics/Paint;

    new-instance p2, Landroid/graphics/PorterDuffXfermode;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p2, v0}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    return-void
.end method

.method private invalidateGradientCache()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedIntensityGradient:Landroid/graphics/LinearGradient;

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    return-void
.end method


# virtual methods
.method public drawBlurLayer(Landroid/graphics/Canvas;IIZZ)V
    .locals 1

    if-eqz p2, :cond_4

    if-nez p3, :cond_0

    goto :goto_1

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->hasAnyCornerRadius()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-direct {p0, p1, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->clipCanvasWithRoundedCorners(Landroid/graphics/Canvas;II)V

    :cond_1
    if-eqz p4, :cond_2

    invoke-direct {p0, p1, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->drawPreviewProgressiveBackground(Landroid/graphics/Canvas;II)V

    goto :goto_0

    :cond_2
    if-eqz p5, :cond_3

    invoke-direct {p0, p1, p2, p3}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->drawProgressiveBlur(Landroid/graphics/Canvas;II)V

    :cond_3
    :goto_0
    if-eqz v0, :cond_4

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_4
    :goto_1
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->invalidateGradientCache()V

    return-void
.end method

.method public setBlurRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mBlurRadius:F

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRadius(F)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setCornerRadius(F)V
    .locals 0

    const/4 p1, 0x0

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setCornerRadius(F)V

    return-void
.end method

.method public setGradientDirection(I)V
    .locals 1

    if-ltz p1, :cond_1

    const/4 v0, 0x3

    if-le p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    if-eq v0, p1, :cond_1

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mGradientDirection:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->invalidateGradientCache()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_1
    :goto_0
    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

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

    iget v0, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mOverlayColor:I

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/ProgressiveBlurViewGroup;->mCachedOverlayGradient:Landroid/graphics/LinearGradient;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
