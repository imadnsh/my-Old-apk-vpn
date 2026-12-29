.class public final Lcom/app/gamebooster/features/mgmnotifications/MgmRealtimeWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/app/gamebooster/features/mgmnotifications/MgmRealtimeWorker;",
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
    .locals 8

    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v0

    const-string v1, "title"

    invoke-virtual {v0, v1}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "MgmRealtimeWorker"

    if-nez v3, :cond_0

    const-string v1, "Missing title \u2014 aborting"

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_0
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v1

    const-string v2, "body"

    invoke-virtual {v1, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    const-string v1, "Missing body \u2014 aborting"

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_1
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v1

    const-string v2, "owner_user_id"

    invoke-virtual {v1, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_2

    const-string v1, "Missing owner user id \u2014 aborting"

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_2
    invoke-virtual {p0}, LBP0;->getInputData()LsJ;

    move-result-object v1

    const-string v2, "notification_id"

    invoke-virtual {v1, v2}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_3

    const-string v1, "Missing notification id \u2014 aborting"

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_3
    invoke-virtual {p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v0, "getApplicationContext(...)"

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "mgm_realtime"

    invoke-static/range {v2 .. v7}, Laz0;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_4
    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0
.end method
