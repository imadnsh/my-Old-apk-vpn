.class public final Lsx2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static g:Lcom/speedchecker/android/sdk/Models/Config/Config; = null

.field public static h:Landroid/location/Location; = null

.field public static i:Z = true


# instance fields
.field public a:J

.field public b:I

.field public c:I

.field public d:Landroid/content/Context;

.field public e:LO5;

.field public f:Ljava/lang/String;


# direct methods
.method public static c(Ljava/lang/String;DDDDJ)Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;
    .locals 10

    move-wide/from16 v6, p9

    long-to-double v0, v6

    const-wide v2, 0x408f400000000000L    # 1000.0

    div-double/2addr v0, v2

    const-wide v2, 0x405bd47ae147ae14L    # 111.32

    div-double/2addr v0, v2

    const-wide/16 v2, 0x0

    cmpl-double v2, v0, v2

    if-nez v2, :cond_0

    const-string p0, "ConfigJobHelper::calcGridGeofence::gridSizeInLatLon == 0"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sub-double v2, p5, p1

    div-double/2addr v2, v0

    double-to-int v2, v2

    int-to-double v3, v2

    mul-double/2addr v3, v0

    add-double/2addr v3, p1

    sub-double p1, p7, p3

    div-double/2addr p1, v0

    double-to-int p1, p1

    int-to-double v8, p1

    mul-double/2addr v8, v0

    add-double/2addr v8, p3

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, ":"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;

    move-object v1, p0

    move-wide v2, v3

    move-wide v4, v8

    move-object v8, p1

    invoke-direct/range {v0 .. v8}, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;-><init>(Ljava/lang/String;DDJLjava/lang/String;)V

    return-object v0
.end method

.method public static d(Lcom/speedchecker/android/sdk/Models/Config/Config;)Ljava/util/HashMap;
    .locals 18

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {p0 .. p0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Models/Config/Job;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getTestAreas()Ljava/util/List;

    move-result-object v6

    if-nez v6, :cond_0

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move v8, v2

    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/speedchecker/android/sdk/Models/Config/TestArea;

    new-instance v10, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "#"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/TestArea;->getLatitude()D

    move-result-wide v12

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/TestArea;->getLongitude()D

    move-result-wide v14

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/TestArea;->getRadius()J

    move-result-wide v16

    invoke-direct/range {v10 .. v17}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;-><init>(Ljava/lang/String;DDJ)V

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v11, "ConfigJobHelper::initMainJobWithTestAreas():: "

    invoke-direct {v9, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v4

    add-int/2addr v3, v4

    goto :goto_0

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "ConfigJobHelper::Main Geofences count: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-object v0
.end method

.method public static j(Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;Landroid/location/Location;)Z
    .locals 10

    const/4 v0, 0x3

    new-array v9, v0, [F

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getLat()D

    move-result-wide v1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getLon()D

    move-result-wide v3

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v5

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v7

    invoke-static/range {v1 .. v9}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    const/4 p1, 0x0

    aget v0, v9, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getRadius()J

    move-result-wide v1

    long-to-float p0, v1

    cmpg-float p0, v0, p0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    return p1
.end method


# virtual methods
.method public final a()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lsx2;->d:Landroid/content/Context;

    if-nez v0, :cond_0

    const-string v0, "@@@@ ConfigJobHelper::mainContext == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lsx2;->d:Landroid/content/Context;

    return-object v0
.end method

.method public final b(Ljava/lang/String;)Landroid/location/Location;
    .locals 3

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->A()Ljava/util/HashMap;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    if-nez p1, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final e(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/Command;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v2

    const-string v3, "mobile"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v0, "ConfigJobHelper::makeGridTest()::SKIP MOBILE test with WIFI connection"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result v2

    const-string v3, "USED_MB_EXTERNAL"

    const-string v4, "USED_MB_INTERNAL"

    const/4 v5, 0x1

    if-nez v2, :cond_6

    sget-object v2, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    iget-object v6, v2, Lcom/speedchecker/android/sdk/Models/Config/Config;->nonAppIspMb:Ljava/lang/Long;

    if-eqz v6, :cond_6

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Models/Config/Config;->smTrafficMb:Ljava/lang/Long;

    if-eqz v2, :cond_6

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result v6

    if-eqz v6, :cond_1

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_1
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, LNx2;->a(Landroid/content/Context;Ljava/lang/Boolean;)Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    if-nez v2, :cond_2

    move-object v2, v6

    goto :goto_0

    :cond_2
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_0
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    sput-boolean v2, Lsx2;->i:Z

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    sget-boolean v6, Lsx2;->i:Z

    sget-object v7, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    iget-object v7, v7, Lcom/speedchecker/android/sdk/Models/Config/Config;->smTrafficMb:Ljava/lang/Long;

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    sget-object v9, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    iget-object v9, v9, Lcom/speedchecker/android/sdk/Models/Config/Config;->nonAppIspMb:Ljava/lang/Long;

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    const/4 v11, 0x0

    if-eqz v6, :cond_4

    invoke-virtual {v2, v4}, LDz2;->e(Ljava/lang/String;)F

    move-result v2

    long-to-float v6, v7

    cmpg-float v2, v6, v2

    if-gez v2, :cond_3

    move v11, v5

    :cond_3
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    goto :goto_1

    :cond_4
    invoke-virtual {v2, v3}, LDz2;->e(Ljava/lang/String;)F

    move-result v2

    long-to-float v6, v9

    cmpg-float v2, v6, v2

    if-gez v2, :cond_5

    move v11, v5

    :cond_5
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :goto_1
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_6

    const-string v0, "ConfigJobHelper::makeGridTest()::SKIP ISP traffic limit"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_6
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getCommand()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    sub-int/2addr v6, v5

    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x7c

    const-string v7, "|"

    if-eq v5, v6, :cond_7

    invoke-virtual {v2, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_7
    new-instance v5, Lvx2;

    invoke-direct {v5}, Lvx2;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "PROBE|id="

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "<CMD>"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v5, Lvx2;->a:Ljava/lang/String;

    const-string v6, "logc"

    iput-object v6, v5, Lvx2;->b:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->isRunInRoaming()Z

    move-result v6

    iput-boolean v6, v5, Lvx2;->c:Z

    iget-object v6, v0, Lcom/speedchecker/android/sdk/Models/Config/Command;->excludedHourRangesHHmm:Ljava/util/ArrayList;

    iput-object v6, v5, Lvx2;->e:Ljava/util/ArrayList;

    iget-object v6, v0, Lcom/speedchecker/android/sdk/Models/Config/Command;->minTrafficMb:Ljava/lang/Double;

    iput-object v6, v5, Lvx2;->d:Ljava/lang/Double;

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v6

    const/4 v9, 0x0

    invoke-static {v6, v5, v9}, Lxy2;->b(Landroid/content/Context;Lvx2;LhL1;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LSw2;->I(Landroid/content/Context;)Z

    move-result v6

    if-nez v6, :cond_a

    iget-object v6, v1, Lsx2;->d:Landroid/content/Context;

    invoke-static {v6}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v6

    sget v10, Lxy2;->a:F

    sget-boolean v11, Lsx2;->i:Z

    if-eqz v11, :cond_8

    invoke-virtual {v6, v4}, LDz2;->e(Ljava/lang/String;)F

    move-result v3

    add-float/2addr v3, v10

    invoke-virtual {v6, v4, v3}, LDz2;->n(Ljava/lang/String;F)V

    goto :goto_2

    :cond_8
    invoke-virtual {v6, v3}, LDz2;->e(Ljava/lang/String;)F

    move-result v4

    add-float/2addr v4, v10

    invoke-virtual {v6, v3, v4}, LDz2;->n(Ljava/lang/String;F)V

    :goto_2
    sget v3, Lxy2;->a:F

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    const-string v6, "SPROBE_USED_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v4, v6}, LDz2;->e(Ljava/lang/String;)F

    move-result v10

    const/4 v11, 0x0

    cmpg-float v12, v10, v11

    if-gez v12, :cond_9

    invoke-virtual {v4, v6, v11}, LDz2;->n(Ljava/lang/String;F)V

    move v10, v11

    :cond_9
    add-float/2addr v10, v3

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "ConfigJobHelper::makeGridTest(): usedMb -> "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3, v6, v10}, LDz2;->n(Ljava/lang/String;F)V

    :cond_a
    if-eqz v5, :cond_b

    const-string v3, "|RETRY"

    invoke-virtual {v5, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_b

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "ConfigJobHelper::makeGridTest():: RETRY this task -> "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_b
    new-instance v10, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getId()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p3 .. p3}, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->getGridIndex()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    invoke-direct/range {v10 .. v15}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :try_start_0
    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_c

    const-string v0, "ConfigJobHelper::checkActionList():context != null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_8

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_c
    sget-object v2, Lsx2;->h:Landroid/location/Location;

    invoke-static {v0, v2}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    if-eqz v0, :cond_19

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_19

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_d

    goto/16 :goto_6

    :cond_d
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->C()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v10}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getIdJob()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_10

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Config/Job;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v4}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_f

    move-object v9, v5

    :cond_f
    if-eqz v3, :cond_e

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_e

    invoke-interface {v3, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_e

    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-eqz v8, :cond_e

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_10
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_12

    :cond_11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_12
    const-wide/16 v5, 0x0

    if-eqz v9, :cond_14

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-wide v8, v5

    :cond_13
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Config/Command;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getAreaInterval()J

    move-result-wide v11

    const-wide/16 v13, 0x3e8

    mul-long/2addr v11, v13

    cmp-long v11, v8, v11

    if-gez v11, :cond_13

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getAreaInterval()J

    move-result-wide v8

    mul-long/2addr v8, v13

    goto :goto_4

    :cond_14
    move-wide v8, v5

    :cond_15
    cmp-long v0, v8, v5

    if-nez v0, :cond_16

    const-wide/32 v8, 0x19bfcc00

    :cond_16
    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_17
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getTimestamp()J

    move-result-wide v11

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    sub-long/2addr v13, v8

    cmp-long v6, v11, v13

    if-lez v6, :cond_17

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_18
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v2}, Lsx2;->i(Ljava/util/HashMap;)V

    goto :goto_8

    :cond_19
    :goto_6
    const-string v0, "ConfigJobHelper::checkActionList():problem with config"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :goto_7
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_8
    sget-object v0, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    if-eqz v0, :cond_20

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    if-nez v0, :cond_1a

    goto/16 :goto_d

    :cond_1a
    invoke-virtual/range {p1 .. p1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "SPROBE_JOB_SUCCESS_LAST_TIME"

    invoke-static {v3, v0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v2, v0, v3, v4}, LDz2;->p(Ljava/lang/String;J)V

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    :try_start_1
    const-string v3, "SPROBE_LAST_TEST_LOCATIONS_KEY"

    const-string v4, ""

    invoke-virtual {v0, v3, v4}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1b

    const-string v0, "PREF:getLastSuccessfulTestJobsLocations:jsonStr.isEmpty()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_a

    :catchall_1
    move-exception v0

    goto :goto_9

    :cond_1b
    const-string v3, "PREF:getLastSuccessfulTestJobsLocations: %s"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v3, Lvz2;

    invoke-direct {v3}, LRg2;-><init>()V

    invoke-virtual {v3}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v3

    new-instance v4, LTi0;

    invoke-direct {v4}, LTi0;-><init>()V

    invoke-virtual {v4, v0, v3}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v2, v0

    goto :goto_a

    :goto_9
    invoke-static {v0}, LDz2;->l(Ljava/lang/Throwable;)V

    :goto_a
    if-eqz v2, :cond_1f

    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1c

    goto :goto_c

    :cond_1c
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v3, Lsx2;->g:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1d
    :goto_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Models/Config/Job;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_b

    :cond_1e
    invoke-virtual/range {p1 .. p1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v4}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v4}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v0}, Lsx2;->k(Ljava/util/HashMap;)V

    goto :goto_d

    :cond_1f
    :goto_c
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {p1 .. p1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v4}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v4}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v0}, Lsx2;->k(Ljava/util/HashMap;)V

    :cond_20
    :goto_d
    return-void
.end method

.method public final f(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getAppIds()Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "ConfigJobHelper::prepareGridTest()::AppIds list == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getAppIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_2

    iget-object v7, v1, Lsx2;->f:Ljava/lang/String;

    invoke-virtual {v4, v7}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_2

    :goto_0
    move v0, v6

    goto :goto_1

    :cond_2
    invoke-static {}, Ldr2;->b()Z

    move-result v7

    if-eqz v7, :cond_1

    const-string v7, "<FREE>"

    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_3
    move v0, v5

    :goto_1
    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getSdkVersions()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getSdkVersions()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_5

    const-string v4, "4.2.299"

    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v4

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "ConfigJobHelper::prepareGridTest(): allowed sdkVersions -> "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getSdkVersions()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " | "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getSdkVersions()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, v4}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_4

    :cond_5
    move v4, v6

    goto :goto_2

    :cond_6
    move v4, v5

    :goto_2
    if-nez v0, :cond_7

    const-string v0, "ConfigJobHelper::prepareGridTest()::Test not allowed for this app id"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_7
    if-nez v4, :cond_8

    const-string v0, "ConfigJobHelper::prepareGridTest()::Test not allowed for this sdk version"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_8
    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "ConfigJobHelper::prepareGridTest():: isConnectedWifi = "

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->C()Ljava/util/Map;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v4, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    goto :goto_3

    :cond_9
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_a

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_b

    :cond_a
    move-wide/from16 v9, p3

    goto/16 :goto_e

    :cond_b
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_c
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;

    invoke-virtual {v9}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getGridIndex()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->getGridIndex()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_c

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_d
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    const-wide/16 v9, 0x3e8

    if-eqz v8, :cond_14

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v7

    invoke-static {v7}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v8, 0x0

    :try_start_0
    const-string v11, "SPROBE_LAST_TEST_LOCATIONS_KEY"

    const-string v12, ""

    invoke-virtual {v7, v11, v12}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_e

    const-string v0, "PREF:getLastSuccessfulTestLocationByJob:jsonStr.isEmpty()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_e
    const-string v11, "PREF:getLastSuccessfulTestLocationByJob: %s"

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11, v12}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v11, Ltz2;

    invoke-direct {v11}, LRg2;-><init>()V

    invoke-virtual {v11}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v11

    new-instance v12, LTi0;

    invoke-direct {v12}, LTi0;-><init>()V

    invoke-virtual {v12, v7, v11}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/HashMap;

    invoke-virtual {v7, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_f

    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-eqz v11, :cond_f

    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v7, "|"

    invoke-static {v7}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    const/4 v7, 0x0

    aget-object v7, v0, v7

    invoke-static {v7}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v7

    const/4 v11, 0x1

    aget-object v0, v0, v11

    invoke-static {v0}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    filled-new-array {v7, v0}, [Ljava/lang/Double;

    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :goto_5
    invoke-static {v0}, LDz2;->l(Ljava/lang/Throwable;)V

    :cond_f
    :goto_6
    if-eqz v8, :cond_13

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    if-eqz v0, :cond_13

    const/4 v0, 0x3

    new-array v0, v0, [F

    aget-object v7, v8, v5

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v11

    aget-object v6, v8, v6

    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    sget-object v6, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v6}, Landroid/location/Location;->getLatitude()D

    move-result-wide v15

    sget-object v6, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {v6}, Landroid/location/Location;->getLongitude()D

    move-result-wide v17

    move-object/from16 v19, v0

    invoke-static/range {v11 .. v19}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    aget v0, v19, v5

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getGridSize()J

    move-result-wide v6

    long-to-float v6, v6

    cmpg-float v0, v0, v6

    if-gez v0, :cond_13

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v6, "ConfigJobHelper::prepareGridTest()::distance between last and current position ("

    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    aget v5, v19, v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v5, "m) less than the grid size value ("

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getGridSize()J

    move-result-wide v5

    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, "m)"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_21

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_21

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Config/Command;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getGridInterval()J

    move-result-wide v6

    mul-long/2addr v6, v9

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    sub-long/2addr v11, v6

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const-wide/16 v7, -0x1

    :cond_11
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_12

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;

    invoke-virtual {v13}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getIdCommand()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v14

    if-eqz v14, :cond_11

    invoke-virtual {v13}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getTimestamp()J

    move-result-wide v14

    cmp-long v14, v14, v7

    if-lez v14, :cond_11

    invoke-virtual {v13}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getTimestamp()J

    move-result-wide v7

    goto :goto_8

    :cond_12
    cmp-long v5, v7, v11

    if-gez v5, :cond_10

    const-string v5, "ConfigJobHelper::prepareGridTest()::START COMMAND:gridOnlyActionList.isEmpty() -> lastTestTimestamp < gridLimitTime"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p4}, Lsx2;->l(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V

    goto :goto_7

    :cond_13
    const-string v0, "ConfigJobHelper::prepareGridTest()::START COMMAND:gridOnlyActionList.isEmpty() -> isDistanceBetweenLocationOk = true"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p4}, Lsx2;->l(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V

    return-void

    :cond_14
    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_22

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_15

    goto/16 :goto_d

    :cond_15
    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_21

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Config/Command;

    if-nez v5, :cond_16

    goto :goto_9

    :cond_16
    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->isAllowedByDateRange()Ljava/lang/Boolean;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-nez v8, :cond_17

    goto :goto_9

    :cond_17
    new-instance v8, Ljava/lang/StringBuilder;

    const-string v11, "ConfigJobHelper::prepareGridTest()::command -> "

    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getAreaInterval()J

    move-result-wide v11

    mul-long/2addr v11, v9

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getGridInterval()J

    move-result-wide v13

    mul-long/2addr v13, v9

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getCount()J

    move-result-wide v15

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    sub-long v17, v17, v11

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    sub-long/2addr v11, v13

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    sub-int/2addr v8, v6

    const-wide/16 v9, 0x0

    :goto_a
    if-ltz v8, :cond_1a

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;

    invoke-virtual/range {v20 .. v20}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getTimestamp()J

    move-result-wide v21

    cmp-long v21, v21, v11

    if-lez v21, :cond_18

    invoke-virtual/range {v20 .. v20}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getIdCommand()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v6, v13}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_18

    const-string v5, "ConfigJobHelper::prepareGridTest()::SKIP COMMAND: isNeedToSkip == true"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_b
    const/4 v6, 0x1

    const-wide/16 v9, 0x3e8

    goto :goto_9

    :cond_18
    invoke-virtual/range {v20 .. v20}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getTimestamp()J

    move-result-wide v13

    cmp-long v6, v13, v17

    if-lez v6, :cond_19

    invoke-virtual/range {v20 .. v20}, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->getIdCommand()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v6, v13}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_19

    const-wide/16 v13, 0x1

    add-long/2addr v9, v13

    :cond_19
    add-int/lit8 v8, v8, -0x1

    const/4 v6, 0x1

    goto :goto_a

    :cond_1a
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "ConfigJobHelper::prepareGridTest()::actionCommandCount = "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    cmp-long v6, v9, v15

    if-ltz v6, :cond_1b

    const-string v5, "ConfigJobHelper::prepareGridTest()::SKIP COMMAND:actionCommandCount >= commandCountLimit"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_b

    :cond_1b
    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v6

    const-string v8, "mobile"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1f

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    const-wide v10, 0x9a7ec800L

    sub-long/2addr v8, v10

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v6

    const-string v10, "SPROBE_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY"

    const-wide/16 v11, 0x0

    invoke-virtual {v6, v10, v11, v12}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v11

    cmp-long v6, v8, v11

    const/4 v8, 0x0

    const-string v9, "SPROBE_USED_MB_MOBILE_CONNECTION_KEY"

    if-lez v6, :cond_1c

    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    invoke-virtual {v6, v10, v11, v12}, LDz2;->p(Ljava/lang/String;J)V

    invoke-virtual {v6, v9, v8}, LDz2;->n(Ljava/lang/String;F)V

    const-string v10, "USED_MB_INTERNAL"

    invoke-virtual {v6, v10, v8}, LDz2;->n(Ljava/lang/String;F)V

    const-string v10, "USED_MB_EXTERNAL"

    invoke-virtual {v6, v10, v8}, LDz2;->n(Ljava/lang/String;F)V

    :cond_1c
    invoke-virtual {v1}, Lsx2;->a()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v6

    invoke-virtual {v6, v9}, LDz2;->e(Ljava/lang/String;)F

    move-result v10

    cmpg-float v11, v10, v8

    if-gez v11, :cond_1d

    invoke-virtual {v6, v9, v8}, LDz2;->n(Ljava/lang/String;F)V

    goto :goto_c

    :cond_1d
    move v8, v10

    :goto_c
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "ConfigJobHelper::prepareGridTest()::usedMb = "

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-wide/from16 v9, p3

    long-to-float v6, v9

    cmpg-float v6, v8, v6

    if-gez v6, :cond_1e

    if-nez v0, :cond_1e

    const-string v6, "ConfigJobHelper::prepareGridTest()::START COMMAND -> MOBILE"

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v5, v3}, Lsx2;->e(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/Command;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;)V

    goto/16 :goto_b

    :cond_1e
    const-string v5, "ConfigJobHelper::prepareGridTest()::SKIP MOBILE test with WIFI connection or based on usedMB limit"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_b

    :cond_1f
    move-wide/from16 v9, p3

    if-eqz v0, :cond_20

    const-string v6, "ConfigJobHelper::prepareGridTest()::START COMMAND -> WIFI"

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v5, v3}, Lsx2;->e(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/Command;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;)V

    goto/16 :goto_b

    :cond_20
    const-string v5, "ConfigJobHelper::prepareGridTest()::SKIP WIFI test with MOBILE connection"

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_b

    :cond_21
    return-void

    :cond_22
    :goto_d
    const-string v0, "ConfigJobHelper::prepareGridTest():currentJob.getCommands() == null"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :goto_e
    const-string v0, "ConfigJobHelper::prepareGridTest()::START COMMAND:testActionList == null || testActionList.isEmpty()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p4}, Lsx2;->l(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V

    return-void
.end method

.method public final g(Ljava/lang/String;Landroid/location/Location;)V
    .locals 2

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p2, :cond_0

    :try_start_0
    const-string p1, "PREF:setGridStartLocationPoint:config == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    invoke-static {p2}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    move-result-object p2

    if-nez p2, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, LDz2;->A()Ljava/util/HashMap;

    move-result-object v1

    if-nez v1, :cond_2

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    :cond_2
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, LTi0;

    invoke-direct {p1}, LTi0;-><init>()V

    invoke-virtual {p1, v1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "PREF:setGridStartLocationPoint: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {p2, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string p2, "SPROBE_GRID_START_LOCATION_POINT_KEY"

    invoke-virtual {v0, p2, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_0
    invoke-static {p1}, LDz2;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final h(Ljava/lang/String;Lcom/speedchecker/android/sdk/Models/Config/Config;)V
    .locals 13

    const-string v0, "ConfigJobHelper::prepareTestForWholeCountry()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p2}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getJobs()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/Job;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    const-string p1, "ConfigJobHelper::prepareTestForWholeCountry(): currentJob == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getIgnoreAreas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;

    new-instance v3, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getLatitude()D

    move-result-wide v5

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getLongitude()D

    move-result-wide v7

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->getRadius()J

    move-result-wide v9

    const-string v4, ""

    invoke-direct/range {v3 .. v10}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;-><init>(Ljava/lang/String;DDJ)V

    sget-object v2, Lsx2;->h:Landroid/location/Location;

    invoke-static {v3, v2}, Lsx2;->j(Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;Landroid/location/Location;)Z

    move-result v2

    if-eqz v2, :cond_3

    const-string p1, "ConfigJobHelper::prepareTestForWholeCountry(): Our location inside ignore area"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_4
    invoke-virtual {p0, p1}, Lsx2;->b(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    if-nez v0, :cond_5

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {p0, p1, v0}, Lsx2;->g(Ljava/lang/String;Landroid/location/Location;)V

    sget-object v0, Lsx2;->h:Landroid/location/Location;

    :cond_5
    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v3

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v5

    sget-object p1, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v7

    sget-object p1, Lsx2;->h:Landroid/location/Location;

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v9

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getGridSize()J

    move-result-wide v11

    invoke-static/range {v2 .. v12}, Lsx2;->c(Ljava/lang/String;DDDDJ)Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;

    move-result-object p1

    if-nez p1, :cond_6

    const-string p1, "ConfigJobHelper::prepareTestForWholeCountry::newGridGeofence == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_6
    invoke-virtual {p2}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMB()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p2}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-virtual {p2}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_8

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getMaxMobileMBPerApp()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getLimit()Ljava/lang/Long;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/Config/MaxMobileMBPerApp;->getLimit()Ljava/lang/Long;

    move-result-object v0

    :cond_8
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {p0, v1, p1, v2, v3}, Lsx2;->f(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V

    return-void
.end method

.method public final i(Ljava/util/HashMap;)V
    .locals 3

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string p1, "PREF:setMapGeofenceActions:emptyList"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance v1, LTi0;

    invoke-direct {v1}, LTi0;-><init>()V

    invoke-virtual {v1, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "PREF:setMapGeofenceActions: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v1, "SPROBE_GEOFENCE_ACTION_LIST_KEY"

    invoke-virtual {v0, v1, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_0
    invoke-static {p1}, LDz2;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final k(Ljava/util/HashMap;)V
    .locals 3

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    new-instance v1, LTi0;

    invoke-direct {v1}, LTi0;-><init>()V

    invoke-virtual {v1, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "PREF:setLastSuccessfulTestJobsLocations: %s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v1, "SPROBE_LAST_TEST_LOCATIONS_KEY"

    invoke-virtual {v0, v1, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, LDz2;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final l(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;J)V
    .locals 9

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/Job;->getCommands()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LSw2;->I(Landroid/content/Context;)Z

    move-result v1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Config/Command;

    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Command;->isAllowedByDateRange()Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Lcom/speedchecker/android/sdk/Models/Config/Command;->getConnectionType()Ljava/lang/String;

    move-result-object v3

    const-string v4, "mobile"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    const-wide v5, 0x9a7ec800L

    sub-long/2addr v3, v5

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v5

    const-wide/16 v6, 0x0

    const-string v8, "SPROBE_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v5, v8, v6, v7}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v5

    cmp-long v3, v3, v5

    const/4 v4, 0x0

    const-string v5, "SPROBE_USED_MB_MOBILE_CONNECTION_KEY"

    if-lez v3, :cond_2

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-virtual {v3, v8, v6, v7}, LDz2;->p(Ljava/lang/String;J)V

    invoke-virtual {v3, v5, v4}, LDz2;->n(Ljava/lang/String;F)V

    const-string v6, "USED_MB_INTERNAL"

    invoke-virtual {v3, v6, v4}, LDz2;->n(Ljava/lang/String;F)V

    const-string v6, "USED_MB_EXTERNAL"

    invoke-virtual {v3, v6, v4}, LDz2;->n(Ljava/lang/String;F)V

    :cond_2
    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3, v5}, LDz2;->e(Ljava/lang/String;)F

    move-result v6

    cmpg-float v7, v6, v4

    if-gez v7, :cond_3

    invoke-virtual {v3, v5, v4}, LDz2;->n(Ljava/lang/String;F)V

    goto :goto_1

    :cond_3
    move v4, v6

    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "ConfigJobHelper::makeGridTest()::usedMb = "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    long-to-float v3, p3

    cmpg-float v3, v4, v3

    if-gez v3, :cond_4

    if-nez v1, :cond_4

    const-string v3, "ConfigJobHelper::makeGridTest()::START COMMAND -> MOBILE"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0, p1, v2, p2}, Lsx2;->e(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/Command;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;)V

    goto/16 :goto_0

    :cond_4
    const-string v2, "ConfigJobHelper::makeGridTest()::SKIP MOBILE test with WIFI connection or based on usedMB limit"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_5
    if-eqz v1, :cond_6

    const-string v3, "ConfigJobHelper::makeGridTest()::START COMMAND -> WIFI"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0, p1, v2, p2}, Lsx2;->e(Lcom/speedchecker/android/sdk/Models/Config/Job;Lcom/speedchecker/android/sdk/Models/Config/Command;Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;)V

    goto/16 :goto_0

    :cond_6
    const-string v2, "ConfigJobHelper::makeGridTest()::SKIP WIFI test with MOBILE connection"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    return-void

    :cond_8
    :goto_2
    const-string p1, "ConfigJobHelper::makeGridTest( LIST )::commandList == null || commandList.isEmpty()"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public final m()V
    .locals 2

    const-string v0, "!!! -> ConfigJobHelper::exit()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    invoke-virtual {v0}, Lxw2;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Outdoor detection: stop"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Lsx2;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LBz2;->a(Landroid/content/Context;)LBz2;

    move-result-object v0

    invoke-virtual {v0}, LBz2;->f()V

    :cond_0
    iget-object v0, p0, Lsx2;->e:LO5;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "ConfigWorker::Job finished"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "***************************************"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;->b:Z

    :cond_1
    return-void
.end method
