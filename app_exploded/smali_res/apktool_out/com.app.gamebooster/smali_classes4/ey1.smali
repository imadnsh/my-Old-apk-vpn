.class public final Ley1;
.super LE;
.source "SourceFile"


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 7

    iget-object v0, p0, LE;->b:LC;

    iget-object v1, p0, LE;->c:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    instance-of v2, v0, LD;

    if-eqz v2, :cond_0

    check-cast v0, LD;

    const/16 v2, 0x10

    invoke-virtual {v0, v2}, LD;->a(I)[B

    move-result-object v0

    const/4 v3, 0x0

    const/16 v4, 0x8

    invoke-static {v3, v0, v4}, LIK1;->y0(I[BI)J

    move-result-wide v5

    invoke-static {v4, v0, v2}, LIK1;->y0(I[BI)J

    move-result-wide v2

    invoke-virtual {p0, v5, v6, v2, v3}, Lol2;->b(JJ)Ljava/util/UUID;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    :try_start_1
    invoke-interface {v0}, LC;->nextLong()J

    move-result-wide v2

    invoke-interface {v0}, LC;->nextLong()J

    move-result-wide v4

    invoke-virtual {p0, v2, v3, v4, v5}, Lol2;->b(JJ)Ljava/util/UUID;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-object v0

    :goto_0
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v0
.end method
