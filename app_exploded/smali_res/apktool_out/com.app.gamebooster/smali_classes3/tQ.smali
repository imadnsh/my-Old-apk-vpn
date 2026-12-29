.class public final LtQ;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    packed-switch p1, :pswitch_data_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object p1, Lvm2;->a:Lvm2;

    .line 3
    new-instance p1, Lwm2;

    invoke-direct {p1}, Lwm2;-><init>()V

    iput-object p1, p0, LtQ;->b:Ljava/lang/Object;

    .line 4
    new-instance p1, Lwm2;

    invoke-direct {p1}, Lwm2;-><init>()V

    iput-object p1, p0, LtQ;->c:Ljava/lang/Object;

    return-void

    .line 5
    :pswitch_0
    new-instance p1, LeV;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Ljava/security/SecureRandom;

    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    iput-object v0, p0, LtQ;->b:Ljava/lang/Object;

    const-wide/32 v0, 0xbebc200

    .line 8
    iput-wide v0, p0, LtQ;->a:J

    .line 9
    iput-object p1, p0, LtQ;->c:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 12
    new-array v0, v0, [B

    iput-object v0, p0, LtQ;->b:Ljava/lang/Object;

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readByteArray([B)V

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v0, p0, LtQ;->c:Ljava/lang/Object;

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, LtQ;->a:J

    return-void
.end method

.method public static c(Ljava/nio/channels/SelectionKey;[LhV;)V
    .locals 5

    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LfV;

    if-eqz v1, :cond_0

    check-cast v0, LfV;

    iget v1, v0, LfV;->a:I

    new-instance v2, LhV;

    iget-object v0, v0, LfV;->b:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct {v2, v0, v3, v4}, LhV;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    aput-object v2, p1, v1

    :cond_0
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->cancel()V

    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    :try_start_0
    invoke-static {p0}, LxM;->v(Ljava/nio/channels/SelectableChannel;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 3

    iget-object v0, p0, LtQ;->b:Ljava/lang/Object;

    check-cast v0, Lwm2;

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-virtual {v0, v1, p1, p2}, Lwm2;->a(FJ)V

    iget-object v0, p0, LtQ;->c:Ljava/lang/Object;

    check-cast v0, Lwm2;

    const-wide v1, 0xffffffffL

    and-long/2addr p3, v1

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    invoke-virtual {v0, p3, p1, p2}, Lwm2;->a(FJ)V

    return-void
.end method

.method public b(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    new-array v3, v2, [LhV;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    :try_start_0
    invoke-static {}, Ljava/nio/channels/Selector;->open()Ljava/nio/channels/Selector;

    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v7, 0x0

    move v9, v7

    :goto_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    if-ge v9, v8, :cond_2

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    :try_start_2
    iget-object v12, v1, LtQ;->b:Ljava/lang/Object;

    check-cast v12, Ljava/security/SecureRandom;

    const/high16 v13, 0x10000

    invoke-virtual {v12, v13}, Ljava/util/Random;->nextInt(I)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v5, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    invoke-static {}, Ljava/nio/channels/DatagramChannel;->open()Ljava/nio/channels/DatagramChannel;

    move-result-object v13
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v13, v7}, Ljava/nio/channels/SelectableChannel;->configureBlocking(Z)Ljava/nio/channels/SelectableChannel;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget-object v14, v1, LtQ;->c:Ljava/lang/Object;

    check-cast v14, LeV;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-virtual {v14, v8}, LeV;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/net/SocketAddress;

    invoke-virtual {v13, v14}, Ljava/nio/channels/DatagramChannel;->connect(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v14

    invoke-static {v12}, Lsh0;->A(I)[B

    move-result-object v16

    invoke-static/range {v16 .. v16}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/nio/channels/DatagramChannel;->write(Ljava/nio/ByteBuffer;)I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    move-object v10, v8

    :try_start_6
    new-instance v8, LfV;

    move/from16 v17, v12

    iget-wide v11, v1, LtQ;->a:J
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    add-long/2addr v11, v14

    move-object v1, v13

    const/4 v7, 0x1

    move-wide/from16 v18, v11

    move/from16 v11, v17

    move-wide v12, v14

    move-wide/from16 v14, v18

    :try_start_7
    invoke-direct/range {v8 .. v15}, LfV;-><init>(ILjava/lang/String;IJJ)V

    invoke-virtual {v1, v6, v7, v8}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;ILjava/lang/Object;)Ljava/nio/channels/SelectionKey;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object v1, v0

    goto/16 :goto_15

    :catch_0
    :goto_2
    move-object v11, v1

    goto :goto_4

    :catch_1
    :goto_3
    move-object v1, v13

    goto :goto_2

    :catch_2
    move-object v10, v8

    goto :goto_3

    :catch_3
    move-object v10, v8

    goto :goto_3

    :catch_4
    move-object v10, v8

    const/4 v11, 0x0

    goto :goto_4

    :cond_0
    move-object/from16 v1, p0

    const/4 v7, 0x0

    goto :goto_1

    :goto_4
    if-nez v11, :cond_1

    goto :goto_5

    :cond_1
    :try_start_8
    invoke-static {v11}, LxM;->v(Ljava/nio/channels/SelectableChannel;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :catch_5
    :goto_5
    :try_start_9
    new-instance v1, LhV;

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct {v1, v10, v7, v8}, LhV;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    aput-object v1, v3, v9

    :goto_6
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v1, p0

    const/4 v7, 0x0

    goto/16 :goto_0

    :cond_2
    const/4 v7, 0x1

    const/4 v8, 0x0

    :cond_3
    :goto_7
    const/4 v1, 0x0

    :goto_8
    if-ge v1, v2, :cond_5

    aget-object v5, v3, v1

    if-nez v5, :cond_4

    move v10, v7

    goto :goto_9

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_5
    const/4 v10, 0x0

    :goto_9
    if-eqz v10, :cond_15

    invoke-virtual {v6}, Ljava/nio/channels/Selector;->isOpen()Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->isInterrupted()Z

    move-result v1

    if-eqz v1, :cond_6

    goto/16 :goto_10

    :cond_6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v9

    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    move-result-object v5

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/nio/channels/SelectionKey;

    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->isValid()Z

    move-result v11

    if-nez v11, :cond_7

    goto :goto_a

    :cond_7
    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LfV;

    iget-wide v11, v11, LfV;->e:J

    cmp-long v11, v9, v11

    if-gez v11, :cond_8

    goto :goto_a

    :cond_8
    invoke-static {v5, v3}, LtQ;->c(Ljava/nio/channels/SelectionKey;[LhV;)V

    goto :goto_a

    :cond_9
    const/4 v1, 0x0

    :goto_b
    if-ge v1, v2, :cond_b

    aget-object v5, v3, v1

    if-nez v5, :cond_a

    move v1, v7

    goto :goto_c

    :cond_a
    add-int/lit8 v1, v1, 0x1

    goto :goto_b

    :cond_b
    const/4 v1, 0x0

    :goto_c
    if-nez v1, :cond_c

    goto/16 :goto_10

    :cond_c
    invoke-virtual {v6}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-wide v11, 0x7fffffffffffffffL

    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/nio/channels/SelectionKey;

    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->isValid()Z

    move-result v13

    if-nez v13, :cond_d

    goto :goto_d

    :cond_d
    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LfV;

    iget-wide v13, v5, LfV;->e:J

    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v11

    goto :goto_d

    :cond_e
    sub-long/2addr v11, v9

    const-wide/16 v9, 0x0

    cmp-long v1, v11, v9

    if-gtz v1, :cond_f

    goto/16 :goto_7

    :cond_f
    const-wide/32 v9, 0xf423f

    add-long/2addr v11, v9

    const-wide/32 v9, 0xf4240

    div-long/2addr v11, v9

    const-wide/16 v9, 0x1

    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v9

    invoke-virtual {v6, v9, v10}, Ljava/nio/channels/Selector;->select(J)I

    invoke-virtual {v6}, Ljava/nio/channels/Selector;->selectedKeys()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_6
    :cond_10
    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/nio/channels/SelectionKey;

    invoke-interface {v1}, Ljava/util/Iterator;->remove()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :try_start_a
    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->isValid()Z

    move-result v9

    if-eqz v9, :cond_10

    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->isReadable()Z

    move-result v9

    if-nez v9, :cond_11

    goto :goto_e

    :cond_11
    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LfV;

    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    move-result-object v10

    check-cast v10, Ljava/nio/channels/DatagramChannel;

    const/16 v11, 0x200

    invoke-static {v11}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/nio/channels/DatagramChannel;->read(Ljava/nio/ByteBuffer;)I

    move-result v12

    if-gtz v12, :cond_12

    goto :goto_e

    :cond_12
    invoke-virtual {v11}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v11

    iget v13, v9, LfV;->c:I

    invoke-static {v12, v11, v13}, Lsh0;->w(I[BI)I

    move-result v11

    const/4 v12, 0x2

    if-ne v11, v12, :cond_13

    goto :goto_e

    :cond_13
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v12

    iget-wide v14, v9, LfV;->d:J

    sub-long/2addr v12, v14

    long-to-double v12, v12

    const-wide v14, 0x412e848000000000L    # 1000000.0

    div-double/2addr v12, v14

    iget v14, v9, LfV;->a:I

    if-ne v11, v7, :cond_14

    new-instance v11, LhV;

    iget-object v9, v9, LfV;->b:Ljava/lang/String;

    invoke-static {v12, v13}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    invoke-direct {v11, v9, v7, v12}, LhV;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    goto :goto_f

    :cond_14
    new-instance v11, LhV;

    iget-object v9, v9, LfV;->b:Ljava/lang/String;

    const/4 v12, 0x0

    invoke-direct {v11, v9, v12, v8}, LhV;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    :goto_f
    aput-object v11, v3, v14

    invoke-virtual {v5}, Ljava/nio/channels/SelectionKey;->cancel()V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :try_start_b
    invoke-static {v10}, LxM;->v(Ljava/nio/channels/SelectableChannel;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto :goto_e

    :catch_7
    :try_start_c
    invoke-static {v5, v3}, LtQ;->c(Ljava/nio/channels/SelectionKey;[LhV;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    goto :goto_e

    :cond_15
    :goto_10
    if-eqz v6, :cond_16

    :try_start_d
    invoke-virtual {v6}, Ljava/nio/channels/Selector;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    goto :goto_11

    :catchall_1
    move-exception v0

    goto :goto_17

    :cond_16
    :goto_11
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_8
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/nio/channels/DatagramChannel;

    if-nez v4, :cond_17

    goto :goto_12

    :cond_17
    :try_start_e
    invoke-static {v4}, LxM;->v(Ljava/nio/channels/SelectableChannel;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_8

    goto :goto_12

    :cond_18
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v7, 0x0

    :goto_13
    if-ge v7, v2, :cond_1a

    aget-object v4, v3, v7

    if-eqz v4, :cond_19

    const/4 v12, 0x0

    goto :goto_14

    :cond_19
    new-instance v4, LhV;

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const/4 v12, 0x0

    invoke-direct {v4, v5, v12, v8}, LhV;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    :goto_14
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_13

    :cond_1a
    return-object v1

    :goto_15
    if-eqz v6, :cond_1b

    :try_start_f
    invoke-virtual {v6}, Ljava/nio/channels/Selector;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    goto :goto_16

    :catchall_2
    move-exception v0

    :try_start_10
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_1b
    :goto_16
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    :goto_17
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_9
    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/nio/channels/DatagramChannel;

    if-nez v2, :cond_1c

    goto :goto_18

    :cond_1c
    :try_start_11
    invoke-static {v2}, LxM;->v(Ljava/nio/channels/SelectableChannel;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_9

    goto :goto_18

    :cond_1d
    throw v0
.end method
