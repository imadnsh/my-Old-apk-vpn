.class public Lio/sentry/react/RNSentryModule;
.super Lio/sentry/react/NativeRNSentrySpec;
.source "SourceFile"


# instance fields
.field private final impl:Lio/sentry/react/g;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    invoke-direct {p0, p1}, Lio/sentry/react/NativeRNSentrySpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance v0, Lio/sentry/react/g;

    invoke-direct {v0, p1}, Lio/sentry/react/g;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    return-void
.end method


# virtual methods
.method public addBreadcrumb(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/react/e;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, Lio/sentry/react/e;-><init>(ILcom/facebook/react/bridge/ReadableMap;)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public addFeatureFlag(Ljava/lang/String;Z)V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public addListener(Ljava/lang/String;)V
    .locals 3

    iget-object p1, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "addListener of NativeEventEmitter can\'t be used on Android!"

    invoke-virtual {p1, v0, v2, v1}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public captureEnvelope(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 19

    move-object/from16 v0, p2

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    iget-object v3, v1, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "hardCrashed"

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->getBytes()[B

    move-result-object v4

    array-length v5, v4

    mul-int/lit8 v6, v5, 0x3

    const/4 v7, 0x4

    div-int/2addr v6, v7

    new-array v8, v6, [B

    sget-object v9, Lio/sentry/vendor/a;->c:[I

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_0
    const/4 v7, 0x1

    if-ge v11, v5, :cond_f

    if-nez v12, :cond_1

    :goto_1
    add-int/lit8 v15, v11, 0x4

    if-gt v15, v5, :cond_0

    aget-byte v13, v4, v11

    and-int/lit16 v13, v13, 0xff

    aget v13, v9, v13

    shl-int/lit8 v13, v13, 0x12

    add-int/lit8 v17, v11, 0x1

    aget-byte v10, v4, v17

    and-int/lit16 v10, v10, 0xff

    aget v10, v9, v10

    shl-int/lit8 v10, v10, 0xc

    or-int/2addr v10, v13

    add-int/lit8 v13, v11, 0x2

    aget-byte v13, v4, v13

    and-int/lit16 v13, v13, 0xff

    aget v13, v9, v13

    shl-int/lit8 v13, v13, 0x6

    or-int/2addr v10, v13

    add-int/lit8 v13, v11, 0x3

    aget-byte v13, v4, v13

    and-int/lit16 v13, v13, 0xff

    aget v13, v9, v13

    or-int/2addr v13, v10

    if-ltz v13, :cond_0

    add-int/lit8 v10, v14, 0x2

    int-to-byte v11, v13

    aput-byte v11, v8, v10

    add-int/lit8 v10, v14, 0x1

    shr-int/lit8 v11, v13, 0x8

    int-to-byte v11, v11

    aput-byte v11, v8, v10

    shr-int/lit8 v10, v13, 0x10

    int-to-byte v10, v10

    aput-byte v10, v8, v14

    add-int/lit8 v14, v14, 0x3

    move v11, v15

    goto :goto_1

    :cond_0
    if-lt v11, v5, :cond_1

    goto/16 :goto_4

    :cond_1
    add-int/lit8 v10, v11, 0x1

    aget-byte v11, v4, v11

    and-int/lit16 v11, v11, 0xff

    aget v11, v9, v11

    if-eqz v12, :cond_d

    if-eq v12, v7, :cond_b

    const/4 v7, 0x2

    if-eq v12, v7, :cond_8

    const/4 v7, 0x5

    const/4 v15, 0x3

    if-eq v12, v15, :cond_5

    const/4 v15, 0x4

    if-eq v12, v15, :cond_3

    if-eq v12, v7, :cond_2

    goto/16 :goto_3

    :cond_2
    const/4 v7, -0x1

    if-ne v11, v7, :cond_15

    goto/16 :goto_3

    :cond_3
    const/4 v7, -0x1

    const/4 v15, -0x2

    if-ne v11, v15, :cond_4

    add-int/lit8 v12, v12, 0x1

    goto/16 :goto_3

    :cond_4
    if-ne v11, v7, :cond_15

    goto/16 :goto_3

    :cond_5
    if-ltz v11, :cond_6

    shl-int/lit8 v7, v13, 0x6

    or-int/2addr v7, v11

    add-int/lit8 v11, v14, 0x2

    int-to-byte v12, v7

    aput-byte v12, v8, v11

    add-int/lit8 v11, v14, 0x1

    shr-int/lit8 v12, v7, 0x8

    int-to-byte v12, v12

    aput-byte v12, v8, v11

    shr-int/lit8 v11, v7, 0x10

    int-to-byte v11, v11

    aput-byte v11, v8, v14

    add-int/lit8 v14, v14, 0x3

    move v13, v7

    const/4 v12, 0x0

    goto :goto_3

    :cond_6
    const/4 v15, -0x2

    if-ne v11, v15, :cond_7

    add-int/lit8 v11, v14, 0x1

    shr-int/lit8 v12, v13, 0x2

    int-to-byte v12, v12

    aput-byte v12, v8, v11

    shr-int/lit8 v11, v13, 0xa

    int-to-byte v11, v11

    aput-byte v11, v8, v14

    add-int/lit8 v14, v14, 0x2

    move v12, v7

    goto :goto_3

    :cond_7
    const/4 v7, -0x1

    if-ne v11, v7, :cond_15

    goto :goto_3

    :cond_8
    if-ltz v11, :cond_9

    :goto_2
    shl-int/lit8 v7, v13, 0x6

    or-int/2addr v7, v11

    add-int/lit8 v12, v12, 0x1

    move v13, v7

    goto :goto_3

    :cond_9
    const/4 v15, -0x2

    if-ne v11, v15, :cond_a

    add-int/lit8 v7, v14, 0x1

    shr-int/lit8 v11, v13, 0x4

    int-to-byte v11, v11

    aput-byte v11, v8, v14

    move v14, v7

    const/4 v12, 0x4

    goto :goto_3

    :cond_a
    const/4 v7, -0x1

    if-ne v11, v7, :cond_15

    goto :goto_3

    :cond_b
    const/4 v7, -0x1

    if-ltz v11, :cond_c

    goto :goto_2

    :cond_c
    if-ne v11, v7, :cond_15

    goto :goto_3

    :cond_d
    const/4 v7, -0x1

    if-ltz v11, :cond_e

    add-int/lit8 v12, v12, 0x1

    move v13, v11

    goto :goto_3

    :cond_e
    if-ne v11, v7, :cond_15

    :goto_3
    move v11, v10

    const/4 v7, 0x4

    goto/16 :goto_0

    :cond_f
    :goto_4
    if-eq v12, v7, :cond_15

    const/4 v4, 0x2

    if-eq v12, v4, :cond_11

    const/4 v15, 0x3

    if-eq v12, v15, :cond_10

    const/4 v15, 0x4

    if-eq v12, v15, :cond_15

    goto :goto_5

    :cond_10
    add-int/lit8 v4, v14, 0x1

    shr-int/lit8 v5, v13, 0xa

    int-to-byte v5, v5

    aput-byte v5, v8, v14

    add-int/lit8 v14, v14, 0x2

    const/16 v18, 0x2

    shr-int/lit8 v5, v13, 0x2

    int-to-byte v5, v5

    aput-byte v5, v8, v4

    goto :goto_5

    :cond_11
    add-int/lit8 v4, v14, 0x1

    const/16 v16, 0x4

    shr-int/lit8 v5, v13, 0x4

    int-to-byte v5, v5

    aput-byte v5, v8, v14

    move v14, v4

    :goto_5
    if-ne v14, v6, :cond_12

    goto :goto_6

    :cond_12
    new-array v4, v14, [B

    const/4 v5, 0x0

    invoke-static {v8, v5, v4, v5, v14}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v8, v4

    :goto_6
    :try_start_0
    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_14

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_13

    goto :goto_7

    :cond_13
    const/4 v7, 0x0

    :cond_14
    :goto_7
    invoke-static {v8, v7}, Lio/sentry/android/core/S;->e([BZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :catchall_0
    sget-object v0, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Error while capturing envelope"

    const/4 v5, 0x0

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_8
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_15
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "bad base-64"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public captureReplay(ZLcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v0, p1}, Lio/sentry/A1;->C(Ljava/lang/Boolean;)Lio/sentry/protocol/w;

    invoke-static {}, Lio/sentry/android/core/S;->k()Lio/sentry/f0;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object p1

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    if-ne p1, v0, :cond_1

    :goto_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object p1

    :goto_1
    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public captureScreenshot(Lcom/facebook/react/bridge/Promise;)V
    .locals 8

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v0, :cond_0

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "CurrentActivity is null, can\'t capture screenshot."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v4, Ljava/util/concurrent/CountDownLatch;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    new-array v5, v3, [B

    filled-new-array {v5}, [[B

    move-result-object v5

    new-instance v6, Lqs1;

    const/16 v7, 0x19

    invoke-direct {v6, v5, v0, v4, v7}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->isOnUiThread()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v6}, Lqs1;->run()V

    goto :goto_0

    :cond_1
    invoke-static {v6}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :goto_0
    :try_start_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v6, 0x2

    invoke-virtual {v4, v6, v7, v0}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    aget-object v0, v5, v3

    goto :goto_1

    :catch_0
    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Screenshot process was interrupted."

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-array v0, v3, [B

    :goto_1
    if-eqz v0, :cond_4

    array-length v4, v0

    if-nez v4, :cond_2

    goto :goto_3

    :cond_2
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    array-length v2, v0

    :goto_2
    if-ge v3, v2, :cond_3

    aget-byte v4, v0, v3

    invoke-virtual {v1, v4}, Lcom/facebook/react/bridge/WritableNativeArray;->pushInt(I)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v2, "contentType"

    const-string v3, "image/png"

    invoke-interface {v0, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "data"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string v1, "filename"

    const-string v2, "screenshot.png"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_4

    :cond_4
    :goto_3
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Screenshot is null, screen was not captured."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_4
    return-void
.end method

.method public clearBreadcrumbs()V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/B0;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lio/sentry/B0;-><init>(I)V

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public closeNativeSdk(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->b()V

    iget-boolean v1, v0, Lio/sentry/react/g;->f:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/core/app/FrameMetricsAggregator;->b()V

    iput-object v2, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    :cond_0
    iget-object v1, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    if-eqz v1, :cond_1

    iget-object v3, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-virtual {v1, v3}, Lio/sentry/android/core/internal/util/p;->c(Ljava/lang/String;)V

    :cond_1
    iput-object v2, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    iput-object v2, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public crash()V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "TEST - Sentry Client Crash (only works in release mode)"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public crashedLastRun(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->z()Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public disableNativeFramesTracking()V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-boolean v1, v0, Lio/sentry/react/g;->f:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/core/app/FrameMetricsAggregator;->b()V

    iput-object v2, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    :cond_0
    iget-object v1, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    if-eqz v1, :cond_1

    iget-object v3, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-virtual {v1, v3}, Lio/sentry/android/core/internal/util/p;->c(Ljava/lang/String;)V

    :cond_1
    iput-object v2, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    iput-object v2, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    return-void
.end method

.method public disableShakeDetection()V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lio/sentry/android/core/G0;->d()V

    iput-object v1, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v2

    goto :goto_0

    :cond_0
    return-void

    :goto_0
    sget-object v3, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Failed to stop shake detection."

    invoke-virtual {v3, v4, v5, v2}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v1, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;

    return-void
.end method

.method public enableNativeFramesTracking()V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    const/4 v2, 0x1

    iput-boolean v2, v0, Lio/sentry/react/g;->f:Z

    new-instance v2, Landroidx/core/app/FrameMetricsAggregator;

    invoke-direct {v2}, Landroidx/core/app/FrameMetricsAggregator;-><init>()V

    iput-object v2, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    iget-object v2, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v2

    iget-object v3, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    if-eqz v2, :cond_0

    :try_start_0
    invoke-virtual {v3, v2}, Landroidx/core/app/FrameMetricsAggregator;->a(Landroid/app/Activity;)V

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "FrameMetricsAggregator installed."

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Error adding Activity to frameMetricsAggregator."

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "currentActivity isn\'t available."

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    :try_start_1
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v2

    instance-of v3, v2, Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v3, :cond_2

    check-cast v2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/android/core/SentryAndroidOptions;->getFrameMetricsCollector()Lio/sentry/android/core/internal/util/p;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v3, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    if-eqz v3, :cond_1

    iget-object v5, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    if-eqz v5, :cond_1

    invoke-virtual {v3, v5}, Lio/sentry/android/core/internal/util/p;->c(Ljava/lang/String;)V

    :cond_1
    const/4 v3, 0x0

    iput-object v3, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    iput-object v3, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    new-instance v3, Lio/sentry/react/d;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v3}, Lio/sentry/android/core/internal/util/p;->b(Lio/sentry/android/core/internal/util/o;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    iput-object v2, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    iput-object v3, v0, Lio/sentry/react/g;->e:Ljava/lang/String;

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v2, "SentryFrameMetricsCollector listener installed."

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Error starting frame metrics collection."

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public enableShakeDetection()V
    .locals 5

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    iget-object v2, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;

    if-eqz v2, :cond_0

    return-void

    :cond_0
    :try_start_0
    iget-object v2, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v3, Lio/sentry/android/core/G0;

    invoke-direct {v3, v1}, Lio/sentry/android/core/G0;-><init>(Lio/sentry/ILogger;)V

    iput-object v3, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;

    new-instance v4, Lio/sentry/react/f;

    invoke-direct {v4, v0}, Lio/sentry/react/f;-><init>(Lio/sentry/react/g;)V

    invoke-virtual {v3, v2, v4}, Lio/sentry/android/core/G0;->c(Landroid/content/Context;Lio/sentry/android/core/E0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Failed to start shake detection."

    invoke-virtual {v1, v3, v4, v2}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    iput-object v1, v0, Lio/sentry/react/g;->n:Lio/sentry/android/core/G0;

    return-void
.end method

.method public encodeToBase64(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v0

    new-array v0, v0, [B

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    int-to-byte v3, v3

    aput-byte v3, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v0, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchModules(Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Ljava/io/BufferedInputStream;

    const-string v3, "modules.json"

    invoke-virtual {v0, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-virtual {v2}, Ljava/io/InputStream;->available()I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {v2, v0}, Ljava/io/InputStream;->read([B)I

    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    new-instance v3, Ljava/lang/String;

    sget-object v4, Lio/sentry/react/g;->t:Ljava/nio/charset/Charset;

    invoke-direct {v3, v0, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    return-void

    :catchall_0
    move-exception v0

    :try_start_3
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v2

    :try_start_4
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v0
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    sget-object v0, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "Fetching JS Modules failed."

    invoke-virtual {v0, v2, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_1

    :catch_0
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public fetchNativeAppStart(Lcom/facebook/react/bridge/Promise;)V
    .locals 12

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Lio/sentry/android/core/performance/h;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v4, v1, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    iget-wide v5, v4, Lio/sentry/android/core/performance/h;->b:J

    iget-wide v7, v4, Lio/sentry/android/core/performance/h;->c:J

    sget-wide v9, Lio/sentry/android/core/performance/g;->y:J

    const-string v11, "Process Initialization"

    iput-object v11, v3, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    iput-wide v5, v3, Lio/sentry/android/core/performance/h;->b:J

    iput-wide v7, v3, Lio/sentry/android/core/performance/h;->c:J

    iput-wide v9, v3, Lio/sentry/android/core/performance/h;->d:J

    invoke-static {v3, v2}, Lio/sentry/android/core/S;->c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V

    iget-object v3, v1, Lio/sentry/android/core/performance/g;->f:Lio/sentry/android/core/performance/h;

    invoke-static {v3, v2}, Lio/sentry/android/core/S;->c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V

    new-instance v3, Ljava/util/ArrayList;

    iget-object v5, v1, Lio/sentry/android/core/performance/g;->g:Ljava/util/HashMap;

    invoke-virtual {v5}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v3}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/android/core/performance/h;

    invoke-static {v5, v2}, Lio/sentry/android/core/S;->c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V

    goto :goto_0

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    iget-object v5, v1, Lio/sentry/android/core/performance/g;->h:Ljava/util/ArrayList;

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v3}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/android/core/performance/c;

    iget-object v6, v5, Lio/sentry/android/core/performance/c;->a:Lio/sentry/android/core/performance/h;

    invoke-static {v6, v2}, Lio/sentry/android/core/S;->c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V

    iget-object v5, v5, Lio/sentry/android/core/performance/c;->b:Lio/sentry/android/core/performance/h;

    invoke-static {v5, v2}, Lio/sentry/android/core/S;->c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V

    goto :goto_1

    :cond_1
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    const-string v5, "spans"

    invoke-virtual {v3, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v1, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "type"

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-wide v1, v4, Lio/sentry/android/core/performance/h;->b:J

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "app_start_timestamp_ms"

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v4, v0, Lio/sentry/android/core/performance/g;->b:Ljava/lang/Boolean;

    invoke-virtual {v2, v4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v4, 0x0

    if-nez v2, :cond_3

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Invalid app start data: app not launched in foreground."

    new-array v3, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v2, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-static {v3}, Lio/sentry/react/c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/bridge/WritableMap;

    iget-object v3, v0, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    iget-wide v5, v3, Lio/sentry/android/core/performance/h;->b:J

    sget-wide v7, Lio/sentry/react/g;->u:J

    const-wide/16 v9, 0x0

    cmp-long v3, v7, v9

    if-lez v3, :cond_4

    cmp-long v3, v7, v5

    if-nez v3, :cond_4

    const/4 v3, 0x1

    goto :goto_2

    :cond_4
    move v3, v4

    :goto_2
    const-string v7, "has_fetched"

    invoke-interface {v2, v7, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    sget-wide v7, Lio/sentry/react/g;->u:J

    cmp-long v7, v7, v9

    if-gez v7, :cond_5

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "App Start data reported to the RN layer for the first time."

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v7, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_3

    :cond_5
    if-eqz v3, :cond_6

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "App Start data already fetched from native before."

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v7, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_3

    :cond_6
    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "App Start data updated, reporting to the RN layer again."

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v7, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_3
    sput-wide v5, Lio/sentry/react/g;->u:J

    invoke-virtual {v0}, Lio/sentry/android/core/performance/g;->d()V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeDeviceContexts(Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {}, Lio/sentry/android/core/S;->k()Lio/sentry/f0;

    move-result-object v2

    instance-of v3, v1, Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v4, 0x0

    if-nez v3, :cond_0

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    if-nez v0, :cond_1

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {v0, v1, v2}, Lio/sentry/android/core/S;->x(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/f0;)Ljava/util/HashMap;

    move-result-object v0

    const-string v1, "breadcrumbs"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/util/List;

    if-eqz v3, :cond_4

    check-cast v2, Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/util/Map;

    if-eqz v5, :cond_2

    check-cast v4, Ljava/util/Map;

    const-string v5, "origin"

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "react-native"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    invoke-static {v0}, Lio/sentry/react/c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeFrames(Lcom/facebook/react/bridge/Promise;)V
    .locals 10

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-boolean v1, v0, Lio/sentry/react/g;->f:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    iget-object v0, v0, Lio/sentry/react/g;->c:Landroidx/core/app/FrameMetricsAggregator;

    if-eqz v0, :cond_4

    const/4 v1, 0x0

    :try_start_0
    iget-object v0, v0, Landroidx/core/app/FrameMetricsAggregator;->a:Laa;

    iget-object v0, v0, Laa;->b:Ljava/lang/Object;

    check-cast v0, [Landroid/util/SparseIntArray;

    aget-object v0, v0, v1

    if-eqz v0, :cond_2

    move v3, v1

    move v4, v3

    move v5, v4

    move v6, v5

    :goto_0
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->size()I

    move-result v7

    if-ge v3, v7, :cond_3

    invoke-virtual {v0, v3}, Landroid/util/SparseIntArray;->keyAt(I)I

    move-result v7

    invoke-virtual {v0, v3}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v8

    add-int/2addr v4, v8

    const/16 v9, 0x2bc

    if-le v7, v9, :cond_0

    add-int/2addr v6, v8

    goto :goto_1

    :cond_0
    const/16 v9, 0x10

    if-le v7, v9, :cond_1

    add-int/2addr v5, v8

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    move v4, v1

    move v5, v4

    move v6, v5

    :cond_3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "totalFrames"

    invoke-interface {v0, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v3, "slowFrames"

    invoke-interface {v0, v3, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v3, "frozenFrames"

    invoke-interface {v0, v3, v6}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    sget-object v0, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Error fetching native frames."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v3, v4, v1}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeFramesDelay(DDLcom/facebook/react/bridge/Promise;)V
    .locals 9

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    :try_start_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    long-to-double v4, v4

    const-wide v6, 0x408f400000000000L    # 1000.0

    div-double/2addr v4, v6

    sub-double p1, v4, p1

    sub-double/2addr v4, p3

    const-wide/16 p3, 0x0

    cmpg-double v6, p1, p3

    if-ltz v6, :cond_3

    cmpg-double v6, v4, p3

    if-ltz v6, :cond_3

    const-wide v6, 0x41cdcd6500000000L    # 1.0E9

    mul-double/2addr p1, v6

    double-to-long p1, p1

    cmp-long v8, p1, v2

    if-gtz v8, :cond_3

    mul-double/2addr v4, v6

    double-to-long v4, v4

    cmp-long v6, v4, v2

    if-lez v6, :cond_0

    goto :goto_0

    :cond_0
    sub-long p1, v2, p1

    sub-long/2addr v2, v4

    iget-object v0, v0, Lio/sentry/react/g;->d:Lio/sentry/android/core/internal/util/p;

    if-nez v0, :cond_1

    invoke-interface {p5, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {v0, p1, p2, v2, v3}, Lio/sentry/android/core/internal/util/p;->a(JJ)Lio/sentry/android/core/C0;

    move-result-object p1

    iget-wide p1, p1, Lio/sentry/android/core/C0;->a:D

    cmpl-double p3, p1, p3

    if-ltz p3, :cond_2

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-interface {p5, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-interface {p5, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_3
    :goto_0
    invoke-interface {p5, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    sget-object p1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 p3, 0x0

    new-array p3, p3, [Ljava/lang/Object;

    const-string p4, "Error fetching native frames delay."

    invoke-virtual {p1, p2, p4, p3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p5, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeLogAttributes(Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {}, Lio/sentry/android/core/S;->k()Lio/sentry/f0;

    move-result-object v2

    instance-of v3, v1, Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v1

    check-cast v3, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {v0, v3, v2}, Lio/sentry/android/core/S;->x(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/f0;)Ljava/util/HashMap;

    move-result-object v0

    const-string v2, "contexts"

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/util/Map;

    if-nez v3, :cond_1

    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    check-cast v0, Ljava/util/Map;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    const-string v4, "os"

    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    const-string v4, "device"

    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    const-string v0, "release"

    invoke-virtual {v1}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Lio/sentry/react/c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_4
    :goto_0
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativePackageName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->b:Landroid/content/pm/PackageInfo;

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    return-object v0
.end method

.method public fetchNativeRelease(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    iget-object v0, v0, Lio/sentry/react/g;->b:Landroid/content/pm/PackageInfo;

    iget-object v2, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    const-string v3, "id"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "version"

    iget-object v3, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const-string v2, "build"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeSdkInfo(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v2, "name"

    iget-object v3, v0, Lio/sentry/protocol/u;->a:Ljava/lang/String;

    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "version"

    iget-object v0, v0, Lio/sentry/protocol/u;->b:Ljava/lang/String;

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public fetchNativeStackFramesBy(Lcom/facebook/react/bridge/ReadableArray;)Lcom/facebook/react/bridge/WritableMap;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public fetchViewHierarchy(Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    new-instance v2, Ljava/util/ArrayList;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v4, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-static {v0, v2, v4, v1}, Lio/sentry/android/core/ViewHierarchyEventProcessor;->b(Landroid/app/Activity;Ljava/util/List;Lio/sentry/util/thread/a;Lio/sentry/ILogger;)Lio/sentry/protocol/J;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Could not get ViewHierarchy."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v4

    invoke-interface {v4}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v4

    invoke-static {v4, v1, v0}, Lio/sentry/util/d;->c(Lio/sentry/n0;Lio/sentry/ILogger;Lio/sentry/protocol/J;)[B

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Could not serialize ViewHierarchy."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    array-length v4, v0

    const/4 v5, 0x1

    if-ge v4, v5, :cond_2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Got empty bytes array after serializing ViewHierarchy."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v4, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_2
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    array-length v2, v0

    :goto_0
    if-ge v3, v2, :cond_3

    aget-byte v4, v0, v3

    invoke-virtual {v1, v4}, Lcom/facebook/react/bridge/WritableNativeArray;->pushInt(I)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getCurrentReplayId()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/android/core/S;->k()Lio/sentry/f0;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lio/sentry/f0;->p()Lio/sentry/protocol/w;

    move-result-object v0

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    if-ne v0, v1, :cond_1

    :goto_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    invoke-virtual {v0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getDataFromUri(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 9

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    const/4 v2, 0x0

    :try_start_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    goto/16 :goto_9

    :cond_0
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "content"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v3}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    goto/16 :goto_9

    :cond_1
    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "media"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    goto/16 :goto_2

    :cond_2
    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_d

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ".fileprovider"

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_d

    goto :goto_2

    :cond_3
    const-string v5, "file"

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_4

    goto/16 :goto_9

    :cond_4
    if-nez v0, :cond_5

    goto/16 :goto_9

    :cond_5
    :try_start_1
    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v5

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v7

    invoke-virtual {v0}, Landroid/content/Context;->getExternalCacheDir()Ljava/io/File;

    move-result-object v8

    filled-new-array {v5, v6, v7, v8}, [Ljava/io/File;

    move-result-object v5

    move v6, v2

    :goto_0
    const/4 v7, 0x4

    if-ge v6, v7, :cond_d

    aget-object v7, v5, v6

    if-nez v7, :cond_6

    goto :goto_1

    :cond_6
    invoke-virtual {v7}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_8

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v7, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v7, :cond_7

    goto :goto_2

    :cond_7
    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_8
    :goto_2
    :try_start_2
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    if-nez v0, :cond_9

    :try_start_3
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "File not found for uri: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v4, v3, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v4, Ljava/lang/Exception;

    invoke-direct {v4, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v0, :cond_e

    :goto_3
    :try_start_4
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_8

    :catchall_0
    move-exception v3

    goto :goto_6

    :cond_9
    :try_start_5
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v4, 0x400

    new-array v4, v4, [B

    :goto_4
    invoke-virtual {v0, v4}, Ljava/io/InputStream;->read([B)I

    move-result v5

    const/4 v6, -0x1

    if-eq v5, v6, :cond_a

    invoke-virtual {v3, v4, v2, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_4

    :cond_a
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    array-length v5, v3

    move v6, v2

    :goto_5
    if-ge v6, v5, :cond_b

    aget-byte v7, v3, v6

    and-int/lit16 v7, v7, 0xff

    invoke-interface {v4, v7}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_b
    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_3

    :goto_6
    if-eqz v0, :cond_c

    :try_start_6
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception v0

    :try_start_7
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_c
    :goto_7
    throw v3
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0

    :goto_8
    const-string v3, "Error reading uri: "

    const-string v4, ": "

    invoke-static {v3, p1, v4}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, p1, v2}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    goto :goto_a

    :catch_1
    :cond_d
    :goto_9
    const-string v0, "Unsupported uri scheme or location: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, p1, v2}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    goto :goto_a

    :catch_2
    const-string v0, "Invalid uri: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, p1, v2}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/Throwable;)V

    :cond_e
    :goto_a
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSentry"

    return-object v0
.end method

.method public getNewScreenTimeToDisplay(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->p:Lio/sentry/android/core/A0;

    sget-object v1, Lio/sentry/react/p;->a:Lre0;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v0, "GetTimeToDisplay is not able to measure the time to display: Main looper not available."

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lio/sentry/android/core/J0;

    const/16 v3, 0xb

    invoke-direct {v1, v3, v0, p1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public initNativeReactNavigationNewFrameTracking(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    iget-object p1, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    new-instance v0, Lio/sentry/react/k;

    sget-object v1, Lio/sentry/react/g;->s:Lio/sentry/android/core/T;

    iget-object v2, p1, Lio/sentry/react/g;->m:Lio/sentry/android/core/t;

    sget-object v3, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    invoke-direct {v0, v1, v2, v3}, Lio/sentry/react/k;-><init>(Lio/sentry/android/core/T;Lio/sentry/android/core/t;Lio/sentry/ILogger;)V

    iget-object p1, p1, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/x;->W(Lid0;)V

    :cond_0
    return-void
.end method

.method public initNativeSdk(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v2, Lio/sentry/react/g;->q:Lio/sentry/react/b;

    iget-object v0, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-direct {v3, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iput-object v3, v2, Lio/sentry/react/b;->b:Ljava/lang/ref/WeakReference;

    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "ApplicationContext is null, using ReactApplicationContext fallback."

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v4, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    move-object v2, v0

    :cond_1
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    new-instance v4, Lio/sentry/android/core/x0;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, Lio/sentry/android/core/x0;-><init>(I)V

    invoke-static {v2, p1, v0, v4, v1}, Lio/sentry/react/c;->b(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Landroid/app/Activity;Lio/sentry/android/core/x0;Lio/sentry/ILogger;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const-string v0, "enableTurboModuleTracking"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v4, Lcom/facebook/react/bridge/ReadableType;->Boolean:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v4, :cond_2

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    move p1, v3

    :goto_1
    :try_start_1
    invoke-static {p1}, Lio/sentry/react/RNSentryTurboModulePerfTracker;->b(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Failed to toggle TurboModule perf tracking: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v2, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, p1, v2}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_2
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_3

    :catchall_1
    move-exception p1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Failed to initialize Sentry Android SDK"

    invoke-virtual {v1, v0, v2, p1}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v0, "SentryReactNative"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    return-void
.end method

.method public invalidate()V
    .locals 8

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    iget-object v2, v0, Lio/sentry/react/g;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v0, Lio/sentry/react/g;->g:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/w;

    :try_start_0
    invoke-static {}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->disable()V

    sget-object v4, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v5, "Stopped Hermes sampling profiler on React instance destroy."

    new-array v6, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v4, v5, v6}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v4

    sget-object v5, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Failed to stop Hermes sampling profiler on teardown: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-array v6, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v5, v4, v6}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    if-eqz v0, :cond_1

    :try_start_1
    invoke-virtual {v0, v2, v3}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lio/sentry/android/core/v;->c:Ljava/io/File;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v0, :cond_1

    :try_start_2
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catchall_1
    move-exception v0

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "AndroidProfiler cleanup failed during invalidate: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v0, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :catchall_2
    :cond_1
    :goto_1
    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public pauseAppHangTracking()V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public popTimeToDisplayFor(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_0

    sget-object v0, Lio/sentry/react/p;->a:Lre0;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Double;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 p1, 0x0

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public removeAttribute(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/android/core/e;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Lio/sentry/android/core/e;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public removeContext(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    sget-object p1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "RNSentry.removeContext called with null key, can\'t remove context."

    invoke-virtual {p1, v0, v2, v1}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v0, Lio/sentry/android/core/e;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lio/sentry/android/core/e;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public removeListeners(D)V
    .locals 0

    iget-object p1, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public resumeAppHangTracking()V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public setActiveSpanId(Ljava/lang/String;)Z
    .locals 1

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object p1, Lio/sentry/react/p;->b:Ljava/lang/String;

    const/4 p1, 0x1

    return p1
.end method

.method public setAttribute(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ll61;

    const/4 v1, 0x2

    invoke-direct {v0, p1, p2, v1}, Ll61;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public setAttributes(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/react/e;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lio/sentry/react/e;-><init>(ILcom/facebook/react/bridge/ReadableMap;)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public setContext(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    sget-object p1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "RNSentry.setContext called with null key, can\'t change context."

    invoke-virtual {p1, p2, v1, v0}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v0, Lio/sentry/android/core/g;

    const/16 v1, 0x9

    invoke-direct {v0, v1, p2, p1}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public setExtra(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ll61;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, Ll61;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void

    :cond_1
    :goto_0
    sget-object p1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "RNSentry.setExtra called with null key or value, can\'t change extra."

    invoke-virtual {p1, p2, v1, v0}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public setTag(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ll61;

    const/4 v1, 0x3

    invoke-direct {v0, p1, p2, v1}, Ll61;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public setUser(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/android/core/g;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p1, p2}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-static {p1, v0}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public startProfiling(Z)Lcom/facebook/react/bridge/WritableMap;
    .locals 14

    iget-object v0, p0, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    const-string v1, "started"

    iget-object v2, v0, Lio/sentry/react/g;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v3, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v3}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    iget-object v4, v0, Lio/sentry/react/g;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_4

    if-eqz p1, :cond_4

    sget-object v11, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    iget-object p1, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v5, v0, Lio/sentry/react/g;->l:Lio/sentry/m2;

    if-nez v5, :cond_0

    new-instance v5, Lio/sentry/m2;

    invoke-direct {v5}, Lio/sentry/m2;-><init>()V

    iput-object v5, v0, Lio/sentry/react/g;->l:Lio/sentry/m2;

    :cond_0
    iget-object v5, v0, Lio/sentry/react/g;->k:Ljava/lang/String;

    if-nez v5, :cond_1

    new-instance v5, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v6

    const-string v7, "sentry/react"

    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v0, Lio/sentry/react/g;->k:Ljava/lang/String;

    :cond_1
    new-instance v5, Ljava/io/File;

    iget-object v6, v0, Lio/sentry/react/g;->k:Ljava/lang/String;

    const-string v7, "profiling_trace"

    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->mkdirs()Z

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    const/4 v5, 0x0

    :try_start_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v6

    invoke-interface {v6}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v6

    instance-of v8, v6, Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v8, :cond_2

    check-cast v6, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v6}, Lio/sentry/android/core/SentryAndroidOptions;->getFrameMetricsCollector()Lio/sentry/android/core/internal/util/p;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_2
    if-nez v5, :cond_3

    new-instance v5, Lio/sentry/android/core/internal/util/p;

    sget-object v6, Lio/sentry/react/g;->s:Lio/sentry/android/core/T;

    invoke-direct {v5, p1, v11, v6}, Lio/sentry/android/core/internal/util/p;-><init>(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V

    :cond_3
    move-object v9, v5

    new-instance v6, Lio/sentry/android/core/w;

    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v12, 0x1

    invoke-virtual {p1, v12, v13}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    move-result-wide v12

    long-to-int p1, v12

    div-int/lit8 v8, p1, 0x65

    new-instance v10, Lio/sentry/react/f;

    invoke-direct {v10, v0}, Lio/sentry/react/f;-><init>(Lio/sentry/react/g;)V

    invoke-direct/range {v6 .. v11}, Lio/sentry/android/core/w;-><init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/p;Lio/sentry/util/e;Lio/sentry/ILogger;)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_4
    :try_start_1
    invoke-static {}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->disable()V

    invoke-static {}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->enable()V

    const/4 p1, 0x1

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/w;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lio/sentry/android/core/w;->c()LXU0;

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_5
    :goto_0
    invoke-interface {v3, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :goto_1
    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v2

    if-eqz v2, :cond_6

    :try_start_2
    invoke-static {}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->disable()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :catchall_2
    :cond_6
    invoke-interface {v3, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v0, "error"

    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    return-object v3
.end method

.method public stopProfiling()Lcom/facebook/react/bridge/WritableMap;
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, Lio/sentry/react/RNSentryModule;->impl:Lio/sentry/react/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    const-string v3, "Profile saved to: "

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v4

    invoke-interface {v4}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/U2;->isDebug()Z

    move-result v4

    new-instance v5, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v5}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    iget-object v6, v0, Lio/sentry/react/g;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v7, 0x1

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v6

    const-string v7, "error"

    if-nez v6, :cond_0

    const-string v0, "Profiling not active"

    invoke-interface {v5, v7, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v5

    :cond_0
    iget-object v6, v0, Lio/sentry/react/g;->g:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v9, 0x0

    invoke-virtual {v6, v9}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/android/core/w;

    const-string v10, "Profile not deleted from:"

    if-eqz v6, :cond_1

    :try_start_0
    invoke-virtual {v6, v9, v8}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;

    move-result-object v6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_1
    move-object v6, v9

    :goto_0
    invoke-static {}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->disable()V

    const-string v11, "sampling-profiler-trace"

    const-string v12, ".cpuprofile"

    iget-object v13, v0, Lio/sentry/react/g;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v13}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v13

    invoke-static {v11, v12, v13}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;

    move-result-object v9

    if-eqz v4, :cond_2

    sget-object v4, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-array v11, v8, [Ljava/lang/Object;

    invoke-virtual {v2, v4, v3, v11}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :try_start_1
    invoke-virtual {v9}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;->dumpSampledTraceToFile(Ljava/lang/String;)V

    const-string v3, "profile"
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    new-instance v4, Ljava/io/BufferedReader;

    new-instance v11, Ljava/io/FileReader;

    invoke-direct {v11, v9}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v4, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    :try_start_3
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    :goto_1
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v12
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    if-eqz v12, :cond_3

    :try_start_4
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v12, 0xa

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v1, v0

    move-object/from16 v16, v9

    goto/16 :goto_7

    :cond_3
    :try_start_5
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    :try_start_6
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :try_start_7
    invoke-interface {v5, v3, v11}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    if-eqz v6, :cond_7

    :try_start_8
    iget-object v3, v6, Lio/sentry/android/core/v;->d:Ljava/util/Map;

    new-instance v4, Lcom/facebook/react/bridge/WritableNativeMap;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :try_start_9
    invoke-direct {v4}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    iget-object v6, v6, Lio/sentry/android/core/v;->c:Ljava/io/File;

    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v6

    iget-wide v11, v0, Lio/sentry/react/g;->o:J

    invoke-static {v6, v11, v12}, Lio/sentry/util/b;->r(Ljava/lang/String;J)[B

    move-result-object v6

    invoke-static {v6}, Lio/sentry/config/a;->p([B)Ljava/lang/String;

    move-result-object v6

    const-string v11, "sampled_profile"

    invoke-interface {v4, v11, v6}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "android_api_level"

    sget-object v11, Lio/sentry/react/g;->s:Lio/sentry/android/core/T;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :try_start_a
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :try_start_b
    invoke-interface {v4, v6, v11}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v6, "build_id"

    invoke-virtual {v0}, Lio/sentry/react/g;->a()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v6, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v3, :cond_6

    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    new-instance v11, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v11}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v12, "unit"

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lio/sentry/profilemeasurements/a;

    iget-object v13, v13, Lio/sentry/profilemeasurements/a;->b:Ljava/lang/String;

    invoke-interface {v11, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v12, Lcom/facebook/react/bridge/WritableNativeArray;

    invoke-direct {v12}, Lcom/facebook/react/bridge/WritableNativeArray;-><init>()V

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lio/sentry/profilemeasurements/a;

    iget-object v13, v13, Lio/sentry/profilemeasurements/a;->c:Ljava/util/Collection;

    if-eqz v13, :cond_4

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lio/sentry/profilemeasurements/a;

    iget-object v13, v13, Lio/sentry/profilemeasurements/a;->c:Ljava/util/Collection;

    invoke-interface {v13}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_4

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lio/sentry/profilemeasurements/b;

    new-instance v15, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v15}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    const-string v8, "elapsed_since_start_ns"

    iget-object v1, v14, Lio/sentry/profilemeasurements/b;->c:Ljava/lang/String;

    invoke-interface {v15, v8, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "value"
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    move-object/from16 v16, v9

    :try_start_c
    iget-wide v8, v14, Lio/sentry/profilemeasurements/b;->d:D

    invoke-interface {v15, v1, v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-interface {v12, v15}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    move-object/from16 v1, p0

    move-object/from16 v9, v16

    const/4 v8, 0x0

    goto :goto_3

    :catchall_2
    move-exception v0

    :goto_4
    move-object/from16 v9, v16

    goto/16 :goto_9

    :catchall_3
    move-exception v0

    move-object/from16 v16, v9

    goto/16 :goto_9

    :cond_4
    move-object/from16 v16, v9

    const-string v1, "values"

    invoke-interface {v11, v1, v12}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1, v11}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    move-object/from16 v1, p0

    move-object/from16 v9, v16

    const/4 v8, 0x0

    goto/16 :goto_2

    :cond_5
    move-object/from16 v16, v9

    const-string v1, "measurements"

    invoke-interface {v4, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_5

    :cond_6
    move-object/from16 v16, v9

    :goto_5
    const-string v0, "androidProfile"

    invoke-interface {v5, v0, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    goto :goto_6

    :catchall_4
    move-exception v0

    move-object/from16 v16, v9

    goto :goto_4

    :cond_7
    move-object/from16 v16, v9

    :goto_6
    :try_start_d
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_8

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    return-object v5

    :catchall_5
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_a

    :catchall_6
    move-exception v0

    move-object/from16 v16, v9

    move-object v1, v0

    :goto_7
    :try_start_e
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    goto :goto_8

    :catchall_7
    move-exception v0

    :try_start_f
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    :goto_9
    :try_start_10
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v7, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    if-eqz v9, :cond_8

    :try_start_11
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_8

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    goto :goto_a

    :catchall_8
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v1, v3}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_8
    :goto_a
    return-object v5

    :catchall_9
    move-exception v0

    if-eqz v9, :cond_9

    :try_start_12
    invoke-virtual {v9}, Ljava/io/File;->delete()Z

    move-result v1

    if-nez v1, :cond_9

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v1, v3, v5}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    goto :goto_b

    :catchall_a
    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v2, v1, v3, v4}, Lio/sentry/react/b;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_9
    :goto_b
    throw v0
.end method
