.class public final LNy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltx2;


# instance fields
.field public a:J

.field public b:I

.field public c:Landroid/location/Location;

.field public d:Landroid/location/LocationManager;

.field public e:LDh2;

.field public f:LNw2;

.field public g:Landroid/content/Context;

.field public h:Z

.field public i:LJy2;


# direct methods
.method public static c(LNy2;Landroid/content/Context;J)V
    .locals 7

    iget-object v5, p0, LNy2;->i:LJy2;

    const-string v0, "SCOldLocationManagerHelper::requestLocationManagerLocation()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "location"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/LocationManager;

    iput-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    const-string v1, "gps"

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v0

    iget-object v1, p0, LNy2;->d:Landroid/location/LocationManager;

    const-string v2, "network"

    invoke-virtual {v1, v2}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "SCOldLocationManagerHelper:: isGPSEnabled -> "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " | isNetworkEnabled -> "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-nez v0, :cond_1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Disabled GPS and/or Network provides"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_1
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    iget-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    invoke-static {p1}, Ldy;->o(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-static {v0, p2, p3, v1, v5}, Lwt2;->k(Landroid/location/LocationManager;JLjava/util/concurrent/Executor;LJy2;)V

    iget-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    invoke-static {p1}, Ldy;->o(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-static {v0, p2, p3, p1, v5}, Lwt2;->s(Landroid/location/LocationManager;JLjava/util/concurrent/Executor;LJy2;)V

    return-void

    :cond_2
    iget-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    const-string v1, "gps"

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    const/4 v4, 0x0

    move-wide v2, p2

    invoke-virtual/range {v0 .. v6}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V

    iget-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    const-string v1, "network"

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    const/4 v4, 0x0

    invoke-virtual/range {v0 .. v6}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iget-object p2, p0, LNy2;->f:LNw2;

    const-string p3, "FATAL ERROR: "

    if-eqz p2, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, LNw2;->a(Ljava/lang/String;)V

    :cond_3
    iget-object p2, p0, LNy2;->e:LDh2;

    if-eqz p2, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, LDh2;->a(Ljava/lang/String;)V

    :cond_4
    invoke-virtual {p0}, LNy2;->a()V

    return-void
.end method

.method public static d(LNy2;Landroid/location/Location;)V
    .locals 2

    const-string v0, "Location -> "

    monitor-enter p0

    :try_start_0
    const-string v1, "==== NEW LOCATION! ===="

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput-object p1, p0, LNy2;->c:Landroid/location/Location;

    iget-object v0, p0, LNy2;->f:LNw2;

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

.method public static e(Landroid/location/Location;IJ)Z
    .locals 5

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroid/location/Location;->getElapsedRealtimeNanos()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v1

    invoke-virtual {p0}, Landroid/location/Location;->getElapsedRealtimeNanos()J

    move-result-wide v3

    sub-long/2addr v1, v3

    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v0

    goto :goto_0

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    move-result-wide v2

    sub-long/2addr v0, v2

    :goto_0
    invoke-virtual {p0}, Landroid/location/Location;->getAccuracy()F

    move-result p0

    int-to-float p1, p1

    cmpg-float p0, p0, p1

    if-gez p0, :cond_2

    cmp-long p0, v0, p2

    if-gez p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 3
    const-string v0, "SCOldLocationManagerHelper:stopLocationUpdates()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LNy2;->e:LDh2;

    .line 5
    iput-object v0, p0, LNy2;->f:LNw2;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LNy2;->h:Z

    .line 7
    iget-object v0, p0, LNy2;->d:Landroid/location/LocationManager;

    if-eqz v0, :cond_0

    .line 8
    iget-object v1, p0, LNy2;->i:LJy2;

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V

    :cond_0
    return-void
.end method

.method public final a(JLNw2;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, LfV1;

    const/4 v6, 0x3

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

    const-string v0, "SCOldLocationManagerHelper:requestOneTimeLocation()"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iput-object p1, p0, LNy2;->e:LDh2;

    new-instance p1, LCY1;

    invoke-direct {p1, p0}, LCY1;-><init>(Ljava/lang/Object;)V

    const-wide/16 v0, 0x7d0

    invoke-virtual {p0, v0, v1, p1}, LNy2;->a(JLNw2;)V

    return-void
.end method
