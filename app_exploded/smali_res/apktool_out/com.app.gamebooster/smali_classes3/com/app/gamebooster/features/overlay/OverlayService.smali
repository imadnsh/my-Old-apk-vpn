.class public final Lcom/app/gamebooster/features/overlay/OverlayService;
.super LeO0;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\t\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0008\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/app/gamebooster/features/overlay/OverlayService;",
        "LeO0;",
        "<init>",
        "()V",
        "tj1",
        "LXi1;",
        "uiState",
        "Le40;",
        "presentation",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic t:I


# instance fields
.field public b:Landroid/view/WindowManager;

.field public c:Landroid/view/ViewGroup;

.field public d:Landroid/view/WindowManager$LayoutParams;

.field public final e:LIu;

.field public f:Landroidx/compose/ui/platform/ComposeView;

.field public g:Landroid/view/WindowManager$LayoutParams;

.field public h:Landroidx/compose/ui/platform/ComposeView;

.field public i:Landroid/view/WindowManager$LayoutParams;

.field public final j:Lg02;

.field public final k:Lwj1;

.field public final l:Lv42;

.field public final m:Lgz2;

.field public n:Z

.field public o:Z

.field public p:Ljava/lang/String;

.field public final q:Landroid/os/Handler;

.field public final r:Lsj1;

.field public final s:Luj1;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, LeO0;-><init>()V

    new-instance v0, LIu;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LIu;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->e:LIu;

    const/4 v0, 0x0

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v0

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->j:Lg02;

    new-instance v0, Lwj1;

    invoke-direct {v0}, Lwj1;-><init>()V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->k:Lwj1;

    new-instance v0, LR71;

    invoke-direct {v0, v1}, LR71;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->l:Lv42;

    new-instance v0, Lgz2;

    const/16 v1, 0x1b

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lgz2;-><init>(IB)V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    const-string v0, ""

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->p:Ljava/lang/String;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    new-instance v0, Lsj1;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lsj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->r:Lsj1;

    new-instance v0, Luj1;

    invoke-direct {v0, p0}, Luj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;)V

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->s:Luj1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto/16 :goto_2

    :cond_1
    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->d:Landroid/view/WindowManager$LayoutParams;

    if-nez v1, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v4

    if-eqz v3, :cond_d

    if-nez v4, :cond_3

    goto/16 :goto_2

    :cond_3
    iget-object v5, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v6, v5, Lgz2;->c:Ljava/lang/Object;

    check-cast v6, LuD1;

    iget-object v6, v6, LuD1;->a:Lg02;

    invoke-virtual {v6}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LXi1;

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->k()I

    move-result v7

    sub-int/2addr v7, v3

    const/4 v3, 0x0

    if-gez v7, :cond_4

    move v7, v3

    :cond_4
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1e

    const-string v10, "windowManager"

    if-lt v8, v9, :cond_6

    iget-object v8, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v8, :cond_5

    invoke-static {v8}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object v8

    invoke-static {v8}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v8

    goto :goto_1

    :cond_5
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_6
    iget-object v8, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v8, :cond_c

    invoke-interface {v8}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v8

    invoke-virtual {v8}, Landroid/view/Display;->getHeight()I

    move-result v8

    :goto_1
    sub-int/2addr v8, v4

    if-gez v8, :cond_7

    move v8, v3

    :cond_7
    iget v4, v6, LXi1;->h:I

    iget v9, v6, LXi1;->i:I

    invoke-static {v4, v3, v7}, Lfk0;->r(III)I

    move-result v4

    invoke-static {v9, v3, v8}, Lfk0;->r(III)I

    move-result v3

    iget v6, v6, LXi1;->h:I

    if-ne v4, v6, :cond_8

    if-eq v3, v9, :cond_9

    :cond_8
    new-instance v6, LOi1;

    invoke-direct {v6, v4, v3}, LOi1;-><init>(II)V

    invoke-virtual {v5, v6}, Lgz2;->m(LRi1;)V

    :cond_9
    iget v5, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    if-ne v5, v4, :cond_a

    iget v5, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    if-eq v5, v3, :cond_d

    :cond_a
    iput v4, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    iput v3, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    iget-object v3, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v3, :cond_b

    invoke-interface {v3, v0, v1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void

    :cond_b
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_c
    invoke-static {v10}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_d
    :goto_2
    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->j:Lg02;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lg02;->j(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->h:Landroidx/compose/ui/platform/ComposeView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v2, :cond_0

    invoke-interface {v2, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->h:Landroidx/compose/ui/platform/ComposeView;

    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->i:Landroid/view/WindowManager$LayoutParams;

    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->e:LIu;

    invoke-virtual {v0, v2}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v2, :cond_0

    invoke-interface {v2, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->d:Landroid/view/WindowManager$LayoutParams;

    return-void
.end method

.method public final d()V
    .locals 3

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->f:Landroidx/compose/ui/platform/ComposeView;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v2, :cond_0

    invoke-interface {v2, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->f:Landroidx/compose/ui/platform/ComposeView;

    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->g:Landroid/view/WindowManager$LayoutParams;

    return-void
.end method

.method public final e()Ljj1;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->l:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljj1;

    return-object v0
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->r:Lsj1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->b()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->c()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->d()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    iget-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->o:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->o()V

    :cond_0
    return-void
.end method

.method public final g(LwB;)Landroidx/compose/ui/platform/ComposeView;
    .locals 2

    new-instance v0, Landroidx/compose/ui/platform/ComposeView;

    invoke-direct {v0, p0}, Landroidx/compose/ui/platform/ComposeView;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;)V

    sget-object v1, LZ81;->p:LZ81;

    invoke-virtual {v0, v1}, Lo0;->setViewCompositionStrategy(LAn2;)V

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->k:Lwj1;

    invoke-static {v0, v1}, LYo2;->g(Landroid/view/View;LXN0;)V

    invoke-static {v0, v1}, LZo2;->c(Landroid/view/View;LHL1;)V

    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Lkotlin/jvm/functions/Function2;)V

    return-object v0
.end method

.method public final h()V
    .locals 5

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->d:Landroid/view/WindowManager$LayoutParams;

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    instance-of v3, v0, Ltj1;

    if-eqz v3, :cond_3

    move-object v3, v0

    check-cast v3, Ltj1;

    goto :goto_1

    :cond_3
    move-object v3, v2

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->k()I

    move-result v4

    iput v4, v3, Ltj1;->a:I

    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    iget-object v3, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v3, :cond_5

    invoke-interface {v3, v0, v1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Lsj1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lsj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_5
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_6
    :goto_2
    return-void
.end method

.method public final i()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->r:Lsj1;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->j()V

    return-void
.end method

.method public final j()V
    .locals 4

    iget-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, LuD1;

    iget-object v1, v1, LuD1;->a:Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXi1;

    iget-object v1, v1, LXi1;->b:LUq0;

    sget-object v2, LUq0;->a:LUq0;

    if-ne v1, v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXi1;

    iget-boolean v0, v0, LXi1;->c:Z

    if-eqz v0, :cond_2

    :goto_0
    return-void

    :cond_2
    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->r:Lsj1;

    const-wide/16 v1, 0xbb8

    iget-object v3, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final k()I
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    const/4 v2, 0x0

    const-string v3, "windowManager"

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v0, :cond_0

    invoke-static {v0}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object v0

    invoke-static {v0}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    return v0

    :cond_0
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_1
    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    return v0

    :cond_2
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2
.end method

.method public final l()V
    .locals 9

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->b()V

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->r:Lsj1;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->b()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->c()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->d()V

    new-instance v3, Landroid/view/WindowManager$LayoutParams;

    const/16 v1, 0x18f

    int-to-float v1, v1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v2

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->k()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v4

    const/16 v7, 0x28

    const/4 v8, -0x3

    const/4 v5, -0x2

    const/16 v6, 0x7f6

    invoke-direct/range {v3 .. v8}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const v1, 0x800035

    iput v1, v3, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/4 v1, 0x0

    iput v1, v3, Landroid/view/WindowManager$LayoutParams;->x:I

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v2

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    iput v1, v3, Landroid/view/WindowManager$LayoutParams;->y:I

    new-instance v1, Loj1;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Loj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    new-instance v2, LwB;

    const v4, -0x76779a11

    invoke-direct {v2, v1, v0, v4}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p0, v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->g(LwB;)Landroidx/compose/ui/platform/ComposeView;

    move-result-object v0

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v1, :cond_0

    invoke-interface {v1, v0, v3}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void

    :cond_0
    const-string v0, "windowManager"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final m()V
    .locals 13

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->b()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->d()V

    new-instance v1, Landroid/view/WindowManager$LayoutParams;

    const/16 v5, 0x38

    const/4 v6, -0x3

    const/4 v2, 0x1

    const/4 v3, 0x1

    const/16 v4, 0x7f6

    invoke-direct/range {v1 .. v6}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    new-instance v0, Loj1;

    const/4 v2, 0x3

    invoke-direct {v0, p0, v2}, Loj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    new-instance v2, LwB;

    const v5, -0x44630dec

    invoke-direct {v2, v0, v3, v5}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p0, v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->g(LwB;)Landroidx/compose/ui/platform/ComposeView;

    move-result-object v0

    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->g:Landroid/view/WindowManager$LayoutParams;

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->f:Landroidx/compose/ui/platform/ComposeView;

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    const/4 v5, 0x0

    const-string v6, "windowManager"

    if-eqz v2, :cond_1

    invoke-interface {v2, v0, v1}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->c()V

    new-instance v7, Landroid/view/WindowManager$LayoutParams;

    const/16 v11, 0x328

    const/4 v12, -0x3

    const/4 v8, -0x2

    const/4 v9, -0x2

    move v10, v4

    invoke-direct/range {v7 .. v12}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const v0, 0x800033

    iput v0, v7, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXi1;

    iget v1, v0, LXi1;->h:I

    iput v1, v7, Landroid/view/WindowManager$LayoutParams;->x:I

    iget v0, v0, LXi1;->i:I

    iput v0, v7, Landroid/view/WindowManager$LayoutParams;->y:I

    new-instance v0, Loj1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Loj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    new-instance v1, LwB;

    const v2, -0x423bd9e2

    invoke-direct {v1, v0, v3, v2}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p0, v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->g(LwB;)Landroidx/compose/ui/platform/ComposeView;

    move-result-object v0

    new-instance v1, Ltj1;

    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const v2, 0x7fffffff

    iput v2, v1, Ltj1;->a:I

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->k()I

    move-result v2

    iput v2, v1, Ltj1;->a:I

    iget-object v2, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->k:Lwj1;

    invoke-static {v1, v2}, LYo2;->g(Landroid/view/View;LXN0;)V

    invoke-static {v1, v2}, LZo2;->c(Landroid/view/View;LHL1;)V

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iput-object v7, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->d:Landroid/view/WindowManager$LayoutParams;

    iput-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->c:Landroid/view/ViewGroup;

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    if-eqz v0, :cond_0

    invoke-interface {v0, v1, v7}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->e:LIu;

    invoke-virtual {v1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    new-instance v0, Lsj1;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Lsj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->j()V

    return-void

    :cond_0
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5

    :cond_1
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v5
.end method

.method public final n()V
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXi1;

    iget-boolean v0, v0, LXi1;->p:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->l()V

    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->m()V

    return-void
.end method

.method public final o()V
    .locals 15

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "/mmkv"

    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/tencent/mmkv/MMKV;->b(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->c()Lcom/tencent/mmkv/MMKV;

    move-result-object v0

    iget-object v1, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v1, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, LuD1;

    iget-object v1, v1, LuD1;->a:Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXi1;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "overlay_enabled"

    iget-boolean v4, v1, LXi1;->p:Z

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    iget-object v3, v1, LXi1;->j:Ljava/util/List;

    sget-object v4, Lnj1;->b:Lnj1;

    invoke-interface {v3, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    const-string v6, "wifi_distance_enabled"

    invoke-virtual {v2, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v5, Lnj1;->c:Lnj1;

    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    const-string v7, "ping_enabled"

    invoke-virtual {v2, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v6, Lnj1;->e:Lnj1;

    invoke-interface {v3, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    const-string v8, "ram_enabled"

    invoke-virtual {v2, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v7, Lnj1;->h:Lnj1;

    invoke-interface {v3, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    const-string v9, "battery_enabled"

    invoke-virtual {v2, v9, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v8, Lnj1;->f:Lnj1;

    invoke-interface {v3, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v9

    const-string v10, "phone_temperature_enabled"

    invoke-virtual {v2, v10, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v9, Lnj1;->g:Lnj1;

    invoke-interface {v3, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    const-string v11, "cpu_usage_enabled"

    invoke-virtual {v2, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    iget-boolean v10, v1, LXi1;->m:Z

    const-string v11, "network_monitor_enabled"

    invoke-virtual {v2, v11, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v11, "toString(...)"

    invoke-static {v2, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "overlay_analytics_pending_config"

    invoke-virtual {v0, v12, v2}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Ljava/lang/String;)V

    const-string v12, "writeConfigToMMKV: analytics \u2014 "

    invoke-virtual {v12, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v12, "OverlayService"

    invoke-static {v12, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v13, "schema_version"

    const/4 v14, 0x1

    invoke-virtual {v2, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v13, "active"

    iget-boolean v14, v1, LXi1;->p:Z

    invoke-virtual {v2, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v13, "autoHide"

    iget-boolean v14, v1, LXi1;->n:Z

    invoke-virtual {v2, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v13, "notifyMe"

    invoke-virtual {v2, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v10, "opacityValue"

    iget v13, v1, LXi1;->e:I

    invoke-virtual {v2, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v10, "overlapSizeValue"

    iget v13, v1, LXi1;->f:I

    invoke-virtual {v2, v10, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    iget-object v1, v1, LXi1;->o:LJg1;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v10, "orientationState"

    invoke-virtual {v2, v10, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v10, "CONNECTION_DISTANCE"

    invoke-interface {v3, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1, v10, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "PING"

    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "RAM"

    invoke-interface {v3, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "BATTERY"

    invoke-interface {v3, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "TEMPERATURE"

    invoke-interface {v3, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "CPU"

    invoke-interface {v3, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "pills"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "overlay_pending_state_sync"

    invoke-virtual {v0, v2, v1}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "writeConfigToMMKV: state sync \u2014 "

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onCreate()V
    .locals 3

    invoke-super {p0}, LeO0;->onCreate()V

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->k:Lwj1;

    iget-object v1, v0, Lwj1;->b:LFL1;

    iget-object v2, v1, LFL1;->a:LGL1;

    invoke-virtual {v2}, LGL1;->c()V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LFL1;->a(Landroid/os/Bundle;)V

    iget-object v0, v0, Lwj1;->a:LZN0;

    sget-object v1, LFN0;->c:LFN0;

    const-string v2, "setCurrentState"

    invoke-virtual {v0, v2}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LZN0;->f(LFN0;)V

    sget-object v1, LFN0;->d:LFN0;

    invoke-virtual {v0, v2}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LZN0;->f(LFN0;)V

    sget-object v1, LFN0;->e:LFN0;

    invoke-virtual {v0, v2}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LZN0;->f(LFN0;)V

    const-string v0, "window"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/WindowManager;

    iput-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->b:Landroid/view/WindowManager;

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->s:Luj1;

    const-string v1, "listener"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/app/gamebooster/MainApplication;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    sget-boolean v1, Lcom/app/gamebooster/MainApplication;->e:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Luj1;->a:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    return-void

    :cond_0
    iget-object v0, v0, Luj1;->a:Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    sget-object v2, Lyi1;->a:Lyi1;

    invoke-virtual {v1, v2}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->n()V

    return-void
.end method

.method public final onDestroy()V
    .locals 7

    invoke-super {p0}, LeO0;->onDestroy()V

    const-string v0, "OverlayService"

    const-string v1, "onDestroy: stopping service"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v0

    const-string v1, "OverlayMetricsManager"

    iget-object v2, v0, Ljj1;->f:LzZ1;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LnB0;->isActive()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object v4, v0, Ljj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lnj1;

    invoke-virtual {v6}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "stopAll: cancelling sessionStatsJob="

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " jobs="

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, v0, Ljj1;->f:LzZ1;

    if-eqz v1, :cond_2

    invoke-virtual {v1, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iput-object v3, v0, Ljj1;->f:LzZ1;

    iget-object v1, v0, Ljj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LZA0;

    invoke-interface {v2, v3}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_2

    :cond_3
    iget-object v1, v0, Ljj1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    :try_start_0
    iget-object v1, v0, Ljj1;->a:Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    goto :goto_3

    :cond_4
    move-object v1, v3

    :goto_3
    if-eqz v1, :cond_5

    iget-object v2, v0, Ljj1;->g:Lvn;

    if-eqz v2, :cond_5

    iget-boolean v4, v2, Lvn;->b:Z

    if-eqz v4, :cond_5

    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    const/4 v1, 0x0

    iput-boolean v1, v2, Lvn;->b:Z
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    :cond_5
    :goto_4
    iput-object v3, v0, Ljj1;->g:Lvn;

    iget-object v1, v0, Ljj1;->h:LWn1;

    if-eqz v1, :cond_7

    iget-object v2, v1, LWn1;->d:LzZ1;

    if-eqz v2, :cond_6

    invoke-virtual {v2, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_6
    iput-object v3, v1, LWn1;->d:LzZ1;

    iput-object v3, v1, LWn1;->e:LXn1;

    :cond_7
    iput-object v3, v0, Ljj1;->h:LWn1;

    iget-object v1, v0, Ljj1;->l:LRQ1;

    iget-object v2, v1, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, LzZ1;

    if-eqz v2, :cond_8

    invoke-virtual {v2, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_8
    iput-object v3, v1, LRQ1;->d:Ljava/lang/Object;

    iget-object v1, v0, Ljj1;->m:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    iget-object v2, v0, Ljj1;->n:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    iput-object v3, v0, Ljj1;->o:Ljava/lang/String;

    invoke-static {}, Ljj1;->e()V

    const-string v0, "OverlayMetricsManager"

    const-string v1, "stopAll: done"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->s:Luj1;

    const-string v1, "listener"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/app/gamebooster/MainApplication;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/app/gamebooster/features/overlay/OverlayService;->k:Lwj1;

    iget-object v0, v0, Lwj1;->a:LZN0;

    sget-object v1, LFN0;->a:LFN0;

    const-string v2, "setCurrentState"

    invoke-virtual {v0, v2}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LZN0;->f(LFN0;)V

    const-string v0, "OverlayService"

    const-string v1, "onDestroy: done"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v3, "OverlayService"

    const/4 v4, 0x1

    if-nez v2, :cond_0

    const-string v0, "onStartCommand: null intent, reusing existing state"

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    if-nez v0, :cond_10

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->n()V

    return v4

    :cond_0
    sget-object v5, Ls00;->a:Ls00;

    iget-object v6, v1, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    const-string v0, "MONITOR_TYPES"

    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_1

    move-object v0, v5

    :cond_1
    check-cast v0, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_2
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v9, 0x0

    if-eqz v0, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :try_start_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lnj1;->valueOf(Ljava/lang/String;)Lnj1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_1
    instance-of v10, v0, LiI1;

    if-eqz v10, :cond_3

    goto :goto_2

    :cond_3
    move-object v9, v0

    :goto_2
    check-cast v9, Lnj1;

    if-eqz v9, :cond_2

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    const-string v0, "AVAILABLE_MONITOR_TYPES"

    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    move-object v5, v0

    :goto_3
    check-cast v5, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_6
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :try_start_1
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lnj1;->valueOf(Ljava/lang/String;)Lnj1;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_5
    instance-of v10, v0, LiI1;

    if-eqz v10, :cond_7

    move-object v0, v9

    :cond_7
    check-cast v0, Lnj1;

    if-eqz v0, :cond_6

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    const-string v0, "PILL_OPACITY"

    const/16 v5, 0x19

    invoke-virtual {v2, v0, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    const/4 v5, 0x0

    const/16 v10, 0x64

    invoke-static {v0, v5, v10}, Lfk0;->r(III)I

    move-result v5

    const-string v0, "PILL_SIZE"

    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    const/16 v10, 0x50

    if-gt v10, v0, :cond_9

    const/16 v11, 0xc9

    if-ge v0, v11, :cond_9

    :goto_6
    move v10, v0

    goto :goto_7

    :cond_9
    int-to-float v0, v0

    const/16 v11, 0xb

    int-to-float v11, v11

    div-float/2addr v0, v11

    const/high16 v11, 0x42c80000    # 100.0f

    mul-float/2addr v0, v11

    invoke-static {v0}, Lfk0;->l0(F)I

    move-result v0

    const/16 v11, 0xc8

    invoke-static {v0, v10, v11}, Lfk0;->r(III)I

    move-result v0

    goto :goto_6

    :goto_7
    const-string v0, "ORIENTATION_STATE"

    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_b

    :try_start_2
    invoke-static {v0}, LJg1;->valueOf(Ljava/lang/String;)LJg1;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_8

    :catchall_2
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_8
    instance-of v11, v0, LiI1;

    if-eqz v11, :cond_a

    move-object v0, v9

    :cond_a
    check-cast v0, LJg1;

    if-eqz v0, :cond_b

    goto :goto_9

    :cond_b
    sget-object v0, LJg1;->c:LJg1;

    :goto_9
    const-string v11, "GAME_NAME"

    invoke-virtual {v2, v11}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, ""

    if-nez v11, :cond_c

    move-object v11, v12

    :cond_c
    iput-object v11, v1, Lcom/app/gamebooster/features/overlay/OverlayService;->p:Ljava/lang/String;

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v11

    const-string v13, "PRIMARY_PROTOCOL"

    invoke-virtual {v2, v13}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_d

    move-object v13, v12

    :cond_d
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v13, v11, Ljj1;->i:Ljava/lang/String;

    new-instance v11, LJi1;

    invoke-direct {v11, v7}, LJi1;-><init>(Ljava/util/List;)V

    invoke-virtual {v6, v11}, Lgz2;->m(LRi1;)V

    new-instance v7, LGi1;

    invoke-direct {v7, v8}, LGi1;-><init>(Ljava/util/ArrayList;)V

    invoke-virtual {v6, v7}, Lgz2;->m(LRi1;)V

    new-instance v7, LLi1;

    invoke-direct {v7, v5}, LLi1;-><init>(I)V

    invoke-virtual {v6, v7}, Lgz2;->m(LRi1;)V

    new-instance v5, LPi1;

    invoke-direct {v5, v10}, LPi1;-><init>(I)V

    invoke-virtual {v6, v5}, Lgz2;->m(LRi1;)V

    new-instance v5, LKi1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v5}, Lgz2;->m(LRi1;)V

    new-instance v5, LFi1;

    const-string v7, "AUTO_HIDE"

    invoke-virtual {v2, v7, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v7

    invoke-direct {v5, v7}, LFi1;-><init>(Z)V

    invoke-virtual {v6, v5}, Lgz2;->m(LRi1;)V

    new-instance v5, LMi1;

    invoke-direct {v5, v0}, LMi1;-><init>(LJg1;)V

    invoke-virtual {v6, v5}, Lgz2;->m(LRi1;)V

    new-instance v0, LIi1;

    const-string v5, "GAME_IMAGE"

    invoke-virtual {v2, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_e

    goto :goto_a

    :cond_e
    move-object v12, v2

    :goto_a
    invoke-direct {v0, v12}, LIi1;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Lgz2;->m(LRi1;)V

    iput-boolean v4, v1, Lcom/app/gamebooster/features/overlay/OverlayService;->o:Z

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v0

    iget-object v2, v1, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v2, v2, Lgz2;->c:Ljava/lang/Object;

    check-cast v2, LuD1;

    iget-object v2, v2, LuD1;->a:Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXi1;

    invoke-virtual {v2}, LXi1;->b()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Ljj1;->i(Ljava/util/List;Lcom/app/gamebooster/features/overlay/OverlayService;)V

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v0

    sget-object v10, Lnj1;->c:Lnj1;

    sget-object v11, Lnj1;->b:Lnj1;

    sget-object v12, Lnj1;->a:Lnj1;

    sget-object v13, Lnj1;->e:Lnj1;

    sget-object v14, Lnj1;->g:Lnj1;

    sget-object v15, Lnj1;->h:Lnj1;

    sget-object v16, Lnj1;->f:Lnj1;

    filled-new-array/range {v10 .. v16}, [Lnj1;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Ljj1;->i(Ljava/util/List;Lcom/app/gamebooster/features/overlay/OverlayService;)V

    const-string v0, "onStartCommand: calling startSessionMetrics()"

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "OverlayMetricsManager"

    const-string v3, "startSessionMetrics: starting session stats loop"

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v2, v0, Ljj1;->f:LzZ1;

    if-eqz v2, :cond_f

    invoke-virtual {v2, v9}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_f
    iget-object v2, v0, Ljj1;->d:LuF;

    new-instance v3, Lhj1;

    invoke-direct {v3, v0, v9}, Lhj1;-><init>(Ljj1;LyF;)V

    const/4 v5, 0x3

    invoke-static {v2, v9, v9, v3, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    iput-object v2, v0, Ljj1;->f:LzZ1;

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    sget-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    if-nez v0, :cond_10

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->n()V

    :cond_10
    return v4
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    const-string p1, "OverlayService"

    const-string v0, "onTaskRemoved: app removed from recents \u2014 stopping overlay service"

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void
.end method
