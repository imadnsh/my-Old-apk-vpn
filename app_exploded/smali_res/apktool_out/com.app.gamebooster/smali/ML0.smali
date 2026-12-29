.class public final LML0;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LUp1;

.field public g:LUp1;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LXk1;


# direct methods
.method public constructor <init>(LXk1;LyF;)V
    .locals 0

    iput-object p1, p0, LML0;->j:LXk1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LML0;

    iget-object v1, p0, LML0;->j:LXk1;

    invoke-direct {v0, v1, p2}, LML0;-><init>(LXk1;LyF;)V

    iput-object p1, v0, LML0;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LML0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LML0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LML0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LML0;->h:I

    iget-object v2, p0, LML0;->j:LXk1;

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, LML0;->g:LUp1;

    iget-object v5, p0, LML0;->f:LUp1;

    iget-object v6, p0, LML0;->i:Ljava/lang/Object;

    check-cast v6, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LML0;->i:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LML0;->i:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lql;

    sget-object p1, LNp1;->a:LNp1;

    iput-object v1, p0, LML0;->i:Ljava/lang/Object;

    iput v5, p0, LML0;->h:I

    invoke-static {v1, v4, p1, p0}, Lc62;->b(Lql;ZLNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    check-cast p1, LUp1;

    iget-object v5, v2, LXk1;->c:LOl1;

    new-instance v6, Lsd1;

    const-wide/16 v7, 0x0

    invoke-direct {v6, v7, v8}, Lsd1;-><init>(J)V

    invoke-virtual {v5, v6}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v5, 0x0

    move-object v11, v5

    move-object v5, p1

    move-object p1, v1

    move-object v1, v11

    :goto_1
    if-nez v1, :cond_7

    sget-object v6, LNp1;->a:LNp1;

    iput-object p1, p0, LML0;->i:Ljava/lang/Object;

    iput-object v5, p0, LML0;->f:LUp1;

    iput-object v1, p0, LML0;->g:LUp1;

    iput v3, p0, LML0;->h:I

    check-cast p1, LX32;

    invoke-virtual {p1, v6, p0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_4

    :goto_2
    return-object v0

    :cond_4
    move-object v11, v6

    move-object v6, p1

    move-object p1, v11

    :goto_3
    check-cast p1, LLp1;

    iget-object v7, p1, LLp1;->a:Ljava/lang/Object;

    move-object v8, v7

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    move v9, v4

    :goto_4
    if-ge v9, v8, :cond_6

    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    invoke-static {v10}, LpY0;->h(LUp1;)Z

    move-result v10

    if-nez v10, :cond_5

    :goto_5
    move-object p1, v6

    goto :goto_1

    :cond_5
    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_6
    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LUp1;

    goto :goto_5

    :cond_7
    iget-wide v0, v1, LUp1;->c:J

    iget-wide v3, v5, LUp1;->c:J

    invoke-static {v0, v1, v3, v4}, Lsd1;->f(JJ)J

    move-result-wide v0

    iget-object p1, v2, LXk1;->c:LOl1;

    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    invoke-virtual {p1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
