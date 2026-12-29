.class public final LRW1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# virtual methods
.method public a()V
    .locals 25

    move-object/from16 v1, p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "UdpStreamSender::UDP Stream: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v1, LRW1;->c:Ljava/lang/Object;

    check-cast v2, LXy2;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v0, 0x0

    iput v0, v1, LRW1;->a:I

    iput v0, v1, LRW1;->b:I

    iget-object v3, v1, LRW1;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v5, Ljava/lang/Thread;

    new-instance v6, LK82;

    const/16 v7, 0xb

    invoke-direct {v6, v1, v7}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v5, v6}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v5}, Ljava/lang/Thread;->start()V

    new-instance v5, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V

    new-instance v6, Ljava/io/DataOutputStream;

    invoke-direct {v6, v5}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v8, v2, LXy2;->b:J

    invoke-virtual {v7, v8, v9, v7}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v8

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iget-wide v12, v2, LXy2;->e:J

    invoke-virtual {v7, v12, v13, v7}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v12

    const-wide/16 v14, 0x0

    cmp-long v7, v12, v14

    if-lez v7, :cond_0

    add-long/2addr v12, v10

    goto :goto_0

    :cond_0
    move-wide v12, v14

    :goto_0
    move-wide v10, v14

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v7

    if-nez v7, :cond_9

    cmp-long v7, v12, v14

    if-lez v7, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v16

    cmp-long v7, v12, v16

    if-ltz v7, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v0, Ljava/util/concurrent/TimeoutException;

    invoke-direct {v0}, Ljava/util/concurrent/TimeoutException;-><init>()V

    throw v0

    :cond_2
    :goto_2
    iget v7, v1, LRW1;->a:I

    move/from16 v16, v4

    iget v4, v2, LXy2;->a:I

    if-ge v7, v4, :cond_7

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->reset()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    sub-long v17, v17, v10

    cmp-long v4, v17, v8

    if-lez v4, :cond_3

    move-wide/from16 v17, v14

    goto :goto_3

    :cond_3
    sub-long v17, v8, v17

    :goto_3
    cmp-long v4, v17, v14

    if-lez v4, :cond_5

    const-wide/16 v19, 0x1

    sub-long v17, v17, v19

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v19

    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v21

    add-long v23, v19, v17

    cmp-long v4, v23, v21

    if-gez v4, :cond_4

    :cond_5
    :try_start_0
    iget-object v4, v1, LRW1;->d:Ljava/lang/Object;

    check-cast v4, LtK0;

    if-eqz v4, :cond_7

    iget v7, v1, LRW1;->a:I

    invoke-virtual {v4, v6, v7}, LtK0;->a(Ljava/io/DataOutputStream;I)V

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v4

    iget-object v7, v2, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v7}, Ljava/net/DatagramSocket;->isConnected()Z

    move-result v7

    if-nez v7, :cond_6

    new-instance v7, Ljava/net/DatagramPacket;

    array-length v10, v4

    iget-object v11, v2, LXy2;->c:Ljava/net/InetAddress;

    iget v14, v2, LXy2;->d:I

    invoke-direct {v7, v4, v10, v11, v14}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_5

    :cond_6
    new-instance v7, Ljava/net/DatagramPacket;

    array-length v10, v4

    invoke-direct {v7, v4, v10}, Ljava/net/DatagramPacket;-><init>([BI)V

    :goto_4
    iget-object v4, v2, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v4, v7}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    iget v4, v1, LRW1;->a:I

    add-int/lit8 v4, v4, 0x1

    iput v4, v1, LRW1;->a:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :goto_5
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void

    :cond_7
    :goto_6
    iget v4, v1, LRW1;->a:I

    iget v7, v2, LXy2;->a:I

    if-lt v4, v7, :cond_8

    iget v4, v1, LRW1;->b:I

    if-lt v4, v7, :cond_8

    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_8
    move/from16 v4, v16

    const-wide/16 v14, 0x0

    goto/16 :goto_1

    :cond_9
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0

    :cond_a
    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LRW1;->c:Ljava/lang/Object;

    check-cast v0, LXy2;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "UdpStreamSender:sendStr():request str -> "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/16 v1, 0x400

    :try_start_0
    new-array v2, v1, [B

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    array-length v3, p1

    const/4 v4, 0x0

    invoke-static {p1, v4, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, v0, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {p1}, Ljava/net/DatagramSocket;->isConnected()Z

    move-result p1

    if-nez p1, :cond_0

    new-instance p1, Ljava/net/DatagramPacket;

    iget-object v3, v0, LXy2;->c:Ljava/net/InetAddress;

    iget v4, v0, LXy2;->d:I

    invoke-direct {p1, v2, v1, v3, v4}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/net/DatagramPacket;

    invoke-direct {p1, v2, v1}, Ljava/net/DatagramPacket;-><init>([BI)V

    :goto_0
    iget-object v0, v0, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v0, p1}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public c(J)I
    .locals 7

    iget v0, p0, LRW1;->a:I

    add-int/lit8 v0, v0, 0x1

    iget-object v1, p0, LRW1;->c:Ljava/lang/Object;

    check-cast v1, [J

    array-length v2, v1

    const/16 v3, 0xe

    const/4 v4, 0x0

    if-gt v0, v2, :cond_0

    goto :goto_0

    :cond_0
    mul-int/lit8 v2, v2, 0x2

    new-array v0, v2, [J

    new-array v2, v2, [I

    array-length v5, v1

    invoke-static {v1, v0, v4, v4, v5}, Lli;->i0([J[JIII)V

    iget-object v1, p0, LRW1;->d:Ljava/lang/Object;

    check-cast v1, [I

    invoke-static {v4, v4, v3, v1, v2}, Lli;->k0(III[I[I)V

    iput-object v0, p0, LRW1;->c:Ljava/lang/Object;

    iput-object v2, p0, LRW1;->d:Ljava/lang/Object;

    :goto_0
    iget v0, p0, LRW1;->a:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, LRW1;->a:I

    iget-object v1, p0, LRW1;->e:Ljava/lang/Object;

    check-cast v1, [I

    array-length v1, v1

    iget v2, p0, LRW1;->b:I

    if-lt v2, v1, :cond_2

    mul-int/lit8 v1, v1, 0x2

    new-array v2, v1, [I

    move v5, v4

    :goto_1
    if-ge v5, v1, :cond_1

    add-int/lit8 v6, v5, 0x1

    aput v6, v2, v5

    move v5, v6

    goto :goto_1

    :cond_1
    iget-object v1, p0, LRW1;->e:Ljava/lang/Object;

    check-cast v1, [I

    invoke-static {v4, v4, v3, v1, v2}, Lli;->k0(III[I[I)V

    iput-object v2, p0, LRW1;->e:Ljava/lang/Object;

    :cond_2
    iget v1, p0, LRW1;->b:I

    iget-object v2, p0, LRW1;->e:Ljava/lang/Object;

    check-cast v2, [I

    aget v3, v2, v1

    iput v3, p0, LRW1;->b:I

    iget-object v3, p0, LRW1;->c:Ljava/lang/Object;

    check-cast v3, [J

    aput-wide p1, v3, v0

    iget-object v4, p0, LRW1;->d:Ljava/lang/Object;

    check-cast v4, [I

    aput v1, v4, v0

    aput v0, v2, v1

    :goto_2
    if-lez v0, :cond_3

    add-int/lit8 v2, v0, 0x1

    shr-int/lit8 v2, v2, 0x1

    add-int/lit8 v2, v2, -0x1

    aget-wide v4, v3, v2

    invoke-static {v4, v5, p1, p2}, Lbz0;->v(JJ)I

    move-result v4

    if-lez v4, :cond_3

    invoke-virtual {p0, v2, v0}, LRW1;->d(II)V

    move v0, v2

    goto :goto_2

    :cond_3
    return v1
.end method

.method public d(II)V
    .locals 7

    iget-object v0, p0, LRW1;->c:Ljava/lang/Object;

    check-cast v0, [J

    iget-object v1, p0, LRW1;->d:Ljava/lang/Object;

    check-cast v1, [I

    iget-object v2, p0, LRW1;->e:Ljava/lang/Object;

    check-cast v2, [I

    aget-wide v3, v0, p1

    aget-wide v5, v0, p2

    aput-wide v5, v0, p1

    aput-wide v3, v0, p2

    aget v0, v1, p1

    aget v3, v1, p2

    aput v3, v1, p1

    aput v0, v1, p2

    aput p1, v2, v3

    aput p2, v2, v0

    return-void
.end method
