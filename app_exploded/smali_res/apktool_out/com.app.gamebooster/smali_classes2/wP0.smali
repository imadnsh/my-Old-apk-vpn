.class public final LwP0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/common/util/concurrent/ListenableFuture;

.field public final c:Lnu;


# direct methods
.method public constructor <init>(Lcom/google/common/util/concurrent/ListenableFuture;Lnu;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LwP0;->a:I

    const-string v0, "futureToObserve"

    invoke-static {p1, v0}, Lbz0;->r(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwP0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    iput-object p2, p0, LwP0;->c:Lnu;

    return-void
.end method

.method public constructor <init>(Lnu;Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LwP0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwP0;->c:Lnu;

    iput-object p2, p0, LwP0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LwP0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LwP0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v1

    iget-object v2, p0, LwP0;->c:Lnu;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Lnu;->j(Ljava/lang/Throwable;)Z

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-static {v0}, LZ1;->getUninterruptibly(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    invoke-virtual {v2, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :goto_0
    return-void

    :cond_1
    new-instance v0, Lkotlin/KotlinNullPointerException;

    invoke-direct {v0}, Lkotlin/KotlinNullPointerException;-><init>()V

    const-class v1, Lbz0;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, LwP0;->c:Lnu;

    :try_start_1
    iget-object v1, p0, LwP0;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lnu;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_2

    move-object v2, v1

    :cond_2
    instance-of v1, v1, Ljava/util/concurrent/CancellationException;

    if-eqz v1, :cond_3

    invoke-virtual {v0, v2}, Lnu;->j(Ljava/lang/Throwable;)Z

    goto :goto_1

    :cond_3
    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
