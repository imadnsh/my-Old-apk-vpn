.class public Lcom/qmdeve/blurview/widget/BlurButtonView;
.super Lcom/qmdeve/blurview/widget/BlurView;
.source "SourceFile"


# static fields
.field private static final DEFAULT_HORIZONTAL_PADDING:I = 0x10

.field private static final DEFAULT_ICON_PADDING:I = 0x8

.field private static final DEFAULT_ICON_SIZE:I = 0x18

.field private static final DEFAULT_TEXT_COLOR:I = -0x1000000

.field private static final DEFAULT_TEXT_SIZE:F = 16.0f

.field private static final DEFAULT_VERTICAL_PADDING:I = 0xc


# instance fields
.field private mAnimationStartTime:J

.field private mButtonCornerRadius:F

.field private final mContentBounds:Landroid/graphics/Rect;

.field private mContentHeight:I

.field private mContentWidth:I

.field private mCurrentScale:F

.field private mGravity:I

.field private mIcon:Landroid/graphics/drawable/Drawable;

.field private final mIconBounds:Landroid/graphics/Rect;

.field private mIconPadding:I

.field private mIconSize:I

.field private mIconTint:Landroid/content/res/ColorStateList;

.field private final mInterpolator:Landroid/view/animation/Interpolator;

.field private mIsAnimating:Z

.field private mIsInButtonBounds:Z

.field private mIsPressed:Z

.field private mOnClickListener:Landroid/view/View$OnClickListener;

.field private final mPressedScale:F

.field private mTargetScale:F

.field private mText:Ljava/lang/CharSequence;

.field private mTextBold:Z

.field private final mTextBounds:Landroid/graphics/Rect;

.field private mTextColor:I

.field private mTextColorDisabled:I

.field private mTextColorPressed:I

.field private mTextPaint:Landroid/text/TextPaint;

.field private mTextSize:F

.field private mTouchDownX:F

.field private mTouchDownY:F

.field private final mTouchSlop:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurButtonView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBounds:Landroid/graphics/Rect;

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconBounds:Landroid/graphics/Rect;

    .line 5
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    .line 7
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    .line 8
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    const v1, 0x3f70a3d7    # 0.94f

    .line 9
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mPressedScale:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    .line 11
    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTargetScale:F

    const-wide/16 v1, 0x0

    .line 12
    iput-wide v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mAnimationStartTime:J

    .line 13
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    .line 14
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mInterpolator:Landroid/view/animation/Interpolator;

    .line 15
    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    .line 16
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchSlop:I

    .line 17
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurButtonView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 18
    new-instance p1, Lcom/qmdeve/blurview/widget/BlurButtonView$1;

    invoke-direct {p1, p0}, Lcom/qmdeve/blurview/widget/BlurButtonView$1;-><init>(Lcom/qmdeve/blurview/widget/BlurButtonView;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method

.method private applyAlpha(I)I
    .locals 3

    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x3f000000    # 0.5f

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    move-result v1

    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    move-result v2

    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    move-result p1

    invoke-static {v0, v1, v2, p1}, Landroid/graphics/Color;->argb(IIII)I

    move-result p1

    return p1
.end method

.method private calculateContentBounds()V
    .locals 8

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v3

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mGravity:I

    and-int/lit8 v5, v4, 0x7

    const/4 v6, 0x1

    const/4 v7, 0x2

    if-eq v5, v6, :cond_1

    const/4 v6, 0x5

    if-eq v5, v6, :cond_0

    goto :goto_0

    :cond_0
    iget v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    sub-int/2addr v0, v5

    add-int/2addr v2, v0

    goto :goto_0

    :cond_1
    iget v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    invoke-static {v0, v5, v7, v2}, LLz;->d(IIII)I

    move-result v2

    :goto_0
    and-int/lit8 v0, v4, 0x70

    const/16 v4, 0x10

    if-eq v0, v4, :cond_3

    const/16 v4, 0x50

    if-eq v0, v4, :cond_2

    goto :goto_1

    :cond_2
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    sub-int/2addr v1, v0

    add-int/2addr v3, v1

    goto :goto_1

    :cond_3
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    invoke-static {v1, v0, v7, v3}, LLz;->d(IIII)I

    move-result v3

    :goto_1
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    add-int/2addr v1, v2

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    add-int/2addr v4, v3

    invoke-virtual {v0, v2, v3, v1, v4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    iget v2, v0, Landroid/graphics/Rect;->top:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    invoke-static {v0, v3, v7, v2}, LLz;->d(IIII)I

    move-result v0

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconBounds:Landroid/graphics/Rect;

    add-int v4, v1, v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v1, v0, v4, v3}, Landroid/graphics/Rect;->set(IIII)V

    :cond_4
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_5

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    add-int/2addr v2, v3

    add-int/2addr v1, v2

    :cond_5
    iget v2, v0, Landroid/graphics/Rect;->top:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    sub-int/2addr v0, v3

    div-int/2addr v0, v7

    add-int/2addr v0, v2

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBounds:Landroid/graphics/Rect;

    int-to-float v3, v1

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v4

    add-float/2addr v4, v3

    float-to-int v3, v4

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v4

    add-int/2addr v4, v0

    invoke-virtual {v2, v1, v0, v3, v4}, Landroid/graphics/Rect;->set(IIII)V

    :cond_6
    return-void
.end method

.method private calculateContentSize()V
    .locals 6

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0, v3, v1, v4, v5}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v0

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {v3}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object v3

    iget v4, v3, Landroid/graphics/Paint$FontMetrics;->descent:F

    iget v3, v3, Landroid/graphics/Paint$FontMetrics;->ascent:F

    sub-float/2addr v4, v3

    goto :goto_0

    :cond_0
    move v0, v2

    move v4, v0

    :goto_0
    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v3, :cond_1

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    :cond_1
    move v3, v1

    float-to-int v5, v0

    add-int/2addr v5, v1

    iput v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    if-lez v1, :cond_2

    cmpl-float v0, v0, v2

    if-lez v0, :cond_2

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    add-int/2addr v5, v0

    iput v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    :cond_2
    float-to-int v0, v4

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    return-void
.end method

.method private drawButtonContent(Landroid/graphics/Canvas;)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->calculateContentBounds()V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->drawIcon(Landroid/graphics/Canvas;)V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->drawText(Landroid/graphics/Canvas;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private drawIcon(Landroid/graphics/Canvas;)V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconTint:Landroid/content/res/ColorStateList;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconTint:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    :cond_1
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconBounds:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method private drawText(Landroid/graphics/Canvas;)V
    .locals 4

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object v0

    iget v1, v0, Landroid/graphics/Paint$FontMetrics;->descent:F

    iget v2, v0, Landroid/graphics/Paint$FontMetrics;->ascent:F

    sub-float/2addr v1, v2

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    iget v3, v2, Landroid/graphics/Rect;->top:I

    int-to-float v3, v3

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v2, v1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v2, v1

    add-float/2addr v2, v3

    iget v0, v0, Landroid/graphics/Paint$FontMetrics;->ascent:F

    sub-float/2addr v2, v0

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const v1, 0x3dcccccd    # 0.1f

    mul-float/2addr v0, v1

    add-float/2addr v0, v2

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentBounds:Landroid/graphics/Rect;

    iget v1, v1, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_1

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    add-int/2addr v2, v3

    int-to-float v2, v2

    add-float/2addr v1, v2

    :cond_1
    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {p1, v2, v1, v0, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method public static bridge synthetic f(Lcom/qmdeve/blurview/widget/BlurButtonView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->setFixedMargin()V

    return-void
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    new-instance v0, Landroid/text/TextPaint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    iput v2, v0, Landroid/text/TextPaint;->density:F

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_android_text:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    iput-object p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_android_textSize:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {v0, v2}, Lcom/qmdeve/blurview/util/Utils;->sp2px(Landroid/content/res/Resources;F)F

    move-result v0

    float-to-int v0, v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextSize:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_android_textColor:I

    const/high16 v0, -0x1000000

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColor:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonTextColorPressed:I

    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorPressed:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonTextColorDisabled:I

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColor:I

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->applyAlpha(I)I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorDisabled:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonTextBold:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBold:Z

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_android_icon:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonIconSize:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v0, v3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonIconPadding:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v3, 0x41000000    # 8.0f

    invoke-static {v0, v3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonIconTint:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iput-object p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconTint:Landroid/content/res/ColorStateList;

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_android_gravity:I

    const/16 v0, 0x11

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mGravity:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView_buttonCornerRadius:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mButtonCornerRadius:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextStyle()V

    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mButtonCornerRadius:F

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    float-to-int p1, p1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const/high16 v0, 0x41400000    # 12.0f

    invoke-static {p2, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p2

    float-to-int p2, p2

    invoke-virtual {p0, p1, p2, p1, p2}, Lcom/qmdeve/blurview/widget/BlurButtonView;->setPadding(IIII)V

    return-void
.end method

.method private setFixedMargin()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v1, :cond_4

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x40400000    # 3.0f

    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    float-to-int v1, v1

    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-nez v2, :cond_0

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    :cond_0
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-nez v2, :cond_1

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    :cond_1
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-nez v2, :cond_2

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    :cond_2
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    if-nez v2, :cond_3

    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    :cond_3
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_4
    return-void
.end method

.method private startScaleAnimation(Z)V
    .locals 4

    const/high16 v0, 0x3f800000    # 1.0f

    const v1, 0x3f70a3d7    # 0.94f

    if-eqz p1, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    iput v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTargetScale:F

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mAnimationStartTime:J

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    const/4 v2, 0x0

    if-nez p1, :cond_1

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    cmpl-float v0, v3, v0

    if-nez v0, :cond_1

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    return-void

    :cond_1
    if-eqz p1, :cond_2

    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    cmpg-float p1, p1, v1

    if-gtz p1, :cond_2

    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    return-void

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private updateScaleAnimation()V
    .locals 4

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mAnimationStartTime:J

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x8c

    cmp-long v2, v0, v2

    if-ltz v2, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTargetScale:F

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void

    :cond_1
    long-to-float v0, v0

    const/high16 v1, 0x430c0000    # 140.0f

    div-float/2addr v0, v1

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mInterpolator:Landroid/view/animation/Interpolator;

    invoke-interface {v1, v0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    move-result v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTargetScale:F

    const v2, 0x3f70a3d7    # 0.94f

    cmpl-float v3, v1, v2

    if-nez v3, :cond_2

    const/high16 v2, 0x3f800000    # 1.0f

    :cond_2
    invoke-static {v1, v2, v0, v2}, LLz;->c(FFFF)F

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private updateTextColor()V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorDisabled:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorPressed:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method private updateTextStyle()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextSize:F

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBold:Z

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    return-void
.end method


# virtual methods
.method public computeScroll()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->computeScroll()V

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsAnimating:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateScaleAnimation()V

    :cond_0
    return-void
.end method

.method public getText()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public onAttachedToWindow()V
    .locals 0

    invoke-super {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->onAttachedToWindow()V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->setFixedMargin()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mButtonCornerRadius:F

    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    const/high16 v1, 0x3f800000    # 1.0f

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mCurrentScale:F

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v3, v2

    invoke-virtual {p1, v0, v0, v1, v3}, Landroid/graphics/Canvas;->scale(FFFF)V

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurView;->onDraw(Landroid/graphics/Canvas;)V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->drawButtonContent(Landroid/graphics/Canvas;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    return-void

    :cond_0
    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurView;->onDraw(Landroid/graphics/Canvas;)V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->drawButtonContent(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public onMeasure(II)V
    .locals 6

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->calculateContentSize()V

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    const/high16 v2, -0x80000000

    const/high16 v3, 0x40000000    # 2.0f

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentWidth:I

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v5

    add-int/2addr v5, v4

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    add-int/2addr v4, v5

    if-ne v0, v2, :cond_1

    invoke-static {v4, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_0

    :cond_1
    move p1, v4

    :goto_0
    if-ne v1, v3, :cond_2

    goto :goto_1

    :cond_2
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mContentHeight:I

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v0

    add-int/2addr v0, v3

    if-ne v1, v2, :cond_3

    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    goto :goto_1

    :cond_3
    move p2, v0

    :goto_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    const/4 v2, 0x0

    cmpl-float v3, v0, v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ltz v3, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    cmpg-float v3, v0, v3

    if-gtz v3, :cond_1

    cmpl-float v2, v1, v2

    if-ltz v2, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    cmpg-float v2, v1, v2

    if-gtz v2, :cond_1

    move v2, v5

    goto :goto_0

    :cond_1
    move v2, v4

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    if-eqz p1, :cond_8

    if-eq p1, v5, :cond_6

    const/4 v3, 0x2

    if-eq p1, v3, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    goto :goto_1

    :cond_2
    iput-boolean v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    iput-boolean v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    invoke-direct {p0, v4}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    goto :goto_1

    :cond_3
    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    if-eqz p1, :cond_5

    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchDownX:F

    sub-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchDownY:F

    sub-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchSlop:I

    int-to-float v3, v1

    cmpl-float p1, p1, v3

    if-gtz p1, :cond_4

    int-to-float p1, v1

    cmpl-float p1, v0, p1

    if-lez p1, :cond_9

    :cond_4
    iput-boolean v2, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    invoke-direct {p0, v2}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    goto :goto_1

    :cond_5
    if-eqz v2, :cond_9

    iput-boolean v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    invoke-direct {p0, v5}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    goto :goto_1

    :cond_6
    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    if-eqz p1, :cond_7

    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    if-eqz p1, :cond_7

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mOnClickListener:Landroid/view/View$OnClickListener;

    if-eqz p1, :cond_7

    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    :cond_7
    iput-boolean v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    iput-boolean v4, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    invoke-direct {p0, v4}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    goto :goto_1

    :cond_8
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchDownX:F

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTouchDownY:F

    iput-boolean v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    iput-boolean v5, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    invoke-direct {p0, v5}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    :cond_9
    :goto_1
    return v5

    :cond_a
    :goto_2
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setButtonCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mButtonCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mButtonCornerRadius:F

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setEnabled(Z)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsPressed:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIsInButtonBounds:Z

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->startScaleAnimation(Z)V

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setGravity(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mGravity:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mGravity:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIconPadding(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    int-to-float p1, p1

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    float-to-int p1, p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconPadding:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIconResource(I)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    sget-object v2, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->setIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setIconSize(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    int-to-float p1, p1

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    float-to-int p1, p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconSize:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIconTint(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconTint:Landroid/content/res/ColorStateList;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mIconTint:Landroid/content/res/ColorStateList;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIconTintColor(I)V
    .locals 0

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurButtonView;->setIconTint(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mOnClickListener:Landroid/view/View$OnClickListener;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    return-void
.end method

.method public setPadding(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->setPadding(IIII)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setText(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mText:Ljava/lang/CharSequence;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTextBold(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBold:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextBold:Z

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTextColor(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColor:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTextColorPressed(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorPressed:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextColorPressed:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurButtonView;->updateTextColor()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTextSize(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/util/Utils;->sp2px(Landroid/content/res/Resources;F)F

    move-result p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextSize:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextSize:F

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurButtonView;->mTextPaint:Landroid/text/TextPaint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
