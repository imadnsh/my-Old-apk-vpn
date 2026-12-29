.class public final LjX;
.super Lqh2;
.source "SourceFile"


# instance fields
.field public final d:I

.field public e:LDn2;

.field public final f:LW3;

.field public final synthetic g:LkX;


# direct methods
.method public constructor <init>(LkX;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjX;->g:LkX;

    new-instance p1, LW3;

    const/16 v0, 0xc

    invoke-direct {p1, p0, v0}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LjX;->f:LW3;

    iput p2, p0, LjX;->d:I

    return-void
.end method


# virtual methods
.method public final T(Landroid/view/View;)I
    .locals 1

    invoke-static {p1}, LkX;->l(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final a0(II)V
    .locals 2

    const/4 v0, 0x1

    and-int/2addr p1, v0

    iget-object v1, p0, LjX;->g:LkX;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x3

    invoke-virtual {v1, p1}, LkX;->d(I)Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x5

    invoke-virtual {v1, p1}, LkX;->d(I)Landroid/view/View;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {v1, p1}, LkX;->f(Landroid/view/View;)I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LjX;->e:LDn2;

    invoke-virtual {v0, p2, p1}, LDn2;->b(ILandroid/view/View;)V

    :cond_1
    return-void
.end method

.method public final b0()V
    .locals 4

    iget-object v0, p0, LjX;->f:LW3;

    const-wide/16 v1, 0xa0

    iget-object v3, p0, LjX;->g:LkX;

    invoke-virtual {v3, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final c0(ILandroid/view/View;)V
    .locals 0

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LhX;

    const/4 p2, 0x0

    iput-boolean p2, p1, LhX;->c:Z

    iget p1, p0, LjX;->d:I

    const/4 p2, 0x3

    if-ne p1, p2, :cond_0

    const/4 p2, 0x5

    :cond_0
    iget-object p1, p0, LjX;->g:LkX;

    invoke-virtual {p1, p2}, LkX;->d(I)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p1, p2}, LkX;->b(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public final d0(I)V
    .locals 11

    iget-object v0, p0, LjX;->e:LDn2;

    iget-object v0, v0, LDn2;->t:Landroid/view/View;

    iget-object v1, p0, LjX;->g:LkX;

    iget-object v2, v1, LkX;->g:LDn2;

    iget v2, v2, LDn2;->a:I

    iget-object v3, v1, LkX;->h:LDn2;

    iget v3, v3, LDn2;->a:I

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v2, v5, :cond_2

    if-ne v3, v5, :cond_0

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    if-eq v2, v6, :cond_3

    if-ne v3, v6, :cond_1

    goto :goto_1

    :cond_1
    move v6, v4

    goto :goto_1

    :cond_2
    :goto_0
    move v6, v5

    :cond_3
    :goto_1
    if-eqz v0, :cond_7

    if-nez p1, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LhX;

    iget p1, p1, LhX;->b:F

    const/4 v2, 0x0

    cmpl-float v2, p1, v2

    const/16 v3, 0x20

    if-nez v2, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LhX;

    iget v2, p1, LhX;->d:I

    and-int/2addr v2, v5

    if-ne v2, v5, :cond_7

    iput v4, p1, LhX;->d:I

    iget-object p1, v1, LkX;->t:Ljava/util/ArrayList;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v5

    :goto_2
    if-ltz p1, :cond_4

    iget-object v2, v1, LkX;->t:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LgX;

    check-cast v2, Lnz1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v2, Lnz1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v8, Lr52;

    iget-object v2, v2, Lnz1;->a:LkX;

    invoke-static {v2}, LLV1;->F(Landroid/view/View;)I

    move-result v9

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    const/4 v10, 0x5

    invoke-direct {v8, v9, v2, v10}, Lr52;-><init>(III)V

    invoke-interface {v7, v8}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    add-int/lit8 p1, p1, -0x1

    goto :goto_2

    :cond_4
    invoke-virtual {v1, v0, v4}, LkX;->q(Landroid/view/View;Z)V

    invoke-virtual {v1, v0}, LkX;->p(Landroid/view/View;)V

    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-virtual {p1, v3}, Landroid/view/View;->sendAccessibilityEvent(I)V

    goto :goto_4

    :cond_5
    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float p1, p1, v2

    if-nez p1, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LhX;

    iget v2, p1, LhX;->d:I

    and-int/2addr v2, v5

    if-nez v2, :cond_7

    iput v5, p1, LhX;->d:I

    iget-object p1, v1, LkX;->t:Ljava/util/ArrayList;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v5

    :goto_3
    if-ltz p1, :cond_6

    iget-object v2, v1, LkX;->t:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LgX;

    check-cast v2, Lnz1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v2, Lnz1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v7, Lr52;

    iget-object v2, v2, Lnz1;->a:LkX;

    invoke-static {v2}, LLV1;->F(Landroid/view/View;)I

    move-result v8

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    const/4 v9, 0x6

    invoke-direct {v7, v8, v2, v9}, Lr52;-><init>(III)V

    invoke-interface {v4, v7}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    add-int/lit8 p1, p1, -0x1

    goto :goto_3

    :cond_6
    invoke-virtual {v1, v0, v5}, LkX;->q(Landroid/view/View;Z)V

    invoke-virtual {v1, v0}, LkX;->p(Landroid/view/View;)V

    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v1, v3}, Landroid/view/View;->sendAccessibilityEvent(I)V

    :cond_7
    :goto_4
    iget p1, v1, LkX;->k:I

    if-eq v6, p1, :cond_8

    iput v6, v1, LkX;->k:I

    iget-object p1, v1, LkX;->t:Ljava/util/ArrayList;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v5

    :goto_5
    if-ltz p1, :cond_8

    iget-object v0, v1, LkX;->t:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LgX;

    check-cast v0, Lnz1;

    iget-object v2, v0, Lnz1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, LmX;

    iget-object v0, v0, Lnz1;->a:LkX;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-direct {v3, v4, v0, v6}, LmX;-><init>(III)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    add-int/lit8 p1, p1, -0x1

    goto :goto_5

    :cond_8
    return-void
.end method

.method public final e0(Landroid/view/View;II)V
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p3

    const/4 v0, 0x3

    iget-object v1, p0, LjX;->g:LkX;

    invoke-virtual {v1, v0, p1}, LkX;->a(ILandroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    add-int/2addr p2, p3

    int-to-float p2, p2

    :goto_0
    int-to-float p3, p3

    div-float/2addr p2, p3

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    sub-int/2addr v0, p2

    int-to-float p2, v0

    goto :goto_0

    :goto_1
    invoke-virtual {v1, p1, p2}, LkX;->o(Landroid/view/View;F)V

    const/4 p3, 0x0

    cmpl-float p2, p2, p3

    if-nez p2, :cond_1

    const/4 p2, 0x4

    goto :goto_2

    :cond_1
    const/4 p2, 0x0

    :goto_2
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final f0(Landroid/view/View;FF)V
    .locals 6

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p3

    check-cast p3, LhX;

    iget p3, p3, LhX;->b:F

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    const/4 v1, 0x3

    iget-object v2, p0, LjX;->g:LkX;

    invoke-virtual {v2, v1, p1}, LkX;->a(ILandroid/view/View;)Z

    move-result v1

    const/high16 v3, 0x3f000000    # 0.5f

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    cmpl-float p2, p2, v4

    if-gtz p2, :cond_1

    if-nez p2, :cond_0

    cmpl-float p2, p3, v3

    if-lez p2, :cond_0

    goto :goto_0

    :cond_0
    neg-int p2, v0

    goto :goto_3

    :cond_1
    :goto_0
    const/4 p2, 0x0

    goto :goto_3

    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v1

    cmpg-float v5, p2, v4

    if-ltz v5, :cond_4

    cmpl-float p2, p2, v4

    if-nez p2, :cond_3

    cmpl-float p2, p3, v3

    if-lez p2, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    move p2, v1

    goto :goto_3

    :cond_4
    :goto_2
    sub-int/2addr v1, v0

    goto :goto_1

    :goto_3
    iget-object p3, p0, LjX;->e:LDn2;

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p1

    invoke-virtual {p3, p2, p1}, LDn2;->p(II)Z

    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final r(ILandroid/view/View;)I
    .locals 2

    const/4 v0, 0x3

    iget-object v1, p0, LjX;->g:LkX;

    invoke-virtual {v1, v0, p2}, LkX;->a(ILandroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result p2

    neg-int p2, p2

    const/4 v0, 0x0

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result p2

    sub-int p2, v0, p2

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    return p1
.end method

.method public final s(ILandroid/view/View;)I
    .locals 0

    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    move-result p1

    return p1
.end method

.method public final u0(ILandroid/view/View;)Z
    .locals 1

    invoke-static {p2}, LkX;->l(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget p1, p0, LjX;->d:I

    iget-object v0, p0, LjX;->g:LkX;

    invoke-virtual {v0, p1, p2}, LkX;->a(ILandroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v0, p2}, LkX;->f(Landroid/view/View;)I

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
