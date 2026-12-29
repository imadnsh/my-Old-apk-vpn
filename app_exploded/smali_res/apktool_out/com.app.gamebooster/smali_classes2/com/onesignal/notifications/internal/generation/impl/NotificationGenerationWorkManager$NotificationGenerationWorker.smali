.class public final Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NotificationGenerationWorker"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;",
        "Landroidx/work/CoroutineWorker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParams",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "com.onesignal.notifications"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerParams"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final doWork(LyF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "Error occurred doing work for job with id: "

    const-string v3, "NotificationWorker running doWork with data: "

    instance-of v4, v0, Lcom/onesignal/notifications/internal/generation/impl/a;

    if-eqz v4, :cond_0

    move-object v4, v0

    check-cast v4, Lcom/onesignal/notifications/internal/generation/impl/a;

    iget v5, v4, Lcom/onesignal/notifications/internal/generation/impl/a;->i:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lcom/onesignal/notifications/internal/generation/impl/a;->i:I

    :goto_0
    move-object v12, v4

    goto :goto_1

    :cond_0
    new-instance v4, Lcom/onesignal/notifications/internal/generation/impl/a;

    invoke-direct {v4, v1, v0}, Lcom/onesignal/notifications/internal/generation/impl/a;-><init>(Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->g:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->i:I

    const-string v6, "getApplicationContext(...)"

    const/4 v7, 0x1

    const/4 v8, 0x2

    if-eqz v5, :cond_3

    if-eq v5, v7, :cond_2

    if-ne v5, v8, :cond_1

    iget-object v3, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->f:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v5, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->f:Ljava/lang/Object;

    check-cast v5, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->f:Ljava/lang/Object;

    iput v7, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->i:I

    invoke-static {v0, v12}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_4

    goto/16 :goto_3

    :cond_4
    move-object v5, v1

    :goto_2
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v7, 0x0

    if-nez v0, :cond_5

    const-string v0, "NotificationWorker skipped due to failed OneSignal initialization"

    invoke-static {v0, v7}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_5
    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object v0

    const-class v9, LCn0;

    invoke-interface {v0, v9}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCn0;

    invoke-virtual {v5}, LBP0;->getInputData()LsJ;

    move-result-object v9

    const-string v10, "getInputData(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "os_notif_id"

    invoke-virtual {v9, v10}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_6

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    return-object v0

    :cond_6
    :try_start_1
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v3, "android_notif_id"

    const/4 v7, 0x0

    invoke-virtual {v9, v3, v7}, LsJ;->c(Ljava/lang/String;I)I

    move-result v7

    new-instance v3, Lorg/json/JSONObject;

    const-string v10, "json_payload"

    invoke-virtual {v9, v10}, LsJ;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v3, v10}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v10, "timestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    const-wide/16 v16, 0x3e8

    div-long v14, v14, v16

    iget-object v11, v9, LsJ;->a:Ljava/util/HashMap;

    invoke-virtual {v11, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Ljava/lang/Long;

    if-eqz v11, :cond_7

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v14

    :cond_7
    move-wide v10, v14

    invoke-virtual {v5}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;->a:Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;->a(LsJ;)LYb1;

    move-result-object v9

    iput-object v13, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->f:Ljava/lang/Object;

    iput v8, v12, Lcom/onesignal/notifications/internal/generation/impl/a;->i:I

    check-cast v0, Lqa1;

    move-object v8, v3

    move-object v6, v5

    move-object v5, v0

    invoke-virtual/range {v5 .. v12}, Lqa1;->e(Landroid/content/Context;ILorg/json/JSONObject;LYb1;JLAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v4, :cond_8

    :goto_3
    return-object v4

    :cond_8
    move-object v3, v13

    :goto_4
    :try_start_2
    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-object v2, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;->a:Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;->b(Ljava/lang/String;)V

    return-object v0

    :goto_5
    move-object v3, v13

    goto :goto_8

    :goto_6
    move-object v3, v13

    goto :goto_7

    :catchall_1
    move-exception v0

    goto :goto_5

    :catch_1
    move-exception v0

    goto :goto_6

    :goto_7
    :try_start_3
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    sget-object v2, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;->a:Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;->b(Ljava/lang/String;)V

    return-object v0

    :goto_8
    sget-object v2, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;->a:Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$a;->b(Ljava/lang/String;)V

    throw v0
.end method
