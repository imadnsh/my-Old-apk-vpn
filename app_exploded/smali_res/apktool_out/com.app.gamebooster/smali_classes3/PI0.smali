.class public final LPI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LPI0;->a:I

    iput-object p1, p0, LPI0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method private final b(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method private final c(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method private final d(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 3

    iget v0, p0, LPI0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, LPI0;->b:Ljava/lang/Object;

    check-cast p1, Li42;

    new-instance v0, Lc42;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lc42;-><init>(Li42;I)V

    iput-object v0, p1, Li42;->B:Lc42;

    const-wide/16 v1, 0x96

    invoke-virtual {v0, v1, v2}, Landroid/view/animation/Animation;->setDuration(J)V

    iget-object v0, p1, Li42;->t:LLw;

    const/4 v1, 0x0

    iput-object v1, v0, LLw;->a:Landroid/view/animation/Animation$AnimationListener;

    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    iget-object v0, p1, Li42;->t:LLw;

    iget-object p1, p1, Li42;->B:Lc42;

    invoke-virtual {v0, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void

    :pswitch_0
    iget-object p1, p0, LPI0;->b:Ljava/lang/Object;

    check-cast p1, LnC1;

    iget-boolean v0, p1, Li42;->c:Z

    if-eqz v0, :cond_1

    iget-object v0, p1, Li42;->z:LSw;

    const/16 v1, 0xff

    invoke-virtual {v0, v1}, LSw;->setAlpha(I)V

    iget-object v0, p1, Li42;->z:LSw;

    invoke-virtual {v0}, LSw;->start()V

    iget-boolean v0, p1, Li42;->E:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, Li42;->b:Lg42;

    if-eqz v0, :cond_0

    check-cast v0, Lzg;

    iget-object v1, v0, Lzg;->b:Ljava/lang/Object;

    check-cast v1, LS92;

    iget-object v0, v0, Lzg;->c:Ljava/lang/Object;

    check-cast v0, LnC1;

    invoke-static {v1, v0}, Lcom/facebook/react/views/swiperefresh/SwipeRefreshLayoutManager;->a(LS92;LnC1;)V

    :cond_0
    iget-object v0, p1, Li42;->t:LLw;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v0

    iput v0, p1, Li42;->n:I

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Li42;->l()V

    :goto_0
    return-void

    :pswitch_1
    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LPI0;->b:Ljava/lang/Object;

    check-cast p1, LmN1;

    invoke-virtual {p1}, LmN1;->getFragment$react_native_screens_release()LaN1;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LRM1;->k(Z)V

    invoke-virtual {p1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    instance-of v1, v0, LWM1;

    if-eqz v1, :cond_3

    check-cast v0, LWM1;

    iget-boolean v1, v0, LWM1;->n:Z

    if-nez v1, :cond_3

    invoke-virtual {v0}, LWM1;->k()V

    :cond_3
    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object p1

    iget-boolean v0, p1, LDM1;->q:Z

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    iput-boolean v0, p1, LDM1;->q:Z

    invoke-static {p1}, LDM1;->b(Landroid/view/ViewGroup;)V

    :goto_2
    return-void

    :pswitch_2
    const-string v0, "anim"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LPI0;->b:Ljava/lang/Object;

    check-cast p1, LRI0;

    check-cast p1, LTe;

    invoke-virtual {p1}, LTe;->i()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 1

    iget v0, p0, LPI0;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    return-void

    :pswitch_1
    const-string v0, "animation"

    :goto_0
    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_2
    const-string v0, "anim"

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    iget v0, p0, LPI0;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    return-void

    :pswitch_1
    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LPI0;->b:Ljava/lang/Object;

    check-cast p1, LmN1;

    invoke-virtual {p1}, LmN1;->getFragment$react_native_screens_release()LaN1;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LRM1;->k(Z)V

    return-void

    :pswitch_2
    const-string v0, "anim"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
