.class public final LvA;
.super LGy0;
.source "SourceFile"


# instance fields
.field public final c:Ljava/util/concurrent/Executor;

.field public final synthetic d:LwA;

.field public final synthetic e:I

.field public final synthetic f:LwA;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LwA;LAi;Ljava/util/concurrent/Executor;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LvA;->e:I

    .line 5
    iput-object p1, p0, LvA;->f:LwA;

    .line 6
    invoke-direct {p0, p1, p3}, LvA;-><init>(LwA;Ljava/util/concurrent/Executor;)V

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    iput-object p2, p0, LvA;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LwA;Ljava/util/concurrent/Callable;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LvA;->e:I

    .line 9
    iput-object p1, p0, LvA;->f:LwA;

    .line 10
    sget-object v0, LWT;->a:LWT;

    invoke-direct {p0, p1, v0}, LvA;-><init>(LwA;Ljava/util/concurrent/Executor;)V

    .line 11
    iput-object p2, p0, LvA;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LwA;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    iput-object p1, p0, LvA;->d:LwA;

    .line 2
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p2, p0, LvA;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LvA;->d:LwA;

    iput-object v0, v1, LwA;->g:LvA;

    instance-of v0, p1, Ljava/util/concurrent/ExecutionException;

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/concurrent/ExecutionException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {v1, p1}, LZ0;->setException(Ljava/lang/Throwable;)Z

    return-void

    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    invoke-virtual {v1, p1}, LZ0;->cancel(Z)Z

    return-void

    :cond_1
    invoke-virtual {v1, p1}, LZ0;->setException(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LvA;->d:LwA;

    const/4 v1, 0x0

    iput-object v1, v0, LwA;->g:LvA;

    iget v0, p0, LvA;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvA;->f:LwA;

    invoke-virtual {v0, p1}, LZ0;->set(Ljava/lang/Object;)Z

    goto :goto_0

    :pswitch_0
    check-cast p1, Lcom/google/common/util/concurrent/ListenableFuture;

    iget-object v0, p0, LvA;->f:LwA;

    invoke-virtual {v0, p1}, LZ0;->setFuture(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LvA;->d:LwA;

    invoke-virtual {v0}, LZ0;->isDone()Z

    move-result v0

    return v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LvA;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvA;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Callable;

    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LvA;->g:Ljava/lang/Object;

    check-cast v0, LAi;

    invoke-interface {v0}, LAi;->call()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v1

    const-string v2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s"

    invoke-static {v0, v2, v1}, LCg2;->A(Ljava/lang/Object;Ljava/lang/String;Lcom/google/common/util/concurrent/ListenableFuture;)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget v0, p0, LvA;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvA;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Callable;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LvA;->g:Ljava/lang/Object;

    check-cast v0, LAi;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
