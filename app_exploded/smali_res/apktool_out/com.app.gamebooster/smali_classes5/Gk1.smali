.class public final LGk1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LXk1;


# direct methods
.method public constructor <init>(LXk1;LyF;)V
    .locals 0

    iput-object p1, p0, LGk1;->g:LXk1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LGk1;

    iget-object v0, p0, LGk1;->g:LXk1;

    invoke-direct {p1, v0, p2}, LGk1;-><init>(LXk1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LGk1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LGk1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LGk1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LGk1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, p0, LGk1;->f:I

    sget p1, LZk1;->a:F

    iget-object p1, p0, LGk1;->g:LXk1;

    iget-object v1, p1, LXk1;->d:LjG0;

    iget-object v1, v1, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    add-int/2addr v1, v3

    invoke-virtual {p1}, LXk1;->m()I

    move-result v4

    if-ge v1, v4, :cond_2

    iget-object v1, p1, LXk1;->d:LjG0;

    iget-object v1, v1, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    add-int/2addr v1, v3

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {p1, v1, v3, p0, v4}, LXk1;->g(LXk1;ILlf2;LAF;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    return-object v2
.end method
