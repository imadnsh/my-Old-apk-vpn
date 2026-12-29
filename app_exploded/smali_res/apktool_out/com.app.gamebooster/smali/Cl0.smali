.class public final LCl0;
.super LEm;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LCl0;->a:I

    iput-object p2, p0, LCl0;->b:Ljava/lang/Object;

    iput-object p3, p0, LCl0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZLjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LCl0;->a:I

    iput-object p1, p0, LCl0;->c:Ljava/lang/Object;

    iput-object p3, p0, LCl0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget v0, p0, LCl0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v0, LyQ0;

    invoke-virtual {v0}, Lu02;->a()V

    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, LW92;

    iget-object v0, v0, LW92;->c:Ljava/lang/Object;

    check-cast v0, LHU1;

    iget-object v1, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v1, LyQ0;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, LHU1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :pswitch_0
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, LDH1;

    iget-object v1, v0, LDH1;->g:LgB0;

    monitor-enter v1

    :try_start_2
    iget-object v2, v1, LgB0;->e:LF00;

    const/4 v3, 0x0

    iput-object v3, v1, LgB0;->e:LF00;

    const/4 v3, 0x0

    iput v3, v1, LgB0;->f:I

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-static {v2}, LF00;->e(LF00;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, LDH1;->f:Z

    iget-object v0, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v0, Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    return-void

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0

    :pswitch_1
    iget-object v0, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v0, Lokhttp3/Call;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {v0}, Lokhttp3/Call;->cancel()V

    goto :goto_0

    :cond_0
    iget-object v1, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v1, LHd1;

    iget-object v1, v1, LHd1;->h:Ljava/util/concurrent/ExecutorService;

    new-instance v2, LoV0;

    const/16 v3, 0xd

    invoke-direct {v2, v0, v3}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :goto_0
    return-void

    :pswitch_2
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, Ld31;

    monitor-enter v0

    :try_start_4
    iget-object v1, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v1, Ld31;

    iget-object v1, v1, Ld31;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    iget-object v2, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v2, Landroid/util/Pair;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget-object v3, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v3, Ld31;

    iget-object v3, v3, Ld31;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArraySet;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v3, Ld31;

    iget-object v3, v3, Ld31;->f:LDm;

    move-object v4, v2

    :goto_1
    move-object v5, v4

    goto :goto_2

    :catchall_2
    move-exception v1

    goto :goto_3

    :cond_1
    iget-object v3, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v3, Ld31;

    invoke-virtual {v3}, Ld31;->k()Ljava/util/ArrayList;

    move-result-object v3

    iget-object v4, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v4, Ld31;

    invoke-virtual {v4}, Ld31;->l()Ljava/util/ArrayList;

    move-result-object v4

    iget-object v5, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v5, Ld31;

    invoke-virtual {v5}, Ld31;->j()Ljava/util/ArrayList;

    move-result-object v5

    move-object v6, v3

    move-object v3, v2

    move-object v2, v6

    goto :goto_2

    :cond_2
    move-object v3, v2

    move-object v4, v3

    goto :goto_1

    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    invoke-static {v2}, LDm;->c(Ljava/util/ArrayList;)V

    invoke-static {v4}, LDm;->d(Ljava/util/ArrayList;)V

    invoke-static {v5}, LDm;->b(Ljava/util/ArrayList;)V

    if-eqz v3, :cond_3

    invoke-virtual {v3}, LDm;->e()V

    :cond_3
    if-eqz v1, :cond_4

    iget-object v0, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/util/Pair;

    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    :cond_4
    return-void

    :goto_3
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v1

    :pswitch_3
    iget-object v0, p0, LCl0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Future;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, LQz0;

    iget-object v0, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v0, LI5;

    invoke-virtual {v0}, LI5;->g()Lys1;

    move-result-object v1

    iget-object v2, v0, LI5;->e:Ljava/lang/Object;

    check-cast v2, Lvs1;

    const-string v3, "NetworkFetchProducer"

    invoke-interface {v1, v2, v3}, Lys1;->f(Lvs1;Ljava/lang/String;)V

    iget-object v0, v0, LI5;->b:Ljava/lang/Object;

    check-cast v0, Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    :cond_5
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 2

    iget v0, p0, LCl0;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    return-void

    :pswitch_1
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, LDH1;

    iget-object v1, v0, LDH1;->e:Lvs1;

    check-cast v1, LDm;

    invoke-virtual {v1}, LDm;->f()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, LDH1;->g:LgB0;

    invoke-virtual {v0}, LgB0;->c()V

    :cond_0
    return-void

    :pswitch_2
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, Ld31;

    invoke-virtual {v0}, Ld31;->j()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, LDm;->b(Ljava/util/ArrayList;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public c()V
    .locals 1

    iget v0, p0, LCl0;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, Ld31;

    invoke-virtual {v0}, Ld31;->k()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, LDm;->c(Ljava/util/ArrayList;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public d()V
    .locals 1

    iget v0, p0, LCl0;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, LCl0;->c:Ljava/lang/Object;

    check-cast v0, Ld31;

    invoke-virtual {v0}, Ld31;->l()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, LDm;->d(Ljava/util/ArrayList;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
