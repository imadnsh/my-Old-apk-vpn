.class public final LDM1;
.super Ly50;
.source "SourceFile"

# interfaces
.implements LJM1;
.implements Lsd0;


# instance fields
.field public A:Z

.field public B:Z

.field public C:LNM1;

.field public D:Ljava/lang/String;

.field public E:Ljava/lang/Boolean;

.field public F:Ljava/lang/Boolean;

.field public G:Z

.field public final e:LS92;

.field public f:Z

.field public g:LSM1;

.field public h:LHM1;

.field public i:LyM1;

.field public j:Z

.field public k:LBM1;

.field public l:LzM1;

.field public m:LAM1;

.field public n:Ljava/lang/Integer;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/Boolean;

.field public q:Z

.field public r:Z

.field public s:F

.field public t:Z

.field public u:LMT1;

.field public v:I

.field public w:I

.field public x:Z

.field public y:F

.field public z:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 3

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LDM1;->e:LS92;

    sget-object p1, LBM1;->a:LBM1;

    iput-object p1, p0, LDM1;->k:LBM1;

    sget-object p1, LzM1;->b:LzM1;

    iput-object p1, p0, LDM1;->l:LzM1;

    sget-object p1, LAM1;->a:LAM1;

    iput-object p1, p0, LDM1;->m:LAM1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LDM1;->t:Z

    new-instance v0, LMT1;

    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, LMT1;-><init>(Ljava/util/List;)V

    iput-object v0, p0, LDM1;->u:LMT1;

    const/4 v0, -0x1

    iput v0, p0, LDM1;->v:I

    iput-boolean p1, p0, LDM1;->x:Z

    const/high16 v0, 0x41c00000    # 24.0f

    iput v0, p0, LDM1;->y:F

    iput-boolean p1, p0, LDM1;->A:Z

    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Landroid/view/WindowManager$LayoutParams;-><init>(I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iput-boolean p1, p0, LDM1;->G:Z

    return-void
.end method

.method public static b(Landroid/view/ViewGroup;)V
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    move v2, v0

    :goto_1
    if-eqz v2, :cond_4

    add-int/lit8 v2, v1, 0x1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    instance-of v3, v1, LcN1;

    if-eqz v3, :cond_1

    move-object v3, v1

    check-cast v3, LcN1;

    invoke-virtual {v3}, LcN1;->getToolbar()LTI;

    move-result-object v3

    invoke-static {v3}, LDM1;->b(Landroid/view/ViewGroup;)V

    :cond_1
    instance-of v3, v1, Landroid/view/ViewGroup;

    if-eqz v3, :cond_2

    check-cast v1, Landroid/view/ViewGroup;

    invoke-static {v1}, LDM1;->b(Landroid/view/ViewGroup;)V

    :cond_2
    move v1, v2

    goto :goto_0

    :cond_3
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p0

    :cond_4
    return-void
.end method

.method public static c(Landroid/view/ViewGroup;)Z
    .locals 5

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    instance-of v4, v3, Landroid/webkit/WebView;

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_1

    check-cast v3, Landroid/view/ViewGroup;

    invoke-static {v3}, LDM1;->c(Landroid/view/ViewGroup;)Z

    move-result v3

    if-eqz v3, :cond_1

    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return v1
.end method


# virtual methods
.method public final d(Z)V
    .locals 2

    invoke-static {p0}, LCg2;->s0(LDM1;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LDM1;->h:LHM1;

    instance-of v0, v0, LWM1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LCg2;->c0(LDM1;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_1
    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Ly50;->a(III)V

    :cond_2
    iget-object p1, p0, LDM1;->C:LNM1;

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    iget-object v0, p0, LDM1;->h:LHM1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p1, v0}, LNM1;->m(I)V

    :cond_3
    :goto_0
    return-void
.end method

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final dispatchSaveInstanceState(Landroid/util/SparseArray;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final e()V
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    move-result v3

    float-to-int v3, v3

    add-int/2addr v2, v3

    invoke-virtual {p0, v0, v1, v2}, Ly50;->a(III)V

    return-void
.end method

.method public final f(FI)I
    .locals 1

    invoke-virtual {p0}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, LaN1;

    iget-object v0, v0, LaN1;->r:LKT1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LKT1;->e()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-float v0, v0

    add-float/2addr v0, p1

    float-to-int p1, v0

    if-le p2, p1, :cond_0

    return p1

    :cond_0
    return p2
.end method

.method public final g(Landroid/view/ViewGroup;)V
    .locals 5

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    instance-of v3, p1, Li42;

    if-eqz v3, :cond_0

    instance-of v3, v2, Landroid/widget/ImageView;

    if-eqz v3, :cond_0

    new-instance v3, Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    goto :goto_1

    :cond_0
    if-eqz v2, :cond_1

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    :cond_1
    :goto_1
    instance-of v3, v2, LcN1;

    if-eqz v3, :cond_2

    move-object v3, v2

    check-cast v3, LcN1;

    invoke-virtual {v3}, LcN1;->getToolbar()LTI;

    move-result-object v3

    invoke-virtual {p0, v3}, LDM1;->g(Landroid/view/ViewGroup;)V

    :cond_2
    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_3

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {p0, v2}, LDM1;->g(Landroid/view/ViewGroup;)V

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    return-void
.end method

.method public final getActivityState()LyM1;
    .locals 1

    iget-object v0, p0, LDM1;->i:LyM1;

    return-object v0
.end method

.method public getAssociatedFragment()Landroidx/fragment/app/o;
    .locals 1

    invoke-virtual {p0}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v0

    return-object v0
.end method

.method public final getContainer()LHM1;
    .locals 1

    iget-object v0, p0, LDM1;->h:LHM1;

    return-object v0
.end method

.method public final getContentWrapper()LKM1;
    .locals 4

    new-instance v0, Li1;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Li1;-><init>(Ljava/lang/Object;I)V

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Landroid/view/View;

    instance-of v3, v3, LKM1;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    instance-of v0, v1, LKM1;

    if-eqz v0, :cond_2

    check-cast v1, LKM1;

    return-object v1

    :cond_2
    return-object v2
.end method

.method public final getFooter()LNM1;
    .locals 1

    iget-object v0, p0, LDM1;->C:LNM1;

    return-object v0
.end method

.method public final getFragment()Landroidx/fragment/app/o;
    .locals 1

    iget-object v0, p0, LDM1;->g:LSM1;

    if-eqz v0, :cond_0

    check-cast v0, LRM1;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getFragmentWrapper()LSM1;
    .locals 1

    iget-object v0, p0, LDM1;->g:LSM1;

    return-object v0
.end method

.method public final getHeaderConfig()LcN1;
    .locals 4

    new-instance v0, Li1;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Li1;-><init>(Ljava/lang/Object;I)V

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Landroid/view/View;

    instance-of v3, v3, LcN1;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    instance-of v0, v1, LcN1;

    if-eqz v0, :cond_2

    check-cast v1, LcN1;

    return-object v1

    :cond_2
    return-object v2
.end method

.method public final getInsetsApplied()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->f:Z

    return v0
.end method

.method public final getNativeBackButtonDismissalEnabled()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->G:Z

    return v0
.end method

.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, LDM1;->e:LS92;

    return-object v0
.end method

.method public final getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;
    .locals 2

    iget-object v0, p0, LDM1;->e:LS92;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    return-object v0
.end method

.method public final getReplaceAnimation()LzM1;
    .locals 1

    iget-object v0, p0, LDM1;->l:LzM1;

    return-object v0
.end method

.method public final getScreenId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LDM1;->o:Ljava/lang/String;

    return-object v0
.end method

.method public final getScreenOrientation()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LDM1;->n:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "LDM1;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, LPF;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LPF;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LPF;->a:LMF;

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    instance-of v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v1, :cond_2

    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    return-object v0

    :cond_2
    return-object v2
.end method

.method public final getSheetClosesOnTouchOutside()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->x:Z

    return v0
.end method

.method public final getSheetCornerRadius()F
    .locals 1

    iget v0, p0, LDM1;->s:F

    return v0
.end method

.method public final getSheetDefaultResizeAnimationEnabled()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->A:Z

    return v0
.end method

.method public final getSheetDetents()LMT1;
    .locals 1

    iget-object v0, p0, LDM1;->u:LMT1;

    return-object v0
.end method

.method public final getSheetElevation()F
    .locals 1

    iget v0, p0, LDM1;->y:F

    return v0
.end method

.method public final getSheetExpandsWhenScrolledToEdge()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->t:Z

    return v0
.end method

.method public final getSheetInitialDetentIndex()I
    .locals 1

    iget v0, p0, LDM1;->w:I

    return v0
.end method

.method public final getSheetLargestUndimmedDetentIndex()I
    .locals 1

    iget v0, p0, LDM1;->v:I

    return v0
.end method

.method public final getSheetShouldOverflowTopInset()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->z:Z

    return v0
.end method

.method public final getShouldTriggerPostponedTransitionAfterLayout()Z
    .locals 1

    iget-boolean v0, p0, LDM1;->B:Z

    return v0
.end method

.method public final getStackAnimation()LAM1;
    .locals 1

    iget-object v0, p0, LDM1;->m:LAM1;

    return-object v0
.end method

.method public final getStackPresentation()LBM1;
    .locals 1

    iget-object v0, p0, LDM1;->k:LBM1;

    return-object v0
.end method

.method public final getStatusBarStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LDM1;->D:Ljava/lang/String;

    return-object v0
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LDM1;->f:Z

    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-static {p0}, LCg2;->s0(LDM1;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, LaN1;

    iget-object v0, v0, LaN1;->r:LKT1;

    if-eqz v0, :cond_0

    sget-object v1, LYw0;->a:LYw0;

    sget-object v1, LYw0;->b:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    if-eqz p1, :cond_4

    iget-object p1, p0, LDM1;->h:LHM1;

    instance-of p1, p1, LWM1;

    if-eqz p1, :cond_4

    invoke-static {p0}, LCg2;->s0(LDM1;)Z

    move-result p1

    if-nez p1, :cond_4

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    iget-boolean p1, p0, LDM1;->f:Z

    if-nez p1, :cond_3

    invoke-virtual {p0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-boolean p1, p1, LcN1;->i:Z

    if-nez p1, :cond_3

    invoke-virtual {p0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-boolean p1, p1, LcN1;->j:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LDM1;->e:LS92;

    iget-object p1, p1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_2

    sget-object p2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object p1

    if-nez p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/16 p2, 0x287

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, p2}, LMt2;->g(I)LSw0;

    move-result-object p1

    iget p1, p1, LSw0;->b:I

    :goto_1
    sub-int/2addr p5, p1

    add-int/2addr p3, p1

    invoke-virtual {p0, p4, p5, p3}, Ly50;->a(III)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "[RNScreens] DecorView is required for applying inset correction, but was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    invoke-virtual {p0, p4, p5, p3}, Ly50;->a(III)V

    :cond_4
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p0}, LCg2;->s0(LDM1;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final setActivityState(LyM1;)V
    .locals 2

    const-string v0, "activityState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LDM1;->i:LyM1;

    if-ne p1, v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, LDM1;->h:LHM1;

    instance-of v1, v1, LWM1;

    if-eqz v1, :cond_2

    if-eqz v0, :cond_2

    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] activityState can only progress in NativeStack"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iput-object p1, p0, LDM1;->i:LyM1;

    iget-object p1, p0, LDM1;->h:LHM1;

    if-eqz p1, :cond_3

    const/4 v0, 0x1

    iput-boolean v0, p1, LHM1;->d:Z

    invoke-virtual {p1}, LHM1;->g()V

    :cond_3
    :goto_1
    return-void
.end method

.method public final setBeingRemoved(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->q:Z

    return-void
.end method

.method public final setContainer(LHM1;)V
    .locals 0

    iput-object p1, p0, LDM1;->h:LHM1;

    return-void
.end method

.method public final setFooter(LNM1;)V
    .locals 3

    if-nez p1, :cond_0

    iget-object v0, p0, LDM1;->C:LNM1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, LDM1;->C:LNM1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean v2, v1, LNM1;->f:Z

    if-eqz v2, :cond_1

    iget-object v2, v1, LNM1;->g:LIT1;

    iget-object v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Z:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    iput-boolean v0, v1, LNM1;->f:Z

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p0}, LDM1;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, LNM1;->n(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    :cond_1
    :goto_0
    iput-object p1, p0, LDM1;->C:LNM1;

    return-void
.end method

.method public final setFragmentWrapper(LSM1;)V
    .locals 0

    iput-object p1, p0, LDM1;->g:LSM1;

    return-void
.end method

.method public final setGestureEnabled(Z)V
    .locals 0

    return-void
.end method

.method public final setInsetsApplied(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->f:Z

    return-void
.end method

.method public final setLayerType(ILandroid/graphics/Paint;)V
    .locals 0

    return-void
.end method

.method public final setNativeBackButtonDismissalEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->G:Z

    return-void
.end method

.method public final setNavigationBarHidden(Ljava/lang/Boolean;)V
    .locals 1

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LK8;->v:Z

    :cond_0
    iput-object p1, p0, LDM1;->F:Ljava/lang/Boolean;

    iget-object p1, p0, LDM1;->g:LSM1;

    if-eqz p1, :cond_1

    check-cast p1, LRM1;

    invoke-virtual {p1}, LRM1;->l()Landroid/app/Activity;

    move-result-object p1

    invoke-static {p0, p1}, LK8;->p0(LDM1;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final setReplaceAnimation(LzM1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LDM1;->l:LzM1;

    return-void
.end method

.method public final setScreenId(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LDM1;->o:Ljava/lang/String;

    return-void
.end method

.method public final setScreenOrientation(Ljava/lang/String;)V
    .locals 3

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LDM1;->n:Ljava/lang/Integer;

    return-void

    :cond_0
    const/4 v0, 0x1

    sput-boolean v0, LK8;->t:Z

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "landscape_right"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :sswitch_1
    const-string v0, "landscape_left"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/16 v0, 0x8

    goto :goto_1

    :sswitch_2
    const-string v1, "portrait_up"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :sswitch_3
    const-string v0, "landscape"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v0, 0x6

    goto :goto_1

    :sswitch_4
    const-string v0, "portrait"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    const/4 v0, 0x7

    goto :goto_1

    :sswitch_5
    const-string v0, "all"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_0

    :cond_5
    const/16 v0, 0xa

    goto :goto_1

    :sswitch_6
    const-string v0, "portrait_down"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    :goto_0
    move v0, v2

    goto :goto_1

    :cond_6
    const/16 v0, 0x9

    :cond_7
    :goto_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, LDM1;->n:Ljava/lang/Integer;

    iget-object p1, p0, LDM1;->g:LSM1;

    if-eqz p1, :cond_a

    check-cast p1, LRM1;

    invoke-virtual {p1}, LRM1;->l()Landroid/app/Activity;

    move-result-object p1

    if-nez p1, :cond_8

    goto :goto_2

    :cond_8
    sget-object v0, LCM1;->a:LCM1;

    invoke-static {p0, v0}, LK8;->C(LDM1;LCM1;)LDM1;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, LDM1;->getScreenOrientation()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v2

    :cond_9
    invoke-virtual {p1, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    :cond_a
    :goto_2
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x70f1d53a -> :sswitch_6
        0x179a1 -> :sswitch_5
        0x2b77bb9b -> :sswitch_4
        0x5545f2bb -> :sswitch_3
        0x62724dbf -> :sswitch_2
        0x6728e30b -> :sswitch_1
        0x7e49df98 -> :sswitch_0
    .end sparse-switch
.end method

.method public final setSheetClosesOnTouchOutside(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->x:Z

    return-void
.end method

.method public final setSheetCornerRadius(F)V
    .locals 1

    iget v0, p0, LDM1;->s:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, LDM1;->s:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LDM1;->r:Z

    return-void
.end method

.method public final setSheetDefaultResizeAnimationEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->A:Z

    return-void
.end method

.method public final setSheetDetents(LMT1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LDM1;->u:LMT1;

    return-void
.end method

.method public final setSheetElevation(F)V
    .locals 0

    iput p1, p0, LDM1;->y:F

    return-void
.end method

.method public final setSheetExpandsWhenScrolledToEdge(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->t:Z

    return-void
.end method

.method public final setSheetGrabberVisible(Z)V
    .locals 0

    return-void
.end method

.method public final setSheetInitialDetentIndex(I)V
    .locals 0

    iput p1, p0, LDM1;->w:I

    return-void
.end method

.method public final setSheetLargestUndimmedDetentIndex(I)V
    .locals 0

    iput p1, p0, LDM1;->v:I

    return-void
.end method

.method public final setSheetShouldOverflowTopInset(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->z:Z

    return-void
.end method

.method public final setShouldTriggerPostponedTransitionAfterLayout(Z)V
    .locals 0

    iput-boolean p1, p0, LDM1;->B:Z

    return-void
.end method

.method public final setStackAnimation(LAM1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LDM1;->m:LAM1;

    return-void
.end method

.method public final setStackPresentation(LBM1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LDM1;->k:LBM1;

    return-void
.end method

.method public final setStatusBarAnimated(Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, LDM1;->p:Ljava/lang/Boolean;

    return-void
.end method

.method public final setStatusBarHidden(Ljava/lang/Boolean;)V
    .locals 1

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LK8;->u:Z

    :cond_0
    iput-object p1, p0, LDM1;->E:Ljava/lang/Boolean;

    iget-object p1, p0, LDM1;->g:LSM1;

    if-eqz p1, :cond_1

    check-cast p1, LRM1;

    invoke-virtual {p1}, LRM1;->l()Landroid/app/Activity;

    move-result-object p1

    invoke-static {p0, p1}, LK8;->n0(LDM1;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final setStatusBarStyle(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LK8;->u:Z

    :cond_0
    iput-object p1, p0, LDM1;->D:Ljava/lang/String;

    iget-object p1, p0, LDM1;->g:LSM1;

    if-eqz p1, :cond_1

    check-cast p1, LRM1;

    invoke-virtual {p1}, LRM1;->l()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {p1}, LRM1;->m()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    invoke-static {p0, v0, p1}, LK8;->s0(LDM1;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_1
    return-void
.end method

.method public final setTransitioning(Z)V
    .locals 3

    iget-boolean v0, p0, LDM1;->j:Z

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, p0, LDM1;->j:Z

    invoke-static {p0}, LDM1;->c(Landroid/view/ViewGroup;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getLayerType()I

    move-result v2

    if-eq v2, v1, :cond_1

    :goto_0
    return-void

    :cond_1
    if-eqz p1, :cond_2

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    const/4 p1, 0x0

    invoke-super {p0, v1, p1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    return-void
.end method
