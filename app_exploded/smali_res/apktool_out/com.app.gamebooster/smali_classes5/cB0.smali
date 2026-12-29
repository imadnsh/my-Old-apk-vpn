.class public final LcB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/util/concurrent/ListenableFuture;


# instance fields
.field public final a:LnS1;


# direct methods
.method public constructor <init>(LaB0;)V
    .locals 2

    new-instance v0, LnS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LcB0;->a:LnS1;

    new-instance v0, Lt7;

    const/16 v1, 0x1c

    invoke-direct {v0, p0, v1}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    return-void
.end method


# virtual methods
.method public final addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1

    iget-object v0, p0, LcB0;->a:LnS1;

    invoke-virtual {v0, p1, p2}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final cancel(Z)Z
    .locals 1

    iget-object v0, p0, LcB0;->a:LnS1;

    invoke-virtual {v0, p1}, La1;->cancel(Z)Z

    move-result p1

    return p1
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LcB0;->a:LnS1;

    invoke-virtual {v0}, La1;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, LcB0;->a:LnS1;

    invoke-virtual {v0, p1, p2, p3}, La1;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final isCancelled()Z
    .locals 1

    iget-object v0, p0, LcB0;->a:LnS1;

    iget-object v0, v0, La1;->a:Ljava/lang/Object;

    instance-of v0, v0, LD0;

    return v0
.end method

.method public final isDone()Z
    .locals 1

    iget-object v0, p0, LcB0;->a:LnS1;

    invoke-virtual {v0}, La1;->isDone()Z

    move-result v0

    return v0
.end method
