.class public final LM42;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements Lze2;


# instance fields
.field public a:Llt2;

.field public b:Llt2;

.field public c:Llt2;

.field public d:LYt2;

.field public e:LXt2;


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 1

    const-string v0, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    return-object v0
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 6

    iget-object v0, p0, LM42;->b:Llt2;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Llt2;->d(LcR;LbJ0;)I

    move-result v0

    iget-object v1, p0, LM42;->a:Llt2;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-interface {v1, p1, v2}, Llt2;->d(LcR;LbJ0;)I

    move-result v1

    sub-int/2addr v0, v1

    iget-object v1, p0, LM42;->b:Llt2;

    invoke-interface {v1, p1}, Llt2;->a(LcR;)I

    move-result v1

    iget-object v2, p0, LM42;->a:Llt2;

    invoke-interface {v2, p1}, Llt2;->a(LcR;)I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, LM42;->b:Llt2;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v3

    invoke-interface {v2, p1, v3}, Llt2;->b(LcR;LbJ0;)I

    move-result v2

    iget-object v3, p0, LM42;->a:Llt2;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v4

    invoke-interface {v3, p1, v4}, Llt2;->b(LcR;LbJ0;)I

    move-result v3

    sub-int/2addr v2, v3

    iget-object v3, p0, LM42;->b:Llt2;

    invoke-interface {v3, p1}, Llt2;->c(LcR;)I

    move-result v3

    iget-object v4, p0, LM42;->a:Llt2;

    invoke-interface {v4, p1}, Llt2;->c(LcR;)I

    move-result v4

    sub-int/2addr v3, v4

    add-int/2addr v2, v0

    add-int/2addr v3, v1

    neg-int v4, v2

    neg-int v5, v3

    invoke-static {v4, v5, p3, p4}, LtE;->i(IIJ)J

    move-result-wide v4

    invoke-interface {p2, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v4, p2, Leo1;->a:I

    add-int/2addr v4, v2

    invoke-static {v4, p3, p4}, LtE;->g(IJ)I

    move-result v2

    iget v4, p2, Leo1;->b:I

    add-int/2addr v4, v3

    invoke-static {v4, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, LZw0;

    const/4 v3, 0x0

    invoke-direct {p4, p2, v0, v1, v3}, LZw0;-><init>(Leo1;III)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v2, p3, p2, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final onAttach()V
    .locals 3

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    sget-object v1, LXt2;->w:Ljava/util/WeakHashMap;

    invoke-static {v0}, Lyj1;->l(Landroid/view/View;)LXt2;

    move-result-object v1

    invoke-virtual {v1, v0}, LXt2;->a(Landroid/view/View;)V

    iget-object v0, p0, LM42;->d:LYt2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LXt2;->c:LHb;

    iget-object v2, p0, LM42;->c:Llt2;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    iput-object v0, p0, LM42;->c:Llt2;

    invoke-virtual {p0}, LM42;->r0()V

    :cond_0
    iput-object v1, p0, LM42;->e:LXt2;

    new-instance v0, LVw0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LVw0;-><init>(LM42;I)V

    const-string v1, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    invoke-static {p0, v1, v0}, LGz0;->b0(LJQ;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0}, LM42;->r0()V

    invoke-super {p0}, Lg11;->onAttach()V

    return-void
.end method

.method public final onDetach()V
    .locals 3

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LM42;->e:LXt2;

    if-eqz v1, :cond_0

    iget v2, v1, LXt2;->u:I

    add-int/lit8 v2, v2, -0x1

    iput v2, v1, LXt2;->u:I

    if-nez v2, :cond_0

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-static {v0, v2}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    iget-object v1, v1, LXt2;->v:LXw0;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_0
    iget-object v0, p0, LM42;->a:Llt2;

    iput-object v0, p0, LM42;->b:Llt2;

    new-instance v0, LVw0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LVw0;-><init>(LM42;I)V

    const-string v1, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    invoke-static {p0, v1, v0}, LGz0;->d0(LJQ;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final onReset()V
    .locals 1

    invoke-super {p0}, Lg11;->onReset()V

    sget-object v0, LQF0;->e:Lx80;

    iput-object v0, p0, LM42;->a:Llt2;

    return-void
.end method

.method public final r0()V
    .locals 3

    iget-object v0, p0, LM42;->a:Llt2;

    iget-object v1, p0, LM42;->c:Llt2;

    new-instance v2, LSi2;

    invoke-direct {v2, v0, v1}, LSi2;-><init>(Llt2;Llt2;)V

    iput-object v2, p0, LM42;->b:Llt2;

    new-instance v0, LVw0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LVw0;-><init>(LM42;I)V

    const-string v1, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    invoke-static {p0, v1, v0}, LGz0;->d0(LJQ;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    return-void
.end method
