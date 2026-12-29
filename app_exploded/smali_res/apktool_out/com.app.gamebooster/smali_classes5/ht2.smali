.class public final Lht2;
.super LK8;
.source "SourceFile"

# interfaces
.implements Lx3;


# static fields
.field public static final U:Landroid/view/animation/AccelerateInterpolator;

.field public static final V:Landroid/view/animation/DecelerateInterpolator;


# instance fields
.field public A:LNM;

.field public B:Landroidx/appcompat/widget/ActionBarContextView;

.field public final C:Landroid/view/View;

.field public D:Z

.field public E:Lgt2;

.field public F:Lgt2;

.field public G:LbA2;

.field public H:Z

.field public final I:Ljava/util/ArrayList;

.field public J:I

.field public K:Z

.field public L:Z

.field public M:Z

.field public N:Z

.field public O:LLo2;

.field public P:Z

.field public Q:Z

.field public final R:Lft2;

.field public final S:Lft2;

.field public final T:LzX1;

.field public w:Landroid/content/Context;

.field public x:Landroid/content/Context;

.field public y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

.field public z:Landroidx/appcompat/widget/ActionBarContainer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    sput-object v0, Lht2;->U:Landroid/view/animation/AccelerateInterpolator;

    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    sput-object v0, Lht2;->V:Landroid/view/animation/DecelerateInterpolator;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lht2;->I:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lht2;->J:I

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lht2;->K:Z

    .line 6
    iput-boolean v0, p0, Lht2;->N:Z

    .line 7
    new-instance v0, Lft2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lft2;-><init>(Lht2;I)V

    iput-object v0, p0, Lht2;->R:Lft2;

    .line 8
    new-instance v0, Lft2;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lft2;-><init>(Lht2;I)V

    iput-object v0, p0, Lht2;->S:Lft2;

    .line 9
    new-instance v0, LzX1;

    invoke-direct {v0, p0}, LzX1;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lht2;->T:LzX1;

    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lht2;->H0(Landroid/view/View;)V

    if-nez p2, :cond_0

    const p2, 0x1020002

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lht2;->C:Landroid/view/View;

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/app/Dialog;)V
    .locals 2

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lht2;->I:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lht2;->J:I

    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lht2;->K:Z

    .line 19
    iput-boolean v0, p0, Lht2;->N:Z

    .line 20
    new-instance v0, Lft2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lft2;-><init>(Lht2;I)V

    iput-object v0, p0, Lht2;->R:Lft2;

    .line 21
    new-instance v0, Lft2;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lft2;-><init>(Lht2;I)V

    iput-object v0, p0, Lht2;->S:Lft2;

    .line 22
    new-instance v0, LzX1;

    invoke-direct {v0, p0}, LzX1;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lht2;->T:LzX1;

    .line 23
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lht2;->H0(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final E()I
    .locals 1

    iget-object v0, p0, Lht2;->A:LNM;

    check-cast v0, Lvc2;

    iget v0, v0, Lvc2;->b:I

    return v0
.end method

.method public final G0(Z)V
    .locals 9

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    iget-boolean v1, p0, Lht2;->M:Z

    if-nez v1, :cond_3

    const/4 v1, 0x1

    iput-boolean v1, p0, Lht2;->M:Z

    iget-object v2, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz v2, :cond_0

    invoke-virtual {v2, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setShowingForActionMode(Z)V

    :cond_0
    invoke-virtual {p0, v0}, Lht2;->J0(Z)V

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, Lht2;->M:Z

    if-eqz v1, :cond_3

    iput-boolean v0, p0, Lht2;->M:Z

    iget-object v1, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz v1, :cond_2

    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setShowingForActionMode(Z)V

    :cond_2
    invoke-virtual {p0, v0}, Lht2;->J0(Z)V

    :cond_3
    :goto_0
    iget-object v1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    move-result v1

    const/16 v2, 0x8

    const/4 v3, 0x4

    if-eqz v1, :cond_7

    const-wide/16 v4, 0xc8

    const-wide/16 v6, 0x64

    if-eqz p1, :cond_4

    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    iget-object v1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v1}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LKo2;->a(F)V

    invoke-virtual {v1, v6, v7}, LKo2;->c(J)V

    new-instance v2, Luc2;

    invoke-direct {v2, p1, v3}, Luc2;-><init>(Lvc2;I)V

    invoke-virtual {v1, v2}, LKo2;->d(LMo2;)V

    iget-object p1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v0, v4, v5}, Landroidx/appcompat/widget/ActionBarContextView;->i(IJ)LKo2;

    move-result-object p1

    goto :goto_1

    :cond_4
    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    iget-object v1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v1}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object v1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v1, v3}, LKo2;->a(F)V

    invoke-virtual {v1, v4, v5}, LKo2;->c(J)V

    new-instance v3, Luc2;

    invoke-direct {v3, p1, v0}, Luc2;-><init>(Lvc2;I)V

    invoke-virtual {v1, v3}, LKo2;->d(LMo2;)V

    iget-object p1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v2, v6, v7}, Landroidx/appcompat/widget/ActionBarContextView;->i(IJ)LKo2;

    move-result-object p1

    move-object v8, v1

    move-object v1, p1

    move-object p1, v8

    :goto_1
    new-instance v0, LLo2;

    invoke-direct {v0}, LLo2;-><init>()V

    iget-object v2, v0, LLo2;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, v1, LKo2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->getDuration()J

    move-result-wide v3

    goto :goto_2

    :cond_5
    const-wide/16 v3, 0x0

    :goto_2
    iget-object v1, p1, LKo2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v3, v4}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    :cond_6
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LLo2;->b()V

    return-void

    :cond_7
    if-eqz p1, :cond_8

    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    iget-object p1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    return-void

    :cond_8
    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    iget-object p1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v2}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    return-void
.end method

.method public final H0(Landroid/view/View;)V
    .locals 6

    const v0, 0x7f0a0137

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;

    iput-object v0, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setActionBarVisibilityCallback(Lx3;)V

    :cond_0
    const v0, 0x7f0a0041

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, LNM;

    if-eqz v1, :cond_1

    check-cast v0, LNM;

    goto :goto_0

    :cond_1
    instance-of v1, v0, Landroidx/appcompat/widget/Toolbar;

    if-eqz v1, :cond_8

    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getWrapper()LNM;

    move-result-object v0

    :goto_0
    iput-object v0, p0, Lht2;->A:LNM;

    const v0, 0x7f0a004a

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/ActionBarContextView;

    iput-object v0, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    const v0, 0x7f0a0043

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/ActionBarContainer;

    iput-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    iget-object v0, p0, Lht2;->A:LNM;

    if-eqz v0, :cond_7

    iget-object v1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v1, :cond_7

    if-eqz p1, :cond_7

    check-cast v0, Lvc2;

    iget-object p1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lht2;->w:Landroid/content/Context;

    iget-object v0, p0, Lht2;->A:LNM;

    check-cast v0, Lvc2;

    iget v0, v0, Lvc2;->b:I

    and-int/lit8 v0, v0, 0x4

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    move v0, v2

    :goto_1
    if-eqz v0, :cond_3

    iput-boolean v1, p0, Lht2;->D:Z

    :cond_3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v3

    iget v3, v3, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/16 v4, 0xe

    iget-object v0, p0, Lht2;->A:LNM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x7f050000

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p1

    invoke-virtual {p0, p1}, Lht2;->I0(Z)V

    iget-object p1, p0, Lht2;->w:Landroid/content/Context;

    sget-object v0, Lcw1;->a:[I

    const v3, 0x7f040007

    const/4 v5, 0x0

    invoke-virtual {p1, v5, v0, v3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1, v4, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    iget-boolean v3, v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;->g:Z

    if-eqz v3, :cond_4

    iput-boolean v1, p0, Lht2;->Q:Z

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    goto :goto_2

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    :goto_2
    const/16 v0, 0xc

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    if-eqz v0, :cond_6

    int-to-float v0, v0

    iget-object v1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v1, v0}, Lpn2;->k(Landroid/view/View;F)V

    :cond_6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-class v0, Lht2;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " can only be used with a compatible window decor layout"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_9
    const-string v0, "null"

    :goto_3
    const-string v1, "Can\'t make a decor toolbar out of "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final I0(Z)V
    .locals 1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTabContainer(LmO1;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTabContainer(LmO1;)V

    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    iget-object p1, p0, Lht2;->A:LNM;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Lht2;->A:LNM;

    check-cast p1, Lvc2;

    iget-object p1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/Toolbar;->setCollapsible(Z)V

    iget-object p1, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHasNonEmbeddedTabs(Z)V

    return-void
.end method

.method public final J0(Z)V
    .locals 11

    iget-boolean v0, p0, Lht2;->L:Z

    iget-boolean v1, p0, Lht2;->M:Z

    const-wide/16 v2, 0xfa

    const/4 v4, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    iget-object v6, p0, Lht2;->T:LzX1;

    iget-object v7, p0, Lht2;->C:Landroid/view/View;

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v1, :cond_0

    goto/16 :goto_0

    :cond_0
    if-eqz v0, :cond_c

    iget-boolean v0, p0, Lht2;->N:Z

    if-eqz v0, :cond_19

    iput-boolean v9, p0, Lht2;->N:Z

    iget-object v0, p0, Lht2;->O:LLo2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LLo2;->a()V

    :cond_1
    iget v0, p0, Lht2;->J:I

    iget-object v1, p0, Lht2;->R:Lft2;

    if-nez v0, :cond_b

    iget-boolean v0, p0, Lht2;->P:Z

    if-nez v0, :cond_2

    if-eqz p1, :cond_b

    :cond_2
    iget-object v0, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0, v5}, Landroid/view/View;->setAlpha(F)V

    iget-object v0, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0, v8}, Landroidx/appcompat/widget/ActionBarContainer;->setTransitioning(Z)V

    new-instance v0, LLo2;

    invoke-direct {v0}, LLo2;-><init>()V

    iget-object v5, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    move-result v5

    neg-int v5, v5

    int-to-float v5, v5

    if-eqz p1, :cond_3

    filled-new-array {v9, v9}, [I

    move-result-object p1

    iget-object v9, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v9, p1}, Landroid/view/View;->getLocationInWindow([I)V

    aget p1, p1, v8

    int-to-float p1, p1

    sub-float/2addr v5, p1

    :cond_3
    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-static {p1}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object p1

    invoke-virtual {p1, v5}, LKo2;->e(F)V

    iget-object v9, p1, LKo2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/view/View;

    if-eqz v9, :cond_5

    if-eqz v6, :cond_4

    new-instance v4, LJe;

    invoke-direct {v4, v8, v6, v9}, LJe;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    :cond_4
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    invoke-virtual {v6, v4}, Landroid/view/ViewPropertyAnimator;->setUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)Landroid/view/ViewPropertyAnimator;

    :cond_5
    iget-boolean v4, v0, LLo2;->e:Z

    iget-object v6, v0, LLo2;->a:Ljava/util/ArrayList;

    if-nez v4, :cond_6

    invoke-virtual {v6, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    iget-boolean p1, p0, Lht2;->K:Z

    if-eqz p1, :cond_7

    if-eqz v7, :cond_7

    invoke-static {v7}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object p1

    invoke-virtual {p1, v5}, LKo2;->e(F)V

    iget-boolean v4, v0, LLo2;->e:Z

    if-nez v4, :cond_7

    invoke-virtual {v6, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    iget-boolean p1, v0, LLo2;->e:Z

    if-nez p1, :cond_8

    sget-object v4, Lht2;->U:Landroid/view/animation/AccelerateInterpolator;

    iput-object v4, v0, LLo2;->c:Landroid/view/animation/Interpolator;

    :cond_8
    if-nez p1, :cond_9

    iput-wide v2, v0, LLo2;->b:J

    :cond_9
    if-nez p1, :cond_a

    iput-object v1, v0, LLo2;->d:LMo2;

    :cond_a
    iput-object v0, p0, Lht2;->O:LLo2;

    invoke-virtual {v0}, LLo2;->b()V

    return-void

    :cond_b
    invoke-virtual {v1}, Lft2;->c()V

    return-void

    :cond_c
    :goto_0
    iget-boolean v0, p0, Lht2;->N:Z

    if-nez v0, :cond_19

    iput-boolean v8, p0, Lht2;->N:Z

    iget-object v0, p0, Lht2;->O:LLo2;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, LLo2;->a()V

    :cond_d
    iget-object v0, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0, v9}, Landroidx/appcompat/widget/ActionBarContainer;->setVisibility(I)V

    iget v0, p0, Lht2;->J:I

    iget-object v1, p0, Lht2;->S:Lft2;

    const/4 v10, 0x0

    if-nez v0, :cond_17

    iget-boolean v0, p0, Lht2;->P:Z

    if-nez v0, :cond_e

    if-eqz p1, :cond_17

    :cond_e
    iget-object v0, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0, v10}, Landroid/view/View;->setTranslationY(F)V

    iget-object v0, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    neg-int v0, v0

    int-to-float v0, v0

    if-eqz p1, :cond_f

    filled-new-array {v9, v9}, [I

    move-result-object p1

    iget-object v5, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v5, p1}, Landroid/view/View;->getLocationInWindow([I)V

    aget p1, p1, v8

    int-to-float p1, p1

    sub-float/2addr v0, p1

    :cond_f
    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    new-instance p1, LLo2;

    invoke-direct {p1}, LLo2;-><init>()V

    iget-object v5, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-static {v5}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object v5

    invoke-virtual {v5, v10}, LKo2;->e(F)V

    iget-object v9, v5, LKo2;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/view/View;

    if-eqz v9, :cond_11

    if-eqz v6, :cond_10

    new-instance v4, LJe;

    invoke-direct {v4, v8, v6, v9}, LJe;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    :cond_10
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    invoke-virtual {v6, v4}, Landroid/view/ViewPropertyAnimator;->setUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)Landroid/view/ViewPropertyAnimator;

    :cond_11
    iget-boolean v4, p1, LLo2;->e:Z

    iget-object v6, p1, LLo2;->a:Ljava/util/ArrayList;

    if-nez v4, :cond_12

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    iget-boolean v4, p0, Lht2;->K:Z

    if-eqz v4, :cond_13

    if-eqz v7, :cond_13

    invoke-virtual {v7, v0}, Landroid/view/View;->setTranslationY(F)V

    invoke-static {v7}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object v0

    invoke-virtual {v0, v10}, LKo2;->e(F)V

    iget-boolean v4, p1, LLo2;->e:Z

    if-nez v4, :cond_13

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    iget-boolean v0, p1, LLo2;->e:Z

    if-nez v0, :cond_14

    sget-object v4, Lht2;->V:Landroid/view/animation/DecelerateInterpolator;

    iput-object v4, p1, LLo2;->c:Landroid/view/animation/Interpolator;

    :cond_14
    if-nez v0, :cond_15

    iput-wide v2, p1, LLo2;->b:J

    :cond_15
    if-nez v0, :cond_16

    iput-object v1, p1, LLo2;->d:LMo2;

    :cond_16
    iput-object p1, p0, Lht2;->O:LLo2;

    invoke-virtual {p1}, LLo2;->b()V

    goto :goto_1

    :cond_17
    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1, v5}, Landroid/view/View;->setAlpha(F)V

    iget-object p1, p0, Lht2;->z:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1, v10}, Landroid/view/View;->setTranslationY(F)V

    iget-boolean p1, p0, Lht2;->K:Z

    if-eqz p1, :cond_18

    if-eqz v7, :cond_18

    invoke-virtual {v7, v10}, Landroid/view/View;->setTranslationY(F)V

    :cond_18
    invoke-virtual {v1}, Lft2;->c()V

    :goto_1
    iget-object p1, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz p1, :cond_19

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lnn2;->c(Landroid/view/View;)V

    :cond_19
    return-void
.end method

.method public final O()Landroid/content/Context;
    .locals 4

    iget-object v0, p0, Lht2;->x:Landroid/content/Context;

    if-nez v0, :cond_1

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    iget-object v1, p0, Lht2;->w:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f04000c

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    if-eqz v0, :cond_0

    new-instance v1, Landroid/view/ContextThemeWrapper;

    iget-object v2, p0, Lht2;->w:Landroid/content/Context;

    invoke-direct {v1, v2, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    iput-object v1, p0, Lht2;->x:Landroid/content/Context;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lht2;->w:Landroid/content/Context;

    iput-object v0, p0, Lht2;->x:Landroid/content/Context;

    :cond_1
    :goto_0
    iget-object v0, p0, Lht2;->x:Landroid/content/Context;

    return-object v0
.end method

.method public final Y()V
    .locals 2

    iget-object v0, p0, Lht2;->w:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x7f050000

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v0

    invoke-virtual {p0, v0}, Lht2;->I0(Z)V

    return-void
.end method

.method public final a0(ILandroid/view/KeyEvent;)Z
    .locals 4

    iget-object v0, p0, Lht2;->E:Lgt2;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v0, Lgt2;->e:LpZ0;

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result v2

    invoke-static {v2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    invoke-virtual {v0, v3}, LpZ0;->setQwertyMode(Z)V

    invoke-virtual {v0, p1, p2, v1}, LpZ0;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result p1

    return p1

    :cond_2
    :goto_1
    return v1
.end method

.method public final l0(Z)V
    .locals 1

    iget-boolean v0, p0, Lht2;->D:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lht2;->m0(Z)V

    :cond_0
    return-void
.end method

.method public final m0(Z)V
    .locals 4

    const/4 v0, 0x4

    if-eqz p1, :cond_0

    move p1, v0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, Lht2;->A:LNM;

    check-cast v1, Lvc2;

    iget v2, v1, Lvc2;->b:I

    const/4 v3, 0x1

    iput-boolean v3, p0, Lht2;->D:Z

    and-int/2addr p1, v0

    and-int/lit8 v0, v2, -0x5

    or-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lvc2;->a(I)V

    return-void
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    iget-object v0, p0, Lht2;->A:LNM;

    check-cast v0, Lvc2;

    iput-object p1, v0, Lvc2;->f:Landroid/graphics/drawable/Drawable;

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget v2, v0, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x4

    if-eqz v2, :cond_1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, v0, Lvc2;->o:Landroid/graphics/drawable/Drawable;

    :goto_0
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final r0(Z)V
    .locals 0

    iput-boolean p1, p0, Lht2;->P:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lht2;->O:LLo2;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LLo2;->a()V

    :cond_0
    return-void
.end method

.method public final t0(Ljava/lang/CharSequence;)V
    .locals 3

    iget-object v0, p0, Lht2;->A:LNM;

    check-cast v0, Lvc2;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lvc2;->g:Z

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iput-object p1, v0, Lvc2;->h:Ljava/lang/CharSequence;

    iget v2, v0, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_0

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean v0, v0, Lvc2;->g:Z

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lxn2;->r(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final v0(Ljava/lang/CharSequence;)V
    .locals 3

    iget-object v0, p0, Lht2;->A:LNM;

    check-cast v0, Lvc2;

    iget-boolean v1, v0, Lvc2;->g:Z

    if-nez v1, :cond_0

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iput-object p1, v0, Lvc2;->h:Ljava/lang/CharSequence;

    iget v2, v0, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_0

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean v0, v0, Lvc2;->g:Z

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lxn2;->r(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final w()Z
    .locals 2

    iget-object v0, p0, Lht2;->A:LNM;

    if-eqz v0, :cond_2

    move-object v1, v0

    check-cast v1, Lvc2;

    iget-object v1, v1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, v1, Landroidx/appcompat/widget/Toolbar;->M:Loc2;

    if-eqz v1, :cond_2

    iget-object v1, v1, Loc2;->b:LvZ0;

    if-eqz v1, :cond_2

    check-cast v0, Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->M:Loc2;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Loc2;->b:LvZ0;

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvZ0;->collapseActionView()Z

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final y0(LbA2;)LO3;
    .locals 2

    iget-object v0, p0, Lht2;->E:Lgt2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lgt2;->b()V

    :cond_0
    iget-object v0, p0, Lht2;->y:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    iget-object v0, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->e()V

    new-instance v0, Lgt2;

    iget-object v1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, p0, v1, p1}, Lgt2;-><init>(Lht2;Landroid/content/Context;LbA2;)V

    iget-object p1, v0, Lgt2;->e:LpZ0;

    invoke-virtual {p1}, LpZ0;->w()V

    :try_start_0
    iget-object v1, v0, Lgt2;->f:LbA2;

    iget-object v1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LRQ1;

    invoke-virtual {v1, v0, p1}, LRQ1;->r(LO3;Landroid/view/Menu;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, LpZ0;->v()V

    if-eqz v1, :cond_1

    iput-object v0, p0, Lht2;->E:Lgt2;

    invoke-virtual {v0}, Lgt2;->k()V

    iget-object p1, p0, Lht2;->B:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->c(LO3;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lht2;->G0(Z)V

    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1

    :catchall_0
    move-exception v0

    invoke-virtual {p1}, LpZ0;->v()V

    throw v0
.end method

.method public final z(Z)V
    .locals 1

    iget-boolean v0, p0, Lht2;->H:Z

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, p0, Lht2;->H:Z

    iget-object p1, p0, Lht2;->I:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-gtz v0, :cond_1

    :goto_0
    return-void

    :cond_1
    const/4 v0, 0x0

    invoke-static {v0, p1}, Lt92;->h(ILjava/util/ArrayList;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method
