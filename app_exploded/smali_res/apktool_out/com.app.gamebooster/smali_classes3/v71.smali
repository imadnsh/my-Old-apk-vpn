.class public final Lv71;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lz71;

.field public b:Lz71;

.field public c:LEI0;

.field public d:LSG;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lma;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, Lma;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lv71;->c:LEI0;

    return-void
.end method


# virtual methods
.method public final a(JJLAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    instance-of v2, v1, Lt71;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lt71;

    iget v3, v2, Lt71;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lt71;->h:I

    :goto_0
    move-object v8, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lt71;

    invoke-direct {v2, v0, v1}, Lt71;-><init>(Lv71;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v8, Lt71;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v8, Lt71;->h:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_14

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_b

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, Lv71;->a:Lz71;

    const/16 v3, 0x10

    const-class v6, Lz71;

    const-string v7, "visitAncestors called on an unattached node"

    const/high16 v9, 0x40000

    if-eqz v1, :cond_10

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v12

    if-eqz v12, :cond_10

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v12

    invoke-virtual {v12}, Lg11;->isAttached()Z

    move-result v12

    if-nez v12, :cond_4

    invoke-static {v7}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v12

    invoke-virtual {v12}, Lg11;->getParent$ui()Lg11;

    move-result-object v12

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    :goto_2
    if-eqz v13, :cond_f

    iget-object v14, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v14, v14, LqN;->g:Ljava/lang/Object;

    check-cast v14, Lg11;

    invoke-virtual {v14}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v14

    and-int/2addr v14, v9

    if-eqz v14, :cond_d

    :goto_3
    if-eqz v12, :cond_d

    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/2addr v14, v9

    if-eqz v14, :cond_c

    move-object v14, v12

    const/4 v15, 0x0

    :goto_4
    if-eqz v14, :cond_c

    move/from16 p5, v9

    instance-of v9, v14, Lze2;

    if-eqz v9, :cond_5

    check-cast v14, Lze2;

    iget-object v9, v1, Lz71;->d:Ljava/lang/String;

    invoke-interface {v14}, Lze2;->c()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    if-ne v6, v9, :cond_b

    goto/16 :goto_9

    :cond_5
    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int v9, v9, p5

    if-eqz v9, :cond_b

    instance-of v9, v14, LLQ;

    if-eqz v9, :cond_b

    move-object v9, v14

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    const/4 v10, 0x0

    :goto_5
    if-eqz v9, :cond_a

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v16

    and-int v16, v16, p5

    if-eqz v16, :cond_9

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v5, :cond_6

    move-object v14, v9

    goto :goto_6

    :cond_6
    if-nez v15, :cond_7

    new-instance v15, LX31;

    new-array v11, v3, [Lg11;

    invoke-direct {v15, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v14, :cond_8

    invoke-virtual {v15, v14}, LX31;->b(Ljava/lang/Object;)V

    const/4 v14, 0x0

    :cond_8
    invoke-virtual {v15, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_6
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_5

    :cond_a
    if-ne v10, v5, :cond_b

    :goto_7
    move/from16 v9, p5

    goto :goto_4

    :cond_b
    invoke-static {v15}, LIK1;->M(LX31;)Lg11;

    move-result-object v14

    goto :goto_7

    :cond_c
    move/from16 p5, v9

    invoke-virtual {v12}, Lg11;->getParent$ui()Lg11;

    move-result-object v12

    move/from16 v9, p5

    goto :goto_3

    :cond_d
    move/from16 p5, v9

    invoke-virtual {v13}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    if-eqz v13, :cond_e

    iget-object v9, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v9, :cond_e

    iget-object v9, v9, LqN;->f:Ljava/lang/Object;

    check-cast v9, Lw52;

    move-object v12, v9

    goto :goto_8

    :cond_e
    const/4 v12, 0x0

    :goto_8
    move/from16 v9, p5

    goto/16 :goto_2

    :cond_f
    move/from16 p5, v9

    const/4 v14, 0x0

    :goto_9
    check-cast v14, Lz71;

    goto :goto_a

    :cond_10
    move/from16 p5, v9

    const/4 v14, 0x0

    :goto_a
    if-nez v14, :cond_13

    iget-object v3, v0, Lv71;->b:Lz71;

    if-eqz v3, :cond_12

    iput v5, v8, Lt71;->h:I

    move-wide/from16 v4, p1

    move-wide/from16 v6, p3

    invoke-virtual/range {v3 .. v8}, Lz71;->P(JJLyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_11

    goto/16 :goto_13

    :cond_11
    :goto_b
    check-cast v1, Ltm2;

    iget-wide v9, v1, Ltm2;->a:J

    goto/16 :goto_15

    :cond_12
    const-wide/16 v9, 0x0

    goto/16 :goto_15

    :cond_13
    iget-object v1, v0, Lv71;->a:Lz71;

    if-eqz v1, :cond_20

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v11

    if-eqz v11, :cond_20

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v11

    invoke-virtual {v11}, Lg11;->isAttached()Z

    move-result v11

    if-nez v11, :cond_14

    invoke-static {v7}, Lsw0;->b(Ljava/lang/String;)V

    :cond_14
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v7

    invoke-virtual {v7}, Lg11;->getParent$ui()Lg11;

    move-result-object v7

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v11

    :goto_c
    if-eqz v11, :cond_1f

    iget-object v12, v11, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v12, v12, LqN;->g:Ljava/lang/Object;

    check-cast v12, Lg11;

    invoke-virtual {v12}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v12

    and-int v12, v12, p5

    if-eqz v12, :cond_1d

    :goto_d
    if-eqz v7, :cond_1d

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int v12, v12, p5

    if-eqz v12, :cond_1c

    move-object v12, v7

    const/4 v13, 0x0

    :goto_e
    if-eqz v12, :cond_1c

    instance-of v14, v12, Lze2;

    if-eqz v14, :cond_15

    check-cast v12, Lze2;

    iget-object v14, v1, Lz71;->d:Ljava/lang/String;

    invoke-interface {v12}, Lze2;->c()Ljava/lang/Object;

    move-result-object v15

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1b

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v14

    if-ne v6, v14, :cond_1b

    move-object v11, v12

    goto :goto_11

    :cond_15
    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int v14, v14, p5

    if-eqz v14, :cond_1b

    instance-of v14, v12, LLQ;

    if-eqz v14, :cond_1b

    move-object v14, v12

    check-cast v14, LLQ;

    iget-object v14, v14, LLQ;->b:Lg11;

    const/4 v15, 0x0

    :goto_f
    if-eqz v14, :cond_1a

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v17

    and-int v17, v17, p5

    if-eqz v17, :cond_19

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v5, :cond_16

    move-object v12, v14

    goto :goto_10

    :cond_16
    if-nez v13, :cond_17

    new-instance v13, LX31;

    new-array v9, v3, [Lg11;

    invoke-direct {v13, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_17
    if-eqz v12, :cond_18

    invoke-virtual {v13, v12}, LX31;->b(Ljava/lang/Object;)V

    const/4 v12, 0x0

    :cond_18
    invoke-virtual {v13, v14}, LX31;->b(Ljava/lang/Object;)V

    :cond_19
    :goto_10
    invoke-virtual {v14}, Lg11;->getChild$ui()Lg11;

    move-result-object v14

    goto :goto_f

    :cond_1a
    if-ne v15, v5, :cond_1b

    goto :goto_e

    :cond_1b
    invoke-static {v13}, LIK1;->M(LX31;)Lg11;

    move-result-object v12

    goto :goto_e

    :cond_1c
    invoke-virtual {v7}, Lg11;->getParent$ui()Lg11;

    move-result-object v7

    goto :goto_d

    :cond_1d
    invoke-virtual {v11}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v11

    if-eqz v11, :cond_1e

    iget-object v7, v11, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v7, :cond_1e

    iget-object v7, v7, LqN;->f:Ljava/lang/Object;

    check-cast v7, Lw52;

    goto/16 :goto_c

    :cond_1e
    const/4 v7, 0x0

    goto/16 :goto_c

    :cond_1f
    const/4 v11, 0x0

    :goto_11
    check-cast v11, Lz71;

    move-object v3, v11

    goto :goto_12

    :cond_20
    const/4 v3, 0x0

    :goto_12
    if-eqz v3, :cond_12

    iput v4, v8, Lt71;->h:I

    move-wide/from16 v4, p1

    move-wide/from16 v6, p3

    invoke-virtual/range {v3 .. v8}, Lz71;->P(JJLyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_21

    :goto_13
    return-object v2

    :cond_21
    :goto_14
    check-cast v1, Ltm2;

    iget-wide v9, v1, Ltm2;->a:J

    :goto_15
    new-instance v1, Ltm2;

    invoke-direct {v1, v9, v10}, Ltm2;-><init>(J)V

    return-object v1
.end method

.method public final b(JLAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p3, Lu71;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lu71;

    iget v1, v0, Lu71;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lu71;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lu71;

    invoke-direct {v0, p0, p3}, Lu71;-><init>(Lv71;LAF;)V

    :goto_0
    iget-object p3, v0, Lu71;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lu71;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lv71;->a:Lz71;

    const/4 v2, 0x0

    if-eqz p3, :cond_f

    invoke-virtual {p3}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {p3}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, "visitAncestors called on an unattached node"

    invoke-static {v4}, Lsw0;->b(Ljava/lang/String;)V

    :cond_3
    invoke-interface {p3}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->getParent$ui()Lg11;

    move-result-object v4

    invoke-static {p3}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    :goto_1
    if-eqz v5, :cond_e

    iget-object v6, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v6, v6, LqN;->g:Ljava/lang/Object;

    check-cast v6, Lg11;

    invoke-virtual {v6}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v6

    const/high16 v7, 0x40000

    and-int/2addr v6, v7

    if-eqz v6, :cond_c

    :goto_2
    if-eqz v4, :cond_c

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v7

    if-eqz v6, :cond_b

    move-object v8, v2

    move-object v6, v4

    :goto_3
    if-eqz v6, :cond_b

    instance-of v9, v6, Lze2;

    if-eqz v9, :cond_4

    check-cast v6, Lze2;

    iget-object v9, p3, Lz71;->d:Ljava/lang/String;

    invoke-interface {v6}, Lze2;->c()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    const-class v9, Lz71;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    if-ne v9, v10, :cond_a

    move-object v2, v6

    goto :goto_6

    :cond_4
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v7

    if-eqz v9, :cond_a

    instance-of v9, v6, LLQ;

    if-eqz v9, :cond_a

    move-object v9, v6

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    const/4 v10, 0x0

    :goto_4
    if-eqz v9, :cond_9

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v7

    if-eqz v11, :cond_8

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v3, :cond_5

    move-object v6, v9

    goto :goto_5

    :cond_5
    if-nez v8, :cond_6

    new-instance v8, LX31;

    const/16 v11, 0x10

    new-array v11, v11, [Lg11;

    invoke-direct {v8, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v6, :cond_7

    invoke-virtual {v8, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v2

    :cond_7
    invoke-virtual {v8, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_5
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_4

    :cond_9
    if-ne v10, v3, :cond_a

    goto :goto_3

    :cond_a
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_3

    :cond_b
    invoke-virtual {v4}, Lg11;->getParent$ui()Lg11;

    move-result-object v4

    goto :goto_2

    :cond_c
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    if-eqz v5, :cond_d

    iget-object v4, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v4, :cond_d

    iget-object v4, v4, LqN;->f:Ljava/lang/Object;

    check-cast v4, Lw52;

    goto/16 :goto_1

    :cond_d
    move-object v4, v2

    goto/16 :goto_1

    :cond_e
    :goto_6
    check-cast v2, Lz71;

    :cond_f
    if-eqz v2, :cond_11

    iput v3, v0, Lu71;->h:I

    invoke-virtual {v2, p1, p2, v0}, Lz71;->C(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_10

    return-object v1

    :cond_10
    :goto_7
    check-cast p3, Ltm2;

    iget-wide p1, p3, Ltm2;->a:J

    goto :goto_8

    :cond_11
    const-wide/16 p1, 0x0

    :goto_8
    new-instance p3, Ltm2;

    invoke-direct {p3, p1, p2}, Ltm2;-><init>(J)V

    return-object p3
.end method

.method public final c()LSG;
    .locals 2

    iget-object v0, p0, Lv71;->c:LEI0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
