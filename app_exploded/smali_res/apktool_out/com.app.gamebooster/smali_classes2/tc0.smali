.class public final Ltc0;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LHG;

.field public final synthetic i:LhI1;


# direct methods
.method public constructor <init>(LHG;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, Ltc0;->h:LHG;

    check-cast p2, LhI1;

    iput-object p2, p0, Ltc0;->i:LhI1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Ltc0;

    iget-object v1, p0, Ltc0;->h:LHG;

    iget-object v2, p0, Ltc0;->i:LhI1;

    invoke-direct {v0, v1, v2, p2}, Ltc0;-><init>(LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, Ltc0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Ltc0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Ltc0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Ltc0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Ltc0;->f:I

    iget-object v2, p0, Ltc0;->h:LHG;

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Ltc0;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Ltc0;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    :goto_0
    move-object p1, v1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_3
    iget-object v1, p0, Ltc0;->g:Ljava/lang/Object;

    check-cast v1, Lql;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Ltc0;->g:Ljava/lang/Object;

    check-cast p1, Lql;

    :goto_1
    invoke-static {v2}, Luh0;->C(LHG;)Z

    move-result v1

    if-eqz v1, :cond_7

    :try_start_2
    iget-object v1, p0, Ltc0;->i:LhI1;

    iput-object p1, p0, Ltc0;->g:Ljava/lang/Object;

    iput v5, p0, Ltc0;->f:I

    invoke-interface {v1, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v1, v0, :cond_5

    goto :goto_4

    :cond_5
    move-object v1, p1

    :goto_2
    :try_start_3
    iput-object v1, p0, Ltc0;->g:Ljava/lang/Object;

    iput v4, p0, Ltc0;->f:I

    sget-object p1, LNp1;->c:LNp1;

    invoke-static {v1, p1, p0}, LU51;->m(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0

    if-ne p1, v0, :cond_2

    goto :goto_4

    :catch_1
    move-exception v1

    move-object v7, v1

    move-object v1, p1

    move-object p1, v7

    :goto_3
    invoke-static {v2}, Luh0;->C(LHG;)Z

    move-result v6

    if-eqz v6, :cond_6

    iput-object v1, p0, Ltc0;->g:Ljava/lang/Object;

    iput v3, p0, Ltc0;->f:I

    sget-object p1, LNp1;->c:LNp1;

    invoke-static {v1, p1, p0}, LU51;->m(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    :goto_4
    return-object v0

    :cond_6
    throw p1

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
