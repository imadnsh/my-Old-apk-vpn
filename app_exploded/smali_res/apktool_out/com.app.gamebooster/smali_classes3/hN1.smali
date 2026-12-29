.class public final LhN1;
.super Lx50;
.source "SourceFile"


# instance fields
.field public f:I

.field public g:I

.field public h:Z

.field public i:LgN1;


# virtual methods
.method public final getConfig()LcN1;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, LTI;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LTI;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LTI;->getConfig()LcN1;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v2
.end method

.method public final getType()LgN1;
    .locals 1

    iget-object v0, p0, LhN1;->i:LgN1;

    return-object v0
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    if-eqz p1, :cond_1

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    iget-boolean p1, p0, LhN1;->h:Z

    if-eqz p1, :cond_1

    int-to-float p1, p4

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    int-to-float p4, p5

    invoke-static {p4}, Lth0;->W(F)F

    move-result p4

    int-to-float p2, p2

    invoke-static {p2}, Lth0;->W(F)F

    move-result p2

    int-to-float p3, p3

    invoke-static {p3}, Lth0;->W(F)F

    move-result p3

    iget p5, p0, Lx50;->b:F

    sub-float/2addr p5, p1

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    const v0, 0x3f666666    # 0.9f

    cmpg-float p5, p5, v0

    if-gez p5, :cond_0

    iget p5, p0, Lx50;->c:F

    sub-float/2addr p5, p4

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    cmpg-float p5, p5, v0

    if-gez p5, :cond_0

    iget p5, p0, Lx50;->d:F

    sub-float/2addr p5, p2

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    cmpg-float p5, p5, v0

    if-gez p5, :cond_0

    iget p5, p0, Lx50;->e:F

    sub-float/2addr p5, p3

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    cmpg-float p5, p5, v0

    if-gez p5, :cond_0

    goto :goto_0

    :cond_0
    iput p1, p0, Lx50;->b:F

    iput p4, p0, Lx50;->c:F

    iput p2, p0, Lx50;->d:F

    iput p3, p0, Lx50;->e:F

    new-instance p5, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {p5}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v0, "frameWidth"

    float-to-double v1, p1

    invoke-virtual {p5, v0, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "frameHeight"

    float-to-double v0, p4

    invoke-virtual {p5, p1, v0, v1}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "contentOffsetX"

    float-to-double v0, p2

    invoke-virtual {p5, p1, v0, v1}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "contentOffsetY"

    float-to-double p2, p3

    invoke-virtual {p5, p1, p2, p3}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    iget-object p1, p0, Lx50;->a:Lt02;

    if-eqz p1, :cond_1

    invoke-interface {p1, p5}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_0

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    iput p1, p0, LhN1;->f:I

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    iput p1, p0, LhN1;->g:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LhN1;->h:Z

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->forceLayout()V

    check-cast p1, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_0
    iget p1, p0, LhN1;->f:I

    iget p2, p0, LhN1;->g:I

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public final setType(LgN1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LhN1;->i:LgN1;

    return-void
.end method
