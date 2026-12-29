.class public final Ly4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, Ly4;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/adjust/sdk/SdkClickHandler;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Ly4;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly4;->d:Ljava/lang/Object;

    iput-object p2, p0, Ly4;->c:Ljava/lang/Object;

    iput-object p3, p0, Ly4;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Ly4;->a:I

    iput-object p1, p0, Ly4;->d:Ljava/lang/Object;

    iput-object p2, p0, Ly4;->b:Ljava/lang/Object;

    iput-object p3, p0, Ly4;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 3
    iput p5, p0, Ly4;->a:I

    iput-object p1, p0, Ly4;->b:Ljava/lang/Object;

    iput-object p2, p0, Ly4;->c:Ljava/lang/Object;

    iput-object p3, p0, Ly4;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lrs1;LRZ1;LpI1;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, Ly4;->a:I

    const-string v0, "processor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Ly4;->b:Ljava/lang/Object;

    .line 7
    iput-object p2, p0, Ly4;->c:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Ly4;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, Ly4;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v1, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    iget-object v2, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v2, Lrl0;

    const-string v3, "HsdpClientImpl"

    :try_start_0
    iget-object v4, v0, LsB2;->b:LGB2;

    iget-object v4, v4, LGB2;->k:Landroid/os/IInterface;

    check-cast v4, LaC2;

    if-nez v4, :cond_0

    goto :goto_3

    :cond_0
    iget-object v5, v0, LsB2;->a:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LNB2;

    new-instance v8, LMr1;

    iget-object v9, v7, LNB2;->a:Ljava/lang/String;

    iget-object v10, v7, LNB2;->b:Ljava/lang/String;

    iget-object v11, v7, LNB2;->c:Ljava/util/Map;

    invoke-static {v9, v10, v11}, LXo2;->e(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/net/Uri;

    move-result-object v10

    invoke-virtual {v10}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v7, v7, LNB2;->d:Landroid/os/IBinder;

    invoke-direct {v8, v9, v10, v7}, LMr1;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;)V

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_1
    new-instance v1, LmB2;

    invoke-direct {v1, v0, v2}, LmB2;-><init>(LsB2;Lrl0;)V

    check-cast v4, LUB2;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    invoke-static {v0, v1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzd(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 v1, 0x1

    invoke-virtual {v4, v1, v0}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :goto_1
    const-string v1, "Failed to call hsdpService.prewarm"

    invoke-static {v3, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_3

    :goto_2
    const-string v1, "hsdpService is dead"

    invoke-static {v3, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_3
    return-void

    :pswitch_0
    iget-object v0, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    iget-object v1, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v1, LnC2;

    iget-object v2, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v2, LiC2;

    :try_start_1
    iget-object v1, v1, LnC2;->a:LGB2;

    if-eqz v1, :cond_3

    iget-object v1, v1, LGB2;->k:Landroid/os/IInterface;

    check-cast v1, LIB2;

    if-nez v1, :cond_2

    goto :goto_5

    :cond_2
    check-cast v1, LhB2;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v3

    invoke-static {v3, v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzc(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzd(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V

    goto :goto_5

    :catch_2
    move-exception v0

    goto :goto_4

    :cond_3
    const/4 v0, 0x0

    throw v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    :goto_4
    const-string v1, "HpoaClientImpl"

    const-string v2, "Failed to call hpoaService.startSession"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_5
    return-void

    :pswitch_1
    :try_start_2
    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v0, [Landroid/os/Looper;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v0, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v0, Landroid/telephony/TelephonyManager;

    new-instance v1, LSj1;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, LSj1;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    :catch_3
    return-void

    :pswitch_2
    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LzX1;

    iget-object v0, v1, LzX1;->a:Ljava/lang/Object;

    check-cast v0, Lt62;

    :try_start_3
    iget-object v2, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v2, LzF;

    iget-object v3, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v3, Lt62;

    invoke-interface {v2, v3}, LzF;->a(Lt62;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lt62;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_6

    :cond_4
    new-instance v2, Ljava/lang/IllegalStateException;

    const-string v3, "Cannot set the result of a completed task."

    invoke-direct {v2, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    :catch_4
    move-exception v0

    invoke-virtual {v1, v0}, LzX1;->b(Ljava/lang/Exception;)V

    goto :goto_6

    :catch_5
    invoke-virtual {v0}, Lt62;->f()Z

    move-result v0

    if-eqz v0, :cond_5

    :goto_6
    return-void

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot cancel a completed task."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_3
    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v0, Lrs1;

    iget-object v1, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v1, LRZ1;

    iget-object v2, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v2, LpI1;

    invoke-virtual {v0, v1, v2}, Lrs1;->i(LRZ1;LpI1;)Z

    return-void

    :pswitch_4
    iget-object v0, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/SdkClickHandler;

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->a(Lcom/adjust/sdk/SdkClickHandler;)Ljava/lang/ref/WeakReference;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adjust/sdk/IActivityHandler;

    if-nez v1, :cond_6

    goto :goto_7

    :cond_6
    iget-object v2, p0, Ly4;->c:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    iget-object v2, p0, Ly4;->b:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Ljava/lang/String;

    invoke-interface {v1}, Lcom/adjust/sdk/IActivityHandler;->getActivityState()Lcom/adjust/sdk/ActivityState;

    move-result-object v5

    invoke-interface {v1}, Lcom/adjust/sdk/IActivityHandler;->getAdjustConfig()Lcom/adjust/sdk/AdjustConfig;

    move-result-object v6

    invoke-interface {v1}, Lcom/adjust/sdk/IActivityHandler;->getDeviceInfo()Lcom/adjust/sdk/DeviceInfo;

    move-result-object v7

    invoke-interface {v1}, Lcom/adjust/sdk/IActivityHandler;->getGlobalParameters()Lcom/adjust/sdk/GlobalParameters;

    move-result-object v8

    invoke-interface {v1}, Lcom/adjust/sdk/IActivityHandler;->getFirstSessionDelayManager()Lcom/adjust/sdk/h;

    move-result-object v9

    invoke-static/range {v3 .. v9}, Lcom/adjust/sdk/PackageFactory;->buildPreinstallSdkClickPackage(Ljava/lang/String;Ljava/lang/String;Lcom/adjust/sdk/ActivityState;Lcom/adjust/sdk/AdjustConfig;Lcom/adjust/sdk/DeviceInfo;Lcom/adjust/sdk/GlobalParameters;Lcom/adjust/sdk/h;)Lcom/adjust/sdk/ActivityPackage;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adjust/sdk/SdkClickHandler;->sendSdkClick(Lcom/adjust/sdk/ActivityPackage;)V

    :goto_7
    return-void

    :pswitch_5
    :try_start_4
    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v0, LWb0;

    invoke-virtual {v0}, LWb0;->call()Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6

    goto :goto_8

    :catch_6
    const/4 v0, 0x0

    :goto_8
    iget-object v1, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v1, LXb0;

    iget-object v2, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v2, Landroid/os/Handler;

    new-instance v3, Lp80;

    const/16 v4, 0x8

    const/4 v5, 0x0

    invoke-direct {v3, v1, v5, v0, v4}, Lp80;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_6
    iget-object v0, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v0, LEl0;

    iget-object v1, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v1, LDl0;

    iget-object v2, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v2, LQz0;

    const/4 v3, 0x0

    :try_start_5
    iget-object v4, v1, LI5;->e:Ljava/lang/Object;

    check-cast v4, Lvs1;

    check-cast v4, LDm;

    iget-object v4, v4, LDm;->a:LIr0;

    iget-object v4, v4, LIr0;->b:Landroid/net/Uri;

    const/4 v5, 0x5

    invoke-virtual {v0, v4, v5}, LEl0;->t0(Landroid/net/Uri;I)Ljava/net/HttpURLConnection;

    move-result-object v4
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_9
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    iget-object v0, v0, LEl0;->i:Lcom/facebook/common/time/RealtimeSinceBootClock;

    invoke-interface {v0}, LM11;->now()J

    move-result-wide v5

    iput-wide v5, v1, LDl0;->h:J

    if-eqz v4, :cond_7

    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v3

    const/4 v0, -0x1

    invoke-virtual {v2, v0, v3}, LQz0;->z(ILjava/io/InputStream;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_7
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_9

    :catchall_0
    move-exception v0

    goto :goto_d

    :catch_7
    move-exception v0

    goto :goto_b

    :cond_7
    :goto_9
    if-eqz v3, :cond_8

    :try_start_7
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_8

    :catch_8
    :cond_8
    if-eqz v4, :cond_a

    :goto_a
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_c

    :catchall_1
    move-exception v0

    move-object v4, v3

    goto :goto_d

    :catch_9
    move-exception v0

    move-object v4, v3

    :goto_b
    :try_start_8
    invoke-virtual {v2, v0}, LQz0;->x(Ljava/lang/Exception;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-eqz v3, :cond_9

    :try_start_9
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_a

    :catch_a
    :cond_9
    if-eqz v4, :cond_a

    goto :goto_a

    :cond_a
    :goto_c
    return-void

    :goto_d
    if-eqz v3, :cond_b

    :try_start_a
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_b

    :catch_b
    :cond_b
    if-eqz v4, :cond_c

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_c
    throw v0

    :pswitch_7
    iget-object v0, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    iget-object v1, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iget-object v2, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_e

    iget-object v3, v1, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->d:Landroid/widget/OverScroller;

    if-eqz v3, :cond_e

    invoke-virtual {v3}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    move-result v3

    if-eqz v3, :cond_d

    iget-object v3, v1, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->d:Landroid/widget/OverScroller;

    invoke-virtual {v3}, Landroid/widget/OverScroller;->getCurrY()I

    move-result v3

    invoke-virtual {v1, v0, v2, v3}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->B(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V

    invoke-virtual {v2, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    goto :goto_e

    :cond_d
    check-cast v2, LOe;

    invoke-virtual {v1, v0, v2}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->C(Landroidx/coordinatorlayout/widget/CoordinatorLayout;LOe;)V

    iget-boolean v1, v2, LOe;->k:Z

    if-eqz v1, :cond_e

    invoke-static {v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->w(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v2, v0}, LOe;->f(Landroid/view/View;)Z

    move-result v0

    invoke-virtual {v2, v0}, LOe;->e(Z)Z

    :cond_e
    :goto_e
    return-void

    :pswitch_8
    iget-object v0, p0, Ly4;->d:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/content/BroadcastReceiver$PendingResult;

    iget-object v0, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v2, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/Intent;

    const-string v3, "Updating proxies: (BatteryNotLowProxy ("

    :try_start_b
    const-string v4, "KEY_BATTERY_NOT_LOW_PROXY_ENABLED"

    const/4 v5, 0x0

    invoke-virtual {v2, v4, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v4

    const-string v6, "KEY_BATTERY_CHARGING_PROXY_ENABLED"

    invoke-virtual {v2, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v6

    const-string v7, "KEY_STORAGE_NOT_LOW_PROXY_ENABLED"

    invoke-virtual {v2, v7, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v7

    const-string v8, "KEY_NETWORK_STATE_PROXY_ENABLED"

    invoke-virtual {v2, v8, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v2

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, "), BatteryChargingProxy ("

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, "), StorageNotLowProxy ("

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, "), NetworkStateProxy ("

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, "), "

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    sget-object v8, Landroidx/work/impl/background/systemalarm/ConstraintProxyUpdateReceiver;->a:Ljava/lang/String;

    invoke-virtual {v5, v8, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const-class v3, Landroidx/work/impl/background/systemalarm/ConstraintProxy$BatteryNotLowProxy;

    invoke-static {v0, v3, v4}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    const-class v3, Landroidx/work/impl/background/systemalarm/ConstraintProxy$BatteryChargingProxy;

    invoke-static {v0, v3, v6}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    const-class v3, Landroidx/work/impl/background/systemalarm/ConstraintProxy$StorageNotLowProxy;

    invoke-static {v0, v3, v7}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    const-class v3, Landroidx/work/impl/background/systemalarm/ConstraintProxy$NetworkStateProxy;

    invoke-static {v0, v3, v2}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    return-void

    :catchall_2
    move-exception v0

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    throw v0

    :pswitch_9
    iget-object v0, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/AsyncTaskExecutor;

    iget-object v1, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lcom/adjust/sdk/scheduler/AsyncTaskExecutor;->doInBackground([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    new-instance v2, Lpf0;

    const/16 v3, 0x15

    const/4 v4, 0x0

    invoke-direct {v2, p0, v4, v0, v3}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :pswitch_a
    iget-object v0, p0, Ly4;->d:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    iget-object v1, p0, Ly4;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/ReferrerDetails;

    iget-object v2, p0, Ly4;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/adjust/sdk/ActivityHandler;->r0(Lcom/adjust/sdk/ActivityHandler;Lcom/adjust/sdk/ReferrerDetails;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
