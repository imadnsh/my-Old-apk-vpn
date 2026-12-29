.class public final LPw1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Z

.field public c:LOw1;


# virtual methods
.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    const-string v0, "ev"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LPw1;->a:Z

    if-eqz v0, :cond_1

    invoke-static {p1}, Lf50;->a(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/16 v1, 0xb

    if-eq v0, v1, :cond_0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/16 v1, 0xc

    if-ne v0, v1, :cond_1

    :cond_0
    iget-object v0, p0, LPw1;->c:LOw1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LOw1;->a(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    invoke-super {p0, p1}, LTC1;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LPw1;->a:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LPw1;->c:LOw1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LOw1;->a(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final i(LEw1;)V
    .locals 5

    iget-object v0, p0, LPw1;->c:LOw1;

    if-eqz v0, :cond_1

    iget-object v0, v0, LOw1;->b:Llg0;

    if-eqz v0, :cond_1

    iget-object v1, v0, Llg0;->b:LMw1;

    invoke-virtual {v1, p1}, LMw1;->e(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljg0;

    instance-of v3, v2, LM61;

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v2, p1}, Llg0;->g(Ljg0;Landroid/view/View;)V

    move-object v3, v2

    check-cast v3, LM61;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x1

    iput-boolean v4, v2, Ljg0;->h:Z

    invoke-virtual {v3}, Ljg0;->d()V

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljg0;->a(Z)V

    invoke-virtual {v3}, Ljg0;->k()V

    iput-boolean v4, v2, Ljg0;->h:Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    iget-boolean v0, p0, LPw1;->b:Z

    if-nez v0, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    instance-of v1, v0, LPw1;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    goto :goto_2

    :cond_0
    instance-of v1, v0, LDJ1;

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_2
    :goto_1
    const/4 v0, 0x1

    :goto_2
    iput-boolean v0, p0, LPw1;->a:Z

    if-nez v0, :cond_3

    const-string v0, "ReactNative"

    const-string v1, "[GESTURE HANDLER] Gesture handler is already enabled for a parent view"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    iget-boolean v0, p0, LPw1;->a:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, LPw1;->c:LOw1;

    if-nez v0, :cond_4

    new-instance v0, LOw1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {v0, v1, p0}, LOw1;-><init>(Lcom/facebook/react/bridge/ReactContext;LPw1;)V

    iput-object v0, p0, LPw1;->c:LOw1;

    :cond_4
    return-void
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 3

    iget-boolean v0, p0, LPw1;->a:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LPw1;->c:LOw1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v0, LOw1;->b:Llg0;

    if-eqz v1, :cond_0

    iget-boolean v1, v0, LOw1;->g:Z

    if-nez v1, :cond_0

    iget-object v0, v0, LOw1;->c:LNw1;

    if-eqz v0, :cond_0

    iget v1, v0, Ljg0;->f:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljg0;->a(Z)V

    invoke-virtual {v0}, Ljg0;->k()V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    return-void
.end method

.method public final setUnstableForceActive(Z)V
    .locals 0

    iput-boolean p1, p0, LPw1;->b:Z

    return-void
.end method
