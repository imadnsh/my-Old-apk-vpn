.class public final Lfx2;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lnx2;


# direct methods
.method public synthetic constructor <init>(Lnx2;I)V
    .locals 0

    iput p2, p0, Lfx2;->a:I

    iput-object p1, p0, Lfx2;->b:Lnx2;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    iget v0, p0, Lfx2;->a:I

    const/16 v1, 0x8

    const/4 v2, 0x1

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    const-string v0, "SenderThread working..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, Lfx2;->b:Lnx2;

    iget-short v4, v0, Lnx2;->i:S

    add-int/2addr v4, v1

    :try_start_0
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const/4 v4, 0x2

    new-array v4, v4, [B

    fill-array-data v4, :array_0

    const/4 v5, 0x4

    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/4 v4, 0x6

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-short v4, v0, Lnx2;->i:S

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget-object v4, v0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v4}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v4

    iput-object v4, v0, Lnx2;->t:Ljava/io/OutputStream;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iget v6, v0, Lnx2;->g:I

    mul-int/lit16 v6, v6, 0x3e8

    int-to-long v6, v6

    add-long/2addr v4, v6

    move v6, v3

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    cmp-long v7, v7, v4

    if-gez v7, :cond_5

    add-int/2addr v6, v2

    :try_start_1
    iget-object v7, v0, Lnx2;->r:[Lry2;

    array-length v7, v7

    if-lt v6, v7, :cond_0

    goto/16 :goto_7

    :cond_0
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v1, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    new-instance v7, Lry2;

    invoke-direct {v7}, Lry2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iput-wide v8, v7, Lry2;->c:J

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v8

    iput-wide v8, v7, Lry2;->a:J

    iget-object v8, v0, Lnx2;->r:[Lry2;

    aput-object v7, v8, v6

    iget-object v7, v0, Lnx2;->t:Ljava/io/OutputStream;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_6

    :catch_0
    move-exception v7

    :cond_1
    :try_start_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "@ TCP ERROR: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget v8, v0, Lnx2;->p:I

    add-int/2addr v8, v2

    iput v8, v0, Lnx2;->p:I

    const/4 v8, 0x0

    iput-object v8, v0, Lnx2;->c:Ljava/net/Socket;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    :try_start_3
    const-string v9, "Reconnecting..."

    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v9, Ljava/net/Socket;

    invoke-direct {v9}, Ljava/net/Socket;-><init>()V

    iput-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    iget-object v10, v0, Lnx2;->m:Ljava/lang/Boolean;

    if-eqz v10, :cond_2

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-virtual {v9, v10}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    goto :goto_1

    :catch_1
    move-exception v9

    goto :goto_3

    :catch_2
    move-exception v9

    goto :goto_4

    :cond_2
    :goto_1
    iget-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v9, v2, v3}, Ljava/net/Socket;->setSoLinger(ZI)V

    iget-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    iget v10, v0, Lnx2;->j:I

    invoke-virtual {v9, v10}, Ljava/net/Socket;->setSoTimeout(I)V

    iget-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    new-instance v10, Ljava/net/InetSocketAddress;

    iget-object v11, v0, Lnx2;->e:Ljava/lang/String;

    iget v12, v0, Lnx2;->f:I

    invoke-direct {v10, v11, v12}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    iget v11, v0, Lnx2;->j:I

    invoke-virtual {v9, v10, v11}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    iget-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v9}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v9

    iput-object v9, v0, Lnx2;->t:Ljava/io/OutputStream;

    iget-object v9, v0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v9}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v9

    iput-object v9, v0, Lnx2;->s:Ljava/io/InputStream;

    new-instance v9, Lfx2;

    invoke-direct {v9, v0, v3}, Lfx2;-><init>(Lnx2;I)V

    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    :goto_2
    invoke-virtual {v9}, Ljava/lang/Thread;->isAlive()Z

    move-result v10

    if-nez v10, :cond_3

    const-string v10, "Waiting for ReceiverThread..."

    invoke-static {v10}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v10, 0x64

    invoke-static {v10, v11}, LSw2;->m(J)V

    goto :goto_2

    :cond_3
    const-string v9, "Reconnecting...done"

    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_5

    :goto_3
    :try_start_4
    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iput-object v8, v0, Lnx2;->c:Ljava/net/Socket;

    goto :goto_5

    :catch_3
    move-exception v0

    goto :goto_8

    :goto_4
    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iget v9, v0, Lnx2;->j:I

    int-to-long v9, v9

    invoke-static {v9, v10}, LSw2;->m(J)V

    iput-object v8, v0, Lnx2;->c:Ljava/net/Socket;

    :goto_5
    iget-object v8, v0, Lnx2;->c:Ljava/net/Socket;

    if-nez v8, :cond_4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    cmp-long v8, v8, v4

    if-ltz v8, :cond_1

    :cond_4
    :goto_6
    iget v7, v0, Lnx2;->h:I

    int-to-long v7, v7

    invoke-static {v7, v8}, LSw2;->m(J)V

    goto/16 :goto_0

    :cond_5
    :goto_7
    iget v0, v0, Lnx2;->j:I

    int-to-long v0, v0

    invoke-static {v0, v1}, LSw2;->m(J)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_9

    :goto_8
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_9
    return-void

    :pswitch_0
    :try_start_5
    const-string v0, "ReceiverThread working..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, Lfx2;->b:Lnx2;

    iget-object v4, v0, Lnx2;->c:Ljava/net/Socket;

    invoke-virtual {v4}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v4

    iput-object v4, v0, Lnx2;->s:Ljava/io/InputStream;

    const/16 v0, 0x400

    new-array v0, v0, [B

    move v4, v3

    move v5, v4

    :goto_a
    iget-object v6, p0, Lfx2;->b:Lnx2;

    iget-boolean v6, v6, Lnx2;->d:Z

    if-eqz v6, :cond_f

    move v6, v3

    :goto_b
    const/4 v7, -0x1

    if-ge v6, v1, :cond_7

    iget-object v4, p0, Lfx2;->b:Lnx2;

    iget-object v4, v4, Lnx2;->s:Ljava/io/InputStream;

    rsub-int/lit8 v8, v6, 0x8

    invoke-virtual {v4, v0, v6, v8}, Ljava/io/InputStream;->read([BII)I

    move-result v4

    if-ne v4, v7, :cond_6

    goto :goto_c

    :cond_6
    add-int/2addr v6, v4

    goto :goto_b

    :catch_4
    move-exception v0

    goto :goto_f

    :cond_7
    :goto_c
    if-ne v4, v7, :cond_8

    goto/16 :goto_10

    :cond_8
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v6

    sget-object v8, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v8

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v9

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v6

    move v10, v3

    :goto_d
    if-ge v10, v6, :cond_a

    iget-object v4, p0, Lfx2;->b:Lnx2;

    iget-object v4, v4, Lnx2;->s:Ljava/io/InputStream;

    sub-int v11, v6, v10

    invoke-virtual {v4, v0, v10, v11}, Ljava/io/InputStream;->read([BII)I

    move-result v4

    if-ne v4, v7, :cond_9

    goto :goto_e

    :cond_9
    add-int/2addr v10, v4

    goto :goto_d

    :cond_a
    :goto_e
    if-ne v4, v7, :cond_b

    goto :goto_10

    :cond_b
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v10

    const/16 v7, 0x414e

    if-ne v9, v7, :cond_e

    iget-object v7, p0, Lfx2;->b:Lnx2;

    iget-object v9, v7, Lnx2;->r:[Lry2;

    array-length v12, v9

    if-ge v8, v12, :cond_e

    aget-object v12, v9, v8

    if-eqz v12, :cond_d

    iput-short v6, v12, Lry2;->d:S

    iput-wide v10, v12, Lry2;->b:J

    aput-object v12, v9, v8

    if-le v5, v8, :cond_c

    iget v6, v7, Lnx2;->o:I

    add-int/2addr v6, v2

    iput v6, v7, Lnx2;->o:I

    goto :goto_a

    :cond_c
    move v5, v8

    goto :goto_a

    :cond_d
    iget v6, v7, Lnx2;->n:I

    add-int/2addr v6, v2

    iput v6, v7, Lnx2;->n:I

    goto :goto_a

    :cond_e
    iget-object v6, p0, Lfx2;->b:Lnx2;

    iget v7, v6, Lnx2;->n:I

    add-int/2addr v7, v2

    iput v7, v6, Lnx2;->n:I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_a

    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_6
    iget-object v0, p0, Lfx2;->b:Lnx2;

    iget-object v0, v0, Lnx2;->c:Ljava/net/Socket;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Ljava/net/Socket;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_10

    :catch_5
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_f
    :goto_10
    const-string v0, "ReceiverThread stopped"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 1
        0x4et
        0x51t
    .end array-data
.end method
