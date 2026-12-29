.class public final Lpa2;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final synthetic c:Lqa2;


# direct methods
.method public constructor <init>(Lqa2;Ljm;)V
    .locals 0

    iput-object p1, p0, Lpa2;->c:Lqa2;

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    return-void
.end method


# virtual methods
.method public final d()V
    .locals 1

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    invoke-virtual {p0}, Lpa2;->m()V

    return-void
.end method

.method public final f(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1}, Ljm;->e(Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lpa2;->m()V

    return-void
.end method

.method public final h(ILjava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    invoke-static {p1}, Ljm;->a(I)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lpa2;->m()V

    :cond_0
    return-void
.end method

.method public final m()V
    .locals 4

    iget-object v0, p0, Lpa2;->c:Lqa2;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lpa2;->c:Lqa2;

    iget-object v1, v1, Lqa2;->c:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Pair;

    if-nez v1, :cond_0

    iget-object v2, p0, Lpa2;->c:Lqa2;

    iget v3, v2, Lqa2;->b:I

    add-int/lit8 v3, v3, -0x1

    iput v3, v2, Lqa2;->b:I

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_1

    iget-object v0, p0, Lpa2;->c:Lqa2;

    iget-object v0, v0, Lqa2;->d:Ljava/util/concurrent/Executor;

    new-instance v2, Lp80;

    const/16 v3, 0x10

    invoke-direct {v2, v3, p0, v1}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_1
    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method
