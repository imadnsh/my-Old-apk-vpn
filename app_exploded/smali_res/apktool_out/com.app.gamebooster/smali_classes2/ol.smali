.class public final Lol;
.super Lg11;
.source "SourceFile"


# instance fields
.field public a:Lna2;

.field public final synthetic b:Lpl;


# direct methods
.method public constructor <init>(Lpl;)V
    .locals 0

    iput-object p1, p0, Lol;->b:Lpl;

    invoke-direct {p0}, Lg11;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAttach()V
    .locals 1

    iget-object v0, p0, Lol;->b:Lpl;

    iput-object p0, v0, Lpl;->a:Lol;

    iget-object v0, v0, Lpl;->b:LQA;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lol;->r0()V

    :cond_0
    return-void
.end method

.method public final onDetach()V
    .locals 3

    iget-object v0, p0, Lol;->b:Lpl;

    iget-object v1, v0, Lpl;->a:Lol;

    const/4 v2, 0x0

    if-ne v1, p0, :cond_0

    iput-object v2, v0, Lpl;->a:Lol;

    :cond_0
    iget-object v0, p0, Lol;->a:Lna2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lna2;->b()V

    :cond_1
    iput-object v2, p0, Lol;->a:Lna2;

    return-void
.end method

.method public final r0()V
    .locals 6

    new-instance v0, LS;

    const/4 v1, 0x1

    iget-object v2, p0, Lol;->b:Lpl;

    invoke-direct {v0, v1, p0, v2}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget v2, v1, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getRectManager()LkE1;

    move-result-object v1

    iget-object v3, v1, LkE1;->b:Loa2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v3, Loa2;->a:Lp31;

    new-instance v5, Lna2;

    invoke-direct {v5, v3, v2, p0, v0}, Lna2;-><init>(Loa2;ILol;LS;)V

    invoke-virtual {v4, v2}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {v4, v2, v5}, Lp31;->i(ILjava/lang/Object;)V

    move-object v0, v5

    :cond_0
    check-cast v0, Lna2;

    if-eq v0, v5, :cond_2

    :goto_0
    iget-object v3, v0, Lna2;->d:Lna2;

    if-eqz v3, :cond_1

    move-object v0, v3

    goto :goto_0

    :cond_1
    iput-object v5, v0, Lna2;->d:Lna2;

    :cond_2
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-boolean v0, v0, Landroidx/compose/ui/node/LayoutNode;->h:Z

    const/4 v3, 0x1

    if-eqz v0, :cond_3

    iget-object v0, v1, LkE1;->a:LH9;

    invoke-virtual {v0, v2, v3}, LH9;->w(IZ)V

    :cond_3
    iput-boolean v3, v1, LkE1;->d:Z

    invoke-virtual {v1}, LkE1;->i()V

    iput-object v5, p0, Lol;->a:Lna2;

    return-void
.end method
