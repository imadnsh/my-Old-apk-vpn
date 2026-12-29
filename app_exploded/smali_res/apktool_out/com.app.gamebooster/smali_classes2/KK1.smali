.class public final LKK1;
.super LTC1;
.source "SourceFile"

# interfaces
.implements LLd1;
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public a:Ljava/lang/ref/WeakReference;

.field public b:LVY;

.field public c:LVY;

.field public d:Z

.field public e:Lt02;

.field public f:LNK1;

.field public g:LRw0;


# virtual methods
.method public final getStateWrapper()Lt02;
    .locals 1

    iget-object v0, p0, LKK1;->e:Lt02;

    return-object v0
.end method

.method public final i(LSw0;)LSw0;
    .locals 5

    iget-object v0, p0, LKK1;->f:LNK1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-boolean v2, v0, LNK1;->a:Z

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    if-eqz v2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    iget v2, p1, LSw0;->a:I

    :goto_1
    if-eqz v0, :cond_2

    iget-boolean v3, v0, LNK1;->b:Z

    goto :goto_2

    :cond_2
    move v3, v1

    :goto_2
    if-eqz v3, :cond_3

    move v3, v1

    goto :goto_3

    :cond_3
    iget v3, p1, LSw0;->b:I

    :goto_3
    if-eqz v0, :cond_4

    iget-boolean v4, v0, LNK1;->c:Z

    goto :goto_4

    :cond_4
    move v4, v1

    :goto_4
    if-eqz v4, :cond_5

    move v4, v1

    goto :goto_5

    :cond_5
    iget v4, p1, LSw0;->c:I

    :goto_5
    if-eqz v0, :cond_6

    iget-boolean v0, v0, LNK1;->d:Z

    goto :goto_6

    :cond_6
    move v0, v1

    :goto_6
    if-eqz v0, :cond_7

    goto :goto_7

    :cond_7
    iget v1, p1, LSw0;->d:I

    :goto_7
    invoke-static {v2, v3, v4, v1}, LSw0;->c(IIII)LSw0;

    move-result-object p1

    return-object p1
.end method

.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 6

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p2, LQt2;->a:LMt2;

    const/16 v0, 0x287

    invoke-virtual {p1, v0}, LMt2;->g(I)LSw0;

    move-result-object v0

    const-string v1, "getInsets(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LKK1;->c:LVY;

    invoke-virtual {v0, v2}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    new-instance v2, LVY;

    iget v3, v0, LSw0;->a:I

    int-to-float v3, v3

    iget v4, v0, LSw0;->b:I

    int-to-float v4, v4

    iget v5, v0, LSw0;->c:I

    int-to-float v5, v5

    iget v0, v0, LSw0;->d:I

    int-to-float v0, v0

    invoke-direct {v2, v3, v4, v5, v0}, LVY;-><init>(FFFF)V

    iput-object v2, p0, LKK1;->c:LVY;

    iget-object v0, p0, LKK1;->g:LRw0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LRw0;->a:LRw0;

    if-eq v0, v2, :cond_0

    sget-object v2, LRw0;->b:LRw0;

    if-ne v0, v2, :cond_1

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LKK1;->d:Z

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    const/16 v3, 0x1e

    if-lt v0, v2, :cond_2

    new-instance v2, LDt2;

    invoke-direct {v2, p2}, LDt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_2
    const/16 v2, 0x1f

    if-lt v0, v2, :cond_3

    new-instance v2, LCt2;

    invoke-direct {v2, p2}, LCt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_3
    if-lt v0, v3, :cond_4

    new-instance v2, LBt2;

    invoke-direct {v2, p2}, LBt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_4
    const/16 v2, 0x1d

    if-lt v0, v2, :cond_5

    new-instance v2, LAt2;

    invoke-direct {v2, p2}, LAt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_5
    new-instance v2, Lyt2;

    invoke-direct {v2, p2}, Lyt2;-><init>(LQt2;)V

    :goto_0
    iget-object p2, p0, LKK1;->g:LRw0;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LRw0;->a:LRw0;

    if-eq p2, v4, :cond_7

    sget-object v4, LRw0;->b:LRw0;

    if-ne p2, v4, :cond_6

    goto :goto_1

    :cond_6
    const/4 p1, 0x0

    goto :goto_2

    :cond_7
    :goto_1
    const/16 p2, 0x207

    invoke-virtual {p1, p2}, LMt2;->g(I)LSw0;

    move-result-object v4

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v4}, LKK1;->i(LSw0;)LSw0;

    move-result-object v4

    const/16 v5, 0x80

    invoke-virtual {p1, v5}, LMt2;->g(I)LSw0;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LKK1;->i(LSw0;)LSw0;

    move-result-object p1

    sget-object v1, LSw0;->e:LSw0;

    invoke-virtual {p1, v1}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v2, p2, v4}, LEt2;->c(ILSw0;)V

    invoke-virtual {v2, v5, p1}, LEt2;->c(ILSw0;)V

    move p1, v1

    :goto_2
    invoke-virtual {v2}, LEt2;->b()LQt2;

    move-result-object p2

    const-string v1, "build(...)"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-ge v0, v3, :cond_8

    if-eqz p1, :cond_8

    iget-object p1, p2, LQt2;->a:LMt2;

    invoke-virtual {p1}, LMt2;->a()LQt2;

    move-result-object p1

    const-string p2, "consumeDisplayCutout(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_8
    return-object p2
.end method

.method public final k()V
    .locals 9

    iget-object v0, p0, LKK1;->g:LRw0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LRw0;->a:LRw0;

    sget-object v2, LVY;->e:LVY;

    if-eq v0, v1, :cond_1

    sget-object v3, LRw0;->c:LRw0;

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, LKK1;->b:LVY;

    :goto_1
    iget-object v3, p0, LKK1;->g:LRw0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eq v3, v1, :cond_2

    sget-object v1, LRw0;->b:LRw0;

    if-ne v3, v1, :cond_3

    :cond_2
    iget-object v2, p0, LKK1;->c:LVY;

    :cond_3
    const-string v1, "i1"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "i2"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, v0, LVY;->a:F

    iget v3, v2, LVY;->a:F

    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    move-result v1

    iget v3, v0, LVY;->b:F

    iget v4, v2, LVY;->b:F

    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    move-result v3

    iget v4, v0, LVY;->c:F

    iget v5, v2, LVY;->c:F

    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    move-result v4

    iget v0, v0, LVY;->d:F

    iget v2, v2, LVY;->d:F

    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-virtual {p0}, LKK1;->getStateWrapper()Lt02;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    const-string v6, "createMap(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v7, v1

    const-string v1, "left"

    invoke-interface {v5, v1, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v3}, Lth0;->W(F)F

    move-result v1

    float-to-double v7, v1

    const-string v1, "top"

    invoke-interface {v5, v1, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v4}, Lth0;->W(F)F

    move-result v1

    float-to-double v3, v1

    const-string v1, "right"

    invoke-interface {v5, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v0}, Lth0;->W(F)F

    move-result v0

    float-to-double v0, v0

    const-string v3, "bottom"

    invoke-interface {v5, v3, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "insets"

    invoke-interface {v0, v1, v5}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v0}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_4
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    instance-of v1, v0, LFK1;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    :goto_1
    instance-of v1, v0, LFK1;

    if-eqz v1, :cond_2

    check-cast v0, LFK1;

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    if-nez v0, :cond_3

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    return-void

    :cond_3
    move-object v1, v0

    check-cast v1, Lj52;

    invoke-virtual {v1, p0}, Lj52;->setOnInterfaceInsetsChangeListener(LKK1;)V

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, LKK1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Lj52;->getInterfaceInsets()LVY;

    move-result-object v0

    iput-object v0, p0, LKK1;->b:LVY;

    invoke-virtual {p0}, LKK1;->k()V

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    iget-object v0, p0, LKK1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFK1;

    if-eqz v0, :cond_0

    check-cast v0, Lj52;

    iget-object v1, v0, Lj52;->l:LKK1;

    invoke-static {v1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-object v1, v0, Lj52;->l:LKK1;

    iget-object v1, v0, Lj52;->e:LMp;

    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    return-void
.end method

.method public final onPreDraw()Z
    .locals 3

    iget-boolean v0, p0, LKK1;->d:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iput-boolean v2, p0, LKK1;->d:Z

    invoke-virtual {p0}, LKK1;->k()V

    move v2, v1

    :cond_0
    if-eqz v2, :cond_1

    invoke-virtual {p0}, LTC1;->requestLayout()V

    :cond_1
    xor-int/lit8 v0, v2, 0x1

    return v0
.end method

.method public final setEdges(LNK1;)V
    .locals 1

    const-string v0, "edges"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LKK1;->f:LNK1;

    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    const/4 p1, 0x1

    iput-boolean p1, p0, LKK1;->d:Z

    return-void
.end method

.method public final setInsetType(LRw0;)V
    .locals 1

    const-string v0, "insetType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LKK1;->g:LRw0;

    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    const/4 p1, 0x1

    iput-boolean p1, p0, LKK1;->d:Z

    return-void
.end method

.method public final setStateWrapper(Lt02;)V
    .locals 0

    iput-object p1, p0, LKK1;->e:Lt02;

    return-void
.end method
