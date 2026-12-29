.class public final LRz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LTz2;


# direct methods
.method public synthetic constructor <init>(LTz2;I)V
    .locals 0

    iput p2, p0, LRz2;->a:I

    iput-object p1, p0, LRz2;->b:LTz2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 26

    move-object/from16 v1, p0

    iget v0, v1, LRz2;->a:I

    packed-switch v0, :pswitch_data_0

    :try_start_0
    sget-boolean v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    const-wide/high16 v5, 0x403e000000000000L    # 30.0

    :try_start_1
    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v7, v0, LTz2;->d:Landroid/content/Context;

    iget-object v8, v0, LTz2;->e:Landroid/location/Location;

    invoke-static {v7, v8}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v7

    iput-object v7, v0, LTz2;->c:Lcom/speedchecker/android/sdk/Models/Config/Config;

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->c:Lcom/speedchecker/android/sdk/Models/Config/Config;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->c:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->c:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    iget-object v7, v1, LRz2;->b:LTz2;

    iget-object v7, v7, LTz2;->d:Landroid/content/Context;

    invoke-virtual {v0, v7}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getThroughputPercentLimitForActiveTests(Landroid/content/Context;)I

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    int-to-double v7, v0

    :try_start_2
    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->c:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    iget-object v9, v1, LRz2;->b:LTz2;

    iget-object v9, v9, LTz2;->d:Landroid/content/Context;

    invoke-virtual {v0, v9}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getThroughputPercentLimitForNonActiveTests(Landroid/content/Context;)I

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    int-to-double v5, v0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    move-wide v7, v5

    goto :goto_0

    :cond_0
    move-wide v7, v5

    goto :goto_2

    :goto_0
    :try_start_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1
    move-wide/from16 v24, v7

    move-wide v7, v5

    move-wide/from16 v5, v24

    :goto_2
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    iget-object v9, v1, LRz2;->b:LTz2;

    iget-object v9, v9, LTz2;->d:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v12

    iget-object v13, v1, LRz2;->b:LTz2;

    iget-object v13, v13, LTz2;->d:Landroid/content/Context;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v12

    :goto_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v13

    if-nez v13, :cond_f

    iget-object v13, v1, LRz2;->b:LTz2;

    iget-object v13, v13, LTz2;->d:Landroid/content/Context;

    invoke-static {v13, v12}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v2

    long-to-double v2, v2

    const-wide v16, 0x412e848000000000L    # 1000000.0

    div-double v2, v2, v16

    move-wide/from16 v18, v2

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v2

    long-to-double v2, v2

    div-double v2, v2, v16

    const-wide/16 v20, 0xc8

    invoke-static/range {v20 .. v21}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v20

    sub-long v14, v20, v14

    move-wide/from16 v20, v2

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v2

    long-to-double v2, v2

    div-double v2, v2, v16

    sub-double v2, v2, v18

    const-wide/high16 v18, 0x4020000000000000L    # 8.0

    mul-double v2, v2, v18

    long-to-double v14, v14

    const-wide v22, 0x408f400000000000L    # 1000.0

    div-double v14, v14, v22

    div-double/2addr v2, v14

    move-wide/from16 v22, v2

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v2

    long-to-double v2, v2

    div-double v2, v2, v16

    sub-double v2, v2, v20

    mul-double v2, v2, v18

    div-double/2addr v2, v14

    iget-object v14, v1, LRz2;->b:LTz2;

    iget-boolean v14, v14, LTz2;->j:Z

    if-eqz v14, :cond_1

    iget-object v14, v1, LRz2;->b:LTz2;

    iget-object v14, v14, LTz2;->h:Ljava/util/ArrayList;

    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v14, v1, LRz2;->b:LTz2;

    iget-object v14, v14, LTz2;->i:Ljava/util/ArrayList;

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :catch_2
    move-exception v0

    goto/16 :goto_8

    :cond_1
    :goto_4
    sget-boolean v14, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z

    if-eqz v14, :cond_2

    move-wide v14, v5

    goto :goto_5

    :cond_2
    move-wide v14, v7

    :goto_5
    const-wide/high16 v16, 0x4059000000000000L    # 100.0

    div-double v14, v14, v16

    move-wide/from16 v16, v2

    sget-boolean v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z

    if-eq v4, v2, :cond_3

    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    :cond_3
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x5

    if-le v2, v4, :cond_4

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_4
    iget-object v2, v1, LRz2;->b:LTz2;

    invoke-static {v2, v0}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v3

    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_7

    iget-object v2, v1, LRz2;->b:LTz2;

    invoke-static {v2, v10}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v20

    sub-double v22, v3, v20

    invoke-static/range {v22 .. v23}, Ljava/lang/Math;->abs(D)D

    move-result-wide v22

    div-double v22, v22, v20

    cmpl-double v2, v22, v14

    if-lez v2, :cond_5

    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    :cond_5
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v2

    move-object/from16 v20, v0

    const/4 v0, 0x5

    if-lt v2, v0, :cond_6

    iget-object v0, v1, LRz2;->b:LTz2;

    move-wide/from16 v21, v5

    invoke-static {v0, v10}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v5

    iput-wide v5, v0, LTz2;->f:D

    goto :goto_6

    :cond_6
    move-wide/from16 v21, v5

    :goto_6
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x5

    if-ge v0, v2, :cond_8

    iget-object v0, v1, LRz2;->b:LTz2;

    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    iput-wide v5, v0, LTz2;->f:D

    goto :goto_7

    :cond_7
    move-object/from16 v20, v0

    move-wide/from16 v21, v5

    :cond_8
    :goto_7
    invoke-static {v3, v4, v13}, LTz2;->c(DLjava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_9

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    invoke-static/range {v16 .. v17}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x5

    if-le v0, v2, :cond_a

    const/4 v0, 0x0

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_a
    iget-object v0, v1, LRz2;->b:LTz2;

    invoke-static {v0, v9}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v2

    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    iget-object v0, v1, LRz2;->b:LTz2;

    invoke-static {v0, v11}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v4

    sub-double v16, v2, v4

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->abs(D)D

    move-result-wide v16

    div-double v16, v16, v4

    cmpl-double v0, v16, v14

    if-lez v0, :cond_b

    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    :cond_b
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v4, 0x5

    if-lt v0, v4, :cond_c

    iget-object v0, v1, LRz2;->b:LTz2;

    invoke-static {v0, v11}, LTz2;->a(LTz2;Ljava/util/ArrayList;)D

    move-result-wide v4

    iput-wide v4, v0, LTz2;->g:D

    :cond_c
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v4, 0x5

    if-ge v0, v4, :cond_d

    iget-object v0, v1, LRz2;->b:LTz2;

    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    iput-wide v5, v0, LTz2;->g:D

    :cond_d
    invoke-static {v2, v3, v13}, LTz2;->c(DLjava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_e
    sget-boolean v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    move-object/from16 v0, v20

    move-wide/from16 v5, v21

    goto/16 :goto_3

    :goto_8
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :catch_3
    :cond_f
    iget-object v0, v1, LRz2;->b:LTz2;

    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    iput-wide v5, v0, LTz2;->f:D

    iget-object v0, v1, LRz2;->b:LTz2;

    iput-wide v5, v0, LTz2;->g:D

    return-void

    :cond_10
    :goto_9
    :pswitch_0
    :try_start_4
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_12

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v4

    long-to-double v4, v4

    const-wide v6, 0x412e848000000000L    # 1000000.0

    div-double/2addr v4, v6

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v8

    long-to-double v8, v8

    div-double/2addr v8, v6

    const-wide/16 v10, 0xc8

    invoke-static {v10, v11}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    sub-long/2addr v10, v2

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v2

    long-to-double v2, v2

    div-double/2addr v2, v6

    sub-double/2addr v2, v4

    const-wide/high16 v4, 0x4020000000000000L    # 8.0

    mul-double/2addr v2, v4

    long-to-double v10, v10

    const-wide v12, 0x408f400000000000L    # 1000.0

    div-double/2addr v10, v12

    div-double/2addr v2, v10

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v12

    long-to-double v12, v12

    div-double/2addr v12, v6

    sub-double/2addr v12, v8

    mul-double/2addr v12, v4

    div-double/2addr v12, v10

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-boolean v0, v0, LTz2;->m:Z

    if-eqz v0, :cond_10

    const-wide/16 v4, 0x0

    cmpl-double v0, v2, v4

    const/4 v6, 0x2

    if-ltz v0, :cond_11

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->k:Ljava/util/ArrayList;

    invoke-static {v6, v2, v3}, LSw2;->a(ID)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_11
    cmpl-double v0, v12, v4

    if-ltz v0, :cond_10

    iget-object v0, v1, LRz2;->b:LTz2;

    iget-object v0, v0, LTz2;->l:Ljava/util/ArrayList;

    invoke-static {v6, v12, v13}, LSw2;->a(ID)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_9

    :catch_4
    :cond_12
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
