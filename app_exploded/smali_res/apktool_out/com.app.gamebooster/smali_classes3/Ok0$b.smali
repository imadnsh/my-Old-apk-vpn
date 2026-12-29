.class public final LOk0$b;
.super Lcom/huawei/hms/location/LocationCallback;
.source "SourceFile"

# interfaces
.implements LVl0;
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOk0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LOk0;

.field public final b:LWl0;

.field public final c:Lcom/huawei/hms/location/FusedLocationProviderClient;

.field public d:Z


# direct methods
.method public constructor <init>(LOk0;LWl0;Lcom/huawei/hms/location/FusedLocationProviderClient;)V
    .locals 1

    const-string v0, "_parent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "huaweiFusedLocationProviderClient"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/huawei/hms/location/LocationCallback;-><init>()V

    iput-object p1, p0, LOk0$b;->a:LOk0;

    iput-object p2, p0, LOk0$b;->b:LWl0;

    iput-object p3, p0, LOk0$b;->c:Lcom/huawei/hms/location/FusedLocationProviderClient;

    check-cast p2, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p2, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    invoke-virtual {p0}, LOk0$b;->c()V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 5

    iget-boolean v0, p0, LOk0$b;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LOk0$b;->c:Lcom/huawei/hms/location/FusedLocationProviderClient;

    move-object v1, p0

    check-cast v1, Lcom/huawei/hms/location/LocationCallback;

    invoke-virtual {v0, v1}, Lcom/huawei/hms/location/FusedLocationProviderClient;->removeLocationUpdates(Lcom/huawei/hms/location/LocationCallback;)Lcom/huawei/hmf/tasks/Task;

    :cond_0
    iget-object v0, p0, LOk0$b;->b:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    const-wide/32 v0, 0x41eb0

    goto :goto_0

    :cond_1
    const-wide/32 v0, 0x8b290

    :goto_0
    invoke-static {}, Lcom/huawei/hms/location/LocationRequest;->create()Lcom/huawei/hms/location/LocationRequest;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Lcom/huawei/hms/location/LocationRequest;->setFastestInterval(J)Lcom/huawei/hms/location/LocationRequest;

    move-result-object v2

    invoke-virtual {v2, v0, v1}, Lcom/huawei/hms/location/LocationRequest;->setInterval(J)Lcom/huawei/hms/location/LocationRequest;

    move-result-object v2

    long-to-double v0, v0

    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v0, v3

    double-to-long v0, v0

    invoke-virtual {v2, v0, v1}, Lcom/huawei/hms/location/LocationRequest;->setMaxWaitTime(J)Lcom/huawei/hms/location/LocationRequest;

    move-result-object v0

    const/16 v1, 0x66

    invoke-virtual {v0, v1}, Lcom/huawei/hms/location/LocationRequest;->setPriority(I)Lcom/huawei/hms/location/LocationRequest;

    move-result-object v0

    const-string v1, "HMSLocationController Huawei LocationServices requestLocationUpdates!"

    const/4 v2, 0x0

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v1, p0, LOk0$b;->c:Lcom/huawei/hms/location/FusedLocationProviderClient;

    move-object v2, p0

    check-cast v2, Lcom/huawei/hms/location/LocationCallback;

    iget-object v3, p0, LOk0$b;->a:LOk0;

    iget-object v3, v3, LOk0;->b:LOk0$a;

    invoke-virtual {v3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-virtual {v1, v0, v2, v3}, Lcom/huawei/hms/location/FusedLocationProviderClient;->requestLocationUpdates(Lcom/huawei/hms/location/LocationRequest;Lcom/huawei/hms/location/LocationCallback;Landroid/os/Looper;)Lcom/huawei/hmf/tasks/Task;

    const/4 v0, 0x1

    iput-boolean v0, p0, LOk0$b;->d:Z

    return-void
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, LOk0$b;->b:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    iget-boolean v0, p0, LOk0$b;->d:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LOk0$b;->c:Lcom/huawei/hms/location/FusedLocationProviderClient;

    move-object v1, p0

    check-cast v1, Lcom/huawei/hms/location/LocationCallback;

    invoke-virtual {v0, v1}, Lcom/huawei/hms/location/FusedLocationProviderClient;->removeLocationUpdates(Lcom/huawei/hms/location/LocationCallback;)Lcom/huawei/hmf/tasks/Task;

    :cond_0
    return-void
.end method

.method public final g()V
    .locals 2

    sget-object v0, LfS0;->DEBUG:LfS0;

    const-string v1, "LocationUpdateListener.onUnfocused()"

    invoke-static {v0, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p0}, LOk0$b;->c()V

    return-void
.end method

.method public final p(Z)V
    .locals 1

    sget-object p1, LfS0;->DEBUG:LfS0;

    const-string v0, "LocationUpdateListener.onFocus()"

    invoke-static {p1, v0}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-virtual {p0}, LOk0$b;->c()V

    return-void
.end method
