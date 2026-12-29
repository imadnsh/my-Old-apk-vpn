.class public final LJK1;
.super LTC1;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public a:LSK1;

.field public b:LUY;

.field public c:LMK1;

.field public d:Landroid/view/View;

.field public e:Lt02;


# virtual methods
.method public final getStateWrapper()Lt02;
    .locals 1

    iget-object v0, p0, LJK1;->e:Lt02;

    return-object v0
.end method

.method public final i()V
    .locals 4

    iget-object v0, p0, LJK1;->b:LUY;

    if-eqz v0, :cond_2

    iget-object v1, p0, LJK1;->c:LMK1;

    if-nez v1, :cond_0

    new-instance v1, LMK1;

    sget-object v2, LLK1;->b:LLK1;

    invoke-direct {v1, v2, v2, v2, v2}, LMK1;-><init>(LLK1;LLK1;LLK1;LLK1;)V

    :cond_0
    invoke-virtual {p0}, LJK1;->getStateWrapper()Lt02;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v3, "createMap(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "insets"

    invoke-static {v0}, Lfk0;->G(LUY;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {v1, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v1}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    :cond_1
    new-instance v2, LOK1;

    iget-object v3, p0, LJK1;->a:LSK1;

    invoke-direct {v2, v0, v3, v1}, LOK1;-><init>(LUY;LSK1;LMK1;)V

    invoke-static {p0}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/UIManagerModule;->setViewLocalData(ILjava/lang/Object;)V

    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    instance-of v1, v0, LEK1;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/View;

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, p0

    :goto_1
    iput-object v0, p0, LJK1;->d:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_2
    iget-object v0, p0, LJK1;->d:Landroid/view/View;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {v0}, LH02;->B(Landroid/view/View;)LUY;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v1, p0, LJK1;->b:LUY;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-object v0, p0, LJK1;->b:LUY;

    invoke-virtual {p0}, LJK1;->i()V

    :cond_5
    :goto_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LJK1;->d:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJK1;->d:Landroid/view/View;

    return-void
.end method

.method public final onPreDraw()Z
    .locals 4

    iget-object v0, p0, LJK1;->d:Landroid/view/View;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, LH02;->B(Landroid/view/View;)LUY;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v3, p0, LJK1;->b:LUY;

    invoke-static {v3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    iput-object v0, p0, LJK1;->b:LUY;

    invoke-virtual {p0}, LJK1;->i()V

    move v2, v1

    :cond_2
    :goto_0
    if-eqz v2, :cond_3

    invoke-virtual {p0}, LTC1;->requestLayout()V

    :cond_3
    xor-int/lit8 v0, v2, 0x1

    return v0
.end method

.method public final setEdges(LMK1;)V
    .locals 1

    const-string v0, "edges"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LJK1;->c:LMK1;

    invoke-virtual {p0}, LJK1;->i()V

    return-void
.end method

.method public final setMode(LSK1;)V
    .locals 1

    const-string v0, "mode"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LJK1;->a:LSK1;

    invoke-virtual {p0}, LJK1;->i()V

    return-void
.end method

.method public final setStateWrapper(Lt02;)V
    .locals 0

    iput-object p1, p0, LJK1;->e:Lt02;

    return-void
.end method
