.class public final Lne0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lyo;


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 p1, 0x10

    .line 6
    new-array p2, p1, [F

    iput-object p2, p0, Lne0;->b:Ljava/lang/Object;

    .line 7
    new-array p1, p1, [F

    iput-object p1, p0, Lne0;->c:Ljava/lang/Object;

    .line 8
    new-instance p1, Landroidx/media3/common/util/TimedValueQueue;

    invoke-direct {p1}, Landroidx/media3/common/util/TimedValueQueue;-><init>()V

    iput-object p1, p0, Lne0;->d:Ljava/lang/Object;

    return-void

    .line 9
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lne0;->b:Ljava/lang/Object;

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lne0;->c:Ljava/lang/Object;

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lne0;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lne0;->a:Z

    return-void

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LTs;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lne0;->b:Ljava/lang/Object;

    .line 3
    iput-boolean p2, p0, Lne0;->a:Z

    .line 4
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lne0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ltc;ZLsr2;)V
    .locals 0

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lne0;->b:Ljava/lang/Object;

    .line 17
    iput-object p3, p0, Lne0;->c:Ljava/lang/Object;

    .line 18
    iput-boolean p2, p0, Lne0;->a:Z

    .line 19
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lne0;->d:Ljava/lang/Object;

    const/4 p2, 0x0

    .line 20
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 21
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 22
    new-instance p2, Landroid/graphics/PorterDuffXfermode;

    sget-object p3, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p2, p3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    return-void
.end method

.method public constructor <init>(LxU;LwU;)V
    .locals 0

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lne0;->d:Ljava/lang/Object;

    .line 24
    iput-object p2, p0, Lne0;->b:Ljava/lang/Object;

    .line 25
    iget-boolean p2, p2, LwU;->e:Z

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 26
    :cond_0
    iget p1, p1, LxU;->g:I

    .line 27
    new-array p1, p1, [Z

    :goto_0
    iput-object p1, p0, Lne0;->c:Ljava/lang/Object;

    return-void
.end method

.method public static c([F[F)V
    .locals 6

    invoke-static {p0}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    const/16 v0, 0xa

    aget v1, p1, v0

    mul-float/2addr v1, v1

    const/16 v2, 0x8

    aget v3, p1, v2

    mul-float/2addr v3, v3

    add-float/2addr v3, v1

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v3

    double-to-float v1, v3

    aget v3, p1, v0

    div-float/2addr v3, v1

    const/4 v4, 0x0

    aput v3, p0, v4

    aget p1, p1, v2

    div-float v4, p1, v1

    const/4 v5, 0x2

    aput v4, p0, v5

    neg-float p1, p1

    div-float/2addr p1, v1

    aput p1, p0, v2

    aput v3, p0, v0

    return-void
.end method

.method public static e(LyO;Ljava/lang/String;[BLjava/util/Map;)[B
    .locals 15

    new-instance v1, LI02;

    invoke-virtual {p0}, LyO;->createDataSource()LOJ;

    move-result-object p0

    invoke-direct {v1, p0}, LI02;-><init>(LOJ;)V

    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static/range {p1 .. p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    const-string p0, "The uri must be set."

    invoke-static {v3, p0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, LSJ;

    const-wide/16 v4, 0x0

    const/4 v6, 0x2

    const-wide/16 v9, 0x0

    const-wide/16 v11, -0x1

    const/4 v13, 0x0

    const/4 v14, 0x1

    move-object/from16 v7, p2

    move-object/from16 v8, p3

    invoke-direct/range {v2 .. v14}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    const/4 p0, 0x0

    move v3, p0

    :goto_0
    :try_start_0
    new-instance v4, LPJ;

    invoke-direct {v4, v1, v2}, LPJ;-><init>(LOJ;LSJ;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {v4}, Ljs;->b(Ljava/io/InputStream;)[B

    move-result-object p0
    :try_end_1
    .catch Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {v4}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p0

    :catch_0
    move-exception v0

    move-object p0, v0

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_1

    :catch_1
    move-exception v0

    :try_start_3
    iget v5, v0, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->d:I

    const/16 v6, 0x133

    const/4 v7, 0x0

    if-eq v5, v6, :cond_0

    const/16 v6, 0x134

    if-ne v5, v6, :cond_1

    :cond_0
    const/4 v5, 0x5

    if-ge v3, v5, :cond_1

    iget-object v5, v0, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->e:Ljava/util/Map;

    if-eqz v5, :cond_1

    const-string v6, "Location"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_1

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1

    invoke-interface {v5, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/String;

    :cond_1
    if-eqz v7, :cond_2

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v2}, LSJ;->a()LRJ;

    move-result-object v0

    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    iput-object v2, v0, LRJ;->a:Landroid/net/Uri;

    invoke-virtual {v0}, LRJ;->a()LSJ;

    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-static {v4}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_0

    :cond_2
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_1
    :try_start_6
    invoke-static {v4}, Landroidx/media3/common/util/Util;->closeQuietly(Ljava/io/Closeable;)V

    throw p0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :goto_2
    new-instance v0, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;

    iget-object v2, v1, LI02;->c:Landroid/net/Uri;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/net/Uri;

    iget-object v1, v1, LI02;->a:LOJ;

    invoke-interface {v1}, LOJ;->getResponseHeaders()Ljava/util/Map;

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method


# virtual methods
.method public a(Ljava/net/InetAddress;ILcom/speedchecker/android/sdk/Public/PayloadType;IJJ)V
    .locals 51

    move-object/from16 v1, p0

    move/from16 v7, p4

    move-wide/from16 v10, p7

    const-string v12, "VOIP_TEST_FINISHED|"

    const-string v13, "VOIP_TEST_START|"

    const-string/jumbo v14, "|"

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Lne0;->d:Ljava/lang/Object;

    new-instance v0, Ljava/net/DatagramSocket;

    invoke-direct {v0}, Ljava/net/DatagramSocket;-><init>()V

    new-instance v15, Ljava/net/DatagramSocket;

    invoke-direct {v15}, Ljava/net/DatagramSocket;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v16

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getSampleRate()I

    move-result v2

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getBitsPerSample()F

    move-result v3

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getDelayMs()I

    move-result v4

    int-to-long v4, v4

    move-object/from16 v18, v15

    const/4 v15, 0x0

    iput-boolean v15, v1, Lne0;->a:Z

    move-object/from16 v19, v12

    move-object/from16 v20, v13

    int-to-long v12, v2

    const-wide/16 v21, 0x3e8

    div-long v21, v21, v4

    div-long v12, v12, v21

    move/from16 v21, v15

    long-to-float v15, v12

    const/high16 v22, 0x41000000    # 8.0f

    div-float v22, v3, v22

    mul-float v15, v15, v22

    float-to-int v15, v15

    new-instance v22, Ljava/util/Random;

    invoke-direct/range {v22 .. v22}, Ljava/util/Random;-><init>()V

    long-to-int v12, v12

    move v13, v2

    new-instance v2, LpI1;

    move/from16 v23, v12

    move/from16 v24, v13

    const-wide/16 v12, 0x1

    long-to-int v1, v12

    move-wide/from16 v25, v12

    int-to-long v12, v7

    move/from16 v27, v3

    const/16 v3, 0xe

    move-object/from16 v28, v6

    const/4 v6, 0x0

    invoke-direct {v2, v3, v6}, LpI1;-><init>(IZ)V

    const/16 v3, 0xc

    new-array v3, v3, [B

    aget-byte v6, v3, v21

    and-int/lit16 v6, v6, -0xc1

    move/from16 v29, v15

    const/4 v15, 0x2

    move/from16 v30, v6

    int-to-byte v6, v15

    shl-int/lit8 v6, v6, 0x6

    or-int v6, v30, v6

    int-to-byte v6, v6

    aput-byte v6, v3, v21

    const/4 v15, 0x5

    move-object/from16 v31, v14

    move/from16 v14, v21

    invoke-static {v6, v15, v14}, Lwp2;->a(BIZ)B

    move-result v6

    aput-byte v6, v3, v14

    const/4 v15, 0x4

    invoke-static {v6, v15, v14}, Lwp2;->a(BIZ)B

    move-result v6

    aput-byte v6, v3, v14

    and-int/lit16 v6, v6, 0xf0

    int-to-byte v6, v6

    aput-byte v6, v3, v14

    const/16 v21, 0x1

    aget-byte v6, v3, v21

    const/4 v15, 0x7

    invoke-static {v6, v15, v14}, Lwp2;->a(BIZ)B

    move-result v6

    aput-byte v6, v3, v21

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getValue()I

    move-result v14

    and-int/lit16 v6, v6, 0x80

    and-int/lit16 v14, v14, -0x81

    or-int/2addr v6, v14

    int-to-byte v6, v6

    aput-byte v6, v3, v21

    sget-object v6, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    int-to-long v8, v1

    const/4 v1, 0x3

    const/4 v6, 0x2

    invoke-static {v8, v9, v3, v6, v1}, Lwp2;->b(J[BII)V

    const-wide/16 v8, 0x0

    const/4 v1, 0x4

    invoke-static {v8, v9, v3, v1, v15}, Lwp2;->b(J[BII)V

    const/16 v1, 0x8

    const/16 v6, 0xb

    invoke-static {v12, v13, v3, v1, v6}, Lwp2;->b(J[BII)V

    iput-object v3, v2, LpI1;->b:Ljava/lang/Object;

    const/4 v12, 0x0

    iput-object v12, v2, LpI1;->c:Ljava/lang/Object;

    iput-object v12, v2, LpI1;->d:Ljava/lang/Object;

    div-long v13, p5, v4

    long-to-int v13, v13

    new-instance v14, LXy2;

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v0, v14, LXy2;->f:Ljava/net/DatagramSocket;

    move-object/from16 v15, p1

    iput-object v15, v14, LXy2;->c:Ljava/net/InetAddress;

    move/from16 v0, p2

    iput v0, v14, LXy2;->d:I

    iput v13, v14, LXy2;->a:I

    iput-wide v4, v14, LXy2;->b:J

    iput-wide v10, v14, LXy2;->e:J

    new-instance v0, LtK0;

    move-object/from16 v1, p0

    move/from16 v49, v13

    move/from16 v15, v21

    move/from16 v3, v23

    move/from16 v8, v24

    move/from16 v9, v27

    move-object/from16 v6, v28

    move-wide v12, v4

    move-object/from16 v5, v22

    move/from16 v4, v29

    invoke-direct/range {v0 .. v6}, LtK0;-><init>(Lne0;LpI1;IILjava/util/Random;Ljava/util/HashMap;)V

    const/16 v24, 0x0

    const/high16 v27, -0x40800000    # -1.0f

    :try_start_0
    new-instance v1, LRW1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v2, v1, LRW1;->e:Ljava/lang/Object;

    iput v3, v1, LRW1;->a:I

    iput v3, v1, LRW1;->b:I

    iput-object v14, v1, LRW1;->c:Ljava/lang/Object;

    iput-object v0, v1, LRW1;->d:Ljava/lang/Object;

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "payloadType"

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getValue()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "ssrc"

    invoke-virtual {v0, v2, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "delayMs"

    invoke-virtual {v0, v2, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v2, "sampleRate"

    invoke-virtual {v0, v2, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v2, "bitsPerSample"

    float-to-double v3, v9

    invoke-virtual {v0, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "timeoutMs"

    invoke-virtual {v0, v2, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v2, "callDuration"

    move-wide/from16 v3, p5

    invoke-virtual {v0, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v20

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v9, v31

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v2, v19

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    new-instance v13, Ljava/lang/Thread;

    new-instance v0, Ljy2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4

    move-object/from16 v6, p1

    move/from16 v2, p2

    move-wide v3, v10

    move-object/from16 v5, v18

    move-object/from16 v10, v28

    move-object v11, v1

    move-object/from16 v1, p0

    :try_start_1
    invoke-direct/range {v0 .. v6}, Ljy2;-><init>(Lne0;IJLjava/net/DatagramSocket;Ljava/net/InetAddress;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    move-object/from16 v18, v5

    :try_start_2
    invoke-direct {v13, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v13}, Ljava/lang/Thread;->start()V

    invoke-virtual {v11, v12}, LRW1;->b(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :try_start_3
    invoke-virtual {v11}, LRW1;->a()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, v1, Lne0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, v1, Lne0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move/from16 v2, v24

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    add-float/2addr v2, v3

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_0
    iget-object v0, v1, Lne0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    int-to-float v0, v0

    div-float v27, v2, v0

    :cond_1
    move/from16 v2, v27

    :try_start_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v11, v0}, LRW1;->b(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_3

    :catch_2
    move-exception v0

    move/from16 v27, v2

    goto :goto_2

    :catch_3
    move-exception v0

    move-object/from16 v18, v5

    goto :goto_2

    :catch_4
    move-exception v0

    move-object/from16 v1, p0

    move-object/from16 v10, v28

    :goto_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    move/from16 v2, v27

    :goto_3
    new-instance v0, Ljava/util/TreeSet;

    invoke-virtual {v10}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    new-instance v4, Ljava/util/TreeSet;

    invoke-direct {v4}, Ljava/util/TreeSet;-><init>()V

    invoke-virtual {v0}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v5, -0x1

    move-object/from16 p1, v0

    move/from16 p2, v5

    move-object v7, v14

    const-wide/16 p3, 0x0

    const-wide/16 v0, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/16 v45, 0x0

    :goto_4
    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const/high16 v19, 0x447a0000    # 1000.0f

    if-eqz v9, :cond_4

    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v15

    move/from16 p5, v2

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Loy2;

    invoke-virtual {v10, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v27

    move-object/from16 p6, v7

    move-object/from16 v7, v27

    check-cast v7, Loy2;

    if-ltz p2, :cond_3

    move-wide/from16 v27, v5

    iget-wide v5, v7, Loy2;->b:J

    move-wide/from16 v31, v5

    iget-object v5, v7, Loy2;->a:LpI1;

    move-object/from16 v29, v5

    iget-wide v5, v2, Loy2;->b:J

    move-wide/from16 v33, v5

    iget-object v5, v2, Loy2;->a:LpI1;

    sub-long v31, v31, v33

    const-wide/32 v33, 0x5f5e100

    cmp-long v6, v33, v31

    if-gez v6, :cond_2

    add-int/lit8 v6, v45, 0x1

    sub-long v33, v31, v33

    add-long v33, v33, p3

    :goto_5
    move-object/from16 v35, v5

    goto :goto_6

    :cond_2
    move-wide/from16 v33, p3

    move/from16 v6, v45

    goto :goto_5

    :goto_6
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    move/from16 p3, v5

    move/from16 p2, v6

    iget-wide v5, v7, Loy2;->b:J

    move-wide/from16 v36, v5

    iget-wide v5, v2, Loy2;->b:J

    sub-long v5, v36, v5

    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual/range {v29 .. v29}, LpI1;->l()J

    move-result-wide v36

    invoke-virtual/range {v35 .. v35}, LpI1;->l()J

    move-result-wide v38

    move-wide/from16 v40, v5

    sub-long v5, v36, v38

    long-to-float v5, v5

    int-to-float v6, v8

    div-float/2addr v5, v6

    mul-float v5, v5, v19

    move/from16 v36, v6

    float-to-long v5, v5

    move/from16 v37, v8

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v5, v6, v8}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v5

    sub-long v5, v40, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v5

    move-object/from16 v38, v10

    long-to-float v10, v5

    sub-float v10, v10, p3

    const/high16 v39, 0x41800000    # 16.0f

    div-float v10, v10, v39

    add-float v10, v10, p3

    move-object/from16 v39, v4

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v5, v6, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v11

    invoke-virtual/range {v29 .. v29}, LpI1;->l()J

    move-result-wide v4

    invoke-virtual/range {v35 .. v35}, LpI1;->l()J

    move-result-wide v40

    sub-long v4, v4, v40

    long-to-float v4, v4

    div-float v4, v4, v36

    mul-float v4, v4, v19

    float-to-long v4, v4

    invoke-virtual {v2, v4, v5, v8}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v4

    sub-long v4, v4, v31

    add-long v5, v4, v27

    float-to-long v8, v10

    invoke-static {v8, v9, v13, v14}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v13

    long-to-float v0, v0

    add-float/2addr v0, v10

    float-to-long v0, v0

    move/from16 v45, p2

    goto :goto_7

    :cond_3
    move-object/from16 v39, v4

    move-wide/from16 v27, v5

    move/from16 v37, v8

    move-object/from16 v38, v10

    invoke-static/range {v24 .. v24}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v9, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-wide/from16 v33, p3

    :goto_7
    new-instance v2, LKy2;

    iget-wide v7, v7, Loy2;->b:J

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-wide v7, v2, LKy2;->a:J

    iput v15, v2, LKy2;->b:I

    move-object/from16 v4, v39

    invoke-virtual {v4, v2}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    move/from16 v2, p5

    move-object/from16 v7, p6

    move/from16 p2, v15

    move-wide/from16 p3, v33

    move/from16 v8, v37

    move-object/from16 v10, v38

    const/4 v15, 0x1

    goto/16 :goto_4

    :cond_4
    move/from16 p5, v2

    move-wide/from16 v27, v5

    move-object/from16 p6, v7

    invoke-virtual {v4}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-wide/from16 v6, v25

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/16 v42, 0x0

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LKy2;

    iget v10, v9, LKy2;->b:I

    move-object/from16 p1, v2

    move-object/from16 v48, v3

    int-to-long v2, v10

    cmp-long v2, v2, v6

    if-eqz v2, :cond_8

    add-int/lit8 v42, v42, 0x1

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    const/4 v15, 0x1

    if-le v4, v15, :cond_7

    if-ge v4, v8, :cond_5

    goto :goto_9

    :cond_5
    if-nez v8, :cond_6

    goto :goto_9

    :cond_6
    move v4, v8

    :goto_9
    move v8, v4

    :cond_7
    iget v2, v9, LKy2;->b:I

    int-to-long v6, v2

    const/4 v4, 0x0

    goto :goto_a

    :cond_8
    add-int/lit8 v4, v4, 0x1

    :goto_a
    add-long v6, v6, v25

    move-object/from16 v2, p1

    move-object/from16 v3, v48

    goto :goto_8

    :cond_9
    move-object/from16 v48, v3

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v44

    const/4 v15, 0x1

    if-le v4, v15, :cond_c

    if-ge v4, v8, :cond_a

    goto :goto_b

    :cond_a
    if-nez v8, :cond_b

    goto :goto_b

    :cond_b
    move v4, v8

    :goto_b
    move v8, v4

    :cond_c
    if-nez v8, :cond_d

    if-lez v44, :cond_d

    move/from16 v43, v44

    goto :goto_c

    :cond_d
    move/from16 v43, v8

    :goto_c
    cmpl-float v2, p5, v24

    if-ltz v2, :cond_11

    if-lez v49, :cond_11

    invoke-virtual/range {v48 .. v48}, Ljava/util/HashMap;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_11

    long-to-float v2, v0

    invoke-virtual/range {v48 .. v48}, Ljava/util/HashMap;->size()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    div-float v2, v2, v19

    div-float v2, v2, v19

    invoke-virtual/range {v48 .. v48}, Ljava/util/HashMap;->size()I

    move-result v3

    int-to-float v3, v3

    move/from16 v4, v49

    int-to-float v5, v4

    div-float/2addr v3, v5

    const/high16 v5, 0x3f800000    # 1.0f

    sub-float v3, v5, v3

    const/high16 v6, 0x42c80000    # 100.0f

    mul-float/2addr v3, v6

    const/high16 v7, 0x40000000    # 2.0f

    mul-float/2addr v2, v7

    add-float v2, v2, p5

    const/high16 v7, 0x41200000    # 10.0f

    add-float/2addr v2, v7

    const/high16 v8, 0x43200000    # 160.0f

    cmpg-float v8, v2, v8

    const v9, 0x42ba6666    # 93.2f

    if-gez v8, :cond_e

    const/high16 v7, 0x42200000    # 40.0f

    :goto_d
    div-float/2addr v2, v7

    sub-float/2addr v9, v2

    goto :goto_e

    :cond_e
    const/high16 v8, 0x42f00000    # 120.0f

    sub-float/2addr v2, v8

    goto :goto_d

    :goto_e
    const/high16 v2, 0x40200000    # 2.5f

    mul-float/2addr v3, v2

    sub-float/2addr v9, v3

    cmpg-float v2, v9, v24

    if-gez v2, :cond_f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    goto :goto_f

    :cond_f
    cmpl-float v2, v9, v24

    if-lez v2, :cond_10

    cmpg-float v2, v9, v6

    if-gez v2, :cond_10

    const v2, 0x3d0f5c29    # 0.035f

    mul-float/2addr v2, v9

    add-float/2addr v2, v5

    const v3, 0x36eae18b    # 7.0E-6f

    mul-float/2addr v3, v9

    const/high16 v5, 0x42700000    # 60.0f

    sub-float v5, v9, v5

    mul-float/2addr v5, v3

    sub-float/2addr v6, v9

    mul-float/2addr v6, v5

    add-float/2addr v6, v2

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    goto :goto_f

    :cond_10
    const/high16 v2, 0x40900000    # 4.5f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    :goto_f
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    const/4 v6, 0x2

    invoke-static {v2, v6}, LSw2;->b(FI)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    goto :goto_10

    :cond_11
    move/from16 v4, v49

    const/4 v2, 0x0

    :goto_10
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "RtpUtil::calculateQoS():: MOS -> "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v33, LLx2;

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v13, v14, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v34

    invoke-virtual/range {v48 .. v48}, Ljava/util/HashMap;->size()I

    move-result v6

    if-nez v6, :cond_12

    const-wide/16 v0, -0x1

    :goto_11
    move-wide/from16 v36, v0

    move-wide/from16 v0, v27

    goto :goto_12

    :cond_12
    invoke-virtual/range {v48 .. v48}, Ljava/util/HashMap;->size()I

    move-result v6

    int-to-long v6, v6

    div-long/2addr v0, v6

    invoke-virtual {v3, v0, v1, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v0

    goto :goto_11

    :goto_12
    invoke-virtual {v3, v0, v1, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v38

    invoke-virtual {v3, v11, v12, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v40

    if-nez v45, :cond_13

    const-wide/16 v46, 0x0

    :goto_13
    move-object/from16 v50, v2

    move/from16 v49, v4

    goto :goto_14

    :cond_13
    move-wide/from16 v0, p3

    invoke-virtual {v3, v0, v1, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v0

    move/from16 v3, v45

    int-to-long v5, v3

    div-long v8, v0, v5

    move-wide/from16 v46, v8

    goto :goto_13

    :goto_14
    invoke-direct/range {v33 .. v50}, LLx2;-><init>(JJJJIIIIJLjava/util/HashMap;ILjava/lang/Float;)V

    move-object/from16 v0, v33

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Incoming (DL) voice stream: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-object/from16 v1, p0

    iget-object v2, v1, Lne0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    const-string v3, "DL"

    invoke-virtual {v0}, LLx2;->a()Lcom/speedchecker/android/sdk/Public/RtpResult;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-long v16, v16, p7

    :goto_15
    :try_start_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    cmp-long v0, v2, v16

    if-gez v0, :cond_14

    iget-boolean v0, v1, Lne0;->a:Z

    if-nez v0, :cond_14

    const-wide/16 v2, 0x64

    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_15

    :catch_5
    :cond_14
    move-object/from16 v7, p6

    iget-object v0, v7, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    invoke-virtual/range {v18 .. v18}, Ljava/net/DatagramSocket;->close()V

    return-void
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LxU;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, LxU;->c(LxU;Lne0;Z)V

    return-void
.end method

.method public declared-synchronized clear()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LAN;

    invoke-static {v0}, LAN;->h(LAN;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lne0;->d:Ljava/lang/Object;

    iget-object v0, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LAN;

    invoke-static {v2}, LAN;->h(LAN;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public d(Ljava/util/UUID;LQ30;)[B
    .locals 13

    iget-object v0, p2, LQ30;->b:Ljava/lang/String;

    iget-boolean v1, p0, Lne0;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v0, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sget-object v2, Landroidx/media3/common/C;->PLAYREADY_UUID:Ljava/util/UUID;

    invoke-virtual {v2, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v3, "text/xml"

    goto :goto_0

    :cond_2
    sget-object v3, Landroidx/media3/common/C;->CLEARKEY_UUID:Ljava/util/UUID;

    invoke-virtual {v3, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v3, "application/json"

    goto :goto_0

    :cond_3
    const-string v3, "application/octet-stream"

    :goto_0
    const-string v4, "Content-Type"

    invoke-virtual {v1, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, p1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "SOAPAction"

    const-string v2, "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense"

    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget-object p1, p0, Lne0;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/HashMap;

    monitor-enter p1

    :try_start_0
    iget-object v2, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lne0;->b:Ljava/lang/Object;

    check-cast p1, LyO;

    iget-object p2, p2, LQ30;->a:[B

    invoke-static {p1, v0, p2, v1}, Lne0;->e(LyO;Ljava/lang/String;[BLjava/util/Map;)[B

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception v0

    move-object p2, v0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2

    :cond_5
    new-instance p1, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;

    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    const-string p2, "The uri must be set."

    invoke-static {v1, p2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LSJ;

    const-wide/16 v2, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v0 .. v12}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "No license URL"

    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method public f(LR30;)[B
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p1, LR30;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "&signedRequest="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, LR30;->a:[B

    invoke-static {p1}, Landroidx/media3/common/util/Util;->fromUtf8Bytes([B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LyO;

    const/4 v1, 0x0

    sget-object v2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v0, p1, v1, v2}, Lne0;->e(LyO;Ljava/lang/String;[BLjava/util/Map;)[B

    move-result-object p1

    return-object p1
.end method

.method public g()Ljava/io/File;
    .locals 5

    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LxU;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v1, LwU;

    iget-object v2, v1, LwU;->f:Lne0;

    if-ne v2, p0, :cond_1

    iget-boolean v2, v1, LwU;->e:Z

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iget-object v2, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v2, [Z

    const/4 v4, 0x1

    aput-boolean v4, v2, v3

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v1, v1, LwU;->d:[Ljava/io/File;

    aget-object v1, v1, v3

    iget-object v2, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v2, LxU;

    iget-object v2, v2, LxU;->a:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    monitor-exit v0

    return-object v1

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public declared-synchronized h(I)Z
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LbH;

    new-instance v2, Lyc;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LYc;

    invoke-direct {v2, v0, p1}, Lyc;-><init>(LYc;I)V

    check-cast v1, LZU0;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iget-object p1, v1, LZU0;->c:Ljava/lang/Object;

    check-cast p1, LH9;

    monitor-enter p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, p1, LH9;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    throw v0

    :goto_0
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    throw p1

    :catchall_1
    move-exception p1

    goto :goto_0

    :goto_1
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    throw p1

    :catchall_2
    move-exception p1

    goto :goto_1
.end method

.method public declared-synchronized i(ILAN;)V
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "bitmapReference"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v0, Lts0;->d:Lts0;

    sget v1, LBN;->i:I

    new-instance v1, LBN;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v0, v2, v2}, LBN;-><init>(LAN;LMv1;II)V

    invoke-static {v1}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-nez p2, :cond_0

    :try_start_2
    invoke-static {p2}, LAN;->h(LAN;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :try_start_3
    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LbH;

    new-instance v2, Lyc;

    iget-object v3, v0, LTs;->b:Ljava/lang/Object;

    check-cast v3, LYc;

    invoke-direct {v2, v3, p1}, Lyc;-><init>(LYc;I)V

    iget-object v0, v0, LTs;->d:Ljava/lang/Object;

    check-cast v0, LT41;

    check-cast v1, LZU0;

    invoke-virtual {v1, v2, p2, v0}, LZU0;->c(Ljava/lang/Object;LAN;LT41;)LAN;

    move-result-object v0

    invoke-static {v0}, LAN;->C(LAN;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LAN;

    invoke-static {v1}, LAN;->h(LAN;)V

    iget-object v1, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const-class v0, Lne0;

    const-string v1, "cachePreparedFrame(%d) cached. Pending frames: %s"

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v2, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    invoke-static {v0, v1, p1, v2}, Lv50;->m(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    :try_start_4
    invoke-virtual {p2}, LAN;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-void

    :catchall_2
    move-exception p1

    const/4 p2, 0x0

    :goto_1
    :try_start_5
    invoke-static {p2}, LAN;->h(LAN;)V

    throw p1

    :goto_2
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public declared-synchronized j()LAN;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0

    invoke-static {v0}, LTA1;->g(LAN;)LAN;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public k()[I
    .locals 10

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lne0;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    :try_start_1
    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, [J

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-ge v3, v1, :cond_4

    aget-wide v5, v0, v3

    add-int/lit8 v7, v4, 0x1

    const-wide/16 v8, 0x0

    cmp-long v5, v5, v8

    const/4 v6, 0x1

    if-lez v5, :cond_1

    move v5, v6

    goto :goto_1

    :cond_1
    move v5, v2

    :goto_1
    iget-object v8, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v8, [Z

    aget-boolean v9, v8, v4

    if-eq v5, v9, :cond_3

    iget-object v9, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v9, [I

    if-eqz v5, :cond_2

    goto :goto_2

    :cond_2
    const/4 v6, 0x2

    :goto_2
    aput v6, v9, v4

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_3
    iget-object v6, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v6, [I

    aput v2, v6, v4

    :goto_3
    aput-boolean v5, v8, v4

    add-int/lit8 v3, v3, 0x1

    move v4, v7

    goto :goto_0

    :cond_4
    iput-boolean v2, p0, Lne0;->a:Z

    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, [I

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_4
    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized l()LAN;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lne0;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    :try_start_1
    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    invoke-virtual {v0}, LTs;->a0()LAN;

    move-result-object v0

    invoke-static {v0}, LTA1;->g(LAN;)LAN;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public declared-synchronized m(ILAN;)V
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "bitmapReference"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lne0;->q(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    sget-object v0, Lts0;->d:Lts0;

    sget v1, LBN;->i:I

    new-instance v1, LBN;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v0, v2, v2}, LBN;-><init>(LAN;LMv1;II)V

    invoke-static {v1}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-eqz p2, :cond_0

    :try_start_2
    iget-object v0, p0, Lne0;->d:Ljava/lang/Object;

    check-cast v0, LAN;

    invoke-static {v0}, LAN;->h(LAN;)V

    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LbH;

    new-instance v2, Lyc;

    iget-object v3, v0, LTs;->b:Ljava/lang/Object;

    check-cast v3, LYc;

    invoke-direct {v2, v3, p1}, Lyc;-><init>(LYc;I)V

    iget-object p1, v0, LTs;->d:Ljava/lang/Object;

    check-cast p1, LT41;

    check-cast v1, LZU0;

    invoke-virtual {v1, v2, p2, p1}, LZU0;->c(Ljava/lang/Object;LAN;LT41;)LAN;

    move-result-object p1

    iput-object p1, p0, Lne0;->d:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    :try_start_3
    invoke-static {p2}, LAN;->h(LAN;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :catchall_2
    move-exception p1

    const/4 p2, 0x0

    :goto_1
    :try_start_4
    invoke-static {p2}, LAN;->h(LAN;)V

    throw p1

    :goto_2
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method public n(Lvc;)Z
    .locals 3

    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, Ltc;

    iget v1, p1, Lvc;->a:I

    if-nez v1, :cond_0

    iget v1, p1, Lvc;->b:I

    if-nez v1, :cond_0

    iget v1, p1, Lvc;->c:I

    iget-object v2, v0, Ltc;->d:Landroid/graphics/Rect;

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v2

    if-ne v1, v2, :cond_0

    iget p1, p1, Lvc;->d:I

    iget-object v0, v0, Ltc;->d:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public o(I)Z
    .locals 3

    const/4 v0, 0x1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v1, Ltc;

    iget-object v1, v1, Ltc;->g:[Lvc;

    aget-object v2, v1, p1

    sub-int/2addr p1, v0

    aget-object p1, v1, p1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, p1, Lvc;->e:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual {p0, p1}, Lne0;->n(Lvc;)Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    return v0

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public declared-synchronized p(I)LAN;
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lne0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LbH;

    new-instance v2, Lyc;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LYc;

    invoke-direct {v2, v0, p1}, Lyc;-><init>(LYc;I)V

    check-cast v1, LZU0;

    invoke-virtual {v1, v2}, LZU0;->get(Ljava/lang/Object;)LAN;

    move-result-object p1

    invoke-static {p1}, LTA1;->g(LAN;)LAN;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized q(I)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAN;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->delete(I)V

    invoke-virtual {v0}, LAN;->close()V

    const-class v0, Lne0;

    const-string v1, "removePreparedReference(%d) removed. Pending frames: %s"

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v2, p0, Lne0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    invoke-static {v0, v1, p1, v2}, Lv50;->m(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public r(ILandroid/graphics/Bitmap;)V
    .locals 16

    move-object/from16 v1, p0

    move/from16 v0, p1

    move-object/from16 v2, p2

    iget-object v3, v1, Lne0;->d:Ljava/lang/Object;

    move-object v9, v3

    check-cast v9, Landroid/graphics/Paint;

    iget-object v3, v1, Lne0;->c:Ljava/lang/Object;

    check-cast v3, Lsr2;

    iget-object v4, v1, Lne0;->b:Ljava/lang/Object;

    move-object v10, v4

    check-cast v10, Ltc;

    iget-boolean v11, v1, Lne0;->a:Z

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v11, :cond_3

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iget-object v2, v10, Ltc;->c:Lcom/facebook/animated/gif/GifImage;

    invoke-virtual {v2, v0}, Lcom/facebook/animated/gif/GifImage;->d(I)Lcom/facebook/animated/gif/GifFrame;

    move-result-object v6

    invoke-virtual {v2, v0}, Lcom/facebook/animated/gif/GifImage;->g(I)Lvc;

    move-result-object v7

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sub-int/2addr v0, v5

    invoke-virtual {v2, v0}, Lcom/facebook/animated/gif/GifImage;->g(I)Lvc;

    move-result-object v4

    :goto_0
    :try_start_0
    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifFrame;->d()I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifFrame;->c()I

    move-result v0

    if-gtz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v10, v3, v6, v7, v4}, Ltc;->e(Landroid/graphics/Canvas;Lcom/facebook/animated/gif/GifFrame;Lvc;Lvc;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifFrame;->a()V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_2
    :goto_1
    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifFrame;->a()V

    return-void

    :goto_2
    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifFrame;->a()V

    throw v0

    :cond_3
    new-instance v6, Landroid/graphics/Canvas;

    invoke-direct {v6, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v2}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    invoke-virtual/range {p0 .. p1}, Lne0;->o(I)Z

    move-result v2

    const/4 v12, 0x3

    const/4 v13, 0x2

    if-nez v2, :cond_f

    add-int/lit8 v2, v0, -0x1

    :goto_3
    if-ltz v2, :cond_10

    iget-object v8, v10, Ltc;->g:[Lvc;

    aget-object v8, v8, v2

    iget v14, v8, Lvc;->e:I

    if-ne v14, v5, :cond_5

    :cond_4
    move v8, v5

    goto :goto_4

    :cond_5
    if-ne v14, v13, :cond_6

    invoke-virtual {v1, v8}, Lne0;->n(Lvc;)Z

    move-result v8

    if-eqz v8, :cond_4

    move v8, v13

    goto :goto_4

    :cond_6
    if-ne v14, v12, :cond_7

    move v8, v12

    goto :goto_4

    :cond_7
    const/4 v8, 0x4

    :goto_4
    invoke-static {v8}, LLz;->A(I)I

    move-result v8

    if-eqz v8, :cond_9

    if-eq v8, v5, :cond_8

    if-eq v8, v12, :cond_d

    goto :goto_5

    :cond_8
    add-int/lit8 v7, v2, 0x1

    goto :goto_6

    :cond_9
    iget-object v8, v10, Ltc;->g:[Lvc;

    aget-object v8, v8, v2

    iget-object v14, v3, Lsr2;->b:Ljava/lang/Object;

    check-cast v14, Lsc;

    iget-object v14, v14, Lsc;->b:Ljava/lang/Object;

    check-cast v14, Lyo;

    invoke-interface {v14, v2}, Lyo;->p(I)LAN;

    move-result-object v14

    if-eqz v14, :cond_c

    :try_start_1
    invoke-virtual {v14}, LAN;->p()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Bitmap;

    const/4 v7, 0x0

    invoke-virtual {v6, v5, v7, v7, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    iget v4, v8, Lvc;->e:I

    if-ne v4, v13, :cond_a

    iget v4, v8, Lvc;->a:I

    int-to-float v5, v4

    iget v7, v8, Lvc;->b:I

    move v15, v4

    move-object v4, v6

    int-to-float v6, v7

    iget v13, v8, Lvc;->c:I

    add-int/2addr v13, v15

    int-to-float v13, v13

    iget v8, v8, Lvc;->d:I

    add-int/2addr v7, v8

    int-to-float v8, v7

    move v7, v13

    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v6, v4

    :cond_a
    add-int/lit8 v7, v2, 0x1

    if-nez v11, :cond_10

    invoke-virtual {v14}, LAN;->close()V

    goto :goto_6

    :catchall_1
    move-exception v0

    if-nez v11, :cond_b

    invoke-virtual {v14}, LAN;->close()V

    :cond_b
    throw v0

    :cond_c
    invoke-virtual {v1, v2}, Lne0;->o(I)Z

    move-result v8

    if-eqz v8, :cond_e

    :cond_d
    move v7, v2

    goto :goto_6

    :cond_e
    :goto_5
    add-int/lit8 v2, v2, -0x1

    const/4 v13, 0x2

    goto :goto_3

    :cond_f
    move v7, v0

    :cond_10
    :goto_6
    move v2, v7

    :goto_7
    if-ge v2, v0, :cond_13

    iget-object v4, v10, Ltc;->g:[Lvc;

    aget-object v4, v4, v2

    iget v5, v4, Lvc;->e:I

    if-ne v5, v12, :cond_11

    move-object v4, v6

    const/4 v11, 0x2

    goto :goto_8

    :cond_11
    invoke-virtual {v10, v6, v2}, Ltc;->c(Landroid/graphics/Canvas;I)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v11, 0x2

    if-ne v5, v11, :cond_12

    iget v5, v4, Lvc;->a:I

    move v7, v5

    int-to-float v5, v7

    iget v8, v4, Lvc;->b:I

    move-object v13, v6

    int-to-float v6, v8

    iget v14, v4, Lvc;->c:I

    add-int/2addr v7, v14

    int-to-float v7, v7

    iget v4, v4, Lvc;->d:I

    add-int/2addr v8, v4

    int-to-float v8, v8

    move-object v4, v13

    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_8

    :cond_12
    move-object v4, v6

    :goto_8
    add-int/lit8 v2, v2, 0x1

    move-object v6, v4

    goto :goto_7

    :cond_13
    move-object v4, v6

    iget-object v2, v10, Ltc;->g:[Lvc;

    aget-object v2, v2, v0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v10, v4, v0}, Ltc;->c(Landroid/graphics/Canvas;I)V

    return-void
.end method
