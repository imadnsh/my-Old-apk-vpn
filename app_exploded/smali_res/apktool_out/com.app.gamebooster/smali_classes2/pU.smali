.class public final LpU;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:Lvs1;

.field public final d:Lm32;

.field public final e:LwN;


# direct methods
.method public constructor <init>(Ljm;Lvs1;Lm32;LwN;)V
    .locals 0

    invoke-direct {p0, p1}, LKQ;-><init>(Ljm;)V

    iput-object p2, p0, LpU;->c:Lvs1;

    iput-object p3, p0, LpU;->d:Lm32;

    iput-object p4, p0, LpU;->e:LwN;

    return-void
.end method


# virtual methods
.method public final h(ILjava/lang/Object;)V
    .locals 12

    check-cast p2, LF00;

    iget-object v0, p0, LKQ;->b:Ljm;

    iget-object v1, p0, LpU;->c:Lvs1;

    move-object v2, v1

    check-cast v2, LDm;

    iget-object v3, v2, LDm;->c:Lys1;

    iget-object v4, v2, LDm;->c:Lys1;

    const-string v5, "DiskCacheWriteProducer"

    invoke-interface {v3, v1, v5}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    invoke-static {p1}, Ljm;->b(I)Z

    move-result v3

    const/4 v6, 0x0

    if-nez v3, :cond_5

    if-eqz p2, :cond_5

    and-int/lit8 v3, p1, 0xa

    if-eqz v3, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p2}, LF00;->H()V

    iget-object v3, p2, LF00;->b:Ler0;

    sget-object v7, Ler0;->c:Ler0;

    if-ne v3, v7, :cond_1

    goto/16 :goto_2

    :cond_1
    iget-object v2, v2, LDm;->a:LIr0;

    iget-object v3, p0, LpU;->e:LwN;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v2, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v3, v7}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object v3

    iget-object v7, p0, LpU;->d:Lm32;

    invoke-interface {v7}, Lm32;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LsU;

    invoke-virtual {v7}, LsU;->c()Lor;

    move-result-object v8

    invoke-virtual {v7}, LsU;->b()Lor;

    move-result-object v9

    invoke-virtual {v7}, LsU;->a()Lss0;

    move-result-object v7

    invoke-static {v2, v8, v9, v7}, LLV1;->l(LIr0;Lor;Lor;Lss0;)Lor;

    move-result-object v7

    if-nez v7, :cond_2

    new-instance v3, Lcom/facebook/imagepipeline/producers/DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Got no disk cache for CacheChoice: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v2, LIr0;->a:LGr0;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {v4, v1, v5, v3, v6}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :cond_2
    iget-object v2, v7, Lor;->g:LxZ1;

    const-string v8, "key"

    invoke-static {v3, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "encodedImage"

    invoke-static {p2, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    invoke-static {p2}, LF00;->G(LF00;)Z

    move-result v8

    if-eqz v8, :cond_4

    monitor-enter v2

    :try_start_0
    invoke-static {p2}, LF00;->G(LF00;)Z

    move-result v8

    if-eqz v8, :cond_3

    iget-object v8, v2, LxZ1;->b:Ljava/lang/Object;

    check-cast v8, Ljava/util/HashMap;

    invoke-static {p2}, LF00;->c(LF00;)LF00;

    move-result-object v9

    invoke-virtual {v8, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LF00;

    invoke-static {v8}, LF00;->e(LF00;)V

    invoke-virtual {v2}, LxZ1;->V()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-static {p2}, LF00;->c(LF00;)LF00;

    move-result-object v8

    :try_start_1
    iget-object v9, v7, Lor;->e:Ljava/util/concurrent/Executor;

    new-instance v10, LG7;

    const/4 v11, 0x7

    invoke-direct {v10, v7, v3, v8, v11}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v9, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v7

    const-string v9, "Failed to schedule disk-cache write for %s"

    iget-object v10, v3, LtU1;->a:Ljava/lang/String;

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v7, v9, v10}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v2, v3, p2}, LxZ1;->X(LOs;LF00;)V

    invoke-static {v8}, LF00;->e(LF00;)V

    :goto_0
    invoke-interface {v4, v1, v5, v6}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_3
    :try_start_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :goto_1
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_4
    const-string p1, "Check failed."

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    :goto_2
    invoke-interface {v4, v1, v5, v6}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    return-void
.end method
