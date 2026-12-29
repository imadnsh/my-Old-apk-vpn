.class public final LpK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Throwable;

.field public g:I

.field public synthetic h:Z

.field public final synthetic i:LAK;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LAK;ILyF;)V
    .locals 0

    iput-object p1, p0, LpK;->i:LAK;

    iput p2, p0, LpK;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LpK;

    iget-object v1, p0, LpK;->i:LAK;

    iget v2, p0, LpK;->j:I

    invoke-direct {v0, v1, v2, p2}, LpK;-><init>(LAK;ILyF;)V

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LpK;->h:Z

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LpK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LpK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LpK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LpK;->g:I

    iget-object v2, p0, LpK;->i:LAK;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-boolean v0, p0, LpK;->h:Z

    iget-object v1, p0, LpK;->f:Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-boolean v1, p0, LpK;->h:Z

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean v1, p0, LpK;->h:Z

    :try_start_1
    iput-boolean v1, p0, LpK;->h:Z

    iput v4, p0, LpK;->g:I

    invoke-static {v2, v1, p0}, LAK;->f(LAK;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    check-cast p1, Lb02;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    :goto_1
    if-eqz v1, :cond_5

    invoke-virtual {v2}, LAK;->g()LVU1;

    move-result-object v2

    iput-object p1, p0, LpK;->f:Ljava/lang/Throwable;

    iput-boolean v1, p0, LpK;->h:Z

    iput v3, p0, LpK;->g:I

    invoke-virtual {v2}, LVU1;->a()Ljava/lang/Integer;

    move-result-object v2

    if-ne v2, v0, :cond_4

    :goto_2
    return-object v0

    :cond_4
    move v0, v1

    move-object v1, p1

    move-object p1, v2

    :goto_3
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    goto :goto_4

    :cond_5
    iget v0, p0, LpK;->j:I

    move v5, v1

    move-object v1, p1

    move p1, v0

    move v0, v5

    :goto_4
    new-instance v2, LdD1;

    invoke-direct {v2, v1, p1}, LdD1;-><init>(Ljava/lang/Throwable;I)V

    move v1, v0

    move-object p1, v2

    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method
