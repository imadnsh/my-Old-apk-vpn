.class public final LMR0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LLR0;

.field public final synthetic h:LiS0;


# direct methods
.method public constructor <init>(LLR0;LiS0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLR0;",
            "LiS0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LMR0;->g:LLR0;

    iput-object p2, p0, LMR0;->h:LiS0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LMR0;

    iget-object v0, p0, LMR0;->g:LLR0;

    iget-object v1, p0, LMR0;->h:LiS0;

    invoke-direct {p1, v0, v1, p2}, LMR0;-><init>(LLR0;LiS0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LMR0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LMR0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LMR0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LMR0;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LMR0;->g:LLR0;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v3, LLR0;->a:Lin0;

    iput v5, p0, LMR0;->f:I

    check-cast p1, LnS0;

    iget-object v1, p0, LMR0;->h:LiS0;

    invoke-virtual {p1, v1, p0}, LnS0;->a(LiS0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    iget-object p1, v3, LLR0;->a:Lin0;

    iput v4, p0, LMR0;->f:I

    if-ne v2, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    return-object v2
.end method
