.class public Lcom/qmdeve/blurview/widget/BlurViewGroup;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;
    }
.end annotation


# instance fields
.field private final mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    new-instance v0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-direct {v0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    return-void
.end method


# virtual methods
.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    instance-of p1, p1, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    return p1
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 7

    sget-boolean v0, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->isRendering()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    move v6, v0

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v0, 0x1

    goto :goto_0

    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->isInEditMode()Z

    move-result v5

    move-object v1, p0

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->drawBlurLayer(Landroid/graphics/Canvas;IIZZ)V

    invoke-virtual {p0, v2}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->drawChildrenWithClip(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->isRendering()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    return-void
.end method

.method public drawBlurLayer(Landroid/graphics/Canvas;IIZZ)V
    .locals 0

    if-nez p4, :cond_0

    if-eqz p5, :cond_0

    iget-object p4, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {p4, p1, p2, p3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->drawBlurredBitmap(Landroid/graphics/Canvas;II)V

    return-void

    :cond_0
    if-eqz p4, :cond_1

    iget-object p4, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {p4, p1, p2, p3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->drawPreviewBackground(Landroid/graphics/Canvas;II)V

    :cond_1
    return-void
.end method

.method public drawChildrenWithClip(Landroid/graphics/Canvas;)V
    .locals 3

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getTopLeftCornerRadius()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getTopRightCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBottomLeftCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBottomRightCornerRadius()F

    move-result v0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    return-void

    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->clipCanvasWithRoundedCorner(Landroid/graphics/Canvas;II)V

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->generateDefaultLayoutParams()Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public generateDefaultLayoutParams()Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;
    .locals 2

    .line 2
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(II)V

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 3
    instance-of v0, p1, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    check-cast p1, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    invoke-direct {v0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    return-object v0

    .line 5
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_1

    .line 6
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-direct {v0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    return-object v0

    .line 7
    :cond_1
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    invoke-direct {v0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;
    .locals 2

    .line 2
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public getBlurRounds()I
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBlurRounds()I

    move-result v0

    return v0
.end method

.method public getBlurredBitmap()Landroid/graphics/Bitmap;
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBlurredBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0
.end method

.method public getBottomLeftCornerRadius()F
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBottomLeftCornerRadius()F

    move-result v0

    return v0
.end method

.method public getBottomRightCornerRadius()F
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getBottomRightCornerRadius()F

    move-result v0

    return v0
.end method

.method public getOverlayColor()I
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getOverlayColor()I

    move-result v0

    return v0
.end method

.method public getTopLeftCornerRadius()F
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getTopLeftCornerRadius()F

    move-result v0

    return v0
.end method

.method public getTopRightCornerRadius()F
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getTopRightCornerRadius()F

    move-result v0

    return v0
.end method

.method public isInEditMode()Z
    .locals 1

    invoke-super {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    return v0
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->onAttachedToWindow(Landroid/view/View;)V

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->onDetachedFromWindow()V

    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 16

    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int v3, p4, p2

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    sub-int/2addr v3, v4

    sub-int v4, p5, p3

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v5

    sub-int/2addr v4, v5

    sub-int v5, v3, v1

    sub-int v6, v4, v2

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v0, :cond_6

    move-object/from16 v8, p0

    invoke-virtual {v8, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v9

    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    move-result v10

    const/16 v11, 0x8

    if-eq v10, v11, :cond_5

    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v10

    check-cast v10, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    invoke-virtual {v9}, Landroid/view/View;->getMeasuredWidth()I

    move-result v11

    invoke-virtual {v9}, Landroid/view/View;->getMeasuredHeight()I

    move-result v12

    iget v13, v10, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;->gravity:I

    const/4 v14, -0x1

    if-ne v13, v14, :cond_0

    const v13, 0x800033

    :cond_0
    and-int/lit8 v14, v13, 0x7

    and-int/lit8 v13, v13, 0x70

    const/4 v15, 0x1

    if-eq v14, v15, :cond_2

    const/4 v15, 0x5

    if-eq v14, v15, :cond_1

    iget v14, v10, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v14, v1

    goto :goto_1

    :cond_1
    sub-int v14, v3, v11

    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    sub-int/2addr v14, v15

    goto :goto_1

    :cond_2
    const/4 v14, 0x2

    invoke-static {v5, v11, v14, v1}, LLz;->d(IIII)I

    move-result v15

    iget v14, v10, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v15, v14

    iget v14, v10, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    sub-int v14, v15, v14

    :goto_1
    const/16 v15, 0x10

    if-eq v13, v15, :cond_4

    const/16 v15, 0x50

    if-eq v13, v15, :cond_3

    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v10, v2

    goto :goto_3

    :cond_3
    sub-int v13, v4, v12

    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    :goto_2
    sub-int v10, v13, v10

    goto :goto_3

    :cond_4
    const/4 v13, 0x2

    invoke-static {v6, v12, v13, v2}, LLz;->d(IIII)I

    move-result v13

    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v13, v15

    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    goto :goto_2

    :goto_3
    invoke-static {v11, v5}, Ljava/lang/Math;->min(II)I

    move-result v13

    sub-int v13, v3, v13

    invoke-static {v14, v13}, Ljava/lang/Math;->min(II)I

    move-result v13

    invoke-static {v1, v13}, Ljava/lang/Math;->max(II)I

    move-result v13

    invoke-static {v12, v6}, Ljava/lang/Math;->min(II)I

    move-result v14

    sub-int v14, v4, v14

    invoke-static {v10, v14}, Ljava/lang/Math;->min(II)I

    move-result v10

    invoke-static {v2, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    add-int/2addr v11, v13

    add-int/2addr v12, v10

    invoke-virtual {v9, v13, v10, v11, v12}, Landroid/view/View;->layout(IIII)V

    :cond_5
    add-int/lit8 v7, v7, 0x1

    goto/16 :goto_0

    :cond_6
    move-object/from16 v8, p0

    return-void
.end method

.method public onMeasure(II)V
    .locals 21
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DrawAllocation"
        }
    .end annotation

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    invoke-static {v1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v4

    invoke-static {v1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v5

    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v6

    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v7

    new-array v8, v3, [I

    new-array v9, v3, [I

    new-array v10, v3, [Z

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_0
    const/16 v11, 0x8

    const/16 v16, 0x1

    if-ge v12, v3, :cond_3

    move-object/from16 v17, v8

    invoke-virtual {v0, v12}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    move-object/from16 v18, v9

    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    if-eq v9, v11, :cond_2

    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v9

    instance-of v11, v9, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    if-eqz v11, :cond_0

    check-cast v9, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-object/from16 v19, v10

    goto :goto_2

    :cond_0
    invoke-virtual {v0, v9}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    move-result-object v9

    instance-of v11, v9, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    if-eqz v11, :cond_1

    check-cast v9, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-object/from16 v19, v10

    goto :goto_1

    :cond_1
    new-instance v11, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-object/from16 v19, v10

    iget v10, v9, Landroid/view/ViewGroup$LayoutParams;->width:I

    iget v9, v9, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-direct {v11, v10, v9}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(II)V

    move-object v9, v11

    :goto_1
    invoke-virtual {v8, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v10

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v11

    add-int/2addr v11, v10

    iget v10, v9, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v11, v10

    iget v10, v9, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v11, v10

    iget v10, v9, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-static {v1, v11, v10}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v10

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v11

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v20

    add-int v20, v20, v11

    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int v20, v20, v11

    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int v11, v20, v11

    move/from16 v20, v12

    iget v12, v9, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-static {v2, v11, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v11

    invoke-virtual {v8, v10, v11}, Landroid/view/View;->measure(II)V

    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    move-result v10

    aput v10, v17, v20

    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    move-result v10

    aput v10, v18, v20

    aput-boolean v16, v19, v20

    aget v10, v17, v20

    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v10, v11

    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v10, v11

    invoke-static {v13, v10}, Ljava/lang/Math;->max(II)I

    move-result v13

    aget v10, v18, v20

    iget v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v10, v11

    iget v9, v9, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v10, v9

    invoke-static {v14, v10}, Ljava/lang/Math;->max(II)I

    move-result v14

    invoke-virtual {v8}, Landroid/view/View;->getMeasuredState()I

    move-result v8

    invoke-static {v15, v8}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v15

    goto :goto_3

    :cond_2
    move-object/from16 v19, v10

    move/from16 v20, v12

    :goto_3
    add-int/lit8 v12, v20, 0x1

    move-object/from16 v8, v17

    move-object/from16 v9, v18

    move-object/from16 v10, v19

    goto/16 :goto_0

    :cond_3
    move-object/from16 v17, v8

    move-object/from16 v18, v9

    move-object/from16 v19, v10

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v8

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v9

    add-int/2addr v9, v8

    add-int/2addr v9, v13

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v8

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v10

    add-int/2addr v10, v8

    add-int/2addr v10, v14

    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v8

    invoke-static {v9, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v9

    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    const/high16 v10, -0x80000000

    const/high16 v12, 0x40000000    # 2.0f

    if-ne v4, v12, :cond_4

    goto :goto_4

    :cond_4
    if-ne v4, v10, :cond_5

    invoke-static {v8, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    goto :goto_4

    :cond_5
    move v5, v8

    :goto_4
    if-ne v6, v12, :cond_6

    goto :goto_5

    :cond_6
    if-ne v6, v10, :cond_7

    invoke-static {v9, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    goto :goto_5

    :cond_7
    move v7, v9

    :goto_5
    invoke-virtual {v0, v5, v7}, Landroid/view/View;->setMeasuredDimension(II)V

    const/4 v4, 0x0

    :goto_6
    if-ge v4, v3, :cond_f

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v8

    if-eq v8, v11, :cond_e

    aget-boolean v8, v19, v4

    if-eqz v8, :cond_e

    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v8

    check-cast v8, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    iget v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    const/4 v10, -0x1

    if-ne v9, v10, :cond_8

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v9

    sub-int v9, v5, v9

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v13

    sub-int/2addr v9, v13

    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int/2addr v9, v13

    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    sub-int/2addr v9, v13

    if-lez v9, :cond_8

    aget v13, v17, v4

    if-eq v9, v13, :cond_8

    invoke-static {v9, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v9

    move/from16 v13, v16

    goto :goto_7

    :cond_8
    const/4 v9, 0x0

    const/4 v13, 0x0

    :goto_7
    iget v14, v8, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v14, v10, :cond_9

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v14

    sub-int v14, v7, v14

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v15

    sub-int/2addr v14, v15

    iget v15, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    sub-int/2addr v14, v15

    iget v15, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    sub-int/2addr v14, v15

    if-lez v14, :cond_9

    aget v15, v18, v4

    if-eq v14, v15, :cond_9

    invoke-static {v14, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v13

    move v14, v13

    move/from16 v13, v16

    goto :goto_8

    :cond_9
    const/4 v14, 0x0

    :goto_8
    iget v15, v8, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;->gravity:I

    if-eq v15, v10, :cond_b

    and-int/lit8 v15, v15, 0x7

    const/4 v11, 0x7

    if-ne v15, v11, :cond_a

    iget v11, v8, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    if-eq v11, v10, :cond_a

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v11

    sub-int v11, v5, v11

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v15

    sub-int/2addr v11, v15

    iget v15, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int/2addr v11, v15

    iget v15, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    sub-int/2addr v11, v15

    if-lez v11, :cond_a

    aget v15, v17, v4

    if-eq v11, v15, :cond_a

    invoke-static {v11, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v9

    move/from16 v13, v16

    :cond_a
    iget v11, v8, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;->gravity:I

    const/16 v15, 0x70

    and-int/2addr v11, v15

    if-ne v11, v15, :cond_b

    iget v11, v8, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-eq v11, v10, :cond_b

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v10

    sub-int v10, v7, v10

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v11

    sub-int/2addr v10, v11

    iget v11, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    sub-int/2addr v10, v11

    iget v11, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    sub-int/2addr v10, v11

    if-lez v10, :cond_b

    aget v11, v18, v4

    if-eq v10, v11, :cond_b

    invoke-static {v10, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v14

    move/from16 v13, v16

    :cond_b
    if-eqz v13, :cond_e

    if-nez v9, :cond_c

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v9

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v10

    add-int/2addr v10, v9

    iget v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v10, v9

    iget v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v10, v9

    iget v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-static {v1, v10, v9}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v9

    :cond_c
    if-nez v14, :cond_d

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v10

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v11

    add-int/2addr v11, v10

    iget v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v11, v10

    iget v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v11, v10

    iget v8, v8, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-static {v2, v11, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v14

    :cond_d
    invoke-virtual {v6, v9, v14}, Landroid/view/View;->measure(II)V

    :cond_e
    add-int/lit8 v4, v4, 0x1

    const/16 v11, 0x8

    goto/16 :goto_6

    :cond_f
    return-void
.end method

.method public release()V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->release()V

    return-void
.end method

.method public setBlurRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setBlurRadius(F)V

    return-void
.end method

.method public setBlurRounds(I)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setBlurRounds(I)V

    return-void
.end method

.method public setBottomLeftCornerRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setBottomLeftCornerRadius(F)V

    return-void
.end method

.method public setBottomRightCornerRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setBottomRightCornerRadius(F)V

    return-void
.end method

.method public setCornerRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setCornerRadius(F)V

    return-void
.end method

.method public setDownsampleFactor(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setDownsampleFactor(F)V

    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setOverlayColor(I)V

    return-void
.end method

.method public setTopLeftCornerRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setTopLeftCornerRadius(F)V

    return-void
.end method

.method public setTopRightCornerRadius(F)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurViewGroup;->mBaseBlurViewGroup:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->setTopRightCornerRadius(F)V

    return-void
.end method
