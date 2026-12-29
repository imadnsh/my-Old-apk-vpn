.class public final Ljb0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LNC;
.implements LTI0;
.implements Lnd1;
.implements Lk11;
.implements LJQ;


# instance fields
.field public final a:Z

.field public final b:Lkotlin/jvm/functions/Function2;

.field public c:Z

.field public d:Z

.field public final e:I


# direct methods
.method public constructor <init>(IILkotlin/jvm/functions/Function2;)V
    .locals 2

    and-int/lit8 v0, p2, 0x1

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p2, 0x2

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    and-int/lit8 p2, p2, 0x4

    if-eqz p2, :cond_2

    const/4 p3, 0x0

    :cond_2
    invoke-direct {p0}, Lg11;-><init>()V

    iput-boolean v1, p0, Ljb0;->a:Z

    iput-object p3, p0, Ljb0;->b:Lkotlin/jvm/functions/Function2;

    iput p1, p0, Ljb0;->e:I

    return-void
.end method

.method public static synthetic z0(Ljb0;)Z
    .locals 1

    const/4 v0, 0x7

    invoke-virtual {p0, v0}, Ljb0;->y0(I)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final E()V
    .locals 0

    invoke-virtual {p0}, Ljb0;->x0()V

    return-void
.end method

.method public final N(LYI0;)V
    .locals 0

    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onDetach()V
    .locals 4

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v1, :cond_1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    invoke-static {p0}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-boolean v2, v2, Ljb0;->a:Z

    if-ne v2, v1, :cond_2

    check-cast v0, LVa0;

    iget-object v1, v0, LVa0;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->C()Z

    iget-object v0, v0, LVa0;->d:LQa0;

    invoke-virtual {v0}, LQa0;->a()V

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    const/16 v2, 0x8

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v1, v3}, LVa0;->b(IZZ)Z

    iget-boolean v1, p0, Ljb0;->a:Z

    if-eqz v1, :cond_4

    iget-object v1, v0, LVa0;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->C()Z

    :cond_4
    iget-object v0, v0, LVa0;->d:LQa0;

    invoke-virtual {v0}, LQa0;->a()V

    return-void
.end method

.method public final onReset()V
    .locals 3

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Leb0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    const/16 v1, 0x8

    check-cast v0, LVa0;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2, v2}, LVa0;->b(IZZ)Z

    :cond_0
    return-void
.end method

.method public final r0(I)Z
    .locals 2

    invoke-static {p0, p1}, Luh0;->K(Ljb0;I)LjI;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_3

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v1, 0x2

    if-eq p1, v1, :cond_1

    const/4 v0, 0x3

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    return v0

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_3
    invoke-static {p0}, Luh0;->L(Ljb0;)Z

    move-result p1

    return p1
.end method

.method public final s0(Leb0;Leb0;)V
    .locals 11

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v1

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Ljb0;->b:Lkotlin/jvm/functions/Function2;

    if-eqz v2, :cond_0

    invoke-interface {v2, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object p1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "visitAncestors called on an unattached node"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_e

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->g:Ljava/lang/Object;

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x1400

    const/4 v5, 0x0

    if-eqz v4, :cond_c

    :goto_1
    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x1400

    if-eqz v4, :cond_b

    if-eq v2, p1, :cond_2

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_2

    goto/16 :goto_6

    :cond_2
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x1000

    if-eqz v4, :cond_b

    move-object v4, v2

    move-object v6, v5

    :goto_2
    if-eqz v4, :cond_b

    instance-of v7, v4, LIa0;

    if-eqz v7, :cond_4

    check-cast v4, LIa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v7

    if-eq v1, v7, :cond_3

    goto :goto_5

    :cond_3
    invoke-interface {v4, p2}, LIa0;->q(Leb0;)V

    goto :goto_5

    :cond_4
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x1000

    if-eqz v7, :cond_a

    instance-of v7, v4, LLQ;

    if-eqz v7, :cond_a

    move-object v7, v4

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_3
    const/4 v9, 0x1

    if-eqz v7, :cond_9

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x1000

    if-eqz v10, :cond_8

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v9, :cond_5

    move-object v4, v7

    goto :goto_4

    :cond_5
    if-nez v6, :cond_6

    new-instance v6, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v6, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v5

    :cond_7
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_4
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_3

    :cond_9
    if-ne v8, v9, :cond_a

    goto :goto_2

    :cond_a
    :goto_5
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_b
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    goto :goto_1

    :cond_c
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_d

    iget-object v2, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_d

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto/16 :goto_0

    :cond_d
    move-object v2, v5

    goto/16 :goto_0

    :cond_e
    :goto_6
    return-void
.end method

.method public final t0()LXa0;
    .locals 12

    new-instance v0, LXa0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LXa0;->a:Z

    sget-object v2, LZa0;->b:LZa0;

    iput-object v2, v0, LXa0;->b:LZa0;

    iput-object v2, v0, LXa0;->c:LZa0;

    iput-object v2, v0, LXa0;->d:LZa0;

    iput-object v2, v0, LXa0;->e:LZa0;

    iput-object v2, v0, LXa0;->f:LZa0;

    iput-object v2, v0, LXa0;->g:LZa0;

    iput-object v2, v0, LXa0;->h:LZa0;

    iput-object v2, v0, LXa0;->i:LZa0;

    sget-object v2, LqL;->w:LqL;

    iput-object v2, v0, LXa0;->j:LEI0;

    sget-object v2, LqL;->x:LqL;

    iput-object v2, v0, LXa0;->k:LEI0;

    sget-object v2, LZ81;->e:LiE1;

    iput-object v2, v0, LXa0;->l:LiE1;

    iget v2, p0, Ljb0;->e:I

    const/4 v3, 0x0

    if-ne v2, v1, :cond_0

    move v2, v1

    goto :goto_1

    :cond_0
    if-nez v2, :cond_2

    sget-object v2, LTC;->m:LD02;

    invoke-static {p0, v2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKw0;

    check-cast v2, LLw0;

    iget-object v2, v2, LLw0;->a:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJw0;

    iget v2, v2, LJw0;->a:I

    if-ne v2, v1, :cond_1

    move v2, v1

    goto :goto_0

    :cond_1
    move v2, v3

    :goto_0
    xor-int/2addr v2, v1

    goto :goto_1

    :cond_2
    const/4 v4, 0x2

    if-ne v2, v4, :cond_10

    move v2, v3

    :goto_1
    iput-boolean v2, v0, LXa0;->a:Z

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, "visitAncestors called on an unattached node"

    invoke-static {v4}, Lsw0;->b(Ljava/lang/String;)V

    :cond_3
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    :goto_2
    if-eqz v5, :cond_f

    iget-object v6, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v6, v6, LqN;->g:Ljava/lang/Object;

    check-cast v6, Lg11;

    invoke-virtual {v6}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0xc00

    const/4 v7, 0x0

    if-eqz v6, :cond_d

    :goto_3
    if-eqz v4, :cond_d

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0xc00

    if-eqz v6, :cond_c

    if-eq v4, v2, :cond_4

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_4

    goto/16 :goto_8

    :cond_4
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x800

    if-eqz v6, :cond_c

    move-object v6, v4

    move-object v8, v7

    :goto_4
    if-eqz v6, :cond_c

    instance-of v9, v6, LYa0;

    if-eqz v9, :cond_5

    check-cast v6, LYa0;

    invoke-interface {v6, v0}, LYa0;->o(LWa0;)V

    goto :goto_7

    :cond_5
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit16 v9, v9, 0x800

    if-eqz v9, :cond_b

    instance-of v9, v6, LLQ;

    if-eqz v9, :cond_b

    move-object v9, v6

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    move v10, v3

    :goto_5
    if-eqz v9, :cond_a

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/lit16 v11, v11, 0x800

    if-eqz v11, :cond_9

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v1, :cond_6

    move-object v6, v9

    goto :goto_6

    :cond_6
    if-nez v8, :cond_7

    new-instance v8, LX31;

    const/16 v11, 0x10

    new-array v11, v11, [Lg11;

    invoke-direct {v8, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v6, :cond_8

    invoke-virtual {v8, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v7

    :cond_8
    invoke-virtual {v8, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_6
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_5

    :cond_a
    if-ne v10, v1, :cond_b

    goto :goto_4

    :cond_b
    :goto_7
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_4

    :cond_c
    invoke-virtual {v4}, Lg11;->getParent$ui()Lg11;

    move-result-object v4

    goto :goto_3

    :cond_d
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    if-eqz v5, :cond_e

    iget-object v4, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v4, :cond_e

    iget-object v4, v4, LqN;->f:Ljava/lang/Object;

    check-cast v4, Lw52;

    goto/16 :goto_2

    :cond_e
    move-object v4, v7

    goto/16 :goto_2

    :cond_f
    :goto_8
    return-object v0

    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unknown Focusability"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final u0(LYI0;)LiE1;
    .locals 4

    invoke-virtual {p0}, Ljb0;->t0()LXa0;

    move-result-object v0

    iget-object v0, v0, LXa0;->l:LiE1;

    sget-object v1, LZ81;->e:LiE1;

    const-wide/16 v2, 0x0

    if-eq v0, v1, :cond_1

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    invoke-static {p0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v1

    invoke-interface {p1, v1, v2, v3}, LYI0;->A(LYI0;J)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LiE1;->i(J)LiE1;

    move-result-object p1

    return-object p1

    :cond_1
    if-eqz p1, :cond_2

    invoke-static {p0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object p1

    return-object p1

    :cond_2
    invoke-static {p0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object p1

    iget-wide v0, p1, Leo1;->c:J

    invoke-static {v0, v1}, LH02;->c0(J)J

    move-result-wide v0

    invoke-static {v2, v3, v0, v1}, LUv2;->g(JJ)LiE1;

    move-result-object p1

    return-object p1
.end method

.method public final v0()LvL0;
    .locals 7

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitAncestors called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    :goto_0
    const/4 v2, 0x0

    if-eqz v1, :cond_d

    iget-object v3, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v3, v3, LqN;->g:Ljava/lang/Object;

    check-cast v3, Lg11;

    invoke-virtual {v3}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    const v4, 0x800020

    and-int/2addr v3, v4

    if-eqz v3, :cond_b

    :goto_1
    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v4

    if-eqz v3, :cond_a

    const/high16 v3, 0x800000

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/2addr v3, v5

    if-eqz v3, :cond_5

    instance-of v1, v0, LvL0;

    if-eqz v1, :cond_1

    goto :goto_3

    :cond_1
    instance-of v1, v0, LLQ;

    if-eqz v1, :cond_4

    check-cast v0, LLQ;

    iget-object v0, v0, LLQ;->b:Lg11;

    move-object v1, v2

    :goto_2
    if-eqz v0, :cond_3

    instance-of v3, v0, LvL0;

    if-eqz v3, :cond_2

    move-object v1, v0

    :cond_2
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v1

    goto :goto_3

    :cond_4
    move-object v0, v2

    :goto_3
    check-cast v0, LvL0;

    if-eqz v0, :cond_d

    return-object v0

    :cond_5
    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/lit8 v3, v3, 0x20

    if-eqz v3, :cond_a

    instance-of v3, v0, Lk11;

    if-eqz v3, :cond_6

    move-object v5, v0

    goto :goto_5

    :cond_6
    instance-of v3, v0, LLQ;

    if-eqz v3, :cond_8

    move-object v3, v0

    check-cast v3, LLQ;

    iget-object v3, v3, LLQ;->b:Lg11;

    move-object v5, v2

    :goto_4
    if-eqz v3, :cond_9

    instance-of v6, v3, Lk11;

    if-eqz v6, :cond_7

    move-object v5, v3

    :cond_7
    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    goto :goto_4

    :cond_8
    move-object v5, v2

    :cond_9
    :goto_5
    check-cast v5, Lk11;

    if-eqz v5, :cond_a

    invoke-interface {v5}, Lk11;->y()LeZ;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_a
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_b
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_c

    iget-object v0, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_c

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_c
    move-object v0, v2

    goto/16 :goto_0

    :cond_d
    return-object v2
.end method

.method public final w0()Leb0;
    .locals 9

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Leb0;->c:Leb0;

    return-object v0

    :cond_0
    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Leb0;->c:Leb0;

    return-object v0

    :cond_1
    if-ne p0, v0, :cond_2

    sget-object v0, Leb0;->a:Leb0;

    return-object v0

    :cond_2
    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "visitAncestors called on an unattached node"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_3
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_e

    iget-object v2, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v2, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit16 v2, v2, 0x400

    const/4 v3, 0x0

    if-eqz v2, :cond_c

    :goto_1
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/lit16 v2, v2, 0x400

    if-eqz v2, :cond_b

    move-object v2, v1

    move-object v4, v3

    :goto_2
    if-eqz v2, :cond_b

    instance-of v5, v2, Ljb0;

    if-eqz v5, :cond_4

    check-cast v2, Ljb0;

    if-ne p0, v2, :cond_a

    sget-object v0, Leb0;->b:Leb0;

    return-object v0

    :cond_4
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_a

    instance-of v5, v2, LLQ;

    if-eqz v5, :cond_a

    move-object v5, v2

    check-cast v5, LLQ;

    iget-object v5, v5, LLQ;->b:Lg11;

    const/4 v6, 0x0

    :goto_3
    const/4 v7, 0x1

    if-eqz v5, :cond_9

    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_8

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v7, :cond_5

    move-object v2, v5

    goto :goto_4

    :cond_5
    if-nez v4, :cond_6

    new-instance v4, LX31;

    const/16 v7, 0x10

    new-array v7, v7, [Lg11;

    invoke-direct {v4, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v2, :cond_7

    invoke-virtual {v4, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v3

    :cond_7
    invoke-virtual {v4, v5}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_4
    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    goto :goto_3

    :cond_9
    if-ne v6, v7, :cond_a

    goto :goto_2

    :cond_a
    invoke-static {v4}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_2

    :cond_b
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_1

    :cond_c
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_d

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v1, :cond_d

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    goto/16 :goto_0

    :cond_d
    move-object v1, v3

    goto/16 :goto_0

    :cond_e
    sget-object v0, Leb0;->c:Leb0;

    return-object v0
.end method

.method public final x0()V
    .locals 4

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lf3;

    const/16 v3, 0x8

    invoke-direct {v2, v3, v0, p0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0, v2}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_3

    check-cast v0, LWa0;

    invoke-interface {v0}, LWa0;->e()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    const/16 v2, 0x8

    invoke-virtual {v0, v2, v1, v1}, LVa0;->b(IZZ)Z

    :cond_2
    :goto_0
    return-void

    :cond_3
    const-string v0, "focusProperties"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final y0(I)Z
    .locals 2

    const-string v0, "FocusTransactions:requestFocus"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Ljb0;->t0()LXa0;

    move-result-object v0

    iget-boolean v0, v0, LXa0;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Ljb0;->r0(I)Z

    move-result p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance v0, Lt8;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, Lt8;-><init>(II)V

    invoke-static {p0, p1, v0}, LY51;->y(Ljb0;ILkotlin/jvm/functions/Function1;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return p1

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method
