.class public final LKh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LAD1;

.field public g:Ler;

.field public h:I

.field public final synthetic i:Ljr;


# direct methods
.method public constructor <init>(Ljr;LyF;)V
    .locals 0

    iput-object p1, p0, LKh0;->i:Ljr;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LKh0;

    iget-object v0, p0, LKh0;->i:Ljr;

    invoke-direct {p1, v0, p2}, LKh0;-><init>(Ljr;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKh0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKh0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LKh0;->h:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LKh0;->g:Ler;

    iget-object v3, p0, LKh0;->f:LAD1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v3, p0, LKh0;->i:Ljr;

    :try_start_1
    new-instance p1, Ler;

    invoke-direct {p1, v3}, Ler;-><init>(Ljr;)V

    move-object v1, p1

    :cond_2
    :goto_0
    iput-object v3, p0, LKh0;->f:LAD1;

    iput-object v1, p0, LKh0;->g:Ler;

    iput v2, p0, LKh0;->h:I

    invoke-virtual {v1, p0}, Ler;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v1}, Ler;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LTi2;

    sget-object p1, LLh0;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    sget-object v5, LVW1;->j:LJh0;

    iget-object v5, v5, LT31;->h:LP31;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, LP31;->h()Z

    move-result v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v5, v2, :cond_4

    move v4, v2

    :cond_4
    :try_start_3
    monitor-exit p1

    if-eqz v4, :cond_2

    invoke-static {}, LVW1;->a()V

    goto :goto_0

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_5
    const/4 p1, 0x0

    invoke-interface {v3, p1}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_2
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    invoke-static {v3, p1}, Laz0;->e(LAD1;Ljava/lang/Throwable;)V

    throw v0
.end method
