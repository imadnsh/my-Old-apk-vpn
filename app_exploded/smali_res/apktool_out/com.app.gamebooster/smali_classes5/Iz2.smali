.class public final LIz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/HashMap;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LDz2;


# direct methods
.method public constructor <init>(LDz2;Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;ILjava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIz2;->f:LDz2;

    iput-object p2, p0, LIz2;->a:Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;

    iput p3, p0, LIz2;->b:I

    iput-object p4, p0, LIz2;->c:Ljava/util/HashMap;

    iput-object p5, p0, LIz2;->d:Ljava/lang/String;

    iput-object p6, p0, LIz2;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 32

    move-object/from16 v1, p0

    const-string v2, ":"

    const-string v3, ""

    iget-object v4, v1, LIz2;->f:LDz2;

    const/4 v5, 0x0

    iget-object v6, v1, LIz2;->a:Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;

    if-eqz v6, :cond_0

    invoke-interface {v6, v5}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    :cond_0
    const-string v0, "ReportIssueHelper:collectData - START"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_0
    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v7

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v7

    invoke-static {v0, v7}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v8

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v0

    invoke-virtual {v0}, LSx2;->b()Landroid/location/Location;

    move-result-object v9

    if-eqz v6, :cond_1

    const/16 v0, 0x14

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v3, v1

    goto/16 :goto_1f

    :cond_1
    :goto_0
    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v14, 0x1

    :try_start_1
    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v15, "wifi"

    invoke-virtual {v0, v15}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v15, v0

    check-cast v15, Landroid/net/wifi/WifiManager;

    invoke-virtual {v15}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_8

    const-wide/16 v16, 0x3e8

    :try_start_2
    invoke-virtual {v15}, Landroid/net/wifi/WifiManager;->getDhcpInfo()Landroid/net/DhcpInfo;

    move-result-object v11

    iget v11, v11, Landroid/net/DhcpInfo;->gateway:I

    invoke-static {v11}, Landroid/text/format/Formatter;->formatIpAddress(I)Ljava/lang/String;

    move-result-object v18

    invoke-static/range {v18 .. v18}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v19

    const/16 v27, 0x1

    const/16 v28, 0x0

    const/16 v20, 0x3

    const/16 v21, 0x1388

    const/16 v22, 0x1388

    const-wide v23, 0x4072c00000000000L    # 300.0

    const/16 v25, 0x80

    const/16 v26, 0x38

    invoke-static/range {v18 .. v28}, LRx2;->r(Ljava/lang/String;Ljava/net/InetAddress;IIIDIIZZ)Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    move-result-object v11

    iget-object v12, v11, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Times:Ljava/util/List;

    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    move/from16 v18, v5

    const-string v5, "["

    invoke-virtual {v12, v5, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    const-string v12, "]"

    invoke-virtual {v5, v12, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    const-string v12, ", "

    const-string v13, ","

    invoke-virtual {v5, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY51;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LSw2;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LRx2;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v13

    new-array v0, v14, [Z

    aput-boolean v18, v0, v18
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7

    move/from16 v20, v14

    :try_start_3
    new-instance v14, Ldx2;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6

    move-object/from16 v21, v8

    const/4 v8, 0x2

    :try_start_4
    invoke-direct {v14, v0, v8}, Ldx2;-><init>([ZI)V

    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v8

    move-object/from16 v22, v15

    new-instance v15, Landroid/content/IntentFilter;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    move-object/from16 v23, v7

    :try_start_5
    const-string v7, "android.net.wifi.SCAN_RESULTS"

    invoke-direct {v15, v7}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v7, 0x2

    invoke-virtual {v8, v14, v15, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    invoke-virtual/range {v22 .. v22}, Landroid/net/wifi/WifiManager;->startScan()Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    const-wide/16 v24, 0x2710

    add-long v7, v7, v24

    :goto_1
    aget-boolean v15, v0, v18

    if-nez v15, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v24

    cmp-long v15, v24, v7

    if-gez v15, :cond_2

    invoke-static/range {v16 .. v17}, LSw2;->m(J)V

    const-string v15, "WifiSpeedTest::Scanning Wifi networks..."

    invoke-static {v15}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    move-object/from16 v25, v4

    :goto_2
    move-object/from16 v22, v9

    goto/16 :goto_8

    :cond_2
    :try_start_6
    invoke-static {v4}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v14}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    goto :goto_3

    :catch_2
    move-exception v0

    :try_start_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {v22 .. v22}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/net/wifi/ScanResult;

    iget-object v14, v8, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    invoke-virtual {v0, v14, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_3
    invoke-virtual/range {v22 .. v22}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v7

    invoke-virtual {v7}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LY51;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    const-string v8, "@ wifiNetworkList does not contain our BSSID"

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_4
    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/net/wifi/ScanResult;

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v8}, LY51;->c(Landroid/net/wifi/ScanResult;)I

    move-result v7

    invoke-static {v8}, LY51;->g(Landroid/net/wifi/ScanResult;)I

    move-result v14

    invoke-virtual/range {v22 .. v22}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v15

    invoke-virtual {v15}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v15
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    move-object/from16 v22, v9

    :try_start_8
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v8, v8, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/net/wifi/ScanResult;

    move-object/from16 v24, v14

    invoke-static/range {v24 .. v24}, LY51;->c(Landroid/net/wifi/ScanResult;)I

    move-result v14
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    move-object/from16 v25, v4

    :try_start_9
    invoke-static/range {v24 .. v24}, LY51;->g(Landroid/net/wifi/ScanResult;)I

    move-result v4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v9, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v9, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    add-int/lit8 v4, v4, 0x1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v9, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :catch_3
    move-exception v0

    goto/16 :goto_8

    :cond_5
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v9, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    move-object/from16 v1, p0

    move-object/from16 v4, v25

    goto :goto_5

    :catch_4
    move-exception v0

    move-object/from16 v25, v4

    goto/16 :goto_8

    :cond_6
    move-object/from16 v25, v4

    invoke-virtual {v9}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v1, v3

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ";"

    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_7

    :cond_7
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    move/from16 v4, v18

    invoke-virtual {v1, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v4, v11, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Received:I

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v11, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Sent:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static/range {v25 .. v25}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LRx2;->M(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_9

    const-string v4, "LinkSpeed"

    invoke-virtual {v10, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_9
    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_a

    const-string v2, "BSSID"

    invoke-virtual {v10, v2, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_a
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    const-string v2, "SSID"

    invoke-virtual {v10, v2, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_b
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "Packets"

    invoke-virtual {v10, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_c
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    const-string v0, "Pings"

    invoke-virtual {v10, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_d
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_e

    const-string v0, "NeighbourWifis"

    invoke-virtual {v10, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_e
    if-eqz v8, :cond_f

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    const-string v0, "UserNetworkAuth"

    invoke-virtual {v10, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_f
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    const-string v0, "UserNetworkStr"

    invoke-virtual {v10, v0, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_10
    const-string v0, "WifiSignalLevel"

    invoke-virtual {v10, v0, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    goto :goto_9

    :catch_5
    move-exception v0

    move-object/from16 v25, v4

    move-object/from16 v23, v7

    goto/16 :goto_2

    :catch_6
    move-exception v0

    move-object/from16 v25, v4

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    goto/16 :goto_2

    :catch_7
    move-exception v0

    move-object/from16 v25, v4

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    move-object/from16 v22, v9

    move/from16 v20, v14

    goto :goto_8

    :catch_8
    move-exception v0

    move-object/from16 v25, v4

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    move-object/from16 v22, v9

    move/from16 v20, v14

    const-wide/16 v16, 0x3e8

    goto :goto_8

    :cond_11
    move-object/from16 v25, v4

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    move-object/from16 v22, v9

    move/from16 v20, v14

    const-wide/16 v16, 0x3e8

    goto :goto_9

    :goto_8
    :try_start_a
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_9
    if-eqz v6, :cond_12

    const/16 v0, 0x28

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_9

    goto :goto_a

    :catch_9
    move-exception v0

    move-object/from16 v3, p0

    goto/16 :goto_1f

    :cond_12
    :goto_a
    :try_start_b
    new-instance v0, LoA2;

    invoke-static/range {v25 .. v25}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v2}, LoA2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    const-wide/16 v4, 0xfa0

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {v0}, LoA2;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_13

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "|ERROR="

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, LoA2;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_b

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_13
    move-object v2, v3

    :goto_b
    iget-object v4, v0, LoA2;->a:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_15

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "|ERROR=Devices not found"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :cond_14
    const/4 v0, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    goto :goto_c

    :cond_15
    invoke-static/range {v25 .. v25}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v0, v4}, LoA2;->a(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/UPnPDevice;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getFriendlyName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getModelName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getModelNumber()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getManufacturer()Ljava/lang/String;

    move-result-object v0

    :goto_c
    if-eqz v4, :cond_16

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_16

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|FriendlyName="

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_16
    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_17

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|Manufacturer="

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_17
    if-eqz v5, :cond_18

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|ModelName="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_18
    if-eqz v7, :cond_19

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_19

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "|ModelNumber="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_19
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1a

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_1a
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    const-string v0, "Router"

    invoke-virtual {v10, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto :goto_e

    :goto_d
    :try_start_c
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1b
    :goto_e
    const/16 v0, 0x41

    if-eqz v6, :cond_1c

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_9

    :cond_1c
    const/16 v2, 0xa

    move-object/from16 v3, p0

    iget v4, v3, LIz2;->b:I

    if-eq v4, v2, :cond_24

    const/16 v7, 0xc

    if-eq v4, v7, :cond_24

    :try_start_d
    invoke-virtual/range {v21 .. v21}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    const-wide/32 v11, 0xea60

    sub-long/2addr v8, v11

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v7, v8}, LXx2;->i(Ljava/lang/Long;)Ljava/util/ArrayList;

    move-result-object v7

    new-instance v8, Lorg/json/JSONArray;

    invoke-direct {v8}, Lorg/json/JSONArray;-><init>()V

    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v11
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_10

    if-nez v11, :cond_1f

    :try_start_e
    const-string v9, "DB"

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGw2;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_d

    :try_start_f
    new-instance v11, Lorg/json/JSONObject;

    iget-object v0, v0, LGw2;->d:Ljava/lang/String;

    invoke-direct {v11, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_b

    move-object/from16 v12, v25

    :try_start_10
    invoke-static {v12, v11}, LDz2;->j(LDz2;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v11

    if-lez v11, :cond_1d

    invoke-virtual {v8, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_a

    goto :goto_11

    :catch_a
    move-exception v0

    goto :goto_10

    :catch_b
    move-exception v0

    move-object/from16 v12, v25

    :goto_10
    :try_start_11
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1d
    :goto_11
    move-object/from16 v25, v12

    goto :goto_f

    :catch_c
    move-exception v0

    :goto_12
    move/from16 v18, v4

    move-object/from16 v27, v12

    :goto_13
    move-object/from16 v7, v22

    goto/16 :goto_19

    :catch_d
    move-exception v0

    move-object/from16 v12, v25

    goto :goto_12

    :cond_1e
    move/from16 v18, v4

    move-object/from16 v7, v22

    move-object/from16 v27, v25

    goto/16 :goto_18

    :cond_1f
    move-object/from16 v12, v25

    const-string v7, "RT"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    new-instance v11, LQx2;

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v15

    const/4 v1, 0x2

    invoke-direct {v11, v15, v1}, LQx2;-><init>(Landroid/content/Context;I)V

    new-instance v1, LRw2;

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v15

    move/from16 v2, v20

    invoke-direct {v1, v15, v2}, LRw2;-><init>(Landroid/content/Context;I)V

    new-instance v15, LQx2;

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v5

    invoke-direct {v15, v5, v2}, LQx2;-><init>(Landroid/content/Context;I)V

    new-instance v2, LRw2;

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v5

    move-object/from16 v26, v7

    const/4 v7, 0x0

    invoke-direct {v2, v5, v7}, LRw2;-><init>(Landroid/content/Context;I)V

    new-instance v5, LxA2;

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v7

    invoke-direct {v5, v7}, LxA2;-><init>(Landroid/content/Context;)V

    invoke-static {v12}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;

    move-result-object v7
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_c

    move/from16 v18, v4

    move-object/from16 v27, v12

    const/4 v12, 0x0

    :try_start_12
    new-array v4, v12, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-interface {v7, v4}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    :goto_14
    move v7, v12

    const/4 v12, 0x5

    if-ge v7, v12, :cond_22

    if-eqz v6, :cond_20

    mul-int/lit8 v12, v7, 0x2

    add-int/2addr v12, v0

    invoke-interface {v6, v12}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    goto :goto_15

    :catch_e
    move-exception v0

    goto :goto_13

    :cond_20
    :goto_15
    array-length v12, v4

    move/from16 v29, v7

    const/4 v7, 0x0

    :goto_16
    if-ge v7, v12, :cond_21

    move/from16 v30, v7

    aget-object v7, v4, v30

    move/from16 v31, v12

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v12

    invoke-virtual {v7, v12}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewState(Landroid/content/Context;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_e

    add-int/lit8 v7, v30, 0x1

    move/from16 v12, v31

    goto :goto_16

    :cond_21
    move-object/from16 v7, v22

    :try_start_13
    invoke-virtual {v11, v7, v4}, LQx2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v1, v7, v4}, LRw2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v15, v7, v4}, LQx2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v2, v7, v4}, LRw2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v5, v7, v4}, LxA2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-static/range {v16 .. v17}, LSw2;->m(J)V

    add-int/lit8 v12, v29, 0x1

    move-object/from16 v22, v7

    goto :goto_14

    :catch_f
    move-exception v0

    goto :goto_19

    :cond_22
    move-object/from16 v7, v22

    const-string v0, "StartTimestamp"

    invoke-virtual {v9, v0, v13, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "FinishTimestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    invoke-virtual {v9, v0, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    array-length v12, v4

    const/4 v13, 0x0

    :goto_17
    if-ge v13, v12, :cond_23

    aget-object v14, v4, v13

    invoke-virtual {v14, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->fillJson(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    add-int/lit8 v13, v13, 0x1

    goto :goto_17

    :cond_23
    invoke-virtual {v11, v0}, LQx2;->a(Lorg/json/JSONObject;)V

    invoke-virtual {v1, v0}, LRw2;->a(Lorg/json/JSONObject;)V

    invoke-virtual {v15, v0}, LQx2;->a(Lorg/json/JSONObject;)V

    invoke-virtual {v2, v0}, LRw2;->a(Lorg/json/JSONObject;)V

    invoke-virtual {v5, v0}, LxA2;->a(Lorg/json/JSONObject;)V

    const-string v1, "Subscriptions"

    invoke-virtual {v9, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v8, v9}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-object/from16 v9, v26

    :goto_18
    const-string v0, "PassiveMeasurements"

    invoke-virtual {v10, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "PassiveMeasurementsSource"

    invoke-virtual {v10, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_f

    goto :goto_1a

    :catch_10
    move-exception v0

    move/from16 v18, v4

    move-object/from16 v7, v22

    move-object/from16 v27, v25

    :goto_19
    :try_start_14
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_1a

    :catch_11
    move-exception v0

    goto/16 :goto_1f

    :cond_24
    move/from16 v18, v4

    move-object/from16 v7, v22

    move-object/from16 v27, v25

    :goto_1a
    if-eqz v6, :cond_25

    const/16 v0, 0x4b

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_11

    :cond_25
    iget-object v0, v3, LIz2;->c:Ljava/util/HashMap;

    if-eqz v0, :cond_27

    :try_start_15
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_11

    if-nez v1, :cond_27

    :try_start_16
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_26

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1b

    :catch_12
    move-exception v0

    goto :goto_1c

    :cond_26
    invoke-static {v1}, LSw2;->l(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "AdditionalFields"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_12

    goto :goto_1d

    :goto_1c
    :try_start_17
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_27
    :goto_1d
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "DefaultSubId"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "DefaultDataSubId"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lbz2;->u(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_28

    const-string v1, "PhoneCount"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_28
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->t()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_29

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_29

    const-string v1, "CustomerTag"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_29
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->w()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2a

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2a

    const-string v1, "CustomerID"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2a
    invoke-static {}, LSw2;->y()Ljava/lang/String;

    move-result-object v0
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_11

    iget-object v1, v3, LIz2;->d:Ljava/lang/String;

    if-eqz v1, :cond_2b

    :try_start_18
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2b

    const-string v2, "PhoneNumber"

    invoke-virtual {v10, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_11

    :cond_2b
    iget-object v1, v3, LIz2;->e:Ljava/lang/String;

    if-eqz v1, :cond_2c

    :try_start_19
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2c

    const-string v2, "Comment"

    invoke-static {v1}, LSw2;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_11

    :cond_2c
    const-string v1, "OS"

    if-eqz v0, :cond_2d

    :try_start_1a
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2d

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2d
    if-eqz v7, :cond_2e

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "Latitude"

    invoke-virtual {v7}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    const/4 v12, 0x5

    invoke-static {v12, v4, v5}, LSw2;->a(ID)D

    move-result-wide v4

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Longitude"

    invoke-virtual {v7}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    invoke-static {v12, v4, v5}, LSw2;->a(ID)D

    move-result-wide v4

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Accuracy"

    invoke-virtual {v7}, Landroid/location/Location;->getAccuracy()F

    move-result v4

    float-to-double v4, v4

    const/4 v8, 0x2

    invoke-static {v8, v4, v5}, LSw2;->a(ID)D

    move-result-wide v4

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Provider"

    invoke-virtual {v7}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "Altitude"

    invoke-virtual {v7}, Landroid/location/Location;->getAltitude()D

    move-result-wide v4

    const/4 v12, 0x5

    invoke-static {v12, v4, v5}, LSw2;->a(ID)D

    move-result-wide v4

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Speed"

    invoke-virtual {v7}, Landroid/location/Location;->getSpeed()F

    move-result v4

    float-to-double v4, v4

    const/4 v8, 0x2

    invoke-static {v8, v4, v5}, LSw2;->a(ID)D

    move-result-wide v4

    invoke-virtual {v0, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v2, "Location"

    invoke-virtual {v10, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2e
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v7}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v0

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v7}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_2f

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2f

    const-string v4, "CountryCode"

    invoke-virtual {v10, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2f
    if-eqz v2, :cond_30

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_30

    const-string v4, "CityName"

    invoke-virtual {v10, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_30
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_31

    const-string v4, "Charging"

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v10, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    :cond_31
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v0}, LSy2;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_32

    const-string v0, "NONE"

    goto :goto_1e

    :cond_32
    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    :goto_1e
    const-string v2, "ActiveConnection"

    move-object/from16 v4, v23

    invoke-virtual {v10, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "Android"

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Timestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-virtual {v10, v1, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v1, "Brand"

    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Device"

    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Hardware"

    sget-object v2, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "BuildId"

    sget-object v2, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Manufacturer"

    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Model"

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "PackageName"

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "UniqueID"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "Version"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "4.2.299|"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "OSVersion"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "|"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "ConnectionIssue"

    invoke-static/range {v18 .. v18}, Lcom/speedchecker/android/sdk/Public/Model/ConnectionIssue;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v10, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v6, :cond_33

    const/16 v0, 0x5a

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    :cond_33
    const/4 v0, 0x6

    move/from16 v1, v18

    if-eq v1, v0, :cond_34

    const/4 v12, 0x5

    if-eq v1, v12, :cond_34

    const/16 v0, 0xd

    if-eq v1, v0, :cond_34

    const/4 v0, 0x7

    if-eq v1, v0, :cond_34

    const/16 v0, 0xb

    if-eq v1, v0, :cond_34

    const/16 v2, 0xa

    if-eq v1, v2, :cond_34

    const/16 v0, 0x9

    if-ne v1, v0, :cond_35

    const-string v0, "5G"

    invoke-virtual {v4, v0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_35

    :cond_34
    const-string v0, "upTime=4000|downTime=4000"

    invoke-static/range {v27 .. v27}, LDz2;->g(LDz2;)Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, LRx2;->d(Landroid/content/Context;Ljava/lang/String;Lvx2;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "BgSpeedTestResult"

    invoke-virtual {v10, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_35
    invoke-static {v10}, LSw2;->l(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    const v2, 0x7fffffff

    move-object/from16 v12, v27

    invoke-virtual {v12, v1, v2}, LDz2;->m(Ljava/lang/String;I)Z

    move-result v1

    const/16 v2, 0x64

    if-nez v1, :cond_36

    new-instance v1, LGw2;

    invoke-direct {v1}, LGw2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v1, LGw2;->b:J

    const-string v4, "logConnectionIssue"

    iput-object v4, v1, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, LGw2;->d:Ljava/lang/String;

    invoke-virtual/range {v21 .. v21}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    filled-new-array {v1}, [LGw2;

    move-result-object v4

    invoke-virtual {v0, v4}, LXx2;->n([LGw2;)V

    const-string v0, "ReportIssueHelper:collectData - inserted to DB!"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ReportIssueHelper:collectData: JSON -> "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LGw2;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-eqz v6, :cond_37

    invoke-interface {v6, v2}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    sget-object v0, Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;->REPORT_QUEUED:Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onComplete(Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;)V

    goto :goto_20

    :cond_36
    if-eqz v6, :cond_37

    invoke-interface {v6, v2}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onProgress(I)V

    sget-object v0, Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;->REPORT_SENT:Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;

    invoke-interface {v6, v0}, Lcom/speedchecker/android/sdk/Public/IReportConnectionIssue;->onComplete(Lcom/speedchecker/android/sdk/Public/Model/ReportCompletionResult;)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_11

    goto :goto_20

    :goto_1f
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_37
    :goto_20
    return-void
.end method
