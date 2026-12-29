.class public final LM61;
.super Ljg0;
.source "SourceFile"


# static fields
.field public static final O:LH61;


# instance fields
.field public L:Z

.field public M:Z

.field public N:LJ61;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LH61;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LH61;-><init>(I)V

    sput-object v0, LM61;->O:LH61;

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    invoke-super {p0}, Ljg0;->A()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LM61;->L:Z

    iput-boolean v0, p0, LM61;->M:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Ljg0;->y:Z

    return-void
.end method

.method public final D(Ljg0;)Z
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p1, p0, LM61;->M:Z

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public final E(Ljg0;)Z
    .locals 4

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p1}, LJ61;->f(Ljg0;)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    :cond_0
    invoke-super {p0, p1}, Ljg0;->E(Ljg0;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    instance-of v0, p1, LM61;

    const/4 v1, 0x4

    if-eqz v0, :cond_2

    iget v0, p1, Ljg0;->f:I

    if-ne v0, v1, :cond_2

    move-object v0, p1

    check-cast v0, LM61;

    iget-boolean v0, v0, LM61;->M:Z

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-boolean v0, p0, LM61;->M:Z

    iget v2, p1, Ljg0;->f:I

    iget v3, p0, Ljg0;->f:I

    if-ne v3, v1, :cond_3

    if-ne v2, v1, :cond_3

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    if-ne v3, v1, :cond_5

    if-nez v0, :cond_5

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0}, LJ61;->a()Z

    move-result v0

    if-eqz v0, :cond_4

    iget p1, p1, Ljg0;->d:I

    if-lez p1, :cond_5

    :cond_4
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_5
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final J()V
    .locals 8

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    move-wide v2, v0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->setAction(I)V

    iget-object v1, p0, LM61;->N:LJ61;

    iget-object v2, p0, Ljg0;->e:Landroid/view/View;

    invoke-interface {v1, v2, v0}, LJ61;->g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;

    iget v1, p0, Ljg0;->f:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LM61;->N:LJ61;

    invoke-interface {v1}, LJ61;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Ljg0;->e:Landroid/view/View;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->stopNestedScroll()V

    :cond_0
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    return-void
.end method

.method public final t()V
    .locals 0

    invoke-virtual {p0}, LM61;->J()V

    return-void
.end method

.method public final u()V
    .locals 0

    invoke-virtual {p0}, LM61;->J()V

    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 5

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Ljg0;->e:Landroid/view/View;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "accessibility"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v0

    instance-of v1, p2, LEw1;

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x4

    const/4 v3, 0x0

    const/4 v4, 0x2

    if-ne v0, v1, :cond_6

    iget v0, p0, Ljg0;->f:I

    if-nez v0, :cond_1

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p1}, LJ61;->b(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ljg0;->e()V

    goto :goto_0

    :cond_1
    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p2, p1}, LJ61;->g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;

    iget v0, p0, Ljg0;->f:I

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0}, LJ61;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Landroid/view/View;->stopNestedScroll()V

    :cond_2
    iget v0, p0, Ljg0;->f:I

    if-eqz v0, :cond_3

    if-ne v0, v4, :cond_4

    :cond_3
    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p2}, LJ61;->e(Landroid/view/View;)Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-virtual {p0, v3}, Ljg0;->a(Z)V

    :cond_4
    iget p2, p0, Ljg0;->f:I

    if-nez p2, :cond_5

    invoke-virtual {p0}, Ljg0;->e()V

    goto :goto_0

    :cond_5
    invoke-virtual {p0}, Ljg0;->k()V

    :goto_0
    iget-object p2, p0, LM61;->N:LJ61;

    invoke-interface {p2, p1}, LJ61;->i(Landroid/view/MotionEvent;)V

    return-void

    :cond_6
    iget v0, p0, Ljg0;->f:I

    if-eqz v0, :cond_8

    if-ne v0, v4, :cond_7

    goto :goto_1

    :cond_7
    if-ne v0, v2, :cond_d

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p2, p1}, LJ61;->g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;

    return-void

    :cond_8
    :goto_1
    iget-boolean v0, p0, LM61;->L:Z

    if-eqz v0, :cond_a

    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_9

    move-object v0, p2

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_9
    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p2, p1}, LJ61;->g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;

    invoke-virtual {p0, v3}, Ljg0;->a(Z)V

    return-void

    :cond_a
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_b

    move-object v0, p2

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, p0, LM61;->N:LJ61;

    invoke-interface {v0, p2, p1}, LJ61;->g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;

    invoke-virtual {p0, v3}, Ljg0;->a(Z)V

    return-void

    :cond_b
    iget-object p2, p0, LM61;->N:LJ61;

    invoke-interface {p2}, LJ61;->c()Z

    move-result p2

    if-eqz p2, :cond_c

    iget-object p2, p0, LM61;->N:LJ61;

    invoke-interface {p2, p1}, LJ61;->h(Landroid/view/MotionEvent;)V

    return-void

    :cond_c
    iget p2, p0, Ljg0;->f:I

    if-eq p2, v4, :cond_d

    iget-object p2, p0, LM61;->N:LJ61;

    invoke-interface {p2, p1}, LJ61;->b(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_d

    invoke-virtual {p0}, Ljg0;->d()V

    :cond_d
    :goto_2
    return-void
.end method

.method public final x()V
    .locals 2

    iget-object v0, p0, Ljg0;->e:Landroid/view/View;

    instance-of v1, v0, LJ61;

    if-eqz v1, :cond_0

    check-cast v0, LJ61;

    iput-object v0, p0, LM61;->N:LJ61;

    return-void

    :cond_0
    instance-of v1, v0, Lsz1;

    if-eqz v1, :cond_1

    new-instance v1, LI61;

    check-cast v0, Lsz1;

    invoke-direct {v1, p0, v0}, LI61;-><init>(LM61;Lsz1;)V

    iput-object v1, p0, LM61;->N:LJ61;

    return-void

    :cond_1
    instance-of v1, v0, LnC1;

    if-eqz v1, :cond_2

    new-instance v1, LK61;

    check-cast v0, LnC1;

    invoke-direct {v1, p0, v0}, LK61;-><init>(LM61;LnC1;)V

    iput-object v1, p0, LM61;->N:LJ61;

    return-void

    :cond_2
    instance-of v1, v0, LKB1;

    if-eqz v1, :cond_3

    new-instance v0, LH61;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LH61;-><init>(I)V

    iput-object v0, p0, LM61;->N:LJ61;

    return-void

    :cond_3
    instance-of v1, v0, LDz1;

    if-eqz v1, :cond_4

    new-instance v0, LH61;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LH61;-><init>(I)V

    iput-object v0, p0, LM61;->N:LJ61;

    return-void

    :cond_4
    instance-of v1, v0, LGC1;

    if-eqz v1, :cond_5

    new-instance v0, LL61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LM61;->N:LJ61;

    return-void

    :cond_5
    instance-of v0, v0, LTC1;

    if-eqz v0, :cond_6

    new-instance v0, LH61;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LH61;-><init>(I)V

    iput-object v0, p0, LM61;->N:LJ61;

    :cond_6
    return-void
.end method

.method public final y()V
    .locals 1

    sget-object v0, LM61;->O:LH61;

    iput-object v0, p0, LM61;->N:LJ61;

    return-void
.end method
