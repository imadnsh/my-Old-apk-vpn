.class public final LAM;
.super LEM;
.source "SourceFile"


# virtual methods
.method public final n(LF00;)I
    .locals 1

    const-string v0, "encodedImage"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LF00;->p()I

    move-result p1

    return p1
.end method

.method public final o()Lts0;
    .locals 2

    new-instance v0, Lts0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput v1, v0, Lts0;->a:I

    iput-boolean v1, v0, Lts0;->b:Z

    iput-boolean v1, v0, Lts0;->c:Z

    return-object v0
.end method

.method public final declared-synchronized r(LF00;I)Z
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-static {p2}, Ljm;->b(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LEM;->h:LgB0;

    invoke-virtual {v0, p1, p2}, LgB0;->e(LF00;I)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
