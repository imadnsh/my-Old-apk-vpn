.class public final LaC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I)V
    .locals 0

    iput p2, p0, LaC1;->a:I

    iput-object p1, p0, LaC1;->b:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 3

    iget v0, p0, LaC1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LaC1;->b:Landroid/view/View;

    check-cast p1, LlU0;

    const/4 v0, 0x1

    invoke-static {p1, v0}, LGa2;->g0(LlU0;Z)V

    return-void

    :pswitch_0
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LaC1;->b:Landroid/view/View;

    check-cast p1, Landroid/widget/FrameLayout;

    check-cast p1, LTB1;

    invoke-interface {p1}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object p1

    const/4 v0, 0x1

    iput-boolean v0, p1, LYB1;->d:Z

    return-void

    :pswitch_1
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LaC1;->b:Landroid/view/View;

    check-cast v0, Landroid/widget/FrameLayout;

    sget-object v1, LvN1;->f:LvN1;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    iget v0, p0, LaC1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LaC1;->b:Landroid/view/View;

    check-cast p1, LlU0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LGa2;->g0(LlU0;Z)V

    return-void

    :pswitch_0
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LaC1;->b:Landroid/view/View;

    check-cast p1, Landroid/widget/FrameLayout;

    move-object v0, p1

    check-cast v0, LTB1;

    invoke-interface {v0}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object v0

    const/4 v1, 0x1

    iput-boolean v1, v0, LYB1;->e:Z

    invoke-static {p1}, LbC1;->l(Landroid/view/ViewGroup;)V

    return-void

    :pswitch_1
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LaC1;->b:Landroid/view/View;

    check-cast v0, Landroid/widget/FrameLayout;

    sget-object v1, LvN1;->f:LvN1;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 1

    iget v0, p0, LaC1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animation"

    :goto_0
    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string v0, "animator"

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget v0, p0, LaC1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LaC1;->b:Landroid/view/View;

    check-cast p1, Landroid/widget/FrameLayout;

    check-cast p1, LTB1;

    invoke-interface {p1}, LTB1;->getReactScrollViewScrollState()LYB1;

    move-result-object p1

    const/4 v0, 0x0

    iput-boolean v0, p1, LYB1;->d:Z

    iput-boolean v0, p1, LYB1;->e:Z

    return-void

    :pswitch_1
    const-string v0, "animator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
