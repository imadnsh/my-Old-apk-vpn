.class public final Lp21;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LcT;


# direct methods
.method public constructor <init>(LcT;LyF;)V
    .locals 0

    iput-object p1, p0, Lp21;->h:LcT;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lp21;

    iget-object v1, p0, Lp21;->h:LcT;

    invoke-direct {v0, v1, p2}, Lp21;-><init>(LcT;LyF;)V

    iput-object p1, v0, Lp21;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lp21;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lp21;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lp21;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lp21;->f:I

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Lp21;->h:LcT;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-ne v1, v3, :cond_1

    iget-object v1, p0, Lp21;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    move-object p1, v1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v1, p0, Lp21;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lp21;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    :goto_0
    :try_start_2
    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object v1

    invoke-static {v1}, Luh0;->C(LHG;)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, v5, LcT;->f:Ljava/lang/Object;

    check-cast v1, Ljr;

    iput-object p1, p0, Lp21;->g:Ljava/lang/Object;

    iput v4, p0, Lp21;->f:I

    invoke-virtual {v1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v11, v1

    move-object v1, p1

    move-object p1, v11

    :goto_1
    move-object v7, p1

    check-cast v7, Li21;

    iget-object p1, v5, LcT;->e:Ljava/lang/Object;

    check-cast p1, LcR;

    sget v6, Lh21;->a:F

    invoke-interface {p1, v6}, LcR;->f0(F)F

    move-result v8

    iget-object p1, v5, LcT;->e:Ljava/lang/Object;

    check-cast p1, LcR;

    sget v6, Lh21;->b:F

    invoke-interface {p1, v6}, LcR;->f0(F)F

    move-result v9

    iget-object p1, v5, LcT;->b:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LlO1;

    iput-object v1, p0, Lp21;->g:Ljava/lang/Object;

    iput v3, p0, Lp21;->f:I

    move-object v10, p0

    invoke-static/range {v5 .. v10}, LcT;->a(LcT;LlO1;Li21;FFLAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v0, :cond_0

    :goto_2
    return-object v0

    :cond_5
    iput-object v2, v5, LcT;->g:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    iput-object v2, v5, LcT;->g:Ljava/lang/Object;

    throw p1
.end method
