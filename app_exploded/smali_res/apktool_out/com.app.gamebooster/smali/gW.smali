.class public abstract LgW;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide/high16 v0, 0x3fc0000000000000L    # 0.125

    double-to-float v0, v0

    const/16 v1, 0x12

    int-to-float v1, v1

    div-float/2addr v0, v1

    sput v0, LgW;->a:F

    return-void
.end method

.method public static final a(Lql;JLAF;)Ljava/lang/Object;
    .locals 17

    move-wide/from16 v0, p1

    move-object/from16 v2, p3

    instance-of v3, v2, LaW;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LaW;

    iget v4, v3, LaW;->i:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LaW;->i:I

    goto :goto_0

    :cond_0
    new-instance v3, LaW;

    invoke-direct {v3, v2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v2, v3, LaW;->h:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, LaW;->i:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_2

    if-ne v5, v6, :cond_1

    iget-object v0, v3, LaW;->g:LXE1;

    iget-object v1, v3, LaW;->f:Lql;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v16, v1

    move-object v1, v0

    move-object/from16 v0, v16

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v2, p0

    check-cast v2, LX32;

    iget-object v2, v2, LX32;->f:LZ32;

    iget-object v2, v2, LZ32;->f:LLp1;

    invoke-static {v2, v0, v1}, LgW;->f(LLp1;J)Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_8

    :cond_3
    new-instance v2, LXE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-wide v0, v2, LXE1;->a:J

    move-object/from16 v0, p0

    :goto_1
    iput-object v0, v3, LaW;->f:Lql;

    iput-object v2, v3, LaW;->g:LXE1;

    iput v6, v3, LaW;->i:I

    invoke-static {v0, v3}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_4

    return-object v4

    :cond_4
    move-object/from16 v16, v2

    move-object v2, v1

    move-object/from16 v1, v16

    :goto_2
    check-cast v2, LLp1;

    iget-object v5, v2, LLp1;->a:Ljava/lang/Object;

    move-object v8, v5

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    :goto_3
    if-ge v10, v8, :cond_6

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LUp1;

    iget-wide v12, v12, LUp1;->a:J

    iget-wide v14, v1, LXE1;->a:J

    invoke-static {v12, v13, v14, v15}, LY51;->w(JJ)Z

    move-result v12

    if-eqz v12, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_6
    move-object v11, v7

    :goto_4
    check-cast v11, LUp1;

    if-nez v11, :cond_7

    move-object v11, v7

    goto :goto_7

    :cond_7
    invoke-static {v11}, LpY0;->i(LUp1;)Z

    move-result v5

    if-eqz v5, :cond_b

    iget-object v2, v2, LLp1;->a:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    :goto_5
    if-ge v9, v5, :cond_9

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, LUp1;

    iget-boolean v10, v10, LUp1;->d:Z

    if-eqz v10, :cond_8

    goto :goto_6

    :cond_8
    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_9
    move-object v8, v7

    :goto_6
    check-cast v8, LUp1;

    if-nez v8, :cond_a

    goto :goto_7

    :cond_a
    iget-wide v8, v8, LUp1;->a:J

    iput-wide v8, v1, LXE1;->a:J

    goto :goto_9

    :cond_b
    invoke-static {v11, v6}, LpY0;->B(LUp1;Z)J

    move-result-wide v8

    const-wide/16 v12, 0x0

    invoke-static {v8, v9, v12, v13}, Lsd1;->b(JJ)Z

    move-result v2

    if-nez v2, :cond_d

    :goto_7
    if-eqz v11, :cond_c

    invoke-virtual {v11}, LUp1;->b()Z

    move-result v0

    if-nez v0, :cond_c

    return-object v11

    :cond_c
    :goto_8
    return-object v7

    :cond_d
    :goto_9
    move-object v2, v1

    goto :goto_1
.end method

.method public static final b(Lql;JLAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p3, LbW;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LbW;

    iget v1, v0, LbW;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LbW;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LbW;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LbW;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LbW;->j:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LbW;->h:LTE1;

    iget-object p1, v0, LbW;->g:LYE1;

    iget-object p2, v0, LbW;->f:LUp1;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p0, LX32;

    iget-object p3, p0, LX32;->f:LZ32;

    iget-object p3, p3, LZ32;->f:LLp1;

    invoke-static {p3, p1, p2}, LgW;->f(LLp1;J)Z

    move-result p3

    if-eqz p3, :cond_3

    goto :goto_4

    :cond_3
    iget-object p3, p0, LX32;->f:LZ32;

    iget-object p3, p3, LZ32;->f:LLp1;

    iget-object p3, p3, LLp1;->a:Ljava/lang/Object;

    move-object v2, p3

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v2, :cond_5

    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LUp1;

    iget-wide v7, v7, LUp1;->a:J

    invoke-static {v7, v8, p1, p2}, LY51;->w(JJ)Z

    move-result v7

    if-eqz v7, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_5
    move-object v6, v4

    :goto_2
    move-object p2, v6

    check-cast p2, LUp1;

    if-nez p2, :cond_6

    goto :goto_4

    :cond_6
    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance p3, LYE1;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-object p2, p3, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {p0}, LX32;->m()LBn2;

    move-result-object v2

    invoke-interface {v2}, LBn2;->b()J

    move-result-wide v5

    :try_start_1
    new-instance v2, LTE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v7, LcW;

    invoke-direct {v7, v2, p3, p1, v4}, LcW;-><init>(LTE1;LYE1;LYE1;LyF;)V

    iput-object p2, v0, LbW;->f:LUp1;

    iput-object p1, v0, LbW;->g:LYE1;

    iput-object v2, v0, LbW;->h:LTE1;

    iput v3, v0, LbW;->j:I

    invoke-virtual {p0, v5, v6, v7, v0}, LX32;->t(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_7

    return-object v1

    :cond_7
    move-object p0, v2

    :goto_3
    iget-boolean p0, p0, LTE1;->a:Z

    if-eqz p0, :cond_9

    iget-object p0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p0, LUp1;
    :try_end_1
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-nez p0, :cond_8

    return-object p2

    :cond_8
    return-object p0

    :cond_9
    :goto_4
    return-object v4

    :catch_0
    iget-object p0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p0, LUp1;

    if-nez p0, :cond_a

    goto :goto_5

    :cond_a
    move-object p2, p0

    :goto_5
    return-object p2
.end method

.method public static final c(Lql;JLca;Lkm;)Ljava/lang/Object;
    .locals 20

    move-wide/from16 v0, p1

    move-object/from16 v2, p4

    instance-of v3, v2, LdW;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LdW;

    iget v4, v3, LdW;->m:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LdW;->m:I

    goto :goto_0

    :cond_0
    new-instance v3, LdW;

    invoke-direct {v3, v2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v2, v3, LdW;->l:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, LdW;->m:I

    const-wide/16 v6, 0x0

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v5, :cond_3

    if-eq v5, v9, :cond_2

    if-ne v5, v8, :cond_1

    iget v0, v3, LdW;->k:F

    iget-object v1, v3, LdW;->j:LUp1;

    iget-object v5, v3, LdW;->i:Lrw;

    iget-object v11, v3, LdW;->h:LXE1;

    iget-object v12, v3, LdW;->g:Lql;

    iget-object v13, v3, LdW;->f:Lkotlin/jvm/functions/Function2;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v2, v5

    move-object v5, v3

    move-object v3, v2

    move v2, v0

    move v9, v8

    move-object v0, v12

    goto/16 :goto_a

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v3, LdW;->k:F

    iget-object v1, v3, LdW;->i:Lrw;

    iget-object v5, v3, LdW;->h:LXE1;

    iget-object v11, v3, LdW;->g:Lql;

    iget-object v12, v3, LdW;->f:Lkotlin/jvm/functions/Function2;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move/from16 v18, v0

    move-object v13, v1

    move-object v0, v11

    move-object v1, v12

    move-object v11, v5

    move-object v5, v3

    goto :goto_2

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v2, p0

    check-cast v2, LX32;

    iget-object v5, v2, LX32;->f:LZ32;

    iget-object v5, v5, LZ32;->f:LLp1;

    invoke-static {v5, v0, v1}, LgW;->f(LLp1;J)Z

    move-result v5

    if-eqz v5, :cond_4

    goto/16 :goto_b

    :cond_4
    invoke-virtual {v2}, LX32;->m()LBn2;

    move-result-object v2

    invoke-interface {v2}, LBn2;->f()F

    move-result v2

    new-instance v5, LXE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-wide v0, v5, LXE1;->a:J

    new-instance v0, Lrw;

    invoke-direct {v0, v6, v7, v10}, Lrw;-><init>(JLFg1;)V

    move-object/from16 v1, p3

    move-object v11, v5

    move-object v5, v3

    move-object v3, v0

    move-object/from16 v0, p0

    :goto_1
    iput-object v1, v5, LdW;->f:Lkotlin/jvm/functions/Function2;

    iput-object v0, v5, LdW;->g:Lql;

    iput-object v11, v5, LdW;->h:LXE1;

    iput-object v3, v5, LdW;->i:Lrw;

    iput-object v10, v5, LdW;->j:LUp1;

    iput v2, v5, LdW;->k:F

    iput v9, v5, LdW;->m:I

    invoke-static {v0, v5}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v4, :cond_5

    goto/16 :goto_9

    :cond_5
    move/from16 v18, v2

    move-object v13, v3

    move-object v2, v12

    :goto_2
    check-cast v2, LLp1;

    iget-object v3, v2, LLp1;->a:Ljava/lang/Object;

    move-object v12, v3

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v15, 0x0

    :goto_3
    if-ge v15, v12, :cond_7

    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v9, v16

    check-cast v9, LUp1;

    move/from16 v17, v15

    iget-wide v14, v9, LUp1;->a:J

    iget-wide v8, v11, LXE1;->a:J

    invoke-static {v14, v15, v8, v9}, LY51;->w(JJ)Z

    move-result v8

    if-eqz v8, :cond_6

    goto :goto_4

    :cond_6
    add-int/lit8 v15, v17, 0x1

    const/4 v8, 0x2

    const/4 v9, 0x1

    goto :goto_3

    :cond_7
    move-object/from16 v16, v10

    :goto_4
    move-object/from16 v3, v16

    check-cast v3, LUp1;

    if-nez v3, :cond_8

    goto/16 :goto_b

    :cond_8
    invoke-virtual {v3}, LUp1;->b()Z

    move-result v8

    if-eqz v8, :cond_9

    goto/16 :goto_b

    :cond_9
    invoke-static {v3}, LpY0;->i(LUp1;)Z

    move-result v8

    if-eqz v8, :cond_d

    iget-object v2, v2, LLp1;->a:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v14, 0x0

    :goto_5
    if-ge v14, v3, :cond_b

    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_a

    goto :goto_6

    :cond_a
    add-int/lit8 v14, v14, 0x1

    goto :goto_5

    :cond_b
    move-object v8, v10

    :goto_6
    check-cast v8, LUp1;

    if-nez v8, :cond_c

    goto :goto_b

    :cond_c
    iget-wide v2, v8, LUp1;->a:J

    iput-wide v2, v11, LXE1;->a:J

    move/from16 v2, v18

    goto :goto_7

    :cond_d
    iget-wide v14, v3, LUp1;->c:J

    iget-wide v8, v3, LUp1;->g:J

    move-wide/from16 v16, v8

    invoke-virtual/range {v13 .. v18}, Lrw;->a(JJF)J

    move-result-wide v8

    move/from16 v2, v18

    const-wide v14, 0x7fffffff7fffffffL

    and-long/2addr v14, v8

    const-wide v16, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v12, v14, v16

    if-eqz v12, :cond_f

    new-instance v12, Lsd1;

    invoke-direct {v12, v8, v9}, Lsd1;-><init>(J)V

    invoke-interface {v1, v3, v12}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, LUp1;->b()Z

    move-result v8

    if-eqz v8, :cond_e

    return-object v3

    :cond_e
    iput-wide v6, v13, Lrw;->b:J

    :goto_7
    move-object v3, v13

    const/4 v8, 0x2

    :goto_8
    const/4 v9, 0x1

    goto/16 :goto_1

    :cond_f
    sget-object v8, LNp1;->c:LNp1;

    iput-object v1, v5, LdW;->f:Lkotlin/jvm/functions/Function2;

    iput-object v0, v5, LdW;->g:Lql;

    iput-object v11, v5, LdW;->h:LXE1;

    iput-object v13, v5, LdW;->i:Lrw;

    iput-object v3, v5, LdW;->j:LUp1;

    iput v2, v5, LdW;->k:F

    const/4 v9, 0x2

    iput v9, v5, LdW;->m:I

    check-cast v0, LX32;

    invoke-virtual {v0, v8, v5}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v4, :cond_10

    :goto_9
    return-object v4

    :cond_10
    move-object/from16 v19, v13

    move-object v13, v1

    move-object v1, v3

    move-object/from16 v3, v19

    :goto_a
    invoke-virtual {v1}, LUp1;->b()Z

    move-result v1

    if-eqz v1, :cond_11

    :goto_b
    return-object v10

    :cond_11
    move v8, v9

    move-object v1, v13

    goto :goto_8
.end method

.method public static d(LYp1;Lma;Lkotlin/jvm/functions/Function2;LyF;I)Ljava/lang/Object;
    .locals 10

    new-instance v0, LEb;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LEb;-><init>(I)V

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    new-instance p1, Ly2;

    const/16 p4, 0x14

    invoke-direct {p1, p4}, Ly2;-><init>(I)V

    :cond_0
    new-instance v7, Ly2;

    const/16 p4, 0x14

    invoke-direct {v7, p4}, Ly2;-><init>(I)V

    new-instance v5, Lmu;

    const/4 p4, 0x1

    invoke-direct {v5, v0, p4}, Lmu;-><init>(Lkotlin/jvm/functions/Function1;I)V

    new-instance v8, LZV;

    const/4 p4, 0x0

    invoke-direct {v8, p1, p4}, LZV;-><init>(Lte0;I)V

    new-instance v2, Ly2;

    const/16 p1, 0x15

    invoke-direct {v2, p1}, Ly2;-><init>(I)V

    new-instance v3, LXE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v1, LeW;

    const/4 v9, 0x0

    const/4 v4, 0x0

    move-object v6, p2

    invoke-direct/range {v1 .. v9}, LeW;-><init>(Lte0;LXE1;LFg1;LHe0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p0, v1, p3}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    sget-object p2, LTi2;->a:LTi2;

    if-ne p0, p1, :cond_1

    goto :goto_0

    :cond_1
    move-object p0, p2

    :goto_0
    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    return-object p2
.end method

.method public static final e(Lql;JLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, LfW;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LfW;

    iget v1, v0, LfW;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LfW;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LfW;

    invoke-direct {v0, p4}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p4, v0, LfW;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LfW;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LfW;->g:Lkotlin/jvm/functions/Function1;

    iget-object p1, v0, LfW;->f:Lql;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p0

    move-object p0, p1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    :goto_1
    iput-object p0, v0, LfW;->f:Lql;

    iput-object p3, v0, LfW;->g:Lkotlin/jvm/functions/Function1;

    iput v3, v0, LfW;->i:I

    invoke-static {p0, p1, p2, v0}, LgW;->a(Lql;JLAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    :goto_2
    check-cast p4, LUp1;

    if-nez p4, :cond_4

    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0

    :cond_4
    invoke-static {p4}, LpY0;->i(LUp1;)Z

    move-result p1

    if-eqz p1, :cond_5

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p0

    :cond_5
    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide p1, p4, LUp1;->a:J

    goto :goto_1
.end method

.method public static final f(LLp1;J)Z
    .locals 6

    iget-object p0, p0, LLp1;->a:Ljava/lang/Object;

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LUp1;

    iget-wide v4, v4, LUp1;->a:J

    invoke-static {v4, v5, p1, p2}, LY51;->w(JJ)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_1
    check-cast v3, LUp1;

    const/4 p0, 0x1

    if-eqz v3, :cond_2

    iget-boolean p1, v3, LUp1;->d:Z

    if-ne p1, p0, :cond_2

    move v1, p0

    :cond_2
    xor-int/2addr p0, v1

    return p0
.end method

.method public static final g(LBn2;I)F
    .locals 1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    invoke-interface {p0}, LBn2;->f()F

    move-result p0

    sget p1, LgW;->a:F

    mul-float/2addr p0, p1

    return p0

    :cond_0
    invoke-interface {p0}, LBn2;->f()F

    move-result p0

    return p0
.end method
