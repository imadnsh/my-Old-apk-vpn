.class public final LwA0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lty2;

.field public final c:LCA0;

.field public d:Ltz0;


# direct methods
.method public constructor <init>(LCA0;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LwA0;->a:Ljava/lang/Object;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_0

    new-instance v1, Lty2;

    new-instance v2, LQy;

    invoke-direct {v2}, LQy;-><init>()V

    invoke-direct {v1, v2}, Lty2;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance v1, Lty2;

    new-instance v2, LW81;

    const/16 v3, 0xf

    invoke-direct {v2, v3}, LW81;-><init>(I)V

    invoke-direct {v1, v2}, Lty2;-><init>(Ljava/lang/Object;)V

    :goto_0
    iput-object v1, p0, LwA0;->b:Lty2;

    iput-object p1, p0, LwA0;->c:LCA0;

    monitor-enter v0

    :try_start_0
    new-instance p1, Lsz0;

    const-string v1, "isolate not initialized"

    const/4 v2, 0x0

    invoke-direct {p1, v1, v2}, Lsz0;-><init>(Ljava/lang/String;I)V

    iput-object p1, p0, LwA0;->d:Ltz0;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public static c(LCA0;LV81;)LwA0;
    .locals 3

    new-instance v0, LwA0;

    invoke-direct {v0, p0}, LwA0;-><init>(LCA0;)V

    iget-object p0, v0, LwA0;->a:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    iget-object v1, v0, LwA0;->c:LCA0;

    const-string v2, "JS_FEATURE_ISOLATE_CLIENT"

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LCA0;->i:Ljava/util/HashSet;

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, LvA0;

    invoke-direct {v1, v0}, LvA0;-><init>(LwA0;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, v0, LwA0;->c:LCA0;

    invoke-virtual {v2, p1, v1}, LCA0;->g(LV81;LvA0;)LRm0;

    move-result-object p1

    new-instance v1, LTe;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LTe;->c:Ljava/lang/Object;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, v1, LTe;->e:Ljava/lang/Object;

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, v1, LTe;->f:Ljava/lang/Object;

    iput-object v0, v1, LTe;->b:Ljava/lang/Object;

    iput-object p1, v1, LTe;->d:Ljava/lang/Object;

    const/high16 p1, 0x1400000

    iput p1, v1, LTe;->a:I

    iput-object v1, v0, LwA0;->d:Ltz0;

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, v0, LwA0;->b:Lty2;

    iget-object p0, p0, Lty2;->a:Ljava/lang/Object;

    check-cast p0, LRy;

    invoke-interface {p0}, LRy;->a()V

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public static e(LCA0;Ljava/lang/String;)LwA0;
    .locals 3

    new-instance v0, LwA0;

    invoke-direct {v0, p0}, LwA0;-><init>(LCA0;)V

    new-instance p0, LFr;

    const/4 v1, 0x2

    invoke-direct {p0, v1, p1}, LFr;-><init>(ILjava/lang/String;)V

    iget-object p1, v0, LwA0;->a:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    new-instance v1, LxZ1;

    const/16 v2, 0x11

    invoke-direct {v1, p0, v2}, LxZ1;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LwA0;->d:Ltz0;

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, v0, LwA0;->b:Lty2;

    iget-object p0, p0, Lty2;->a:Ljava/lang/Object;

    check-cast p0, LRy;

    invoke-interface {p0}, LRy;->a()V

    return-object v0

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method


# virtual methods
.method public final close()V
    .locals 4

    const-string v0, "isolate closed"

    iget-object v1, p0, LwA0;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LwA0;->d:Ltz0;

    invoke-interface {v2}, Ltz0;->close()V

    new-instance v2, Lsz0;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, Lsz0;-><init>(Ljava/lang/String;I)V

    iput-object v2, p0, LwA0;->d:Ltz0;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iget-object v0, p0, LwA0;->c:LCA0;

    iget-object v2, v0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-object v0, v0, LCA0;->f:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, LwA0;->b:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LRy;

    invoke-interface {v0}, LRy;->close()V

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method public final finalize()V
    .locals 1

    :try_start_0
    iget-object v0, p0, LwA0;->b:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LRy;

    invoke-interface {v0}, LRy;->g()V

    invoke-virtual {p0}, LwA0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    return-void

    :catchall_0
    move-exception v0

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    throw v0
.end method

.method public final g(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LwA0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LwA0;->d:Ltz0;

    invoke-interface {v1, p1}, Ltz0;->K(Ljava/lang/String;)Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object p1

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final h(LFr;)Z
    .locals 5

    iget-object v0, p0, LwA0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p1, LFr;->b:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_1

    const-string v1, "JavaScriptIsolate"

    const-string v2, "isolate exceeded its heap memory limit - killing sandbox"

    invoke-static {v1, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, LwA0;->c:LCA0;

    iget-object v2, v1, LCA0;->e:Landroid/content/Context;

    iget-object v3, v1, LCA0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LBA0;

    if-eqz v3, :cond_0

    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    :cond_0
    invoke-static {v2}, LeM;->N(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v2

    new-instance v3, LPP;

    const/16 v4, 0x15

    invoke-direct {v3, v1, v4}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p0, LwA0;->d:Ltz0;

    invoke-interface {v1}, Ltz0;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    new-instance v2, LxZ1;

    const/16 v3, 0x11

    invoke-direct {v2, p1, v3}, LxZ1;-><init>(Ljava/lang/Object;I)V

    iput-object v2, p0, LwA0;->d:Ltz0;

    invoke-interface {v1, p1}, Ltz0;->z(LFr;)V

    const/4 p1, 0x1

    monitor-exit v0

    return p1

    :cond_2
    monitor-exit v0

    const/4 p1, 0x0

    return p1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final i()LFr;
    .locals 4

    iget-object v0, p0, LwA0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    new-instance v1, LFr;

    const-string v2, "sandbox dead"

    const/4 v3, 0x2

    invoke-direct {v1, v3, v2}, LFr;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, v1}, LwA0;->h(LFr;)Z

    move-result v2

    if-eqz v2, :cond_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    monitor-exit v0

    return-object v1

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
