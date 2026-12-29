.class public final Liz2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:F


# instance fields
.field public a:Lcom/google/android/gms/location/GeofencingClient;

.field public b:Landroid/app/PendingIntent;

.field public final c:Landroid/content/Context;

.field public final d:LTi0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    const-wide/high16 v2, 0x4049000000000000L    # 50.0

    mul-double/2addr v0, v2

    double-to-float v0, v0

    sput v0, Liz2;->e:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Liz2;->b:Landroid/app/PendingIntent;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Liz2;->c:Landroid/content/Context;

    new-instance p1, LTi0;

    invoke-direct {p1}, LTi0;-><init>()V

    iput-object p1, p0, Liz2;->d:LTi0;

    return-void
.end method

.method public static a(Landroid/location/Location;FLjava/lang/String;)Lcom/google/android/gms/location/Geofence;
    .locals 7

    new-instance v0, Lcom/google/android/gms/location/Geofence$Builder;

    invoke-direct {v0}, Lcom/google/android/gms/location/Geofence$Builder;-><init>()V

    invoke-virtual {v0, p2}, Lcom/google/android/gms/location/Geofence$Builder;->setRequestId(Ljava/lang/String;)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object v1

    invoke-virtual {p0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v2

    invoke-virtual {p0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    move v6, p1

    invoke-virtual/range {v1 .. v6}, Lcom/google/android/gms/location/Geofence$Builder;->setCircularRegion(DDF)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object p0

    const/16 p1, 0x1388

    invoke-virtual {p0, p1}, Lcom/google/android/gms/location/Geofence$Builder;->setNotificationResponsiveness(I)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object p0

    const-wide/16 p1, -0x1

    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/location/Geofence$Builder;->setExpirationDuration(J)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object p0

    const/4 p1, 0x7

    invoke-virtual {p0, p1}, Lcom/google/android/gms/location/Geofence$Builder;->setTransitionTypes(I)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object p0

    const p1, 0x2bf20

    invoke-virtual {p0, p1}, Lcom/google/android/gms/location/Geofence$Builder;->setLoiteringDelay(I)Lcom/google/android/gms/location/Geofence$Builder;

    move-result-object p0

    invoke-virtual {p0}, Lcom/google/android/gms/location/Geofence$Builder;->build()Lcom/google/android/gms/location/Geofence;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 2

    iget-object v0, p0, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/google/android/gms/location/LocationServices;->getGeofencingClient(Landroid/content/Context;)Lcom/google/android/gms/location/GeofencingClient;

    move-result-object v1

    iput-object v1, p0, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    invoke-static {v0}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v0

    invoke-virtual {v0}, LSx2;->b()Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Liz2;->f(Landroid/location/Location;)V

    invoke-virtual {p0}, Liz2;->d()Landroid/location/Location;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "GeofenceHelper::requestLocationAndRegisterGeofence: register BIG geofence"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Liz2;->e(Landroid/location/Location;)V

    :cond_0
    return-void
.end method

.method public final c(Landroid/location/Location;)V
    .locals 1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Liz2;->b()V

    return-void

    :cond_0
    iget-object v0, p0, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/google/android/gms/location/LocationServices;->getGeofencingClient(Landroid/content/Context;)Lcom/google/android/gms/location/GeofencingClient;

    move-result-object v0

    iput-object v0, p0, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    invoke-virtual {p0}, Liz2;->d()Landroid/location/Location;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "GeofenceHelper::addGeofence: register BIG geofence"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Liz2;->e(Landroid/location/Location;)V

    :cond_1
    invoke-virtual {p0, p1}, Liz2;->f(Landroid/location/Location;)V

    return-void
.end method

.method public final d()Landroid/location/Location;
    .locals 3

    iget-object v0, p0, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "PREF:getBigTestAreaLocationsJson"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "TEST_BIG_AREA_LOCATION_JSON"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "GeofenceHelper::setBigTestAreaLocationsJson == NULL"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-object v2

    :cond_0
    iget-object v1, p0, Liz2;->d:LTi0;

    const-class v2, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v1, v0, v2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v0

    return-object v0
.end method

.method public final e(Landroid/location/Location;)V
    .locals 6

    iget-object v0, p0, Liz2;->c:Landroid/content/Context;

    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v0, v1}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    const v1, 0x47c35000    # 100000.0f

    const-string v2, "BigArea"

    invoke-static {p1, v1, v2}, Liz2;->a(Landroid/location/Location;FLjava/lang/String;)Lcom/google/android/gms/location/Geofence;

    move-result-object v1

    new-instance v2, Lcom/google/android/gms/location/GeofencingRequest$Builder;

    invoke-direct {v2}, Lcom/google/android/gms/location/GeofencingRequest$Builder;-><init>()V

    invoke-virtual {v2, v1}, Lcom/google/android/gms/location/GeofencingRequest$Builder;->addGeofence(Lcom/google/android/gms/location/Geofence;)Lcom/google/android/gms/location/GeofencingRequest$Builder;

    invoke-virtual {v2}, Lcom/google/android/gms/location/GeofencingRequest$Builder;->build()Lcom/google/android/gms/location/GeofencingRequest;

    move-result-object v1

    iget-object v2, p0, Liz2;->b:Landroid/app/PendingIntent;

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    new-instance v2, Landroid/content/Intent;

    const-class v3, Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;

    iget-object v4, p0, Liz2;->c:Landroid/content/Context;

    invoke-direct {v2, v4, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/4 v3, 0x0

    const/high16 v5, 0xa000000

    invoke-static {v4, v3, v2, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v2

    iput-object v2, p0, Liz2;->b:Landroid/app/PendingIntent;

    :goto_0
    invoke-interface {v0, v1, v2}, Lcom/google/android/gms/location/GeofencingClient;->addGeofences(Lcom/google/android/gms/location/GeofencingRequest;Landroid/app/PendingIntent;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    new-instance v1, LTy2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LTy2;-><init>(Liz2;Landroid/location/Location;I)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    new-instance v0, LTk1;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LTk1;-><init>(I)V

    invoke-virtual {p1, v0}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method public final f(Landroid/location/Location;)V
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v1, Liz2;->c:Landroid/content/Context;

    :try_start_0
    const-string v3, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v2, v3}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_0

    return-void

    :cond_0
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "PREF:getTestFirstLocationsJson"

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v4, "TEST_FIRST_LOCATIONS_JSON"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v5}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_5

    iget-object v6, v1, Liz2;->d:LTi0;

    const-class v7, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v6, v3, v7}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->generateLocation()Landroid/location/Location;

    move-result-object v3

    invoke-virtual {v3}, Landroid/location/Location;->getLatitude()D

    move-result-wide v6

    invoke-virtual {v3}, Landroid/location/Location;->getLongitude()D

    move-result-wide v8

    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v10

    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v12

    sub-double/2addr v10, v6

    const-wide v14, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    div-double/2addr v10, v14

    const-wide v16, 0x415854a640000000L    # 6378137.0

    mul-double v10, v10, v16

    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    move-result-wide v10

    sub-double/2addr v12, v8

    const-wide v8, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v6, v8

    const-wide v18, 0x4066800000000000L    # 180.0

    div-double v6, v6, v18

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v6

    div-double v6, v14, v6

    div-double/2addr v12, v6

    mul-double v12, v12, v16

    invoke-static {v12, v13}, Ljava/lang/Math;->round(D)J

    move-result-wide v6

    const/4 v12, 0x2

    new-array v13, v12, [J

    aput-wide v10, v13, v4

    aput-wide v6, v13, v5

    aget-wide v6, v13, v4

    const-wide/16 v10, 0x0

    cmp-long v20, v6, v10

    if-gez v20, :cond_1

    move/from16 v20, v5

    goto :goto_0

    :cond_1
    move/from16 v20, v4

    :goto_0
    aget-wide v21, v13, v5

    cmp-long v10, v21, v10

    if-gez v10, :cond_2

    move v10, v5

    goto :goto_1

    :cond_2
    move v10, v4

    :goto_1
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    move-result-wide v6

    const-wide/16 v21, 0x32

    add-long v6, v6, v21

    aput-wide v6, v13, v4

    aget-wide v6, v13, v5

    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    move-result-wide v6

    add-long v6, v6, v21

    aput-wide v6, v13, v5

    const-wide/16 v21, -0x1

    if-eqz v20, :cond_3

    aget-wide v23, v13, v4

    mul-long v23, v23, v21

    aput-wide v23, v13, v4

    goto :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_4

    :cond_3
    :goto_2
    if-eqz v10, :cond_4

    mul-long v6, v6, v21

    aput-wide v6, v13, v5

    :cond_4
    aget-wide v6, v13, v4

    const-wide/16 v10, 0x64

    div-long/2addr v6, v10

    long-to-int v6, v6

    aget-wide v20, v13, v5

    div-long v10, v20, v10

    long-to-int v7, v10

    invoke-virtual {v3}, Landroid/location/Location;->getLatitude()D

    move-result-wide v10

    invoke-virtual {v3}, Landroid/location/Location;->getLongitude()D

    move-result-wide v20

    mul-int/lit8 v6, v6, 0x64

    move-wide/from16 v22, v8

    int-to-long v8, v6

    mul-int/lit8 v7, v7, 0x64

    int-to-long v6, v7

    long-to-double v8, v8

    const-wide/high16 v24, 0x3ff0000000000000L    # 1.0

    mul-double v8, v8, v24

    div-double v8, v8, v16

    mul-double/2addr v8, v14

    add-double/2addr v8, v10

    long-to-double v6, v6

    mul-double v6, v6, v24

    div-double v6, v6, v16

    mul-double/2addr v6, v14

    mul-double v10, v10, v22

    div-double v10, v10, v18

    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    move-result-wide v10

    div-double/2addr v6, v10

    add-double v6, v6, v20

    new-array v3, v12, [D

    aput-wide v8, v3, v4

    aput-wide v6, v3, v5

    aget-wide v6, v3, v4

    invoke-virtual {v0, v6, v7}, Landroid/location/Location;->setLatitude(D)V

    aget-wide v6, v3, v5

    invoke-virtual {v0, v6, v7}, Landroid/location/Location;->setLongitude(D)V

    :cond_5
    iget-object v3, v1, Liz2;->a:Lcom/google/android/gms/location/GeofencingClient;

    sget v6, Liz2;->e:F

    const-string v7, "MainArea"

    invoke-static {v0, v6, v7}, Liz2;->a(Landroid/location/Location;FLjava/lang/String;)Lcom/google/android/gms/location/Geofence;

    move-result-object v6

    new-instance v7, Lcom/google/android/gms/location/GeofencingRequest$Builder;

    invoke-direct {v7}, Lcom/google/android/gms/location/GeofencingRequest$Builder;-><init>()V

    invoke-virtual {v7, v6}, Lcom/google/android/gms/location/GeofencingRequest$Builder;->addGeofence(Lcom/google/android/gms/location/Geofence;)Lcom/google/android/gms/location/GeofencingRequest$Builder;

    invoke-virtual {v7}, Lcom/google/android/gms/location/GeofencingRequest$Builder;->build()Lcom/google/android/gms/location/GeofencingRequest;

    move-result-object v6

    iget-object v7, v1, Liz2;->b:Landroid/app/PendingIntent;

    if-eqz v7, :cond_6

    goto :goto_3

    :cond_6
    new-instance v7, Landroid/content/Intent;

    const-class v8, Lcom/speedchecker/android/sdk/BroadcastReceivers/GeofenceBroadcastReceiver;

    invoke-direct {v7, v2, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v8, 0xa000000

    invoke-static {v2, v4, v7, v8}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v7

    iput-object v7, v1, Liz2;->b:Landroid/app/PendingIntent;

    :goto_3
    invoke-interface {v3, v6, v7}, Lcom/google/android/gms/location/GeofencingClient;->addGeofences(Lcom/google/android/gms/location/GeofencingRequest;Landroid/app/PendingIntent;)Lcom/google/android/gms/tasks/Task;

    move-result-object v2

    new-instance v3, LTy2;

    invoke-direct {v3, v1, v0, v5}, LTy2;-><init>(Liz2;Landroid/location/Location;I)V

    invoke-virtual {v2, v3}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    new-instance v2, La91;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method
