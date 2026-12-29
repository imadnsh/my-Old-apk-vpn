.class public final LmN1;
.super Landroidx/coordinatorlayout/widget/CoordinatorLayout;
.source "SourceFile"

# interfaces
.implements LuB1;


# instance fields
.field public final x:LaN1;

.field public final y:LTT;

.field public final z:LPI0;


# direct methods
.method public constructor <init>(Landroid/content/Context;LaN1;)V
    .locals 2

    new-instance v0, LTT;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LTT;-><init>(I)V

    const/4 v1, 0x0

    invoke-direct {p0, p1, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object p2, p0, LmN1;->x:LaN1;

    iput-object v0, p0, LmN1;->y:LTT;

    new-instance p1, LPI0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LPI0;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LmN1;->z:LPI0;

    return-void
.end method


# virtual methods
.method public final clearFocus()V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-super {p0}, Landroid/view/View;->clearFocus()V

    :cond_0
    return-void
.end method

.method public final getFragment$react_native_screens_release()LaN1;
    .locals 1

    iget-object v0, p0, LmN1;->x:LaN1;

    return-object v0
.end method

.method public getPointerEvents()LOp1;
    .locals 1

    iget-object v0, p0, LmN1;->y:LTT;

    iget-object v0, v0, LTT;->b:Ljava/lang/Object;

    check-cast v0, LOp1;

    return-object v0
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    const-string v0, "onApplyWindowInsets(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->onLayout(ZIIII)V

    move p2, p1

    move-object p1, p0

    iget-object p3, p1, LmN1;->x:LaN1;

    invoke-virtual {p3}, LRM1;->getScreen()LDM1;

    move-result-object p4

    invoke-static {p4}, LCg2;->s0(LDM1;)Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-virtual {p3}, LRM1;->getScreen()LDM1;

    move-result-object p3

    invoke-virtual {p3, p2}, LDM1;->d(Z)V

    :cond_0
    return-void
.end method

.method public final startAnimation(Landroid/view/animation/Animation;)V
    .locals 4

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lc42;

    iget-object v1, p0, LmN1;->x:LaN1;

    invoke-direct {v0, v1}, Lc42;-><init>(LRM1;)V

    invoke-virtual {p1}, Landroid/view/animation/Animation;->getDuration()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    instance-of v2, p1, Landroid/view/animation/AnimationSet;

    iget-object v3, p0, LmN1;->z:LPI0;

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->isRemoving()Z

    move-result v1

    if-nez v1, :cond_0

    check-cast p1, Landroid/view/animation/AnimationSet;

    invoke-virtual {p1, v0}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {p1, v3}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-super {p0, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void

    :cond_0
    new-instance v1, Landroid/view/animation/AnimationSet;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    invoke-virtual {v1, p1}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v1, v0}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v1, v3}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-super {p0, v1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method
