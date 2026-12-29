.class public abstract Lm91;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA31;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LSc1;->a:LA31;

    new-instance v0, LA31;

    invoke-direct {v0}, LA31;-><init>()V

    sput-object v0, Lm91;->a:LA31;

    return-void
.end method

.method public static final a(Lg11;)V
    .locals 2

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "autoInvalidateInsertedNode called on unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    const/4 v0, -0x1

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lm91;->b(Lg11;II)V

    return-void
.end method

.method public static final b(Lg11;II)V
    .locals 2

    instance-of v0, p0, LLQ;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, LLQ;

    iget v1, v0, LLQ;->a:I

    and-int/2addr v1, p1

    invoke-static {p0, v1, p2}, Lm91;->c(Lg11;II)V

    iget p0, v0, LLQ;->a:I

    not-int p0, p0

    and-int/2addr p0, p1

    iget-object p1, v0, LLQ;->b:Lg11;

    :goto_0
    if-eqz p1, :cond_0

    invoke-static {p1, p0, p2}, Lm91;->b(Lg11;II)V

    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/2addr p1, v0

    invoke-static {p0, p1, p2}, Lm91;->c(Lg11;II)V

    return-void
.end method

.method public static final c(Lg11;II)V
    .locals 9

    if-nez p2, :cond_0

    invoke-virtual {p0}, Lg11;->getShouldAutoInvalidate()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_8

    :cond_0
    and-int/lit8 v0, p1, 0x2

    const/4 v1, 0x2

    if-eqz v0, :cond_1

    instance-of v0, p0, LnJ0;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, LnJ0;

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    if-ne p2, v1, :cond_1

    invoke-static {p0, v1}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->g1()V

    :cond_1
    and-int/lit16 v0, p1, 0x80

    if-eqz v0, :cond_2

    if-eq p2, v1, :cond_2

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_2
    const/high16 v0, 0x400000

    and-int/2addr v0, p1

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    if-eq p2, v1, :cond_3

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_3
    and-int/lit16 v0, p1, 0x100

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_8

    instance-of v0, p0, LFh0;

    if-eqz v0, :cond_8

    if-eq p2, v4, :cond_5

    if-eq p2, v1, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget v5, v0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/lit8 v5, v5, -0x1

    invoke-virtual {v0, v5}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    goto :goto_0

    :cond_5
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget v5, v0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/2addr v5, v4

    invoke-virtual {v0, v5}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    :goto_0
    if-eq p2, v1, :cond_8

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iget v0, p2, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-eqz v0, :cond_8

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-nez v0, :cond_8

    iget-boolean v0, p2, Landroidx/compose/ui/node/LayoutNode;->P:Z

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {p2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v1, v1, LkX0;->e:LbA2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v5, p2, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v5, :cond_7

    iget-object v1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LX31;

    invoke-virtual {v1, p2}, LX31;->b(Ljava/lang/Object;)V

    iput-boolean v4, p2, Landroidx/compose/ui/node/LayoutNode;->P:Z

    :cond_7
    invoke-virtual {v0, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_8
    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-eqz p2, :cond_9

    instance-of p2, p0, LHW;

    if-eqz p2, :cond_9

    move-object p2, p0

    check-cast p2, LHW;

    invoke-static {p2}, Laz0;->u(LHW;)V

    :cond_9
    and-int/lit8 p2, p1, 0x8

    if-eqz p2, :cond_a

    instance-of p2, p0, LOP1;

    if-eqz p2, :cond_a

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iput-boolean v4, p2, Landroidx/compose/ui/node/LayoutNode;->s:Z

    :cond_a
    and-int/lit8 p2, p1, 0x40

    if-eqz p2, :cond_b

    instance-of p2, p0, LRl1;

    if-eqz p2, :cond_b

    move-object p2, p0

    check-cast p2, LRl1;

    invoke-static {p2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iget-object p2, p2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, p2, LyJ0;->p:LmX0;

    iput-boolean v4, v0, LmX0;->p:Z

    iget-object p2, p2, LyJ0;->q:LeU0;

    if-eqz p2, :cond_b

    iput-boolean v4, p2, LeU0;->v:Z

    :cond_b
    and-int/lit16 p2, p1, 0x800

    if-eqz p2, :cond_18

    instance-of p2, p0, LYa0;

    if-eqz p2, :cond_18

    move-object p2, p0

    check-cast p2, LYa0;

    sput-object v3, Lcu;->b:Ljava/lang/Boolean;

    sget-object v0, Lcu;->a:Lcu;

    invoke-interface {p2, v0}, LYa0;->o(LWa0;)V

    sget-object v0, Lcu;->b:Ljava/lang/Boolean;

    if-eqz v0, :cond_18

    check-cast p2, Lg11;

    invoke-virtual {p2}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_c

    const-string v0, "visitChildren called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_c
    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v5, v1, [Lg11;

    invoke-direct {v0, v5}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {p2}, Lg11;->getNode()Lg11;

    move-result-object v5

    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    if-nez v5, :cond_d

    invoke-virtual {p2}, Lg11;->getNode()Lg11;

    move-result-object p2

    invoke-static {v0, p2}, LIK1;->K(LX31;Lg11;)V

    goto :goto_2

    :cond_d
    invoke-virtual {v0, v5}, LX31;->b(Ljava/lang/Object;)V

    :cond_e
    :goto_2
    iget p2, v0, LX31;->c:I

    if-eqz p2, :cond_18

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {v0, p2}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lg11;

    invoke-virtual {p2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-nez v5, :cond_f

    invoke-static {v0, p2}, LIK1;->K(LX31;Lg11;)V

    goto :goto_2

    :cond_f
    :goto_3
    if-eqz p2, :cond_e

    invoke-virtual {p2}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_17

    move-object v5, v3

    :goto_4
    if-eqz p2, :cond_e

    instance-of v6, p2, Ljb0;

    if-eqz v6, :cond_10

    check-cast p2, Ljb0;

    invoke-static {p2}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v6

    invoke-interface {v6}, LJj1;->getFocusOwner()LTa0;

    move-result-object v6

    check-cast v6, LVa0;

    iget-object v6, v6, LVa0;->d:LQa0;

    iget-object v7, v6, LQa0;->c:LP31;

    invoke-virtual {v7, p2}, LP31;->a(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_16

    invoke-virtual {v6}, LQa0;->a()V

    goto :goto_7

    :cond_10
    invoke-virtual {p2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_16

    instance-of v6, p2, LLQ;

    if-eqz v6, :cond_16

    move-object v6, p2

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    move v7, v2

    :goto_5
    if-eqz v6, :cond_15

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_14

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v4, :cond_11

    move-object p2, v6

    goto :goto_6

    :cond_11
    if-nez v5, :cond_12

    new-instance v5, LX31;

    new-array v8, v1, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_12
    if-eqz p2, :cond_13

    invoke-virtual {v5, p2}, LX31;->b(Ljava/lang/Object;)V

    move-object p2, v3

    :cond_13
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_14
    :goto_6
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_5

    :cond_15
    if-ne v7, v4, :cond_16

    goto :goto_4

    :cond_16
    :goto_7
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object p2

    goto :goto_4

    :cond_17
    invoke-virtual {p2}, Lg11;->getChild$ui()Lg11;

    move-result-object p2

    goto :goto_3

    :cond_18
    and-int/lit16 p1, p1, 0x1000

    if-eqz p1, :cond_19

    instance-of p1, p0, LIa0;

    if-eqz p1, :cond_19

    check-cast p0, LIa0;

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p1

    invoke-interface {p1}, LJj1;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    iget-object p1, p1, LVa0;->d:LQa0;

    iget-object p2, p1, LQa0;->d:LP31;

    invoke-virtual {p2, p0}, LP31;->a(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_19

    invoke-virtual {p1}, LQa0;->a()V

    :cond_19
    :goto_8
    return-void
.end method

.method public static final d(Lg11;)V
    .locals 2

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "autoInvalidateUpdatedNode called on unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    const/4 v0, -0x1

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lm91;->b(Lg11;II)V

    return-void
.end method

.method public static final e(Lf11;)I
    .locals 2

    instance-of v0, p0, LlJ0;

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    instance-of v1, p0, LKu0;

    if-eqz v1, :cond_1

    or-int/lit8 v0, v0, 0x4

    :cond_1
    instance-of v1, p0, LMP1;

    if-eqz v1, :cond_2

    or-int/lit8 v0, v0, 0x8

    :cond_2
    instance-of v1, p0, Lbq1;

    if-eqz v1, :cond_3

    or-int/lit8 v0, v0, 0x10

    :cond_3
    instance-of v1, p0, LQl1;

    if-eqz v1, :cond_4

    or-int/lit8 v0, v0, 0x40

    :cond_4
    instance-of p0, p0, Luq;

    if-eqz p0, :cond_5

    const/high16 p0, 0x80000

    or-int/2addr p0, v0

    return p0

    :cond_5
    return v0
.end method

.method public static final f(Lg11;)I
    .locals 4

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result p0

    return p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    sget-object v1, Lm91;->a:LA31;

    invoke-virtual {v1, v0}, LA31;->d(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_1

    iget-object p0, v1, LA31;->c:[I

    aget p0, p0, v2

    return p0

    :cond_1
    instance-of v2, p0, LnJ0;

    if-eqz v2, :cond_2

    const/4 v2, 0x3

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    :goto_0
    instance-of v3, p0, LHW;

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x4

    :cond_3
    instance-of v3, p0, LOP1;

    if-eqz v3, :cond_4

    or-int/lit8 v2, v2, 0x8

    :cond_4
    instance-of v3, p0, LXp1;

    if-eqz v3, :cond_5

    or-int/lit8 v2, v2, 0x10

    :cond_5
    instance-of v3, p0, Lk11;

    if-eqz v3, :cond_6

    or-int/lit8 v2, v2, 0x20

    :cond_6
    instance-of v3, p0, LRl1;

    if-eqz v3, :cond_7

    or-int/lit8 v2, v2, 0x40

    :cond_7
    instance-of v3, p0, Lke1;

    if-eqz v3, :cond_8

    or-int/lit16 v2, v2, 0x80

    goto :goto_1

    :cond_8
    instance-of v3, p0, LTI0;

    if-eqz v3, :cond_9

    const v3, 0x400080

    or-int/2addr v2, v3

    :cond_9
    :goto_1
    instance-of v3, p0, LFh0;

    if-eqz v3, :cond_a

    or-int/lit16 v2, v2, 0x100

    :cond_a
    instance-of v3, p0, Ljb0;

    if-eqz v3, :cond_b

    or-int/lit16 v2, v2, 0x400

    :cond_b
    instance-of v3, p0, LYa0;

    if-eqz v3, :cond_c

    or-int/lit16 v2, v2, 0x800

    :cond_c
    instance-of v3, p0, LIa0;

    if-eqz v3, :cond_d

    or-int/lit16 v2, v2, 0x1000

    :cond_d
    instance-of v3, p0, LTF0;

    if-eqz v3, :cond_e

    or-int/lit16 v2, v2, 0x2000

    :cond_e
    instance-of v3, p0, Ll8;

    if-eqz v3, :cond_f

    or-int/lit16 v2, v2, 0x4000

    :cond_f
    instance-of v3, p0, LNC;

    if-eqz v3, :cond_10

    const v3, 0x8000

    or-int/2addr v2, v3

    :cond_10
    instance-of v3, p0, Lze2;

    if-eqz v3, :cond_11

    const/high16 v3, 0x40000

    or-int/2addr v2, v3

    :cond_11
    instance-of v3, p0, Luq;

    if-eqz v3, :cond_12

    const/high16 v3, 0x80000

    or-int/2addr v2, v3

    :cond_12
    instance-of v3, p0, Lav0;

    if-eqz v3, :cond_13

    const/high16 v3, 0x200000

    or-int/2addr v2, v3

    :cond_13
    instance-of p0, p0, LvL0;

    if-eqz p0, :cond_14

    const/high16 p0, 0x800000

    or-int/2addr v2, p0

    :cond_14
    invoke-virtual {v1, v2, v0}, LA31;->g(ILjava/lang/Object;)V

    return v2
.end method

.method public static final g(Lg11;)I
    .locals 2

    instance-of v0, p0, LLQ;

    if-eqz v0, :cond_1

    check-cast p0, LLQ;

    iget v0, p0, LLQ;->a:I

    iget-object p0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz p0, :cond_0

    invoke-static {p0}, Lm91;->g(Lg11;)I

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p0}, Lg11;->getChild$ui()Lg11;

    move-result-object p0

    goto :goto_0

    :cond_0
    return v0

    :cond_1
    invoke-static {p0}, Lm91;->f(Lg11;)I

    move-result p0

    return p0
.end method

.method public static final h(I)Z
    .locals 4

    and-int/lit16 v0, p0, 0x80

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/high16 v3, 0x400000

    and-int/2addr p0, v3

    if-eqz p0, :cond_1

    move v1, v2

    :cond_1
    or-int p0, v0, v1

    return p0
.end method
