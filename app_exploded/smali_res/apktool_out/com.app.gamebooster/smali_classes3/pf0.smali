.class public final Lpf0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lpf0;->a:I

    iput-object p2, p0, Lpf0;->b:Ljava/lang/Object;

    iput-object p3, p0, Lpf0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Workers/ConfigWorker;Lsx2;Landroid/location/Location;)V
    .locals 0

    const/16 p3, 0x1c

    iput p3, p0, Lpf0;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpf0;->c:Ljava/lang/Object;

    iput-object p2, p0, Lpf0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZLjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lpf0;->a:I

    iput-object p1, p0, Lpf0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lpf0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 23

    move-object/from16 v1, p0

    iget v0, v1, Lpf0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v2, LIQ;->e:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Scheduling work "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v4, Lpv2;

    iget-object v5, v4, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, LIQ;

    iget-object v0, v0, LIQ;->a:LEi0;

    filled-new-array {v4}, [Lpv2;

    move-result-object v2

    invoke-virtual {v0, v2}, LEi0;->c([Lpv2;)V

    return-void

    :pswitch_0
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lsx2;

    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    invoke-virtual {v0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    iput-object v3, v2, Lsx2;->d:Landroid/content/Context;

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->d()I

    move-result v3

    iput v3, v2, Lsx2;->b:I

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    iget-object v3, v3, LDz2;->b:Landroid/content/Context;

    invoke-static {v3}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v4, "LOCATION_HELPER_MAX_VALID_ACCURACY"

    const/16 v5, 0x1f4

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    iput v3, v2, Lsx2;->c:I

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "LOCATION_HELPER_MAX_VALID_TIME_MS"

    const-wide/32 v5, 0xea60

    invoke-virtual {v3, v4, v5, v6}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v3

    iput-wide v3, v2, Lsx2;->a:J

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v3

    invoke-virtual {v3}, Lxw2;->g()Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v3, "Outdoor detection: start"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LBz2;->a(Landroid/content/Context;)LBz2;

    move-result-object v3

    invoke-virtual {v3}, LBz2;->e()V

    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lsx2;->f:Ljava/lang/String;

    invoke-static {v0}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v7

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "LOCATION_HELPER_TIMEOUT"

    const-wide/16 v8, 0x2710

    invoke-virtual {v3, v4, v8, v9}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v10

    iget v8, v2, Lsx2;->b:I

    iget v9, v2, Lsx2;->c:I

    iget-wide v12, v2, Lsx2;->a:J

    invoke-virtual/range {v7 .. v13}, LSx2;->c(IIJJ)Landroid/location/Location;

    move-result-object v3

    sput-object v3, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    sget-object v4, Lsx2;->h:Landroid/location/Location;

    invoke-static {v3, v4}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v3

    if-nez v3, :cond_1

    const-string v0, "ConfigJobHelper::initProbe(): config == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lsx2;->m()V

    goto/16 :goto_7

    :cond_1
    sget-object v4, Lsx2;->h:Landroid/location/Location;

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    if-nez v4, :cond_2

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->isLocationOptional(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    :try_start_0
    invoke-static {}, LTw2;->a()LTw2;

    move-result-object v0

    iget-object v0, v0, LTw2;->b:Lxx2;

    invoke-interface {v0}, Lxx2;->a()Lretrofit2/Call;

    move-result-object v0

    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    move-result-object v0

    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Public/Model/UserLocation;

    new-instance v4, Landroid/location/Location;

    const-string v10, "IPBased"

    invoke-direct {v4, v10}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    iget-wide v10, v0, Lcom/speedchecker/android/sdk/Public/Model/UserLocation;->lat:D

    invoke-virtual {v4, v10, v11}, Landroid/location/Location;->setLatitude(D)V

    iget-wide v10, v0, Lcom/speedchecker/android/sdk/Public/Model/UserLocation;->lon:D

    invoke-virtual {v4, v10, v11}, Landroid/location/Location;->setLongitude(D)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    invoke-virtual {v4, v10, v11}, Landroid/location/Location;->setTime(J)V

    const v10, 0x461c4000    # 10000.0f

    invoke-virtual {v4, v10}, Landroid/location/Location;->setAccuracy(F)V

    invoke-virtual {v4, v8, v9}, Landroid/location/Location;->setAltitude(D)V

    const/4 v10, 0x0

    invoke-virtual {v4, v10}, Landroid/location/Location;->setSpeed(F)V

    sput-object v4, Lsx2;->h:Landroid/location/Location;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Public/Model/UserLocation;->countryCode:Ljava/lang/String;

    invoke-virtual {v3, v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->isOptionalLocationAllowedByCountry(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    sput-object v7, Lsx2;->h:Landroid/location/Location;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    sget-object v0, Lsx2;->h:Landroid/location/Location;

    if-nez v0, :cond_3

    const-string v0, "@ ConfigJobHelper::initProbe(): Cancel NO LOCATION"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lsx2;->m()V

    goto/16 :goto_7

    :cond_3
    sput-object v3, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    const-string v0, "ConfigJobHelper::startMainLogic()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_1
    sget-object v0, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-static {v0}, Lsx2;->d(Lcom/speedchecker/android/sdk/Models/Config/Config;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    sget-object v4, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_6

    sget-object v4, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_6

    sget-object v4, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/speedchecker/android/sdk/Models/Config/Job;

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v10}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_5

    move-object v4, v11

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :cond_6
    move-object v4, v7

    :goto_2
    if-nez v4, :cond_7

    const-string v0, "ConfigJobHelper::startMainLogic()::currentJob == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    :cond_7
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCountries()Ljava/util/List;

    move-result-object v11

    if-eqz v11, :cond_a

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCountries()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_a

    iget-object v11, v2, Lsx2;->d:Landroid/content/Context;

    sget-object v12, Lsx2;->h:Landroid/location/Location;

    invoke-static {v11, v12}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_9

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCountries()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_8
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_9

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v13, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_8

    goto :goto_3

    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ConfigJobHelper::startMainLogic()::Skip job by countryCode:"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_a
    :goto_3
    iget-object v11, v4, Lcom/speedchecker/android/sdk/Models/Config/Job;->hourlyFrequency:Ljava/lang/Double;

    if-eqz v11, :cond_b

    invoke-virtual {v11}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v11

    cmpl-double v11, v11, v8

    if-lez v11, :cond_b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v14

    invoke-static {v14}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v15, Ljava/lang/StringBuilder;

    move-wide/from16 v21, v5

    const-string v5, "SPROBE_JOB_SUCCESS_LAST_TIME"

    invoke-direct {v15, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-wide/16 v7, 0x0

    invoke-virtual {v14, v5, v7, v8}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v7

    sub-long/2addr v11, v7

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "ConfigJobHelper::startMainLogic()::Minutes since last job="

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    div-long v7, v11, v21

    invoke-virtual {v5, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, ", "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v5, v4, Lcom/speedchecker/android/sdk/Models/Config/Job;->hourlyFrequency:Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    const-wide v13, 0x414b774000000000L    # 3600000.0

    div-double/2addr v13, v7

    double-to-long v7, v13

    cmp-long v5, v11, v7

    if-gez v5, :cond_c

    const-string v0, "ConfigJobHelper::startMainLogic()::Skip job by hour frequency"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_4
    move-wide/from16 v5, v21

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    goto/16 :goto_1

    :cond_b
    move-wide/from16 v21, v5

    :cond_c
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_d

    sget-object v0, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v2, v10, v0}, Lsx2;->h(Ljava/lang/String;Lcom/speedchecker/android/sdk/Models/Config/Config;)V

    goto :goto_4

    :cond_d
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;

    sget-object v7, Lsx2;->h:Landroid/location/Location;

    invoke-static {v5, v7}, Lsx2;->j(Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;Landroid/location/Location;)Z

    move-result v7

    if-eqz v7, :cond_e

    goto :goto_5

    :cond_f
    const/4 v5, 0x0

    :goto_5
    if-nez v5, :cond_11

    const-string v0, "ConfigJobHelper::startMainLogic():: Our location outside main geofences"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0}, LDz2;->A()Ljava/util/HashMap;

    move-result-object v4

    if-nez v4, :cond_10

    goto :goto_4

    :cond_10
    invoke-interface {v4, v10}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "PREF:clearGridStartLocationPoint"

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v4, "SPROBE_GRID_START_LOCATION_POINT_KEY"

    const-string v5, ""

    invoke-virtual {v0, v4, v5}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-static {v0}, LDz2;->l(Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_11
    invoke-virtual {v2, v10}, Lsx2;->b(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    if-nez v0, :cond_12

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v2, v10, v0}, Lsx2;->g(Ljava/lang/String;Landroid/location/Location;)V

    :cond_12
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;

    new-instance v11, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;

    const-string v12, ""

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getLatitude()D

    move-result-wide v13

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getLongitude()D

    move-result-wide v15

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getRadius()J

    move-result-wide v17

    invoke-direct/range {v11 .. v18}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;-><init>(Ljava/lang/String;DDJ)V

    sget-object v5, Lsx2;->h:Landroid/location/Location;

    invoke-static {v11, v5}, Lsx2;->j(Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;Landroid/location/Location;)Z

    move-result v5

    if-eqz v5, :cond_13

    const-string v0, "ConfigJobHelper::startMainLogic():: Our location inside ignore area"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_4

    :cond_14
    invoke-virtual {v2, v10}, Lsx2;->b(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    if-nez v0, :cond_15

    const-string v0, "ConfigJobHelper::startMainLogic::startLocation == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_4

    :cond_15
    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v11

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v13

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v15

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v17

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getGridSize()J

    move-result-wide v19

    invoke-static/range {v10 .. v20}, Lsx2;->c(Ljava/lang/String;DDDDJ)Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;

    move-result-object v0

    if-nez v0, :cond_16

    const-string v0, "ConfigJobHelper::startMainLogic::newGridGeofence == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_4

    :cond_16
    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v5

    const-wide/32 v7, 0x1d4c0

    invoke-static {v5, v7, v8}, LSw2;->n(Landroid/content/Context;J)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "ConfigJobHelper::startMainLogic:: New Geofence: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v5, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMB()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    sget-object v7, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v7}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object v7

    if-eqz v7, :cond_18

    sget-object v7, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v7}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_18

    invoke-virtual {v2}, Lsx2;->a()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v8}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_17
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_18

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getAppId()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_17

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getLimit()Ljava/lang/Long;

    move-result-object v10

    if-eqz v10, :cond_17

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getLimit()Ljava/lang/Long;

    move-result-object v5

    :cond_18
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    invoke-virtual {v2, v4, v0, v7, v8}, Lsx2;->f(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto/16 :goto_4

    :goto_6
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "MAIN Exception::"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_19
    invoke-virtual {v2}, Lsx2;->m()V

    :goto_7
    return-void

    :pswitch_1
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, LCY1;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Typeface;

    iget-object v0, v0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Lsh0;

    if-eqz v0, :cond_1a

    invoke-virtual {v0, v2}, Lsh0;->Q(Landroid/graphics/Typeface;)V

    :cond_1a
    return-void

    :pswitch_2
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lfo;

    iget-object v0, v0, Lfo;->b:Lpo;

    iget-object v2, v0, Lpo;->b:LK8;

    if-nez v2, :cond_1b

    new-instance v2, Lmo;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, Lpo;->b:LK8;

    :cond_1b
    iget-object v0, v0, Lpo;->b:LK8;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Ljo;

    invoke-virtual {v0, v2}, LK8;->X(Ljo;)V

    return-void

    :pswitch_3
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->a(Lcom/adjust/sdk/AttributionHandler;)Ljava/lang/ref/WeakReference;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adjust/sdk/IActivityHandler;

    if-nez v2, :cond_1c

    goto :goto_8

    :cond_1c
    iget-object v3, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v3, Lcom/adjust/sdk/ResponseData;

    iget-object v4, v3, Lcom/adjust/sdk/ResponseData;->trackingState:Lcom/adjust/sdk/TrackingState;

    sget-object v5, Lcom/adjust/sdk/TrackingState;->OPTED_OUT:Lcom/adjust/sdk/TrackingState;

    if-ne v4, v5, :cond_1d

    invoke-interface {v2}, Lcom/adjust/sdk/IActivityHandler;->gotOptOutResponse()V

    goto :goto_8

    :cond_1d
    instance-of v4, v3, Lcom/adjust/sdk/AttributionResponseData;

    if-nez v4, :cond_1e

    goto :goto_8

    :cond_1e
    check-cast v3, Lcom/adjust/sdk/AttributionResponseData;

    invoke-static {v0, v2, v3}, Lcom/adjust/sdk/AttributionHandler;->c(Lcom/adjust/sdk/AttributionHandler;Lcom/adjust/sdk/IActivityHandler;Lcom/adjust/sdk/AttributionResponseData;)V

    :goto_8
    return-void

    :pswitch_4
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->a(Lcom/adjust/sdk/AttributionHandler;)Ljava/lang/ref/WeakReference;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adjust/sdk/IActivityHandler;

    if-nez v2, :cond_1f

    goto :goto_9

    :cond_1f
    iget-object v3, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v3, Lcom/adjust/sdk/AttributionResponseData;

    invoke-static {v0, v2, v3}, Lcom/adjust/sdk/AttributionHandler;->c(Lcom/adjust/sdk/AttributionHandler;Lcom/adjust/sdk/IActivityHandler;Lcom/adjust/sdk/AttributionResponseData;)V

    :goto_9
    return-void

    :pswitch_5
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->a(Lcom/adjust/sdk/AttributionHandler;)Ljava/lang/ref/WeakReference;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adjust/sdk/IActivityHandler;

    if-nez v2, :cond_20

    goto :goto_a

    :cond_20
    iget-object v3, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v3, Lcom/adjust/sdk/SdkClickResponseData;

    invoke-static {v0, v2, v3}, Lcom/adjust/sdk/AttributionHandler;->d(Lcom/adjust/sdk/AttributionHandler;Lcom/adjust/sdk/IActivityHandler;Lcom/adjust/sdk/SdkClickResponseData;)V

    :goto_a
    return-void

    :pswitch_6
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/AttributionHandler;

    invoke-static {v0}, Lcom/adjust/sdk/AttributionHandler;->a(Lcom/adjust/sdk/AttributionHandler;)Ljava/lang/ref/WeakReference;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adjust/sdk/IActivityHandler;

    if-nez v2, :cond_21

    goto :goto_b

    :cond_21
    iget-object v3, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v3, Lcom/adjust/sdk/SessionResponseData;

    invoke-static {v0, v2, v3}, Lcom/adjust/sdk/AttributionHandler;->e(Lcom/adjust/sdk/AttributionHandler;Lcom/adjust/sdk/IActivityHandler;Lcom/adjust/sdk/SessionResponseData;)V

    :goto_b
    return-void

    :pswitch_7
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Ly4;

    iget-object v0, v0, Ly4;->d:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/AsyncTaskExecutor;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Lcom/adjust/sdk/scheduler/AsyncTaskExecutor;->onPostExecute(Ljava/lang/Object;)V

    return-void

    :pswitch_8
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lr6;

    iget-object v0, v0, Lr6;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnAttributionReadListener;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/AdjustAttribution;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnAttributionReadListener;->onAttributionRead(Lcom/adjust/sdk/AdjustAttribution;)V

    return-void

    :pswitch_9
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lr6;

    iget-object v0, v0, Lr6;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnAdidReadListener;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnAdidReadListener;->onAdidRead(Ljava/lang/String;)V

    return-void

    :pswitch_a
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lr6;

    iget-object v0, v0, Lr6;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/AdjustThirdPartySharingResult;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;->onThirdPartySharingSettingsRead(Lcom/adjust/sdk/AdjustThirdPartySharingResult;)V

    return-void

    :pswitch_b
    :try_start_4
    sget-object v0, LC4;->d:Ljava/lang/reflect/Method;
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    iget-object v3, v1, Lpf0;->b:Ljava/lang/Object;

    if-eqz v0, :cond_22

    :try_start_5
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v5, "AppCompat recreation"

    filled-new-array {v2, v4, v5}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_e

    :catchall_2
    move-exception v0

    goto :goto_c

    :catch_1
    move-exception v0

    goto :goto_d

    :cond_22
    sget-object v0, LC4;->e:Ljava/lang/reflect/Method;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    filled-new-array {v2, v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_e

    :goto_c
    const-string v2, "ActivityRecreator"

    const-string v3, "Exception while invoking performStopActivity"

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_e

    :goto_d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Ljava/lang/RuntimeException;

    if-ne v2, v3, :cond_24

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_24

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Unable to stop"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_23

    goto :goto_e

    :cond_23
    throw v0

    :cond_24
    :goto_e
    return-void

    :pswitch_c
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Application;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, LB4;

    invoke-virtual {v0, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void

    :pswitch_d
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, LB4;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    iput-object v2, v0, LB4;->a:Ljava/lang/Object;

    return-void

    :pswitch_e
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/EventResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->l0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/EventResponseData;)V

    return-void

    :pswitch_f
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/LicenseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->s0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/LicenseData;)V

    return-void

    :pswitch_10
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnDeeplinkResolvedListener;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnDeeplinkResolvedListener;->onDeeplinkResolved(Ljava/lang/String;)V

    return-void

    :pswitch_11
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/PurchaseVerificationResponseData;

    iget-object v0, v0, Lcom/adjust/sdk/ResponseData;->activityPackage:Lcom/adjust/sdk/ActivityPackage;

    invoke-virtual {v0}, Lcom/adjust/sdk/ActivityPackage;->getPurchaseVerificationCallback()Lcom/adjust/sdk/OnPurchaseVerificationFinishedListener;

    move-result-object v0

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnPurchaseVerificationFinishedListener;->onVerificationFinished(Lcom/adjust/sdk/AdjustPurchaseVerificationResult;)V

    return-void

    :pswitch_12
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnDeeplinkResolvedListener;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/SdkClickResponseData;

    iget-object v2, v2, Lcom/adjust/sdk/ResponseData;->resolvedDeeplink:Ljava/lang/String;

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnDeeplinkResolvedListener;->onDeeplinkResolved(Ljava/lang/String;)V

    return-void

    :pswitch_13
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/ActivityHandler;

    invoke-static {v2}, Lcom/adjust/sdk/ActivityHandler;->f0(Lcom/adjust/sdk/ActivityHandler;)Lcom/adjust/sdk/AdjustThirdPartySharingResult;

    move-result-object v2

    invoke-interface {v0, v2}, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;->onThirdPartySharingSettingsRead(Lcom/adjust/sdk/AdjustThirdPartySharingResult;)V

    return-void

    :pswitch_14
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/ResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->q0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/ResponseData;)V

    return-void

    :pswitch_15
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/ThirdPartySharingResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->p0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/ThirdPartySharingResponseData;)V

    return-void

    :pswitch_16
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/PurchaseVerificationResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->m0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/PurchaseVerificationResponseData;)V

    return-void

    :pswitch_17
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/AttributionResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->j0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/AttributionResponseData;)V

    return-void

    :pswitch_18
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/SessionResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->o0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/SessionResponseData;)V

    return-void

    :pswitch_19
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v2, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/SdkClickResponseData;

    invoke-static {v0, v2}, Lcom/adjust/sdk/ActivityHandler;->n0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/SdkClickResponseData;)V

    return-void

    :pswitch_1a
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, LF3;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, LK3;

    iget-object v3, v2, LK3;->c:LpZ0;

    if-eqz v3, :cond_25

    iget-object v4, v3, LpZ0;->e:LnZ0;

    if-eqz v4, :cond_25

    invoke-interface {v4, v3}, LnZ0;->h(LpZ0;)V

    :cond_25
    iget-object v3, v2, LK3;->h:LLZ0;

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_28

    invoke-virtual {v3}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v3

    if-eqz v3, :cond_28

    invoke-virtual {v0}, LCZ0;->b()Z

    move-result v3

    if-eqz v3, :cond_26

    goto :goto_f

    :cond_26
    iget-object v3, v0, LCZ0;->f:Landroid/view/View;

    if-nez v3, :cond_27

    goto :goto_10

    :cond_27
    const/4 v3, 0x0

    invoke-virtual {v0, v3, v3, v3, v3}, LCZ0;->d(IIZZ)V

    :goto_f
    iput-object v0, v2, LK3;->t:LF3;

    :cond_28
    :goto_10
    const/4 v0, 0x0

    iput-object v0, v2, LK3;->v:Lpf0;

    return-void

    :pswitch_1b
    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, LHK;

    iget-object v2, v1, Lpf0;->c:Ljava/lang/Object;

    check-cast v2, Lt0;

    invoke-interface {v0, v2}, LHK;->a(LNJ;)V

    return-void

    :pswitch_1c
    iget-object v0, v1, Lpf0;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lof0;

    iget-object v0, v1, Lpf0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/ListenableFuture;

    instance-of v3, v0, Lsy0;

    if-eqz v3, :cond_29

    move-object v3, v0

    check-cast v3, Lsy0;

    invoke-virtual {v3}, Lsy0;->tryInternalFastPathGetFailure()Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_29

    invoke-interface {v2, v3}, Lof0;->onFailure(Ljava/lang/Throwable;)V

    goto :goto_11

    :cond_29
    :try_start_6
    invoke-static {v0}, Lrf0;->b(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    invoke-interface {v2, v0}, Lof0;->onSuccess(Ljava/lang/Object;)V

    goto :goto_11

    :catchall_3
    move-exception v0

    invoke-interface {v2, v0}, Lof0;->onFailure(Ljava/lang/Throwable;)V

    goto :goto_11

    :catch_2
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    invoke-interface {v2, v0}, Lof0;->onFailure(Ljava/lang/Throwable;)V

    :goto_11
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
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
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget v0, p0, Lpf0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, LjU;

    const-class v1, Lpf0;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x15

    invoke-direct {v0, v1, v2}, LjU;-><init>(Ljava/lang/String;I)V

    iget-object v1, p0, Lpf0;->c:Ljava/lang/Object;

    check-cast v1, Lof0;

    new-instance v2, LQz0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v3, v0, LjU;->d:Ljava/lang/Object;

    check-cast v3, LQz0;

    iput-object v2, v3, LQz0;->b:Ljava/lang/Object;

    iput-object v2, v0, LjU;->d:Ljava/lang/Object;

    iput-object v1, v2, LQz0;->a:Ljava/lang/Object;

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
