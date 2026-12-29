.class public final LEy0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lte0;


# direct methods
.method public constructor <init>(Lte0;LyF;)V
    .locals 0

    iput-object p1, p0, LEy0;->g:Lte0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LEy0;

    iget-object v1, p0, LEy0;->g:Lte0;

    invoke-direct {v0, v1, p2}, LEy0;-><init>(Lte0;LyF;)V

    iput-object p1, v0, LEy0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LEy0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LEy0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LEy0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LEy0;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    iget-object v0, p0, LEy0;->g:Lte0;

    :try_start_0
    new-instance v1, Lba2;

    invoke-direct {v1}, Lba2;-><init>()V

    invoke-static {p1}, Luh0;->y(LHG;)LZA0;

    move-result-object p1

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Luh0;->B(LZA0;ZLdB0;)LRU;

    move-result-object p1

    iput-object p1, v1, Lba2;->f:LRU;

    sget-object p1, Lba2;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    :cond_0
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result v2

    if-eqz v2, :cond_2

    const/4 p1, 0x2

    if-eq v2, p1, :cond_3

    const/4 p1, 0x3

    if-ne v2, p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lba2;->l(I)V

    const/4 p1, 0x0

    throw p1

    :cond_2
    const/4 v3, 0x0

    invoke-virtual {p1, v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v2
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v2, :cond_0

    :cond_3
    :goto_0
    :try_start_1
    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, Lba2;->k()V

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-virtual {v1}, Lba2;->k()V

    throw p1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    :goto_1
    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Blocking call was interrupted due to parent cancellation"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object p1

    throw p1
.end method
