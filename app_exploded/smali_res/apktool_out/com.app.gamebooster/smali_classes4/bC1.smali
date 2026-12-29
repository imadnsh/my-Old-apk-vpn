.class public abstract LbC1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public static final b:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public static c:I

.field public static d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    sput-object v0, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    sput-object v0, LbC1;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/16 v0, 0xfa

    sput v0, LbC1;->c:I

    return-void
.end method

.method public static final a(Landroid/widget/FrameLayout;)V
    .locals 3

    sget-object v0, LbC1;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "iterator(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWB1;

    if-eqz v1, :cond_0

    check-cast v1, LZC1;

    iget-object v2, v1, LZC1;->h:Landroid/view/ViewGroup;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    iput-boolean v2, v1, LZC1;->n:Z

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LZC1;->i(Z)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final b(Landroid/widget/FrameLayout;)V
    .locals 3

    sget-object v0, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "iterator(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZB1;

    if-eqz v1, :cond_0

    check-cast v1, LZC1;

    iget-object v2, v1, LZC1;->h:Landroid/view/ViewGroup;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LZC1;->i(Z)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static c(Landroid/view/ViewGroup;LvN1;FF)V
    .locals 14

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    sget-object v0, LvN1;->d:LvN1;

    if-ne p1, v0, :cond_0

    move-object v0, p0

    check-cast v0, LSB1;

    invoke-interface {v0}, LSB1;->getScrollEventThrottle()I

    move-result v1

    int-to-long v3, v1

    invoke-interface {v0}, LSB1;->getLastScrollDispatchTime()J

    move-result-wide v0

    sub-long v0, v11, v0

    const-wide/16 v5, 0x11

    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    cmp-long v0, v3, v0

    if-ltz v0, :cond_0

    goto/16 :goto_1

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_1

    goto/16 :goto_1

    :cond_1
    sget-object v3, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LZB1;

    if-eqz v4, :cond_2

    check-cast v4, LZC1;

    iget-object v5, v4, LZC1;->h:Landroid/view/ViewGroup;

    invoke-virtual {p0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v4, v0}, LZC1;->i(Z)V

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v4

    invoke-static {v0, v4}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v13

    if-eqz v13, :cond_4

    sget-object v0, LsN1;->k:Luq1;

    move-object v0, v1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v7

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v8

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v9

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v10

    move-object v2, p1

    move/from16 v6, p3

    move v0, v3

    move v3, v4

    move v4, v5

    move/from16 v5, p2

    invoke-static/range {v0 .. v10}, LYI;->B(IILvN1;FFFFIIII)LsN1;

    move-result-object v0

    invoke-interface {v13, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    sget-object v0, LvN1;->d:LvN1;

    if-ne p1, v0, :cond_4

    check-cast p0, LSB1;

    invoke-interface {p0, v11, v12}, LSB1;->setLastScrollDispatchTime(J)V

    :cond_4
    :goto_1
    return-void
.end method

.method public static final d(Landroid/widget/FrameLayout;Landroid/view/View;I)Landroid/view/View;
    .locals 5

    const-string v0, "focused"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    check-cast v0, Lcom/facebook/react/fabric/FabricUIManager;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {v0, v1, p1, p2}, Lcom/facebook/react/fabric/FabricUIManager;->findNextFocusableElement(III)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v0, v2, p2}, Lcom/facebook/react/fabric/FabricUIManager;->getRelativeAncestorList(II)[I

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v2, Ljava/util/LinkedHashSet;

    array-length v3, v0

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/LinkedHashSet;-><init>(I)V

    array-length v3, v0

    :goto_0
    if-ge v1, v3, :cond_1

    aget v4, v0, v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-object p1, p0

    check-cast p1, Laz1;

    invoke-interface {p1, v2}, Laz1;->updateClippingRect(Ljava/util/Set;)V

    invoke-virtual {p0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final e(Landroid/view/ViewGroup;)V
    .locals 6

    move-object v0, p0

    check-cast v0, LTB1;

    invoke-interface {v0}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object v0

    iget v1, v0, LYB1;->b:I

    iget-object v0, v0, LYB1;->c:Landroid/graphics/Point;

    iget v2, v0, Landroid/graphics/Point;->x:I

    iget v0, v0, Landroid/graphics/Point;->y:I

    check-cast p0, LVB1;

    invoke-interface {p0}, LVB1;->getStateWrapper()Lt02;

    move-result-object p0

    if-eqz p0, :cond_0

    new-instance v3, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v3}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v4, v2

    const-string v2, "contentOffsetLeft"

    invoke-interface {v3, v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    int-to-float v0, v0

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v4, v0

    const-string v0, "contentOffsetTop"

    invoke-interface {v3, v0, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    int-to-float v0, v1

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v2, "scrollAwayPaddingTop"

    invoke-interface {v3, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {p0, v3}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void
.end method

.method public static final f(Landroid/content/Context;)I
    .locals 1

    sget-boolean v0, LbC1;->d:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LbC1;->d:Z

    :try_start_0
    new-instance v0, LXB1;

    invoke-direct {v0, p0}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;)V

    const/16 p0, 0xfa

    iput p0, v0, LXB1;->a:I

    const/4 p0, 0x0

    invoke-virtual {v0, p0, p0, p0, p0}, Landroid/widget/OverScroller;->startScroll(IIII)V

    iget p0, v0, LXB1;->a:I

    sput p0, LbC1;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    sget p0, LbC1;->c:I

    return p0
.end method

.method public static final g(Landroid/widget/FrameLayout;III)I
    .locals 2

    check-cast p0, LTB1;

    invoke-interface {p0}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result v1

    div-int/2addr p3, v1

    goto :goto_0

    :cond_0
    move p3, v0

    :goto_0
    sub-int v1, p2, p1

    mul-int/2addr v1, p3

    if-lez v1, :cond_1

    const/4 v0, 0x1

    :cond_1
    iget-boolean p3, p0, LYB1;->e:Z

    if-eqz p3, :cond_3

    iget-boolean p0, p0, LYB1;->d:Z

    if-eqz p0, :cond_2

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    return p1

    :cond_3
    :goto_1
    return p2
.end method

.method public static final h(Ljava/lang/String;)I
    .locals 3

    const/4 v0, 0x1

    if-eqz p0, :cond_6

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x54506df1

    if-eq v1, v2, :cond_3

    const v2, 0x2dddaf

    if-eq v1, v2, :cond_2

    const v2, 0x63dca8c

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "never"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p0, 0x2

    return p0

    :cond_2
    const-string v1, "auto"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_3
    const-string v1, "always"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    :cond_4
    :goto_0
    const-string v1, "wrong overScrollMode: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "ReactNative"

    invoke-static {v1, p0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    :cond_5
    const/4 p0, 0x0

    return p0

    :cond_6
    :goto_1
    return v0
.end method

.method public static final i(Ljava/lang/String;)I
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "start"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const-string v1, "center"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p0, 0x2

    return p0

    :cond_2
    const-string v1, "end"

    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 p0, 0x3

    return p0

    :cond_3
    const-string v1, "wrong snap alignment value: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "ReactNative"

    invoke-static {v1, p0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return v0
.end method

.method public static final j(Landroid/widget/FrameLayout;IIII)Landroid/graphics/Point;
    .locals 12

    move-object v0, p0

    check-cast v0, LTB1;

    invoke-interface {v0}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object v0

    new-instance v1, Landroid/widget/OverScroller;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;)V

    const/high16 v2, 0x3f800000    # 1.0f

    iget v3, v0, LYB1;->f:F

    sub-float/2addr v2, v3

    invoke-virtual {v1, v2}, Landroid/widget/OverScroller;->setFriction(F)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v4

    sub-int/2addr v3, v4

    iget-object v0, v0, LYB1;->a:Landroid/graphics/Point;

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v4

    iget v5, v0, Landroid/graphics/Point;->x:I

    invoke-static {p0, v4, v5, p1}, LbC1;->g(Landroid/widget/FrameLayout;III)I

    move-result v4

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v5

    iget v0, v0, Landroid/graphics/Point;->y:I

    invoke-static {p0, v5, v0, p2}, LbC1;->g(Landroid/widget/FrameLayout;III)I

    move-result p0

    div-int/lit8 v10, v2, 0x2

    div-int/lit8 v11, v3, 0x2

    const/4 v6, 0x0

    const/4 v8, 0x0

    move v3, p0

    move v5, p2

    move v7, p3

    move/from16 v9, p4

    move v2, v4

    move v4, p1

    invoke-virtual/range {v1 .. v11}, Landroid/widget/OverScroller;->fling(IIIIIIIIII)V

    new-instance p0, Landroid/graphics/Point;

    invoke-virtual {v1}, Landroid/widget/OverScroller;->getFinalX()I

    move-result p1

    invoke-virtual {v1}, Landroid/widget/OverScroller;->getFinalY()I

    move-result p2

    invoke-direct {p0, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    return-object p0
.end method

.method public static final k(Landroid/widget/FrameLayout;II)V
    .locals 4

    move-object v0, p0

    check-cast v0, LRB1;

    invoke-interface {v0}, LRB1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/animation/Animator;->getListeners()Ljava/util/ArrayList;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Landroid/animation/Animator;->getListeners()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    invoke-interface {v0}, LRB1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v1

    new-instance v2, LaC1;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LaC1;-><init>(Landroid/view/View;I)V

    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    :cond_1
    move-object v1, p0

    check-cast v1, LTB1;

    invoke-interface {v1}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object v1

    iget-object v1, v1, LYB1;->a:Landroid/graphics/Point;

    invoke-virtual {v1, p1, p2}, Landroid/graphics/Point;->set(II)V

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result p0

    if-eq v1, p1, :cond_2

    invoke-interface {v0, v1, p1}, LRB1;->d(II)V

    :cond_2
    if-eq p0, p2, :cond_3

    invoke-interface {v0, p0, p2}, LRB1;->d(II)V

    :cond_3
    return-void
.end method

.method public static final l(Landroid/view/ViewGroup;)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v1

    invoke-static {p0, v0, v1}, LbC1;->m(Landroid/view/ViewGroup;II)V

    return-void
.end method

.method public static m(Landroid/view/ViewGroup;II)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {v0}, Lbp2;->a(I)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, p0

    check-cast v0, LVB1;

    invoke-interface {v0}, LVB1;->getStateWrapper()Lt02;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, p0

    check-cast v0, LTB1;

    invoke-interface {v0}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object v0

    iget-object v1, v0, LYB1;->c:Landroid/graphics/Point;

    invoke-virtual {v1, p1, p2}, Landroid/graphics/Point;->equals(II)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    return-void

    :cond_2
    iget-object v0, v0, LYB1;->c:Landroid/graphics/Point;

    invoke-virtual {v0, p1, p2}, Landroid/graphics/Point;->set(II)V

    invoke-static {p0}, LbC1;->e(Landroid/view/ViewGroup;)V

    return-void
.end method
