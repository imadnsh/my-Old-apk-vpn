.class public final LRT;
.super LQp;
.source "SourceFile"


# instance fields
.field public final a:LDM1;

.field public final b:Landroid/view/View;

.field public c:F

.field public d:F

.field public e:F

.field public final f:Landroid/animation/ValueAnimator;


# direct methods
.method public constructor <init>(LDM1;LQT;F)V
    .locals 2

    const-string v0, "viewToAnimate"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRT;->a:LDM1;

    iput-object p2, p0, LRT;->b:Landroid/view/View;

    invoke-virtual {p1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result p2

    invoke-virtual {p0, p2}, LRT;->c(I)F

    move-result p2

    iput p2, p0, LRT;->c:F

    invoke-virtual {p1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result p2

    const/4 v0, 0x1

    add-int/2addr p2, v0

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p1

    iget-object p1, p1, LMT1;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    sub-int/2addr p1, v0

    const/4 v1, 0x0

    invoke-static {p2, v1, p1}, Lfk0;->r(III)I

    move-result p1

    invoke-virtual {p0, p1}, LRT;->c(I)F

    move-result p1

    iput p1, p0, LRT;->d:F

    iget p2, p0, LRT;->c:F

    sub-float/2addr p1, p2

    iput p1, p0, LRT;->e:F

    const/4 p1, 0x2

    new-array p1, p1, [F

    const/4 p2, 0x0

    aput p2, p1, v1

    aput p3, p1, v0

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    const-wide/16 p2, 0x1

    invoke-virtual {p1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance p2, LXP;

    invoke-direct {p2, p0, v0}, LXP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iput-object p1, p0, LRT;->f:Landroid/animation/ValueAnimator;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;F)V
    .locals 1

    iget p1, p0, LRT;->c:F

    cmpg-float v0, p1, p2

    if-gez v0, :cond_0

    iget v0, p0, LRT;->d:F

    cmpg-float v0, p2, v0

    if-gez v0, :cond_0

    sub-float/2addr p2, p1

    iget p1, p0, LRT;->e:F

    div-float/2addr p2, p1

    iget-object p1, p0, LRT;->f:Landroid/animation/ValueAnimator;

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setCurrentFraction(F)V

    :cond_0
    return-void
.end method

.method public final b(ILandroid/view/View;)V
    .locals 1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_0

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, LRT;->a:LDM1;

    invoke-virtual {p1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result v0

    invoke-virtual {p0, v0}, LRT;->c(I)F

    move-result v0

    iput v0, p0, LRT;->c:F

    invoke-virtual {p1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result v0

    add-int/2addr v0, p2

    invoke-virtual {p1}, LDM1;->getSheetDetents()LMT1;

    move-result-object p1

    iget-object p1, p1, LMT1;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    sub-int/2addr p1, p2

    const/4 p2, 0x0

    invoke-static {v0, p2, p1}, Lfk0;->r(III)I

    move-result p1

    invoke-virtual {p0, p1}, LRT;->c(I)F

    move-result p1

    iput p1, p0, LRT;->d:F

    iget p2, p0, LRT;->c:F

    sub-float/2addr p1, p2

    iput p1, p0, LRT;->e:F

    return-void
.end method

.method public final c(I)F
    .locals 9

    iget-object v0, p0, LRT;->a:LDM1;

    invoke-virtual {v0}, LDM1;->getSheetDetents()LMT1;

    move-result-object v1

    iget-object v1, v1, LMT1;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, -0x1

    const/high16 v4, -0x40800000    # -1.0f

    const/4 v5, 0x1

    if-eq v1, v5, :cond_9

    const/4 v6, 0x0

    const/4 v7, 0x2

    if-eq v1, v7, :cond_5

    const/4 v8, 0x3

    if-eq v1, v8, :cond_0

    return v4

    :cond_0
    if-eq p1, v3, :cond_4

    if-eqz p1, :cond_3

    if-eq p1, v5, :cond_2

    if-eq p1, v7, :cond_1

    return v4

    :cond_1
    return v2

    :cond_2
    invoke-virtual {v0}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->G:F

    return p1

    :cond_3
    return v6

    :cond_4
    return v4

    :cond_5
    if-eq p1, v3, :cond_8

    if-eqz p1, :cond_7

    if-eq p1, v5, :cond_6

    return v4

    :cond_6
    return v2

    :cond_7
    return v6

    :cond_8
    return v4

    :cond_9
    if-eq p1, v3, :cond_b

    if-eqz p1, :cond_a

    return v4

    :cond_a
    return v2

    :cond_b
    return v4
.end method
