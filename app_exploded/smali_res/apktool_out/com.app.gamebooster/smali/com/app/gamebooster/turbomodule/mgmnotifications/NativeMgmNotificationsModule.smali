.class public final Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;
.super Lcom/app/gamebooster/turbomodule/NativeMgmNotificationsSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J7\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;",
        "Lcom/app/gamebooster/turbomodule/NativeMgmNotificationsSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "",
        "title",
        "body",
        "",
        "delaySeconds",
        "ownerUserId",
        "notificationId",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "LTi2;",
        "scheduleMgmRealtime",
        "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "showMgmDailyGGStreak",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "cancelMgmRealtime",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "cancelMgmDailyGGStreak",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "Companion",
        "f61",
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lf61;

.field public static final NAME:Ljava/lang/String; = "NativeMgmNotifications"


# instance fields
.field private final reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->Companion:Lf61;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeMgmNotificationsSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public cancelMgmDailyGGStreak(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/NotificationManager;

    const-string v1, "mgm-dailygg-singleton"

    const-string v2, "mgm_dailygg_streak"

    invoke-static {v1, v1, v2}, LGj1;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "MGM_DAILYGG_CANCEL_ERROR"

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v1, v2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public cancelMgmRealtime(Lcom/facebook/react/bridge/Promise;)V
    .locals 8

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v0

    const-string v1, "mgm_realtime"

    new-instance v2, Lhu;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v1, v3}, Lhu;-><init>(LZu2;Ljava/lang/String;Z)V

    iget-object v0, v0, LZu2;->d:Lv62;

    invoke-interface {v0, v2}, Lv62;->a(Ljava/lang/Runnable;)V

    iget-object v0, v2, Liu;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lgz2;

    const-string v0, "cancelUniqueWork(...)"

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v5, "MGM_CANCEL_WORK_FAILED"

    const-string v6, "WorkManager failed to cancel MGM realtime notification."
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v4, 0x0

    const/4 v7, 0x0

    move-object v3, p1

    :try_start_1
    invoke-static/range {v1 .. v7}, Ldv2;->c(Lcom/facebook/react/bridge/ReactApplicationContext;Lgz2;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception v0

    :goto_0
    move-object p1, v0

    goto :goto_1

    :catch_1
    move-exception v0

    move-object v3, p1

    goto :goto_0

    :goto_1
    const-string v0, "MGM_CANCEL_ERROR"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v3, v0, v1, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public scheduleMgmRealtime(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    const-string v0, "title"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "body"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "ownerUserId"

    invoke-static {p5, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "notificationId"

    invoke-static {p6, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "promise"

    invoke-static {p7, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v2, 0x0

    cmpl-double v2, p3, v2

    if-lez v2, :cond_0

    double-to-long p3, p3

    goto :goto_0

    :cond_0
    const-wide/32 p3, 0x15180

    :goto_0
    :try_start_0
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v2, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "owner_user_id"

    invoke-virtual {v2, p1, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "notification_id"

    invoke-virtual {v2, p1, p6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, LsJ;

    invoke-direct {p1, v2}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {p1}, LsJ;->e(LsJ;)[B

    new-instance p2, Ldf1;

    const-class p5, Lcom/app/gamebooster/features/mgmnotifications/MgmRealtimeWorker;

    invoke-direct {p2, p5}, LW91;-><init>(Ljava/lang/Class;)V

    sget-object p5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p2, p3, p4, p5}, LW91;->g(JLjava/util/concurrent/TimeUnit;)LW91;

    move-result-object p2

    check-cast p2, Ldf1;

    invoke-virtual {p2, p1}, LW91;->h(LsJ;)LW91;

    move-result-object p1

    check-cast p1, Ldf1;

    invoke-virtual {p1}, LW91;->b()Llv2;

    move-result-object p1

    check-cast p1, Lef1;

    iget-object p2, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p2}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object p2

    const-string p3, "mgm_realtime"

    const/4 p4, 0x1

    invoke-virtual {p2, p3, p4, p1}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    move-result-object v1

    const-string p1, "enqueueUniqueWork(...)"

    invoke-static {v1, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v4, "MGM_SCHEDULE_WORK_FAILED"

    const-string v5, "WorkManager failed to schedule MGM realtime notification."
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v3, 0x0

    const/4 v6, 0x0

    move-object v2, p7

    :try_start_1
    invoke-static/range {v0 .. v6}, Ldv2;->c(Lcom/facebook/react/bridge/ReactApplicationContext;Lgz2;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception v0

    :goto_1
    move-object p1, v0

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v2, p7

    goto :goto_1

    :goto_2
    const-string p2, "MGM_SCHEDULE_ERROR"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p3

    invoke-interface {v2, p2, p3, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public showMgmDailyGGStreak(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    const-string v0, "title"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "body"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ownerUserId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notificationId"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;->reactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v4, "mgm_dailygg_streak"

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    invoke-static/range {v1 .. v6}, Laz0;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    const/4 p1, 0x0

    invoke-interface {p5, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    const-string p2, "MGM_SHOW_ERROR"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p5, p2, p3, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
