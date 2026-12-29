.class public abstract Landroidx/work/CoroutineWorker;
.super LBP0;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u000cH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000cH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR \u0010 \u001a\u0008\u0012\u0004\u0012\u00020\t0\u001f8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R \u0010%\u001a\u00020$8\u0016X\u0097\u0004\u00a2\u0006\u0012\n\u0004\u0008%\u0010&\u0012\u0004\u0008)\u0010\u0019\u001a\u0004\u0008\'\u0010(\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006*"
    }
    d2 = {
        "Landroidx/work/CoroutineWorker;",
        "LBP0;",
        "Landroid/content/Context;",
        "appContext",
        "Landroidx/work/WorkerParameters;",
        "params",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "Lcom/google/common/util/concurrent/ListenableFuture;",
        "LAP0;",
        "startWork",
        "()Lcom/google/common/util/concurrent/ListenableFuture;",
        "Lvc0;",
        "getForegroundInfo",
        "(LyF;)Ljava/lang/Object;",
        "LsJ;",
        "data",
        "LTi2;",
        "setProgress",
        "(LsJ;LyF;)Ljava/lang/Object;",
        "foregroundInfo",
        "setForeground",
        "(Lvc0;LyF;)Ljava/lang/Object;",
        "getForegroundInfoAsync",
        "onStopped",
        "()V",
        "LRA;",
        "job",
        "LRA;",
        "getJob$work_runtime_release",
        "()LRA;",
        "LnS1;",
        "future",
        "LnS1;",
        "getFuture$work_runtime_release",
        "()LnS1;",
        "LKG;",
        "coroutineContext",
        "LKG;",
        "getCoroutineContext",
        "()LKG;",
        "getCoroutineContext$annotations",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final coroutineContext:LKG;

.field private final future:LnS1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LnS1;"
        }
    .end annotation
.end field

.field private final job:LRA;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LBP0;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object p1

    iput-object p1, p0, Landroidx/work/CoroutineWorker;->job:LRA;

    new-instance p1, LnS1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/work/CoroutineWorker;->future:LnS1;

    new-instance p2, Lk5;

    const/16 v0, 0x16

    invoke-direct {p2, p0, v0}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0}, LBP0;->getTaskExecutor()Lv62;

    move-result-object v0

    check-cast v0, Lev2;

    iget-object v0, v0, Lev2;->a:LDQ1;

    invoke-virtual {p1, p2, v0}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    sget-object p1, LJU;->a:LAP;

    iput-object p1, p0, Landroidx/work/CoroutineWorker;->coroutineContext:LKG;

    return-void
.end method

.method public static a(Landroidx/work/CoroutineWorker;)V
    .locals 1

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->future:LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    instance-of v0, v0, LD0;

    if-eqz v0, :cond_0

    iget-object p0, p0, Landroidx/work/CoroutineWorker;->job:LRA;

    const/4 v0, 0x0

    check-cast p0, LnB0;

    invoke-virtual {p0, v0}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public static synthetic getCoroutineContext$annotations()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    return-void
.end method

.method public static synthetic getForegroundInfo$suspendImpl(Landroidx/work/CoroutineWorker;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/CoroutineWorker;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Not implemented"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public abstract doWork(LyF;)Ljava/lang/Object;
.end method

.method public getCoroutineContext()LKG;
    .locals 1

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->coroutineContext:LKG;

    return-object v0
.end method

.method public getForegroundInfo(LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1}, Landroidx/work/CoroutineWorker;->getForegroundInfo$suspendImpl(Landroidx/work/CoroutineWorker;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/work/CoroutineWorker;->getCoroutineContext()LKG;

    move-result-object v1

    invoke-virtual {v1, v0}, Lr0;->plus(LHG;)LHG;

    move-result-object v1

    invoke-static {v1}, LZI;->b(LHG;)LuF;

    move-result-object v1

    new-instance v2, LcB0;

    invoke-direct {v2, v0}, LcB0;-><init>(LaB0;)V

    new-instance v0, LWG;

    const/4 v3, 0x0

    invoke-direct {v0, v2, p0, v3}, LWG;-><init>(LcB0;Landroidx/work/CoroutineWorker;LyF;)V

    const/4 v4, 0x3

    invoke-static {v1, v3, v3, v0, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-object v2
.end method

.method public final getFuture$work_runtime_release()LnS1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LnS1;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->future:LnS1;

    return-object v0
.end method

.method public final getJob$work_runtime_release()LRA;
    .locals 1

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->job:LRA;

    return-object v0
.end method

.method public final onStopped()V
    .locals 2

    invoke-super {p0}, LBP0;->onStopped()V

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->future:LnS1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, La1;->cancel(Z)Z

    return-void
.end method

.method public final setForeground(Lvc0;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvc0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, LBP0;->setForegroundAsync(Lvc0;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object p1

    const-string v0, "setForegroundAsync(foregroundInfo)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_1

    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    throw p1

    :cond_1
    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, LwP0;

    invoke-direct {p2, v0, p1}, LwP0;-><init>(Lnu;Lcom/google/common/util/concurrent/ListenableFuture;)V

    sget-object v1, LUT;->a:LUT;

    invoke-interface {p1, p2, v1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance p2, LvP0;

    const/4 v1, 0x1

    invoke-direct {p2, v1, p1}, LvP0;-><init>(ILcom/google/common/util/concurrent/ListenableFuture;)V

    invoke-virtual {v0, p2}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final setProgress(LsJ;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LsJ;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, LBP0;->setProgressAsync(LsJ;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object p1

    const-string v0, "setProgressAsync(data)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_1

    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    throw p1

    :cond_1
    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, LwP0;

    invoke-direct {p2, v0, p1}, LwP0;-><init>(Lnu;Lcom/google/common/util/concurrent/ListenableFuture;)V

    sget-object v1, LUT;->a:LUT;

    invoke-interface {p1, p2, v1}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance p2, LvP0;

    const/4 v1, 0x1

    invoke-direct {p2, v1, p1}, LvP0;-><init>(ILcom/google/common/util/concurrent/ListenableFuture;)V

    invoke-virtual {v0, p2}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final startWork()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture;"
        }
    .end annotation

    invoke-virtual {p0}, Landroidx/work/CoroutineWorker;->getCoroutineContext()LKG;

    move-result-object v0

    iget-object v1, p0, Landroidx/work/CoroutineWorker;->job:LRA;

    invoke-virtual {v0, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    new-instance v1, LXG;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LXG;-><init>(Landroidx/work/CoroutineWorker;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iget-object v0, p0, Landroidx/work/CoroutineWorker;->future:LnS1;

    return-object v0
.end method
