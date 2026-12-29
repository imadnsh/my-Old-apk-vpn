.class public final Lq9;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ls9;


# direct methods
.method public constructor <init>(Ls9;LyF;)V
    .locals 0

    iput-object p1, p0, Lq9;->h:Ls9;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lq9;

    iget-object v1, p0, Lq9;->h:Ls9;

    invoke-direct {v0, v1, p2}, Lq9;-><init>(Ls9;LyF;)V

    iput-object p1, v0, Lq9;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lq9;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lq9;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lq9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lq9;->f:I

    const/4 v2, 0x2

    iget-object v3, p0, Lq9;->h:Ls9;

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lq9;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lq9;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lq9;->g:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lql;

    iput-object v1, p0, Lq9;->g:Ljava/lang/Object;

    iput v4, p0, Lq9;->f:I

    invoke-static {v1, p0, v2}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    check-cast p1, LUp1;

    iget-wide v4, p1, LUp1;->a:J

    iput-wide v4, v3, Ls9;->h:J

    iget-wide v4, p1, LUp1;->c:J

    iput-wide v4, v3, Ls9;->b:J

    :cond_4
    iput-object v1, p0, Lq9;->g:Ljava/lang/Object;

    iput v2, p0, Lq9;->f:I

    invoke-static {v1, p0}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_1
    return-object v0

    :cond_5
    :goto_2
    check-cast p1, LLp1;

    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    move-object v5, p1

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    move v7, v6

    :goto_3
    if-ge v7, v5, :cond_7

    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LUp1;

    iget-boolean v9, v9, LUp1;->d:Z

    if-eqz v9, :cond_6

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result p1

    :goto_4
    if-ge v6, p1, :cond_9

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LUp1;

    iget-wide v7, v7, LUp1;->a:J

    iget-wide v9, v3, Ls9;->h:J

    invoke-static {v7, v8, v9, v10}, LY51;->w(JJ)Z

    move-result v7

    if-eqz v7, :cond_8

    goto :goto_5

    :cond_8
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_9
    const/4 v5, 0x0

    :goto_5
    check-cast v5, LUp1;

    if-nez v5, :cond_a

    invoke-static {v4}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, LUp1;

    :cond_a
    if-eqz v5, :cond_b

    iget-wide v6, v5, LUp1;->a:J

    iput-wide v6, v3, Ls9;->h:J

    iget-wide v5, v5, LUp1;->c:J

    iput-wide v5, v3, Ls9;->b:J

    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    const-wide/16 v0, -0x1

    iput-wide v0, v3, Ls9;->h:J

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
