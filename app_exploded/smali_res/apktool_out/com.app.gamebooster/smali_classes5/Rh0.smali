.class public final LRh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LQh0$b;


# direct methods
.method public constructor <init>(LQh0$b;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQh0$b;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LRh0;->g:LQh0$b;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LRh0;

    iget-object v1, p0, LRh0;->g:LQh0$b;

    invoke-direct {v0, v1, p1}, LRh0;-><init>(LQh0$b;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LRh0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LRh0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LRh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LRh0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LRh0;->g:LQh0$b;

    iget-object p1, p1, LQh0$b;->a:LQh0;

    iput v2, p0, LRh0;->f:I

    invoke-virtual {p1, p0}, LQh0;->b(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
