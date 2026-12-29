.class public final Lr62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA62;


# static fields
.field public static final g:Lr62;

.field public static final h:Lr62;

.field public static final i:Lr62;

.field public static final j:Lr62;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Z

.field public c:Z

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Exception;

.field public final f:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lr62;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lr62;-><init>(Ljava/lang/Boolean;)V

    sput-object v0, Lr62;->g:Lr62;

    new-instance v0, Lr62;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v0, v1}, Lr62;-><init>(Ljava/lang/Boolean;)V

    sput-object v0, Lr62;->h:Lr62;

    new-instance v0, Lr62;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v1}, Lr62;-><init>(Ljava/lang/Boolean;)V

    sput-object v0, Lr62;->i:Lr62;

    new-instance v0, Lr62;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lr62;-><init>(I)V

    sput-object v0, Lr62;->j:Lr62;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lr62;->a:Ljava/lang/Object;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr62;->f:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr62;->a:Ljava/lang/Object;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lr62;->f:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p0}, Lr62;->i()Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Boolean;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lr62;->a:Ljava/lang/Object;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr62;->f:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {p0, p1}, Lr62;->j(Ljava/lang/Object;)Z

    return-void
.end method

.method public static a(Lr62;LxF;)Lr62;
    .locals 7

    sget-object v0, LU51;->d:Lv9;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lu62;

    invoke-direct {v1}, Lu62;-><init>()V

    iget-object v2, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-boolean v4, p0, Lr62;->b:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v3

    if-nez v4, :cond_0

    iget-object v3, p0, Lr62;->f:Ljava/util/ArrayList;

    new-instance v5, Lm62;

    const/4 v6, 0x1

    invoke-direct {v5, v1, p1, v0, v6}, Lm62;-><init>(Lu62;LxF;Ljava/util/concurrent/Executor;I)V

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_0
    :goto_0
    monitor-exit v2

    if-eqz v4, :cond_1

    :try_start_3
    new-instance v2, Lq62;

    const/4 v3, 0x0

    invoke-direct {v2, p1, p0, v1, v3}, Lq62;-><init>(LxF;Lr62;Lu62;I)V

    invoke-virtual {v0, v2}, Lv9;->execute(Ljava/lang/Runnable;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    new-instance p1, Lcom/facebook/react/runtime/internal/bolts/ExecutorException;

    invoke-direct {p1, p0}, Lcom/facebook/react/runtime/internal/bolts/ExecutorException;-><init>(Ljava/lang/Exception;)V

    invoke-virtual {v1, p1}, Lu62;->d(Ljava/lang/Exception;)V

    :cond_1
    :goto_1
    iget-object p0, v1, Lu62;->a:Ljava/lang/Object;

    check-cast p0, Lr62;

    return-object p0

    :catchall_1
    move-exception p0

    :try_start_4
    monitor-exit v3

    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_2
    monitor-exit v2

    throw p0
.end method


# virtual methods
.method public final b(LxF;Ljava/util/concurrent/Executor;)Lr62;
    .locals 6

    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lu62;

    invoke-direct {v0}, Lu62;-><init>()V

    iget-object v1, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-boolean v3, p0, Lr62;->b:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v2

    if-nez v3, :cond_0

    iget-object v2, p0, Lr62;->f:Ljava/util/ArrayList;

    new-instance v4, Lm62;

    const/4 v5, 0x0

    invoke-direct {v4, v0, p1, p2, v5}, Lm62;-><init>(Lu62;LxF;Ljava/util/concurrent/Executor;I)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    if-eqz v3, :cond_1

    invoke-static {v0, p1, p0, p2}, La91;->d(Lu62;LxF;Lr62;Ljava/util/concurrent/Executor;)V

    :cond_1
    iget-object p1, v0, Lu62;->a:Ljava/lang/Object;

    check-cast p1, Lr62;

    return-object p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v2

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    monitor-exit v1

    throw p1
.end method

.method public final c()Ljava/lang/Exception;
    .locals 2

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lr62;->e:Ljava/lang/Exception;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final d()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lr62;->d:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final e()Z
    .locals 2

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lr62;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final f()Z
    .locals 2

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, Lr62;->c()Ljava/lang/Exception;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final g(LxF;Ljava/util/concurrent/Executor;)Lr62;
    .locals 2

    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ln62;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ln62;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v0, p2}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    return-object p1
.end method

.method public final h()V
    .locals 3

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lr62;->f:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxF;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v2, p0}, LxF;->a(Lr62;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LTi2;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_3

    :catch_0
    move-exception v1

    goto :goto_1

    :catch_1
    move-exception v1

    goto :goto_2

    :goto_1
    :try_start_2
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v2

    :goto_2
    throw v1

    :cond_0
    iget-object v1, p0, Lr62;->f:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-void

    :goto_3
    monitor-exit v0

    throw v1
.end method

.method public final i()Z
    .locals 3

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lr62;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v1, 0x1

    :try_start_1
    iput-boolean v1, p0, Lr62;->b:Z

    iput-boolean v1, p0, Lr62;->c:Z

    iget-object v2, p0, Lr62;->a:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    invoke-virtual {p0}, Lr62;->h()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final j(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lr62;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 v1, 0x1

    :try_start_1
    iput-boolean v1, p0, Lr62;->b:Z

    iput-object p1, p0, Lr62;->d:Ljava/lang/Object;

    iget-object p1, p0, Lr62;->a:Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    invoke-virtual {p0}, Lr62;->h()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return v1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
