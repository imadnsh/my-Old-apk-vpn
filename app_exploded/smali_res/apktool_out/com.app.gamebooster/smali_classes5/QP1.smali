.class public final LQP1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lg11;

.field public final b:Z

.field public final c:Landroidx/compose/ui/node/LayoutNode;

.field public final d:LKP1;

.field public e:Z

.field public f:LQP1;

.field public final g:I


# direct methods
.method public constructor <init>(Lg11;ZLandroidx/compose/ui/node/LayoutNode;LKP1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQP1;->a:Lg11;

    iput-boolean p2, p0, LQP1;->b:Z

    iput-object p3, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iput-object p4, p0, LQP1;->d:LKP1;

    iget p1, p3, Landroidx/compose/ui/node/LayoutNode;->b:I

    iput p1, p0, LQP1;->g:I

    return-void
.end method

.method public static synthetic j(ILQP1;)Ljava/util/List;
    .locals 3

    and-int/lit8 v0, p0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-boolean v0, p1, LQP1;->b:Z

    xor-int/2addr v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/lit8 p0, p0, 0x2

    if-eqz p0, :cond_1

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    invoke-virtual {p1, v0, v1}, LQP1;->i(ZZ)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lk91;)LiE1;
    .locals 10

    invoke-virtual {p0}, LQP1;->l()LQP1;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object p1, LiE1;->e:LiE1;

    return-object p1

    :cond_0
    iget-object v1, v0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v1, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    const/16 v3, 0x8

    and-int/2addr v2, v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_9

    iget-object v1, v1, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    :goto_0
    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/2addr v2, v3

    if-eqz v2, :cond_8

    move-object v2, v1

    move-object v6, v5

    :goto_1
    if-eqz v2, :cond_8

    instance-of v7, v2, LOP1;

    if-eqz v7, :cond_1

    move-object v7, v2

    check-cast v7, LOP1;

    invoke-interface {v7}, LOP1;->a()Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_1
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v3

    if-eqz v7, :cond_7

    instance-of v7, v2, LLQ;

    if-eqz v7, :cond_7

    move-object v7, v2

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_2
    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v3

    if-eqz v9, :cond_5

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v4, :cond_2

    move-object v2, v7

    goto :goto_3

    :cond_2
    if-nez v6, :cond_3

    new-instance v6, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v2, :cond_4

    invoke-virtual {v6, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v5

    :cond_4
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_3
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_2

    :cond_6
    if-ne v8, v4, :cond_7

    goto :goto_1

    :cond_7
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_1

    :cond_8
    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, v3

    if-eqz v2, :cond_9

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_9
    move-object v2, v5

    :goto_4
    check-cast v2, LOP1;

    if-eqz v2, :cond_a

    invoke-static {v2, v3}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v5

    :cond_a
    if-nez v5, :cond_b

    invoke-virtual {v0, p1}, LQP1;->a(Lk91;)LiE1;

    move-result-object p1

    return-object p1

    :cond_b
    invoke-virtual {v5, p1, v4}, Lk91;->C(LYI0;Z)LiE1;

    move-result-object p1

    return-object p1
.end method

.method public final b(LqJ1;Lkotlin/jvm/functions/Function1;)LQP1;
    .locals 5

    new-instance v0, LKP1;

    invoke-direct {v0}, LKP1;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, v0, LKP1;->c:Z

    iput-boolean v1, v0, LKP1;->d:Z

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, LQP1;

    new-instance v3, LPP1;

    invoke-direct {v3, p2}, LPP1;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance p2, Landroidx/compose/ui/node/LayoutNode;

    iget v4, p0, LQP1;->g:I

    if-eqz p1, :cond_0

    const p1, 0x3b9aca00

    :goto_0
    add-int/2addr v4, p1

    goto :goto_1

    :cond_0
    const p1, 0x77359400

    goto :goto_0

    :goto_1
    const/4 p1, 0x1

    invoke-direct {p2, p1, v4}, Landroidx/compose/ui/node/LayoutNode;-><init>(ZI)V

    invoke-direct {v2, v3, v1, p2, v0}, LQP1;-><init>(Lg11;ZLandroidx/compose/ui/node/LayoutNode;LKP1;)V

    iput-boolean p1, v2, LQP1;->e:Z

    iput-object p0, v2, LQP1;->f:LQP1;

    return-object v2
.end method

.method public final c(Landroidx/compose/ui/node/LayoutNode;Ljava/util/ArrayList;)V
    .locals 5

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->A()LX31;

    move-result-object p1

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_2

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-boolean v3, v2, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v3, :cond_1

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, LqN;->e(I)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-boolean v3, p0, LQP1;->b:Z

    invoke-static {v2, v3}, Luh0;->d(Landroidx/compose/ui/node/LayoutNode;Z)LQP1;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    invoke-virtual {p0, v2, p2}, LQP1;->c(Landroidx/compose/ui/node/LayoutNode;Ljava/util/ArrayList;)V

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final d()Lk91;
    .locals 2

    iget-boolean v0, p0, LQP1;->e:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LQP1;->l()LQP1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LQP1;->d()Lk91;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    invoke-virtual {p0}, LQP1;->f()LOP1;

    move-result-object v0

    if-eqz v0, :cond_2

    const/16 v1, 0x8

    invoke-static {v0, v1}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    return-object v0

    :cond_2
    iget-object v0, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    return-object v0
.end method

.method public final e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1}, LQP1;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_2

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQP1;

    invoke-virtual {v2}, LQP1;->n()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    iget-object v3, v2, LQP1;->d:LKP1;

    iget-boolean v3, v3, LKP1;->d:Z

    if-nez v3, :cond_1

    invoke-virtual {v2, p1, p2}, LQP1;->e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final f()LOP1;
    .locals 11

    iget-object v0, p0, LQP1;->d:LKP1;

    iget-boolean v0, v0, LKP1;->c:Z

    const/16 v1, 0x10

    iget-object v2, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v0, :cond_a

    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v0, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_13

    iget-object v0, v0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    move-object v2, v5

    :goto_0
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit8 v6, v6, 0x8

    if-eqz v6, :cond_8

    move-object v6, v0

    move-object v7, v5

    :goto_1
    if-eqz v6, :cond_8

    instance-of v8, v6, LOP1;

    if-eqz v8, :cond_1

    check-cast v6, LOP1;

    invoke-interface {v6}, LOP1;->a()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v6}, LOP1;->q0()Z

    move-result v8

    if-eqz v8, :cond_0

    return-object v6

    :cond_0
    if-nez v2, :cond_7

    move-object v2, v6

    goto :goto_4

    :cond_1
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit8 v8, v8, 0x8

    if-eqz v8, :cond_7

    instance-of v8, v6, LLQ;

    if-eqz v8, :cond_7

    move-object v8, v6

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    move v9, v3

    :goto_2
    if-eqz v8, :cond_6

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/lit8 v10, v10, 0x8

    if-eqz v10, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v4, :cond_2

    move-object v6, v8

    goto :goto_3

    :cond_2
    if-nez v7, :cond_3

    new-instance v7, LX31;

    new-array v10, v1, [Lg11;

    invoke-direct {v7, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v6, :cond_4

    invoke-virtual {v7, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_4
    invoke-virtual {v7, v8}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_3
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_2

    :cond_6
    if-ne v9, v4, :cond_7

    goto :goto_1

    :cond_7
    :goto_4
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_1

    :cond_8
    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v6

    and-int/lit8 v6, v6, 0x8

    if-eqz v6, :cond_9

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_9
    :goto_5
    move-object v5, v2

    goto/16 :goto_a

    :cond_a
    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v0, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_13

    iget-object v0, v0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    :goto_6
    if-eqz v0, :cond_13

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_12

    move-object v2, v0

    move-object v6, v5

    :goto_7
    if-eqz v2, :cond_12

    instance-of v7, v2, LOP1;

    if-eqz v7, :cond_b

    move-object v7, v2

    check-cast v7, LOP1;

    invoke-interface {v7}, LOP1;->a()Z

    move-result v7

    if-eqz v7, :cond_11

    goto :goto_5

    :cond_b
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit8 v7, v7, 0x8

    if-eqz v7, :cond_11

    instance-of v7, v2, LLQ;

    if-eqz v7, :cond_11

    move-object v7, v2

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    move v8, v3

    :goto_8
    if-eqz v7, :cond_10

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit8 v9, v9, 0x8

    if-eqz v9, :cond_f

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v4, :cond_c

    move-object v2, v7

    goto :goto_9

    :cond_c
    if-nez v6, :cond_d

    new-instance v6, LX31;

    new-array v9, v1, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_d
    if-eqz v2, :cond_e

    invoke-virtual {v6, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v5

    :cond_e
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_f
    :goto_9
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_8

    :cond_10
    if-ne v8, v4, :cond_11

    goto :goto_7

    :cond_11
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_7

    :cond_12
    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_13

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_6

    :cond_13
    :goto_a
    check-cast v5, LOP1;

    return-object v5
.end method

.method public final g()LiE1;
    .locals 3

    invoke-virtual {p0}, LQP1;->d()Lk91;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {v0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v1

    const/4 v2, 0x1

    invoke-interface {v1, v0, v2}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, LiE1;->e:LiE1;

    return-object v0
.end method

.method public final h()LiE1;
    .locals 2

    invoke-virtual {p0}, LQP1;->d()Lk91;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lth0;->j(LYI0;Z)LiE1;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, LiE1;->e:LiE1;

    return-object v0
.end method

.method public final i(ZZ)Ljava/util/List;
    .locals 1

    if-nez p1, :cond_0

    iget-object p1, p0, LQP1;->d:LKP1;

    iget-boolean p1, p1, LKP1;->d:Z

    if-eqz p1, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, LQP1;->n()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, p1, p2}, LQP1;->e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    return-object p2

    :cond_1
    invoke-virtual {p0, p1, p2}, LQP1;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final k()LKP1;
    .locals 2

    invoke-virtual {p0}, LQP1;->n()Z

    move-result v0

    iget-object v1, p0, LQP1;->d:LKP1;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LKP1;->b()LKP1;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, v1, v0}, LQP1;->p(Ljava/util/ArrayList;LKP1;)V

    return-object v0

    :cond_0
    return-object v1
.end method

.method public final l()LQP1;
    .locals 6

    iget-object v0, p0, LQP1;->f:LQP1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget-boolean v1, p0, LQP1;->b:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v4

    if-eqz v4, :cond_1

    iget-boolean v4, v4, LKP1;->c:Z

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    goto :goto_0

    :cond_2
    move-object v3, v2

    :goto_1
    if-nez v3, :cond_5

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    :goto_2
    if-eqz v0, :cond_4

    iget-object v3, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, LqN;->e(I)Z

    move-result v3

    if-eqz v3, :cond_3

    move-object v3, v0

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    goto :goto_2

    :cond_4
    move-object v3, v2

    :cond_5
    :goto_3
    if-nez v3, :cond_6

    return-object v2

    :cond_6
    invoke-static {v3, v1}, Luh0;->d(Landroidx/compose/ui/node/LayoutNode;Z)LQP1;

    move-result-object v0

    return-object v0
.end method

.method public final m()LKP1;
    .locals 1

    iget-object v0, p0, LQP1;->d:LKP1;

    return-object v0
.end method

.method public final n()Z
    .locals 1

    iget-boolean v0, p0, LQP1;->b:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LQP1;->d:LKP1;

    iget-boolean v0, v0, LKP1;->c:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o()Z
    .locals 3

    iget-boolean v0, p0, LQP1;->e:Z

    if-nez v0, :cond_2

    const/4 v0, 0x4

    invoke-static {v0, p0}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    :goto_0
    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-boolean v2, v2, LKP1;->c:Z

    if-ne v2, v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_2

    return v1

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final p(Ljava/util/ArrayList;LKP1;)V
    .locals 4

    iget-object v0, p0, LQP1;->d:LKP1;

    iget-boolean v0, v0, LKP1;->d:Z

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1}, LQP1;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_1

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQP1;

    invoke-virtual {v2}, LQP1;->n()Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, v2, LQP1;->d:LKP1;

    invoke-virtual {p2, v3}, LKP1;->f(LKP1;)V

    invoke-virtual {v2, p1, p2}, LQP1;->p(Ljava/util/ArrayList;LKP1;)V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final q(Ljava/util/ArrayList;Z)Ljava/util/List;
    .locals 5

    iget-boolean v0, p0, LQP1;->e:Z

    if-eqz v0, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object v0, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p0, v0, p1}, LQP1;->c(Landroidx/compose/ui/node/LayoutNode;Ljava/util/ArrayList;)V

    if-eqz p2, :cond_5

    iget-object p2, p0, LQP1;->d:LKP1;

    iget-object v0, p2, LKP1;->a:LO31;

    sget-object v1, LUP1;->y:LXP1;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    move-object v1, v2

    :cond_1
    check-cast v1, LqJ1;

    if-eqz v1, :cond_2

    iget-boolean v3, p2, LKP1;->c:Z

    if-eqz v3, :cond_2

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    new-instance v3, LUc1;

    const/4 v4, 0x4

    invoke-direct {v3, v1, v4}, LUc1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v1, v3}, LQP1;->b(LqJ1;Lkotlin/jvm/functions/Function1;)LQP1;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    sget-object v1, LUP1;->a:LXP1;

    invoke-virtual {v0, v1}, LO31;->c(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_5

    iget-boolean p2, p2, LKP1;->c:Z

    if-eqz p2, :cond_5

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_3

    move-object p2, v2

    :cond_3
    check-cast p2, Ljava/util/List;

    if-eqz p2, :cond_4

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_4
    move-object p2, v2

    :goto_0
    if-eqz p2, :cond_5

    new-instance v0, La7;

    const/4 v1, 0x7

    invoke-direct {v0, p2, v1}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p0, v2, v0}, LQP1;->b(LqJ1;Lkotlin/jvm/functions/Function1;)LQP1;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :cond_5
    return-object p1
.end method
