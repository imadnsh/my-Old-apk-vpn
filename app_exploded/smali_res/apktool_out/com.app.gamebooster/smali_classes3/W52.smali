.class public final LW52;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:LUp1;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LSG;

.field public final synthetic l:LHe0;

.field public final synthetic m:Lkotlin/jvm/functions/Function1;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;

.field public final synthetic o:Lkotlin/jvm/functions/Function1;

.field public final synthetic p:LDr1;


# direct methods
.method public constructor <init>(LSG;LHe0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V
    .locals 0

    iput-object p1, p0, LW52;->k:LSG;

    iput-object p2, p0, LW52;->l:LHe0;

    iput-object p3, p0, LW52;->m:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LW52;->n:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LW52;->o:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LW52;->p:LDr1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8

    new-instance v0, LW52;

    iget-object v5, p0, LW52;->o:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, LW52;->p:LDr1;

    iget-object v1, p0, LW52;->k:LSG;

    iget-object v2, p0, LW52;->l:LHe0;

    iget-object v3, p0, LW52;->m:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LW52;->n:Lkotlin/jvm/functions/Function1;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LW52;-><init>(LSG;LHe0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V

    iput-object p1, v0, LW52;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LW52;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LW52;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LW52;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LW52;->i:I

    const/4 v3, 0x3

    iget-object v4, v0, LW52;->k:LSG;

    iget-object v5, v0, LW52;->n:Lkotlin/jvm/functions/Function1;

    sget-object v6, LFT0;->a:LFT0;

    iget-object v7, v0, LW52;->l:LHe0;

    iget-object v8, v0, LW52;->o:Lkotlin/jvm/functions/Function1;

    sget-object v9, LTi2;->a:LTi2;

    iget-object v10, v0, LW52;->m:Lkotlin/jvm/functions/Function1;

    const/4 v11, 0x1

    iget-object v12, v0, LW52;->p:LDr1;

    const/4 v13, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v1, v0, LW52;->j:Ljava/lang/Object;

    check-cast v1, LZA0;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v16, v9

    move-object v9, v12

    goto/16 :goto_b

    :pswitch_1
    iget-object v2, v0, LW52;->h:LUp1;

    iget-object v3, v0, LW52;->g:Ljava/lang/Object;

    check-cast v3, LUp1;

    iget-object v7, v0, LW52;->f:Ljava/lang/Object;

    check-cast v7, LZA0;

    iget-object v11, v0, LW52;->j:Ljava/lang/Object;

    check-cast v11, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v14, v3

    move-object v3, v7

    move-object/from16 v16, v9

    move-object v9, v12

    move-object/from16 v7, p1

    goto/16 :goto_9

    :pswitch_2
    iget-object v1, v0, LW52;->f:Ljava/lang/Object;

    check-cast v1, LUp1;

    iget-object v2, v0, LW52;->j:Ljava/lang/Object;

    check-cast v2, LZA0;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v3, v2

    move-object/from16 v16, v9

    move-object v9, v12

    move-object/from16 v2, p1

    goto/16 :goto_8

    :pswitch_3
    iget-object v2, v0, LW52;->g:Ljava/lang/Object;

    check-cast v2, LZA0;

    iget-object v3, v0, LW52;->f:Ljava/lang/Object;

    check-cast v3, LUp1;

    iget-object v14, v0, LW52;->j:Ljava/lang/Object;

    check-cast v14, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v17, v12

    move-object v11, v14

    move-object v14, v3

    move-object v3, v2

    move-object/from16 v2, p1

    goto/16 :goto_7

    :pswitch_4
    iget-object v1, v0, LW52;->j:Ljava/lang/Object;

    check-cast v1, LZA0;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :pswitch_5
    iget-object v2, v0, LW52;->g:Ljava/lang/Object;

    check-cast v2, LZA0;

    iget-object v3, v0, LW52;->f:Ljava/lang/Object;

    check-cast v3, LUp1;

    iget-object v14, v0, LW52;->j:Ljava/lang/Object;

    check-cast v14, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v15, p1

    goto/16 :goto_2

    :pswitch_6
    iget-object v2, v0, LW52;->f:Ljava/lang/Object;

    check-cast v2, LZA0;

    iget-object v3, v0, LW52;->j:Ljava/lang/Object;

    check-cast v3, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v14, p1

    goto :goto_1

    :pswitch_7
    iget-object v2, v0, LW52;->j:Ljava/lang/Object;

    check-cast v2, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v14, p1

    goto :goto_0

    :pswitch_8
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LW52;->j:Ljava/lang/Object;

    check-cast v2, Lql;

    iput-object v2, v0, LW52;->j:Ljava/lang/Object;

    iput v11, v0, LW52;->i:I

    invoke-static {v2, v0, v3}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v1, :cond_0

    goto/16 :goto_a

    :cond_0
    :goto_0
    check-cast v14, LUp1;

    invoke-virtual {v14}, LUp1;->a()V

    sget-object v15, Lc62;->a:LuW;

    sget-object v15, LVG;->d:LVG;

    new-instance v3, LU52;

    invoke-direct {v3, v12, v13}, LU52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v13, v15, v3, v11}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v3

    sget-object v15, Lc62;->a:LuW;

    if-eq v7, v15, :cond_1

    new-instance v15, LM52;

    invoke-direct {v15, v7, v12, v14, v13}, LM52;-><init>(LHe0;LDr1;LUp1;LyF;)V

    invoke-static {v4, v3, v15}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    :cond_1
    if-nez v10, :cond_3

    iput-object v2, v0, LW52;->j:Ljava/lang/Object;

    iput-object v3, v0, LW52;->f:Ljava/lang/Object;

    const/4 v14, 0x2

    iput v14, v0, LW52;->i:I

    sget-object v14, LNp1;->b:LNp1;

    invoke-static {v2, v14, v0}, Lc62;->h(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v1, :cond_2

    goto/16 :goto_a

    :cond_2
    move-object/from16 v18, v3

    move-object v3, v2

    move-object/from16 v2, v18

    :goto_1
    check-cast v14, LUp1;

    goto :goto_5

    :cond_3
    iput-object v2, v0, LW52;->j:Ljava/lang/Object;

    iput-object v14, v0, LW52;->f:Ljava/lang/Object;

    iput-object v3, v0, LW52;->g:Ljava/lang/Object;

    const/4 v15, 0x3

    iput v15, v0, LW52;->i:I

    sget-object v15, LNp1;->b:LNp1;

    invoke-static {v2, v15, v0}, Lc62;->g(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v1, :cond_4

    goto/16 :goto_a

    :cond_4
    move-object/from16 v18, v14

    move-object v14, v2

    move-object v2, v3

    move-object/from16 v3, v18

    :goto_2
    check-cast v15, LGT0;

    invoke-static {v15, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_6

    iget-wide v5, v3, LUp1;->c:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v5, v6}, Lsd1;-><init>(J)V

    invoke-interface {v10, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, v0, LW52;->j:Ljava/lang/Object;

    iput-object v13, v0, LW52;->f:Ljava/lang/Object;

    iput-object v13, v0, LW52;->g:Ljava/lang/Object;

    const/4 v3, 0x4

    iput v3, v0, LW52;->i:I

    invoke-static {v14, v0}, Lc62;->a(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_5

    goto/16 :goto_a

    :cond_5
    move-object v1, v2

    :goto_3
    new-instance v2, LN52;

    invoke-direct {v2, v12, v13}, LN52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v1, v2}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    return-object v9

    :cond_6
    instance-of v3, v15, LET0;

    if-eqz v3, :cond_7

    check-cast v15, LET0;

    iget-object v3, v15, LET0;->a:LUp1;

    goto :goto_4

    :cond_7
    instance-of v3, v15, LDT0;

    if-eqz v3, :cond_16

    move-object v3, v13

    :goto_4
    move-object/from16 v18, v14

    move-object v14, v3

    move-object/from16 v3, v18

    :goto_5
    if-nez v14, :cond_8

    new-instance v15, LO52;

    invoke-direct {v15, v12, v13}, LO52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v2, v15}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    move-result-object v2

    goto :goto_6

    :cond_8
    invoke-virtual {v14}, LUp1;->a()V

    new-instance v15, LP52;

    invoke-direct {v15, v12, v13}, LP52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v2, v15}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    move-result-object v2

    :goto_6
    if-eqz v14, :cond_15

    if-nez v5, :cond_9

    iget-wide v1, v14, LUp1;->c:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    invoke-interface {v8, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v9

    :cond_9
    iput-object v3, v0, LW52;->j:Ljava/lang/Object;

    iput-object v14, v0, LW52;->f:Ljava/lang/Object;

    iput-object v2, v0, LW52;->g:Ljava/lang/Object;

    const/4 v15, 0x5

    iput v15, v0, LW52;->i:I

    move-object v15, v3

    check-cast v15, LX32;

    invoke-virtual {v15}, LX32;->m()LBn2;

    move-result-object v16

    move-object/from16 v17, v12

    invoke-interface/range {v16 .. v16}, LBn2;->a()J

    move-result-wide v11

    move-object/from16 v16, v2

    new-instance v2, LE52;

    invoke-direct {v2, v14, v13}, LE52;-><init>(LUp1;LyF;)V

    invoke-virtual {v15, v11, v12, v2, v0}, LX32;->v(JLkotlin/jvm/functions/Function2;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_a

    goto/16 :goto_a

    :cond_a
    move-object v11, v3

    move-object/from16 v3, v16

    :goto_7
    check-cast v2, LUp1;

    if-nez v2, :cond_b

    iget-wide v1, v14, LUp1;->c:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    invoke-interface {v8, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v9

    :cond_b
    sget-object v12, Lc62;->a:LuW;

    sget-object v12, LVG;->d:LVG;

    new-instance v15, LQ52;

    move-object/from16 v16, v9

    move-object/from16 v9, v17

    invoke-direct {v15, v3, v9, v13}, LQ52;-><init>(LZA0;LDr1;LyF;)V

    const/4 v3, 0x1

    invoke-static {v4, v13, v12, v15, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v3

    sget-object v12, Lc62;->a:LuW;

    if-eq v7, v12, :cond_c

    new-instance v12, LR52;

    invoke-direct {v12, v7, v9, v2, v13}, LR52;-><init>(LHe0;LDr1;LUp1;LyF;)V

    invoke-static {v4, v3, v12}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    :cond_c
    if-nez v10, :cond_e

    iput-object v3, v0, LW52;->j:Ljava/lang/Object;

    iput-object v14, v0, LW52;->f:Ljava/lang/Object;

    iput-object v13, v0, LW52;->g:Ljava/lang/Object;

    const/4 v2, 0x6

    iput v2, v0, LW52;->i:I

    sget-object v2, LNp1;->b:LNp1;

    invoke-static {v11, v2, v0}, Lc62;->h(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_d

    goto :goto_a

    :cond_d
    move-object v1, v14

    :goto_8
    check-cast v2, LUp1;

    goto :goto_d

    :cond_e
    iput-object v11, v0, LW52;->j:Ljava/lang/Object;

    iput-object v3, v0, LW52;->f:Ljava/lang/Object;

    iput-object v14, v0, LW52;->g:Ljava/lang/Object;

    iput-object v2, v0, LW52;->h:LUp1;

    const/4 v7, 0x7

    iput v7, v0, LW52;->i:I

    sget-object v7, LNp1;->b:LNp1;

    invoke-static {v11, v7, v0}, Lc62;->g(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_f

    goto :goto_a

    :cond_f
    :goto_9
    check-cast v7, LGT0;

    invoke-static {v7, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_11

    iget-wide v5, v2, LUp1;->c:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v5, v6}, Lsd1;-><init>(J)V

    invoke-interface {v10, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v3, v0, LW52;->j:Ljava/lang/Object;

    iput-object v13, v0, LW52;->f:Ljava/lang/Object;

    iput-object v13, v0, LW52;->g:Ljava/lang/Object;

    iput-object v13, v0, LW52;->h:LUp1;

    const/16 v2, 0x8

    iput v2, v0, LW52;->i:I

    invoke-static {v11, v0}, Lc62;->a(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_10

    :goto_a
    return-object v1

    :cond_10
    move-object v1, v3

    :goto_b
    new-instance v2, LV52;

    invoke-direct {v2, v9, v13}, LV52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v1, v2}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    return-object v16

    :cond_11
    instance-of v1, v7, LET0;

    if-eqz v1, :cond_12

    check-cast v7, LET0;

    iget-object v2, v7, LET0;->a:LUp1;

    :goto_c
    move-object v1, v14

    goto :goto_d

    :cond_12
    instance-of v1, v7, LDT0;

    if-eqz v1, :cond_14

    move-object v2, v13

    goto :goto_c

    :goto_d
    if-eqz v2, :cond_13

    invoke-virtual {v2}, LUp1;->a()V

    new-instance v1, LS52;

    invoke-direct {v1, v9, v13}, LS52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v3, v1}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    iget-wide v1, v2, LUp1;->c:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    invoke-interface {v5, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v16

    :cond_13
    new-instance v2, LT52;

    invoke-direct {v2, v9, v13}, LT52;-><init>(LDr1;LyF;)V

    invoke-static {v4, v3, v2}, Lc62;->f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;

    iget-wide v1, v1, LUp1;->c:J

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    invoke-interface {v8, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v16

    :cond_14
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_15
    move-object/from16 v16, v9

    return-object v16

    :cond_16
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
