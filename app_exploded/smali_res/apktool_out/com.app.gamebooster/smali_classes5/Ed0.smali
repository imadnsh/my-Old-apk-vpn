.class public final LEd0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;

.field public final synthetic e:Ljava/io/Serializable;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LEd0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LEd0;->b:I

    iput-object p2, p0, LEd0;->c:Ljava/lang/Object;

    iput-object p3, p0, LEd0;->d:Ljava/io/Serializable;

    iput-object p4, p0, LEd0;->e:Ljava/io/Serializable;

    iput-object p5, p0, LEd0;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LOz2;Landroid/content/Context;ILLz2;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LEd0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEd0;->f:Ljava/lang/Object;

    iput-object p2, p0, LEd0;->c:Ljava/lang/Object;

    iput p3, p0, LEd0;->b:I

    iput-object p4, p0, LEd0;->d:Ljava/io/Serializable;

    iput-object p5, p0, LEd0;->e:Ljava/io/Serializable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 30

    move-object/from16 v1, p0

    iget v0, v1, LEd0;->a:I

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LEd0;->f:Ljava/lang/Object;

    check-cast v0, LOz2;

    iget-object v3, v1, LEd0;->c:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v4, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    const/4 v5, 0x0

    if-nez v4, :cond_1

    invoke-static {v3, v5}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v4

    iput-object v4, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    goto :goto_1

    :catch_0
    :cond_0
    :goto_0
    move-object v5, v1

    goto/16 :goto_f

    :cond_1
    :goto_1
    iget-object v4, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    if-eqz v4, :cond_0

    iget-object v4, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getDebug()Lcom/speedchecker/android/sdk/Models/Config/Debug;

    move-result-object v4

    if-eqz v4, :cond_0

    iget-object v4, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getDebug()Lcom/speedchecker/android/sdk/Models/Config/Debug;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Debug;->getDebugCmds()Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, v0, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getDebug()Lcom/speedchecker/android/sdk/Models/Config/Debug;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Debug;->getDebugCmds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Models/Config/DebugCmd;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "RDebug::isDebugActive(): debugCmd -> "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Lcom/speedchecker/android/sdk/Models/Config/DebugCmd;->allowForAppId(Landroid/content/Context;)Z

    move-result v6

    if-eqz v6, :cond_14

    invoke-virtual {v4, v3}, Lcom/speedchecker/android/sdk/Models/Config/DebugCmd;->allowForUniqueId(Landroid/content/Context;)Z

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v4, :cond_14

    iget-object v0, v1, LEd0;->f:Ljava/lang/Object;

    check-cast v0, LOz2;

    iget-object v3, v0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    if-nez v3, :cond_3

    iget-object v3, v1, LEd0;->c:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v3

    iput-object v3, v0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    :cond_3
    iget-object v0, v1, LEd0;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LOz2;

    iget v0, v1, LEd0;->b:I

    iget-object v3, v1, LEd0;->c:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    iget-object v6, v1, LEd0;->d:Ljava/io/Serializable;

    check-cast v6, LLz2;

    iget-object v7, v1, LEd0;->e:Ljava/io/Serializable;

    check-cast v7, Ljava/lang/String;

    const-string v8, "4.2.299|"

    monitor-enter v4

    :try_start_1
    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    const-string v10, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v3, v10}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v10
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-nez v10, :cond_4

    :try_start_3
    const-string v10, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v3, v10}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v10
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v10, :cond_4

    const/4 v10, 0x1

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v5, v1

    goto/16 :goto_e

    :catch_1
    move-exception v0

    goto/16 :goto_c

    :cond_4
    move v10, v2

    :goto_3
    :try_start_4
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    const/16 v13, 0x1d

    if-lt v12, v13, :cond_6

    :try_start_5
    const-string v12, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {v3, v12}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v12

    if-nez v12, :cond_5

    const/4 v2, 0x1

    :cond_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_4

    :cond_6
    move-object v2, v5

    :goto_4
    :try_start_6
    const-string v12, "location"

    invoke-virtual {v3, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/location/LocationManager;

    invoke-static {v12}, LaR0;->a(Landroid/location/LocationManager;)Z

    move-result v12

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v13

    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v13

    const-string v14, "-"
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    iget-object v15, v4, LOz2;->b:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v15

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getDebug()Lcom/speedchecker/android/sdk/Models/Config/Debug;

    move-result-object v15

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Models/Config/Debug;->getSendUniqueID()Ljava/lang/String;

    move-result-object v15
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_5

    :catch_2
    move-object v15, v5

    :goto_5
    if-eqz v15, :cond_7

    :try_start_8
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    move-result v16
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-eqz v16, :cond_8

    :cond_7
    :try_start_9
    const-string v15, "gdpr"

    :cond_8
    invoke-virtual {v15}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v15

    const-string v11, "yes"

    invoke-virtual {v15, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v11
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    if-eqz v11, :cond_9

    :try_start_a
    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v11

    invoke-virtual {v11}, LDz2;->y()Ljava/lang/String;

    move-result-object v14
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    goto :goto_7

    :cond_9
    :try_start_b
    const-string v11, "no"

    invoke-virtual {v15, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v11
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    if-eqz v11, :cond_a

    :try_start_c
    const-string v14, "NONE"
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    goto :goto_7

    :cond_a
    :try_start_d
    const-string v11, "gdpr"

    invoke-virtual {v15, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v11
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    if-eqz v11, :cond_c

    :try_start_e
    invoke-static {v3, v5}, LSy2;->a(Landroid/content/Context;Landroid/location/Location;)Z

    move-result v11

    if-eqz v11, :cond_b

    const-string v11, "NONE"

    :goto_6
    move-object v14, v11

    goto :goto_7

    :cond_b
    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v11

    invoke-virtual {v11}, LDz2;->y()Ljava/lang/String;

    move-result-object v11
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    goto :goto_6

    :cond_c
    :goto_7
    :try_start_f
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v15, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v15, "|"

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v15, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "phone"

    invoke-virtual {v3, v15}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroid/telephony/TelephonyManager;
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_1
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    if-eqz v15, :cond_d

    :try_start_10
    invoke-virtual {v15}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    move-result-object v17

    invoke-virtual {v15}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v18
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    move-object/from16 v5, v17

    move-object/from16 v1, v18

    goto :goto_8

    :cond_d
    move-object v1, v5

    :goto_8
    :try_start_11
    invoke-virtual {v4, v3}, LOz2;->a(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/DebugCounters;

    move-result-object v18

    if-eqz v18, :cond_e

    invoke-virtual/range {v18 .. v18}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->objSent2params()Ljava/lang/String;

    move-result-object v17

    invoke-virtual/range {v18 .. v18}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->objDb2params()Ljava/lang/String;

    move-result-object v19

    invoke-virtual/range {v18 .. v18}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->objDbClear2params()Ljava/lang/String;

    move-result-object v18

    move-object/from16 v20, v19

    move-object/from16 v19, v2

    move-object/from16 v2, v20

    move-object/from16 v20, v18

    move/from16 v18, v12

    move-object/from16 v12, v17

    move-object/from16 v17, v20

    :goto_9
    move/from16 v20, v10

    goto :goto_a

    :catchall_1
    move-exception v0

    move-object/from16 v5, p0

    goto/16 :goto_e

    :cond_e
    move-object/from16 v19, v2

    move/from16 v18, v12

    const/4 v2, 0x0

    const/4 v12, 0x0

    const/16 v17, 0x0

    goto :goto_9

    :goto_a
    invoke-static {v3}, LRx2;->M(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v10

    move-object/from16 v21, v2

    invoke-static {v3}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v2

    move-object/from16 v22, v12

    invoke-static {v3}, LSw2;->I(Landroid/content/Context;)Z

    move-result v12

    invoke-static {v3, v15}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellListSupportBGAndroid10(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/util/List;

    move-result-object v23

    move-object/from16 v24, v14

    invoke-static/range {v23 .. v23}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getServingCellInfo(Ljava/util/List;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    move-result-object v14

    invoke-static/range {v23 .. v23}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNeighborCellInfoList(Ljava/util/List;)Ljava/util/List;

    invoke-static {v14, v3, v15}, LSw2;->f(Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v23

    invoke-static {v3}, LSw2;->I(Landroid/content/Context;)Z

    move-result v25

    if-eqz v25, :cond_f

    const-string v23, "WIFI"

    :cond_f
    move-object/from16 v25, v14

    move-object/from16 v14, v23

    move/from16 v23, v0

    const-string v0, "activity"

    invoke-virtual {v3, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    move-object/from16 v26, v5

    new-instance v5, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v5}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    if-eqz v0, :cond_10

    invoke-virtual {v0, v5}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    :cond_10
    invoke-static {v3}, LSw2;->T(Landroid/content/Context;)I

    move-result v0

    move-object/from16 v27, v5

    new-instance v5, Ljava/text/SimpleDateFormat;

    move-object/from16 v28, v1

    const-string v1, "dd/MM/yyyy HH:mm:ss"

    move-object/from16 v29, v10

    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v5, v1, v10}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    const-string v1, "action"

    invoke-virtual {v9, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v7, :cond_11

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_11

    const-string v1, "message"

    invoke-virtual {v9, v1, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_11
    const-string v1, "deviceInfo"

    invoke-virtual {v9, v1, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "buildId"

    sget-object v6, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v9, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "batteryLevel"

    invoke-virtual {v9, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "version"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "versionOS"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "|"

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v6, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "timestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-virtual {v9, v0, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "localDateTime"

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v5, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "packageName"

    invoke-virtual {v9, v0, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "isRoaming"

    invoke-static {v3, v15}, LSw2;->C(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Z

    move-result v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "activeConnection"

    invoke-virtual {v9, v0, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "isCharging"

    invoke-virtual {v9, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "isConnectedWifi"

    invoke-virtual {v9, v0, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "wifiLinkSpeedVal"

    move-object/from16 v1, v29

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "networkOperator"

    move-object/from16 v5, v28

    invoke-virtual {v9, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "simOperator"

    move-object/from16 v5, v26

    invoke-virtual {v9, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "uniqueID"

    move-object/from16 v14, v24

    invoke-virtual {v9, v0, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "processID"

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "threadID"

    move/from16 v1, v23

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "sentCountersStr"

    move-object/from16 v1, v22

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "dbCountersStr"

    move-object/from16 v1, v21

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "dbClearCountersStr"

    move-object/from16 v1, v17

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_1
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :try_start_12
    const-string v0, "totalMem"

    move-object/from16 v1, v27

    iget-wide v2, v1, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    invoke-virtual {v9, v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "availMem"

    iget-wide v2, v1, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    invoke-virtual {v9, v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "lowMemory"

    iget-boolean v2, v1, Landroid/app/ActivityManager$MemoryInfo;->lowMemory:Z

    invoke-virtual {v9, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "threshold"

    iget-wide v1, v1, Landroid/app/ActivityManager$MemoryInfo;->threshold:J

    invoke-virtual {v9, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_3
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    goto :goto_b

    :catch_3
    move-exception v0

    :try_start_13
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_b
    const-string v0, "fgLocationPerm"

    move/from16 v2, v20

    invoke-virtual {v9, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v19, :cond_12

    const-string v0, "bgLocationPerm"

    move-object/from16 v2, v19

    invoke-virtual {v9, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_12
    const-string v0, "locationService"

    move/from16 v1, v18

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v25, :cond_13

    const-string v0, "servingCell"

    move-object/from16 v1, v25

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getJsonObject(Z)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v9, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_1
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    goto :goto_d

    :goto_c
    :try_start_14
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_13
    :goto_d
    invoke-virtual {v9}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    monitor-exit v4

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "RDebug::snapshot():jsonStr -> "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v0}, Lqs2;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LGw2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v1, LGw2;->b:J

    const-string v2, "logSdkDebug"

    iput-object v2, v1, LGw2;->c:Ljava/lang/String;

    iput-object v0, v1, LGw2;->d:Ljava/lang/String;

    move-object/from16 v5, p0

    iget-object v0, v5, LEd0;->f:Ljava/lang/Object;

    check-cast v0, LOz2;

    iget-object v0, v0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    filled-new-array {v1}, [LGw2;

    move-result-object v1

    invoke-virtual {v0, v1}, LXx2;->n([LGw2;)V

    goto :goto_f

    :goto_e
    :try_start_15
    monitor-exit v4
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    throw v0

    :catchall_2
    move-exception v0

    goto :goto_e

    :cond_14
    move-object v5, v1

    move-object v1, v5

    const/4 v5, 0x0

    goto/16 :goto_2

    :goto_f
    return-void

    :pswitch_0
    move-object v5, v1

    :goto_10
    iget v0, v5, LEd0;->b:I

    if-ge v2, v0, :cond_15

    iget-object v0, v5, LEd0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v1, v5, LEd0;->d:Ljava/io/Serializable;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0, v1}, Lpn2;->n(Landroid/view/View;Ljava/lang/String;)V

    iget-object v0, v5, LEd0;->e:Ljava/io/Serializable;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v1, v5, LEd0;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lpn2;->n(Landroid/view/View;Ljava/lang/String;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_10

    :cond_15
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
