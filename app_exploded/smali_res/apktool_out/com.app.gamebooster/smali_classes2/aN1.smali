.class public final LaN1;
.super LRM1;
.source "SourceFile"

# interfaces
.implements LbN1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "LaN1;",
        "LRM1;",
        "LbN1;",
        "<init>",
        "()V",
        "react-native-screens_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public h:LhI;

.field public i:Landroidx/appcompat/widget/Toolbar;

.field public j:Z

.field public k:Z

.field public l:LTp;

.field public m:Landroid/view/View;

.field public n:LwI;

.field public o:LjV0;

.field public p:LmN1;

.field public q:LST;

.field public r:LKT1;

.field public s:LKe;

.field public t:LQt2;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, LRM1;-><init>()V

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()Z
    .locals 2

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    iget-object v0, v0, LDM1;->k:LBM1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public final b()V
    .locals 1

    invoke-super {p0}, LRM1;->b()V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LcN1;->d()V

    :cond_0
    return-void
.end method

.method public final n()Z
    .locals 2

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    instance-of v1, v0, LWM1;

    if-eqz v1, :cond_2

    check-cast v0, LWM1;

    invoke-virtual {v0}, LWM1;->getRootScreen()LDM1;

    move-result-object v0

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    move-result-object v0

    instance-of v1, v0, LaN1;

    if-eqz v1, :cond_0

    check-cast v0, LaN1;

    invoke-virtual {v0}, LaN1;->n()Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStackFragment added into a non-stack container"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final o()V
    .locals 2

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    instance-of v1, v0, LWM1;

    if-eqz v1, :cond_0

    check-cast v0, LWM1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LWM1;->i:Ljava/util/HashSet;

    invoke-virtual {v1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x1

    iput-boolean v1, v0, LHM1;->d:Z

    invoke-virtual {v0}, LHM1;->g()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStackFragment added into a non-stack container"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onCreateAnimation(IZI)Landroid/view/animation/Animation;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onCreateAnimator(IZI)Landroid/animation/Animator;
    .locals 9

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-static {p1}, LCg2;->s0(LDM1;)Z

    move-result p1

    const/4 p3, 0x0

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    const/4 p1, 0x5

    const/4 v0, 0x2

    const/4 v1, 0x0

    const-string v2, "screen"

    const/4 v3, 0x1

    const/4 v4, 0x0

    const-string v5, "coordinatorLayout"

    if-eqz p2, :cond_4

    invoke-virtual {p0}, LaN1;->s()LKT1;

    move-result-object p2

    invoke-virtual {p0, v4}, LaN1;->r(Z)LST;

    move-result-object v6

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v7

    iget-object v8, p0, LaN1;->p:LmN1;

    if-eqz v8, :cond_3

    invoke-static {v7, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/animation/AnimatorSet;

    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    iget v5, v6, LST;->b:F

    new-array v0, v0, [F

    aput v1, v0, v4

    aput v5, v0, v3

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    new-instance v5, LXP;

    invoke-direct {v5, v6, p1}, LXP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance p1, LjV0;

    const/16 v5, 0x1d

    invoke-direct {p1, p2, v5}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v5, Lg50;

    new-instance v6, LNL1;

    const/16 v7, 0x16

    invoke-direct {v6, v7}, LNL1;-><init>(I)V

    invoke-direct {v5, p1, v6}, Lg50;-><init>(LjV0;LNL1;)V

    iget-object p1, p2, LKT1;->a:LDM1;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v6

    int-to-float v6, v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {v6, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v5, v1}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v1

    new-instance v5, LHT1;

    invoke-direct {v5, p2, v4}, LHT1;-><init>(LKT1;I)V

    invoke-virtual {v1, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v2, v1}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    move-result-object v1

    invoke-virtual {p1}, LDM1;->getSheetInitialDetentIndex()I

    move-result v4

    invoke-virtual {p1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result p1

    if-le v4, p1, :cond_1

    move-object p3, v1

    :cond_1
    if-eqz p3, :cond_2

    invoke-virtual {p3, v0}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    :cond_2
    invoke-virtual {p2, v2, v3, p0}, LKT1;->a(Landroid/animation/AnimatorSet;ZLaN1;)V

    return-object v2

    :cond_3
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw p3

    :cond_4
    invoke-virtual {p0}, LaN1;->s()LKT1;

    move-result-object p2

    invoke-virtual {p0, v4}, LaN1;->r(Z)LST;

    move-result-object v6

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v7

    iget-object v8, p0, LaN1;->p:LmN1;

    if-eqz v8, :cond_5

    invoke-static {v7, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Landroid/animation/AnimatorSet;

    invoke-direct {p3}, Landroid/animation/AnimatorSet;-><init>()V

    iget-object v2, v6, LST;->a:LQT;

    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    move-result v2

    new-array v5, v0, [F

    aput v2, v5, v4

    aput v1, v5, v3

    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v2

    new-instance v5, LXP;

    invoke-direct {v5, v6, p1}, LXP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v8}, Landroid/view/View;->getBottom()I

    move-result p1

    iget-object v5, p2, LKT1;->a:LDM1;

    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    move-result v6

    sub-int/2addr p1, v6

    int-to-float p1, p1

    invoke-virtual {v5}, Landroid/view/View;->getTranslationY()F

    move-result v5

    sub-float/2addr p1, v5

    new-array v0, v0, [F

    aput v1, v0, v4

    aput p1, v0, v3

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance v0, LHT1;

    invoke-direct {v0, p2, v3}, LHT1;-><init>(LKT1;I)V

    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p3, v2}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    invoke-virtual {p2, p3, v4, p0}, LKT1;->a(Landroid/animation/AnimatorSet;ZLaN1;)V

    return-object p3

    :cond_5
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw p3
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    const-string v0, "menu"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inflater"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LaN1;->t(Landroid/view/Menu;)V

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "inflater"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LmN1;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "requireContext(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2, v0}, LmN1;-><init>(Landroid/content/Context;LaN1;)V

    iput-object v1, v0, LaN1;->p:LmN1;

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    new-instance v2, LPF;

    const/4 v3, -0x1

    invoke-direct {v2, v3, v3}, LPF;-><init>(II)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-static {v3}, LCg2;->s0(LDM1;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    new-instance v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-direct {v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;-><init>()V

    goto :goto_0

    :cond_0
    iget-boolean v3, v0, LaN1;->k:Z

    if-eqz v3, :cond_1

    move-object v3, v4

    goto :goto_0

    :cond_1
    new-instance v3, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;

    invoke-direct {v3}, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;-><init>()V

    :goto_0
    invoke-virtual {v2, v3}, LPF;->b(LMF;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, v0, LaN1;->p:LmN1;

    const-string v2, "coordinatorLayout"

    if-eqz v1, :cond_19

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-static {v3}, Lbv2;->J(Landroid/view/View;)V

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-static {v1}, LCg2;->s0(LDM1;)Z

    move-result v1

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-nez v1, :cond_6

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v7, LhI;

    invoke-direct {v7, v1}, LOe;-><init>(Landroid/content/Context;)V

    invoke-virtual {v7, v6}, Landroid/view/View;->setBackgroundColor(I)V

    new-instance v1, LNe;

    invoke-direct {v1}, LNe;-><init>()V

    invoke-virtual {v7, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_2
    move-object v7, v4

    :goto_1
    iput-object v7, v0, LaN1;->h:LhI;

    iget-object v1, v0, LaN1;->p:LmN1;

    if-eqz v1, :cond_5

    invoke-virtual {v1, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-boolean v1, v0, LaN1;->j:Z

    if-eqz v1, :cond_3

    iget-object v1, v0, LaN1;->h:LhI;

    if-eqz v1, :cond_3

    invoke-virtual {v1, v5}, LOe;->setTargetElevation(F)V

    :cond_3
    iget-object v1, v0, LaN1;->i:Landroidx/appcompat/widget/Toolbar;

    if-eqz v1, :cond_4

    iget-object v5, v0, LaN1;->h:LhI;

    if-eqz v5, :cond_4

    invoke-static {v1}, Lbv2;->J(Landroid/view/View;)V

    invoke-virtual {v5, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_4
    invoke-virtual {v0, v3}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    goto/16 :goto_9

    :cond_5
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v4

    :cond_6
    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setClipToOutline(Z)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1}, LDM1;->getSheetCornerRadius()F

    move-result v7

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    invoke-static {v7, v5}, Ljava/lang/Math;->max(FF)F

    move-result v7

    new-instance v8, LUJ1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v9, LUJ1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v10, Lw;

    invoke-direct {v10, v5}, Lw;-><init>(F)V

    new-instance v11, Lw;

    invoke-direct {v11, v5}, Lw;-><init>(F)V

    new-instance v12, LeZ;

    invoke-direct {v12, v6}, LeZ;-><init>(I)V

    new-instance v13, LeZ;

    invoke-direct {v13, v6}, LeZ;-><init>(I)V

    new-instance v14, LeZ;

    invoke-direct {v14, v6}, LeZ;-><init>(I)V

    new-instance v15, LeZ;

    invoke-direct {v15, v6}, LeZ;-><init>(I)V

    invoke-static {v6}, LZI;->p(I)LUv2;

    move-result-object v5

    invoke-static {v5}, LCS1;->b(LUv2;)V

    move/from16 p2, v6

    new-instance v6, Lw;

    invoke-direct {v6, v7}, Lw;-><init>(F)V

    invoke-static/range {p2 .. p2}, LZI;->p(I)LUv2;

    move-result-object v3

    invoke-static {v3}, LCS1;->b(LUv2;)V

    new-instance v4, Lw;

    invoke-direct {v4, v7}, Lw;-><init>(F)V

    new-instance v7, LDS1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iput-object v5, v7, LDS1;->a:LUv2;

    iput-object v3, v7, LDS1;->b:LUv2;

    iput-object v8, v7, LDS1;->c:LUv2;

    iput-object v9, v7, LDS1;->d:LUv2;

    iput-object v6, v7, LDS1;->e:LCG;

    iput-object v4, v7, LDS1;->f:LCG;

    iput-object v10, v7, LDS1;->g:LCG;

    iput-object v11, v7, LDS1;->h:LCG;

    iput-object v12, v7, LDS1;->i:LeZ;

    iput-object v13, v7, LDS1;->j:LeZ;

    iput-object v14, v7, LDS1;->k:LeZ;

    iput-object v15, v7, LDS1;->l:LeZ;

    new-instance v3, LRW0;

    invoke-direct {v3, v7}, LRW0;-><init>(LDS1;)V

    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    instance-of v5, v4, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v5, :cond_7

    check-cast v4, Landroid/graphics/drawable/ColorDrawable;

    goto :goto_2

    :cond_7
    const/4 v4, 0x0

    :goto_2
    if-eqz v4, :cond_8

    invoke-virtual {v4}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_4

    :cond_8
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    instance-of v5, v4, LRW0;

    if-eqz v5, :cond_9

    check-cast v4, LRW0;

    goto :goto_3

    :cond_9
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_a

    iget-object v4, v4, LRW0;->b:LPW0;

    iget-object v4, v4, LPW0;->e:Landroid/content/res/ColorStateList;

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_4

    :cond_a
    const/4 v4, 0x0

    :goto_4
    if-eqz v4, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual {v1}, LDM1;->getContentWrapper()LKM1;

    move-result-object v4

    if-nez v4, :cond_c

    const/4 v4, 0x0

    goto :goto_5

    :cond_c
    invoke-static {v4}, LGa2;->E(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object v4

    :goto_5
    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_6

    :cond_d
    move/from16 v4, p2

    :goto_6
    invoke-virtual {v3, v4}, LRW0;->setTint(I)V

    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, LDM1;->getSheetElevation()F

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/View;->setElevation(F)V

    invoke-virtual {v0}, LaN1;->s()LKT1;

    move-result-object v1

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v4, 0x6

    const/4 v5, 0x0

    invoke-static {v1, v3, v5, v4}, LKT1;->b(LKT1;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;LZI;I)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LaN1;->r(Z)LST;

    move-result-object v3

    iget v4, v3, LST;->b:F

    iget-object v5, v3, LST;->a:LQT;

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v6

    iget-object v7, v0, LaN1;->p:LmN1;

    if-eqz v7, :cond_18

    const-string v8, "screen"

    invoke-static {v6, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v9, p2

    invoke-virtual {v7, v5, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    invoke-virtual {v6}, LDM1;->getSheetInitialDetentIndex()I

    move-result v7

    invoke-virtual {v6}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result v6

    if-le v7, v6, :cond_e

    invoke-virtual {v5, v4}, Landroid/view/View;->setAlpha(F)V

    goto :goto_7

    :cond_e
    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Landroid/view/View;->setAlpha(F)V

    :goto_7
    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v6

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v7

    invoke-virtual {v7}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, LRT;

    invoke-direct {v8, v6, v5, v4}, LRT;-><init>(LDM1;LQT;F)V

    iput-object v8, v3, LST;->c:LRT;

    invoke-virtual {v7, v8}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t(LQp;)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v3

    const/16 v4, 0x1e

    if-nez v3, :cond_12

    new-instance v3, LTp;

    const/4 v9, 0x0

    invoke-direct {v3, v9}, LTp;-><init>(I)V

    iput-object v3, v0, LaN1;->l:LTp;

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v5

    invoke-virtual {v5}, LDM1;->getContainer()LHM1;

    move-result-object v5

    if-eqz v5, :cond_11

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v6, v4, :cond_f

    new-instance v6, LXM1;

    invoke-direct {v6, v5, v0}, LXM1;-><init>(LHM1;LaN1;)V

    invoke-virtual {v5, v6}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    goto :goto_8

    :cond_f
    iget-object v5, v0, LaN1;->s:LKe;

    if-nez v5, :cond_10

    new-instance v5, LKe;

    invoke-direct {v5}, LKe;-><init>()V

    iput-object v5, v0, LaN1;->s:LKe;

    :cond_10
    iget-object v5, v0, LaN1;->s:LKe;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v6, LFb;

    const/4 v7, 0x5

    invoke-direct {v6, v0, v7}, LFb;-><init>(Ljava/lang/Object;I)V

    iget-object v5, v5, LKe;->b:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_11
    :goto_8
    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v5

    invoke-virtual {v5}, LDM1;->getContainer()LHM1;

    move-result-object v5

    if-eqz v5, :cond_12

    new-instance v6, LYM1;

    invoke-direct {v6, v3, v0}, LYM1;-><init>(LTp;LaN1;)V

    invoke-virtual {v5, v6}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_12
    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, LDM1;->getContainer()LHM1;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v0, LaN1;->p:LmN1;

    if-eqz v5, :cond_17

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v6

    const/high16 v7, 0x40000000    # 2.0f

    invoke-static {v6, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v6

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v8

    invoke-static {v8, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v7

    invoke-virtual {v5, v6, v7}, Landroid/view/View;->measure(II)V

    iget-object v5, v0, LaN1;->p:LmN1;

    if-eqz v5, :cond_16

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    const/4 v9, 0x0

    invoke-virtual {v5, v9, v9, v6, v3}, Landroid/view/View;->layout(IIII)V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ge v3, v4, :cond_14

    iget-object v3, v0, LaN1;->s:LKe;

    if-nez v3, :cond_13

    new-instance v3, LKe;

    invoke-direct {v3}, LKe;-><init>()V

    iput-object v3, v0, LaN1;->s:LKe;

    :cond_13
    iget-object v3, v0, LaN1;->s:LKe;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v4, LFb;

    const/4 v5, 0x4

    invoke-direct {v4, v1, v5}, LFb;-><init>(Ljava/lang/Object;I)V

    iget-object v5, v3, LKe;->b:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v4

    sget-object v5, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v4, v3}, Lpn2;->m(Landroid/view/View;LLd1;)V

    :cond_14
    new-instance v3, LZM1;

    invoke-direct {v3, v1, v0}, LZM1;-><init>(LKT1;LaN1;)V

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-static {v1, v3}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    :goto_9
    iget-object v1, v0, LaN1;->p:LmN1;

    if-eqz v1, :cond_15

    return-object v1

    :cond_15
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    const/16 v16, 0x0

    throw v16

    :cond_16
    const/16 v16, 0x0

    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v16

    :cond_17
    const/16 v16, 0x0

    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v16

    :cond_18
    const/16 v16, 0x0

    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v16

    :cond_19
    move-object/from16 v16, v4

    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v16
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 2

    const-string v0, "menu"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    iget-object v0, v0, LDM1;->k:LBM1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v0, v0, LcN1;->i:Z

    if-nez v0, :cond_1

    :goto_0
    invoke-virtual {p0, p1}, LaN1;->t(Landroid/view/Menu;)V

    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    return-void
.end method

.method public final onStart()V
    .locals 1

    iget-object v0, p0, LaN1;->m:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/o;->onStart()V

    return-void
.end method

.method public final onStop()V
    .locals 3

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    if-eqz v0, :cond_3

    const-string v1, "android.software.leanback"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    instance-of v2, v0, Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    goto :goto_0

    :cond_2
    move-object v0, v1

    :goto_1
    iput-object v0, p0, LaN1;->m:Landroid/view/View;

    :cond_3
    invoke-super {p0}, Landroidx/fragment/app/o;->onStop()V

    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    return-void
.end method

.method public final p()V
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/o;->isRemoving()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->isDetached()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getReactContext()LS92;

    move-result-object v0

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v0, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v2, Lr52;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0x10

    invoke-direct {v2, v1, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    return-void
.end method

.method public final q(LQt2;)V
    .locals 10

    iget-object v0, p0, LaN1;->t:LQt2;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, LaN1;->t:LQt2;

    invoke-virtual {p0}, LaN1;->s()LKT1;

    move-result-object p1

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, p1, LKT1;->a:LDM1;

    invoke-virtual {p1}, LKT1;->e()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_d

    invoke-static {v1}, LCg2;->c0(LDM1;)Z

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-ne v3, v4, :cond_2

    invoke-virtual {v1}, LDM1;->getContentWrapper()LKM1;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    move-result v7

    if-nez v7, :cond_3

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v7

    if-gtz v7, :cond_3

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v3

    if-lez v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v6, v5

    goto :goto_0

    :cond_2
    if-nez v3, :cond_c

    invoke-virtual {v1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v3

    iget-object v3, v3, LMT1;->a:Ljava/util/List;

    invoke-static {v3}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v6

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-double v8, v3

    mul-double/2addr v6, v8

    double-to-int v3, v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :cond_3
    :goto_0
    invoke-virtual {v1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v3

    iget-object v3, v3, LMT1;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const/4 v7, 0x3

    if-ne v3, v7, :cond_4

    invoke-virtual {v1}, LDM1;->getSheetDetents()LMT1;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget p1, p1, LKT1;->e:I

    invoke-virtual {v1}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v1

    invoke-virtual {v3, v2, p1, v1}, LMT1;->a(IIZ)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :cond_4
    move-object p1, v5

    :goto_1
    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    :cond_5
    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->F(I)V

    :cond_6
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-virtual {p1}, LDM1;->getContainer()LHM1;

    move-result-object p1

    if-eqz p1, :cond_a

    iget-object v0, p0, LaN1;->p:LmN1;

    const-string v1, "coordinatorLayout"

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/view/View;->forceLayout()V

    iget-object v0, p0, LaN1;->p:LmN1;

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {v2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v6

    invoke-static {v6, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroid/view/View;->measure(II)V

    iget-object v0, p0, LaN1;->p:LmN1;

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v2, v1, p1}, Landroid/view/View;->layout(IIII)V

    goto :goto_2

    :cond_7
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_8
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_9
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_a
    :goto_2
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-virtual {p1, v4}, LDM1;->d(Z)V

    iget-object p1, p0, LaN1;->l:LTp;

    if-eqz p1, :cond_b

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    const-string v1, "screen"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-boolean v4, p1, LTp;->c:Z

    invoke-virtual {p1, v0}, LTp;->a(LDM1;)V

    return-void

    :cond_b
    const-string p1, "sheetTransitionCoordinator"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_c
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Failed to find window height during bottom sheet behaviour configuration"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final r(Z)LST;
    .locals 2

    iget-object v0, p0, LaN1;->q:LST;

    if-eqz v0, :cond_0

    if-eqz p1, :cond_2

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-virtual {p1}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p1

    iget-object v0, v0, LST;->c:LRT;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    iget-object p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Z:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_1
    new-instance p1, LST;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getReactContext()LS92;

    move-result-object v0

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-direct {p1, v0, v1}, LST;-><init>(LS92;LDM1;)V

    iput-object p1, p0, LaN1;->q:LST;

    :cond_2
    iget-object p1, p0, LaN1;->q:LST;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method

.method public final s()LKT1;
    .locals 2

    iget-object v0, p0, LaN1;->r:LKT1;

    if-nez v0, :cond_0

    new-instance v0, LKT1;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-direct {v0, v1}, LKT1;-><init>(LDM1;)V

    iput-object v0, p0, LaN1;->r:LKT1;

    :cond_0
    iget-object v0, p0, LaN1;->r:LKT1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final t(Landroid/view/Menu;)V
    .locals 5

    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LcN1;->getConfigSubviewsCount()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    if-eqz v0, :cond_3

    if-lez v2, :cond_3

    :goto_1
    if-ge v1, v2, :cond_3

    iget-object v3, v0, LcN1;->g:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "get(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LhN1;

    invoke-virtual {v3}, LhN1;->getType()LgN1;

    move-result-object v3

    sget-object v4, LgN1;->e:LgN1;

    if-ne v3, v4, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, LaN1;->n:LwI;

    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    new-instance v1, LwI;

    invoke-direct {v1, v0, p0}, LwI;-><init>(Landroid/content/Context;LaN1;)V

    iput-object v1, p0, LaN1;->n:LwI;

    iget-object v0, p0, LaN1;->o:LjV0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    const-string v0, ""

    invoke-interface {p1, v0}, Landroid/view/Menu;->add(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object p1

    const/4 v0, 0x2

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    iget-object v0, p0, LaN1;->n:LwI;

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    return-void

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method
