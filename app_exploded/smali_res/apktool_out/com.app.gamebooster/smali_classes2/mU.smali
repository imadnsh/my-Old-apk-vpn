.class public final LmU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LmU;->a:I

    iput-object p1, p0, LmU;->b:Ljava/lang/Object;

    iput-object p2, p0, LmU;->c:Ljava/lang/Object;

    iput-object p3, p0, LmU;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lus1;Lmo1;Ljava/util/concurrent/Executor;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LmU;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, LmU;->b:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LmU;->c:Ljava/lang/Object;

    .line 6
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p3, p0, LmU;->d:Ljava/lang/Object;

    return-void
.end method

.method public static c(Lys1;Lvs1;ZI)Ljava/util/Map;
    .locals 1

    const-string v0, "DiskCacheProducer"

    invoke-interface {p0, p1, v0}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string p0, "cached_value_found"

    if-eqz p2, :cond_1

    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    const-string p2, "encodedImageSize"

    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p3

    invoke-static {p0, p1, p2, p3}, Lss0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static g(LkZ0;ILxs;Ljm;)V
    .locals 2

    invoke-virtual {p0}, LkZ0;->e()LjZ0;

    move-result-object p0

    invoke-static {p0}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p0

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, LF00;

    invoke-direct {v1, p0}, LF00;-><init>(LAN;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iput-object p2, v1, LF00;->i:Lxs;

    invoke-virtual {v1}, LF00;->A()V

    invoke-virtual {p3, p1, v1}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1}, LF00;->close()V

    invoke-virtual {p0}, LAN;->close()V

    return-void

    :catchall_0
    move-exception p1

    move-object v0, v1

    goto :goto_0

    :catchall_1
    move-exception p1

    :goto_0
    invoke-static {v0}, LF00;->e(LF00;)V

    invoke-static {p0}, LAN;->h(LAN;)V

    throw p1
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 13

    iget v0, p0, LmU;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    packed-switch v0, :pswitch_data_0

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v8, v0, LDm;->c:Lys1;

    iget-object v0, v0, LDm;->a:LIr0;

    iget-object v9, v0, LIr0;->p:LDq1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LEq1;

    move-object v6, p0

    move-object v7, p1

    move-object v10, p2

    invoke-direct/range {v5 .. v10}, LEq1;-><init>(LmU;Ljm;Lys1;LDq1;Lvs1;)V

    new-instance p1, Lf6;

    invoke-direct {p1, v5, v4}, Lf6;-><init>(Ljm;I)V

    iget-object p2, v6, LmU;->b:Ljava/lang/Object;

    check-cast p2, Lus1;

    invoke-interface {p2, p1, v10}, Lus1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_0
    move-object v6, p0

    move-object v7, p1

    move-object v10, p2

    iget-object p1, v6, LmU;->b:Ljava/lang/Object;

    check-cast p1, LdZ0;

    iget-object p2, v6, LmU;->d:Ljava/lang/Object;

    check-cast p2, LmU;

    const-string v0, "cached_value_found"

    const-string v1, "PostprocessedBitmapMemoryCacheProducer"

    move-object v5, v10

    check-cast v5, LDm;

    iget-object v8, v5, LDm;->c:Lys1;

    iget-object v9, v5, LDm;->a:LIr0;

    iget-object v11, v5, LDm;->d:Ljava/lang/Object;

    iget-object v12, v9, LIr0;->p:LDq1;

    if-eqz v12, :cond_5

    invoke-interface {v12}, LDq1;->b()LOs;

    move-result-object v12

    if-nez v12, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {v8, v10, v1}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    iget-object v12, v6, LmU;->c:Ljava/lang/Object;

    check-cast v12, LwN;

    invoke-virtual {v12, v9, v11}, LwN;->H(LIr0;Ljava/lang/Object;)LEo;

    move-result-object v11

    invoke-virtual {v9, v4}, LIr0;->c(I)Z

    move-result v12

    if-eqz v12, :cond_1

    invoke-interface {p1, v11}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v12

    goto :goto_0

    :cond_1
    move-object v12, v3

    :goto_0
    if-eqz v12, :cond_3

    invoke-interface {v8, v10, v1}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "true"

    invoke-static {v0, p1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v3

    :cond_2
    invoke-interface {v8, v10, v1, v3}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {v8, v10, v1, v4}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string p1, "memory_bitmap"

    const-string p2, "postprocessed"

    invoke-virtual {v5, p1, p2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {v7, p1}, Ljm;->i(F)V

    invoke-virtual {v7, v4, v12}, Ljm;->g(ILjava/lang/Object;)V

    invoke-virtual {v12}, LAN;->close()V

    goto :goto_2

    :cond_3
    invoke-virtual {v9, v2}, LIr0;->c(I)Z

    move-result v2

    new-instance v4, LGo;

    invoke-direct {v4, v7, v11, p1, v2}, LGo;-><init>(Ljm;LEo;LdZ0;Z)V

    invoke-interface {v8, v10, v1}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "false"

    invoke-static {v0, p1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v3

    :cond_4
    invoke-interface {v8, v10, v1, v3}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p2, v4, v10}, LmU;->b(Ljm;Lvs1;)V

    goto :goto_2

    :cond_5
    :goto_1
    invoke-virtual {p2, v7, v10}, LmU;->b(Ljm;Lvs1;)V

    :goto_2
    return-void

    :pswitch_1
    move-object v6, p0

    move-object v7, p1

    move-object v10, p2

    move-object p2, v10

    check-cast p2, LDm;

    iget-object p1, p2, LDm;->c:Lys1;

    const-string p2, "NetworkFetchProducer"

    invoke-interface {p1, v10, p2}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    iget-object p1, v6, LmU;->d:Ljava/lang/Object;

    check-cast p1, LCg2;

    invoke-virtual {p1, v7, v10}, LCg2;->H(Ljm;Lvs1;)LI5;

    move-result-object p2

    new-instance v0, LQz0;

    invoke-direct {v0, v1, p0, p2}, LQz0;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, p2, v0}, LCg2;->K(LI5;LQz0;)V

    return-void

    :pswitch_2
    move-object v6, p0

    move-object v7, p1

    move-object v10, p2

    move-object p2, v10

    check-cast p2, LDm;

    iget-object p1, p2, LDm;->e:LHr0;

    iget p1, p1, LHr0;->a:I

    if-lt p1, v2, :cond_6

    const-string p1, "disk"

    const-string v0, "nil-result_write"

    invoke-virtual {p2, p1, v0}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v7, v4, v3}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_4

    :cond_6
    iget-object p1, p2, LDm;->a:LIr0;

    const/16 p2, 0x20

    invoke-virtual {p1, p2}, LIr0;->c(I)Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance p1, LpU;

    iget-object p2, v6, LmU;->b:Ljava/lang/Object;

    check-cast p2, Lm32;

    iget-object v0, v6, LmU;->c:Ljava/lang/Object;

    check-cast v0, LwN;

    invoke-direct {p1, v7, v10, p2, v0}, LpU;-><init>(Ljm;Lvs1;Lm32;LwN;)V

    goto :goto_3

    :cond_7
    move-object p1, v7

    :goto_3
    iget-object p2, v6, LmU;->d:Ljava/lang/Object;

    check-cast p2, Lus1;

    invoke-interface {p2, p1, v10}, Lus1;->b(Ljm;Lvs1;)V

    :goto_4
    return-void

    :pswitch_3
    move-object v6, p0

    move-object v7, p1

    move-object v10, p2

    const-string p1, "DiskCacheProducer"

    move-object p2, v10

    check-cast p2, LDm;

    iget-object v0, p2, LDm;->a:LIr0;

    iget-object v5, p2, LDm;->c:Lys1;

    const/16 v8, 0x10

    invoke-virtual {v0, v8}, LIr0;->c(I)Z

    move-result v8

    if-nez v8, :cond_8

    invoke-virtual {p0, v7, v10}, LmU;->f(Ljm;Lvs1;)V

    goto/16 :goto_8

    :cond_8
    invoke-interface {v5, v10, p1}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    iget-object v8, v6, LmU;->c:Ljava/lang/Object;

    check-cast v8, LwN;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v9, v0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v8, v9}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object v8

    iget-object v9, v6, LmU;->b:Ljava/lang/Object;

    check-cast v9, Lm32;

    invoke-interface {v9}, Lm32;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LsU;

    invoke-virtual {v9}, LsU;->c()Lor;

    move-result-object v11

    invoke-virtual {v9}, LsU;->b()Lor;

    move-result-object v12

    invoke-virtual {v9}, LsU;->a()Lss0;

    move-result-object v9

    invoke-static {v0, v11, v12, v9}, LLV1;->l(LIr0;Lor;Lor;Lss0;)Lor;

    move-result-object v9

    if-nez v9, :cond_9

    new-instance p2, Lcom/facebook/imagepipeline/producers/DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Got no disk cache for CacheChoice: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LIr0;->a:LGr0;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {v5, v10, p1, p2, v3}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {p0, v7, v10}, LmU;->f(Ljm;Lvs1;)V

    goto/16 :goto_8

    :cond_9
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iget-object v3, v8, LtU1;->a:Ljava/lang/String;

    invoke-static {}, Lpe0;->F()V

    iget-object v0, v9, Lor;->g:LxZ1;

    invoke-virtual {v0, v8}, LxZ1;->Q(LtU1;)LF00;

    move-result-object v0

    if-eqz v0, :cond_b

    const-class v1, Lor;

    const-string v8, "Found image for %s in staging area"

    invoke-static {v1, v8, v3}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v9, Lor;->f:LX81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lt62;

    invoke-direct {v1}, Lt62;-><init>()V

    invoke-virtual {v1, v0}, Lt62;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "forResult(...)"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_5

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot set the result of a completed task."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    :try_start_0
    new-instance v0, Lmr;

    invoke-direct {v0, p1, v9, v8, v1}, Lmr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v1, v9, Lor;->d:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1}, Lt62;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lt62;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    const-string v1, "Failed to schedule disk-cache read for %s"

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0, v1, v3}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lt62;->b(Ljava/lang/Exception;)Lt62;

    move-result-object v1

    :goto_5
    new-instance v9, LlU;

    invoke-direct {v9, p0, v5, v10, v7}, LlU;-><init>(LmU;Lys1;Lvs1;Ljm;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lt62;->h:Lkp;

    new-instance v8, LzX1;

    invoke-direct {v8, v2}, LzX1;-><init>(I)V

    iget-object v2, v1, Lt62;->a:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-object v3, v1, Lt62;->a:Ljava/lang/Object;

    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-boolean v5, v1, Lt62;->b:Z

    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-nez v5, :cond_c

    :try_start_3
    iget-object v3, v1, Lt62;->f:Ljava/util/ArrayList;

    new-instance v7, Lo62;

    invoke-direct {v7, v8, v9, v0}, Lo62;-><init>(LzX1;LzF;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_9

    :cond_c
    :goto_6
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v5, :cond_d

    :try_start_4
    new-instance v7, Ly4;

    const/16 v12, 0x8

    const/4 v11, 0x0

    move-object v10, v1

    invoke-direct/range {v7 .. v12}, Ly4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-virtual {v0, v7}, Lkp;->execute(Ljava/lang/Runnable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_7

    :catch_1
    move-exception v0

    new-instance v1, Lbolts/ExecutorException;

    invoke-direct {v1, v0}, Lbolts/ExecutorException;-><init>(Ljava/lang/Exception;)V

    invoke-virtual {v8, v1}, LzX1;->b(Ljava/lang/Exception;)V

    :cond_d
    :goto_7
    new-instance v0, LDM;

    invoke-direct {v0, p1, v4}, LDM;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v0}, LDm;->a(LEm;)V

    :goto_8
    return-void

    :catchall_1
    move-exception v0

    move-object p1, v0

    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1

    :goto_9
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(LkZ0;LI5;)V
    .locals 4

    iget v0, p1, LkZ0;->c:I

    invoke-virtual {p2}, LI5;->g()Lys1;

    move-result-object v1

    iget-object v2, p2, LI5;->e:Ljava/lang/Object;

    check-cast v2, Lvs1;

    const-string v3, "NetworkFetchProducer"

    invoke-interface {v1, v2, v3}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LmU;->d:Ljava/lang/Object;

    check-cast v1, LCg2;

    invoke-virtual {v1, p2, v0}, LCg2;->P(LI5;I)Ljava/util/Map;

    move-result-object v0

    :goto_0
    invoke-virtual {p2}, LI5;->g()Lys1;

    move-result-object v1

    invoke-interface {v1, v2, v3, v0}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    const/4 v0, 0x1

    invoke-interface {v1, v2, v3, v0}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    check-cast v2, LDm;

    const-string v1, "default"

    const-string v3, "network"

    invoke-virtual {v2, v3, v1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget v1, p2, LI5;->c:I

    or-int/2addr v0, v1

    iget-object v1, p2, LI5;->f:Ljava/lang/Object;

    check-cast v1, Lxs;

    iget-object p2, p2, LI5;->b:Ljava/lang/Object;

    check-cast p2, Ljm;

    invoke-static {p1, v0, v1, p2}, LmU;->g(LkZ0;ILxs;Ljm;)V

    return-void
.end method

.method public e(LkZ0;LI5;)V
    .locals 7

    iget-object v0, p2, LI5;->e:Ljava/lang/Object;

    check-cast v0, Lvs1;

    move-object v1, v0

    check-cast v1, LDm;

    iget-object v2, v1, LDm;->l:Lzr0;

    iget-object v2, v2, Lzr0;->o:LGU1;

    if-eqz v2, :cond_1

    invoke-virtual {v1}, LDm;->f()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LmU;->d:Ljava/lang/Object;

    check-cast v1, LCg2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iget-wide v3, p2, LI5;->d:J

    sub-long v3, v1, v3

    const-wide/16 v5, 0x64

    cmp-long v3, v3, v5

    if-ltz v3, :cond_1

    iput-wide v1, p2, LI5;->d:J

    invoke-virtual {p2}, LI5;->g()Lys1;

    move-result-object v1

    invoke-interface {v1, v0}, Lys1;->b(Lvs1;)V

    iget v0, p2, LI5;->c:I

    iget-object v1, p2, LI5;->f:Ljava/lang/Object;

    check-cast v1, Lxs;

    iget-object p2, p2, LI5;->b:Ljava/lang/Object;

    check-cast p2, Ljm;

    invoke-static {p1, v0, v1, p2}, LmU;->g(LkZ0;ILxs;Ljm;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public f(Ljm;Lvs1;)V
    .locals 3

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v1, v0, LDm;->e:LHr0;

    iget v1, v1, LHr0;->a:I

    const/4 v2, 0x2

    if-lt v1, v2, :cond_0

    const-string p2, "disk"

    const-string v1, "nil-result_read"

    invoke-virtual {v0, p2, v1}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x0

    const/4 v0, 0x1

    invoke-virtual {p1, v0, p2}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :cond_0
    iget-object v0, p0, LmU;->d:Ljava/lang/Object;

    check-cast v0, LmU;

    invoke-virtual {v0, p1, p2}, LmU;->b(Ljm;Lvs1;)V

    return-void
.end method
