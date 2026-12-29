.class public final LQh0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/location/LocationListener;
.implements LVl0;
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQh0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:LQh0;

.field public final c:Lcom/google/android/gms/common/api/GoogleApiClient;

.field public final d:Lum0;

.field public final e:Ljava/lang/Object;

.field public f:Z


# direct methods
.method public constructor <init>(LWl0;LQh0;Lcom/google/android/gms/common/api/GoogleApiClient;Lum0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_parent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "googleApiClient"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_fusedLocationApiWrapper"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQh0$d;->a:LWl0;

    iput-object p2, p0, LQh0$d;->b:LQh0;

    iput-object p3, p0, LQh0$d;->c:Lcom/google/android/gms/common/api/GoogleApiClient;

    iput-object p4, p0, LQh0$d;->d:Lum0;

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LQh0$d;->e:Ljava/lang/Object;

    invoke-virtual {p3}, Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z

    move-result p2

    if-eqz p2, :cond_0

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LQh0$d;->c(Z)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "googleApiClient not connected, cannot listen!"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final c(Z)V
    .locals 6

    iget-object v0, p0, LQh0$d;->c:Lcom/google/android/gms/common/api/GoogleApiClient;

    invoke-virtual {v0}, Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string p1, "Attempt to refresh location request but not currently connected!"

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    iget-object v0, p0, LQh0$d;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    const-wide/32 v2, 0x41eb0

    goto :goto_0

    :cond_1
    const-wide/32 v2, 0x8b290

    :goto_0
    invoke-static {}, Lcom/google/android/gms/location/LocationRequest;->create()Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setFastestInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setInterval(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    long-to-double v2, v2

    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v2, v4

    double-to-long v2, v2

    invoke-virtual {v0, v2, v3}, Lcom/google/android/gms/location/LocationRequest;->setMaxWaitTime(J)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    const/16 v2, 0x66

    invoke-virtual {v0, v2}, Lcom/google/android/gms/location/LocationRequest;->setPriority(I)Lcom/google/android/gms/location/LocationRequest;

    move-result-object v0

    iget-object v2, p0, LQh0$d;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-boolean v3, p0, LQh0$d;->f:Z

    if-eqz v3, :cond_2

    if-nez p1, :cond_5

    iget-object p1, p0, LQh0$d;->d:Lum0;

    iget-object v3, p0, LQh0$d;->c:Lcom/google/android/gms/common/api/GoogleApiClient;

    check-cast p1, Lmf0;

    invoke-virtual {p1, v3, p0}, Lmf0;->a(Lcom/google/android/gms/common/api/GoogleApiClient;LQh0$d;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_2
    :goto_1
    const-string p1, "GMSLocationController GoogleApiClient requestLocationUpdates!"

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, LQh0$d;->c:Lcom/google/android/gms/common/api/GoogleApiClient;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    :try_start_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v3

    if-nez v3, :cond_3

    invoke-static {}, Landroid/os/Looper;->prepare()V

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z

    move-result v3

    if-eqz v3, :cond_4

    sget-object v3, Lcom/google/android/gms/location/LocationServices;->FusedLocationApi:Lcom/google/android/gms/location/FusedLocationProviderApi;

    invoke-interface {v3, p1, v0, p0}, Lcom/google/android/gms/location/FusedLocationProviderApi;->requestLocationUpdates(Lcom/google/android/gms/common/api/GoogleApiClient;Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/location/LocationListener;)Lcom/google/android/gms/common/api/PendingResult;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v1, 0x1

    goto :goto_4

    :goto_3
    :try_start_2
    const-string v0, "FusedLocationApi.requestLocationUpdates failed!"

    invoke-static {v0, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_4
    iput-boolean v1, p0, LQh0$d;->f:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_5
    monitor-exit v2

    return-void

    :goto_5
    monitor-exit v2

    throw p1
.end method

.method public final close()V
    .locals 3

    iget-object v0, p0, LQh0$d;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    iget-object v0, p0, LQh0$d;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LQh0$d;->f:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, LQh0$d;->d:Lum0;

    iget-object v2, p0, LQh0$d;->c:Lcom/google/android/gms/common/api/GoogleApiClient;

    check-cast v1, Lmf0;

    invoke-virtual {v1, v2, p0}, Lmf0;->a(Lcom/google/android/gms/common/api/GoogleApiClient;LQh0$d;)V

    const/4 v1, 0x0

    iput-boolean v1, p0, LQh0$d;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final g()V
    .locals 2

    sget-object v0, LfS0;->DEBUG:LfS0;

    const-string v1, "LocationUpdateListener.onUnfocused()"

    invoke-static {v0, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LQh0$d;->c(Z)V

    return-void
.end method

.method public final onLocationChanged(Landroid/location/Location;)V
    .locals 2

    const-string v0, "location"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GMSLocationController onLocationChanged: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LQh0$d;->b:LQh0;

    invoke-static {v0, p1}, LQh0;->a(LQh0;Landroid/location/Location;)V

    return-void
.end method

.method public final p(Z)V
    .locals 1

    sget-object p1, LfS0;->DEBUG:LfS0;

    const-string v0, "LocationUpdateListener.onFocus()"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LQh0$d;->c(Z)V

    return-void
.end method
