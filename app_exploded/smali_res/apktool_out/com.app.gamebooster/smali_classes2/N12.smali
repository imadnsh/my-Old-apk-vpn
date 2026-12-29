.class public final LN12;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LUp1;

.field public g:LNp1;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LO12;


# direct methods
.method public constructor <init>(LO12;LyF;)V
    .locals 0

    iput-object p1, p0, LN12;->j:LO12;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LN12;

    iget-object v1, p0, LN12;->j:LO12;

    invoke-direct {v0, v1, p2}, LN12;-><init>(LO12;LyF;)V

    iput-object p1, v0, LN12;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LN12;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LN12;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LN12;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LN12;->h:I

    iget-object v3, v0, LN12;->j:LO12;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v7, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v7, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v2, v0, LN12;->f:LUp1;

    iget-object v3, v0, LN12;->i:Ljava/lang/Object;

    check-cast v3, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v10, v3

    move v5, v4

    const/4 v4, 0x0

    move-object/from16 v3, p1

    goto/16 :goto_15

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v2, v0, LN12;->g:LNp1;

    iget-object v9, v0, LN12;->f:LUp1;

    iget-object v10, v0, LN12;->i:Ljava/lang/Object;

    check-cast v10, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v6, v2

    move-object/from16 v2, p1

    goto/16 :goto_5

    :cond_2
    iget-object v2, v0, LN12;->i:Ljava/lang/Object;

    check-cast v2, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v9, p1

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LN12;->i:Ljava/lang/Object;

    check-cast v2, Lql;

    sget-object v9, LNp1;->a:LNp1;

    iput-object v2, v0, LN12;->i:Ljava/lang/Object;

    iput v7, v0, LN12;->h:I

    invoke-static {v2, v7, v9, v0}, Lc62;->b(Lql;ZLNp1;Lkm;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v1, :cond_4

    goto/16 :goto_14

    :cond_4
    :goto_0
    check-cast v9, LUp1;

    iget v10, v9, LUp1;->i:I

    iget-wide v11, v9, LUp1;->c:J

    if-ne v10, v4, :cond_5

    goto :goto_1

    :cond_5
    const/4 v13, 0x4

    if-ne v10, v13, :cond_2b

    :goto_1
    const/16 v10, 0x20

    shr-long v13, v11, v10

    long-to-int v13, v13

    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v14

    const/4 v15, 0x0

    cmpl-float v14, v14, v15

    if-ltz v14, :cond_6

    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v13

    move-object v14, v2

    check-cast v14, LX32;

    iget-object v6, v14, LX32;->f:LZ32;

    move/from16 p1, v10

    move-wide/from16 v16, v11

    iget-wide v10, v6, LZ32;->k:J

    shr-long v10, v10, p1

    long-to-int v6, v10

    int-to-float v6, v6

    cmpg-float v6, v13, v6

    if-gez v6, :cond_6

    const-wide v10, 0xffffffffL

    and-long v12, v16, v10

    long-to-int v6, v12

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    cmpl-float v12, v12, v15

    if-ltz v12, :cond_6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    iget-object v12, v14, LX32;->f:LZ32;

    iget-wide v12, v12, LZ32;->k:J

    and-long/2addr v10, v12

    long-to-int v10, v10

    int-to-float v10, v10

    cmpg-float v6, v6, v10

    if-gez v6, :cond_6

    move v6, v7

    goto :goto_2

    :cond_6
    const/4 v6, 0x0

    :goto_2
    iget-boolean v10, v3, LO12;->d:Z

    if-nez v10, :cond_8

    if-eqz v6, :cond_7

    goto :goto_3

    :cond_7
    sget-object v6, LNp1;->b:LNp1;

    goto :goto_4

    :cond_8
    :goto_3
    sget-object v6, LNp1;->a:LNp1;

    :goto_4
    iput-object v2, v0, LN12;->i:Ljava/lang/Object;

    iput-object v9, v0, LN12;->f:LUp1;

    iput-object v6, v0, LN12;->g:LNp1;

    iput v5, v0, LN12;->h:I

    move-object v10, v2

    check-cast v10, LX32;

    invoke-virtual {v10, v6, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    goto/16 :goto_14

    :cond_9
    :goto_5
    check-cast v2, LLp1;

    iget-object v11, v2, LLp1;->a:Ljava/lang/Object;

    move-object v12, v11

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_6
    if-ge v13, v12, :cond_b

    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LUp1;

    invoke-virtual {v15}, LUp1;->b()Z

    move-result v16

    if-nez v16, :cond_a

    iget-wide v7, v15, LUp1;->a:J

    iget-wide v4, v9, LUp1;->a:J

    invoke-static {v7, v8, v4, v5}, LY51;->w(JJ)Z

    move-result v4

    if-eqz v4, :cond_a

    iget-boolean v4, v15, LUp1;->d:Z

    if-eqz v4, :cond_a

    goto :goto_7

    :cond_a
    add-int/lit8 v13, v13, 0x1

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v7, 0x1

    goto :goto_6

    :cond_b
    const/4 v14, 0x0

    :goto_7
    check-cast v14, LUp1;

    if-nez v14, :cond_c

    goto :goto_8

    :cond_c
    iget-wide v4, v14, LUp1;->b:J

    iget-wide v7, v9, LUp1;->b:J

    sub-long/2addr v4, v7

    move-object v7, v10

    check-cast v7, LX32;

    invoke-virtual {v7}, LX32;->m()LBn2;

    move-result-object v8

    invoke-interface {v8}, LBn2;->b()J

    move-result-wide v11

    cmp-long v4, v4, v11

    if-ltz v4, :cond_d

    goto :goto_8

    :cond_d
    iget v2, v2, LLp1;->c:I

    const/4 v4, 0x2

    if-ne v2, v4, :cond_e

    :goto_8
    const/4 v14, 0x0

    goto :goto_9

    :cond_e
    iget-wide v11, v14, LUp1;->c:J

    iget-wide v4, v9, LUp1;->c:J

    invoke-static {v11, v12, v4, v5}, Lsd1;->f(JJ)J

    move-result-wide v4

    invoke-static {v4, v5}, Lsd1;->c(J)F

    move-result v2

    invoke-virtual {v7}, LX32;->m()LBn2;

    move-result-object v4

    invoke-interface {v4}, LBn2;->c()F

    move-result v4

    cmpl-float v2, v2, v4

    if-lez v2, :cond_2a

    :goto_9
    if-nez v14, :cond_f

    goto/16 :goto_18

    :cond_f
    iget-boolean v2, v3, LO12;->d:Z

    if-nez v2, :cond_25

    invoke-virtual {v3}, Lg11;->getNode()Lg11;

    move-result-object v2

    const/4 v4, 0x0

    :goto_a
    const/16 v5, 0x10

    if-eqz v2, :cond_17

    instance-of v6, v2, Ljb0;

    if-eqz v6, :cond_10

    check-cast v2, Ljb0;

    invoke-static {v2}, Ljb0;->z0(Ljb0;)Z

    goto/16 :goto_12

    :cond_10
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_16

    instance-of v6, v2, LLQ;

    if-eqz v6, :cond_16

    move-object v6, v2

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_b
    if-eqz v6, :cond_15

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_14

    add-int/lit8 v7, v7, 0x1

    const/4 v8, 0x1

    if-ne v7, v8, :cond_11

    move-object v2, v6

    goto :goto_c

    :cond_11
    if-nez v4, :cond_12

    new-instance v4, LX31;

    new-array v8, v5, [Lg11;

    invoke-direct {v4, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_12
    if-eqz v2, :cond_13

    invoke-virtual {v4, v2}, LX31;->b(Ljava/lang/Object;)V

    const/4 v2, 0x0

    :cond_13
    invoke-virtual {v4, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_14
    :goto_c
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_b

    :cond_15
    const/4 v8, 0x1

    if-ne v7, v8, :cond_16

    goto :goto_a

    :cond_16
    invoke-static {v4}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_a

    :cond_17
    invoke-virtual {v3}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_18

    const-string v2, "visitChildren called on an unattached node"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_18
    new-instance v2, LX31;

    new-array v4, v5, [Lg11;

    invoke-direct {v2, v4}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v3}, Lg11;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    if-nez v4, :cond_19

    invoke-virtual {v3}, Lg11;->getNode()Lg11;

    move-result-object v4

    invoke-static {v2, v4}, LIK1;->K(LX31;Lg11;)V

    goto :goto_d

    :cond_19
    invoke-virtual {v2, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_1a
    :goto_d
    iget v4, v2, LX31;->c:I

    if-eqz v4, :cond_25

    add-int/lit8 v4, v4, -0x1

    invoke-virtual {v2, v4}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-nez v6, :cond_1b

    invoke-static {v2, v4}, LIK1;->K(LX31;Lg11;)V

    goto :goto_d

    :cond_1b
    :goto_e
    if-eqz v4, :cond_1a

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_24

    const/4 v6, 0x0

    :goto_f
    if-eqz v4, :cond_1a

    instance-of v7, v4, Ljb0;

    if-eqz v7, :cond_1c

    check-cast v4, Ljb0;

    invoke-static {v4}, Ljb0;->z0(Ljb0;)Z

    goto :goto_12

    :cond_1c
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_22

    instance-of v7, v4, LLQ;

    if-eqz v7, :cond_22

    move-object v7, v4

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_10
    if-eqz v7, :cond_21

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/lit16 v11, v11, 0x400

    if-eqz v11, :cond_20

    add-int/lit8 v8, v8, 0x1

    const/4 v11, 0x1

    if-ne v8, v11, :cond_1d

    move-object v4, v7

    goto :goto_11

    :cond_1d
    if-nez v6, :cond_1e

    new-instance v6, LX31;

    new-array v11, v5, [Lg11;

    invoke-direct {v6, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_1e
    if-eqz v4, :cond_1f

    invoke-virtual {v6, v4}, LX31;->b(Ljava/lang/Object;)V

    const/4 v4, 0x0

    :cond_1f
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_20
    :goto_11
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_10

    :cond_21
    const/4 v11, 0x1

    if-ne v8, v11, :cond_23

    goto :goto_f

    :cond_22
    const/4 v11, 0x1

    :cond_23
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_f

    :cond_24
    const/4 v11, 0x1

    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_e

    :cond_25
    :goto_12
    iget-object v2, v3, LO12;->c:Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    invoke-virtual {v14}, LUp1;->a()V

    move-object v2, v9

    :goto_13
    sget-object v3, LNp1;->a:LNp1;

    iput-object v10, v0, LN12;->i:Ljava/lang/Object;

    iput-object v2, v0, LN12;->f:LUp1;

    const/4 v4, 0x0

    iput-object v4, v0, LN12;->g:LNp1;

    const/4 v5, 0x3

    iput v5, v0, LN12;->h:I

    move-object v6, v10

    check-cast v6, LX32;

    invoke-virtual {v6, v3, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_26

    :goto_14
    return-object v1

    :cond_26
    move-object v10, v6

    :goto_15
    check-cast v3, LLp1;

    iget-object v3, v3, LLp1;->a:Ljava/lang/Object;

    move-object v6, v3

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_16
    if-ge v7, v6, :cond_28

    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LUp1;

    invoke-virtual {v9}, LUp1;->b()Z

    move-result v11

    if-nez v11, :cond_27

    iget-wide v11, v9, LUp1;->a:J

    iget-wide v13, v2, LUp1;->a:J

    invoke-static {v11, v12, v13, v14}, LY51;->w(JJ)Z

    move-result v11

    if-eqz v11, :cond_27

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_27

    goto :goto_17

    :cond_27
    add-int/lit8 v7, v7, 0x1

    goto :goto_16

    :cond_28
    move-object v8, v4

    :goto_17
    check-cast v8, LUp1;

    if-nez v8, :cond_29

    goto :goto_18

    :cond_29
    invoke-virtual {v8}, LUp1;->a()V

    goto :goto_13

    :cond_2a
    move-object v2, v7

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v7, 0x1

    goto/16 :goto_4

    :cond_2b
    :goto_18
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
