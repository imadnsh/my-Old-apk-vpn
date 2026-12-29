.class public final LJh0;
.super LT31;
.source "SourceFile"


# virtual methods
.method public final C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;
    .locals 2

    new-instance v0, Ld2;

    const/4 v1, 0x6

    invoke-direct {v0, v1, p1, p2}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Ln40;

    const/4 p2, 0x5

    invoke-direct {p1, v0, p2}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-static {p1}, LVW1;->e(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOW1;

    check-cast p1, LT31;

    return-object p1
.end method

.method public final c()V
    .locals 2

    sget-object v0, LVW1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LOW1;->o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final k()V
    .locals 1

    invoke-static {}, Lpe0;->c0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final l()V
    .locals 1

    invoke-static {}, Lpe0;->c0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final m()V
    .locals 0

    invoke-static {}, LVW1;->a()V

    return-void
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)LOW1;
    .locals 2

    new-instance v0, LIh0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LIh0;-><init>(Lkotlin/jvm/functions/Function1;I)V

    new-instance p1, Ln40;

    const/4 v1, 0x5

    invoke-direct {p1, v0, v1}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-static {p1}, LVW1;->e(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOW1;

    check-cast p1, LtD1;

    return-object p1
.end method

.method public final w()LHP;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
