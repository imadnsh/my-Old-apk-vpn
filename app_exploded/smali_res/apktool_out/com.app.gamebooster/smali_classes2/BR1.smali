.class public final LBR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LEI0;

.field public final synthetic i:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    check-cast p1, LEI0;

    iput-object p1, p0, LBR1;->h:LEI0;

    iput-object p2, p0, LBR1;->i:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, LBR1;->j:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LBR1;

    iget-object v1, p0, LBR1;->i:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, LBR1;->j:Lkotlin/jvm/functions/Function2;

    iget-object v3, p0, LBR1;->h:LEI0;

    invoke-direct {v0, v3, v1, v2, p2}, LBR1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, LBR1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LBR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LBR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LBR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LBR1;->f:I

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LBR1;->i:Ljava/util/concurrent/atomic/AtomicReference;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LBR1;->g:Ljava/lang/Object;

    check-cast v0, LAR1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LBR1;->g:Ljava/lang/Object;

    check-cast v1, LAR1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LBR1;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, LAR1;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object v6

    invoke-static {v6}, Luh0;->y(LHG;)LZA0;

    move-result-object v6

    iget-object v7, p0, LBR1;->h:LEI0;

    invoke-interface {v7, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v1, v6, p1}, LAR1;-><init>(LZA0;Ljava/lang/Object;)V

    invoke-virtual {v5, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LAR1;

    if-eqz p1, :cond_3

    iget-object p1, p1, LAR1;->a:LZA0;

    iput-object v1, p0, LBR1;->g:Ljava/lang/Object;

    iput v4, p0, LBR1;->f:I

    invoke-static {p1, p0}, Luh0;->k(LZA0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    :try_start_1
    iget-object p1, p0, LBR1;->j:Lkotlin/jvm/functions/Function2;

    iget-object v4, v1, LAR1;->b:Ljava/lang/Object;

    iput-object v1, p0, LBR1;->g:Ljava/lang/Object;

    iput v3, p0, LBR1;->f:I

    invoke-interface {p1, v4, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    move-object v0, v1

    :cond_5
    :goto_2
    invoke-virtual {v5, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v0, :cond_5

    :goto_3
    return-object p1

    :catchall_1
    move-exception p1

    move-object v0, v1

    :goto_4
    invoke-virtual {v5, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_7

    goto :goto_4

    :cond_7
    throw p1
.end method
