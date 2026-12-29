.class public final LeW;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:LXE1;

.field public i:LXE1;

.field public j:Lrw;

.field public k:LUp1;

.field public l:Z

.field public m:F

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Lte0;

.field public final synthetic q:LXE1;

.field public final synthetic r:LFg1;

.field public final synthetic s:LHe0;

.field public final synthetic t:Lkotlin/jvm/functions/Function2;

.field public final synthetic u:Lte0;

.field public final synthetic v:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lte0;LXE1;LFg1;LHe0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0

    iput-object p1, p0, LeW;->p:Lte0;

    iput-object p2, p0, LeW;->q:LXE1;

    iput-object p3, p0, LeW;->r:LFg1;

    iput-object p4, p0, LeW;->s:LHe0;

    iput-object p5, p0, LeW;->t:Lkotlin/jvm/functions/Function2;

    iput-object p6, p0, LeW;->u:Lte0;

    iput-object p7, p0, LeW;->v:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9

    new-instance v0, LeW;

    iget-object v6, p0, LeW;->u:Lte0;

    iget-object v7, p0, LeW;->v:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LeW;->p:Lte0;

    iget-object v2, p0, LeW;->q:LXE1;

    iget-object v3, p0, LeW;->r:LFg1;

    iget-object v4, p0, LeW;->s:LHe0;

    iget-object v5, p0, LeW;->t:Lkotlin/jvm/functions/Function2;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LeW;-><init>(Lte0;LXE1;LFg1;LHe0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;LyF;)V

    iput-object p1, v0, LeW;->o:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LeW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LeW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LeW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LeW;->n:I

    iget-object v7, v0, LeW;->r:LFg1;

    const-wide/16 v8, 0x0

    iget-object v10, v0, LeW;->q:LXE1;

    const/4 v11, 0x0

    const/4 v12, 0x1

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v2, v0, LeW;->h:LXE1;

    iget-object v3, v0, LeW;->g:Ljava/lang/Object;

    check-cast v3, Lql;

    iget-object v4, v0, LeW;->f:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-object v5, v0, LeW;->o:Ljava/lang/Object;

    check-cast v5, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v6, p1

    const/4 v15, 0x0

    goto/16 :goto_27

    :pswitch_1
    iget v2, v0, LeW;->m:F

    iget-object v14, v0, LeW;->k:LUp1;

    iget-object v15, v0, LeW;->j:Lrw;

    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-object v3, v0, LeW;->i:LXE1;

    iget-object v4, v0, LeW;->h:LXE1;

    const-wide v18, 0x7fffffff7fffffffL

    iget-object v5, v0, LeW;->g:Ljava/lang/Object;

    check-cast v5, Lql;

    iget-object v6, v0, LeW;->f:Ljava/lang/Object;

    check-cast v6, LUp1;

    iget-object v13, v0, LeW;->o:Ljava/lang/Object;

    check-cast v13, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v11, v3

    move-object v3, v6

    move-object/from16 v26, v7

    move-object v6, v5

    move-object v5, v4

    move-object v4, v13

    move-wide v12, v8

    move-object v8, v15

    goto/16 :goto_22

    :pswitch_2
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget v2, v0, LeW;->m:F

    iget-object v3, v0, LeW;->j:Lrw;

    iget-object v4, v0, LeW;->i:LXE1;

    iget-object v5, v0, LeW;->h:LXE1;

    iget-object v6, v0, LeW;->g:Ljava/lang/Object;

    check-cast v6, Lql;

    iget-object v13, v0, LeW;->f:Ljava/lang/Object;

    check-cast v13, LUp1;

    iget-object v14, v0, LeW;->o:Ljava/lang/Object;

    check-cast v14, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v9, p1

    move-object/from16 v20, v3

    move-object v11, v4

    move-object v3, v13

    move-object v4, v14

    :goto_0
    move/from16 v25, v2

    goto/16 :goto_1b

    :pswitch_3
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget-object v2, v0, LeW;->g:Ljava/lang/Object;

    check-cast v2, LUp1;

    iget-object v3, v0, LeW;->f:Ljava/lang/Object;

    check-cast v3, LUp1;

    iget-object v4, v0, LeW;->o:Ljava/lang/Object;

    check-cast v4, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v5, p1

    goto/16 :goto_13

    :pswitch_4
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget v2, v0, LeW;->m:F

    iget-object v3, v0, LeW;->k:LUp1;

    iget-object v4, v0, LeW;->j:Lrw;

    iget-object v5, v0, LeW;->i:LXE1;

    iget-object v6, v0, LeW;->h:LXE1;

    iget-object v13, v0, LeW;->g:Ljava/lang/Object;

    check-cast v13, Lql;

    iget-object v14, v0, LeW;->f:Ljava/lang/Object;

    check-cast v14, LUp1;

    iget-object v15, v0, LeW;->o:Ljava/lang/Object;

    check-cast v15, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v27, v13

    move-object v13, v5

    move-object v5, v14

    move-object v14, v6

    move-object/from16 v6, v27

    goto/16 :goto_d

    :pswitch_5
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget v2, v0, LeW;->m:F

    iget-object v3, v0, LeW;->j:Lrw;

    iget-object v4, v0, LeW;->i:LXE1;

    iget-object v5, v0, LeW;->h:LXE1;

    iget-object v6, v0, LeW;->g:Ljava/lang/Object;

    check-cast v6, Lql;

    iget-object v13, v0, LeW;->f:Ljava/lang/Object;

    check-cast v13, LUp1;

    iget-object v14, v0, LeW;->o:Ljava/lang/Object;

    check-cast v14, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v15, v13

    move-object v13, v4

    move-object v4, v14

    move-object v14, v5

    move-object v5, v15

    move-object/from16 v15, p1

    :cond_0
    move/from16 v25, v2

    move-object/from16 v20, v3

    goto/16 :goto_6

    :pswitch_6
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget-boolean v2, v0, LeW;->l:Z

    iget-object v3, v0, LeW;->f:Ljava/lang/Object;

    check-cast v3, LUp1;

    iget-object v4, v0, LeW;->o:Ljava/lang/Object;

    check-cast v4, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v5, p1

    goto :goto_2

    :pswitch_7
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    iget-object v2, v0, LeW;->o:Ljava/lang/Object;

    check-cast v2, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    :cond_1
    move-object v4, v2

    goto :goto_1

    :pswitch_8
    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v18, 0x7fffffff7fffffffL

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LeW;->o:Ljava/lang/Object;

    check-cast v2, Lql;

    sget-object v3, LNp1;->a:LNp1;

    iput-object v2, v0, LeW;->o:Ljava/lang/Object;

    iput v12, v0, LeW;->n:I

    invoke-static {v2, v11, v3, v0}, Lc62;->b(Lql;ZLNp1;Lkm;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_1

    goto/16 :goto_26

    :goto_1
    check-cast v3, LUp1;

    iget-object v2, v0, LeW;->p:Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v3}, LUp1;->a()V

    :cond_2
    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v3, v0, LeW;->f:Ljava/lang/Object;

    iput-boolean v2, v0, LeW;->l:Z

    const/4 v5, 0x2

    iput v5, v0, LeW;->n:I

    invoke-static {v4, v0, v5}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_3

    goto/16 :goto_26

    :cond_3
    :goto_2
    check-cast v5, LUp1;

    iput-wide v8, v10, LXE1;->a:J

    if-eqz v2, :cond_13

    :goto_3
    iget-wide v2, v5, LUp1;->a:J

    iget v6, v5, LUp1;->i:I

    move-object v13, v4

    check-cast v13, LX32;

    iget-object v14, v13, LX32;->f:LZ32;

    iget-object v14, v14, LZ32;->f:LLp1;

    invoke-static {v14, v2, v3}, LgW;->f(LLp1;J)Z

    move-result v14

    if-eqz v14, :cond_4

    :goto_4
    const/4 v2, 0x0

    goto/16 :goto_e

    :cond_4
    invoke-virtual {v13}, LX32;->m()LBn2;

    move-result-object v13

    invoke-static {v13, v6}, LgW;->g(LBn2;I)F

    move-result v6

    new-instance v13, LXE1;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    iput-wide v2, v13, LXE1;->a:J

    new-instance v2, Lrw;

    invoke-direct {v2, v8, v9, v7}, Lrw;-><init>(JLFg1;)V

    move-object v3, v2

    move v2, v6

    move-object v14, v10

    move-object v6, v4

    :goto_5
    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v5, v0, LeW;->f:Ljava/lang/Object;

    iput-object v6, v0, LeW;->g:Ljava/lang/Object;

    iput-object v14, v0, LeW;->h:LXE1;

    iput-object v13, v0, LeW;->i:LXE1;

    iput-object v3, v0, LeW;->j:Lrw;

    const/4 v15, 0x0

    iput-object v15, v0, LeW;->k:LUp1;

    iput v2, v0, LeW;->m:F

    const/4 v15, 0x3

    iput v15, v0, LeW;->n:I

    invoke-static {v6, v0}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v1, :cond_0

    goto/16 :goto_26

    :goto_6
    check-cast v15, LLp1;

    iget-object v2, v15, LLp1;->a:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move v12, v11

    :goto_7
    if-ge v12, v3, :cond_6

    invoke-interface {v2, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v11, v21

    check-cast v11, LUp1;

    iget-wide v8, v11, LUp1;->a:J

    move-object v11, v2

    move/from16 p1, v3

    iget-wide v2, v13, LXE1;->a:J

    invoke-static {v8, v9, v2, v3}, LY51;->w(JJ)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_8

    :cond_5
    add-int/lit8 v12, v12, 0x1

    move/from16 v3, p1

    move-object v2, v11

    const-wide/16 v8, 0x0

    const/4 v11, 0x0

    goto :goto_7

    :cond_6
    const/16 v21, 0x0

    :goto_8
    move-object/from16 v2, v21

    check-cast v2, LUp1;

    if-nez v2, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v2}, LUp1;->b()Z

    move-result v3

    if-eqz v3, :cond_8

    goto :goto_4

    :cond_8
    invoke-static {v2}, LpY0;->i(LUp1;)Z

    move-result v3

    if-eqz v3, :cond_c

    iget-object v2, v15, LLp1;->a:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v8, 0x0

    :goto_9
    if-ge v8, v3, :cond_a

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    check-cast v11, LUp1;

    iget-boolean v11, v11, LUp1;->d:Z

    if-eqz v11, :cond_9

    goto :goto_a

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_a
    const/4 v9, 0x0

    :goto_a
    check-cast v9, LUp1;

    if-nez v9, :cond_b

    goto/16 :goto_4

    :cond_b
    iget-wide v2, v9, LUp1;->a:J

    iput-wide v2, v13, LXE1;->a:J

    move-object/from16 v11, v20

    move/from16 v3, v25

    goto :goto_b

    :cond_c
    iget-wide v8, v2, LUp1;->c:J

    iget-wide v11, v2, LUp1;->g:J

    move-wide/from16 v21, v8

    move-wide/from16 v23, v11

    invoke-virtual/range {v20 .. v25}, Lrw;->a(JJF)J

    move-result-wide v8

    move-object/from16 v11, v20

    move/from16 v3, v25

    and-long v20, v8, v18

    cmp-long v12, v20, v16

    if-eqz v12, :cond_e

    invoke-virtual {v2}, LUp1;->a()V

    iput-wide v8, v14, LXE1;->a:J

    invoke-virtual {v2}, LUp1;->b()Z

    move-result v8

    if-eqz v8, :cond_d

    goto :goto_e

    :cond_d
    const-wide/16 v8, 0x0

    iput-wide v8, v11, Lrw;->b:J

    :goto_b
    move v2, v3

    move-object v3, v11

    :goto_c
    const-wide/16 v8, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x1

    goto/16 :goto_5

    :cond_e
    sget-object v8, LNp1;->c:LNp1;

    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v5, v0, LeW;->f:Ljava/lang/Object;

    iput-object v6, v0, LeW;->g:Ljava/lang/Object;

    iput-object v14, v0, LeW;->h:LXE1;

    iput-object v13, v0, LeW;->i:LXE1;

    iput-object v11, v0, LeW;->j:Lrw;

    iput-object v2, v0, LeW;->k:LUp1;

    iput v3, v0, LeW;->m:F

    const/4 v9, 0x4

    iput v9, v0, LeW;->n:I

    check-cast v6, LX32;

    invoke-virtual {v6, v8, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v1, :cond_f

    goto/16 :goto_26

    :cond_f
    move v15, v3

    move-object v3, v2

    move v2, v15

    move-object v15, v4

    move-object v4, v11

    :goto_d
    invoke-virtual {v3}, LUp1;->b()Z

    move-result v3

    if-eqz v3, :cond_12

    move-object v4, v15

    goto/16 :goto_4

    :goto_e
    if-eqz v2, :cond_11

    invoke-virtual {v2}, LUp1;->b()Z

    move-result v3

    if-eqz v3, :cond_10

    goto :goto_f

    :cond_10
    const-wide/16 v8, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x1

    goto/16 :goto_3

    :cond_11
    :goto_f
    move-object v3, v2

    goto :goto_10

    :cond_12
    move-object v3, v4

    move-object v4, v15

    goto :goto_c

    :cond_13
    :goto_10
    if-nez v3, :cond_2a

    move-object v2, v4

    check-cast v2, LX32;

    iget-object v2, v2, LX32;->f:LZ32;

    iget-object v2, v2, LZ32;->f:LLp1;

    iget-object v2, v2, LLp1;->a:Ljava/lang/Object;

    move-object v6, v2

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_11
    if-ge v8, v6, :cond_2a

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_29

    move-object v2, v3

    move-object v3, v5

    :goto_12
    sget-object v5, LNp1;->c:LNp1;

    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v3, v0, LeW;->f:Ljava/lang/Object;

    iput-object v2, v0, LeW;->g:Ljava/lang/Object;

    const/4 v15, 0x0

    iput-object v15, v0, LeW;->h:LXE1;

    iput-object v15, v0, LeW;->i:LXE1;

    iput-object v15, v0, LeW;->j:Lrw;

    iput-object v15, v0, LeW;->k:LUp1;

    const/4 v6, 0x5

    iput v6, v0, LeW;->n:I

    check-cast v4, LX32;

    invoke-virtual {v4, v5, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_14

    goto/16 :goto_26

    :cond_14
    :goto_13
    check-cast v5, LLp1;

    iget-object v5, v5, LLp1;->a:Ljava/lang/Object;

    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_14
    if-ge v8, v6, :cond_17

    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    invoke-virtual {v9}, LUp1;->b()Z

    move-result v9

    if-eqz v9, :cond_16

    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_15
    if-ge v8, v6, :cond_17

    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_15

    goto :goto_12

    :cond_15
    add-int/lit8 v8, v8, 0x1

    goto :goto_15

    :cond_16
    add-int/lit8 v8, v8, 0x1

    goto :goto_14

    :cond_17
    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_16
    if-ge v8, v6, :cond_28

    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_27

    invoke-static {v5}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUp1;

    if-eqz v2, :cond_18

    iget-wide v8, v2, LUp1;->c:J

    goto :goto_17

    :cond_18
    const-wide/16 v8, 0x0

    :goto_17
    iget-wide v5, v3, LUp1;->c:J

    invoke-static {v8, v9, v5, v6}, Lsd1;->f(JJ)J

    move-result-wide v5

    iget-wide v8, v3, LUp1;->a:J

    iget v2, v3, LUp1;->i:I

    move-object v11, v4

    check-cast v11, LX32;

    iget-object v12, v11, LX32;->f:LZ32;

    iget-object v12, v12, LZ32;->f:LLp1;

    invoke-static {v12, v8, v9}, LgW;->f(LLp1;J)Z

    move-result v12

    if-eqz v12, :cond_19

    move-object v5, v3

    move-object/from16 v26, v7

    :goto_18
    const/4 v3, 0x0

    :goto_19
    const-wide/16 v12, 0x0

    goto/16 :goto_23

    :cond_19
    invoke-virtual {v11}, LX32;->m()LBn2;

    move-result-object v11

    invoke-static {v11, v2}, LgW;->g(LBn2;I)F

    move-result v2

    new-instance v11, LXE1;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iput-wide v8, v11, LXE1;->a:J

    new-instance v8, Lrw;

    invoke-direct {v8, v5, v6, v7}, Lrw;-><init>(JLFg1;)V

    move-object v6, v4

    move-object v5, v10

    :goto_1a
    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v3, v0, LeW;->f:Ljava/lang/Object;

    iput-object v6, v0, LeW;->g:Ljava/lang/Object;

    iput-object v5, v0, LeW;->h:LXE1;

    iput-object v11, v0, LeW;->i:LXE1;

    iput-object v8, v0, LeW;->j:Lrw;

    const/4 v15, 0x0

    iput-object v15, v0, LeW;->k:LUp1;

    iput v2, v0, LeW;->m:F

    const/4 v9, 0x6

    iput v9, v0, LeW;->n:I

    invoke-static {v6, v0}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v1, :cond_1a

    goto/16 :goto_26

    :cond_1a
    move-object/from16 v20, v8

    goto/16 :goto_0

    :goto_1b
    check-cast v9, LLp1;

    iget-object v2, v9, LLp1;->a:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v12, 0x0

    :goto_1c
    if-ge v12, v8, :cond_1c

    invoke-interface {v2, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    move-object v13, v15

    check-cast v13, LUp1;

    iget-wide v13, v13, LUp1;->a:J

    move-object/from16 v26, v7

    move/from16 p1, v8

    iget-wide v7, v11, LXE1;->a:J

    invoke-static {v13, v14, v7, v8}, LY51;->w(JJ)Z

    move-result v7

    if-eqz v7, :cond_1b

    goto :goto_1d

    :cond_1b
    add-int/lit8 v12, v12, 0x1

    move/from16 v8, p1

    move-object/from16 v7, v26

    goto :goto_1c

    :cond_1c
    move-object/from16 v26, v7

    const/4 v15, 0x0

    :goto_1d
    move-object v14, v15

    check-cast v14, LUp1;

    if-nez v14, :cond_1d

    :goto_1e
    move-object v5, v3

    goto :goto_18

    :cond_1d
    invoke-virtual {v14}, LUp1;->b()Z

    move-result v2

    if-eqz v2, :cond_1e

    goto :goto_1e

    :cond_1e
    invoke-static {v14}, LpY0;->i(LUp1;)Z

    move-result v2

    if-eqz v2, :cond_22

    iget-object v2, v9, LLp1;->a:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_1f
    if-ge v8, v7, :cond_20

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    move-object v9, v15

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_1f

    goto :goto_20

    :cond_1f
    add-int/lit8 v8, v8, 0x1

    goto :goto_1f

    :cond_20
    const/4 v15, 0x0

    :goto_20
    check-cast v15, LUp1;

    if-nez v15, :cond_21

    goto :goto_1e

    :cond_21
    iget-wide v7, v15, LUp1;->a:J

    iput-wide v7, v11, LXE1;->a:J

    move-object/from16 v9, v20

    move/from16 v2, v25

    const-wide/16 v12, 0x0

    goto :goto_21

    :cond_22
    iget-wide v7, v14, LUp1;->c:J

    iget-wide v12, v14, LUp1;->g:J

    move-wide/from16 v21, v7

    move-wide/from16 v23, v12

    invoke-virtual/range {v20 .. v25}, Lrw;->a(JJF)J

    move-result-wide v7

    move-object/from16 v9, v20

    move/from16 v2, v25

    and-long v7, v7, v18

    cmp-long v7, v7, v16

    if-eqz v7, :cond_25

    invoke-virtual {v14}, LUp1;->a()V

    const/4 v7, 0x0

    invoke-static {v14, v7}, LpY0;->B(LUp1;Z)J

    move-result-wide v12

    iput-wide v12, v5, LXE1;->a:J

    invoke-virtual {v14}, LUp1;->b()Z

    move-result v7

    if-eqz v7, :cond_23

    move-object v5, v3

    move-object v3, v14

    goto/16 :goto_19

    :cond_23
    const-wide/16 v12, 0x0

    iput-wide v12, v9, Lrw;->b:J

    :goto_21
    move-object v8, v9

    :cond_24
    move-object/from16 v7, v26

    goto/16 :goto_1a

    :cond_25
    const-wide/16 v12, 0x0

    sget-object v7, LNp1;->c:LNp1;

    iput-object v4, v0, LeW;->o:Ljava/lang/Object;

    iput-object v3, v0, LeW;->f:Ljava/lang/Object;

    iput-object v6, v0, LeW;->g:Ljava/lang/Object;

    iput-object v5, v0, LeW;->h:LXE1;

    iput-object v11, v0, LeW;->i:LXE1;

    iput-object v9, v0, LeW;->j:Lrw;

    iput-object v14, v0, LeW;->k:LUp1;

    iput v2, v0, LeW;->m:F

    const/4 v8, 0x7

    iput v8, v0, LeW;->n:I

    check-cast v6, LX32;

    invoke-virtual {v6, v7, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_26

    goto/16 :goto_26

    :cond_26
    move-object v8, v9

    :goto_22
    invoke-virtual {v14}, LUp1;->b()Z

    move-result v7

    if-eqz v7, :cond_24

    move-object v5, v3

    const/4 v3, 0x0

    :goto_23
    move-object/from16 v7, v26

    goto/16 :goto_10

    :cond_27
    move-object/from16 v26, v7

    const-wide/16 v12, 0x0

    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_16

    :cond_28
    move-object v5, v3

    goto/16 :goto_f

    :cond_29
    move-object/from16 v26, v7

    const-wide/16 v12, 0x0

    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_11

    :cond_2a
    if-eqz v3, :cond_39

    iget-wide v6, v10, LXE1;->a:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v6, v7}, Lsd1;-><init>(J)V

    iget-object v6, v0, LeW;->s:LHe0;

    invoke-interface {v6, v5, v3, v2}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v5, v10, LXE1;->a:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v5, v6}, Lsd1;-><init>(J)V

    iget-object v5, v0, LeW;->t:Lkotlin/jvm/functions/Function2;

    invoke-interface {v5, v3, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v2, v3, LUp1;->a:J

    move-object v6, v4

    check-cast v6, LX32;

    iget-object v6, v6, LX32;->f:LZ32;

    iget-object v6, v6, LZ32;->f:LLp1;

    invoke-static {v6, v2, v3}, LgW;->f(LLp1;J)Z

    move-result v6

    if-eqz v6, :cond_2b

    const/4 v13, 0x0

    goto/16 :goto_2f

    :cond_2b
    :goto_24
    new-instance v6, LXE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iput-wide v2, v6, LXE1;->a:J

    move-object v3, v4

    move-object v2, v6

    move-object v4, v5

    move-object v5, v3

    :goto_25
    iput-object v5, v0, LeW;->o:Ljava/lang/Object;

    iput-object v4, v0, LeW;->f:Ljava/lang/Object;

    iput-object v3, v0, LeW;->g:Ljava/lang/Object;

    iput-object v2, v0, LeW;->h:LXE1;

    const/4 v15, 0x0

    iput-object v15, v0, LeW;->i:LXE1;

    iput-object v15, v0, LeW;->j:Lrw;

    iput-object v15, v0, LeW;->k:LUp1;

    const/16 v6, 0x8

    iput v6, v0, LeW;->n:I

    invoke-static {v3, v0}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_2c

    :goto_26
    return-object v1

    :cond_2c
    :goto_27
    check-cast v6, LLp1;

    iget-object v7, v6, LLp1;->a:Ljava/lang/Object;

    move-object v8, v7

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_28
    if-ge v9, v8, :cond_2e

    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LUp1;

    iget-wide v11, v11, LUp1;->a:J

    iget-wide v13, v2, LXE1;->a:J

    invoke-static {v11, v12, v13, v14}, LY51;->w(JJ)Z

    move-result v11

    if-eqz v11, :cond_2d

    goto :goto_29

    :cond_2d
    add-int/lit8 v9, v9, 0x1

    goto :goto_28

    :cond_2e
    move-object v10, v15

    :goto_29
    move-object v7, v10

    check-cast v7, LUp1;

    if-nez v7, :cond_2f

    move-object v7, v15

    :goto_2a
    const/4 v6, 0x1

    goto :goto_2d

    :cond_2f
    invoke-static {v7}, LpY0;->i(LUp1;)Z

    move-result v8

    if-eqz v8, :cond_33

    iget-object v6, v6, LLp1;->a:Ljava/lang/Object;

    move-object v8, v6

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_2b
    if-ge v9, v8, :cond_31

    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LUp1;

    iget-boolean v11, v11, LUp1;->d:Z

    if-eqz v11, :cond_30

    goto :goto_2c

    :cond_30
    add-int/lit8 v9, v9, 0x1

    goto :goto_2b

    :cond_31
    move-object v10, v15

    :goto_2c
    check-cast v10, LUp1;

    if-nez v10, :cond_32

    goto :goto_2a

    :cond_32
    iget-wide v6, v10, LUp1;->a:J

    iput-wide v6, v2, LXE1;->a:J

    const/4 v6, 0x1

    goto :goto_25

    :cond_33
    const/4 v6, 0x1

    invoke-static {v7, v6}, LpY0;->B(LUp1;Z)J

    move-result-wide v8

    invoke-static {v8, v9}, Lsd1;->c(J)F

    move-result v8

    const/4 v9, 0x0

    cmpg-float v8, v8, v9

    if-nez v8, :cond_34

    goto/16 :goto_25

    :cond_34
    :goto_2d
    if-nez v7, :cond_35

    :goto_2e
    move-object v13, v15

    goto :goto_2f

    :cond_35
    invoke-virtual {v7}, LUp1;->b()Z

    move-result v2

    if-eqz v2, :cond_36

    goto :goto_2e

    :cond_36
    invoke-static {v7}, LpY0;->i(LUp1;)Z

    move-result v2

    if-eqz v2, :cond_38

    move-object v13, v7

    :goto_2f
    if-nez v13, :cond_37

    iget-object v1, v0, LeW;->u:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_30

    :cond_37
    iget-object v1, v0, LeW;->v:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_30

    :cond_38
    const/4 v2, 0x0

    invoke-static {v7, v2}, LpY0;->B(LUp1;Z)J

    move-result-wide v8

    new-instance v3, Lsd1;

    invoke-direct {v3, v8, v9}, Lsd1;-><init>(J)V

    invoke-interface {v4, v7, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, LUp1;->a()V

    iget-wide v7, v7, LUp1;->a:J

    move-object v2, v5

    move-object v5, v4

    move-object v4, v2

    move-wide v2, v7

    goto/16 :goto_24

    :cond_39
    :goto_30
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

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
