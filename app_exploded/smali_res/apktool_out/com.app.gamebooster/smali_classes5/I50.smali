.class public final LI50;
.super LLp2;
.source "SourceFile"


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, LLp2;-><init>()V

    iput p1, p0, LLp2;->G:I

    return-void
.end method

.method public static T(Lne2;F)F
    .locals 1

    if-eqz p0, :cond_0

    iget-object p0, p0, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:fade:transitionAlpha"

    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Float;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    return p0

    :cond_0
    return p1
.end method


# virtual methods
.method public final Q(Landroid/view/ViewGroup;Landroid/view/View;Lne2;Lne2;)Landroid/animation/ObjectAnimator;
    .locals 0

    sget-object p1, Lgp2;->a:Llp2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    invoke-static {p3, p1}, LI50;->T(Lne2;F)F

    move-result p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p0, p2, p1, p3}, LI50;->S(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    move-result-object p1

    return-object p1
.end method

.method public final R(Landroid/view/ViewGroup;Landroid/view/View;Lne2;Lne2;)Landroid/animation/ObjectAnimator;
    .locals 2

    sget-object p1, Lgp2;->a:Llp2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p3, v0}, LI50;->T(Lne2;F)F

    move-result p3

    const/4 v1, 0x0

    invoke-virtual {p0, p2, p3, v1}, LI50;->S(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    move-result-object p3

    if-nez p3, :cond_0

    invoke-static {p4, v0}, LI50;->T(Lne2;F)F

    move-result p4

    invoke-virtual {p1, p2, p4}, Lkp2;->b(Landroid/view/View;F)V

    :cond_0
    return-object p3
.end method

.method public final S(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;
    .locals 2

    cmpl-float v0, p2, p3

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    sget-object v0, Lgp2;->a:Llp2;

    invoke-virtual {v0, p1, p2}, Lkp2;->b(Landroid/view/View;F)V

    sget-object p2, Lgp2;->b:Liv;

    const/4 v0, 0x1

    new-array v0, v0, [F

    const/4 v1, 0x0

    aput p3, v0, v1

    invoke-static {p1, p2, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object p2

    new-instance p3, LH50;

    invoke-direct {p3, p1}, LH50;-><init>(Landroid/view/View;)V

    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {p0}, Lce2;->p()Lce2;

    move-result-object p1

    invoke-virtual {p1, p3}, Lce2;->a(Lae2;)V

    return-object p2
.end method

.method public final g(Lne2;)V
    .locals 2

    invoke-static {p1}, LLp2;->O(Lne2;)V

    iget-object v0, p1, Lne2;->b:Landroid/view/View;

    const v1, 0x7f0a0348

    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    if-nez v1, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, Lgp2;->a:Llp2;

    invoke-virtual {v1, v0}, Lkp2;->a(Landroid/view/View;)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    :cond_1
    :goto_0
    iget-object p1, p1, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:fade:transitionAlpha"

    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final u()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
