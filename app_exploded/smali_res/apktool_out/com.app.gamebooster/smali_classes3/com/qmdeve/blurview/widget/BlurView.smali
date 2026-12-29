.class public Lcom/qmdeve/blurview/widget/BlurView;
.super Lcom/qmdeve/blurview/base/BaseBlurView;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method public initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_blurRadius:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x41c80000    # 25.0f

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/util/Utils;->dp2px(Landroid/content/res/Resources;F)F

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurRadius:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_overlayColor:I

    const v0, -0x55000001

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_cornerRadius:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    sget v1, Lcom/qmdeve/blurview/R$styleable;->BlurView_topLeftCornerRadius:I

    invoke-virtual {p1, v1, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_topRightCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_bottomLeftCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_bottomRightCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    sget p2, Lcom/qmdeve/blurview/R$styleable;->BlurView_downsampleFactor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDownsampleFactor:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawPreviewBackground(Landroid/graphics/Canvas;)V

    return-void

    :cond_0
    invoke-super {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->onDraw(Landroid/graphics/Canvas;)V

    return-void
.end method
