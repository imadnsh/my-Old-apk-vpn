.class public final Lx4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/media3/ui/AspectRatioFrameLayout;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lx4;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx4;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lx4;->a:I

    iput-object p1, p0, Lx4;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lx4;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ZLcom/adjust/sdk/ActivityHandler;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lx4;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lx4;->c:Ljava/lang/Object;

    iput-boolean p1, p0, Lx4;->b:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 32

    move-object/from16 v1, p0

    iget v0, v1, Lx4;->a:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, v1, Lx4;->c:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v4, Lio/sentry/android/replay/ReplayIntegration;

    iget-object v0, v4, Lio/sentry/android/replay/ReplayIntegration;->i:Lv42;

    iget-object v5, v4, Lio/sentry/android/replay/ReplayIntegration;->k:Lv42;

    iget-object v6, v4, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    iget-object v7, v4, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v8

    if-nez v8, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-boolean v8, v1, Lx4;->b:Z

    if-eqz v8, :cond_f

    invoke-virtual {v4, v3}, Lio/sentry/android/replay/ReplayIntegration;->m0(Z)V

    iget-object v8, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const-string v9, "options"

    const/4 v10, 0x0

    if-eqz v8, :cond_e

    invoke-virtual {v8}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v8

    iget-object v8, v8, Lio/sentry/Y2;->f:Ljava/lang/Double;

    invoke-virtual {v4, v8}, Lio/sentry/android/replay/ReplayIntegration;->k0(Ljava/lang/Double;)Z

    move-result v8

    if-nez v8, :cond_4

    iget-object v11, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v11, :cond_3

    invoke-virtual {v11}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v11

    iget-object v11, v11, Lio/sentry/Y2;->g:Ljava/lang/Double;

    if-eqz v11, :cond_1

    invoke-virtual {v11}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v11

    const-wide/16 v13, 0x0

    cmpl-double v11, v11, v13

    if-lez v11, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v5, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified"

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v3, v5, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_3
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_4
    :goto_0
    iget-object v11, v4, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v7

    if-nez v7, :cond_5

    goto/16 :goto_2

    :cond_5
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/android/replay/m;

    iget-object v12, v7, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v13, Lio/sentry/android/replay/t;->STARTED:Lio/sentry/android/replay/t;

    invoke-static {v12, v13}, Lio/sentry/config/a;->G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z

    move-result v12

    if-nez v12, :cond_7

    iget-object v0, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Session replay is already being recorded, not starting a new one"

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v3, v5, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_6
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_7
    if-eqz v8, :cond_9

    new-instance v14, Lio/sentry/android/replay/capture/m;

    iget-object v15, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v15, :cond_8

    iget-object v8, v4, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    iget-object v9, v4, Lio/sentry/android/replay/ReplayIntegration;->b:Lio/sentry/transport/d;

    invoke-virtual {v6}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v18, v6

    check-cast v18, Lio/sentry/android/replay/util/e;

    invoke-virtual {v5}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v19, v5

    check-cast v19, Lio/sentry/android/replay/util/e;

    move-object/from16 v16, v8

    move-object/from16 v17, v9

    invoke-direct/range {v14 .. v19}, Lio/sentry/android/replay/capture/m;-><init>(Lio/sentry/U2;Lio/sentry/h0;Lio/sentry/transport/f;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V

    goto :goto_1

    :cond_8
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_9
    new-instance v15, Lio/sentry/android/replay/capture/e;

    iget-object v8, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v8, :cond_d

    iget-object v9, v4, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    iget-object v12, v4, Lio/sentry/android/replay/ReplayIntegration;->b:Lio/sentry/transport/d;

    invoke-virtual {v6}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v19, v6

    check-cast v19, Lio/sentry/android/replay/util/e;

    invoke-virtual {v5}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v20, v5

    check-cast v20, Lio/sentry/android/replay/util/e;

    move-object/from16 v16, v8

    move-object/from16 v17, v9

    move-object/from16 v18, v12

    invoke-direct/range {v15 .. v20}, Lio/sentry/android/replay/capture/e;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/M1;Lio/sentry/transport/d;Lio/sentry/android/replay/util/e;Lio/sentry/android/replay/util/e;)V

    move-object v14, v15

    :goto_1
    iget-object v5, v4, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v5, :cond_a

    iget-object v5, v5, Lio/sentry/android/replay/E;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    :cond_a
    new-instance v3, Lio/sentry/protocol/w;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v14, v2, v3, v10}, Lio/sentry/android/replay/capture/k;->f(ILio/sentry/protocol/w;Lio/sentry/V2;)V

    invoke-virtual {v14}, Lio/sentry/android/replay/capture/c;->h()Lio/sentry/protocol/w;

    move-result-object v2

    move-object/from16 v16, v13

    new-instance v13, Lio/sentry/android/replay/m;

    iget-wide v5, v7, Lio/sentry/android/replay/m;->a:J

    const-wide/16 v7, 0x1

    add-long/2addr v5, v7

    if-nez v2, :cond_b

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    :cond_b
    move-object/from16 v17, v2

    invoke-static/range {v17 .. v17}, Lbz0;->n(Ljava/lang/Object;)V

    move-object/from16 v18, v14

    move-wide v14, v5

    invoke-direct/range {v13 .. v18}, Lio/sentry/android/replay/m;-><init>(JLio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;)V

    invoke-virtual {v11, v13}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v2, v4, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v2, :cond_c

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/replay/v;

    iget-object v2, v2, Lio/sentry/android/replay/v;->c:Lio/sentry/android/core/G;

    iget-object v3, v4, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    const-string v5, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener"

    invoke-static {v3, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Lio/sentry/android/core/G;->add(Ljava/lang/Object;)Z

    :cond_c
    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/v;

    iget-object v0, v0, Lio/sentry/android/replay/v;->c:Lio/sentry/android/core/G;

    iget-object v2, v4, Lio/sentry/android/replay/ReplayIntegration;->g:Lio/sentry/android/replay/gestures/b;

    invoke-virtual {v0, v2}, Lio/sentry/android/core/G;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_d
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_e
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_f
    :goto_2
    invoke-static {v4}, Lio/sentry/android/replay/ReplayIntegration;->M(Lio/sentry/android/replay/ReplayIntegration;)V

    :goto_3
    return-void

    :pswitch_0
    iget-boolean v0, v1, Lx4;->b:Z

    check-cast v4, Lrx2;

    :try_start_0
    iput-boolean v3, v4, Lrx2;->q:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget v5, v4, Lrx2;->s:I

    mul-int/lit16 v5, v5, 0x3e8

    int-to-long v5, v5

    add-long/2addr v2, v5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v7, 0x9

    const-string v8, "\\s{2,}"

    const-string v9, "/proc/net/dev"

    const-string v10, " "

    const-string v11, "wlan0"

    if-eqz v0, :cond_12

    :try_start_1
    new-instance v12, Ljava/io/BufferedReader;

    new-instance v13, Ljava/io/FileReader;

    new-instance v14, Ljava/io/File;

    invoke-direct {v14, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v13, v14}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v12, v13}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :cond_10
    invoke-virtual {v12}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_11

    invoke-virtual {v13}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_10

    goto :goto_4

    :catch_0
    move-exception v0

    goto/16 :goto_9

    :catch_1
    move-exception v0

    goto/16 :goto_a

    :cond_11
    :goto_4
    if-eqz v13, :cond_12

    invoke-virtual {v13, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_12

    invoke-virtual {v13, v8, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    aget-object v12, v12, v7

    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v12

    goto :goto_5

    :cond_12
    const-wide/16 v12, 0x0

    :goto_5
    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v14

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v16

    add-long v14, v14, v16

    move/from16 v16, v7

    :goto_6
    iget-boolean v7, v4, Lrx2;->q:Z

    if-eqz v7, :cond_17

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    cmp-long v7, v17, v2

    if-gez v7, :cond_17

    const-wide/16 v17, 0x1f4

    invoke-static/range {v17 .. v18}, Ljava/lang/Thread;->sleep(J)V

    move-wide/from16 v17, v2

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const-string v7, " | speed: "

    move/from16 v19, v0

    const-string v0, " | bytes: "

    const-wide/high16 v20, 0x4020000000000000L    # 8.0

    if-eqz v19, :cond_16

    move-wide/from16 v22, v5

    :try_start_2
    new-instance v5, Ljava/io/BufferedReader;

    new-instance v6, Ljava/io/FileReader;

    move-wide/from16 v24, v12

    new-instance v12, Ljava/io/File;

    invoke-direct {v12, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v6, v12}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v5, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :cond_13
    invoke-virtual {v5}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_14

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_13

    :cond_14
    if-eqz v6, :cond_15

    invoke-virtual {v6, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-virtual {v6, v8, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    aget-object v5, v5, v16

    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    sub-long v12, v5, v24

    move-wide/from16 v26, v5

    long-to-double v5, v12

    mul-double v24, v5, v20

    move-wide/from16 v28, v5

    sub-long v5, v2, v22

    long-to-double v5, v5

    div-double v5, v24, v5

    move-object/from16 v30, v8

    iget-object v8, v4, Lrx2;->j:Ljava/util/ArrayList;

    move-object/from16 v31, v9

    invoke-static/range {v28 .. v29}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    move-object/from16 v28, v10

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    filled-new-array {v9, v10}, [Ljava/lang/Double;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "DUMP sample -> time: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-wide/from16 v12, v26

    goto :goto_8

    :cond_15
    move-object/from16 v30, v8

    move-object/from16 v31, v9

    move-object/from16 v28, v10

    goto :goto_7

    :cond_16
    move-wide/from16 v22, v5

    move-object/from16 v30, v8

    move-object/from16 v31, v9

    move-object/from16 v28, v10

    move-wide/from16 v24, v12

    :goto_7
    move-wide/from16 v12, v24

    :goto_8
    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v5

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v8

    add-long/2addr v5, v8

    sub-long v8, v5, v14

    long-to-double v14, v8

    mul-double v20, v20, v14

    move-wide/from16 v24, v5

    sub-long v5, v2, v22

    long-to-double v5, v5

    div-double v5, v20, v5

    iget-object v10, v4, Lrx2;->k:Ljava/util/ArrayList;

    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v14

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    filled-new-array {v14, v15}, [Ljava/lang/Double;

    move-result-object v14

    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "TrafficStat sample -> time: "

    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    move-wide v5, v2

    move-wide/from16 v2, v17

    move/from16 v0, v19

    move-wide/from16 v14, v24

    move-object/from16 v10, v28

    move-object/from16 v8, v30

    move-object/from16 v9, v31

    goto/16 :goto_6

    :goto_9
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_b

    :goto_a
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_17
    :goto_b
    return-void

    :pswitch_1
    check-cast v4, LW4;

    iget-boolean v0, v1, Lx4;->b:Z

    invoke-static {}, Lfl2;->a()V

    iget-object v2, v4, LW4;->b:Ljava/lang/Object;

    check-cast v2, Lne0;

    iget-boolean v3, v2, Lne0;->a:Z

    iput-boolean v0, v2, Lne0;->a:Z

    if-eq v3, v0, :cond_18

    iget-object v2, v2, Lne0;->b:Ljava/lang/Object;

    check-cast v2, LhV1;

    invoke-virtual {v2, v0}, LhV1;->a(Z)V

    :cond_18
    return-void

    :pswitch_2
    iput-boolean v2, v1, Lx4;->b:Z

    check-cast v4, Landroidx/media3/ui/AspectRatioFrameLayout;

    sget v0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    :pswitch_3
    check-cast v4, Lcom/adjust/sdk/ActivityHandler;

    iget-boolean v0, v1, Lx4;->b:Z

    invoke-static {v0, v4}, Lcom/adjust/sdk/ActivityHandler;->t0(ZLcom/adjust/sdk/ActivityHandler;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
