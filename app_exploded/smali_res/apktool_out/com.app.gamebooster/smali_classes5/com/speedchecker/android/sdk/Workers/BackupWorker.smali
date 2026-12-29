.class public Lcom/speedchecker/android/sdk/Workers/BackupWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    const/16 p2, 0x64

    iput p2, p0, Lcom/speedchecker/android/sdk/Workers/BackupWorker;->a:I

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final doWork()LAP0;
    .locals 13

    :try_start_0
    const-string v0, "BackupWorker - STARTED"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, LLz2;->g:LLz2;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "IS_FORCE_KEY"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LsJ;->b(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->j:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "! BackupWorker: isConnectedWifi == false"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    :goto_0
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/32 v4, 0x240c8400

    :try_start_1
    invoke-virtual {v0}, LXx2;->d()Ljava/util/ArrayList;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v4

    invoke-virtual {v0, v6, v7}, LXx2;->l(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v0}, LXx2;->d()Ljava/util/ArrayList;

    move-result-object v1
    :try_end_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_1

    :catch_1
    :try_start_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    const-wide/32 v8, 0xf731400

    sub-long/2addr v6, v8

    invoke-virtual {v0, v6, v7}, LXx2;->l(J)V

    invoke-virtual {v0}, LXx2;->d()Ljava/util/ArrayList;

    move-result-object v1

    :goto_1
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const-string v7, "===== DATA FROM DB ======"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LGw2;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v9, v7, LGw2;->b:J

    invoke-virtual {v8, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v9, "|"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v9, v7, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-wide v10, v7, LGw2;->b:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    sub-long/2addr v8, v10

    cmp-long v8, v8, v4

    const-string v9, "logPassive"

    const-string v10, "logS"

    const-string v11, "logC"

    if-lez v8, :cond_7

    :try_start_5
    const-string v8, "Removing sample..."

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v8, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_3

    sget-object v8, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_C:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    goto :goto_3

    :cond_3
    invoke-virtual {v8, v10}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_4

    sget-object v8, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_S:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    goto :goto_3

    :cond_4
    invoke-virtual {v8, v9}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_5

    sget-object v8, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_CLEAR_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    goto :goto_3

    :cond_5
    move-object v8, v3

    :goto_3
    if-eqz v8, :cond_6

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v9

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v10

    invoke-virtual {v9, v10, v8}, LOz2;->c(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V

    :cond_6
    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto :goto_2

    :cond_7
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    const-string v12, "logA"

    invoke-virtual {v8, v12}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_8

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    iget-object v9, v7, LGw2;->d:Ljava/lang/String;

    invoke-static {v8, v9}, Lig;->d(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_8
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    const-string v12, "logConnectionIssue"

    invoke-virtual {v8, v12}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_9

    new-instance v8, LDz2;

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    const/4 v10, 0x4

    invoke-direct {v8, v9, v10}, LDz2;-><init>(Landroid/content/Context;I)V

    iget-object v9, v7, LGw2;->d:Ljava/lang/String;

    invoke-virtual {v8, v9, v2}, LDz2;->m(Ljava/lang/String;I)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_9
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v8, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_a

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    iget-object v9, v7, LGw2;->d:Ljava/lang/String;

    invoke-static {v8, v9}, Lxy2;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_a
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    iget-object v9, v7, LGw2;->d:Ljava/lang/String;

    invoke-static {v8, v9}, Lsy2;->g(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_b
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    const-string v10, "logW"

    invoke-virtual {v8, v10}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_c

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    iget-object v9, v7, LGw2;->d:Ljava/lang/String;

    invoke-static {v8, v9}, Lrx2;->f(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_c
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_d
    iget-object v8, v7, LGw2;->c:Ljava/lang/String;

    const-string v9, "logSdkDebug"

    invoke-virtual {v8, v9}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-wide v10, v7, LGw2;->b:J

    sub-long/2addr v8, v10

    cmp-long v8, v8, v4

    if-lez v8, :cond_e

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_e
    iget-object v8, v7, LGw2;->d:Ljava/lang/String;

    invoke-static {v8}, LOz2;->e(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2

    filled-new-array {v7}, [LGw2;

    move-result-object v7

    invoke-virtual {v0, v7}, LXx2;->B([LGw2;)V

    goto/16 :goto_2

    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "BackupWorker: passiveLogList size -> "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_13

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-ge v2, v4, :cond_13

    :try_start_6
    new-instance v4, Lorg/json/JSONObject;

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LGw2;

    iget-object v5, v5, LGw2;->d:Ljava/lang/String;

    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LGw2;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_5

    :catch_2
    move-exception v4

    :try_start_7
    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_5
    add-int/lit8 v4, v2, 0x1

    iget v5, p0, Lcom/speedchecker/android/sdk/Workers/BackupWorker;->a:I

    rem-int v5, v4, v5

    if-eqz v5, :cond_10

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    if-ne v2, v5, :cond_12

    :cond_10
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "BackupWorker:SENDING: i = "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [LGw2;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LGw2;

    invoke-virtual {v0, v1}, LXx2;->B([LGw2;)V

    const-string v1, "BackupWorker:SENT"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "state"

    const-string v5, "BW_SENT_PM"

    invoke-virtual {v1, v2, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    goto :goto_6

    :cond_11
    const-string v1, "@ BackupWorker: SENDING - FAILED!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    :cond_12
    move v2, v4

    goto/16 :goto_4

    :cond_13
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "PREF:setLatestBackupWorkerTimestamp: %d"

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v3, "LATEST_BACKUP_WORK_TIMESTAMP"

    invoke-virtual {v0, v3, v1, v2}, LDz2;->p(Ljava/lang/String;J)V

    const-string v0, "BackupWorker - FINISHED"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_8

    :goto_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_8
    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0
.end method

.method public final getForegroundInfoAsync()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    new-instance v0, Lm;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object v0

    return-object v0
.end method
