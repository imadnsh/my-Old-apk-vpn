.class public final LcA1;
.super LEc0;
.source "SourceFile"

# interfaces
.implements LIF;


# instance fields
.field public final synthetic d:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final synthetic e:LdA1;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/events/EventDispatcher;LdA1;)V
    .locals 0

    iput-object p1, p0, LcA1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    iput-object p2, p0, LcA1;->e:LdA1;

    new-instance p1, LYz1;

    invoke-direct {p1}, Landroid/graphics/drawable/Drawable;-><init>()V

    invoke-direct {p0, p1}, LEc0;-><init>(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    const-string p1, "id"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 11

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "throwable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LcA1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LcA1;->e:LdA1;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v3

    new-instance v1, Lqr0;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v1 .. v10}, Lqr0;-><init>(IIILjava/lang/String;Ljava/lang/String;IIII)V

    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final j(Ljava/lang/String;Ljava/lang/Object;Landroid/graphics/drawable/Animatable;)V
    .locals 10

    check-cast p2, Lir0;

    const-string p3, "id"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_1

    iget-object p1, p0, LcA1;->e:LdA1;

    invoke-virtual {p1}, LdA1;->getImageSource$ReactAndroid_release()LMr0;

    move-result-object p3

    if-eqz p3, :cond_1

    iget-object p3, p0, LcA1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz p3, :cond_1

    invoke-static {p1}, LLV1;->F(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {p1}, LdA1;->getImageSource$ReactAndroid_release()LMr0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LMr0;->a:Ljava/lang/String;

    :goto_0
    move-object v5, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    invoke-interface {p2}, Lir0;->getWidth()I

    move-result v6

    invoke-interface {p2}, Lir0;->getHeight()I

    move-result v7

    new-instance v0, Lqr0;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v9}, Lqr0;-><init>(IIILjava/lang/String;Ljava/lang/String;IIII)V

    invoke-interface {p3, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    invoke-static {p1}, LLV1;->F(Landroid/view/View;)I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    new-instance v0, Lqr0;

    const/4 v1, 0x3

    invoke-direct {v0, p2, p1, v1}, Lqr0;-><init>(III)V

    invoke-interface {p3, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    return-void
.end method

.method public final l(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    const-string p1, "id"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LcA1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p2, p0, LcA1;->e:LdA1;

    invoke-static {p2}, LLV1;->F(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    new-instance v1, Lqr0;

    const/4 v2, 0x4

    invoke-direct {v1, v0, p2, v2}, Lqr0;-><init>(III)V

    invoke-interface {p1, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method

.method public final onLevelChange(I)Z
    .locals 13

    iget-object v0, p0, LcA1;->d:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz v0, :cond_0

    iget-object v1, p0, LcA1;->e:LdA1;

    invoke-virtual {v1}, LdA1;->getImageSource$ReactAndroid_release()LMr0;

    move-result-object v2

    if-nez v2, :cond_1

    :cond_0
    move v11, p1

    goto :goto_2

    :cond_1
    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v4

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {v1}, LdA1;->getImageSource$ReactAndroid_release()LMr0;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v1, v1, LMr0;->a:Ljava/lang/String;

    :goto_0
    move-object v8, v1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    new-instance v3, Lqr0;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x5

    const/4 v7, 0x0

    const/16 v12, 0x2710

    move v11, p1

    invoke-direct/range {v3 .. v12}, Lqr0;-><init>(IIILjava/lang/String;Ljava/lang/String;IIII)V

    invoke-interface {v0, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :goto_2
    invoke-super {p0, v11}, LEc0;->onLevelChange(I)Z

    move-result p1

    return p1
.end method

.method public final p(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "throwable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
