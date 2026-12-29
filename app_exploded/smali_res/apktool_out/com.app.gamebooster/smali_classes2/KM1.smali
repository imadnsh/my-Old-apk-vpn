.class public final LKM1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public a:LJM1;


# virtual methods
.method public final getDelegate$react_native_screens_release()LJM1;
    .locals 1

    iget-object v0, p0, LKM1;->a:LJM1;

    return-object v0
.end method

.method public final onLayout(ZIIII)V
    .locals 2

    iget-object p1, p0, LKM1;->a:LJM1;

    if-eqz p1, :cond_5

    check-cast p1, LDM1;

    sub-int/2addr p5, p3

    invoke-virtual {p1}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p2

    invoke-static {p1}, LCg2;->s0(LDM1;)Z

    move-result p3

    if-eqz p3, :cond_5

    invoke-static {p1}, LCg2;->c0(LDM1;)Z

    move-result p3

    if-eqz p3, :cond_5

    if-eqz p2, :cond_5

    iget p3, p2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    const/4 p4, 0x1

    if-nez p3, :cond_0

    move v0, p4

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq p3, p5, :cond_5

    if-eqz v0, :cond_1

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    const/4 p5, 0x0

    invoke-static {p2, p3, p4, p5}, LeM;->u0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;ZLjava/lang/Boolean;)V

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    return-void

    :cond_1
    iget-boolean p4, p1, LDM1;->A:Z

    if-eqz p4, :cond_4

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result p4

    invoke-virtual {p1, p4, p3}, LDM1;->f(FI)I

    move-result p3

    invoke-virtual {p1, p4, p5}, LDM1;->f(FI)I

    move-result p5

    sub-int p3, p5, p3

    int-to-float p3, p3

    const/4 v0, 0x0

    cmpg-float v1, p3, v0

    if-nez v1, :cond_2

    goto/16 :goto_1

    :cond_2
    cmpl-float v0, p3, v0

    if-lez v0, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result v0

    add-float/2addr v0, p3

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p3

    new-instance p4, LhB;

    const/16 v0, 0x8

    invoke-direct {p4, p2, p5, p1, v0}, LhB;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    invoke-virtual {p3, p4}, Landroid/view/ViewPropertyAnimator;->withStartAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p2

    new-instance p3, Lq61;

    const/4 p4, 0x1

    invoke-direct {p3, p1, p4}, Lq61;-><init>(LDM1;I)V

    invoke-virtual {p2, p3}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void

    :cond_3
    sub-float p3, p4, p3

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, p3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p3

    new-instance v0, LAe;

    const/16 v1, 0xc

    invoke-direct {v0, p2, p5, v1}, LAe;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {p3, v0}, Landroid/view/ViewPropertyAnimator;->withStartAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p2

    new-instance p3, LxM1;

    invoke-direct {p3, p1, p5, p4}, LxM1;-><init>(LDM1;IF)V

    invoke-virtual {p2, p3}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void

    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result p3

    invoke-virtual {p1, p3, p5}, LDM1;->f(FI)I

    move-result p3

    iput p3, p2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result p4

    sub-int/2addr p4, p3

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result p5

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v0

    invoke-virtual {p1, p2, p4, p5, v0}, Landroid/view/View;->layout(IIII)V

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    invoke-interface {p2}, Landroid/view/ViewParent;->requestLayout()V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p4

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result p5

    float-to-int p5, p5

    add-int/2addr p4, p5

    invoke-virtual {p1, p2, p3, p4}, Ly50;->a(III)V

    :cond_5
    :goto_1
    return-void
.end method

.method public final setDelegate$react_native_screens_release(LJM1;)V
    .locals 0

    iput-object p1, p0, LKM1;->a:LJM1;

    return-void
.end method
