.class public final LuP1;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LH9;

.field public final synthetic i:LiV1;

.field public final synthetic j:LB72;


# direct methods
.method public constructor <init>(LH9;LiV1;LB72;LyF;)V
    .locals 0

    iput-object p1, p0, LuP1;->h:LH9;

    iput-object p2, p0, LuP1;->i:LiV1;

    iput-object p3, p0, LuP1;->j:LB72;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LuP1;

    iget-object v1, p0, LuP1;->i:LiV1;

    iget-object v2, p0, LuP1;->j:LB72;

    iget-object v3, p0, LuP1;->h:LH9;

    invoke-direct {v0, v3, v1, v2, p2}, LuP1;-><init>(LH9;LiV1;LB72;LyF;)V

    iput-object p1, v0, LuP1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LuP1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LuP1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuP1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LuP1;->f:I

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v6, :cond_2

    if-eq v2, v5, :cond_1

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_2
    iget-object v2, v0, LuP1;->g:Ljava/lang/Object;

    check-cast v2, Lql;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v7, p1

    goto :goto_1

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LuP1;->g:Ljava/lang/Object;

    check-cast v2, Lql;

    iput-object v2, v0, LuP1;->g:Ljava/lang/Object;

    iput v6, v0, LuP1;->f:I

    invoke-static {v2, v0}, Lje0;->c(Lql;Lkm;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_4

    goto/16 :goto_5

    :cond_4
    :goto_1
    check-cast v7, LLp1;

    iget-object v8, v0, LuP1;->h:LH9;

    iget-object v9, v8, LH9;->c:Ljava/lang/Object;

    check-cast v9, LBn2;

    iget-object v10, v8, LH9;->d:Ljava/lang/Object;

    check-cast v10, LUp1;

    iget-object v11, v7, LLp1;->a:Ljava/lang/Object;

    const/4 v12, 0x0

    invoke-interface {v11, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LUp1;

    if-eqz v10, :cond_5

    iget-wide v13, v11, LUp1;->b:J

    move-wide v15, v13

    iget-wide v12, v10, LUp1;->b:J

    sub-long v13, v15, v12

    invoke-interface {v9}, LBn2;->a()J

    move-result-wide v15

    cmp-long v12, v13, v15

    if-gez v12, :cond_5

    iget v12, v10, LUp1;->i:I

    invoke-static {v9, v12}, LgW;->g(LBn2;I)F

    move-result v9

    iget-wide v12, v10, LUp1;->c:J

    iget-wide v14, v11, LUp1;->c:J

    invoke-static {v12, v13, v14, v15}, Lsd1;->f(JJ)J

    move-result-wide v12

    invoke-static {v12, v13}, Lsd1;->c(J)F

    move-result v10

    cmpg-float v9, v10, v9

    if-gez v9, :cond_5

    iget v9, v8, LH9;->b:I

    add-int/2addr v9, v6

    iput v9, v8, LH9;->b:I

    goto :goto_2

    :cond_5
    iput v6, v8, LH9;->b:I

    :goto_2
    iput-object v11, v8, LH9;->d:Ljava/lang/Object;

    invoke-static {v7}, Lpe0;->D(LLp1;)Z

    move-result v9

    const/4 v10, 0x0

    if-eqz v9, :cond_8

    iget v11, v7, LLp1;->d:I

    and-int/lit8 v11, v11, 0x21

    if-eqz v11, :cond_8

    iget-object v11, v7, LLp1;->a:Ljava/lang/Object;

    move-object v12, v11

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_3
    if-ge v13, v12, :cond_7

    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LUp1;

    invoke-virtual {v14}, LUp1;->b()Z

    move-result v14

    if-eqz v14, :cond_6

    goto :goto_4

    :cond_6
    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_7
    iput-object v10, v0, LuP1;->g:Ljava/lang/Object;

    iput v5, v0, LuP1;->f:I

    iget-object v3, v0, LuP1;->i:LiV1;

    invoke-static {v2, v3, v8, v7, v0}, Lje0;->H(Lql;LiV1;LH9;LLp1;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_a

    goto :goto_5

    :cond_8
    :goto_4
    if-nez v9, :cond_a

    iget v5, v8, LH9;->b:I

    iget-object v8, v0, LuP1;->j:LB72;

    if-ne v5, v6, :cond_9

    iput-object v10, v0, LuP1;->g:Ljava/lang/Object;

    iput v4, v0, LuP1;->f:I

    invoke-static {v2, v8, v7, v0}, Lje0;->a0(Lql;LB72;LLp1;Lkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_a

    goto :goto_5

    :cond_9
    iput-object v10, v0, LuP1;->g:Ljava/lang/Object;

    iput v3, v0, LuP1;->f:I

    invoke-static {v2, v8, v7, v5, v0}, Lje0;->e(Lql;LB72;LLp1;ILkm;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_a

    :goto_5
    return-object v1

    :cond_a
    :goto_6
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
