.class public final LLa0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LYa0;
.implements Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/ViewTreeObserver;

.field public final c:LKa0;

.field public final d:LKa0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lg11;-><init>()V

    new-instance v0, LKa0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LKa0;-><init>(LLa0;I)V

    iput-object v0, p0, LLa0;->c:LKa0;

    new-instance v0, LKa0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LKa0;-><init>(LLa0;I)V

    iput-object v0, p0, LLa0;->d:LKa0;

    return-void
.end method


# virtual methods
.method public final o(LWa0;)V
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, LWa0;->b(Z)V

    iget-object v0, p0, LLa0;->c:LKa0;

    invoke-interface {p1, v0}, LWa0;->a(LKa0;)V

    iget-object v0, p0, LLa0;->d:LKa0;

    invoke-interface {p1, v0}, LWa0;->d(LKa0;)V

    return-void
.end method

.method public final onAttach()V
    .locals 1

    invoke-super {p0}, Lg11;->onAttach()V

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iput-object v0, p0, LLa0;->b:Landroid/view/ViewTreeObserver;

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    return-void
.end method

.method public final onDetach()V
    .locals 2

    iget-object v0, p0, LLa0;->b:Landroid/view/ViewTreeObserver;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LLa0;->b:Landroid/view/ViewTreeObserver;

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    iput-object v0, p0, LLa0;->a:Landroid/view/View;

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final onGlobalFocusChanged(Landroid/view/View;Landroid/view/View;)V
    .locals 6

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-nez v0, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-static {p0}, Lrh0;->i(Lg11;)Landroid/view/View;

    move-result-object v0

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getFocusOwner()LTa0;

    move-result-object v1

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    if-ne p1, v5, :cond_1

    move p1, v3

    goto :goto_1

    :cond_1
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_0

    :cond_2
    move p1, v4

    :goto_1
    if-eqz p2, :cond_4

    invoke-virtual {p2, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    :goto_2
    if-eqz v2, :cond_4

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    if-ne v2, v5, :cond_3

    move v0, v3

    goto :goto_3

    :cond_3
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_2

    :cond_4
    move v0, v4

    :goto_3
    if-eqz p1, :cond_5

    if-eqz v0, :cond_5

    iput-object p2, p0, LLa0;->a:Landroid/view/View;

    return-void

    :cond_5
    if-eqz v0, :cond_7

    iput-object p2, p0, LLa0;->a:Landroid/view/View;

    invoke-virtual {p0}, LLa0;->r0()Ljb0;

    move-result-object p1

    invoke-virtual {p1}, Ljb0;->w0()Leb0;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_8

    if-eq p2, v3, :cond_8

    const/4 v0, 0x2

    if-eq p2, v0, :cond_8

    const/4 v0, 0x3

    if-ne p2, v0, :cond_6

    invoke-static {p1}, Luh0;->L(Ljb0;)Z

    return-void

    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_7
    const/4 p2, 0x0

    if-eqz p1, :cond_9

    iput-object p2, p0, LLa0;->a:Landroid/view/View;

    invoke-virtual {p0}, LLa0;->r0()Ljb0;

    move-result-object p1

    invoke-virtual {p1}, Ljb0;->w0()Leb0;

    move-result-object p1

    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    if-eqz p1, :cond_8

    const/16 p1, 0x8

    check-cast v1, LVa0;

    invoke-virtual {v1, p1, v4, v4}, LVa0;->b(IZZ)Z

    :cond_8
    :goto_4
    return-void

    :cond_9
    iput-object p2, p0, LLa0;->a:Landroid/view/View;

    return-void
.end method

.method public final r0()Ljb0;
    .locals 10

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitLocalDescendants called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    and-int/lit16 v1, v1, 0x400

    if-eqz v1, :cond_a

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/lit16 v3, v3, 0x400

    if-eqz v3, :cond_9

    const/4 v3, 0x0

    move-object v4, v0

    move-object v5, v3

    :goto_1
    if-eqz v4, :cond_9

    instance-of v6, v4, Ljb0;

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    check-cast v4, Ljb0;

    if-eqz v2, :cond_1

    return-object v4

    :cond_1
    move v2, v7

    goto :goto_4

    :cond_2
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_8

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_8

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    move v8, v1

    :goto_2
    if-eqz v6, :cond_7

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit16 v9, v9, 0x400

    if-eqz v9, :cond_6

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v7, :cond_3

    move-object v4, v6

    goto :goto_3

    :cond_3
    if-nez v5, :cond_4

    new-instance v5, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v5, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_5
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_3
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_2

    :cond_7
    if-ne v8, v7, :cond_8

    goto :goto_1

    :cond_8
    :goto_4
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_1

    :cond_9
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Could not find focus target of embedded view wrapper"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
