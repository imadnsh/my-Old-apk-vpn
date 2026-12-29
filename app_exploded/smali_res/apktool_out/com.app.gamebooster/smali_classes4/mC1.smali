.class public final LmC1;
.super LEB1;
.source "SourceFile"


# instance fields
.field public final t:LlC1;

.field public final u:LWz0;

.field public final v:LSz0;

.field public w:Z

.field public x:I

.field public y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LlC1;)V
    .locals 0

    invoke-direct {p0, p1}, LEB1;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, LmC1;->t:LlC1;

    new-instance p1, LWz0;

    invoke-direct {p1, p0}, LWz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, LmC1;->u:LWz0;

    sget-boolean p1, Lcom/facebook/react/config/ReactFeatureFlags;->dispatchPointerEvents:Z

    if-eqz p1, :cond_0

    new-instance p1, LSz0;

    invoke-direct {p1, p0}, LSz0;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, LmC1;->v:LSz0;

    :cond_0
    return-void
.end method

.method private final getViewportOffset()Landroid/graphics/Point;
    .locals 5

    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    const/4 v2, 0x0

    aget v3, v0, v2

    iget v4, v1, Landroid/graphics/Rect;->left:I

    sub-int/2addr v3, v4

    aput v3, v0, v2

    const/4 v3, 0x1

    aget v4, v0, v3

    iget v1, v1, Landroid/graphics/Rect;->top:I

    sub-int/2addr v4, v1

    aput v4, v0, v3

    new-instance v1, Landroid/graphics/Point;

    aget v2, v0, v2

    aget v0, v0, v3

    invoke-direct {v1, v2, v0}, Landroid/graphics/Point;-><init>(II)V

    return-object v1
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "ev"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactInstance;->f:Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {v0}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    const-string v1, "<get-eventDispatcher>(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    sget-object v0, LZ81;->c:LZ81;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, LmC1;->u:LWz0;

    invoke-virtual {v1, p2, v0}, LWz0;->c(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    if-eqz p1, :cond_3

    iget-object v1, p0, LmC1;->v:LSz0;

    if-eqz v1, :cond_3

    invoke-virtual {v1, p1, p2, v0}, LSz0;->f(Landroid/view/View;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final b(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 0

    iget-object p1, p0, LmC1;->t:LlC1;

    invoke-virtual {p1}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p1, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lcom/facebook/react/runtime/ReactInstance;->f:Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {p1}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    const-string p2, "<get-eventDispatcher>(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    sget-object p1, LZ81;->c:LZ81;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object p1, p0, LmC1;->u:LWz0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    iput-boolean p2, p1, LWz0;->d:Z

    iget-object p1, p0, LmC1;->v:LSz0;

    if-eqz p1, :cond_3

    const/4 p2, -0x1

    iput p2, p1, LSz0;->e:I

    :cond_3
    :goto_1
    return-void
.end method

.method public final d(Landroid/view/MotionEvent;Z)V
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ReactSurfaceView"

    iget-object v1, p0, LmC1;->v:LSz0;

    if-nez v1, :cond_1

    sget-boolean p1, Lcom/facebook/react/config/ReactFeatureFlags;->dispatchPointerEvents:Z

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string p1, "Unable to dispatch pointer events to JS before the dispatcher is available"

    invoke-static {v0, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v2, p0, LmC1;->t:LlC1;

    invoke-virtual {v2}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v2, v2, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-eqz v2, :cond_2

    iget-object v2, v2, Lcom/facebook/react/runtime/ReactInstance;->f:Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {v2}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    const-string v3, "<get-eventDispatcher>(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    sget-object v2, LZ81;->c:LZ81;

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_4

    invoke-virtual {v1, p1, v2, p2}, LSz0;->handleMotionEvent(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    return-void

    :cond_4
    const-string p1, "Unable to dispatch pointer events to JS as the React instance has not been attached"

    invoke-static {v0, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final e(Landroid/view/MotionEvent;)V
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v1, v1, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lcom/facebook/react/runtime/ReactInstance;->f:Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {v1}, Lcom/facebook/react/fabric/FabricUIManager;->getEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    const-string v3, "<get-eventDispatcher>(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    sget-object v1, LZ81;->c:LZ81;

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v2

    :cond_2
    iget-object v0, p0, LmC1;->u:LWz0;

    invoke-virtual {v0, p1, v1, v2}, LWz0;->b(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Lcom/facebook/react/bridge/ReactContext;)V

    return-void

    :cond_3
    const-string p1, "ReactSurfaceView"

    const-string v0, "Unable to dispatch touch events to JS as the React instance has not been attached"

    invoke-static {p1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final f(Ljava/lang/StackOverflowError;)V
    .locals 3

    new-instance v0, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;LEB1;Ljava/lang/StackOverflowError;)V

    iget-object p1, p0, LmC1;->t:LlC1;

    invoke-virtual {p1}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->f(Ljava/lang/Exception;)V

    return-void

    :cond_0
    throw v0
.end method

.method public final g()Z
    .locals 2

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public getCurrentReactContext()Lcom/facebook/react/bridge/ReactContext;
    .locals 3

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    return-object v0

    :cond_0
    return-object v2
.end method

.method public getJSModuleName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LmC1;->t:LlC1;

    iget-object v0, v0, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v0}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getModuleName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getUIManagerType()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final h()Z
    .locals 2

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final j()Z
    .locals 1

    iget-object v0, p0, LmC1;->t:LlC1;

    invoke-virtual {v0}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    iget-boolean p2, p0, LmC1;->w:Z

    if-eqz p2, :cond_0

    if-eqz p1, :cond_0

    invoke-direct {p0}, LmC1;->getViewportOffset()Landroid/graphics/Point;

    move-result-object p1

    iget p2, p0, LmC1;->x:I

    iget p3, p0, LmC1;->y:I

    iget p4, p1, Landroid/graphics/Point;->x:I

    iget p1, p1, Landroid/graphics/Point;->y:I

    iget-object p5, p0, LmC1;->t:LlC1;

    invoke-virtual {p5, p2, p3, p4, p1}, LlC1;->e(IIII)V

    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    const-string v0, "ReactSurfaceView.onMeasure"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/4 v1, 0x0

    const/high16 v2, -0x80000000

    if-eq v0, v2, :cond_0

    if-eqz v0, :cond_0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    move v3, v1

    move v4, v3

    :goto_0
    if-ge v4, v0, :cond_1

    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    move-result v6

    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    add-int/2addr v7, v6

    invoke-virtual {v5}, Landroid/view/View;->getPaddingLeft()I

    move-result v6

    add-int/2addr v6, v7

    invoke-virtual {v5}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    add-int/2addr v5, v6

    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v3

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    move v0, v3

    :goto_1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v3

    if-eq v3, v2, :cond_2

    if-eqz v3, :cond_2

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    goto :goto_3

    :cond_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    move v3, v1

    :goto_2
    if-ge v1, v2, :cond_3

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    move-result v5

    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v6

    add-int/2addr v6, v5

    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    move-result v5

    add-int/2addr v5, v6

    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    add-int/2addr v4, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_3
    move v1, v3

    :goto_3
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LmC1;->w:Z

    iput p1, p0, LmC1;->x:I

    iput p2, p0, LmC1;->y:I

    invoke-direct {p0}, LmC1;->getViewportOffset()Landroid/graphics/Point;

    move-result-object v0

    iget v1, v0, Landroid/graphics/Point;->x:I

    iget v0, v0, Landroid/graphics/Point;->y:I

    iget-object v2, p0, LmC1;->t:LlC1;

    invoke-virtual {v2, p1, p2, v1, v0}, LlC1;->e(IIII)V

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_0
    return-void
.end method

.method public setIsFabric(Z)V
    .locals 0

    const/4 p1, 0x1

    invoke-super {p0, p1}, LEB1;->setIsFabric(Z)V

    return-void
.end method
