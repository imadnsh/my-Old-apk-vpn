.class public final Lcom/app/gamebooster/turbomodule/localnotifications/LocalNotificationWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/localnotifications/LocalNotificationWorker;",
        "Landroidx/work/Worker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "params",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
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


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final doWork()LAP0;
    .locals 13

    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "title"

    invoke-virtual {v0, v1}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_0
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "body"

    invoke-virtual {v0, v1}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_1

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_1
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "deeplink"

    invoke-virtual {v0, v1}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const-string v0, ""

    :cond_2
    move-object v10, v0

    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "tap_notification_id"

    invoke-virtual {v0, v1}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_3
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v1

    const-string v2, "owner_user_id"

    invoke-virtual {v1, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_4

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_4
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v2

    const-string v3, "source"

    invoke-virtual {v2, v3}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_5

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_5
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v2

    const-string v3, "notification_type"

    invoke-virtual {v2, v3}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_6

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_6
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v11, "getApplicationContext(...)"

    invoke-static {v2, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "notification"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/app/NotificationManager;

    const-string v3, "appRN"

    invoke-virtual {v2, v3}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v8

    if-eqz v8, :cond_7

    goto :goto_0

    :cond_7
    new-instance v8, Landroid/app/NotificationChannel;

    const-string v9, "app Notifications"

    const/4 v12, 0x4

    invoke-direct {v8, v3, v9, v12}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    invoke-virtual {v2, v8}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    const-string v2, "NotificationHelper"

    const-string v3, "Channel created \u2014 id=appRN"

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    const-string v2, "local-scheduled"

    invoke-static {v2, v1, v0}, LGj1;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v4

    move-object v9, v5

    move-object v4, v0

    move-object v5, v1

    invoke-static/range {v2 .. v10}, LGj1;->a(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v6

    move v0, v3

    move-object v4, v8

    move-object v5, v9

    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lsa1;

    const-string v3, "appRN"

    const/16 v7, 0x18

    invoke-direct/range {v2 .. v7}, Lsa1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;I)V

    invoke-static {v1, v0, v2}, LYI;->G(Landroid/content/Context;ILsa1;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_8
    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0
.end method
