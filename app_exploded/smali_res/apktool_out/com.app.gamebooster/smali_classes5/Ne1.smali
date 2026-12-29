.class public final LNe1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LJe1;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe1;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LNe1;->g:LJe1;

    iput-object p2, p0, LNe1;->h:Landroid/content/Context;

    iput-object p3, p0, LNe1;->i:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LNe1;

    iget-object v0, p0, LNe1;->h:Landroid/content/Context;

    iget-object v1, p0, LNe1;->i:Ljava/lang/String;

    iget-object v2, p0, LNe1;->g:LJe1;

    invoke-direct {p1, v2, v0, v1, p2}, LNe1;-><init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNe1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNe1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNe1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNe1;->f:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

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

    iget-object p1, p0, LNe1;->g:LJe1;

    iget-object v1, p1, LJe1;->r:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v4, p1, LJe1;->b:Lsv0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lsv0;->IN_PROGRESS:Lsv0;

    if-eq v4, v5, :cond_3

    sget-object v6, Lsv0;->SUCCESS:Lsv0;

    if-ne v4, v6, :cond_2

    goto :goto_0

    :cond_2
    move v4, v2

    goto :goto_1

    :cond_3
    :goto_0
    move v4, v3

    :goto_1
    if-eqz v4, :cond_4

    iget-object p1, p1, LJe1;->a:LQA;

    move v4, v2

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_4
    iput-object v5, p1, LJe1;->b:Lsv0;

    invoke-static {}, LC90;->a()LQA;

    move-result-object v4

    iput-object v4, p1, LJe1;->a:LQA;

    new-instance v4, Ljava/lang/IllegalStateException;

    const-string v5, "OneSignal initWithContext failed."

    invoke-direct {v4, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object v4, p1, LJe1;->c:Ljava/lang/IllegalStateException;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x0

    move v4, v3

    :goto_2
    monitor-exit v1

    if-nez v4, :cond_7

    sget-object v1, LfS0;->DEBUG:LfS0;

    const-string v4, "initWithContext: init already in progress or completed, awaiting completion"

    invoke-static {v1, v4}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iput v3, p0, LNe1;->f:I

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_3
    iget-object p1, p0, LNe1;->g:LJe1;

    iget-object p1, p1, LJe1;->b:Lsv0;

    sget-object v0, Lsv0;->SUCCESS:Lsv0;

    if-ne p1, v0, :cond_6

    move v2, v3

    :cond_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_7
    iget-object p1, p0, LNe1;->g:LJe1;

    iget-object v0, p0, LNe1;->h:Landroid/content/Context;

    iget-object v1, p0, LNe1;->i:Ljava/lang/String;

    invoke-static {p1, v0, v1}, LJe1;->b(LJe1;Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :goto_4
    monitor-exit v1

    throw p1
.end method
