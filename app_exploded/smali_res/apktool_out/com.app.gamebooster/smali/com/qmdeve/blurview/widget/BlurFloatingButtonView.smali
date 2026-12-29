.class public Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;
.super Lcom/qmdeve/blurview/widget/BlurView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;
    }
.end annotation


# static fields
.field public static final POSITION_LEFT:I = 0x0

.field public static final POSITION_RIGHT:I = 0x1


# instance fields
.field private mButtonSize:F

.field private mIconDrawable:Landroid/graphics/drawable/Drawable;

.field private mIconSize:F

.field private mIconTint:I

.field private mLongPressListener:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;

.field private mPosition:I

.field private mRippleCornerRadius:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x1

    .line 3
    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mPosition:I

    const/high16 p2, 0x425c0000    # 55.0f

    .line 4
    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mButtonSize:F

    const/high16 p2, 0x41f00000    # 30.0f

    .line 5
    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconSize:F

    const v0, -0xcccccd

    .line 6
    iput v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconTint:I

    .line 7
    iput p2, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mRippleCornerRadius:F

    .line 8
    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->init(Landroid/content/Context;)V

    return-void
.end method

.method private applyIconTint()V
    .locals 3

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconTint:I

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method private applyRippleEffect()V
    .locals 5

    iget v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mRippleCornerRadius:F

    const/16 v1, 0x8

    new-array v1, v1, [F

    const/4 v2, 0x0

    aput v0, v1, v2

    const/4 v2, 0x1

    aput v0, v1, v2

    const/4 v3, 0x2

    aput v0, v1, v3

    const/4 v3, 0x3

    aput v0, v1, v3

    const/4 v3, 0x4

    aput v0, v1, v3

    const/4 v3, 0x5

    aput v0, v1, v3

    const/4 v3, 0x6

    aput v0, v1, v3

    const/4 v3, 0x7

    aput v0, v1, v3

    new-instance v0, Landroid/graphics/drawable/ShapeDrawable;

    new-instance v3, Landroid/graphics/drawable/shapes/RoundRectShape;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v4, v4}, Landroid/graphics/drawable/shapes/RoundRectShape;-><init>([FLandroid/graphics/RectF;[F)V

    invoke-direct {v0, v3}, Landroid/graphics/drawable/ShapeDrawable;-><init>(Landroid/graphics/drawable/shapes/Shape;)V

    new-instance v1, Landroid/graphics/drawable/RippleDrawable;

    const/high16 v3, 0x22000000

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    invoke-direct {v1, v3, v4, v0}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$1;

    invoke-direct {v0, p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$1;-><init>(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    return-void
.end method

.method public static synthetic f(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;Landroid/view/View;)Z
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->lambda$init$0(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method public static synthetic g(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->lambda$onAttachedToWindow$1()V

    return-void
.end method

.method public static synthetic h(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->applyRippleEffect()V

    return-void
.end method

.method public static bridge synthetic i(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)F
    .locals 0

    iget p0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mRippleCornerRadius:F

    return p0
.end method

.method private init(Landroid/content/Context;)V
    .locals 1

    sget v0, Lcom/qmdeve/blurview/R$drawable;->ic_add:I

    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setLongClickable(Z)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x41400000    # 12.0f

    invoke-static {p1, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mRippleCornerRadius:F

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->setCornerRadius(F)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x41800000    # 16.0f

    invoke-static {p1, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    const/4 p1, -0x1

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->setOverlayColor(I)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-static {p1, v0}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setElevation(F)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->applyRippleEffect()V

    new-instance p1, Lcp;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lcp;-><init>(Landroid/view/View;I)V

    invoke-super {p0, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method private synthetic lambda$init$0(Landroid/view/View;)Z
    .locals 0

    iget-object p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mLongPressListener:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;->onLongPress(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private synthetic lambda$onAttachedToWindow$1()V
    .locals 6

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const/high16 v3, 0x42000000    # 32.0f

    invoke-static {v2, v3}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v2

    invoke-static {p0}, Lcom/qmdeve/blurview/util/Utils;->getNavigationBarHeight(Landroid/view/View;)I

    move-result v3

    int-to-float v3, v3

    add-float/2addr v2, v3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v3, v4}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v3

    iget v4, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mPosition:I

    const/4 v5, 0x1

    if-ne v4, v5, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v4

    sub-int/2addr v0, v4

    int-to-float v0, v0

    sub-float v3, v0, v3

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    sub-int/2addr v1, v0

    int-to-float v0, v1

    sub-float/2addr v0, v2

    invoke-virtual {p0, v3}, Landroid/view/View;->setX(F)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setY(F)V

    :cond_1
    return-void
.end method


# virtual methods
.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->onAttachedToWindow()V

    new-instance v0, Lbp;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lbp;-><init>(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 5

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurView;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget v1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconSize:F

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    sub-int/2addr v1, v0

    div-int/lit8 v1, v1, 0x2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    sub-int/2addr v2, v0

    div-int/lit8 v2, v2, 0x2

    iget-object v3, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    add-int v4, v1, v0

    add-int/2addr v0, v2

    invoke-virtual {v3, v1, v2, v4, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    iget p2, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mButtonSize:F

    invoke-static {p1, p2}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result p1

    float-to-int p1, p1

    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public setButtonSize(F)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mButtonSize:F

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setCornerRadius(F)V
    .locals 1

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setCornerRadius(F)V

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mRippleCornerRadius:F

    new-instance p1, Lbp;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lbp;-><init>(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;I)V

    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public setIcon(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->applyIconTint()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setIconDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconDrawable:Landroid/graphics/drawable/Drawable;

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->applyIconTint()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setIconSize(F)V
    .locals 0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconSize:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setIconTint(I)V
    .locals 1

    const v0, 0xffffff

    and-int/2addr p1, v0

    const/high16 v0, -0x34000000    # -3.3554432E7f

    or-int/2addr p1, v0

    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mIconTint:I

    invoke-direct {p0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->applyIconTint()V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setOnLongPressListener(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mLongPressListener:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView$OnLongPressListener;

    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    const v0, 0xffffff

    and-int/2addr p1, v0

    const/high16 v0, -0x49000000

    or-int/2addr p1, v0

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setOverlayColor(I)V

    return-void
.end method

.method public setPosition(I)V
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    iput p1, p0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->mPosition:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method
