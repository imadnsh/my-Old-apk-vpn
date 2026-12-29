.class public final La62;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LNp1;

.field public final synthetic i:LYE1;


# direct methods
.method public constructor <init>(LNp1;LYE1;LyF;)V
    .locals 0

    iput-object p1, p0, La62;->h:LNp1;

    iput-object p2, p0, La62;->i:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, La62;

    iget-object v1, p0, La62;->h:LNp1;

    iget-object v2, p0, La62;->i:LYE1;

    invoke-direct {v0, v1, v2, p2}, La62;-><init>(LNp1;LYE1;LyF;)V

    iput-object p1, v0, La62;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, La62;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, La62;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, La62;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, La62;->f:I

    sget-object v2, LDT0;->a:LDT0;

    const/4 v3, 0x2

    iget-object v4, p0, La62;->i:LYE1;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, La62;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v6, p1

    goto/16 :goto_6

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v1, p0, La62;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v7, p1

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, La62;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    :goto_0
    iput-object v1, p0, La62;->g:Ljava/lang/Object;

    iput v6, p0, La62;->f:I

    check-cast v1, LX32;

    iget-object v7, p0, La62;->h:LNp1;

    invoke-virtual {v1, v7, p0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v0, :cond_3

    goto :goto_5

    :cond_3
    :goto_1
    check-cast v7, LLp1;

    iget-object v8, v7, LLp1;->a:Ljava/lang/Object;

    move-object v9, v8

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v9

    move v10, v5

    :goto_2
    if-ge v10, v9, :cond_c

    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LUp1;

    invoke-static {v11}, LpY0;->h(LUp1;)Z

    move-result v11

    if-nez v11, :cond_b

    iget v7, v7, LLp1;->c:I

    if-ne v7, v3, :cond_4

    sget-object v0, LFT0;->a:LFT0;

    iput-object v0, v4, LYE1;->a:Ljava/lang/Object;

    goto/16 :goto_8

    :cond_4
    move-object v7, v8

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    move v9, v5

    :goto_3
    if-ge v9, v7, :cond_7

    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    invoke-virtual {v10}, LUp1;->b()Z

    move-result v11

    if-nez v11, :cond_6

    move-object v11, v1

    check-cast v11, LX32;

    iget-object v12, v11, LX32;->f:LZ32;

    iget-wide v12, v12, LZ32;->k:J

    move p1, v7

    invoke-virtual {v11}, LX32;->k()J

    move-result-wide v6

    invoke-static {v10, v12, v13, v6, v7}, LpY0;->x(LUp1;JJ)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v9, v9, 0x1

    move v7, p1

    const/4 v6, 0x1

    goto :goto_3

    :cond_6
    :goto_4
    iput-object v2, v4, LYE1;->a:Ljava/lang/Object;

    goto :goto_8

    :cond_7
    sget-object v6, LNp1;->c:LNp1;

    iput-object v1, p0, La62;->g:Ljava/lang/Object;

    iput v3, p0, La62;->f:I

    check-cast v1, LX32;

    invoke-virtual {v1, v6, p0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_8

    :goto_5
    return-object v0

    :cond_8
    :goto_6
    check-cast v6, LLp1;

    iget-object v6, v6, LLp1;->a:Ljava/lang/Object;

    move-object v7, v6

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    move v8, v5

    :goto_7
    if-ge v8, v7, :cond_a

    invoke-interface {v6, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUp1;

    invoke-virtual {v9}, LUp1;->b()Z

    move-result v9

    if-eqz v9, :cond_9

    iput-object v2, v4, LYE1;->a:Ljava/lang/Object;

    goto :goto_8

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_7

    :cond_a
    const/4 v6, 0x1

    goto/16 :goto_0

    :cond_b
    add-int/lit8 v10, v10, 0x1

    const/4 v6, 0x1

    goto :goto_2

    :cond_c
    new-instance v0, LET0;

    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUp1;

    invoke-direct {v0, v1}, LET0;-><init>(LUp1;)V

    iput-object v0, v4, LYE1;->a:Ljava/lang/Object;

    :goto_8
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
