.class public final Le41;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:Ljava/lang/Object;

.field public h:Lh41;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lh41;

.field public final synthetic l:LP32;


# direct methods
.method public constructor <init>(Lh41;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 1

    sget-object v0, La41;->a:La41;

    iput-object p1, p0, Le41;->k:Lh41;

    check-cast p2, LP32;

    iput-object p2, p0, Le41;->l:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Le41;

    sget-object v1, La41;->a:La41;

    iget-object v1, p0, Le41;->k:Lh41;

    iget-object v2, p0, Le41;->l:LP32;

    invoke-direct {v0, v1, v2, p2}, Le41;-><init>(Lh41;Lkotlin/jvm/functions/Function1;LyF;)V

    iput-object p1, v0, Le41;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Le41;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Le41;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Le41;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Le41;->i:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Le41;->g:Ljava/lang/Object;

    check-cast v0, Lh41;

    iget-object v1, p0, Le41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, p0, Le41;->j:Ljava/lang/Object;

    check-cast v2, Lc41;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Le41;->h:Lh41;

    iget-object v3, p0, Le41;->g:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Le41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v6, p0, Le41;->j:Ljava/lang/Object;

    check-cast v6, Lc41;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v1

    :goto_0
    move-object v1, v5

    goto :goto_3

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Le41;->j:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, Lc41;

    sget-object v5, La41;->a:La41;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    sget-object v5, LV81;->h:LV81;

    invoke-interface {p1, v5}, LHG;->get(LGG;)LFG;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, LZA0;

    invoke-direct {v1, p1}, Lc41;-><init>(LZA0;)V

    iget-object p1, p0, Le41;->k:Lh41;

    iget-object v5, p1, Lh41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_1
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc41;

    if-eqz v6, :cond_4

    sget-object v7, La41;->a:La41;

    invoke-virtual {v7, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v7

    if-ltz v7, :cond_3

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/util/concurrent/CancellationException;

    const-string v0, "Current mutation had a higher priority"

    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_2
    invoke-virtual {v5, v6, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    if-eqz v6, :cond_5

    iget-object v5, v6, Lc41;->a:LZA0;

    new-instance v6, Landroidx/compose/animation/core/MutationInterruptedException;

    invoke-direct {v6}, Landroidx/compose/animation/core/MutationInterruptedException;-><init>()V

    invoke-interface {v5, v6}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    iget-object v5, p1, Lh41;->b:Lj41;

    iput-object v1, p0, Le41;->j:Ljava/lang/Object;

    iput-object v5, p0, Le41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v6, p0, Le41;->l:LP32;

    iput-object v6, p0, Le41;->g:Ljava/lang/Object;

    iput-object p1, p0, Le41;->h:Lh41;

    iput v3, p0, Le41;->i:I

    invoke-virtual {v5, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_6

    goto :goto_4

    :cond_6
    move-object v3, v6

    move-object v6, v1

    goto :goto_0

    :goto_3
    :try_start_1
    iput-object v6, p0, Le41;->j:Ljava/lang/Object;

    iput-object v1, p0, Le41;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, Le41;->g:Ljava/lang/Object;

    iput-object v4, p0, Le41;->h:Lh41;

    iput v2, p0, Le41;->i:I

    invoke-interface {v3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-ne v2, v0, :cond_7

    :goto_4
    return-object v0

    :cond_7
    move-object v0, p1

    move-object p1, v2

    move-object v2, v6

    :goto_5
    :try_start_2
    iget-object v0, v0, Lh41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_8
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eq v3, v2, :cond_8

    :goto_6
    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    return-object p1

    :catchall_1
    move-exception p1

    goto :goto_9

    :catchall_2
    move-exception v0

    move-object v2, v0

    move-object v0, p1

    move-object p1, v2

    move-object v2, v6

    :goto_7
    :try_start_3
    iget-object v0, v0, Lh41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_8
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_a

    goto :goto_8

    :cond_a
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_9
    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_b
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v6, :cond_4

    goto/16 :goto_1
.end method
