.class public Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;
.super Lcom/qmdeve/blurview/widget/BlurView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;,
        Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;
    }
.end annotation


# static fields
.field private static final BASE_ANIM_DURATION:J = 0xc8L

.field private static final DRAG_THRESHOLD:F = 4.0f

.field private static final WIDTH_HEIGHT_RATIO:F = 2.0f


# instance fields
.field private final argbEvaluator:Landroid/animation/ArgbEvaluator;

.field private dimensionsCalculated:Z

.field private dragStartX:F

.field private dragStarted:Z

.field private isChecked:Z

.field private isDragging:Z

.field private lastTouchX:F

.field private listener:Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;

.field private mBaseColor:I

.field private mColorAnimator:Landroid/animation/ValueAnimator;

.field private mCurrentTrackColor:I

.field private mHighlightAlpha:F

.field private final mHighlightPaint:Landroid/graphics/Paint;

.field private mSolidOffColor:I

.field private mSolidOnColor:I

.field private mSpringAnimator:Landroid/animation/ValueAnimator;

.field private mThumbAnimator:Landroid/animation/ValueAnimator;

.field private final mThumbPaint:Landroid/graphics/Paint;

.field private final mThumbPath:Landroid/graphics/Path;

.field private mTrackOffColor:I

.field private mTrackOnColor:I

.field private final mTrackPaint:Landroid/graphics/Paint;

.field private final mTrackPath:Landroid/graphics/Path;

.field private mUseSolidColorMode:Z

.field private thumbCenterX:F

.field private thumbEndX:F

.field private thumbRadius:F

.field private thumbStartX:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    .line 4
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPaint:Landroid/graphics/Paint;

    .line 5
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPaint:Landroid/graphics/Paint;

    .line 6
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightPaint:Landroid/graphics/Paint;

    .line 7
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPath:Landroid/graphics/Path;

    .line 8
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPath:Landroid/graphics/Path;

    const/4 v1, 0x0

    .line 9
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    .line 10
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbRadius:F

    .line 11
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    const v2, -0xfe9e0e

    .line 12
    iput v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    .line 13
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightAlpha:F

    .line 14
    new-instance v1, Landroid/animation/ArgbEvaluator;

    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->argbEvaluator:Landroid/animation/ArgbEvaluator;

    .line 15
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    .line 16
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStarted:Z

    .line 17
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    .line 18
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    .line 19
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private calculateBlurColors()V
    .locals 3

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    const/16 v2, 0xff

    if-ge v1, v2, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    const/high16 v1, -0x1000000

    or-int/2addr v0, v1

    :cond_0
    const v1, 0xffffff

    and-int/2addr v1, v0

    const/high16 v2, -0x70000000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOnColor:I

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->makeColorDarkerAndTransparent(I)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOffColor:I

    return-void
.end method

.method private calculateColors()V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateSolidColors()V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateBlurColors()V

    return-void
.end method

.method private calculateDimensions(FF)V
    .locals 2

    const/high16 v0, 0x40000000    # 2.0f

    div-float v0, p2, v0

    const/high16 v1, 0x3f400000    # 0.75f

    mul-float/2addr v0, v1

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbRadius:F

    const v1, 0x3e19999a    # 0.15f

    mul-float/2addr p2, v1

    add-float v1, p2, v0

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    sub-float/2addr p1, p2

    sub-float/2addr p1, v0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    return-void
.end method

.method private calculateSolidColors()V
    .locals 3

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    const/16 v2, 0xff

    if-ge v1, v2, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    const/high16 v1, -0x1000000

    or-int/2addr v0, v1

    :cond_0
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->makeColorLighterGray(I)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    return-void
.end method

.method private cancelAnimations()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mColorAnimator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mColorAnimator:Landroid/animation/ValueAnimator;

    :cond_1
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSpringAnimator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSpringAnimator:Landroid/animation/ValueAnimator;

    :cond_2
    return-void
.end method

.method private createG3RoundedCirclePath(FFF)Landroid/graphics/Path;
    .locals 10

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    const/4 v1, 0x0

    cmpg-float v1, p3, v1

    if-gtz v1, :cond_0

    const/high16 p3, 0x3f800000    # 1.0f

    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, p1, p2, p3, v1}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    return-object v0

    :cond_0
    const v1, 0x3f0d6289

    mul-float v7, p3, v1

    sub-float v2, p2, p3

    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    add-float v1, p1, v7

    add-float v3, p1, p3

    sub-float v4, p2, v7

    move v5, v3

    move v6, p2

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    move v8, v2

    move v9, v4

    add-float v2, p2, v7

    add-float v4, p2, p3

    move v6, v4

    move v3, v1

    move v1, v5

    move v5, p1

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    sub-float v1, p1, v7

    sub-float v3, p1, p3

    move v5, v3

    move v4, v2

    move v2, v6

    move v6, p2

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    move v6, v8

    move v2, v3

    move v3, v1

    move v1, v2

    move v5, p1

    move v4, v8

    move v2, v9

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-object v0
.end method

.method private createG3RoundedRectPath(FFF)Landroid/graphics/Path;
    .locals 11

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    const/4 v7, 0x0

    cmpg-float v1, p3, v7

    if-gtz v1, :cond_0

    const/4 v2, 0x0

    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    const/4 v1, 0x0

    move v3, p1

    move v4, p2

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    return-object v0

    :cond_0
    move v3, p1

    move p1, p2

    sub-float p2, v3, v7

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p2, v1

    sub-float v2, p1, v7

    div-float/2addr v2, v1

    invoke-static {p2, v2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    const p3, 0x3f0d6289

    mul-float/2addr p3, p2

    add-float v5, p2, v7

    invoke-virtual {v0, v5, v7}, Landroid/graphics/Path;->moveTo(FF)V

    sub-float v8, v3, p2

    invoke-virtual {v0, v8, v7}, Landroid/graphics/Path;->lineTo(FF)V

    add-float v1, v8, p3

    sub-float v2, v5, p3

    move v4, v2

    const/4 v2, 0x0

    move v6, v5

    move v5, v3

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    move v10, v4

    move v9, v6

    sub-float p2, p1, p2

    invoke-virtual {v0, v3, p2}, Landroid/graphics/Path;->lineTo(FF)V

    add-float v2, p2, p3

    move v6, p1

    move v4, v3

    move v3, v1

    move v1, v4

    move v4, p1

    move v5, v8

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    invoke-virtual {v0, v9, v4}, Landroid/graphics/Path;->lineTo(FF)V

    const/4 v3, 0x0

    const/4 v5, 0x0

    move v1, v4

    move v4, v2

    move v2, v1

    move v6, p2

    move v1, v10

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    move v4, v1

    invoke-virtual {v0, v7, v9}, Landroid/graphics/Path;->lineTo(FF)V

    const/4 v4, 0x0

    const/4 v6, 0x0

    move v2, v1

    const/4 v1, 0x0

    move v3, v2

    move v5, v9

    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-object v0
.end method

.method private createSpringAnimator(FF)Landroid/animation/ValueAnimator;
    .locals 4

    const/4 v0, 0x2

    new-array v0, v0, [F

    const/4 v1, 0x0

    aput p1, v0, v1

    const/4 p1, 0x1

    aput p2, v0, p1

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance p2, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;

    const v0, 0x3ecccccd    # 0.4f

    const v2, 0x3f99999a    # 1.2f

    invoke-direct {p2, v0, v2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$SpringInterpolator;-><init>(FF)V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    const-wide/16 v2, 0xfa

    invoke-virtual {p1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance p2, Lep;

    invoke-direct {p2, p0, v1}, Lep;-><init>(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;I)V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object p1
.end method

.method public static synthetic f(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lambda$startSwitchAnimation$2(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic g(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lambda$startSwitchAnimation$1(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private getTargetTrackColor()I
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    return v0

    :cond_0
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    return v0

    :cond_1
    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eqz v0, :cond_2

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOnColor:I

    return v0

    :cond_2
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOffColor:I

    return v0
.end method

.method public static synthetic h(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lambda$startSwitchAnimation$0(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic i(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lambda$createSpringAnimator$3(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView_baseColor:I

    const v0, -0xfe9e0e

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView_useSolidColorMode:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView_solidOnColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    sget v1, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView_solidOffColor:I

    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    const/high16 v0, 0x41800000    # 16.0f

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    const/high16 v0, 0x42c80000    # 100.0f

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    const v0, 0x10ffffff

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setOverlayColor(I)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateColors()V

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eqz v0, :cond_1

    if-eqz p2, :cond_0

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    :cond_0
    if-eqz p1, :cond_1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    :cond_1
    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPaint:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    return-void
.end method

.method private synthetic lambda$createSpringAnimator$3(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private synthetic lambda$startSwitchAnimation$0(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private synthetic lambda$startSwitchAnimation$1(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private synthetic lambda$startSwitchAnimation$2(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightAlpha:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private makeColorDarkerAndTransparent(I)I
    .locals 4

    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    move-result v0

    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    move-result v1

    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    move-result p1

    int-to-float v0, v0

    const/high16 v2, 0x3f400000    # 0.75f

    mul-float/2addr v0, v2

    float-to-int v0, v0

    int-to-float v1, v1

    mul-float/2addr v1, v2

    float-to-int v1, v1

    int-to-float p1, p1

    mul-float/2addr p1, v2

    float-to-int p1, p1

    const/4 v2, 0x0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/16 v3, 0xff

    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    const/16 v2, 0x66

    invoke-static {v2, v0, v1, p1}, Landroid/graphics/Color;->argb(IIII)I

    move-result p1

    return p1
.end method

.method private makeColorLighterGray(I)I
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [F

    invoke-static {p1, v0}, Landroid/graphics/Color;->colorToHSV(I[F)V

    const/4 p1, 0x1

    aget v1, v0, p1

    const v2, 0x3e4ccccd    # 0.2f

    mul-float/2addr v1, v2

    aput v1, v0, p1

    const/4 p1, 0x2

    aget v1, v0, p1

    const v2, 0x3f8ccccd    # 1.1f

    mul-float/2addr v1, v2

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    move-result v1

    aput v1, v0, p1

    invoke-static {v0}, Landroid/graphics/Color;->HSVToColor([F)I

    move-result p1

    const v0, 0xffffff

    and-int/2addr p1, v0

    const/high16 v0, -0x34000000    # -3.3554432E7f

    or-int/2addr p1, v0

    return p1
.end method

.method private startSwitchAnimation()V
    .locals 10

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eqz v1, :cond_1

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    goto :goto_0

    :cond_1
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    :goto_0
    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result v3

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->cancelAnimations()V

    const/4 v4, 0x2

    new-array v5, v4, [F

    const/4 v6, 0x0

    aput v0, v5, v6

    const/4 v6, 0x1

    aput v1, v5, v6

    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v5

    iput-object v5, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    new-instance v7, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v7}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {v5, v7}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    const-wide/16 v7, 0xc8

    invoke-virtual {v5, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    new-instance v9, Lep;

    invoke-direct {v9, p0, v6}, Lep;-><init>(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;I)V

    invoke-virtual {v5, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->argbEvaluator:Landroid/animation/ArgbEvaluator;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5, v2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v2

    iput-object v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mColorAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v2, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mColorAnimator:Landroid/animation/ValueAnimator;

    new-instance v3, Lep;

    invoke-direct {v3, p0, v4}, Lep;-><init>(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;I)V

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    const/4 v2, 0x3

    new-array v3, v2, [F

    fill-array-data v3, :array_0

    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v3

    const-wide/16 v4, 0x118

    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v4, Lep;

    invoke-direct {v4, p0, v2}, Lep;-><init>(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;I)V

    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-direct {p0, v0, v1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->createSpringAnimator(FF)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSpringAnimator:Landroid/animation/ValueAnimator;

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mColorAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->start()V

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method private updateThumbPositionToCurrentState(Z)V
    .locals 2

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    goto :goto_0

    :cond_1
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    :goto_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result v1

    if-nez p1, :cond_2

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void

    :cond_2
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->startSwitchAnimation()V

    return-void
.end method


# virtual methods
.method public getSolidOffColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    return v0
.end method

.method public getSolidOnColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    return v0
.end method

.method public isChecked()Z
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    return v0
.end method

.method public isUseSolidColorMode()Z
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurView;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    const/4 v2, 0x0

    cmpl-float v3, v0, v2

    if-eqz v3, :cond_6

    cmpl-float v3, v1, v2

    if-nez v3, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    if-nez v3, :cond_1

    invoke-direct {p0, v0, v1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateDimensions(FF)V

    const/4 v3, 0x1

    iput-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    :cond_1
    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    cmpl-float v3, v3, v2

    if-nez v3, :cond_3

    iget-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eqz v3, :cond_2

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    goto :goto_0

    :cond_2
    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    :goto_0
    iput v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result v3

    iput v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    :cond_3
    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    cmpg-float v3, v3, v4

    if-gez v3, :cond_4

    iput v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    :cond_4
    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    cmpl-float v3, v3, v4

    if-lez v3, :cond_5

    iput v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    :cond_5
    const/high16 v3, 0x40000000    # 2.0f

    div-float v3, v1, v3

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPath:Landroid/graphics/Path;

    invoke-virtual {v4}, Landroid/graphics/Path;->reset()V

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPath:Landroid/graphics/Path;

    invoke-direct {p0, v0, v1, v3}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->createG3RoundedRectPath(FFF)Landroid/graphics/Path;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPath:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPath:Landroid/graphics/Path;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbRadius:F

    invoke-direct {p0, v1, v3, v4}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->createG3RoundedCirclePath(FFF)Landroid/graphics/Path;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPaint:Landroid/graphics/Paint;

    const v1, -0x40000001    # -1.9999999f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPath:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbRadius:F

    cmpl-float v1, v0, v2

    if-lez v1, :cond_6

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    const v2, 0x3f19999a    # 0.6f

    mul-float v3, v0, v2

    sub-float v5, v1, v3

    mul-float/2addr v0, v2

    add-float v7, v0, v1

    new-instance v4, Landroid/graphics/LinearGradient;

    const v0, 0x33ffffff

    const v1, 0xffffff

    filled-new-array {v1, v0, v1}, [I

    move-result-object v9

    const/4 v10, 0x0

    sget-object v11, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v6, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v11}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightPaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightAlpha:F

    const/high16 v2, 0x437f0000    # 255.0f

    mul-float/2addr v1, v2

    float-to-int v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mThumbPath:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mHighlightPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_6
    :goto_1
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    move p2, p1

    move-object p1, p0

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p2

    if-lez p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p2

    if-lez p2, :cond_0

    iget-boolean p2, p1, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    if-nez p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p2

    int-to-float p2, p2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p3

    int-to-float p3, p3

    invoke-direct {p0, p2, p3}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateDimensions(FF)V

    const/4 p2, 0x0

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->updateThumbPositionToCurrentState(Z)V

    const/4 p2, 0x1

    iput-boolean p2, p1, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 5

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    const/high16 v2, 0x40000000    # 2.0f

    const/high16 v3, 0x40000000    # 2.0f

    if-ne v0, v3, :cond_1

    if-ne v1, v3, :cond_1

    int-to-float v0, p2

    mul-float/2addr v0, v2

    int-to-float v1, p1

    div-float v2, v1, v2

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_0

    float-to-int p1, v0

    goto :goto_2

    :cond_0
    float-to-int p2, v2

    goto :goto_2

    :cond_1
    if-ne v0, v3, :cond_2

    int-to-float p2, p1

    div-float/2addr p2, v2

    float-to-int p2, p2

    goto :goto_2

    :cond_2
    if-ne v1, v3, :cond_3

    :goto_0
    int-to-float p1, p2

    mul-float/2addr p1, v2

    float-to-int p1, p1

    goto :goto_2

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x42700000    # 60.0f

    mul-float/2addr v3, v4

    float-to-int v3, v3

    const/high16 v4, -0x80000000

    if-ne v0, v4, :cond_4

    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_1

    :cond_4
    move p1, v3

    :goto_1
    int-to-float v0, p1

    div-float/2addr v0, v2

    float-to-int v0, v0

    if-ne v1, v4, :cond_5

    if-le v0, p2, :cond_5

    goto :goto_0

    :cond_5
    move p2, v0

    :goto_2
    const/4 v0, 0x1

    if-gtz p1, :cond_6

    move p1, v0

    :cond_6
    if-gtz p2, :cond_7

    move p2, v0

    :cond_7
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    if-lez p1, :cond_0

    if-lez p2, :cond_0

    int-to-float p1, p1

    int-to-float p2, p2

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateDimensions(FF)V

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->updateThumbPositionToCurrentState(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dimensionsCalculated:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_9

    if-eq v1, v3, :cond_5

    const/4 v4, 0x2

    if-eq v1, v4, :cond_1

    const/4 v0, 0x3

    if-eq v1, v0, :cond_5

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_1
    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lastTouchX:F

    sub-float p1, v0, p1

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStarted:Z

    if-nez v1, :cond_2

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStartX:F

    sub-float v1, v0, v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v2, 0x40800000    # 4.0f

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    iput-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStarted:Z

    iput-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->cancelAnimations()V

    :cond_2
    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    if-eqz v1, :cond_4

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    add-float/2addr v1, p1

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    move-result v1

    invoke-static {p1, v1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    sub-float/2addr p1, v1

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    sub-float/2addr v2, v1

    div-float/2addr p1, v2

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eqz v1, :cond_3

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->argbEvaluator:Landroid/animation/ArgbEvaluator;

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v1, p1, v2, v4}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    goto :goto_0

    :cond_3
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->argbEvaluator:Landroid/animation/ArgbEvaluator;

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOffColor:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mTrackOnColor:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v1, p1, v2, v4}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_4
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lastTouchX:F

    return v3

    :cond_5
    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    if-eqz p1, :cond_8

    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbStartX:F

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbEndX:F

    add-float/2addr p1, v0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p1, v0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->thumbCenterX:F

    cmpl-float p1, v0, p1

    if-lez p1, :cond_6

    move p1, v3

    goto :goto_1

    :cond_6
    move p1, v2

    :goto_1
    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-eq v0, p1, :cond_7

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->listener:Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;

    if-eqz v0, :cond_7

    invoke-interface {v0, p1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;->onCheckedChanged(Z)V

    :cond_7
    invoke-direct {p0, v3}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->updateThumbPositionToCurrentState(Z)V

    goto :goto_2

    :cond_8
    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->toggle()V

    :goto_2
    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStarted:Z

    return v3

    :cond_9
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->lastTouchX:F

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStartX:F

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->dragStarted:Z

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isDragging:Z

    return v3
.end method

.method public setBaseColor(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mBaseColor:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateColors()V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setChecked(ZZ)V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->updateThumbPositionToCurrentState(Z)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->listener:Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;

    if-eqz p1, :cond_1

    iget-boolean p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    invoke-interface {p1, p2}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;->onCheckedChanged(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public setOnCheckedChangeListener(Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->listener:Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;

    return-void
.end method

.method public setSolidColors(II)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOnColor:I

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mSolidOffColor:I

    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eqz p1, :cond_0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setUseSolidColorMode(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mUseSolidColorMode:Z

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->calculateColors()V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->getTargetTrackColor()I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->mCurrentTrackColor:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public toggle()V
    .locals 2

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->isChecked:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-virtual {p0, v0, v1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->setChecked(ZZ)V

    return-void
.end method
