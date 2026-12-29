.class public Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public static a(Landroid/content/Context;Landroid/location/Location;Z)V
    .locals 6

    const-string v0, "GeofenceBroadcastReceiver:startTest()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    new-instance v0, LTi0;

    invoke-direct {v0}, LTi0;-><init>()V

    :try_start_0
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    move-result-object p1

    invoke-virtual {v0, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_0
    const-string v0, "CONFIG_COMMAND_WORKER"

    invoke-static {p0, v0}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "CONFIG_COMMAND_WORKER_ONE_TIME"

    invoke-static {p0, v0}, LSw2;->D(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x0

    sput v1, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->d:I

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    const-string v3, "IS_FORCE_KEY"

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "forceStart:"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p2, "|isLocation:"

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 p2, 0x1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_0

    move v1, p2

    :cond_0
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v4, LLz2;->t:LLz2;

    invoke-virtual {v3, p0, v4, v1}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "LOCATION_KEY"

    invoke-virtual {v2, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance p1, Ldf1;

    const-class v1, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    invoke-direct {p1, v1}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v1, p1, LW91;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v1, LsJ;

    invoke-direct {v1, v2}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v1}, LsJ;->e(LsJ;)[B

    invoke-virtual {p1, v1}, LW91;->h(LsJ;)LW91;

    move-result-object p1

    check-cast p1, Ldf1;

    invoke-virtual {p1}, LW91;->b()Llv2;

    move-result-object p1

    check-cast p1, Lef1;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v1

    invoke-virtual {v1, v0}, LZu2;->c(Ljava/lang/String;)Lgz2;

    invoke-static {p0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p0

    invoke-virtual {p0, v0, p2, p1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    const-string p0, "! GeofenceBroadcastReceiver::startTest(): ConfigWorker STARTED"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    const-string p0, "! GeofenceBroadcastReceiver::startTest(): ConfigWorker SKIPPED"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_1
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 17

    invoke-static/range {p1 .. p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->a:Z

    if-nez v0, :cond_0

    const-string v0, "GeofenceBroadcastReceiver::ProbeConfig - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "SPEEDCHECKER_SDK_LOG"

    const-string v1, "03 - permission denied!"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static/range {p2 .. p2}, Lcom/google/android/gms/location/GeofencingEvent;->fromIntent(Landroid/content/Intent;)Lcom/google/android/gms/location/GeofencingEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/location/GeofencingEvent;->hasError()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lcom/google/android/gms/location/GeofencingEvent;->getErrorCode()I

    move-result v0

    invoke-static {v0}, Lcom/google/android/gms/location/GeofenceStatusCodes;->getStatusCodeString(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "GeofenceBroadcastReceiver::onReceive(): "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/location/GeofencingEvent;->getGeofenceTransition()I

    move-result v2

    :try_start_0
    invoke-virtual {v0}, Lcom/google/android/gms/location/GeofencingEvent;->getTriggeringLocation()Landroid/location/Location;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    if-nez v3, :cond_2

    goto/16 :goto_5

    :cond_2
    new-instance v4, Liz2;

    invoke-direct {v4, v1}, Liz2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/google/android/gms/location/GeofencingEvent;->getTriggeringGeofences()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v5, 0x0

    move v6, v5

    move v7, v6

    :cond_3
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x1

    if-eqz v8, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/google/android/gms/location/Geofence;

    invoke-interface {v8}, Lcom/google/android/gms/location/Geofence;->getRequestId()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_4

    goto :goto_0

    :cond_4
    invoke-interface {v8}, Lcom/google/android/gms/location/Geofence;->getRequestId()Ljava/lang/String;

    move-result-object v10

    const-string v11, "MainArea"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_5

    move v6, v9

    goto :goto_0

    :cond_5
    invoke-interface {v8}, Lcom/google/android/gms/location/Geofence;->getRequestId()Ljava/lang/String;

    move-result-object v8

    const-string v10, "BigArea"

    invoke-virtual {v8, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_3

    move v7, v9

    goto :goto_0

    :cond_6
    const/4 v8, 0x4

    const/4 v10, 0x2

    if-ne v2, v10, :cond_7

    const-string v0, "EXIT"

    goto :goto_1

    :cond_7
    if-ne v2, v8, :cond_8

    const-string v0, "DWELL"

    goto :goto_1

    :cond_8
    if-ne v2, v9, :cond_9

    const-string v0, "ENTER"

    goto :goto_1

    :cond_9
    const-string v0, "???"

    :goto_1
    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v11

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "transition:"

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "|isTriggeredActiveGeofence:"

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, "|isTriggeredBigGeofence:"

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v12, LLz2;->u:LLz2;

    invoke-virtual {v11, v1, v12, v0}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    const/4 v11, 0x0

    if-eqz v6, :cond_f

    const-string v12, "PREF:setStatActiveGeofenceEventCount: %d"

    const-string v13, "PREF:getStatActiveGeofenceEventCount"

    const-string v14, "STAT_ACTIVE_GEOFENCE_EVENT_COUNT"

    if-ne v2, v10, :cond_d

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_ACTIVE_ID: EXIT"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    move-result-object v0

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v16, "PREF:getTestPointsLocationsJson"

    invoke-static/range {v16 .. v16}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v10, "TEST_POINTS_LOCATIONS_JSON"

    invoke-virtual {v15, v10, v11}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    if-eqz v15, :cond_a

    :try_start_1
    new-instance v11, Lorg/json/JSONArray;

    invoke-direct {v11, v15}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :catch_0
    move-exception v0

    const/4 v11, 0x0

    goto :goto_3

    :cond_a
    new-instance v11, Lorg/json/JSONArray;

    invoke-direct {v11}, Lorg/json/JSONArray;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    :try_start_2
    new-instance v15, Lorg/json/JSONObject;

    new-instance v8, LTi0;

    invoke-direct {v8}, LTi0;-><init>()V

    invoke-virtual {v8, v0}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v15, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v15}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :catch_1
    move-exception v0

    :goto_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    if-nez v11, :cond_b

    new-instance v11, Lorg/json/JSONArray;

    invoke-direct {v11}, Lorg/json/JSONArray;-><init>()V

    :cond_b
    invoke-virtual {v11}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v11, "saveTestPoints -> "

    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v15, "PREF:setTestPointsLocationsJson: "

    invoke-direct {v11, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v8, v10, v0}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Liz2;->c(Landroid/location/Location;)V

    invoke-static {v1, v3, v9}, Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;->a(Landroid/content/Context;Landroid/location/Location;Z)V

    invoke-static {v1}, LSw2;->S(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v8, v8, LDz2;->b:Landroid/content/Context;

    invoke-static {v8}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v8

    invoke-interface {v8, v14, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    add-int/2addr v8, v9

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v12, v10}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0, v14, v8}, LDz2;->o(Ljava/lang/String;I)V

    :cond_c
    const/4 v8, 0x4

    :cond_d
    if-ne v2, v8, :cond_e

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_ACTIVE_ID: DWELL"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v1, v3, v5}, Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;->a(Landroid/content/Context;Landroid/location/Location;Z)V

    invoke-static {v1}, LSw2;->S(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v8, v8, LDz2;->b:Landroid/content/Context;

    invoke-static {v8}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v8

    invoke-interface {v8, v14, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    add-int/2addr v8, v9

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v12, v10}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0, v14, v8}, LDz2;->o(Ljava/lang/String;I)V

    :cond_e
    if-ne v2, v9, :cond_f

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_ACTIVE_ID: ENTER"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_f
    if-eqz v7, :cond_10

    const/4 v8, 0x2

    if-ne v2, v8, :cond_10

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_BIG_ID: EXIT"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v4, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/google/android/gms/location/LocationServices;->getGeofencingClient(Landroid/content/Context;)Lcom/google/android/gms/location/GeofencingClient;

    move-result-object v0

    iput-object v0, v4, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    invoke-virtual {v4, v3}, Liz2;->e(Landroid/location/Location;)V

    :cond_10
    if-nez v6, :cond_12

    if-eqz v7, :cond_12

    const/4 v8, 0x4

    if-ne v2, v8, :cond_11

    invoke-virtual {v4, v3}, Liz2;->c(Landroid/location/Location;)V

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_BIG_ID: DWELL"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {v1, v3, v5}, Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;->a(Landroid/content/Context;Landroid/location/Location;Z)V

    :cond_11
    if-ne v2, v9, :cond_12

    const-string v0, "GeofenceBroadcastReceiver::onReceive():GEOFENCE_BIG_ID: ENTER"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_12
    :try_start_3
    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "PREF:getBigTestAreaLocationsJson"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "TEST_BIG_AREA_LOCATION_JSON"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v1, LTi0;

    invoke-direct {v1}, LTi0;-><init>()V

    const-class v2, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v1, v0, v2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v0

    const/4 v1, 0x3

    new-array v14, v1, [F

    invoke-virtual {v3}, Landroid/location/Location;->getLatitude()D

    move-result-wide v6

    invoke-virtual {v3}, Landroid/location/Location;->getLongitude()D

    move-result-wide v8

    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v10

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v12

    invoke-static/range {v6 .. v14}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    aget v0, v14, v5
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    const v1, 0x47c35000    # 100000.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_13

    goto :goto_5

    :catch_2
    :cond_13
    const-string v0, "GeofenceBroadcastReceiver::onReceive():current location outside the BIG geofence. Register a new big geofence"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v4, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/google/android/gms/location/LocationServices;->getGeofencingClient(Landroid/content/Context;)Lcom/google/android/gms/location/GeofencingClient;

    move-result-object v0

    iput-object v0, v4, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    invoke-virtual {v4, v3}, Liz2;->e(Landroid/location/Location;)V

    :catch_3
    :goto_5
    return-void
.end method
