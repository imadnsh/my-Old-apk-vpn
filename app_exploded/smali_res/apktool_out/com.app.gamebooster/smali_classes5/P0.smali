.class public final LP0;
.super LH02;
.source "SourceFile"


# virtual methods
.method public final O(LY0;LY0;)V
    .locals 0

    iput-object p2, p1, LY0;->b:LY0;

    return-void
.end method

.method public final P(LY0;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, LY0;->a:Ljava/lang/Thread;

    return-void
.end method

.method public final k(La1;LJ0;LJ0;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, La1;->b:LJ0;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, La1;->b:LJ0;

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

.method public final l(La1;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, La1;->a:Ljava/lang/Object;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, La1;->a:Ljava/lang/Object;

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

.method public final m(La1;LY0;LY0;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, La1;->c:LY0;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, La1;->c:LY0;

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
