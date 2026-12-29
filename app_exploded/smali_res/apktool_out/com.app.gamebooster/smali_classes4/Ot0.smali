.class public final LOt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LPt0;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LPt0;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LOt0;->g:LPt0;

    iput-object p2, p0, LOt0;->h:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LOt0;

    iget-object v1, p0, LOt0;->g:LPt0;

    iget-object v2, p0, LOt0;->h:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p1}, LOt0;-><init>(LPt0;Ljava/lang/String;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LOt0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LOt0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LOt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LOt0;->f:I

    iget-object v2, p0, LOt0;->g:LPt0;

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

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
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v2, LPt0;->s:Lcm0;

    new-instance v1, Lsp0;

    iget-object v6, p0, LOt0;->h:Ljava/lang/String;

    invoke-direct {v1, v6}, Lsp0;-><init>(Ljava/lang/String;)V

    iput v5, p0, LOt0;->f:I

    check-cast p1, LGD;

    invoke-virtual {p1, v1, p0}, LGD;->b(Lsp0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_0
    check-cast p1, LPA;

    iput v4, p0, LOt0;->f:I

    check-cast p1, LQA;

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    check-cast p1, LuK1;

    if-eqz p1, :cond_6

    iput v3, p0, LOt0;->f:I

    invoke-static {v2, p1, p0}, LPt0;->w(LPt0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
