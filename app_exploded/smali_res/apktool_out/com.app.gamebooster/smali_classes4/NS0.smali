.class public final LNS0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ljn0;

.field public final synthetic h:LfS0;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljn0;LfS0;Ljava/lang/String;Ljava/lang/Throwable;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljn0;",
            "LfS0;",
            "Ljava/lang/String;",
            "Ljava/lang/Throwable;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LNS0;->g:Ljn0;

    iput-object p2, p0, LNS0;->h:LfS0;

    iput-object p3, p0, LNS0;->i:Ljava/lang/String;

    iput-object p4, p0, LNS0;->j:Ljava/lang/Throwable;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LNS0;

    iget-object v3, p0, LNS0;->i:Ljava/lang/String;

    iget-object v4, p0, LNS0;->j:Ljava/lang/Throwable;

    iget-object v1, p0, LNS0;->g:Ljn0;

    iget-object v2, p0, LNS0;->h:LfS0;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LNS0;-><init>(Ljn0;LfS0;Ljava/lang/String;Ljava/lang/Throwable;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNS0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNS0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNS0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNS0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    sget-object p1, LhS0;->a:LhS0;

    iget-object v3, p0, LNS0;->g:Ljn0;

    iget-object v1, p0, LNS0;->h:LfS0;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, LNS0;->i:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x0

    iget-object v6, p0, LNS0;->j:Ljava/lang/Throwable;

    if-eqz v6, :cond_2

    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_2
    move-object v7, v1

    :goto_0
    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v8

    goto :goto_1

    :cond_3
    move-object v8, v1

    :goto_1
    if-eqz v6, :cond_4

    invoke-static {v6}, LC90;->d0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    :cond_4
    iput v2, p0, LNS0;->f:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v9, p0

    move-object v6, v7

    move-object v7, v8

    move-object v8, v1

    invoke-static/range {v3 .. v9}, LhS0;->a(Lhn0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LNS0;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v0, :cond_5

    return-object v0

    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to log to logger module: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "OneSignal"

    invoke-static {v1, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
