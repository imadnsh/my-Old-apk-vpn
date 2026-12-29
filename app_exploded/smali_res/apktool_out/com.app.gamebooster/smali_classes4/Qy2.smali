.class public final LQy2;
.super Ljava/lang/Thread;
.source "SourceFile"

# interfaces
.implements LKx2;


# instance fields
.field public a:LQU1;

.field public b:LIw2;

.field public c:Ljava/net/DatagramSocket;

.field public volatile d:Z

.field public e:S

.field public f:Ljava/lang/String;

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:J

.field public l:J

.field public m:I

.field public n:I

.field public o:I

.field public p:Ljava/lang/String;

.field public q:[Lry2;


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "UDP"

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LQy2;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, LQy2;->k:J

    return-wide v0
.end method

.method public final d()J
    .locals 2

    iget-wide v0, p0, LQy2;->l:J

    return-wide v0
.end method

.method public final e()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->h:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final f()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->j:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/lang/Integer;
    .locals 1

    iget-short v0, p0, LQy2;->e:S

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->i:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->m:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final j()Ljava/lang/Integer;
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final k()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->o:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final m()[Lry2;
    .locals 1

    iget-object v0, p0, LQy2;->q:[Lry2;

    return-object v0
.end method

.method public final n()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, LQy2;->n:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final o()Ljava/util/TreeMap;
    .locals 1

    iget-object v0, p0, LQy2;->b:LIw2;

    iget-object v0, v0, LIw2;->h:Ljava/util/TreeMap;

    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LQy2;->p:Ljava/lang/String;

    return-object v0
.end method

.method public final run()V
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, LQy2;->k:J

    new-instance v1, Ljava/net/DatagramSocket;

    invoke-direct {v1}, Ljava/net/DatagramSocket;-><init>()V

    iput-object v1, p0, LQy2;->c:Ljava/net/DatagramSocket;

    new-instance v1, LLy2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LLy2;-><init>(LQy2;I)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "Waiting for ReceiverThread..."

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v2, 0x64

    invoke-static {v2, v3}, LSw2;->m(J)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_3

    :catch_0
    move-exception v1

    goto :goto_2

    :cond_0
    iget-object v1, p0, LQy2;->b:LIw2;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    new-instance v1, LLy2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LLy2;-><init>(LQy2;I)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    invoke-virtual {v1}, Ljava/lang/Thread;->join()V

    iget-object v1, p0, LQy2;->b:LIw2;

    iput-boolean v0, v1, LIw2;->a:Z

    iput-boolean v0, p0, LQy2;->d:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, LQy2;->l:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, LQy2;->c:Ljava/net/DatagramSocket;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/net/DatagramSocket;->close()V

    :cond_1
    iget-object v1, p0, LQy2;->b:LIw2;

    if-eqz v1, :cond_2

    :goto_1
    iput-boolean v0, v1, LIw2;->a:Z

    :cond_2
    iget-object v1, p0, LQy2;->a:LQU1;

    invoke-virtual {v1, v0}, LQU1;->a(Z)V

    return-void

    :goto_2
    :try_start_1
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v1, p0, LQy2;->c:Ljava/net/DatagramSocket;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/net/DatagramSocket;->close()V

    :cond_3
    iget-object v1, p0, LQy2;->b:LIw2;

    if-eqz v1, :cond_2

    goto :goto_1

    :goto_3
    iget-object v2, p0, LQy2;->c:Ljava/net/DatagramSocket;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V

    :cond_4
    iget-object v2, p0, LQy2;->b:LIw2;

    if-eqz v2, :cond_5

    iput-boolean v0, v2, LIw2;->a:Z

    :cond_5
    iget-object v2, p0, LQy2;->a:LQU1;

    invoke-virtual {v2, v0}, LQU1;->a(Z)V

    throw v1
.end method
