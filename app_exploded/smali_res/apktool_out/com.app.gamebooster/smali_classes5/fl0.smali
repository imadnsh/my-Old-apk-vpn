.class public final Lfl0;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public L:Landroid/os/Handler;

.field public M:LPP;

.field public N:LK12;


# direct methods
.method public static L(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Ljava/lang/Boolean;
    .locals 3

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p0

    :cond_0
    invoke-virtual {p2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0

    :cond_1
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_3

    check-cast p2, Landroid/view/ViewGroup;

    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0, p1, v2}, Lfl0;->L(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final D(Ljg0;)Z
    .locals 3

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lfl0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lfl0;

    invoke-virtual {v0, p0}, Lfl0;->K(Ljg0;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p1, p1, Ljg0;->e:Landroid/view/View;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    const-string v2, "getRootView(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v0, v1}, Lfl0;->L(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    :cond_0
    invoke-super {p0, p1}, Ljg0;->D(Ljg0;)Z

    move-result p1

    return p1
.end method

.method public final E(Ljg0;)Z
    .locals 2

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lfl0;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Lfl0;->K(Ljg0;)Z

    move-result v0

    if-nez v0, :cond_0

    move-object v0, p1

    check-cast v0, Lfl0;

    invoke-virtual {v0, p0}, Lfl0;->K(Ljg0;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    return v1

    :cond_1
    instance-of v0, p1, LNw1;

    if-eqz v0, :cond_2

    return v1

    :cond_2
    invoke-super {p0, p1}, Ljg0;->E(Ljg0;)Z

    move-result p1

    return p1
.end method

.method public final F(Ljg0;)Z
    .locals 4

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lfl0;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lfl0;->K(Ljg0;)Z

    move-result v0

    if-nez v0, :cond_0

    move-object v0, p1

    check-cast v0, Lfl0;

    invoke-virtual {v0, p0}, Lfl0;->K(Ljg0;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, p1, Ljg0;->e:Landroid/view/View;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    const-string v3, "getRootView(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, Lfl0;->L(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    :cond_0
    invoke-super {p0, p1}, Ljg0;->F(Ljg0;)Z

    move-result p1

    return p1
.end method

.method public final J()V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    if-eqz v0, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ljg0;->k()V

    return-void

    :cond_1
    invoke-virtual {p0}, Ljg0;->m()V

    return-void

    :cond_2
    invoke-virtual {p0}, Ljg0;->e()V

    return-void
.end method

.method public final K(Ljg0;)Z
    .locals 1

    iget-object p1, p1, Ljg0;->e:Landroid/view/View;

    :goto_0
    if-eqz p1, :cond_2

    iget-object v0, p0, Ljg0;->e:Landroid/view/View;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of v0, p1, Landroid/view/View;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/view/View;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p2

    if-nez p2, :cond_1

    iget-object p1, p0, Lfl0;->L:Landroid/os/Handler;

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    iput-object p2, p0, Lfl0;->L:Landroid/os/Handler;

    return-void

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_2

    iget-boolean p1, p0, Ljg0;->h:Z

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lfl0;->J()V

    :cond_2
    return-void
.end method

.method public final w(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p2

    const/16 v0, 0xa

    if-ne p2, v0, :cond_1

    iget-object p1, p0, Lfl0;->L:Landroid/os/Handler;

    if-nez p1, :cond_0

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lfl0;->L:Landroid/os/Handler;

    :cond_0
    iget-object p1, p0, Lfl0;->L:Landroid/os/Handler;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p2, p0, Lfl0;->M:LPP;

    const-wide/16 v0, 0x4

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_1
    iget-boolean p2, p0, Ljg0;->h:Z

    if-nez p2, :cond_2

    invoke-virtual {p0}, Lfl0;->J()V

    return-void

    :cond_2
    iget p2, p0, Ljg0;->f:I

    const/4 v0, 0x4

    const/4 v1, 0x0

    if-ne p2, v0, :cond_3

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result p2

    const/4 v0, 0x2

    if-ne p2, v0, :cond_3

    invoke-static {p1}, LLV1;->v(Landroid/view/MotionEvent;)LK12;

    move-result-object p1

    iput-object p1, p0, Lfl0;->N:LK12;

    return-void

    :cond_3
    iget p2, p0, Ljg0;->f:I

    if-nez p2, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p2

    const/4 v0, 0x7

    if-eq p2, v0, :cond_4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/16 p2, 0x9

    if-ne p1, p2, :cond_5

    :cond_4
    invoke-virtual {p0}, Ljg0;->d()V

    invoke-virtual {p0, v1}, Ljg0;->a(Z)V

    :cond_5
    return-void
.end method

.method public final y()V
    .locals 1

    new-instance v0, LK12;

    invoke-direct {v0}, LK12;-><init>()V

    iput-object v0, p0, Lfl0;->N:LK12;

    return-void
.end method
