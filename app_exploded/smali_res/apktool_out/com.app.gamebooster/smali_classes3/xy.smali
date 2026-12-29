.class public final Lxy;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:LS92;

.field public b:D

.field public c:D

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lxy;->a:LS92;

    return-void
.end method

.method public static k(Landroid/view/View;)Landroid/view/ViewGroup;
    .locals 4

    instance-of v0, p0, Landroid/widget/ScrollView;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroidx/core/widget/NestedScrollView;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :goto_0
    move-object v2, p0

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v0, v3, :cond_1

    if-nez v1, :cond_1

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lxy;->k(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-object v1

    :cond_2
    :goto_1
    check-cast p0, Landroid/view/ViewGroup;

    return-object p0
.end method


# virtual methods
.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lxy;->k(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v1, :cond_5

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_2

    :cond_1
    :goto_0
    move v1, v4

    goto/16 :goto_2

    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v5

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v6

    sub-int/2addr v5, v6

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v6

    sub-int/2addr v5, v6

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    if-le v1, v5, :cond_3

    move v1, v3

    goto :goto_1

    :cond_3
    move v1, v4

    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v5

    if-nez v5, :cond_1

    if-eqz v1, :cond_1

    invoke-virtual {v0, v3}, Landroid/view/View;->canScrollVertically(I)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    new-array v5, v2, [I

    new-array v6, v2, [I

    invoke-virtual {p0, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    invoke-virtual {v0, v6}, Landroid/view/View;->getLocationOnScreen([I)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v7

    aget v8, v5, v4

    int-to-float v8, v8

    add-float/2addr v7, v8

    aget v8, v6, v4

    int-to-float v8, v8

    sub-float/2addr v7, v8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v8

    aget v5, v5, v3

    int-to-float v5, v5

    add-float/2addr v8, v5

    aget v5, v6, v3

    int-to-float v5, v5

    sub-float/2addr v8, v5

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v6

    sub-int/2addr v6, v5

    int-to-float v6, v6

    cmpg-float v6, v8, v6

    if-ltz v6, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v6

    sub-int/2addr v6, v5

    int-to-float v5, v6

    cmpl-float v5, v8, v5

    if-gez v5, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v5

    int-to-float v5, v5

    cmpg-float v5, v7, v5

    if-ltz v5, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v1

    int-to-float v1, v1

    cmpl-float v1, v7, v1

    if-gez v1, :cond_1

    move v1, v3

    :goto_2
    iput-boolean v1, p0, Lxy;->e:Z

    :cond_5
    iget-boolean v1, p0, Lxy;->e:Z

    if-eqz v1, :cond_9

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v5

    goto :goto_3

    :cond_6
    move v5, v4

    :goto_3
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v6

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v0

    add-int/2addr v0, v6

    add-int/2addr v0, v2

    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-eqz v1, :cond_8

    if-ne v0, v5, :cond_7

    goto :goto_4

    :cond_7
    :try_start_0
    invoke-virtual {v1, v0}, Landroid/view/View;->setBottom(I)V

    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1, v5}, Landroid/view/View;->setBottom(I)V

    goto :goto_5

    :catchall_0
    move-exception p1

    invoke-virtual {v1, v5}, Landroid/view/View;->setBottom(I)V

    throw p1

    :cond_8
    :goto_4
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    goto :goto_5

    :cond_9
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :goto_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-eq v1, v3, :cond_b

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 v1, 0x3

    if-ne p1, v1, :cond_a

    goto :goto_6

    :cond_a
    return v0

    :cond_b
    :goto_6
    iput-boolean v4, p0, Lxy;->e:Z

    return v0
.end method

.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, Lxy;->a:LS92;

    return-object v0
.end method

.method public final i()V
    .locals 10

    invoke-static {p0}, Lxy;->k(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    iget-wide v2, p0, Lxy;->c:D

    double-to-float v2, v2

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v2, v3

    float-to-double v2, v2

    double-to-int v2, v2

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_1

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-nez v3, :cond_2

    :goto_1
    return-void

    :cond_2
    int-to-float v4, v2

    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationY(F)V

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    iget-wide v6, p0, Lxy;->b:D

    iget-wide v8, p0, Lxy;->c:D

    add-double/2addr v6, v8

    double-to-float v6, v6

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v6, v7

    float-to-double v6, v6

    double-to-int v6, v6

    invoke-virtual {v0, v3, v4, v5, v6}, Landroid/view/View;->setPadding(IIII)V

    iget v3, p0, Lxy;->d:I

    sub-int v3, v2, v3

    if-eqz v3, :cond_3

    invoke-virtual {v0, v1, v3}, Landroid/view/View;->scrollBy(II)V

    :cond_3
    iput v2, p0, Lxy;->d:I

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 0

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    invoke-virtual {p0}, Lxy;->i()V

    return-void
.end method

.method public final setApplyWorkaroundForContentInsetHitTestBug(Z)V
    .locals 0

    return-void
.end method

.method public final setContentInsetBottom(D)V
    .locals 0

    iput-wide p1, p0, Lxy;->b:D

    invoke-virtual {p0}, Lxy;->i()V

    return-void
.end method

.method public final setContentInsetTop(D)V
    .locals 0

    iput-wide p1, p0, Lxy;->c:D

    invoke-virtual {p0}, Lxy;->i()V

    return-void
.end method
