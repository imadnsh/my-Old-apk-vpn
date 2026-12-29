.class public final LJt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LPt0;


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

    iput-object p1, p0, LJt0;->g:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LJt0;

    iget-object v1, p0, LJt0;->g:LPt0;

    invoke-direct {v0, v1, p1}, LJt0;-><init>(LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LJt0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LJt0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LJt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJt0;->f:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LJt0;->g:LPt0;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v5, LPt0;->e:Lop0;

    check-cast p1, LOk2;

    sget-object v1, Ljm0;->a:Ljm0;

    invoke-virtual {p1}, LOk2;->d()LKq0;

    move-result-object v6

    invoke-virtual {v6}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    const-string p1, ""

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, LOk2;->d()LKq0;

    move-result-object p1

    invoke-virtual {p1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object p1

    :goto_0
    iget-object v1, v5, LPt0;->s:Lcm0;

    new-instance v6, Lsp0;

    invoke-direct {v6, p1}, Lsp0;-><init>(Ljava/lang/String;)V

    iput v4, p0, LJt0;->f:I

    check-cast v1, LGD;

    invoke-virtual {v1, v6, p0}, LGD;->b(Lsp0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_1
    check-cast p1, LPA;

    iput v3, p0, LJt0;->f:I

    check-cast p1, LQA;

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    check-cast p1, LuK1;

    if-eqz p1, :cond_7

    iput v2, p0, LJt0;->f:I

    invoke-static {v5, p1, p0}, LPt0;->w(LPt0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    :goto_3
    return-object v0

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
