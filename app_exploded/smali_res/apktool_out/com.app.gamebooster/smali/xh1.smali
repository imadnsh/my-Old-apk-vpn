.class public final Lxh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAN1;
.implements Lcom/speedchecker/android/sdk/Public/SpeedTestListener;
.implements Lt41;
.implements LfE1;


# direct methods
.method public static a(LOp1;)Z
    .locals 1

    const-string v0, "pointerEvents"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOp1;->e:LOp1;

    if-eq p0, v0, :cond_1

    sget-object v0, LOp1;->d:LOp1;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static b(LOp1;)Z
    .locals 1

    const-string v0, "pointerEvents"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOp1;->e:LOp1;

    if-eq p0, v0, :cond_1

    sget-object v0, LOp1;->c:LOp1;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static d(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 7

    or-int v0, p1, p2

    invoke-virtual {p0}, Ljava/nio/Buffer;->limit()I

    move-result v1

    sub-int/2addr v1, p1

    sub-int/2addr v1, p2

    or-int/2addr v0, v1

    if-ltz v0, :cond_9

    add-int v0, p1, p2

    new-array v5, p2, [C

    const/4 p2, 0x0

    move v1, p2

    :goto_0
    if-ge p1, v0, :cond_0

    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    if-ltz v2, :cond_0

    add-int/lit8 p1, p1, 0x1

    add-int/lit8 v3, v1, 0x1

    int-to-char v2, v2

    aput-char v2, v5, v1

    move v1, v3

    goto :goto_0

    :cond_0
    move v6, v1

    :goto_1
    if-ge p1, v0, :cond_8

    add-int/lit8 v1, p1, 0x1

    move v2, v1

    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v1

    if-ltz v1, :cond_2

    add-int/lit8 p1, v6, 0x1

    int-to-char v1, v1

    aput-char v1, v5, v6

    move v1, v2

    :goto_2
    if-ge v1, v0, :cond_1

    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    if-ltz v2, :cond_1

    add-int/lit8 v1, v1, 0x1

    add-int/lit8 v3, p1, 0x1

    int-to-char v2, v2

    aput-char v2, v5, p1

    move p1, v3

    goto :goto_2

    :cond_1
    move v6, p1

    move p1, v1

    goto :goto_1

    :cond_2
    const/16 v3, -0x20

    if-ge v1, v3, :cond_4

    if-ge v2, v0, :cond_3

    add-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    add-int/lit8 v3, v6, 0x1

    invoke-static {v1, v2, v5, v6}, Lrh0;->g(BB[CI)V

    move v6, v3

    goto :goto_1

    :cond_3
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0

    :cond_4
    const/16 v3, -0x10

    if-ge v1, v3, :cond_6

    add-int/lit8 v3, v0, -0x1

    if-ge v2, v3, :cond_5

    add-int/lit8 v3, p1, 0x2

    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    add-int/lit8 p1, p1, 0x3

    invoke-virtual {p0, v3}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v3

    add-int/lit8 v4, v6, 0x1

    invoke-static {v1, v2, v3, v5, v6}, Lrh0;->h(BBB[CI)V

    move v6, v4

    goto :goto_1

    :cond_5
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0

    :cond_6
    add-int/lit8 v3, v0, -0x2

    if-ge v2, v3, :cond_7

    add-int/lit8 v3, p1, 0x2

    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    add-int/lit8 v4, p1, 0x3

    invoke-virtual {p0, v3}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v3

    add-int/lit8 p1, p1, 0x4

    invoke-virtual {p0, v4}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v4

    invoke-static/range {v1 .. v6}, Lrh0;->f(BBBB[CI)V

    add-int/lit8 v6, v6, 0x2

    goto :goto_1

    :cond_7
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v5, p2, v6}, Ljava/lang/String;-><init>([CII)V

    return-object p0

    :cond_9
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    invoke-virtual {p0}, Ljava/nio/Buffer;->limit()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "buffer limit=%d, index=%d, limit=%d"

    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static e(FFFF)Landroid/graphics/Path;
    .locals 1

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {v0, p0, p1}, Landroid/graphics/Path;->moveTo(FF)V

    invoke-virtual {v0, p2, p3}, Landroid/graphics/Path;->lineTo(FF)V

    return-object v0
.end method

.method public static g(Ljava/lang/String;)LOp1;
    .locals 2

    if-nez p0, :cond_0

    sget-object p0, LOp1;->e:LOp1;

    return-object p0

    :cond_0
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v1, "US"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toUpperCase(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "-"

    const-string v1, "_"

    invoke-static {p0, v0, v1}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LOp1;->valueOf(Ljava/lang/String;)LOp1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public c(I[BI)Ljava/lang/String;
    .locals 7

    or-int v0, p1, p3

    array-length v1, p2

    sub-int/2addr v1, p1

    sub-int/2addr v1, p3

    or-int/2addr v0, v1

    if-ltz v0, :cond_9

    add-int v0, p1, p3

    new-array v5, p3, [C

    const/4 p3, 0x0

    move v1, p3

    :goto_0
    if-ge p1, v0, :cond_0

    aget-byte v2, p2, p1

    if-ltz v2, :cond_0

    add-int/lit8 p1, p1, 0x1

    add-int/lit8 v3, v1, 0x1

    int-to-char v2, v2

    aput-char v2, v5, v1

    move v1, v3

    goto :goto_0

    :cond_0
    move v6, v1

    :goto_1
    if-ge p1, v0, :cond_8

    add-int/lit8 v1, p1, 0x1

    move v2, v1

    aget-byte v1, p2, p1

    if-ltz v1, :cond_2

    add-int/lit8 p1, v6, 0x1

    int-to-char v1, v1

    aput-char v1, v5, v6

    move v1, v2

    :goto_2
    if-ge v1, v0, :cond_1

    aget-byte v2, p2, v1

    if-ltz v2, :cond_1

    add-int/lit8 v1, v1, 0x1

    add-int/lit8 v3, p1, 0x1

    int-to-char v2, v2

    aput-char v2, v5, p1

    move p1, v3

    goto :goto_2

    :cond_1
    move v6, p1

    move p1, v1

    goto :goto_1

    :cond_2
    const/16 v3, -0x20

    if-ge v1, v3, :cond_4

    if-ge v2, v0, :cond_3

    add-int/lit8 p1, p1, 0x2

    aget-byte v2, p2, v2

    add-int/lit8 v3, v6, 0x1

    invoke-static {v1, v2, v5, v6}, Lrh0;->g(BB[CI)V

    move v6, v3

    goto :goto_1

    :cond_3
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_4
    const/16 v3, -0x10

    if-ge v1, v3, :cond_6

    add-int/lit8 v3, v0, -0x1

    if-ge v2, v3, :cond_5

    add-int/lit8 v3, p1, 0x2

    aget-byte v2, p2, v2

    add-int/lit8 p1, p1, 0x3

    aget-byte v3, p2, v3

    add-int/lit8 v4, v6, 0x1

    invoke-static {v1, v2, v3, v5, v6}, Lrh0;->h(BBB[CI)V

    move v6, v4

    goto :goto_1

    :cond_5
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_6
    add-int/lit8 v3, v0, -0x2

    if-ge v2, v3, :cond_7

    add-int/lit8 v3, p1, 0x2

    aget-byte v2, p2, v2

    add-int/lit8 v4, p1, 0x3

    aget-byte v3, p2, v3

    add-int/lit8 p1, p1, 0x4

    aget-byte v4, p2, v4

    invoke-static/range {v1 .. v6}, Lrh0;->f(BBBB[CI)V

    add-int/lit8 v6, v6, 0x2

    goto :goto_1

    :cond_7
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v5, p3, v6}, Ljava/lang/String;-><init>([CII)V

    return-object p1

    :cond_9
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    array-length p2, p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    filled-new-array {p2, p1, p3}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "buffer length=%d, index=%d, size=%d"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public f(I[BI)Z
    .locals 6

    :goto_0
    if-ge p1, p3, :cond_0

    aget-byte v0, p2, p1

    if-ltz v0, :cond_0

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    if-lt p1, p3, :cond_1

    goto :goto_2

    :cond_1
    :goto_1
    if-lt p1, p3, :cond_2

    :goto_2
    const/4 p1, 0x0

    goto/16 :goto_4

    :cond_2
    add-int/lit8 v0, p1, 0x1

    aget-byte v1, p2, p1

    if-gez v1, :cond_c

    const/16 v2, -0x20

    const/16 v3, -0x41

    if-ge v1, v2, :cond_4

    if-lt v0, p3, :cond_3

    move p1, v1

    goto :goto_4

    :cond_3
    const/16 v2, -0x3e

    if-lt v1, v2, :cond_a

    add-int/lit8 p1, p1, 0x2

    aget-byte v0, p2, v0

    if-le v0, v3, :cond_1

    goto :goto_3

    :cond_4
    const/16 v4, -0x10

    if-ge v1, v4, :cond_8

    add-int/lit8 v4, p3, -0x1

    if-lt v0, v4, :cond_5

    invoke-static {v0, p2, p3}, LZk2;->a(I[BI)I

    move-result p1

    goto :goto_4

    :cond_5
    add-int/lit8 v4, p1, 0x2

    aget-byte v0, p2, v0

    if-gt v0, v3, :cond_a

    const/16 v5, -0x60

    if-ne v1, v2, :cond_6

    if-lt v0, v5, :cond_a

    :cond_6
    const/16 v2, -0x13

    if-ne v1, v2, :cond_7

    if-ge v0, v5, :cond_a

    :cond_7
    add-int/lit8 p1, p1, 0x3

    aget-byte v0, p2, v4

    if-le v0, v3, :cond_1

    goto :goto_3

    :cond_8
    add-int/lit8 v2, p3, -0x2

    if-lt v0, v2, :cond_9

    invoke-static {v0, p2, p3}, LZk2;->a(I[BI)I

    move-result p1

    goto :goto_4

    :cond_9
    add-int/lit8 v2, p1, 0x2

    aget-byte v0, p2, v0

    if-gt v0, v3, :cond_a

    shl-int/lit8 v1, v1, 0x1c

    add-int/lit8 v0, v0, 0x70

    add-int/2addr v0, v1

    shr-int/lit8 v0, v0, 0x1e

    if-nez v0, :cond_a

    add-int/lit8 v0, p1, 0x3

    aget-byte v1, p2, v2

    if-gt v1, v3, :cond_a

    add-int/lit8 p1, p1, 0x4

    aget-byte v0, p2, v0

    if-le v0, v3, :cond_1

    :cond_a
    :goto_3
    const/4 p1, -0x1

    :goto_4
    if-nez p1, :cond_b

    const/4 p1, 0x1

    return p1

    :cond_b
    const/4 p1, 0x0

    return p1

    :cond_c
    move p1, v0

    goto :goto_1
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topNativeFocusChange"

    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    const-string v0, "onNativeFocusChange"

    return-object v0
.end method

.method public o(Ljava/lang/UnsatisfiedLinkError;[LtX1;)Z
    .locals 6

    array-length p1, p2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p1, :cond_1

    aget-object v1, p2, v0

    instance-of v2, v1, LHj2;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, LHj2;

    invoke-virtual {v1}, LtX1;->b()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Waiting on SoSource "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "SoLoader"

    invoke-static {v3, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/io/File;

    iget-object v3, v2, LcU;->a:Ljava/io/File;

    const-string v4, "dso_lock"

    invoke-direct {v1, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_0
    invoke-static {v3, v1}, Lz42;->d(Ljava/io/File;Ljava/io/File;)Lc70;

    move-result-object v1

    invoke-virtual {v1}, Lc70;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Encountered exception during wait for unpacking trying to acquire file lock for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " ("

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "): "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "fb-UnpackingSoSource"

    invoke-static {v3, v2, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public onDownloadTestFinished(D)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "speedMbs"

    invoke-interface {v0, v2, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadTestProgress(IDD)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "progress"

    invoke-interface {v0, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "speedMbs"

    invoke-interface {v0, p1, p2, p3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "transferredMb"

    invoke-interface {v0, p1, p4, p5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadTestStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestDownloadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onFetchServerFailed(Ljava/lang/Integer;)V
    .locals 1

    sget-object p1, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestFetchServerFailed(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onFindingBestServerStarted()V
    .locals 0

    return-void
.end method

.method public onPingFinished(II)V
    .locals 2

    sget-object p2, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p2}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "ping"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-static {p2, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestPingFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onPingStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestPingStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onScrollLimit(IIIZ)V
    .locals 0

    return-void
.end method

.method public onScrollProgress(IIII)V
    .locals 0

    return-void
.end method

.method public onTestFatalError(Ljava/lang/String;)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "errorMessage"

    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestError(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public onTestFinished(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V
    .locals 1

    const-string v0, "speedTestResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LF61;->a(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V

    return-void
.end method

.method public onTestInterrupted(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onTestStarted()V
    .locals 0

    return-void
.end method

.method public onTestWarning(Ljava/lang/String;)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "warningMessage"

    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestWarning(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public onUploadTestFinished(D)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "speedMbs"

    invoke-interface {v0, v2, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadFinished(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onUploadTestProgress(IDD)V
    .locals 3

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "createMap(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "progress"

    invoke-interface {v0, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p1, "speedMbs"

    invoke-interface {v0, p1, p2, p3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "transferredMb"

    invoke-interface {v0, p1, p4, p5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v1, v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadProgress(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onUploadTestStarted()V
    .locals 2

    sget-object v0, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->Companion:LF61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getInstance$cp()Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$getMEventEmitterCallback$p$s-1419986930(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)Lcom/facebook/react/bridge/CxxCallbackImpl;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;->access$emitOnSpeedTestUploadStarted(Lcom/app/gamebooster/turbomodule/speedtest/NativeSpeedTestModule;)V

    :cond_1
    :goto_0
    return-void
.end method
