.class public final Lf41;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Lg41;

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LZ31;

.field public final synthetic m:Lg41;

.field public final synthetic n:LP32;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LZ31;Lg41;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, Lf41;->l:LZ31;

    iput-object p2, p0, Lf41;->m:Lg41;

    check-cast p3, LP32;

    iput-object p3, p0, Lf41;->n:LP32;

    iput-object p4, p0, Lf41;->o:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lf41;

    iget-object v3, p0, Lf41;->n:LP32;

    iget-object v4, p0, Lf41;->o:Ljava/lang/Object;

    iget-object v1, p0, Lf41;->l:LZ31;

    iget-object v2, p0, Lf41;->m:Lg41;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lf41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)V

    iput-object p1, v0, Lf41;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lf41;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lf41;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lf41;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lf41;->j:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lf41;->g:Ljava/lang/Object;

    check-cast v0, Lg41;

    iget-object v1, p0, Lf41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, p0, Lf41;->k:Ljava/lang/Object;

    check-cast v2, Lb41;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lf41;->i:Lg41;

    iget-object v3, p0, Lf41;->h:Ljava/lang/Object;

    iget-object v5, p0, Lf41;->g:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/functions/Function2;

    iget-object v6, p0, Lf41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v7, p0, Lf41;->k:Ljava/lang/Object;

    check-cast v7, Lb41;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v1

    move-object v1, v6

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lf41;->k:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, Lb41;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    sget-object v5, LV81;->h:LV81;

    invoke-interface {p1, v5}, LHG;->get(LGG;)LFG;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, LZA0;

    iget-object v5, p0, Lf41;->l:LZ31;

    invoke-direct {v1, v5, p1}, Lb41;-><init>(LZ31;LZA0;)V

    iget-object p1, p0, Lf41;->m:Lg41;

    invoke-static {p1, v1}, Lg41;->a(Lg41;Lb41;)V

    iget-object v5, p1, Lg41;->b:Lj41;

    iput-object v1, p0, Lf41;->k:Ljava/lang/Object;

    iput-object v5, p0, Lf41;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v6, p0, Lf41;->n:LP32;

    iput-object v6, p0, Lf41;->g:Ljava/lang/Object;

    iget-object v7, p0, Lf41;->o:Ljava/lang/Object;

    iput-object v7, p0, Lf41;->h:Ljava/lang/Object;

    iput-object p1, p0, Lf41;->i:Lg41;

    iput v3, p0, Lf41;->j:I

    invoke-virtual {v5, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v3, v7

    move-object v7, v1

    move-object v1, v5

    move-object v5, v6

    :goto_0
    :try_start_1
    iput-object v7, p0, Lf41;->k:Ljava/lang/Object;

    iput-object v1, p0, Lf41;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, Lf41;->g:Ljava/lang/Object;

    iput-object v4, p0, Lf41;->h:Ljava/lang/Object;

    iput-object v4, p0, Lf41;->i:Lg41;

    iput v2, p0, Lf41;->j:I

    invoke-interface {v5, v3, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-ne v2, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    move-object v0, p1

    move-object p1, v2

    move-object v2, v7

    :goto_2
    :try_start_2
    iget-object v0, v0, Lg41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_5
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eq v3, v2, :cond_5

    :goto_3
    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    return-object p1

    :catchall_1
    move-exception p1

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object v2, v0

    move-object v0, p1

    move-object p1, v2

    move-object v2, v7

    :goto_4
    :try_start_3
    iget-object v0, v0, Lg41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_5
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_7

    goto :goto_5

    :cond_7
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_6
    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
