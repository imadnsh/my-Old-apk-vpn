.class public final Lz71;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lze2;
.implements Ls71;


# instance fields
.field public a:Ls71;

.field public b:Lv71;

.field public c:Lz71;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ls71;Lv71;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Lz71;->a:Ls71;

    if-nez p2, :cond_0

    new-instance p2, Lv71;

    invoke-direct {p2}, Lv71;-><init>()V

    :cond_0
    iput-object p2, p0, Lz71;->b:Lv71;

    const-string p1, "androidx.compose.ui.input.nestedscroll.NestedScrollNode"

    iput-object p1, p0, Lz71;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final C(JLyF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-object/from16 v3, p3

    instance-of v4, v3, Ly71;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Ly71;

    iget v5, v4, Ly71;->i:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Ly71;->i:I

    goto :goto_0

    :cond_0
    new-instance v4, Ly71;

    check-cast v3, LAF;

    invoke-direct {v4, v0, v3}, Ly71;-><init>(Lz71;LAF;)V

    :goto_0
    iget-object v3, v4, Ly71;->g:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Ly71;->i:I

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v6, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    iget-wide v1, v4, Ly71;->f:J

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-wide v1, v4, Ly71;->f:J

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_3
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v3

    const/4 v6, 0x0

    if-eqz v3, :cond_10

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v3

    if-nez v3, :cond_4

    const-string v3, "visitAncestors called on an unattached node"

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v9

    :goto_1
    if-eqz v9, :cond_f

    iget-object v10, v9, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v10, v10, LqN;->g:Ljava/lang/Object;

    check-cast v10, Lg11;

    invoke-virtual {v10}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v10

    const/high16 v11, 0x40000

    and-int/2addr v10, v11

    if-eqz v10, :cond_d

    :goto_2
    if-eqz v3, :cond_d

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v11

    if-eqz v10, :cond_c

    move-object v10, v3

    move-object v12, v6

    :goto_3
    if-eqz v10, :cond_c

    instance-of v13, v10, Lze2;

    if-eqz v13, :cond_5

    check-cast v10, Lze2;

    iget-object v13, v0, Lz71;->d:Ljava/lang/String;

    invoke-interface {v10}, Lze2;->c()Ljava/lang/Object;

    move-result-object v14

    invoke-static {v13, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_b

    const-class v13, Lz71;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v14

    if-ne v13, v14, :cond_b

    move-object v6, v10

    goto :goto_6

    :cond_5
    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/2addr v13, v11

    if-eqz v13, :cond_b

    instance-of v13, v10, LLQ;

    if-eqz v13, :cond_b

    move-object v13, v10

    check-cast v13, LLQ;

    iget-object v13, v13, LLQ;->b:Lg11;

    const/4 v14, 0x0

    :goto_4
    if-eqz v13, :cond_a

    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v15

    and-int/2addr v15, v11

    if-eqz v15, :cond_9

    add-int/lit8 v14, v14, 0x1

    if-ne v14, v8, :cond_6

    move-object v10, v13

    goto :goto_5

    :cond_6
    if-nez v12, :cond_7

    new-instance v12, LX31;

    const/16 v15, 0x10

    new-array v15, v15, [Lg11;

    invoke-direct {v12, v15}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v10, :cond_8

    invoke-virtual {v12, v10}, LX31;->b(Ljava/lang/Object;)V

    move-object v10, v6

    :cond_8
    invoke-virtual {v12, v13}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v13}, Lg11;->getChild$ui()Lg11;

    move-result-object v13

    goto :goto_4

    :cond_a
    if-ne v14, v8, :cond_b

    goto :goto_3

    :cond_b
    invoke-static {v12}, LIK1;->M(LX31;)Lg11;

    move-result-object v10

    goto :goto_3

    :cond_c
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    goto :goto_2

    :cond_d
    invoke-virtual {v9}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v9

    if-eqz v9, :cond_e

    iget-object v3, v9, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v3, :cond_e

    iget-object v3, v3, LqN;->f:Ljava/lang/Object;

    check-cast v3, Lw52;

    goto/16 :goto_1

    :cond_e
    move-object v3, v6

    goto/16 :goto_1

    :cond_f
    :goto_6
    check-cast v6, Lz71;

    :cond_10
    if-eqz v6, :cond_12

    iput-wide v1, v4, Ly71;->f:J

    iput v8, v4, Ly71;->i:I

    invoke-virtual {v6, v1, v2, v4}, Lz71;->C(JLyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_11

    goto :goto_9

    :cond_11
    :goto_7
    check-cast v3, Ltm2;

    iget-wide v8, v3, Ltm2;->a:J

    goto :goto_8

    :cond_12
    const-wide/16 v8, 0x0

    :goto_8
    iget-object v3, v0, Lz71;->a:Ls71;

    invoke-static {v1, v2, v8, v9}, Ltm2;->d(JJ)J

    move-result-wide v1

    iput-wide v8, v4, Ly71;->f:J

    iput v7, v4, Ly71;->i:I

    invoke-interface {v3, v1, v2, v4}, Ls71;->C(JLyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_13

    :goto_9
    return-object v5

    :cond_13
    move-wide v1, v8

    :goto_a
    check-cast v3, Ltm2;

    iget-wide v3, v3, Ltm2;->a:J

    invoke-static {v1, v2, v3, v4}, Ltm2;->e(JJ)J

    move-result-wide v1

    new-instance v3, Ltm2;

    invoke-direct {v3, v1, v2}, Ltm2;-><init>(J)V

    return-object v3
.end method

.method public final F(IJJ)J
    .locals 12

    iget-object v0, p0, Lz71;->a:Ls71;

    move v1, p1

    move-wide v2, p2

    move-wide/from16 v4, p4

    invoke-interface/range {v0 .. v5}, Ls71;->F(IJJ)J

    move-result-wide v6

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_c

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

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_b

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v3, v3, LqN;->g:Ljava/lang/Object;

    check-cast v3, Lg11;

    invoke-virtual {v3}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    const/high16 v4, 0x40000

    and-int/2addr v3, v4

    if-eqz v3, :cond_9

    :goto_1
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v4

    if-eqz v3, :cond_8

    move-object v3, v0

    move-object v5, v1

    :goto_2
    if-eqz v3, :cond_8

    instance-of v8, v3, Lze2;

    if-eqz v8, :cond_1

    check-cast v3, Lze2;

    iget-object v8, p0, Lz71;->d:Ljava/lang/String;

    invoke-interface {v3}, Lze2;->c()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    const-class v8, Lz71;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    if-ne v8, v9, :cond_7

    move-object v1, v3

    goto :goto_5

    :cond_1
    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v4

    if-eqz v8, :cond_7

    instance-of v8, v3, LLQ;

    if-eqz v8, :cond_7

    move-object v8, v3

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    const/4 v9, 0x0

    :goto_3
    const/4 v10, 0x1

    if-eqz v8, :cond_6

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v4

    if-eqz v11, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v10, :cond_2

    move-object v3, v8

    goto :goto_4

    :cond_2
    if-nez v5, :cond_3

    new-instance v5, LX31;

    const/16 v10, 0x10

    new-array v10, v10, [Lg11;

    invoke-direct {v5, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v5, v3}, LX31;->b(Ljava/lang/Object;)V

    move-object v3, v1

    :cond_4
    invoke-virtual {v5, v8}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_3

    :cond_6
    if-ne v9, v10, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v3

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_9
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_a

    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_a

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_a
    move-object v0, v1

    goto/16 :goto_0

    :cond_b
    :goto_5
    check-cast v1, Lz71;

    :cond_c
    move-object v0, v1

    if-eqz v0, :cond_d

    move-wide v2, p2

    invoke-static {p2, p3, v6, v7}, Lsd1;->g(JJ)J

    move-result-wide v2

    move-wide/from16 v4, p4

    invoke-static {v4, v5, v6, v7}, Lsd1;->f(JJ)J

    move-result-wide v4

    move v1, p1

    invoke-virtual/range {v0 .. v5}, Lz71;->F(IJJ)J

    move-result-wide v0

    goto :goto_6

    :cond_d
    const-wide/16 v0, 0x0

    :goto_6
    invoke-static {v6, v7, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public final P(JJLyF;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    instance-of v2, v1, Lx71;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lx71;

    iget v3, v2, Lx71;->j:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lx71;->j:I

    :goto_0
    move-object v8, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lx71;

    check-cast v1, LAF;

    invoke-direct {v2, v0, v1}, Lx71;-><init>(Lz71;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v8, Lx71;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v8, Lx71;->j:I

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v10, :cond_2

    if-ne v3, v9, :cond_1

    iget-wide v2, v8, Lx71;->f:J

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_f

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-wide v3, v8, Lx71;->g:J

    iget-wide v5, v8, Lx71;->f:J

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v3, v0, Lz71;->a:Ls71;

    move-wide/from16 v4, p1

    iput-wide v4, v8, Lx71;->f:J

    move-wide/from16 v6, p3

    iput-wide v6, v8, Lx71;->g:J

    iput v10, v8, Lx71;->j:I

    invoke-interface/range {v3 .. v8}, Ls71;->P(JJLyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_4

    goto/16 :goto_e

    :cond_4
    move-wide/from16 v5, p1

    move-wide/from16 v3, p3

    :goto_2
    check-cast v1, Ltm2;

    iget-wide v11, v1, Ltm2;->a:J

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_13

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "visitAncestors called on an unattached node"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_5
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    :goto_3
    if-eqz v13, :cond_11

    iget-object v14, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v14, v14, LqN;->g:Ljava/lang/Object;

    check-cast v14, Lg11;

    invoke-virtual {v14}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v14

    const/high16 v15, 0x40000

    and-int/2addr v14, v15

    if-eqz v14, :cond_f

    :goto_4
    if-eqz v1, :cond_f

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/2addr v14, v15

    if-eqz v14, :cond_e

    move-object v14, v1

    const/16 v16, 0x0

    :goto_5
    if-eqz v14, :cond_e

    instance-of v7, v14, Lze2;

    if-eqz v7, :cond_7

    check-cast v14, Lze2;

    iget-object v7, v0, Lz71;->d:Ljava/lang/String;

    move/from16 p2, v15

    invoke-interface {v14}, Lze2;->c()Ljava/lang/Object;

    move-result-object v15

    invoke-static {v7, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const-class v7, Lz71;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v15

    if-ne v7, v15, :cond_6

    move-object v7, v14

    goto/16 :goto_c

    :cond_6
    move v7, v10

    goto :goto_a

    :cond_7
    move/from16 p2, v15

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int v7, v7, p2

    if-eqz v7, :cond_6

    instance-of v7, v14, LLQ;

    if-eqz v7, :cond_6

    move-object v7, v14

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v15, 0x0

    :goto_6
    if-eqz v7, :cond_c

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v17

    and-int v17, v17, p2

    if-eqz v17, :cond_b

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v10, :cond_8

    move-object v14, v7

    goto :goto_8

    :cond_8
    if-nez v16, :cond_9

    new-instance v9, LX31;

    const/16 v10, 0x10

    new-array v10, v10, [Lg11;

    invoke-direct {v9, v10}, LX31;-><init>([Ljava/lang/Object;)V

    goto :goto_7

    :cond_9
    move-object/from16 v9, v16

    :goto_7
    if-eqz v14, :cond_a

    invoke-virtual {v9, v14}, LX31;->b(Ljava/lang/Object;)V

    const/4 v14, 0x0

    :cond_a
    invoke-virtual {v9, v7}, LX31;->b(Ljava/lang/Object;)V

    move-object/from16 v16, v9

    :cond_b
    :goto_8
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    const/4 v9, 0x2

    const/4 v10, 0x1

    goto :goto_6

    :cond_c
    move v7, v10

    if-ne v15, v7, :cond_d

    :goto_9
    move/from16 v15, p2

    move v10, v7

    const/4 v9, 0x2

    goto :goto_5

    :cond_d
    :goto_a
    invoke-static/range {v16 .. v16}, LIK1;->M(LX31;)Lg11;

    move-result-object v14

    goto :goto_9

    :cond_e
    move v7, v10

    move/from16 p2, v15

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    move/from16 v15, p2

    move v10, v7

    const/4 v9, 0x2

    goto/16 :goto_4

    :cond_f
    move v7, v10

    invoke-virtual {v13}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    if-eqz v13, :cond_10

    iget-object v1, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v1, :cond_10

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    goto :goto_b

    :cond_10
    const/4 v1, 0x0

    :goto_b
    move v10, v7

    const/4 v9, 0x2

    goto/16 :goto_3

    :cond_11
    const/4 v7, 0x0

    :goto_c
    check-cast v7, Lz71;

    goto :goto_d

    :cond_12
    const/4 v7, 0x0

    goto :goto_d

    :cond_13
    iget-object v7, v0, Lz71;->c:Lz71;

    :goto_d
    if-eqz v7, :cond_15

    invoke-static {v5, v6, v11, v12}, Ltm2;->e(JJ)J

    move-result-wide v5

    invoke-static {v3, v4, v11, v12}, Ltm2;->d(JJ)J

    move-result-wide v3

    iput-wide v11, v8, Lx71;->f:J

    const/4 v1, 0x2

    iput v1, v8, Lx71;->j:I

    move-wide/from16 v18, v3

    move-object v3, v7

    move-wide v4, v5

    move-wide/from16 v6, v18

    invoke-virtual/range {v3 .. v8}, Lz71;->P(JJLyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_14

    :goto_e
    return-object v2

    :cond_14
    move-wide v2, v11

    :goto_f
    check-cast v1, Ltm2;

    iget-wide v4, v1, Ltm2;->a:J

    move-wide v11, v2

    goto :goto_10

    :cond_15
    const-wide/16 v4, 0x0

    :goto_10
    invoke-static {v11, v12, v4, v5}, Ltm2;->e(JJ)J

    move-result-wide v1

    new-instance v3, Ltm2;

    invoke-direct {v3, v1, v2}, Ltm2;-><init>(J)V

    return-object v3
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lz71;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final onAttach()V
    .locals 3

    iget-object v0, p0, Lz71;->b:Lv71;

    iput-object p0, v0, Lv71;->a:Lz71;

    const/4 v1, 0x0

    iput-object v1, v0, Lv71;->b:Lz71;

    iput-object v1, p0, Lz71;->c:Lz71;

    new-instance v1, Lma;

    const/16 v2, 0x14

    invoke-direct {v1, p0, v2}, Lma;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, Lv71;->c:LEI0;

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    iput-object v1, v0, Lv71;->d:LSG;

    return-void
.end method

.method public final onDetach()V
    .locals 3

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lr8;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Lr8;-><init>(LYE1;I)V

    invoke-static {p0, v1}, LGz0;->c0(Lze2;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lze2;

    check-cast v0, Lz71;

    iput-object v0, p0, Lz71;->c:Lz71;

    iget-object v1, p0, Lz71;->b:Lv71;

    iput-object v0, v1, Lv71;->b:Lz71;

    iget-object v0, v1, Lv71;->a:Lz71;

    if-ne v0, p0, :cond_0

    const/4 v0, 0x0

    iput-object v0, v1, Lv71;->a:Lz71;

    :cond_0
    return-void
.end method

.method public final r0()LSG;
    .locals 10

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_c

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

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_b

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->g:Ljava/lang/Object;

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    const/high16 v5, 0x40000

    and-int/2addr v4, v5

    if-eqz v4, :cond_9

    :goto_1
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v5

    if-eqz v4, :cond_8

    move-object v4, v0

    move-object v6, v2

    :goto_2
    if-eqz v4, :cond_8

    instance-of v7, v4, Lze2;

    if-eqz v7, :cond_1

    check-cast v4, Lze2;

    iget-object v7, p0, Lz71;->d:Ljava/lang/String;

    invoke-interface {v4}, Lze2;->c()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    const-class v7, Lz71;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    if-ne v7, v8, :cond_7

    goto :goto_5

    :cond_1
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v5

    if-eqz v7, :cond_7

    instance-of v7, v4, LLQ;

    if-eqz v7, :cond_7

    move-object v7, v4

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_3
    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v5

    if-eqz v9, :cond_5

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v1, :cond_2

    move-object v4, v7

    goto :goto_4

    :cond_2
    if-nez v6, :cond_3

    new-instance v6, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v4, :cond_4

    invoke-virtual {v6, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v2

    :cond_4
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_3

    :cond_6
    if-ne v8, v1, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_9
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_a

    iget-object v0, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_a

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_a
    move-object v0, v2

    goto/16 :goto_0

    :cond_b
    move-object v4, v2

    :goto_5
    check-cast v4, Lz71;

    goto :goto_6

    :cond_c
    move-object v4, v2

    :goto_6
    if-eqz v4, :cond_d

    invoke-virtual {v4}, Lz71;->r0()LSG;

    move-result-object v2

    :cond_d
    if-eqz v2, :cond_e

    invoke-static {v2}, LZI;->F(LSG;)Z

    move-result v0

    if-ne v0, v1, :cond_e

    return-object v2

    :cond_e
    iget-object v0, p0, Lz71;->b:Lv71;

    iget-object v0, v0, Lv71;->d:LSG;

    if-eqz v0, :cond_f

    return-object v0

    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final v(IJ)J
    .locals 10

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_c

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

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_b

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v3, v3, LqN;->g:Ljava/lang/Object;

    check-cast v3, Lg11;

    invoke-virtual {v3}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    const/high16 v4, 0x40000

    and-int/2addr v3, v4

    if-eqz v3, :cond_9

    :goto_1
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v4

    if-eqz v3, :cond_8

    move-object v3, v0

    move-object v5, v1

    :goto_2
    if-eqz v3, :cond_8

    instance-of v6, v3, Lze2;

    if-eqz v6, :cond_1

    check-cast v3, Lze2;

    iget-object v6, p0, Lz71;->d:Ljava/lang/String;

    invoke-interface {v3}, Lze2;->c()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    const-class v6, Lz71;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    if-ne v6, v7, :cond_7

    move-object v1, v3

    goto :goto_5

    :cond_1
    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v4

    if-eqz v6, :cond_7

    instance-of v6, v3, LLQ;

    if-eqz v6, :cond_7

    move-object v6, v3

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v4

    if-eqz v9, :cond_5

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_2

    move-object v3, v6

    goto :goto_4

    :cond_2
    if-nez v5, :cond_3

    new-instance v5, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v5, v3}, LX31;->b(Ljava/lang/Object;)V

    move-object v3, v1

    :cond_4
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_3

    :cond_6
    if-ne v7, v8, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v3

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_9
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_a

    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_a

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_a
    move-object v0, v1

    goto/16 :goto_0

    :cond_b
    :goto_5
    check-cast v1, Lz71;

    :cond_c
    if-eqz v1, :cond_d

    invoke-virtual {v1, p1, p2, p3}, Lz71;->v(IJ)J

    move-result-wide v0

    goto :goto_6

    :cond_d
    const-wide/16 v0, 0x0

    :goto_6
    iget-object v2, p0, Lz71;->a:Ls71;

    invoke-static {p2, p3, v0, v1}, Lsd1;->f(JJ)J

    move-result-wide p2

    invoke-interface {v2, p1, p2, p3}, Ls71;->v(IJ)J

    move-result-wide p1

    invoke-static {v0, v1, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    return-wide p1
.end method
