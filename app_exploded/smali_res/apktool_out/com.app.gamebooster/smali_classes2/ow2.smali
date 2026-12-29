.class public final Low2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/speedchecker/android/sdk/Public/VoIPCallResult;

.field public final synthetic b:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic c:LHw2;


# direct methods
.method public constructor <init>(LHw2;Lcom/speedchecker/android/sdk/Public/VoIPCallResult;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Low2;->c:LHw2;

    iput-object p2, p0, Low2;->a:Lcom/speedchecker/android/sdk/Public/VoIPCallResult;

    iput-object p3, p0, Low2;->b:Ljava/util/concurrent/CountDownLatch;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 26

    move-object/from16 v1, p0

    const-string v0, "VIA"

    const-string v2, "TO"

    const-string v3, "FROM"

    const-string v4, "|"

    const-string v5, "ERROR"

    const-string v6, "UL"

    const-string v7, "DL"

    iget-object v8, v1, Low2;->b:Ljava/util/concurrent/CountDownLatch;

    iget-object v9, v1, Low2;->a:Lcom/speedchecker/android/sdk/Public/VoIPCallResult;

    iget-object v10, v1, Low2;->c:LHw2;

    iget v11, v10, LHw2;->b:I

    iget-object v12, v10, LHw2;->j:Ljava/lang/String;

    iget-object v13, v10, LHw2;->h:Ljava/lang/String;

    iget-object v14, v10, LHw2;->i:Ljava/lang/String;

    iget-object v15, v10, LHw2;->a:Ljava/lang/String;

    const-string v1, "VoIPCallTask::SIP response #4: "

    move-object/from16 v16, v8

    const-string v8, "VoIPCallTask::SIP response #3: "

    move-object/from16 v17, v1

    const-string v1, "VoIPCallTask::SIP response #2: "

    move-object/from16 v18, v4

    const-string v4, "VoIPCallTask::SIP response #1: "

    move-object/from16 v19, v5

    :try_start_0
    invoke-static {v15}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v5

    move-object/from16 v20, v6

    new-instance v6, Ljava/net/DatagramSocket;

    invoke-direct {v6}, Ljava/net/DatagramSocket;-><init>()V

    move-object/from16 v21, v7

    move-object/from16 v22, v8

    iget-wide v7, v10, LHw2;->d:J

    long-to-int v7, v7

    invoke-virtual {v6, v7}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    move-wide/from16 v23, v7

    new-instance v7, Lmx2;

    const/4 v8, 0x0

    move-object/from16 v25, v15

    const/4 v15, 0x1

    invoke-direct {v7, v15, v8}, Lmx2;-><init>(II)V

    iget-object v8, v7, LA;->b:Ljava/lang/Object;

    check-cast v8, Ljava/util/HashMap;

    invoke-virtual {v8, v3, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v2, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v0, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, LA;->v0()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v5, v11, v7}, LHw2;->d(Ljava/net/DatagramSocket;Ljava/net/InetAddress;ILjava/lang/String;)V

    invoke-static {v6}, LHw2;->b(Ljava/net/DatagramSocket;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LLs2;->a(Ljava/lang/String;)Lmx2;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v7, :cond_6

    iget v4, v7, Lmx2;->d:I

    invoke-static {v15, v4}, LLz;->a(II)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-static {v6}, LHw2;->b(Ljava/net/DatagramSocket;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LLs2;->a(Ljava/lang/String;)Lmx2;

    move-result-object v4

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v4, :cond_5

    iget v1, v4, Lmx2;->d:I

    const/4 v4, 0x2

    invoke-static {v4, v1}, LLz;->a(II)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    sub-long v7, v7, v23

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v9, v1}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setCallSetupTime(Ljava/lang/Long;)V

    invoke-static {v6}, LHw2;->b(Ljava/net/DatagramSocket;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LLs2;->a(Ljava/lang/String;)Lmx2;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    move-object/from16 v7, v22

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v1, :cond_4

    iget v1, v1, Lmx2;->d:I

    const/4 v4, 0x3

    invoke-static {v4, v1}, LLz;->a(II)Z

    move-result v1

    if-eqz v1, :cond_4

    iget v1, v10, LHw2;->k:I

    add-int/2addr v1, v15

    iput v1, v10, LHw2;->k:I

    iget-wide v7, v10, LHw2;->g:J

    iget-object v1, v10, LHw2;->m:Lcom/speedchecker/android/sdk/Public/PayloadType;

    move/from16 v22, v15

    move-object/from16 v15, v25

    invoke-static {v10, v7, v8, v1, v15}, LHw2;->c(LHw2;JLcom/speedchecker/android/sdk/Public/PayloadType;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v1

    move-object/from16 v7, v21

    invoke-virtual {v1, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-virtual {v1, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/speedchecker/android/sdk/Public/RtpResult;

    invoke-virtual {v9, v7}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setDownloadRtpResult(Lcom/speedchecker/android/sdk/Public/RtpResult;)V

    :cond_0
    move-object/from16 v7, v20

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :catch_0
    move-exception v0

    move-object/from16 v1, v18

    goto/16 :goto_2

    :goto_0
    invoke-virtual {v1, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-virtual {v1, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/speedchecker/android/sdk/Public/RtpResult;

    invoke-virtual {v9, v7}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setUploadRtpResult(Lcom/speedchecker/android/sdk/Public/RtpResult;)V

    :cond_1
    move-object/from16 v7, v19

    invoke-virtual {v1, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v1, v18

    :try_start_1
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->appendErrorMessages(Ljava/lang/String;)V

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_2
    move-object/from16 v1, v18

    :goto_1
    new-instance v7, Lmx2;

    const/4 v8, 0x0

    invoke-direct {v7, v4, v8}, Lmx2;-><init>(II)V

    iget-object v8, v7, LA;->b:Ljava/lang/Object;

    check-cast v8, Ljava/util/HashMap;

    invoke-virtual {v8, v3, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v2, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v0, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, LA;->v0()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v5, v11, v0}, LHw2;->d(Ljava/net/DatagramSocket;Ljava/net/InetAddress;ILjava/lang/String;)V

    invoke-static {v6}, LHw2;->b(Ljava/net/DatagramSocket;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LLs2;->a(Ljava/lang/String;)Lmx2;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v17

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v0, :cond_3

    iget v0, v0, Lmx2;->d:I

    invoke-static {v4, v0}, LLz;->a(II)Z

    move-result v0

    if-eqz v0, :cond_3

    iget v0, v10, LHw2;->l:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v10, LHw2;->l:I

    sget-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->OK:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-virtual {v9, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setResultState(Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :cond_3
    :try_start_2
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "responseOk == null OR not Ok"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    move-object/from16 v1, v18

    new-instance v0, Ljava/lang/Exception;

    const-string v2, "responseOkBeforeCall == null OR not OkBeforeCall"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    move-object/from16 v1, v18

    new-instance v0, Ljava/lang/Exception;

    const-string v2, "responseRinging == null OR not Ringing"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    move-object/from16 v1, v18

    new-instance v0, Ljava/lang/Exception;

    const-string v2, "responseTrying == null OR not Trying"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    :try_start_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v9, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->appendErrorMessages(Ljava/lang/String;)V

    sget-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->ERROR:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-virtual {v9, v0}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->setResultState(Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :goto_3
    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    throw v0
.end method
