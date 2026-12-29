.class public final LwA;
.super LF6;
.source "SourceFile"


# static fields
.field public static final h:LzM0;


# instance fields
.field public e:Lfs0;

.field public final f:Z

.field public g:LvA;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LzM0;

    const-class v1, LwA;

    invoke-direct {v0, v1}, LzM0;-><init>(Ljava/lang/Class;)V

    sput-object v0, LwA;->h:LzM0;

    return-void
.end method

.method public constructor <init>(Lfs0;Z)V
    .locals 2

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, p0, LF6;->a:Ljava/util/Set;

    iput v0, p0, LF6;->b:I

    iput-object p1, p0, LwA;->e:Lfs0;

    iput-boolean p2, p0, LwA;->f:Z

    return-void
.end method


# virtual methods
.method public final afterDone()V
    .locals 3

    invoke-super {p0}, LZ0;->afterDone()V

    iget-object v0, p0, LwA;->e:Lfs0;

    const/4 v1, 0x0

    iput-object v1, p0, LwA;->e:Lfs0;

    iput-object v1, p0, LwA;->g:LvA;

    invoke-virtual {p0}, LZ0;->isCancelled()Z

    move-result v1

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    and-int/2addr v1, v2

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LZ0;->wasInterrupted()Z

    move-result v1

    invoke-virtual {v0}, Lfs0;->l()Luj2;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/concurrent/Future;

    invoke-interface {v2, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final h(Lfs0;)V
    .locals 3

    sget-object v0, LF6;->c:Lje0;

    invoke-virtual {v0, p0}, Lje0;->r(LwA;)I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "Less than 0 remaining futures"

    invoke-static {v1, v2}, LCg2;->D(ZLjava/lang/String;)V

    if-nez v0, :cond_4

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lfs0;->l()Luj2;

    move-result-object p1

    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Future;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v1

    if-nez v1, :cond_1

    :try_start_0
    invoke-static {v0}, Lrf0;->b(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-virtual {p0, v0}, LwA;->i(Ljava/lang/Throwable;)V

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {p0, v0}, LwA;->i(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    iput-object p1, p0, LF6;->a:Ljava/util/Set;

    iget-object v0, p0, LwA;->g:LvA;

    if-eqz v0, :cond_3

    :try_start_1
    iget-object v1, v0, LvA;->c:Ljava/util/concurrent/Executor;

    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v1

    iget-object v0, v0, LvA;->d:LwA;

    invoke-virtual {v0, v1}, LZ0;->setException(Ljava/lang/Throwable;)Z

    :cond_3
    :goto_2
    iput-object p1, p0, LwA;->e:Lfs0;

    :cond_4
    return-void
.end method

.method public final i(Ljava/lang/Throwable;)V
    .locals 5

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v0, p0, LwA;->f:Z

    const-string v1, "Got more than one input Future failure. Logging failures after the first"

    const-string v2, "Input Future failed with Error"

    if-eqz v0, :cond_6

    invoke-virtual {p0, p1}, LZ0;->setException(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LF6;->a:Ljava/util/Set;

    if-nez v0, :cond_2

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LZ0;->isCancelled()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {p0}, LZ0;->tryInternalFastPathGetFailure()Ljava/lang/Throwable;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    if-eqz v3, :cond_1

    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    goto :goto_0

    :cond_1
    :goto_1
    sget-object v3, LF6;->c:Lje0;

    invoke-virtual {v3, p0, v0}, Lje0;->o(LwA;Ljava/util/Set;)V

    iget-object v0, p0, LF6;->a:Ljava/util/Set;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/util/Set;

    :cond_2
    move-object v3, p1

    :goto_2
    if-eqz v3, :cond_4

    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    goto :goto_2

    :cond_4
    instance-of v0, p1, Ljava/lang/Error;

    if-eqz v0, :cond_5

    move-object v1, v2

    :cond_5
    sget-object v0, LwA;->h:LzM0;

    invoke-virtual {v0}, LzM0;->a()Ljava/util/logging/Logger;

    move-result-object v0

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    invoke-virtual {v0, v2, v1, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_6
    :goto_3
    instance-of v0, p1, Ljava/lang/Error;

    if-eqz v0, :cond_8

    if-eqz v0, :cond_7

    move-object v1, v2

    :cond_7
    sget-object v0, LwA;->h:LzM0;

    invoke-virtual {v0}, LzM0;->a()Ljava/util/logging/Logger;

    move-result-object v0

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    invoke-virtual {v0, v2, v1, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_8
    return-void
.end method

.method public final interruptTask()V
    .locals 1

    iget-object v0, p0, LwA;->g:LvA;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LGy0;->c()V

    :cond_0
    return-void
.end method

.method public final j()V
    .locals 6

    iget-object v0, p0, LwA;->e:Lfs0;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LwA;->e:Lfs0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LwA;->g:LvA;

    if-eqz v0, :cond_2

    :try_start_0
    iget-object v1, v0, LvA;->c:Ljava/util/concurrent/Executor;

    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    iget-object v0, v0, LvA;->d:LwA;

    invoke-virtual {v0, v1}, LZ0;->setException(Ljava/lang/Throwable;)Z

    return-void

    :cond_0
    iget-boolean v0, p0, LwA;->f:Z

    sget-object v1, LWT;->a:LWT;

    if-eqz v0, :cond_1

    iget-object v0, p0, LwA;->e:Lfs0;

    invoke-virtual {v0}, Lfs0;->l()Luj2;

    move-result-object v0

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/common/util/concurrent/ListenableFuture;

    add-int/lit8 v4, v2, 0x1

    new-instance v5, Ll;

    invoke-direct {v5, p0, v3, v2}, Ll;-><init>(LwA;Lcom/google/common/util/concurrent/ListenableFuture;I)V

    invoke-interface {v3, v5, v1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    move v2, v4

    goto :goto_0

    :cond_1
    new-instance v0, Ll;

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-direct {v0, v2, p0, v3}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, p0, LwA;->e:Lfs0;

    invoke-virtual {v2}, Lfs0;->l()Luj2;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-interface {v3, v0, v1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final pendingToString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LwA;->e:Lfs0;

    if-eqz v0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "futures="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-super {p0}, LZ0;->pendingToString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
