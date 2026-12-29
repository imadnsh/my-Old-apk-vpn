.class public final LGM1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# instance fields
.field public final a:LaN1;

.field public final b:LOw2;

.field public final c:LEM1;

.field public d:LFM1;


# direct methods
.method public constructor <init>(LaN1;LOw2;LEM1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGM1;->a:LaN1;

    iput-object p2, p0, LGM1;->b:LOw2;

    iput-object p3, p0, LGM1;->c:LEM1;

    sget-object p1, LFM1;->a:LFM1;

    iput-object p1, p0, LGM1;->d:LFM1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, LGM1;->d:LFM1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    sget-object v0, LFM1;->c:LFM1;

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    sget-object v0, LFM1;->c:LFM1;

    goto :goto_0

    :cond_2
    sget-object v0, LFM1;->b:LFM1;

    :goto_0
    iput-object v0, p0, LGM1;->d:LFM1;

    return-void
.end method

.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 7

    iget-object v0, p0, LGM1;->b:LOw2;

    iget-object v1, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v1, LDM1;

    const-string v2, "animation"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LGM1;->d:LFM1;

    sget-object v3, LFM1;->b:LFM1;

    if-ne v2, v3, :cond_5

    invoke-virtual {p0}, LGM1;->a()V

    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    iget-object p1, p0, LGM1;->c:LEM1;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    invoke-virtual {v1}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v4, Lr52;

    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v6, 0xf

    invoke-direct {v4, v5, v1, v6}, Lr52;-><init>(III)V

    invoke-interface {v2, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {v1}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v4, Lr52;

    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v6, 0xe

    invoke-direct {v4, v5, v1, v6}, Lr52;-><init>(III)V

    invoke-interface {v2, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    :goto_0
    sget-object v1, LEM1;->b:LEM1;

    const/4 v2, 0x0

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    move v3, v2

    :goto_1
    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {v0, p1, v3, v3}, LOw2;->l(FZZ)V

    iget-object p1, p0, LGM1;->a:LaN1;

    invoke-interface {p1}, LbN1;->getScreen()LDM1;

    move-result-object p1

    iget-boolean v0, p1, LDM1;->q:Z

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    iput-boolean v2, p1, LDM1;->q:Z

    invoke-static {p1}, LDM1;->b(Landroid/view/ViewGroup;)V

    :cond_5
    :goto_2
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 7

    iget-object v0, p0, LGM1;->b:LOw2;

    iget-object v1, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v1, LDM1;

    const-string v2, "animation"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LGM1;->d:LFM1;

    sget-object v2, LFM1;->a:LFM1;

    if-ne p1, v2, :cond_4

    invoke-virtual {p0}, LGM1;->a()V

    iget-object p1, p0, LGM1;->c:LEM1;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    invoke-virtual {v1}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v4, Lr52;

    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v6, 0x12

    invoke-direct {v4, v5, v1, v6}, Lr52;-><init>(III)V

    invoke-interface {v2, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {v1}, LDM1;->getReactEventDispatcher()Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v4, Lr52;

    invoke-static {v1}, LLV1;->F(Landroid/view/View;)I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v6, 0x11

    invoke-direct {v4, v5, v1, v6}, Lr52;-><init>(III)V

    invoke-interface {v2, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    :goto_0
    sget-object v1, LEM1;->b:LEM1;

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    :goto_1
    const/4 p1, 0x0

    invoke-virtual {v0, p1, v3, v3}, LOw2;->l(FZZ)V

    :cond_4
    return-void
.end method
