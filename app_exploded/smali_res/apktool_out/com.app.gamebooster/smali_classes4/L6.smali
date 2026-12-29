.class public final LL6;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LL6;->a:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LL6;->a:I

    iput-object p1, p0, LL6;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/os/Looper;I)V
    .locals 0

    .line 3
    iput p3, p0, LL6;->a:I

    iput-object p1, p0, LL6;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget v0, v1, LL6;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Lsy2;

    iget v3, v2, Landroid/os/Message;->what:I

    iget-object v2, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "SpeedTestState.TEST_INTERRUPTED -> "

    const-string v5, "SpeedTestState.FETCH_SERVER_ERROR -> "

    const-string v6, "SpeedTestState.TEST_FATAL_ERROR -> "

    const-string v7, "SpeedTestState.TEST_WARNING -> "

    :try_start_0
    iget-object v8, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    if-nez v8, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/16 v11, 0x64

    const/4 v12, 0x2

    packed-switch v3, :pswitch_data_1

    goto/16 :goto_3

    :pswitch_0
    invoke-virtual {v7, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v8}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onTestWarning(Ljava/lang/String;)V

    goto/16 :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :pswitch_1
    invoke-virtual {v6, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v8}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onTestFatalError(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_2
    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onFindingBestServerStarted()V

    goto/16 :goto_3

    :pswitch_3
    invoke-virtual {v5, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onFetchServerFailed(Ljava/lang/Integer;)V

    goto/16 :goto_3

    :pswitch_4
    check-cast v2, [Ljava/lang/Double;

    aget-object v3, v2, v10

    invoke-virtual {v3}, Ljava/lang/Double;->intValue()I

    move-result v3

    aget-object v4, v2, v9

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-static {v12, v4, v5}, LSw2;->a(ID)D

    move-result-wide v15

    if-le v3, v11, :cond_1

    move v14, v11

    goto :goto_0

    :cond_1
    move v14, v3

    :goto_0
    aget-object v2, v2, v12

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v17

    iget-object v13, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface/range {v13 .. v18}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onUploadTestProgress(IDD)V

    goto/16 :goto_3

    :pswitch_5
    check-cast v2, [Ljava/lang/Double;

    aget-object v3, v2, v10

    invoke-virtual {v3}, Ljava/lang/Double;->intValue()I

    move-result v3

    aget-object v4, v2, v9

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-static {v12, v4, v5}, LSw2;->a(ID)D

    move-result-wide v15

    if-le v3, v11, :cond_2

    move v14, v11

    goto :goto_1

    :cond_2
    move v14, v3

    :goto_1
    aget-object v2, v2, v12

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v17

    iget-object v13, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface/range {v13 .. v18}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onDownloadTestProgress(IDD)V

    goto :goto_3

    :pswitch_6
    invoke-virtual {v4, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v8}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onTestInterrupted(Ljava/lang/String;)V

    goto :goto_3

    :pswitch_7
    check-cast v2, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onTestFinished(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;)V

    goto :goto_3

    :pswitch_8
    invoke-static {v8}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v2, v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onUploadTestFinished(D)V

    goto :goto_3

    :pswitch_9
    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onUploadTestStarted()V

    goto :goto_3

    :pswitch_a
    invoke-static {v8}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0, v2, v3}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onDownloadTestFinished(D)V

    goto :goto_3

    :pswitch_b
    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onDownloadTestStarted()V

    goto :goto_3

    :pswitch_c
    check-cast v2, [Ljava/lang/Integer;

    aget-object v3, v2, v10

    aget-object v2, v2, v9

    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v0, v3, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onPingFinished(II)V

    goto :goto_3

    :pswitch_d
    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onPingStarted()V

    goto :goto_3

    :pswitch_e
    iget-object v0, v0, Lsy2;->j:Lcom/speedchecker/android/sdk/Public/SpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener;->onTestStarted()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :goto_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_3
    return-void

    :pswitch_f
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Lrx2;

    iget v3, v2, Landroid/os/Message;->what:I

    iget-object v2, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "WifiSpeedTestState.TEST_FINISHED -> "

    const-string v5, "WifiSpeedTestState.TEST_INTERRUPTED -> "

    const-string v6, "WifiSpeedTestState.TEST_FATAL_ERROR -> "

    const-string v7, "WifiSpeedTestState.PING_FINISHED -> "

    const-string v8, "WifiSpeedTestState.TEST_WARNING -> "

    :try_start_1
    iget-object v9, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    if-nez v9, :cond_3

    goto/16 :goto_6

    :cond_3
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    packed-switch v3, :pswitch_data_2

    goto/16 :goto_6

    :pswitch_10
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v4, v2

    check-cast v4, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    check-cast v2, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestWarning(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V

    goto/16 :goto_6

    :catchall_1
    move-exception v0

    goto/16 :goto_5

    :pswitch_11
    invoke-virtual {v7, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    instance-of v3, v2, Ljava/lang/Integer;

    if-nez v3, :cond_4

    goto/16 :goto_6

    :cond_4
    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onPingFinished(I)V

    goto/16 :goto_6

    :pswitch_12
    const-string v2, "WifiSpeedTestState.PING_STARTED"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onPingStarted()V

    goto/16 :goto_6

    :pswitch_13
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v4, v2

    check-cast v4, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    check-cast v2, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestFatalError(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V

    goto/16 :goto_6

    :pswitch_14
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v4, v2

    check-cast v4, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    check-cast v2, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestInterrupted(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;)V

    goto :goto_6

    :pswitch_15
    check-cast v2, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    invoke-interface {v0, v2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestFinished(Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;)V

    goto :goto_6

    :pswitch_16
    instance-of v3, v2, [Ljava/lang/Double;

    if-eqz v3, :cond_6

    check-cast v2, [Ljava/lang/Double;

    const/4 v3, 0x1

    aget-object v3, v2, v3

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    const/4 v5, 0x2

    invoke-static {v5, v3, v4}, LSw2;->a(ID)D

    move-result-wide v8

    const/4 v3, 0x0

    aget-object v3, v2, v3

    invoke-virtual {v3}, Ljava/lang/Double;->intValue()I

    move-result v3

    aget-object v2, v2, v5

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    const/16 v2, 0x64

    if-le v3, v2, :cond_5

    move v7, v2

    goto :goto_4

    :cond_5
    move v7, v3

    :goto_4
    iget-object v6, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    invoke-interface/range {v6 .. v11}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestProgress(IDD)V

    goto :goto_6

    :pswitch_17
    const-string v2, "WifiSpeedTestState.TEST_STARTED"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Lrx2;->u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

    invoke-interface {v0}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;->onTestStarted()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :goto_5
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_6
    :goto_6
    return-void

    :pswitch_18
    iget v0, v2, Landroid/os/Message;->what:I

    if-eqz v0, :cond_f

    const/4 v3, 0x1

    if-eq v0, v3, :cond_8

    const/4 v2, 0x2

    if-eq v0, v2, :cond_7

    goto/16 :goto_c

    :cond_7
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Lux2;

    invoke-virtual {v0}, Lux2;->c()V

    goto/16 :goto_c

    :cond_8
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lux2;

    iget v2, v2, Landroid/os/Message;->arg1:I

    const/4 v5, 0x0

    :try_start_2
    iget-object v0, v4, Lux2;->j:Ljava/lang/Thread;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :goto_7
    iget-object v0, v4, Lux2;->j:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v6, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-eq v0, v6, :cond_9

    iget-object v0, v4, Lux2;->j:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v6, 0x32

    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V

    goto :goto_7

    :catch_0
    move-exception v0

    goto :goto_8

    :cond_9
    iput-object v5, v4, Lux2;->j:Ljava/lang/Thread;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_9

    :goto_8
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_a
    :goto_9
    if-ne v2, v3, :cond_d

    :try_start_3
    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v0

    iget-object v2, v0, LTz2;->a:Ljava/lang/Thread;

    if-eqz v2, :cond_b

    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    iput-object v5, v0, LTz2;->a:Ljava/lang/Thread;

    :cond_b
    iget-object v2, v0, LTz2;->b:Ljava/lang/Thread;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    iput-object v5, v0, LTz2;->b:Ljava/lang/Thread;

    :cond_c
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    iput-wide v2, v0, LTz2;->f:D

    iput-wide v2, v0, LTz2;->g:D
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_a

    :catch_1
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_d
    :goto_a
    iget-object v0, v4, Lux2;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPw2;

    invoke-interface {v2}, LPw2;->c()V

    goto :goto_b

    :cond_e
    const-wide/16 v2, 0x64

    invoke-static {v2, v3}, LSw2;->m(J)V

    invoke-virtual {v4}, Lux2;->c()V

    goto/16 :goto_c

    :cond_f
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Lux2;

    iget-object v2, v0, Lux2;->e:Landroid/location/Location;

    if-nez v2, :cond_10

    iget-object v2, v0, Lux2;->c:Landroid/content/Context;

    invoke-static {v2}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v2

    invoke-virtual {v2}, LSx2;->b()Landroid/location/Location;

    move-result-object v2

    iput-object v2, v0, Lux2;->e:Landroid/location/Location;

    invoke-static {v2}, LSx2;->a(Landroid/location/Location;)J

    move-result-wide v2

    iput-wide v2, v0, Lux2;->f:J

    :cond_10
    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v2

    iget-object v3, v0, Lux2;->c:Landroid/content/Context;

    iget-object v4, v0, Lux2;->e:Landroid/location/Location;

    iput-object v3, v2, LTz2;->d:Landroid/content/Context;

    iput-object v4, v2, LTz2;->e:Landroid/location/Location;

    iget-object v3, v2, LTz2;->a:Ljava/lang/Thread;

    if-eqz v3, :cond_11

    invoke-virtual {v3}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v3

    sget-object v4, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v3, v4, :cond_12

    :cond_11
    new-instance v3, Ljava/lang/Thread;

    new-instance v4, LRz2;

    const/4 v5, 0x1

    invoke-direct {v4, v2, v5}, LRz2;-><init>(LTz2;I)V

    invoke-direct {v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v3, v2, LTz2;->a:Ljava/lang/Thread;

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    :cond_12
    iget-object v3, v2, LTz2;->b:Ljava/lang/Thread;

    if-eqz v3, :cond_13

    invoke-virtual {v3}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v3

    sget-object v4, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v3, v4, :cond_14

    :cond_13
    new-instance v3, Ljava/lang/Thread;

    new-instance v4, LRz2;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5}, LRz2;-><init>(LTz2;I)V

    invoke-direct {v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v3, v2, LTz2;->b:Ljava/lang/Thread;

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    :cond_14
    iget-object v2, v0, Lux2;->j:Ljava/lang/Thread;

    if-eqz v2, :cond_15

    invoke-virtual {v2}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v2

    sget-object v3, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-eq v2, v3, :cond_15

    const-string v0, "MainHandlerThread::startWorkerThread(): Worker thread already in ACTIVE mode"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_c

    :cond_15
    const-string v2, "state"

    const-string v3, "MHT_IN_PROGRESS"

    invoke-static {v2, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    iget-object v3, v0, Lux2;->c:Landroid/content/Context;

    invoke-static {v3, v2}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    new-instance v2, Ljava/lang/Thread;

    new-instance v3, LZn2;

    const/16 v4, 0xa

    invoke-direct {v3, v0, v4}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v2, v0, Lux2;->j:Ljava/lang/Thread;

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    :goto_c
    return-void

    :pswitch_19
    iget v0, v2, Landroid/os/Message;->what:I

    const/4 v3, 0x3

    if-ne v0, v3, :cond_16

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "PassiveWorker:: COUNTER -> "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v2, Landroid/os/Message;->arg1:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_d

    :cond_16
    const/4 v2, 0x4

    if-ne v0, v2, :cond_17

    const-string v0, "PassiveWorker:: SERVICE IS_ALIVE..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    const/4 v2, 0x1

    iput-boolean v2, v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->e:Z

    :cond_17
    :goto_d
    return-void

    :pswitch_1a
    const-string v0, " | "

    iget-object v3, v1, LL6;->b:Ljava/lang/Object;

    check-cast v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;

    const-string v4, "IncomingHandler::MSG_REGISTER_CLIENT: locationStr -> "

    const-string v5, "IncomingHandler::MSG_REGISTER_CLIENT: uniqueID -> "

    const-string v6, "IncomingHandler::MSG_REGISTER_CLIENT: customerID -> "

    const-string v7, "IncomingHandler::MSG_REGISTER_CLIENT: customerTag -> "

    iget v8, v2, Landroid/os/Message;->what:I

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eq v8, v10, :cond_1c

    const/4 v4, 0x2

    if-eq v8, v4, :cond_1b

    const/4 v5, 0x4

    if-eq v8, v5, :cond_1a

    const/4 v5, 0x5

    if-eq v8, v5, :cond_19

    const/4 v4, 0x6

    if-eq v8, v4, :cond_18

    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    goto/16 :goto_15

    :cond_18
    const-string v4, "IncomingHandler::MSG_CHANGE_SERVICE_LIVING_TIME"

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v2, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    const-string v4, "serviceLivingTime"

    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "IncomingHandler::MSG_CHANGE_SERVICE_LIVING_TIME: newServiceLivingTime -> "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v6, 0x0

    cmp-long v2, v4, v6

    if-lez v2, :cond_21

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "IncomingHandler::MSG_CHANGE_SERVICE_LIVING_TIME: time BEFORE -> "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-wide v6, v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->o:J

    add-long/2addr v6, v4

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    sput-object v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    iget-wide v2, v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->o:J

    add-long/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    sput-object v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "IncomingHandler::MSG_CHANGE_SERVICE_LIVING_TIME: time AFTER -> "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->A:Ljava/lang/Long;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->B:Ljava/lang/Long;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_15

    :cond_19
    const-string v0, "IncomingHandler::MSG_FORCE_SAVE_DATA"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    if-eqz v0, :cond_21

    new-instance v2, Landroid/os/Message;

    invoke-direct {v2}, Landroid/os/Message;-><init>()V

    iput v4, v2, Landroid/os/Message;->what:I

    iget-object v0, v0, Lux2;->a:LL6;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto/16 :goto_15

    :cond_1a
    :try_start_4
    iget-object v0, v2, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    invoke-static {v9, v5, v10, v10}, Landroid/os/Message;->obtain(Landroid/os/Handler;III)Landroid/os/Message;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto/16 :goto_15

    :catch_2
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto/16 :goto_15

    :cond_1b
    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    iget-object v2, v2, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto/16 :goto_15

    :cond_1c
    :try_start_5
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    const-string v8, "customerTag"

    invoke-virtual {v0, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v8, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v8, Landroid/os/Bundle;

    const-string v10, "customerID"

    invoke-virtual {v8, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v10, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v10, Landroid/os/Bundle;

    const-string v11, "uniqueID"

    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v11, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v11, Landroid/os/Bundle;

    const-string v12, "locationStr"

    invoke-virtual {v11, v12}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v4, v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    if-eqz v4, :cond_1d

    iput-object v10, v4, Lux2;->g:Ljava/lang/String;

    iput-object v0, v4, Lux2;->h:Ljava/lang/String;

    iput-object v8, v4, Lux2;->i:Ljava/lang/String;

    goto :goto_e

    :catch_3
    move-exception v0

    goto :goto_10

    :cond_1d
    :goto_e
    if-eqz v11, :cond_1f

    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    if-nez v0, :cond_1f

    :try_start_6
    new-instance v0, LTi0;

    invoke-direct {v0}, LTi0;-><init>()V

    const-class v4, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v0, v11, v4}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v9
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4

    goto :goto_f

    :catch_4
    move-exception v0

    :try_start_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_f
    if-eqz v9, :cond_1f

    iget-object v0, v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->g:Lsr2;

    if-eqz v0, :cond_1e

    invoke-virtual {v0, v9}, Lsr2;->n(Landroid/location/Location;)V

    const-string v0, "IncomingHandler::MSG_REGISTER_CLIENT: Valid locationListener"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_11

    :cond_1e
    const-string v0, "@ IncomingHandler::MSG_REGISTER_CLIENT: INVALID locationListener!!!"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    goto :goto_11

    :goto_10
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1f
    :goto_11
    :try_start_8
    iget-object v0, v2, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    if-eqz v0, :cond_20

    sget-object v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :catch_5
    move-exception v0

    goto :goto_14

    :cond_20
    :goto_12
    sget-object v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->E:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Messenger;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    goto :goto_13

    :goto_14
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_21
    :goto_15
    return-void

    :pswitch_1b
    iget v0, v2, Landroid/os/Message;->what:I

    const/4 v3, 0x1

    if-eq v0, v3, :cond_22

    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    goto :goto_16

    :cond_22
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;

    invoke-virtual {v0}, Landroidx/localbroadcastmanager/content/LocalBroadcastManager;->executePendingBroadcasts()V

    :goto_16
    return-void

    :pswitch_1c
    iget-object v0, v1, LL6;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LSi;

    iget v0, v2, Landroid/os/Message;->what:I

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v0, v4, :cond_2c

    const/4 v4, 0x2

    if-eq v0, v4, :cond_29

    const/4 v4, 0x3

    if-eq v0, v4, :cond_28

    const/4 v4, 0x4

    if-eq v0, v4, :cond_25

    iget-object v0, v3, LSi;->d:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v4, Ljava/lang/IllegalStateException;

    iget v2, v2, Landroid/os/Message;->what:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :cond_23
    invoke-virtual {v0, v5, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24

    goto/16 :goto_19

    :cond_24
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_23

    goto/16 :goto_19

    :cond_25
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    :try_start_9
    iget-object v2, v3, LSi;->a:Landroid/media/MediaCodec;

    invoke-virtual {v2, v0}, Landroid/media/MediaCodec;->setParameters(Landroid/os/Bundle;)V
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_6

    goto/16 :goto_19

    :catch_6
    move-exception v0

    iget-object v2, v3, LSi;->d:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_26
    invoke-virtual {v2, v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_27

    goto :goto_19

    :cond_27
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_26

    goto :goto_19

    :cond_28
    iget-object v0, v3, LSi;->e:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    goto :goto_19

    :cond_29
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LRi;

    iget v7, v4, LRi;->a:I

    iget-object v9, v4, LRi;->c:Landroid/media/MediaCodec$CryptoInfo;

    iget-wide v10, v4, LRi;->d:J

    iget v12, v4, LRi;->e:I

    :try_start_a
    sget-object v2, LSi;->h:Ljava/lang/Object;

    monitor-enter v2
    :try_end_a
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_7

    :try_start_b
    iget-object v6, v3, LSi;->a:Landroid/media/MediaCodec;

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, Landroid/media/MediaCodec;->queueSecureInputBuffer(IILandroid/media/MediaCodec$CryptoInfo;JI)V

    monitor-exit v2

    goto :goto_17

    :catchall_2
    move-exception v0

    monitor-exit v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :try_start_c
    throw v0
    :try_end_c
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_7

    :catch_7
    move-exception v0

    iget-object v6, v3, LSi;->d:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_2a
    invoke-virtual {v6, v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2b

    goto :goto_17

    :cond_2b
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2a

    :goto_17
    move-object v5, v4

    goto :goto_19

    :cond_2c
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LRi;

    iget v7, v4, LRi;->a:I

    iget v9, v4, LRi;->b:I

    iget-wide v10, v4, LRi;->d:J

    iget v12, v4, LRi;->e:I

    :try_start_d
    iget-object v6, v3, LSi;->a:Landroid/media/MediaCodec;

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V
    :try_end_d
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_8

    goto :goto_18

    :catch_8
    move-exception v0

    iget-object v3, v3, LSi;->d:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_2d
    invoke-virtual {v3, v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2e

    goto :goto_18

    :cond_2e
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2d

    :goto_18
    goto :goto_17

    :goto_19
    if-eqz v5, :cond_2f

    sget-object v2, LSi;->g:Ljava/util/ArrayDeque;

    monitor-enter v2

    :try_start_e
    invoke-virtual {v2, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    monitor-exit v2

    goto :goto_1a

    :catchall_3
    move-exception v0

    monitor-exit v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    throw v0

    :cond_2f
    :goto_1a
    return-void

    :pswitch_1d
    iget v0, v2, Landroid/os/Message;->what:I

    const/4 v3, -0x3

    if-eq v0, v3, :cond_31

    const/4 v3, -0x2

    if-eq v0, v3, :cond_31

    const/4 v3, -0x1

    if-eq v0, v3, :cond_31

    const/4 v3, 0x1

    if-eq v0, v3, :cond_30

    goto :goto_1b

    :cond_30
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/content/DialogInterface;

    invoke-interface {v0}, Landroid/content/DialogInterface;->dismiss()V

    goto :goto_1b

    :cond_31
    iget-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/content/DialogInterface$OnClickListener;

    iget-object v3, v1, LL6;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/DialogInterface;

    iget v2, v2, Landroid/os/Message;->what:I

    invoke-interface {v0, v3, v2}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    :goto_1b
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_f
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch
.end method
