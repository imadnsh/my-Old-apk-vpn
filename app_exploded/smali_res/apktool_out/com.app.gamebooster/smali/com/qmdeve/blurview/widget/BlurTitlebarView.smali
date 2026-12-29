.class public Lcom/qmdeve/blurview/widget/BlurTitlebarView;
.super Lcom/qmdeve/blurview/widget/BlurView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;,
        Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;
    }
.end annotation


# static fields
.field private static final FIXED_HEIGHT_DP:F = 55.0f


# instance fields
.field private mBackIcon:Landroid/graphics/drawable/Drawable;

.field private mBackIconTint:I

.field private final mBackTouch:Landroid/graphics/Rect;

.field private mCenterTitle:Z

.field private mContentTopOffset:F

.field private mMenuIcon:Landroid/graphics/drawable/Drawable;

.field private mMenuIconTint:I

.field private mMenuText:Ljava/lang/String;

.field private mMenuTextColor:I

.field private final mMenuTextPaint:Landroid/graphics/Paint;

.field private final mMenuTouch:Landroid/graphics/Rect;

.field private mOnBackClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;

.field private mOnMenuClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;

.field private mShowBack:Z

.field private mStatusBarHeight:F

.field private mSubtitle:Ljava/lang/String;

.field private mSubtitleAnimator:Landroid/animation/ValueAnimator;

.field private mSubtitleColor:I

.field private mSubtitleOffsetX:F

.field private final mSubtitlePaint:Landroid/graphics/Paint;

.field private final mTextBounds:Landroid/graphics/Rect;

.field private mTitle:Ljava/lang/String;

.field private mTitleAnimator:Landroid/animation/ValueAnimator;

.field private mTitleColor:I

.field private mTitleOffsetX:F

.field private final mTitlePaint:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    .line 4
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    .line 5
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    .line 7
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackTouch:Landroid/graphics/Rect;

    .line 8
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTouch:Landroid/graphics/Rect;

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleOffsetX:F

    .line 10
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleOffsetX:F

    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 12
    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->initAttrs(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 14
    invoke-virtual {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    .line 15
    new-instance p1, Lfp;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Lfp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V

    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private adjustAlpha(IF)I
    .locals 1

    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    int-to-float v0, v0

    mul-float/2addr v0, p2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result p2

    const v0, 0xffffff

    and-int/2addr p1, v0

    shl-int/lit8 p2, p2, 0x18

    or-int/2addr p1, p2

    return p1
.end method

.method private adjustForStatusBar()V
    .locals 3

    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v1, 0x1

    aget v0, v0, v1

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->getStatusBarHeight()I

    move-result v1

    if-ge v0, v1, :cond_0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->getStatusBarHeight()I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mStatusBarHeight:F

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x425c0000    # 55.0f

    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    iget v2, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mStatusBarHeight:F

    add-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_0
    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mStatusBarHeight:F

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mContentTopOffset:F

    return-void
.end method

.method private animateSubtitleToCenter(Z)V
    .locals 5

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4, v2, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x42400000    # 48.0f

    :goto_0
    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x41800000    # 16.0f

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    div-float/2addr v0, v3

    sub-float/2addr v2, v0

    if-eqz p1, :cond_2

    sub-float/2addr v2, v1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_3
    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleOffsetX:F

    const/4 v0, 0x2

    new-array v0, v0, [F

    aput p1, v0, v4

    const/4 p1, 0x1

    aput v2, v0, p1

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x12c

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, Lgp;

    invoke-direct {v1, p0, p1}, Lgp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method private animateTitleToCenter(Z)V
    .locals 5

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4, v2, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x42400000    # 48.0f

    :goto_0
    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x41800000    # 16.0f

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    div-float/2addr v0, v3

    sub-float/2addr v2, v0

    if-eqz p1, :cond_2

    sub-float/2addr v2, v1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_3
    iget p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleOffsetX:F

    const/4 v0, 0x2

    new-array v0, v0, [F

    aput p1, v0, v4

    const/4 p1, 0x1

    aput v2, v0, p1

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    const-wide/16 v0, 0x12c

    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    new-instance v0, Lgp;

    invoke-direct {v0, p0, v4}, Lgp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V

    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method public static synthetic f(Lcom/qmdeve/blurview/widget/BlurTitlebarView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->adjustForStatusBar()V

    return-void
.end method

.method public static synthetic g(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$animateTitleToCenter$2(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private getStatusBarHeight()I
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "dimen"

    const-string v2, "android"

    const-string v3, "status_bar_height"

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-lez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static synthetic h(Lcom/qmdeve/blurview/widget/BlurTitlebarView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$initAttrs$0()V

    return-void
.end method

.method public static synthetic i(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Z)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$setCenterTitle$5(Z)V

    return-void
.end method

.method private initAttrs(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_titleText:I

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_subtitleText:I

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_titleTextColor:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleColor:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_subtitleTextColor:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleColor:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_showBack:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_centerTitle:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->setTitlePositionImmediately(Z)V

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->setSubtitlePositionImmediately(Z)V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v0, Lfp;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lfp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    new-instance v0, Lfp;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Lfp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_1
    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_backIconTint:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_menuIconTint:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIconTint:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_backIcon:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIcon:Landroid/graphics/drawable/Drawable;

    :cond_3
    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_menuText:I

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuText:Ljava/lang/String;

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_menuTextColor:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextColor:I

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView_menuIcon:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIcon:Landroid/graphics/drawable/Drawable;

    :cond_4
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const/high16 v0, 0x41900000    # 18.0f

    invoke-static {p2, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41500000    # 13.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41800000    # 16.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->updateTextColorByOverlay()V

    return-void
.end method

.method public static synthetic j(Lcom/qmdeve/blurview/widget/BlurTitlebarView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$initAttrs$1()V

    return-void
.end method

.method public static synthetic k(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Z)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$setCenterTitle$4(Z)V

    return-void
.end method

.method public static synthetic l(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->lambda$animateSubtitleToCenter$3(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private synthetic lambda$animateSubtitleToCenter$3(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleOffsetX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private synthetic lambda$animateTitleToCenter$2(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleOffsetX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private synthetic lambda$initAttrs$0()V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->setTitlePositionImmediately(Z)V

    return-void
.end method

.method private synthetic lambda$initAttrs$1()V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->setSubtitlePositionImmediately(Z)V

    return-void
.end method

.method private synthetic lambda$setCenterTitle$4(Z)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->animateTitleToCenter(Z)V

    return-void
.end method

.method private synthetic lambda$setCenterTitle$5(Z)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->animateSubtitleToCenter(Z)V

    return-void
.end method

.method private setSubtitlePositionImmediately(Z)V
    .locals 5

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4, v2, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x42400000    # 48.0f

    :goto_0
    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x41800000    # 16.0f

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    div-float/2addr v0, v3

    sub-float/2addr v2, v0

    if-eqz p1, :cond_2

    sub-float/2addr v2, v1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    iput v2, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleOffsetX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private setTitlePositionImmediately(Z)V
    .locals 5

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4, v2, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    iget-boolean v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x42400000    # 48.0f

    :goto_0
    invoke-static {v1, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/high16 v2, 0x41800000    # 16.0f

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    div-float/2addr v0, v3

    sub-float/2addr v2, v0

    if-eqz p1, :cond_2

    sub-float/2addr v2, v1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    iput v2, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleOffsetX:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private updateTextColorByOverlay()V
    .locals 6

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getOverlayColor()I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3fd322d0e5604189L    # 0.299

    mul-double/2addr v0, v2

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getOverlayColor()I

    move-result v2

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v2

    int-to-double v2, v2

    const-wide v4, 0x3fe2c8b439581062L    # 0.587

    mul-double/2addr v2, v4

    add-double/2addr v2, v0

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getOverlayColor()I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    move-result v0

    int-to-double v0, v0

    const-wide v4, 0x3fbd2f1a9fbe76c9L    # 0.114

    mul-double/2addr v0, v4

    add-double/2addr v0, v2

    double-to-int v0, v0

    const/16 v1, 0x80

    if-ge v0, v1, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    const/high16 v0, -0x1000000

    :goto_0
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleColor:I

    if-nez v1, :cond_1

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleColor:I

    :cond_1
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleColor:I

    if-nez v1, :cond_2

    const v1, 0x3f333333    # 0.7f

    invoke-direct {p0, v0, v1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->adjustAlpha(IF)I

    move-result v1

    iput v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleColor:I

    :cond_2
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextColor:I

    if-nez v1, :cond_3

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextColor:I

    :cond_3
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    if-nez v1, :cond_4

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    :cond_4
    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIconTint:I

    if-nez v1, :cond_5

    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIconTint:I

    :cond_5
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method


# virtual methods
.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurView;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x425c0000    # 55.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mContentTopOffset:F

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v0, v2

    add-float v7, v0, v1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41800000    # 16.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v6

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v9, 0x41a00000    # 20.0f

    invoke-static {v0, v9}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    iget-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    const/high16 v10, 0x3fc00000    # 1.5f

    const/high16 v11, 0x41000000    # 8.0f

    if-eqz v3, :cond_0

    div-float v3, v0, v2

    sub-float v3, v7, v3

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackTouch:Landroid/graphics/Rect;

    float-to-int v5, v6

    float-to-int v8, v3

    mul-float v12, v0, v10

    add-float/2addr v12, v6

    float-to-int v12, v12

    add-float/2addr v3, v0

    float-to-int v3, v3

    invoke-virtual {v4, v5, v8, v12, v3}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIcon:Landroid/graphics/drawable/Drawable;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackTouch:Landroid/graphics/Rect;

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    move-object v3, p1

    goto :goto_0

    :cond_1
    new-instance v8, Landroid/graphics/Paint;

    const/4 v3, 0x1

    invoke-direct {v8, v3}, Landroid/graphics/Paint;-><init>(I)V

    iget v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-static {v3, v2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v3

    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-static {v3, v11}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v3

    add-float v4, v3, v6

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const/high16 v12, 0x40e00000    # 7.0f

    invoke-static {v3, v12}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v3

    sub-float v5, v7, v3

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1, v11}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    add-float v4, p1, v6

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1, v12}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    add-float v5, p1, v7

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-static {v4, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v4

    sub-float/2addr p1, v4

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIcon:Landroid/graphics/drawable/Drawable;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    if-eqz v4, :cond_2

    div-float v4, v0, v2

    sub-float v4, v7, v4

    iget-object v8, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTouch:Landroid/graphics/Rect;

    sub-float v9, p1, v0

    float-to-int v9, v9

    float-to-int v11, v4

    float-to-int p1, p1

    add-float/2addr v4, v0

    float-to-int v0, v4

    invoke-virtual {v8, v9, v11, p1, v0}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIconTint:I

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTouch:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {p1, v3}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuText:Ljava/lang/String;

    if-eqz v0, :cond_3

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    iget-object v12, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v4, v0, v6, v8, v12}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v4, v2

    add-float/2addr v4, v7

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-static {v8, v5}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v8

    sub-float/2addr v4, v8

    iget-object v8, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuText:Ljava/lang/String;

    sub-float v0, p1, v0

    iget-object v12, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v8, v0, v4, v12}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTouch:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-static {v8, v11}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v8

    sub-float/2addr v0, v8

    float-to-int v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-static {v8, v9}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v8

    sub-float v8, v7, v8

    float-to-int v8, v8

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    invoke-static {v12, v11}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v11

    add-float/2addr v11, p1

    float-to-int p1, v11

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    invoke-static {v11, v9}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v9

    add-float/2addr v9, v7

    float-to-int v9, v9

    invoke-virtual {v4, v0, v8, p1, v9}, Landroid/graphics/Rect;->set(IIII)V

    :cond_3
    :goto_1
    iget-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x42400000    # 48.0f

    invoke-static {p1, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    goto :goto_2

    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    :goto_2
    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    if-eqz v0, :cond_7

    iget-object v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    iget-object v8, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v1, v0, v6, v4, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitleOffsetX:F

    add-float/2addr v1, p1

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    iget-object v8, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    iget-object v10, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v4, v8, v6, v9, v10}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v4, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTextBounds:Landroid/graphics/Rect;

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const/high16 v8, 0x40400000    # 3.0f

    invoke-static {v6, v8}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v6

    add-float/2addr v6, v0

    add-float/2addr v6, v4

    div-float/2addr v6, v2

    sub-float/2addr v7, v6

    add-float/2addr v7, v0

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitleOffsetX:F

    add-float/2addr p1, v0

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-static {v2, v5}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v2

    sub-float v2, v7, v2

    iget-object v5, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v0, v1, v2, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-static {v1, v8}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v1

    add-float/2addr v1, v7

    add-float/2addr v1, v4

    iget-object v2, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v0, p1, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void

    :cond_6
    :goto_3
    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object p1

    iget v0, p1, Landroid/graphics/Paint$FontMetrics;->descent:F

    iget p1, p1, Landroid/graphics/Paint$FontMetrics;->ascent:F

    sub-float p1, v0, p1

    div-float/2addr p1, v2

    sub-float/2addr p1, v0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, v10}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    add-float/2addr v7, p1

    add-float/2addr v7, v0

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitlePaint:Landroid/graphics/Paint;

    invoke-virtual {v3, p1, v1, v7, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :cond_7
    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const/high16 v0, 0x425c0000    # 55.0f

    invoke-static {p2, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p2

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mStatusBarHeight:F

    add-float/2addr p2, v0

    float-to-int p2, p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    float-to-int v2, v2

    iget-boolean v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    if-eqz v3, :cond_2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackTouch:Landroid/graphics/Rect;

    invoke-virtual {v3, v0, v2}, Landroid/graphics/Rect;->contains(II)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mOnBackClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;->onBackClick()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    instance-of p1, p1, Landroid/app/Activity;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->onBackPressed()V

    :cond_1
    :goto_0
    return v1

    :cond_2
    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIcon:Landroid/graphics/drawable/Drawable;

    if-nez v3, :cond_3

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuText:Ljava/lang/String;

    if-eqz v3, :cond_5

    :cond_3
    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuTouch:Landroid/graphics/Rect;

    invoke-virtual {v3, v0, v2}, Landroid/graphics/Rect;->contains(II)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mOnMenuClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;

    if-eqz p1, :cond_4

    invoke-interface {p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;->onMenuClick()V

    :cond_4
    return v1

    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setBackIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setBackIconTint(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mBackIconTint:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setCenterTitle(Z)V
    .locals 2

    iget-boolean v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mCenterTitle:Z

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->animateTitleToCenter(Z)V

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->animateSubtitleToCenter(Z)V

    return-void

    :cond_2
    :goto_0
    new-instance v0, Lhp;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lhp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;ZI)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    new-instance v0, Lhp;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lhp;-><init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;ZI)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public setMenuIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIcon:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setMenuIconTint(I)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuIconTint:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setMenuText(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mMenuText:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setOnBackClickListener(Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mOnBackClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnBackClickListener;

    return-void
.end method

.method public setOnMenuClickListener(Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mOnMenuClickListener:Lcom/qmdeve/blurview/widget/BlurTitlebarView$OnMenuClickListener;

    return-void
.end method

.method public setShowBack(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mShowBack:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setSubtitle(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mSubtitle:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->mTitle:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method
