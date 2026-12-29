.class public final LfV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;JLjava/lang/Runnable;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LfV1;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LfV1;->d:Ljava/lang/Object;

    iput-wide p2, p0, LfV1;->b:J

    iput-object p4, p0, LfV1;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p5, p0, LfV1;->a:I

    iput-object p1, p0, LfV1;->d:Ljava/lang/Object;

    iput-object p2, p0, LfV1;->c:Ljava/lang/Object;

    iput-wide p3, p0, LfV1;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, LfV1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "PassiveLocationHelper::startLocationUpdates()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, LfV1;->d:Ljava/lang/Object;

    check-cast v0, Ljz2;

    iget-object v1, p0, LfV1;->c:Ljava/lang/Object;

    check-cast v1, LNw2;

    iput-object v1, v0, Ljz2;->g:LNw2;

    iget-object v1, v0, Ljz2;->c:Landroid/content/Context;

    invoke-static {v1}, LUr2;->j(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, v0, Ljz2;->c:Landroid/content/Context;

    invoke-static {v1}, LUr2;->i(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, Ljz2;->c:Landroid/content/Context;

    invoke-static {}, Lcom/google/android/gms/common/GoogleApiAvailability;->getInstance()Lcom/google/android/gms/common/GoogleApiAvailability;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/google/android/gms/common/GoogleApiAvailability;->isGooglePlayServicesAvailable(Landroid/content/Context;)I

    move-result v1

    if-nez v1, :cond_2

    new-instance v1, Landroid/os/HandlerThread;

    const-string v2, "SDK_passive_location_helper_request"

    invoke-direct {v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Ljz2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    iget-object v1, v0, Ljz2;->c:Landroid/content/Context;

    invoke-static {v1}, Lcom/google/android/gms/location/LocationServices;->getFusedLocationProviderClient(Landroid/content/Context;)Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v1

    iput-object v1, v0, Ljz2;->e:Lcom/google/android/gms/location/FusedLocationProviderClient;

    new-instance v1, Lcom/google/android/gms/location/LocationRequest;

    invoke-direct {v1}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    iget-wide v2, p0, LfV1;->b:J

    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setFastestInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v2

    const/16 v3, 0x69

    invoke-virtual {v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setPriority(I)Lcom/google/android/gms/location/LocationRequest;

    :cond_1
    iget-object v2, v0, Ljz2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v2}, Ljava/lang/Thread;->isAlive()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, v0, Ljz2;->e:Lcom/google/android/gms/location/FusedLocationProviderClient;

    iget-object v3, v0, Ljz2;->i:Lgy2;

    iget-object v0, v0, Ljz2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-interface {v2, v1, v3, v0}, Lcom/google/android/gms/location/FusedLocationProviderClient;->requestLocationUpdates(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/location/LocationCallback;Landroid/os/Looper;)Lcom/google/android/gms/tasks/Task;

    goto :goto_1

    :cond_2
    iget-object v1, v0, Ljz2;->c:Landroid/content/Context;

    const-string v2, "location"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroid/location/LocationManager;

    iput-object v2, v0, Ljz2;->f:Landroid/location/LocationManager;

    const/high16 v6, 0x40a00000    # 5.0f

    iget-object v7, v0, Ljz2;->j:LVy2;

    const-string v3, "passive"

    iget-wide v4, p0, LfV1;->b:J

    invoke-virtual/range {v2 .. v7}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;)V

    goto :goto_1

    :cond_3
    :goto_0
    const-string v1, "PassiveLocationHelper::startLocationUpdates: Permission not granted or disabled location service!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Ljz2;->g:LNw2;

    const-string v1, "Permission not granted or disabled location service"

    invoke-interface {v0, v1}, LNw2;->a(Ljava/lang/String;)V

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, LfV1;->d:Ljava/lang/Object;

    check-cast v0, LNy2;

    :try_start_0
    const-string v1, "SCOldLocationManagerHelper::requestPeriodicLocation()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, p0, LfV1;->c:Ljava/lang/Object;

    check-cast v1, LNw2;

    iput-object v1, v0, LNy2;->f:LNw2;

    const/4 v1, 0x0

    iput-boolean v1, v0, LNy2;->h:Z

    iget-object v1, v0, LNy2;->c:Landroid/location/Location;

    iget v2, v0, LNy2;->b:I

    iget-wide v3, v0, LNy2;->a:J

    invoke-static {v1, v2, v3, v4}, LNy2;->e(Landroid/location/Location;IJ)Z

    move-result v1

    if-nez v1, :cond_4

    const/4 v1, 0x0

    iput-object v1, v0, LNy2;->c:Landroid/location/Location;

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_4
    iget-object v1, v0, LNy2;->c:Landroid/location/Location;

    invoke-static {v0, v1}, LNy2;->d(LNy2;Landroid/location/Location;)V

    :goto_2
    iget-object v1, v0, LNy2;->g:Landroid/content/Context;

    iget-wide v2, p0, LfV1;->b:J

    invoke-static {v0, v1, v2, v3}, LNy2;->c(LNy2;Landroid/content/Context;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :goto_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    return-void

    :pswitch_1
    iget-object v0, p0, LfV1;->d:Ljava/lang/Object;

    check-cast v0, Luy2;

    :try_start_1
    const-string v1, "SCLocationHelper::requestPeriodicLocation()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, p0, LfV1;->c:Ljava/lang/Object;

    check-cast v1, LNw2;

    iput-object v1, v0, Luy2;->f:LNw2;

    iget-object v1, v0, Luy2;->g:Landroid/content/Context;

    invoke-static {v1}, LUr2;->j(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "SCLocationHelper::requestPeriodicLocation: Permission not granted!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Luy2;->f:LNw2;

    if-eqz v0, :cond_d

    const-string v1, "Permission not granted!"

    invoke-interface {v0, v1}, LNw2;->a(Ljava/lang/String;)V

    goto/16 :goto_6

    :catchall_1
    move-exception v0

    goto/16 :goto_5

    :cond_5
    iget-object v1, v0, Luy2;->g:Landroid/content/Context;

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    const-string v2, "SPROBE_SETTINGS_SHARE_LOCATION_KEY"

    iget-object v1, v1, LDz2;->b:Landroid/content/Context;

    invoke-static {v1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const/4 v3, 0x1

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    const-string v2, "PREF:getSettingsUseLocation: %b"

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    if-nez v1, :cond_6

    const-string v1, "SCSCLocationHelper::requestPeriodicLocation: SettingsUseLocation == false!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, v0, Luy2;->f:LNw2;

    if-eqz v0, :cond_d

    const-string v1, "SettingsUseLocation == false"

    invoke-interface {v0, v1}, LNw2;->a(Ljava/lang/String;)V

    goto/16 :goto_6

    :cond_6
    const/4 v1, 0x0

    iput-boolean v1, v0, Luy2;->i:Z

    iget-object v2, v0, Luy2;->c:Landroid/location/Location;

    if-nez v2, :cond_7

    iget-object v2, v0, Luy2;->g:Landroid/content/Context;

    invoke-virtual {v0, v2}, Luy2;->c(Landroid/content/Context;)Landroid/location/Location;

    move-result-object v2

    iput-object v2, v0, Luy2;->c:Landroid/location/Location;

    :cond_7
    iget-object v2, v0, Luy2;->c:Landroid/location/Location;

    iget v4, v0, Luy2;->b:I

    iget-wide v5, v0, Luy2;->a:J

    invoke-static {v2, v4, v5, v6}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v2

    if-nez v2, :cond_8

    const/4 v2, 0x0

    iput-object v2, v0, Luy2;->c:Landroid/location/Location;

    :cond_8
    iget-object v2, v0, Luy2;->c:Landroid/location/Location;

    if-nez v2, :cond_b

    iget-object v2, v0, Luy2;->g:Landroid/content/Context;

    invoke-static {v2}, Lcom/google/android/gms/location/LocationServices;->getFusedLocationProviderClient(Landroid/content/Context;)Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v2

    invoke-interface {v2}, Lcom/google/android/gms/location/FusedLocationProviderClient;->getLastLocation()Lcom/google/android/gms/tasks/Task;

    move-result-object v2

    :cond_9
    invoke-virtual {v2}, Lcom/google/android/gms/tasks/Task;->isComplete()Z

    move-result v4

    if-nez v4, :cond_a

    const-string v4, "SCLocationHelper::requestPeriodicLocation(): task is working..."

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/16 v4, 0x3e8

    invoke-static {v4, v5}, LSw2;->m(J)V

    add-int/2addr v1, v3

    const/4 v4, 0x3

    if-le v1, v4, :cond_9

    :cond_a
    const-string v1, "SCLocationHelper::requestPeriodicLocation():getLastLocation()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-virtual {v2}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/location/Location;

    iget v2, v0, Luy2;->b:I

    iget-wide v3, v0, Luy2;->a:J

    invoke-static {v1, v2, v3, v4}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v2

    if-eqz v2, :cond_b

    const-string v2, "SCLocationHelper::requestPeriodicLocation():getLastLocation(): valid fusedLastLocation"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput-object v1, v0, Luy2;->c:Landroid/location/Location;

    :cond_b
    iget-object v1, v0, Luy2;->c:Landroid/location/Location;

    iget v2, v0, Luy2;->b:I

    iget-wide v3, v0, Luy2;->a:J

    invoke-static {v1, v2, v3, v4}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v1

    if-eqz v1, :cond_c

    iget-object v1, v0, Luy2;->c:Landroid/location/Location;

    invoke-static {v0, v1}, Luy2;->e(Luy2;Landroid/location/Location;)V

    :cond_c
    iget-object v1, v0, Luy2;->g:Landroid/content/Context;

    iget-wide v2, p0, LfV1;->b:J

    invoke-static {v0, v1, v2, v3}, Luy2;->d(Luy2;Landroid/content/Context;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :goto_5
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_d
    :goto_6
    return-void

    :pswitch_2
    iget-object v0, p0, LfV1;->d:Ljava/lang/Object;

    check-cast v0, LIw2;

    :try_start_2
    new-instance v1, Ljava/io/BufferedReader;

    new-instance v2, Ljava/io/InputStreamReader;

    iget-object v3, p0, LfV1;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Process;

    invoke-virtual {v3}, Ljava/lang/Process;->getErrorStream()Ljava/io/InputStream;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :goto_7
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_e

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v5, p0, LfV1;->b:J

    cmp-long v3, v3, v5

    if-gez v3, :cond_e

    iget-boolean v3, v0, LIw2;->a:Z

    if-eqz v3, :cond_e

    iget-object v3, v0, LIw2;->h:Ljava/util/TreeMap;

    iget-object v4, v0, LIw2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, "|"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ERROR -> ID: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, LIw2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " | "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v2, "---------------"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_7

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_e
    return-void

    :pswitch_3
    :try_start_3
    iget-wide v0, p0, LfV1;->b:J

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_8

    :catch_1
    move-exception v0

    invoke-static {}, Lcom/adjust/sdk/AdjustFactory;->getLogger()Lcom/adjust/sdk/ILogger;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "Sleep delay exception: %s"

    invoke-interface {v1, v2, v0}, Lcom/adjust/sdk/ILogger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_8
    iget-object v0, p0, LfV1;->d:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    iget-object v1, p0, LfV1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->submit(Ljava/lang/Runnable;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
