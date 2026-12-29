.class public final LO0;
.super LB0;
.source "SourceFile"


# virtual methods
.method public final a(LZ0;LI0;LI0;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, LZ0;->access$700(LZ0;)LI0;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, LZ0;->access$702(LZ0;LI0;)LI0;

    const/4 p2, 0x1

    monitor-exit p1

    return p2

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    monitor-exit p1

    return p2

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final b(LZ0;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, LZ0;->access$300(LZ0;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, LZ0;->access$302(LZ0;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x1

    monitor-exit p1

    return p2

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    monitor-exit p1

    return p2

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final c(LZ0;LX0;LX0;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, LZ0;->access$800(LZ0;)LX0;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, LZ0;->access$802(LZ0;LX0;)LX0;

    const/4 p2, 0x1

    monitor-exit p1

    return p2

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    monitor-exit p1

    return p2

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final d(LZ0;)LI0;
    .locals 2

    sget-object v0, LI0;->d:LI0;

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, LZ0;->access$700(LZ0;)LI0;

    move-result-object v1

    if-eq v1, v0, :cond_0

    invoke-static {p1, v0}, LZ0;->access$702(LZ0;LI0;)LI0;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-object v1

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final e(LZ0;)LX0;
    .locals 2

    sget-object v0, LX0;->c:LX0;

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, LZ0;->access$800(LZ0;)LX0;

    move-result-object v1

    if-eq v1, v0, :cond_0

    invoke-static {p1, v0}, LZ0;->access$802(LZ0;LX0;)LX0;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-object v1

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final f(LX0;LX0;)V
    .locals 0

    iput-object p2, p1, LX0;->b:LX0;

    return-void
.end method

.method public final g(LX0;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, LX0;->a:Ljava/lang/Thread;

    return-void
.end method
