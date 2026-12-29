.class public final LqV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/UIManagerListener;


# instance fields
.field public final a:Landroid/widget/FrameLayout;

.field public final b:Z

.field public c:LpV0;

.field public d:Ljava/lang/ref/WeakReference;

.field public e:Landroid/graphics/Rect;

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/widget/FrameLayout;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqV0;->a:Landroid/widget/FrameLayout;

    iput-boolean p2, p0, LqV0;->b:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    iget-object v0, p0, LqV0;->c:LpV0;

    if-nez v0, :cond_0

    goto :goto_5

    :cond_0
    const/4 v1, 0x0

    iget-object v2, p0, LqV0;->a:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LTC1;

    if-nez v1, :cond_1

    goto :goto_5

    :cond_1
    iget-boolean v3, p0, LqV0;->b:Z

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Landroid/view/View;->getScrollX()I

    move-result v2

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getScrollY()I

    move-result v2

    :goto_0
    iget v0, v0, LpV0;->a:I

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    :goto_1
    if-ge v0, v4, :cond_6

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    if-eqz v3, :cond_3

    invoke-virtual {v5}, Landroid/view/View;->getX()F

    move-result v6

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v7

    :goto_2
    int-to-float v7, v7

    add-float/2addr v6, v7

    goto :goto_3

    :cond_3
    invoke-virtual {v5}, Landroid/view/View;->getY()F

    move-result v6

    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    move-result v7

    goto :goto_2

    :goto_3
    int-to-float v7, v2

    cmpl-float v6, v6, v7

    if-gtz v6, :cond_5

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    if-ne v0, v6, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    :goto_4
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LqV0;->d:Ljava/lang/ref/WeakReference;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v5, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    iput-object v0, p0, LqV0;->e:Landroid/graphics/Rect;

    :cond_6
    :goto_5
    return-void
.end method

.method public final b()Lcom/facebook/react/bridge/UIManager;
    .locals 4

    iget-object v0, p0, LqV0;->a:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    const-string v2, "Required value was null."

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {v0}, Lbp2;->a(I)I

    move-result v0

    const/4 v3, 0x1

    invoke-static {v1, v0, v3}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c()V
    .locals 1

    iget-boolean v0, p0, LqV0;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LqV0;->f:Z

    invoke-virtual {p0}, LqV0;->b()Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    invoke-interface {v0, p0}, Lcom/facebook/react/bridge/UIManager;->addUIManagerEventListener(Lcom/facebook/react/bridge/UIManagerListener;)V

    return-void
.end method

.method public final d()V
    .locals 1

    iget-boolean v0, p0, LqV0;->f:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LqV0;->f:Z

    invoke-virtual {p0}, LqV0;->b()Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    invoke-interface {v0, p0}, Lcom/facebook/react/bridge/UIManager;->removeUIManagerEventListener(Lcom/facebook/react/bridge/UIManagerListener;)V

    return-void
.end method

.method public final didDispatchMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 1

    const-string v0, "uiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final didMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 1

    const-string v0, "uiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LqV0;->e()V

    return-void
.end method

.method public final didScheduleMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 1

    const-string v0, "uiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final e()V
    .locals 8

    iget-object v0, p0, LqV0;->c:LpV0;

    if-nez v0, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object v0, v0, LpV0;->b:Ljava/lang/Integer;

    iget-object v1, p0, LqV0;->d:Ljava/lang/ref/WeakReference;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, LqV0;->e:Landroid/graphics/Rect;

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v1, v3}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    iget-boolean v1, p0, LqV0;->b:Z

    const/4 v4, 0x0

    iget-object v5, p0, LqV0;->a:Landroid/widget/FrameLayout;

    if-eqz v1, :cond_4

    iget v1, v3, Landroid/graphics/Rect;->left:I

    iget v2, v2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v1, v2

    if-eqz v1, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->getScrollX()I

    move-result v2

    move-object v6, v5

    check-cast v6, LUB1;

    add-int/2addr v1, v2

    invoke-virtual {v5}, Landroid/view/View;->getScrollY()I

    move-result v7

    invoke-interface {v6, v1, v7}, LUB1;->a(II)V

    iput-object v3, p0, LqV0;->e:Landroid/graphics/Rect;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-gt v2, v0, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->getScrollY()I

    move-result v0

    invoke-interface {v6, v4, v0}, LUB1;->b(II)V

    return-void

    :cond_4
    iget v1, v3, Landroid/graphics/Rect;->top:I

    iget v2, v2, Landroid/graphics/Rect;->top:I

    sub-int/2addr v1, v2

    if-eqz v1, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->getScrollY()I

    move-result v2

    move-object v6, v5

    check-cast v6, LUB1;

    invoke-virtual {v5}, Landroid/view/View;->getScrollX()I

    move-result v7

    add-int/2addr v1, v2

    invoke-interface {v6, v7, v1}, LUB1;->a(II)V

    iput-object v3, p0, LqV0;->e:Landroid/graphics/Rect;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-gt v2, v0, :cond_5

    invoke-virtual {v5}, Landroid/view/View;->getScrollX()I

    move-result v0

    invoke-interface {v6, v0, v4}, LUB1;->b(II)V

    :cond_5
    :goto_0
    return-void
.end method

.method public final willDispatchViewUpdates(Lcom/facebook/react/bridge/UIManager;)V
    .locals 1

    const-string v0, "uiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LoV0;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final willMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 1

    const-string v0, "uiManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LqV0;->a()V

    return-void
.end method
