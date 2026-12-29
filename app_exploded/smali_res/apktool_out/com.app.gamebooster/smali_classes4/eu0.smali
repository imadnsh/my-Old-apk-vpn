.class public final Leu0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Lj41;

.field public g:LPt0;

.field public h:I

.field public final synthetic i:LPt0;


# direct methods
.method public constructor <init>(LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Leu0;->i:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Leu0;

    iget-object v1, p0, Leu0;->i:LPt0;

    invoke-direct {v0, v1, p1}, Leu0;-><init>(LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Leu0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Leu0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Leu0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Leu0;->h:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Leu0;->i:LPt0;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, Leu0;->g:LPt0;

    iget-object v4, p0, Leu0;->f:Lj41;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v5, LPt0;->D:Lj41;

    iput-object p1, p0, Leu0;->f:Lj41;

    iput-object v5, p0, Leu0;->g:LPt0;

    iput v4, p0, Leu0;->h:I

    invoke-virtual {p1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p1

    move-object v1, v5

    :goto_0
    const/4 p1, 0x0

    :try_start_0
    iget-object v6, v1, LPt0;->C:Ljava/util/ArrayList;

    new-instance v7, Ldu0;

    invoke-direct {v7, v1}, Ldu0;-><init>(LPt0;)V

    invoke-static {v6, v7}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4, p1}, Lj41;->g(Ljava/lang/Object;)V

    iput-object p1, p0, Leu0;->f:Lj41;

    iput-object p1, p0, Leu0;->g:LPt0;

    iput v3, p0, Leu0;->h:I

    invoke-virtual {v5, p0}, LPt0;->D(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    iput v2, p0, Leu0;->h:I

    invoke-virtual {v5, p0}, LPt0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception v0

    invoke-virtual {v4, p1}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method
