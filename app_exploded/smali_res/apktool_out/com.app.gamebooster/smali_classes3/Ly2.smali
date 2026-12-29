.class public final LLy2;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LQy2;


# direct methods
.method public synthetic constructor <init>(LQy2;I)V
    .locals 0

    iput p2, p0, LLy2;->a:I

    iput-object p1, p0, LLy2;->b:LQy2;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, LLy2;->a:I

    const-string v1, "@ UDP Exception"

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    const-string v0, "SenderThread working..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, LLy2;->b:LQy2;

    iget-short v3, v0, LQy2;->e:S

    add-int/lit8 v3, v3, 0x8

    :try_start_0
    iget-object v4, v0, LQy2;->f:Ljava/lang/String;

    invoke-static {v4}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v4

    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const/4 v5, 0x2

    new-array v5, v5, [B

    fill-array-data v5, :array_0

    const/4 v6, 0x4

    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/4 v5, 0x6

    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-short v5, v0, LQy2;->e:S

    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget v7, v0, LQy2;->h:I

    mul-int/lit16 v7, v7, 0x3e8

    int-to-long v7, v7

    add-long/2addr v5, v7

    move v7, v2

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    cmp-long v8, v8, v5

    if-gez v8, :cond_1

    add-int/lit8 v7, v7, 0x1

    iget-object v8, v0, LQy2;->q:[Lry2;

    array-length v8, v8

    if-lt v7, v8, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v3, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v8

    new-instance v9, Ljava/net/DatagramPacket;

    array-length v10, v8

    iget v11, v0, LQy2;->g:I

    invoke-direct {v9, v8, v10, v4, v11}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    new-instance v8, Lry2;

    invoke-direct {v8}, Lry2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iput-wide v10, v8, Lry2;->c:J

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v10

    iput-wide v10, v8, Lry2;->a:J

    iget-object v10, v0, LQy2;->q:[Lry2;

    aput-object v8, v10, v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    iget-object v8, v0, LQy2;->c:Ljava/net/DatagramSocket;

    invoke-virtual {v8, v9}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v8

    :try_start_2
    invoke-static {v8, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;)V

    iget v8, v0, LQy2;->o:I

    add-int/lit8 v8, v8, 0x1

    iput v8, v0, LQy2;->o:I

    :goto_1
    iget v8, v0, LQy2;->i:I

    int-to-long v8, v8

    invoke-static {v8, v9}, LSw2;->m(J)V

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_3

    :cond_1
    :goto_2
    iget v0, v0, LQy2;->j:I

    int-to-long v0, v0

    invoke-static {v0, v1}, LSw2;->m(J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :goto_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    return-void

    :pswitch_0
    :try_start_3
    new-instance v0, Ljava/net/DatagramPacket;

    const/16 v3, 0x400

    new-array v4, v3, [B

    invoke-direct {v0, v4, v3}, Ljava/net/DatagramPacket;-><init>([BI)V

    const-string v3, "ReceiverThread working..."

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_2
    :goto_5
    iget-object v3, p0, LLy2;->b:LQy2;

    iget-boolean v3, v3, LQy2;->d:Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    if-eqz v3, :cond_6

    :try_start_4
    iget-object v3, p0, LLy2;->b:LQy2;

    iget-object v3, v3, LQy2;->c:Ljava/net/DatagramSocket;

    invoke-virtual {v3, v0}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    :try_start_5
    invoke-virtual {v0}, Ljava/net/DatagramPacket;->getData()[B

    move-result-object v5

    invoke-static {v5}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v5

    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v6

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v7

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v5

    const/16 v8, 0x414e

    if-ne v7, v8, :cond_5

    iget-object v7, p0, LLy2;->b:LQy2;

    iget-object v8, v7, LQy2;->q:[Lry2;

    array-length v9, v8

    if-ge v6, v9, :cond_5

    aget-object v9, v8, v6

    if-eqz v9, :cond_4

    iput-short v5, v9, Lry2;->d:S

    iput-wide v3, v9, Lry2;->b:J

    aput-object v9, v8, v6

    if-le v2, v6, :cond_3

    iget v3, v7, LQy2;->n:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v7, LQy2;->n:I

    goto :goto_5

    :cond_3
    move v2, v6

    goto :goto_5

    :catch_2
    move-exception v0

    goto :goto_6

    :cond_4
    iget v3, v7, LQy2;->m:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v7, LQy2;->m:I

    goto :goto_5

    :cond_5
    iget-object v3, p0, LLy2;->b:LQy2;

    iget v4, v3, LQy2;->m:I

    add-int/lit8 v4, v4, 0x1

    iput v4, v3, LQy2;->m:I

    goto :goto_5

    :catch_3
    move-exception v3

    invoke-static {v3, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;)V

    iget-object v3, p0, LLy2;->b:LQy2;

    iget-boolean v3, v3, LQy2;->d:Z

    if-eqz v3, :cond_2

    iget-object v3, p0, LLy2;->b:LQy2;

    iget v4, v3, LQy2;->o:I

    add-int/lit8 v4, v4, 0x1

    iput v4, v3, LQy2;->o:I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_5

    :goto_6
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_6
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
