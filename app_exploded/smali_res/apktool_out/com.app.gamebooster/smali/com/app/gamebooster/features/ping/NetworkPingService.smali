.class public final Lcom/app/gamebooster/features/ping/NetworkPingService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/app/gamebooster/features/ping/NetworkPingService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "m81",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Lm81;

.field public b:Z

.field public c:I

.field public d:Z

.field public final e:Lv42;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, Lm81;

    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

    iput-object v0, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->a:Lm81;

    const/16 v0, 0x3e8

    iput v0, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->c:I

    new-instance v0, LfG;

    const/16 v1, 0x14

    invoke-direct {v0, p0, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->e:Lv42;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LTn1;)Landroid/app/Notification;
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    new-instance v2, Landroid/content/Intent;

    const-class v3, Lcom/app/gamebooster/features/ping/NetworkPingService;

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "com.app.gamebooster.STOP_NETWORK_PING"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v3, 0x0

    const/high16 v4, 0xc000000

    invoke-static {v0, v3, v2, v4}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    new-instance v2, Landroid/content/Intent;

    const-class v5, Lcom/app/gamebooster/MainActivity;

    invoke-direct {v2, v0, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {v0, v3, v2, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v2

    const-string v3, "%.1f"

    const/4 v4, 0x1

    if-eqz v1, :cond_0

    iget-object v5, v1, LTn1;->a:LSn1;

    iget-wide v5, v5, LSn1;->a:D

    iget-object v7, v1, LTn1;->b:LSn1;

    iget-wide v7, v7, LSn1;->a:D

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    invoke-static {v3, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "ms | Cloudflare: "

    const-string v8, "ms"

    const-string v9, "Google: "

    invoke-static {v9, v5, v7, v6, v8}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :cond_0
    move-object/from16 v5, p1

    :goto_0
    if-eqz v1, :cond_1

    iget-object v6, v1, LTn1;->a:LSn1;

    iget-object v7, v6, LSn1;->j:Ljava/lang/String;

    iget-object v1, v1, LTn1;->b:LSn1;

    iget-object v8, v1, LSn1;->j:Ljava/lang/String;

    iget-wide v9, v6, LSn1;->a:D

    iget-wide v11, v6, LSn1;->b:D

    iget-wide v13, v6, LSn1;->c:D

    iget v15, v6, LSn1;->h:I

    iget v4, v6, LSn1;->i:I

    move-object/from16 v16, v5

    iget v5, v6, LSn1;->d:I

    iget-object v6, v6, LSn1;->k:Ljava/lang/String;

    move-wide/from16 v17, v9

    iget-wide v9, v1, LSn1;->a:D

    move-wide/from16 v19, v9

    iget-wide v9, v1, LSn1;->b:D

    move-wide/from16 v21, v9

    iget-wide v9, v1, LSn1;->c:D

    move-wide/from16 v23, v9

    iget v9, v1, LSn1;->h:I

    iget v10, v1, LSn1;->i:I

    move-wide/from16 v25, v11

    iget v11, v1, LSn1;->d:I

    iget-object v1, v1, LSn1;->k:Ljava/lang/String;

    const v12, 0x7f13011d

    move-wide/from16 v27, v13

    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static/range {v17 .. v18}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v14

    filled-new-array {v14}, [Ljava/lang/Object;

    move-result-object v14

    const/4 v12, 0x1

    invoke-static {v14, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v14

    invoke-static {v3, v14}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    const v12, 0x7f13011e

    move-object/from16 v17, v2

    invoke-virtual {v0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static/range {v25 .. v26}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v18

    filled-new-array/range {v18 .. v18}, [Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v18, v1

    const/4 v1, 0x1

    invoke-static {v12, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v12

    invoke-static {v3, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const v1, 0x7f13011c

    move/from16 v26, v11

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v11

    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v27

    filled-new-array/range {v27 .. v27}, [Ljava/lang/Object;

    move-result-object v1

    move/from16 v27, v9

    const/4 v9, 0x1

    invoke-static {v1, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const v9, 0x7f130121

    move/from16 v29, v10

    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    const v9, 0x7f130123

    move-object/from16 v30, v6

    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    const v9, 0x7f13011d

    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static/range {v19 .. v20}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v19

    move-object/from16 p2, v9

    filled-new-array/range {v19 .. v19}, [Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v19, v8

    const/4 v8, 0x1

    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v9

    invoke-static {v3, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    const v8, 0x7f13011e

    invoke-virtual {v0, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-static/range {v21 .. v22}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v20

    move-object/from16 v21, v8

    filled-new-array/range {v20 .. v20}, [Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v20, v9

    const/4 v9, 0x1

    invoke-static {v8, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    const v9, 0x7f13011c

    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static/range {v23 .. v24}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v22

    move-object/from16 v23, v9

    filled-new-array/range {v22 .. v22}, [Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v22, v8

    const/4 v8, 0x1

    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v9

    invoke-static {v3, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const v8, 0x7f130121

    invoke-virtual {v0, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    const v9, 0x7f130123

    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    const-string v0, "Google ("

    move-object/from16 v24, v9

    const-string v9, "):\n  "

    move-object/from16 v25, v8

    const-string v8, " "

    invoke-static {v0, v7, v9, v13, v8}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, "ms\n  "

    invoke-static {v0, v14, v7, v2, v8}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "%\n  "

    invoke-static {v0, v12, v2, v11, v8}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0, v1, v7, v10, v8}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "/"

    const-string v10, "\n  "

    invoke-static {v4, v15, v1, v10, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v4, "\n  Protocol: "

    invoke-static {v5, v6, v8, v4, v0}, Lvk;->s(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v5, "\n\nCloudflare ("

    move-object/from16 v6, v19

    move-object/from16 v11, v30

    invoke-static {v0, v11, v5, v6, v9}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v5, p2

    move-object/from16 v6, v20

    invoke-static {v0, v5, v8, v6, v7}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v5, v21

    move-object/from16 v6, v22

    invoke-static {v0, v5, v8, v6, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v2, v23

    invoke-static {v0, v2, v8, v3, v7}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v3, v25

    move/from16 v2, v29

    invoke-static {v2, v3, v8, v1, v0}, Lvk;->s(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    move/from16 v1, v27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v24

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v26

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object/from16 v17, v2

    move-object/from16 v16, v5

    move-object/from16 v0, v16

    :goto_1
    new-instance v1, LV91;

    const-string v2, "network_ping_channel"

    move-object/from16 v3, p0

    invoke-direct {v1, v3, v2}, LV91;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static/range {p1 .. p1}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, v1, LV91;->e:Ljava/lang/CharSequence;

    invoke-static/range {v16 .. v16}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, v1, LV91;->f:Ljava/lang/CharSequence;

    iget-object v2, v1, LV91;->w:Landroid/app/Notification;

    const v4, 0x7f08022d

    iput v4, v2, Landroid/app/Notification;->icon:I

    const/4 v2, 0x2

    const/4 v8, 0x1

    invoke-virtual {v1, v2, v8}, LV91;->d(IZ)V

    const/4 v2, -0x1

    iput v2, v1, LV91;->j:I

    const-string v2, "service"

    iput-object v2, v1, LV91;->p:Ljava/lang/String;

    move-object/from16 v2, v17

    iput-object v2, v1, LV91;->g:Landroid/app/PendingIntent;

    new-instance v2, LT91;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, LT91;-><init>(I)V

    invoke-static {v0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v2, LT91;->f:Ljava/lang/Object;

    invoke-virtual {v1, v2}, LV91;->f(LW91;)V

    invoke-virtual {v1}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final b()V
    .locals 3

    iget-boolean v0, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->b:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "NetworkPingService"

    const-string v1, "Stopping ping"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->b:Z

    sget-object v0, Le81;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSG;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-static {v1, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    sget-object v0, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSG;

    if-eqz v1, :cond_2

    invoke-static {v1, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    iget-object p1, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->a:Lm81;

    return-object p1
.end method

.method public final onCreate()V
    .locals 4

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    new-instance v0, Landroid/app/NotificationChannel;

    const-string v1, "ICMP Ping Monitor"

    const/4 v2, 0x2

    const-string v3, "network_ping_channel"

    invoke-direct {v0, v3, v1, v2}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    const v1, 0x7f13011f

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    iget-object v1, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->e:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    invoke-virtual {v1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    const-string v0, "NetworkPingService"

    const-string v1, "Service created"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    invoke-virtual {p0}, Lcom/app/gamebooster/features/ping/NetworkPingService;->b()V

    const-string v0, "NetworkPingService"

    const-string v1, "Service destroyed"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 10

    const-string p2, "NetworkPingService"

    const/4 p3, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    const v3, 0x7f130124

    :try_start_0
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    const-string v4, "getString(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0, v1}, Lcom/app/gamebooster/features/ping/NetworkPingService;->a(Ljava/lang/String;LTn1;)Landroid/app/Notification;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    const-string v4, "Failed to build ping notification, using minimal fallback."

    invoke-static {p2, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, LV91;

    const-string v4, "network_ping_channel"

    invoke-direct {v0, p0, v4}, LV91;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    iput-object v3, v0, LV91;->e:Ljava/lang/CharSequence;

    iget-object v3, v0, LV91;->w:Landroid/app/Notification;

    const v4, 0x7f08022d

    iput v4, v3, Landroid/app/Notification;->icon:I

    invoke-virtual {v0, p3, v2}, LV91;->d(IZ)V

    const/4 v3, -0x1

    iput v3, v0, LV91;->j:I

    const-string v3, "service"

    iput-object v3, v0, LV91;->p:Ljava/lang/String;

    invoke-virtual {v0}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    const-string v3, "build(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    :try_start_1
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1d

    if-lt v3, v4, :cond_0

    invoke-static {p0, v0}, LOX0;->p(Lcom/app/gamebooster/features/ping/NetworkPingService;Landroid/app/Notification;)V

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto/16 :goto_6

    :cond_0
    const/16 v3, 0x3e9

    invoke-virtual {p0, v3, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_1
    move-object v0, v1

    :goto_2
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, -0x69cff7d7

    if-eq v3, v4, :cond_2

    goto :goto_3

    :cond_2
    const-string v3, "com.app.gamebooster.STOP_NETWORK_PING"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/app/gamebooster/features/ping/NetworkPingService;->b()V

    invoke-virtual {p0, v2}, Landroid/app/Service;->stopForeground(Z)V

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return p3

    :cond_3
    :goto_3
    iget-boolean p3, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->b:Z

    if-nez p3, :cond_9

    const/16 p3, 0x3e8

    if-eqz p1, :cond_4

    const-string v0, "intervalMillis"

    invoke-virtual {p1, v0, p3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p3

    :cond_4
    iput p3, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->c:I

    const/4 p3, 0x0

    if-eqz p1, :cond_5

    const-string v0, "forceTcp"

    invoke-virtual {p1, v0, p3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    :cond_5
    iput-boolean p3, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->d:Z

    iget-boolean p1, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->b:Z

    if-eqz p1, :cond_6

    const-string p1, "Ping already running"

    invoke-static {p2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_5

    :cond_6
    iput-boolean v2, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->b:Z

    invoke-static {p0}, Lbv2;->v(Landroid/content/ContextWrapper;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_7

    const-string p1, "not detected"

    goto :goto_4

    :cond_7
    move-object p1, v6

    :goto_4
    const-string p3, "Starting continuous ping \u2014 Google: 8.8.8.8, Cloudflare: 1.1.1.1, Gateway: "

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p1, Le81;->a:LT41;

    iget v8, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->c:I

    iget-boolean v5, p0, Lcom/app/gamebooster/features/ping/NetworkPingService;->d:Z

    new-instance v7, LjV0;

    const/16 p1, 0xa

    invoke-direct {v7, p0, p1}, LjV0;-><init>(Ljava/lang/Object;I)V

    sget-object p1, Le81;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LSG;

    if-eqz p2, :cond_8

    invoke-static {p2, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :cond_8
    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p3

    invoke-virtual {p2, p3}, Lr0;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v3, La81;

    const/4 v9, 0x0

    invoke-direct/range {v3 .. v9}, La81;-><init>(LuF;ZLjava/lang/String;LjV0;ILyF;)V

    const/4 p1, 0x3

    invoke-static {v4, v1, v1, v3, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    new-instance p2, LjV0;

    const/16 p3, 0x9

    invoke-direct {p2, v4, p3}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    :cond_9
    :goto_5
    return v2

    :goto_6
    const-string v0, "Failed to enter foreground. Stopping service."

    invoke-static {p2, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-static {}, Lng;->b()LQp0;

    move-result-object p2

    new-instance v0, LNp0;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_a

    const-string p1, "It was not possible to start the service in the foreground."

    :cond_a
    const-string v1, "ICMP_PING_SERVICE_FOREGROUND_FAILED"

    invoke-direct {v0, v1, p1}, LNp0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p2, LQp0;->a:LpT1;

    invoke-virtual {p1, v0}, LpT1;->b(Ljava/lang/Object;)Z

    :try_start_2
    invoke-virtual {p0, v2}, Landroid/app/Service;->stopForeground(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_7
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return p3
.end method
