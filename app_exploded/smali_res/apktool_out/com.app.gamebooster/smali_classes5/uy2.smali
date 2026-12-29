.class public final Luy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltx2;


# instance fields
.field public a:J

.field public b:I

.field public c:Landroid/location/Location;

.field public d:Lcom/google/android/gms/location/FusedLocationProviderClient;

.field public e:LDh2;

.field public f:LNw2;

.field public g:Landroid/content/Context;

.field public h:Landroid/os/HandlerThread;

.field public i:Z

.field public j:Lgy2;


# direct methods
.method public static d(Luy2;Landroid/content/Context;J)V
    .locals 4

    invoke-static {p1}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    const/16 v1, 0x64

    const/16 v2, 0x66

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    if-ne v0, v1, :cond_1

    const-string v1, "PRIORITY_HIGH_ACCURACY"

    goto :goto_1

    :cond_1
    const-string v1, "PRIORITY_BALANCED_POWER_ACCURACY"

    :goto_1
    const-string v3, "SCLocationHelper::startWithFusedLocationMethod: priority -> "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Lcom/google/android/gms/location/LocationRequest;

    invoke-direct {v1}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    invoke-virtual {v1, p2, p3}, Lcom/google/android/gms/location/LocationRequest;->setInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v3

    invoke-virtual {v3, p2, p3}, Lcom/google/android/gms/location/LocationRequest;->setFastestInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object p2

    invoke-virtual {p2, v0}, Lcom/google/android/gms/location/LocationRequest;->setPriority(I)Lcom/google/android/gms/location/LocationRequest;

    new-instance p2, Lcom/google/android/gms/location/LocationRequest;

    invoke-direct {p2}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    invoke-virtual {p2, v2}, Lcom/google/android/gms/location/LocationRequest;->setPriority(I)Lcom/google/android/gms/location/LocationRequest;

    new-instance p3, Lcom/google/android/gms/location/LocationSettingsRequest$Builder;

    invoke-direct {p3}, Lcom/google/android/gms/location/LocationSettingsRequest$Builder;-><init>()V

    invoke-virtual {p3, p2}, Lcom/google/android/gms/location/LocationSettingsRequest$Builder;->addLocationRequest(Lcom/google/android/gms/location/LocationRequest;)Lcom/google/android/gms/location/LocationSettingsRequest$Builder;

    move-result-object p2

    invoke-static {p1}, Lcom/google/android/gms/location/LocationServices;->getSettingsClient(Landroid/content/Context;)Lcom/google/android/gms/location/SettingsClient;

    move-result-object p3

    invoke-virtual {p2}, Lcom/google/android/gms/location/LocationSettingsRequest$Builder;->build()Lcom/google/android/gms/location/LocationSettingsRequest;

    move-result-object p2

    invoke-interface {p3, p2}, Lcom/google/android/gms/location/SettingsClient;->checkLocationSettings(Lcom/google/android/gms/location/LocationSettingsRequest;)Lcom/google/android/gms/tasks/Task;

    move-result-object p2

    const/4 p3, 0x0

    :cond_2
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->isComplete()Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "SCLocationHelper::startWithFusedLocationMethod(): LocationSettings task is working..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v2, 0x3e8

    invoke-static {v2, v3}, LSw2;->m(J)V

    add-int/lit8 p3, p3, 0x1

    const/4 v0, 0x5

    if-le p3, v0, :cond_2

    :cond_3
    :try_start_0
    invoke-virtual {p2}, Lcom/google/android/gms/tasks/Task;->isComplete()Z

    move-result p3

    if-eqz p3, :cond_4

    const-class p3, Lcom/google/android/gms/common/api/ApiException;

    invoke-virtual {p2, p3}, Lcom/google/android/gms/tasks/Task;->getResult(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/location/LocationSettingsResponse;

    const-string p2, "SCLocationHelper::startWithFusedLocationMethod(): All location settings are satisfied."

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    :cond_4
    const-string p2, "@ SCLocationHelper::startWithFusedLocationMethod(): Task not complete. Can\'t get device settings but let\'s try to get location..."

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catch Lcom/google/android/gms/common/api/ApiException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_2
    :try_start_1
    new-instance p2, Landroid/os/HandlerThread;

    const-string p3, "SDK_location_helper_request_thread"

    invoke-direct {p2, p3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Luy2;->h:Landroid/os/HandlerThread;

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    invoke-static {p1}, Lcom/google/android/gms/location/LocationServices;->getFusedLocationProviderClient(Landroid/content/Context;)Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object p1

    iput-object p1, p0, Luy2;->d:Lcom/google/android/gms/location/FusedLocationProviderClient;

    iget-object p2, p0, Luy2;->j:Lgy2;

    iget-object p3, p0, Luy2;->h:Landroid/os/HandlerThread;

    invoke-virtual {p3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-interface {p1, v1, p2, p3}, Lcom/google/android/gms/location/FusedLocationProviderClient;->requestLocationUpdates(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/location/LocationCallback;Landroid/os/Looper;)Lcom/google/android/gms/tasks/Task;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance p2, Ljava/lang/Exception;

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Lcom/google/android/gms/common/api/ApiException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_6

    :goto_3
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iget-object p2, p0, Luy2;->f:LNw2;

    if-eqz p2, :cond_5

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "FATAL ERROR: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, LNw2;->a(Ljava/lang/String;)V

    :cond_5
    invoke-virtual {p0}, Luy2;->a()V

    goto :goto_6

    :goto_4
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/ApiException;->getStatusCode()I

    move-result p1

    const/4 p2, 0x6

    if-eq p1, p2, :cond_7

    const/16 p2, 0x2136

    if-eq p1, p2, :cond_6

    goto :goto_5

    :cond_6
    const-string p1, "@ SCLocationHelper::startWithFusedLocationMethod(): Location settings are not satisfied. We have no way to fix this"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, p0, Luy2;->f:LNw2;

    if-eqz p1, :cond_8

    const-string p2, "Location settings are not satisfied. We have no way to fix this"

    invoke-interface {p1, p2}, LNw2;->a(Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    const-string p1, "@ SCLocationHelper::startWithFusedLocationMethod(): Location settings are not satisfied. But could be fixed"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, p0, Luy2;->f:LNw2;

    if-eqz p1, :cond_8

    const-string p2, "Location settings are not satisfied. But could be fixed"

    invoke-interface {p1, p2}, LNw2;->a(Ljava/lang/String;)V

    :cond_8
    :goto_5
    invoke-virtual {p0}, Luy2;->a()V

    :goto_6
    return-void
.end method

.method public static e(Luy2;Landroid/location/Location;)V
    .locals 4

    const-string v0, "Location -> "

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, Luy2;->g:Landroid/content/Context;

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1, p1}, LDz2;->k(Landroid/location/Location;)V

    const-string v1, "==== NEW LOCATION! ===="

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lhy2;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3, p1, v2}, Lhy2;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    iput-object p1, p0, Luy2;->c:Landroid/location/Location;

    iget-object v0, p0, Luy2;->f:LNw2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LNw2;->n(Landroid/location/Location;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 3
    const-string v0, "SCLocationHelper:stopLocationUpdates()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Luy2;->e:LDh2;

    .line 5
    iput-object v0, p0, Luy2;->f:LNw2;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Luy2;->i:Z

    .line 7
    iget-object v0, p0, Luy2;->h:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 9
    :cond_0
    iget-object v0, p0, Luy2;->d:Lcom/google/android/gms/location/FusedLocationProviderClient;

    if-eqz v0, :cond_1

    .line 10
    iget-object v1, p0, Luy2;->j:Lgy2;

    invoke-interface {v0, v1}, Lcom/google/android/gms/location/FusedLocationProviderClient;->removeLocationUpdates(Lcom/google/android/gms/location/LocationCallback;)Lcom/google/android/gms/tasks/Task;

    :cond_1
    return-void
.end method

.method public final a(JLNw2;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, LfV1;

    const/4 v6, 0x2

    move-object v2, p0

    move-wide v4, p1

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, LfV1;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 2
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final b(LDh2;)V
    .locals 2

    const-string v0, "SCLocationHelper:requestOneTimeLocation()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput-object p1, p0, Luy2;->e:LDh2;

    new-instance p1, LQ22;

    invoke-direct {p1, p0}, LQ22;-><init>(Ljava/lang/Object;)V

    const-wide/16 v0, 0x7d0

    invoke-virtual {p0, v0, v1, p1}, Luy2;->a(JLNw2;)V

    return-void
.end method

.method public final c(Landroid/content/Context;)Landroid/location/Location;
    .locals 8

    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "SPROBE_LOCATION_LAT_KEY"

    invoke-virtual {p1, v1, v0}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "SPROBE_LOCATION_LON_KEY"

    invoke-virtual {p1, v2, v0}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "SPROBE_LOCATION_ACC_KEY"

    invoke-virtual {p1, v3, v0}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "SPROBE_LOCATION_PROVIDER_KEY"

    invoke-virtual {p1, v4, v0}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "SPROBE_LOCATION_TIME_KEY"

    invoke-virtual {p1, v5, v0}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz v1, :cond_1

    if-eqz v2, :cond_1

    if-eqz v3, :cond_1

    if-eqz v4, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v5, Landroid/location/Location;

    invoke-direct {v5, v4}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, Landroid/location/Location;->setLatitude(D)V

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-virtual {v5, v1, v2}, Landroid/location/Location;->setLongitude(D)V

    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v1

    invoke-virtual {v5, v1}, Landroid/location/Location;->setAccuracy(F)V

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v1

    invoke-virtual {v5, v1, v2}, Landroid/location/Location;->setTime(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    move-object v5, v0

    goto :goto_2

    :goto_1
    invoke-static {p1}, LDz2;->l(Ljava/lang/Throwable;)V

    goto :goto_0

    :goto_2
    iget p1, p0, Luy2;->b:I

    iget-wide v1, p0, Luy2;->a:J

    invoke-static {v5, p1, v1, v2}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_3

    :cond_2
    move-object v0, v5

    :goto_3
    return-object v0
.end method
