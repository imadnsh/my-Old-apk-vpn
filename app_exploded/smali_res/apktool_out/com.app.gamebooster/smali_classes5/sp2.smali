.class public final Lsp2;
.super LA;
.source "SourceFile"


# virtual methods
.method public final R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LA;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/uimanager/BaseViewManager;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "renderState"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    const-string v1, "initialHidden"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_0
    check-cast v0, Ltp2;

    if-nez p3, :cond_1

    goto :goto_0

    :cond_1
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :goto_0
    invoke-interface {v0, p1, v2}, Ltp2;->setInitialHidden(Landroid/view/View;Z)V

    return-void

    :cond_2
    check-cast v0, Ltp2;

    if-nez p3, :cond_3

    goto :goto_1

    :cond_3
    check-cast p3, Ljava/lang/Double;

    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    move-result v2

    :goto_1
    invoke-interface {v0, p1, v2}, Ltp2;->setRenderState(Landroid/view/View;I)V

    return-void
.end method
