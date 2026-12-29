.class public final LVe1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LJe1;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJe1;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe1;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LVe1;->g:LJe1;

    iput-object p2, p0, LVe1;->h:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LVe1;

    iget-object v0, p0, LVe1;->g:LJe1;

    iget-object v1, p0, LVe1;->h:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LVe1;-><init>(LJe1;Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVe1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVe1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVe1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LVe1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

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

    iget-object p1, p0, LVe1;->g:LJe1;

    iget-object v1, p0, LVe1;->h:Ljava/lang/String;

    iput v2, p0, LVe1;->f:I

    iget-object v3, p1, LJe1;->r:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, p1, LJe1;->b:Lsv0;

    sget-object v5, Lsv0;->IN_PROGRESS:Lsv0;

    if-ne v4, v5, :cond_2

    iget-object v5, p1, LJe1;->a:LQA;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_2
    const/4 v5, 0x0

    :goto_0
    monitor-exit v3

    sget-object v3, LHe1;->a:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    if-eq v3, v2, :cond_8

    const/4 v2, 0x2

    if-eq v3, v2, :cond_5

    const/4 v1, 0x3

    if-eq v3, v1, :cond_3

    sget-object p1, LTi2;->a:LTi2;

    goto :goto_2

    :cond_3
    iget-object p1, p1, LJe1;->c:Ljava/lang/IllegalStateException;

    if-eqz p1, :cond_4

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Initialization failed. Cannot proceed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_1
    throw p1

    :cond_5
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, v5, v1, p0}, LJe1;->c(LPA;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_2

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    :goto_2
    if-ne p1, v0, :cond_7

    return-object v0

    :cond_7
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    if-eqz v1, :cond_9

    const-string v0, "Must call \'initWithContext\' before \'"

    const/16 v2, 0x27

    invoke-static {v2, v0, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :cond_9
    const-string v0, "Must call \'initWithContext\' before use"

    :goto_4
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_5
    monitor-exit v3

    throw p1
.end method
