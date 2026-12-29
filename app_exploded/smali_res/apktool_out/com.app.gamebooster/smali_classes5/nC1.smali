.class public final LnC1;
.super Li42;
.source "SourceFile"


# instance fields
.field public L:Z

.field public M:Z

.field public N:F

.field public final O:I

.field public P:F

.field public Q:Z

.field public R:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Li42;-><init>(LS92;)V

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, LnC1;->O:I

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    const/4 v1, -0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v0

    return v0

    :cond_0
    iget-object v0, p0, Li42;->a:Landroid/view/View;

    instance-of v2, v0, Landroid/widget/ListView;

    if-eqz v2, :cond_1

    check-cast v0, Landroid/widget/ListView;

    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->canScrollList(I)Z

    move-result v0

    return v0

    :cond_1
    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v0

    return v0
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    const-string v0, "ev"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iget v3, p0, LnC1;->P:F

    sub-float/2addr v0, v3

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    iget-boolean v3, p0, LnC1;->Q:Z

    if-nez v3, :cond_1

    iget v3, p0, LnC1;->O:I

    int-to-float v3, v3

    cmpl-float v0, v0, v3

    if-lez v0, :cond_3

    :cond_1
    iput-boolean v2, p0, LnC1;->Q:Z

    return v1

    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LnC1;->P:F

    iput-boolean v1, p0, LnC1;->Q:Z

    :cond_3
    :goto_0
    invoke-super {p0, p1}, Li42;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p0, p1}, LUv2;->X(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V

    iput-boolean v2, p0, LnC1;->R:Z

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_4
    return v2

    :cond_5
    return v1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Li42;->onLayout(ZIIII)V

    move-object p1, p0

    iget-boolean p2, p1, LnC1;->L:Z

    if-nez p2, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p1, LnC1;->L:Z

    iget p2, p1, LnC1;->N:F

    invoke-virtual {p0, p2}, LnC1;->setProgressViewOffset(F)V

    iget-boolean p2, p1, LnC1;->M:Z

    invoke-virtual {p0, p2}, LnC1;->setRefreshing(Z)V

    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    const-string v0, "ev"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, LnC1;->R:Z

    if-eqz v0, :cond_0

    invoke-static {p0, p1}, LUv2;->W(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LnC1;->R:Z

    :cond_0
    invoke-super {p0, p1}, Li42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_0
    return-void
.end method

.method public final setProgressViewOffset(F)V
    .locals 3

    iput p1, p0, LnC1;->N:F

    iget-boolean v0, p0, LnC1;->L:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Li42;->getProgressCircleDiameter()I

    move-result v0

    invoke-static {p1}, Lth0;->X(F)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    sub-int/2addr v1, v0

    const/high16 v2, 0x42800000    # 64.0f

    add-float/2addr p1, v2

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    sub-int/2addr p1, v0

    iput v1, p0, Li42;->w:I

    iput p1, p0, Li42;->x:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Li42;->G:Z

    invoke-virtual {p0}, Li42;->l()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Li42;->c:Z

    :cond_0
    return-void
.end method

.method public setRefreshing(Z)V
    .locals 1

    iput-boolean p1, p0, LnC1;->M:Z

    iget-boolean v0, p0, LnC1;->L:Z

    if-eqz v0, :cond_0

    invoke-super {p0, p1}, Li42;->setRefreshing(Z)V

    :cond_0
    return-void
.end method
