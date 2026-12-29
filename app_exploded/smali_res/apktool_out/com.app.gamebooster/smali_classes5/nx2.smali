.class public final Lnx2;
.super Ljava/lang/Thread;
.source "SourceFile"

# interfaces
.implements LKx2;


# instance fields
.field public a:LCY1;

.field public b:LIw2;

.field public c:Ljava/net/Socket;

.field public volatile d:Z

.field public e:Ljava/lang/String;

.field public f:I

.field public g:I

.field public h:I

.field public i:S

.field public j:I

.field public k:J

.field public l:J

.field public m:Ljava/lang/Boolean;

.field public n:I

.field public o:I

.field public p:I

.field public q:Ljava/lang/String;

.field public r:[Lry2;

.field public s:Ljava/io/InputStream;

.field public t:Ljava/io/OutputStream;


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "TCP"

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lnx2;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, Lnx2;->k:J

    return-wide v0
.end method

.method public final d()J
    .locals 2

    iget-wide v0, p0, Lnx2;->l:J

    return-wide v0
.end method

.method public final e()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->g:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final f()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->j:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/lang/Integer;
    .locals 1

    iget-short v0, p0, Lnx2;->i:S

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->h:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->n:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final j()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->p:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final k()Ljava/lang/Integer;
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final m()[Lry2;
    .locals 1

    iget-object v0, p0, Lnx2;->r:[Lry2;

    return-object v0
.end method

.method public final n()Ljava/lang/Integer;
    .locals 1

    iget v0, p0, Lnx2;->o:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final o()Ljava/util/TreeMap;
    .locals 1

    iget-object v0, p0, Lnx2;->b:LIw2;

    iget-object v0, v0, LIw2;->h:Ljava/util/TreeMap;

    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lnx2;->q:Ljava/lang/String;

    return-object v0
.end method

.method public final run()V
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, Lnx2;->k:J

    const-string v1, "AkamaiTCPTest::STARTED!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Ljava/net/Socket;

    invoke-direct {v1}, Ljava/net/Socket;-><init>()V

    iput-object v1, p0, Lnx2;->c:Ljava/net/Socket;

    const/4 v2, 0x1

    invoke-virtual {v1, v2, v0}, Ljava/net/Socket;->setSoLinger(ZI)V

    iget-object v1, p0, Lnx2;->c:Ljava/net/Socket;

    iget v2, p0, Lnx2;->j:I

    invoke-virtual {v1, v2}, Ljava/net/Socket;->setSoTimeout(I)V

    iget-object v1, p0, Lnx2;->m:Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v2, v1}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto/16 :goto_7

    :catch_0
    move-exception v1

    goto :goto_4

    :cond_0
    :goto_0
    iget-object v1, p0, Lnx2;->c:Ljava/net/Socket;

    new-instance v2, Ljava/net/InetSocketAddress;

    iget-object v3, p0, Lnx2;->e:Ljava/lang/String;

    iget v4, p0, Lnx2;->f:I

    invoke-direct {v2, v3, v4}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    iget v3, p0, Lnx2;->j:I

    invoke-virtual {v1, v2, v3}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    new-instance v1, Lfx2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lfx2;-><init>(Lnx2;I)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    :goto_1
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "Waiting for ReceiverThread..."

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v2, 0x64

    invoke-static {v2, v3}, LSw2;->m(J)V

    goto :goto_1

    :cond_1
    iget-object v1, p0, Lnx2;->b:LIw2;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    new-instance v1, Lfx2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lfx2;-><init>(Lnx2;I)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    invoke-virtual {v1}, Ljava/lang/Thread;->join()V

    iget-object v1, p0, Lnx2;->b:LIw2;

    iput-boolean v0, v1, LIw2;->a:Z

    iput-boolean v0, p0, Lnx2;->d:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, Lnx2;->l:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, p0, Lnx2;->c:Ljava/net/Socket;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/net/Socket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    iget-object v1, p0, Lnx2;->b:LIw2;

    if-eqz v1, :cond_3

    iput-boolean v0, v1, LIw2;->a:Z

    :cond_3
    iget-object v1, p0, Lnx2;->a:LCY1;

    if-eqz v1, :cond_6

    :goto_3
    invoke-virtual {v1, v0}, LCY1;->a(Z)V

    goto :goto_6

    :goto_4
    :try_start_2
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v1, p0, Lnx2;->c:Ljava/net/Socket;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/net/Socket;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_5

    :catch_2
    move-exception v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_4
    :goto_5
    iget-object v1, p0, Lnx2;->b:LIw2;

    if-eqz v1, :cond_5

    iput-boolean v0, v1, LIw2;->a:Z

    :cond_5
    iget-object v1, p0, Lnx2;->a:LCY1;

    if-eqz v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_6
    return-void

    :goto_7
    :try_start_4
    iget-object v2, p0, Lnx2;->c:Ljava/net/Socket;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Ljava/net/Socket;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_8

    :catch_3
    move-exception v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_7
    :goto_8
    iget-object v2, p0, Lnx2;->b:LIw2;

    if-eqz v2, :cond_8

    iput-boolean v0, v2, LIw2;->a:Z

    :cond_8
    iget-object v2, p0, Lnx2;->a:LCY1;

    if-eqz v2, :cond_9

    invoke-virtual {v2, v0}, LCY1;->a(Z)V

    :cond_9
    throw v1
.end method
