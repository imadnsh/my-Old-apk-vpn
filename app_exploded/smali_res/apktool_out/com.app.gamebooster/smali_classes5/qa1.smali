.class public final Lqa1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCn0;


# instance fields
.field public final a:LWl0;

.field public final b:LBn0;

.field public final c:LpD;

.field public final d:LPn0;

.field public final e:LSn0;

.field public final f:LFn0;

.field public final g:Lkp0;


# direct methods
.method public constructor <init>(LWl0;LBn0;LpD;LPn0;LSn0;LFn0;Lkp0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationDisplayer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dataController"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationSummaryManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_lifecycleService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqa1;->a:LWl0;

    iput-object p2, p0, Lqa1;->b:LBn0;

    iput-object p3, p0, Lqa1;->c:LpD;

    iput-object p4, p0, Lqa1;->d:LPn0;

    iput-object p5, p0, Lqa1;->e:LSn0;

    iput-object p6, p0, Lqa1;->f:LFn0;

    iput-object p7, p0, Lqa1;->g:Lkp0;

    return-void
.end method


# virtual methods
.method public final a(Lda1;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lfa1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lfa1;

    iget v1, v0, Lfa1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lfa1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lfa1;

    invoke-direct {v0, p0, p2}, Lfa1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object p2, v0, Lfa1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lfa1;->j:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lfa1;->g:Lda1;

    iget-object v2, v0, Lfa1;->f:Lqa1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p2, p1, Lda1;->d:Z

    if-nez p2, :cond_4

    goto :goto_3

    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "Marking restored or disabled notifications as dismissed: "

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Lda1;->a()I

    move-result p2

    iput-object p0, v0, Lfa1;->f:Lqa1;

    iput-object p1, v0, Lfa1;->g:Lda1;

    iput v5, v0, Lfa1;->j:I

    iget-object v2, p0, Lqa1;->d:LPn0;

    check-cast v2, Lrb1;

    invoke-virtual {v2, p2, v5, v0}, Lrb1;->h(IZLAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object v2, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_6

    iget-object p2, v2, Lqa1;->e:LSn0;

    invoke-virtual {p1}, Lda1;->a()I

    move-result p1

    iput-object v6, v0, Lfa1;->f:Lqa1;

    iput-object v6, v0, Lfa1;->g:Lda1;

    iput v4, v0, Lfa1;->j:I

    check-cast p2, Ldc1;

    invoke-virtual {p2, p1, v0}, Ldc1;->d(ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    return-object v3
.end method

.method public final b(Lda1;ZZLAF;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p4

    instance-of v3, v2, Lga1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lga1;

    iget v4, v3, Lga1;->k:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lga1;->k:I

    goto :goto_0

    :cond_0
    new-instance v3, Lga1;

    invoke-direct {v3, v1, v2}, Lga1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object v2, v3, Lga1;->i:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lga1;->k:I

    sget-object v6, LTi2;->a:LTi2;

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v5, :cond_4

    if-eq v5, v9, :cond_3

    if-eq v5, v8, :cond_2

    if-ne v5, v7, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v3, Lga1;->g:Lda1;

    iget-object v5, v3, Lga1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-boolean v0, v3, Lga1;->h:Z

    iget-object v5, v3, Lga1;->g:Lda1;

    iget-object v9, v3, Lga1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move v2, v0

    move-object v0, v5

    move-object v5, v9

    goto :goto_1

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v1, v3, Lga1;->f:Lqa1;

    iput-object v0, v3, Lga1;->g:Lda1;

    move/from16 v2, p3

    iput-boolean v2, v3, Lga1;->h:Z

    iput v9, v3, Lga1;->k:I

    move/from16 v5, p2

    invoke-virtual {v1, v0, v5, v3}, Lqa1;->f(Lda1;ZLAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_5

    goto/16 :goto_7

    :cond_5
    move-object v5, v1

    :goto_1
    if-nez v2, :cond_6

    iput-object v5, v3, Lga1;->f:Lqa1;

    iput-object v0, v3, Lga1;->g:Lda1;

    iput v8, v3, Lga1;->k:I

    invoke-virtual {v5, v0, v3}, Lqa1;->a(Lda1;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_6

    goto/16 :goto_7

    :cond_6
    :goto_2
    iget-object v2, v5, Lqa1;->f:LFn0;

    const/4 v5, 0x0

    iput-object v5, v3, Lga1;->f:Lqa1;

    iput-object v5, v3, Lga1;->g:Lda1;

    iput v7, v3, Lga1;->k:I

    check-cast v2, Lva1;

    iget-object v3, v2, Lva1;->h:LSo0;

    invoke-virtual {v0}, Lda1;->b()Ljava/lang/String;

    move-result-object v7

    check-cast v3, Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager;

    iget-object v9, v3, Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager;->b:LpD;

    invoke-virtual {v9}, LmV1;->a()LQ01;

    move-result-object v10

    check-cast v10, LoD;

    invoke-virtual {v10}, LoD;->getReceiveReceiptEnabled()Z

    move-result v10

    if-nez v10, :cond_7

    const-string v3, "sendReceiveReceipt disabled"

    invoke-static {v3, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_4

    :cond_7
    invoke-virtual {v9}, LmV1;->a()LQ01;

    move-result-object v9

    check-cast v9, LoD;

    invoke-virtual {v9}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v9

    iget-object v10, v3, Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager;->c:Lip0;

    check-cast v10, Lw22;

    iget-object v10, v10, Lw22;->e:Lq22;

    invoke-virtual {v10}, Lq22;->a()LGo0;

    move-result-object v10

    check-cast v10, Li22;

    invoke-virtual {v10}, Li22;->a()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    if-nez v11, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-nez v11, :cond_9

    :goto_3
    const-string v11, "ReceiveReceiptWorkManager: No push subscription or appId!"

    invoke-static {v11, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_9
    sget-object v11, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Ljava/util/Random;

    invoke-direct {v11}, Ljava/util/Random;-><init>()V

    const/16 v12, 0x1a

    invoke-virtual {v11, v12}, Ljava/util/Random;->nextInt(I)I

    move-result v11

    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    const-string v13, "os_notification_id"

    invoke-virtual {v12, v13, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v13, "os_app_id"

    invoke-virtual {v12, v13, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "os_subscription_id"

    invoke-virtual {v12, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v9, LsJ;

    invoke-direct {v9, v12}, LsJ;-><init>(Ljava/util/HashMap;)V

    invoke-static {v9}, LsJ;->e(LsJ;)[B

    new-instance v10, Ljava/util/LinkedHashSet;

    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {v10}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v22

    new-instance v12, LpE;

    const/4 v13, 0x2

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, -0x1

    const-wide/16 v20, -0x1

    invoke-direct/range {v12 .. v22}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    new-instance v10, Ldf1;

    const-class v13, Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager$ReceiveReceiptWorker;

    invoke-direct {v10, v13}, LW91;-><init>(Ljava/lang/Class;)V

    iget-object v13, v10, LW91;->c:Ljava/lang/Object;

    check-cast v13, Lpv2;

    iput-object v12, v13, Lpv2;->j:LpE;

    int-to-long v12, v11

    sget-object v14, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v10, v12, v13, v14}, LW91;->g(JLjava/util/concurrent/TimeUnit;)LW91;

    move-result-object v10

    check-cast v10, Ldf1;

    invoke-virtual {v10, v9}, LW91;->h(LsJ;)LW91;

    move-result-object v9

    check-cast v9, Ldf1;

    invoke-virtual {v9}, LW91;->b()Llv2;

    move-result-object v9

    check-cast v9, Lef1;

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v12, "OSReceiveReceiptController enqueueing send receive receipt work with notificationId: "

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, " and delay: "

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, " seconds"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v10, LMc1;->a:LMc1;

    iget-object v3, v3, Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager;->a:LWl0;

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v3, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10, v3}, LMc1;->a(Landroid/content/Context;)LZu2;

    move-result-object v3

    const-string v10, "_receive_receipt"

    invoke-virtual {v7, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7, v8, v9}, Landroidx/work/WorkManager;->b(Ljava/lang/String;ILef1;)Lgz2;

    :goto_4
    iget-object v3, v2, Lva1;->d:LMm0;

    invoke-virtual {v0}, Lda1;->b()Ljava/lang/String;

    move-result-object v7

    check-cast v3, Lnv0;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "InfluenceManager.onNotificationReceived(notificationId: "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v9, 0x29

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v3}, Lnv0;->g()LPv;

    move-result-object v3

    invoke-virtual {v3, v7}, LPv;->m(Ljava/lang/String;)V

    :goto_5
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    iget-object v5, v0, Lda1;->a:Lorg/json/JSONObject;

    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v5, "androidNotificationId"

    invoke-virtual {v0}, Lda1;->a()I

    move-result v0

    invoke-virtual {v3, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    sget-object v0, Lta1;->a:Lta1;

    sget-object v5, LNz0;->a:LNz0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v5, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v3

    const-string v5, "put(...)"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v2, Lva1;->b:Lkp0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v5}, Lta1;->b(Lorg/json/JSONArray;Lkp0;)LN91;

    move-result-object v0

    iget-object v0, v0, LN91;->a:LH91;

    iget-object v2, v2, Lva1;->i:LUl0;

    iget-object v3, v0, LH91;->d:Ljava/lang/String;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lta1;->d(LH91;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v3, v0}, LUl0;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_6
    if-ne v6, v4, :cond_b

    :goto_7
    return-object v4

    :cond_b
    return-object v6
.end method

.method public final c(Lda1;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lha1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lha1;

    iget v1, v0, Lha1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lha1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lha1;

    invoke-direct {v0, p0, p2}, Lha1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object p2, v0, Lha1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lha1;->i:I

    const/4 v3, 0x1

    sget-object v4, LTi2;->a:LTi2;

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lha1;->f:Lda1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p2, p1, Lda1;->c:Z

    iget-object v2, p1, Lda1;->a:Lorg/json/JSONObject;

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    const-string p2, "collapse_key"

    invoke-virtual {v2, p2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_6

    const-string v5, "do_not_collapse"

    invoke-virtual {v2, p2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v2, p2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object p1, v0, Lha1;->f:Lda1;

    iput v3, v0, Lha1;->i:I

    iget-object v2, p0, Lqa1;->d:LPn0;

    check-cast v2, Lrb1;

    invoke-virtual {v2, p2, v0}, Lrb1;->d(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    return-object v1

    :cond_5
    :goto_1
    check-cast p2, Ljava/lang/Integer;

    if-eqz p2, :cond_6

    iget-object p1, p1, Lda1;->b:LH91;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iput p2, p1, LH91;->c:I

    :cond_6
    :goto_2
    return-object v4
.end method

.method public final d(Lda1;ZLYb1;LAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    instance-of v3, v2, Lia1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lia1;

    iget v4, v3, Lia1;->j:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lia1;->j:I

    goto :goto_0

    :cond_0
    new-instance v3, Lia1;

    invoke-direct {v3, v0, v2}, Lia1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object v2, v3, Lia1;->h:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lia1;->j:I

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v5, :cond_5

    if-eq v5, v10, :cond_4

    if-eq v5, v9, :cond_3

    if-eq v5, v7, :cond_2

    if-ne v5, v6, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v8

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v8

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v8

    :cond_4
    iget-object v1, v3, Lia1;->g:Lda1;

    iget-object v3, v3, Lia1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_5
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    const/4 v2, 0x0

    if-eqz p2, :cond_a

    sget-object v5, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v11, v1, Lda1;->b:LH91;

    iget-object v11, v11, LH91;->h:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    iget-object v11, v1, Lda1;->b:LH91;

    iget-object v12, v0, Lqa1;->c:LpD;

    invoke-virtual {v12}, LmV1;->a()LQ01;

    move-result-object v12

    check-cast v12, LoD;

    invoke-virtual {v12}, LoD;->getRestoreTTLFilter()Z

    move-result v12

    if-nez v12, :cond_6

    :goto_1
    move v6, v10

    goto :goto_2

    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    const/16 v14, 0x3e8

    int-to-long v14, v14

    div-long/2addr v12, v14

    iget-wide v14, v11, LH91;->y:J

    iget v11, v11, LH91;->z:I

    int-to-long v6, v11

    add-long/2addr v14, v6

    cmp-long v6, v14, v12

    if-lez v6, :cond_7

    goto :goto_1

    :cond_7
    move v6, v2

    :goto_2
    if-nez v5, :cond_a

    if-eqz v6, :cond_a

    iput-object v0, v3, Lia1;->f:Lqa1;

    iput-object v1, v3, Lia1;->g:Lda1;

    iput v10, v3, Lia1;->j:I

    invoke-virtual {v0, v1, v3}, Lqa1;->c(Lda1;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_8

    goto/16 :goto_6

    :cond_8
    move-object v3, v0

    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Lda1;->b:LH91;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v3, v1, Lda1;->a:Lorg/json/JSONObject;

    const-string v4, "alert"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_9

    iput-boolean v10, v1, Lda1;->d:Z

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :cond_9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_a
    const/4 v5, -0x1

    if-nez p3, :cond_b

    move v6, v5

    goto :goto_4

    :cond_b
    sget-object v6, Lea1;->a:[I

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v6, v6, v7

    :goto_4
    if-eq v6, v5, :cond_10

    if-eq v6, v10, :cond_f

    if-eq v6, v9, :cond_c

    goto :goto_7

    :cond_c
    sget-object v5, Lta1;->a:Lta1;

    iget-object v6, v0, Lqa1;->a:LWl0;

    check-cast v6, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v6, v6, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lda1;->a()I

    move-result v7

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v5

    array-length v6, v5

    :goto_5
    if-ge v2, v6, :cond_e

    aget-object v9, v5, v2

    invoke-virtual {v9}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v9

    if-ne v9, v7, :cond_d

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Suppressed regroup of notification "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lda1;->a()I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", leaving it as is"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8

    :cond_d
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_e
    const/4 v2, 0x3

    iput v2, v3, Lia1;->j:I

    invoke-virtual {v0, v1, v3}, Lqa1;->g(Lda1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_11

    goto :goto_6

    :cond_f
    iput v9, v3, Lia1;->j:I

    invoke-virtual {v0, v1, v3}, Lqa1;->g(Lda1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_11

    goto :goto_6

    :cond_10
    iput-boolean v2, v1, Lda1;->d:Z

    const/4 v5, 0x4

    iput v5, v3, Lia1;->j:I

    invoke-virtual {v0, v1, v10, v2, v3}, Lqa1;->b(Lda1;ZZLAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_11

    :goto_6
    return-object v4

    :cond_11
    :goto_7
    return-object v8
.end method

.method public final e(Landroid/content/Context;ILorg/json/JSONObject;LYb1;JLAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move-object/from16 v2, p7

    instance-of v3, v2, Lja1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lja1;

    iget v4, v3, Lja1;->p:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lja1;->p:I

    goto :goto_0

    :cond_0
    new-instance v3, Lja1;

    invoke-direct {v3, v1, v2}, Lja1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object v2, v3, Lja1;->n:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lja1;->p:I

    sget-object v10, LTi2;->a:LTi2;

    const/4 v11, 0x1

    const/4 v12, 0x0

    packed-switch v5, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v10

    :pswitch_1
    iget v0, v3, Lja1;->k:I

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v9, v12

    goto/16 :goto_1b

    :pswitch_2
    iget v0, v3, Lja1;->k:I

    iget-object v5, v3, Lja1;->g:Ljava/lang/Object;

    check-cast v5, Lda1;

    iget-object v6, v3, Lja1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v13, v5

    move-object v5, v2

    goto/16 :goto_17

    :pswitch_3
    iget v0, v3, Lja1;->l:I

    iget v5, v3, Lja1;->k:I

    iget-object v6, v3, Lja1;->g:Ljava/lang/Object;

    check-cast v6, Lda1;

    iget-object v7, v3, Lja1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v2

    goto/16 :goto_15

    :pswitch_4
    iget v5, v3, Lja1;->l:I

    iget v7, v3, Lja1;->k:I

    iget-object v0, v3, Lja1;->i:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, LTE1;

    iget-object v0, v3, Lja1;->h:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, Lda1;

    iget-object v0, v3, Lja1;->g:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, LYb1;

    iget-object v15, v3, Lja1;->f:Lqa1;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_f

    :catchall_0
    move-exception v0

    goto/16 :goto_12

    :catch_0
    move-exception v0

    goto/16 :goto_13

    :pswitch_5
    iget v0, v3, Lja1;->l:I

    iget v5, v3, Lja1;->k:I

    iget-object v13, v3, Lja1;->j:Ljava/lang/Object;

    check-cast v13, LTE1;

    iget-object v14, v3, Lja1;->i:Ljava/lang/Object;

    check-cast v14, Lda1;

    iget-object v15, v3, Lja1;->h:Ljava/lang/Object;

    check-cast v15, LH91;

    iget-object v6, v3, Lja1;->g:Ljava/lang/Object;

    check-cast v6, LYb1;

    iget-object v7, v3, Lja1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v13

    move-object v13, v14

    move-object v14, v6

    move v6, v5

    move v5, v0

    goto/16 :goto_d

    :pswitch_6
    iget v5, v3, Lja1;->l:I

    iget v6, v3, Lja1;->k:I

    iget-object v0, v3, Lja1;->j:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, LTE1;

    iget-object v0, v3, Lja1;->i:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Lda1;

    iget-object v0, v3, Lja1;->h:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, LH91;

    iget-object v0, v3, Lja1;->g:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, LYb1;

    iget-object v15, v3, Lja1;->f:Lqa1;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_7

    :catchall_1
    move-exception v0

    goto/16 :goto_a

    :catch_1
    move-exception v0

    goto/16 :goto_b

    :pswitch_7
    iget v0, v3, Lja1;->l:I

    iget-wide v5, v3, Lja1;->m:J

    iget v7, v3, Lja1;->k:I

    iget-object v8, v3, Lja1;->j:Ljava/lang/Object;

    check-cast v8, LH91;

    iget-object v13, v3, Lja1;->i:Ljava/lang/Object;

    check-cast v13, LYb1;

    iget-object v14, v3, Lja1;->h:Ljava/lang/Object;

    check-cast v14, Lorg/json/JSONObject;

    iget-object v15, v3, Lja1;->g:Ljava/lang/Object;

    check-cast v15, Landroid/content/Context;

    iget-object v9, v3, Lja1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_8
    iget-wide v5, v3, Lja1;->m:J

    iget v0, v3, Lja1;->k:I

    iget-object v7, v3, Lja1;->i:Ljava/lang/Object;

    check-cast v7, LYb1;

    iget-object v8, v3, Lja1;->h:Ljava/lang/Object;

    check-cast v8, Lorg/json/JSONObject;

    iget-object v9, v3, Lja1;->g:Ljava/lang/Object;

    check-cast v9, Landroid/content/Context;

    iget-object v13, v3, Lja1;->f:Lqa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-wide/from16 v16, v5

    move-object v5, v7

    :goto_1
    move-wide/from16 v6, v16

    goto :goto_2

    :pswitch_9
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v1, v3, Lja1;->f:Lqa1;

    move-object/from16 v2, p1

    iput-object v2, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v0, v3, Lja1;->h:Ljava/lang/Object;

    move-object/from16 v5, p4

    iput-object v5, v3, Lja1;->i:Ljava/lang/Object;

    move/from16 v6, p2

    iput v6, v3, Lja1;->k:I

    move-wide/from16 v7, p5

    iput-wide v7, v3, Lja1;->m:J

    iput v11, v3, Lja1;->p:I

    iget-object v9, v1, Lqa1;->f:LFn0;

    check-cast v9, Lva1;

    invoke-virtual {v9, v0, v3}, Lva1;->c(Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_1

    goto/16 :goto_1c

    :cond_1
    move-wide/from16 v16, v7

    move-object v8, v0

    move v0, v6

    move-object v13, v9

    move-object v9, v2

    move-object v2, v13

    move-object v13, v1

    goto :goto_1

    :goto_2
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    goto/16 :goto_1d

    :cond_2
    if-eqz v5, :cond_3

    move v2, v11

    goto :goto_3

    :cond_3
    const/4 v2, 0x0

    :goto_3
    new-instance v14, LH91;

    iget-object v15, v13, Lqa1;->g:Lkp0;

    invoke-direct {v14, v12, v8, v0, v15}, LH91;-><init>(Ljava/util/List;Lorg/json/JSONObject;ILkp0;)V

    if-nez v2, :cond_6

    iput-object v13, v3, Lja1;->f:Lqa1;

    iput-object v9, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v8, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v5, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v14, v3, Lja1;->j:Ljava/lang/Object;

    iput v0, v3, Lja1;->k:I

    iput-wide v6, v3, Lja1;->m:J

    iput v2, v3, Lja1;->l:I

    const/4 v15, 0x2

    iput v15, v3, Lja1;->p:I

    iget-object v15, v13, Lqa1;->d:LPn0;

    iget-object v12, v14, LH91;->d:Ljava/lang/String;

    check-cast v15, Lrb1;

    invoke-virtual {v15, v12, v3}, Lrb1;->b(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v4, :cond_4

    goto/16 :goto_1c

    :cond_4
    move-object v15, v14

    move-object v14, v8

    move-object v8, v15

    move-object v15, v9

    move-object v9, v13

    move-object v13, v5

    move-wide v5, v6

    move v7, v0

    move v0, v2

    move-object v2, v12

    :goto_4
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_5

    goto/16 :goto_1d

    :cond_5
    move-object v2, v14

    move-object v14, v8

    move-object v8, v2

    move v2, v0

    move v0, v7

    move-wide v6, v5

    move-object v5, v13

    move-object v13, v9

    move-object v9, v15

    :cond_6
    new-instance v12, Lda1;

    invoke-direct {v12, v14, v8}, Lda1;-><init>(LH91;Lorg/json/JSONObject;)V

    new-instance v8, Ljava/lang/Long;

    invoke-direct {v8, v6, v7}, Ljava/lang/Long;-><init>(J)V

    iput-object v8, v12, Lda1;->e:Ljava/lang/Long;

    if-eqz v2, :cond_7

    move v6, v11

    goto :goto_5

    :cond_7
    const/4 v6, 0x0

    :goto_5
    iput-boolean v6, v12, Lda1;->c:Z

    new-instance v6, LTE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iput-boolean v11, v6, LTE1;->a:Z

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Fire remoteNotificationReceived with androidNotificationId: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " and restoreReason: "

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v7, 0x0

    invoke-static {v0, v7}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_2
    new-instance v0, Lqb1;

    if-eqz v2, :cond_8

    move v7, v11

    goto :goto_6

    :cond_8
    const/4 v7, 0x0

    :goto_6
    invoke-direct {v0, v9, v14, v7}, Lqb1;-><init>(Landroid/content/Context;LH91;Z)V

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, Lla1;
    :try_end_2
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    const/4 v8, 0x0

    move-object/from16 p3, v0

    move-object/from16 p4, v6

    move-object/from16 p1, v7

    move-object/from16 p6, v8

    move-object/from16 p2, v13

    move-object/from16 p5, v14

    :try_start_3
    invoke-direct/range {p1 .. p6}, Lla1;-><init>(Lqa1;Lqb1;LTE1;LH91;LyF;)V
    :try_end_3
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    move-object/from16 v0, p1

    move-object/from16 v15, p2

    move-object/from16 v7, p4

    move-object/from16 v13, p5

    :try_start_4
    iput-object v15, v3, Lja1;->f:Lqa1;

    iput-object v5, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v13, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v12, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v7, v3, Lja1;->j:Ljava/lang/Object;

    iput v2, v3, Lja1;->k:I

    const/4 v6, 0x0

    iput v6, v3, Lja1;->l:I

    const/4 v6, 0x3

    iput v6, v3, Lja1;->p:I

    const-wide/16 v8, 0x7530

    invoke-static {v8, v9, v0, v3}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-ne v0, v4, :cond_9

    goto/16 :goto_1c

    :cond_9
    move v6, v2

    move-object v14, v5

    move-object v8, v12

    const/4 v5, 0x0

    :goto_7
    move-object/from16 v16, v13

    move-object v13, v7

    move-object v7, v15

    move-object/from16 v15, v16

    goto :goto_c

    :catchall_2
    move-exception v0

    :goto_8
    move v6, v2

    move-object v14, v5

    move-object v8, v12

    const/4 v5, 0x0

    goto :goto_a

    :catch_2
    move-exception v0

    :goto_9
    move v6, v2

    move-object v14, v5

    move-object v8, v12

    const/4 v5, 0x0

    goto :goto_b

    :catchall_3
    move-exception v0

    move-object/from16 v15, p2

    move-object/from16 v7, p4

    move-object/from16 v13, p5

    goto :goto_8

    :catch_3
    move-exception v0

    move-object/from16 v15, p2

    move-object/from16 v7, p4

    move-object/from16 v13, p5

    goto :goto_9

    :catchall_4
    move-exception v0

    move-object v7, v6

    move-object v15, v13

    move-object v13, v14

    goto :goto_8

    :catch_4
    move-exception v0

    move-object v7, v6

    move-object v15, v13

    move-object v13, v14

    goto :goto_9

    :goto_a
    const-string v2, "remoteNotificationReceived threw an exception. Displaying normal OneSignal notification."

    invoke-static {v2, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :goto_b
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v9, "remoteNotificationReceived timed out, continuing with wantsToDisplay="

    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v9, v7, LTE1;->a:Z

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v9, 0x2e

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :goto_c
    iget-boolean v0, v13, LTE1;->a:Z

    iput-object v7, v3, Lja1;->f:Lqa1;

    iput-object v14, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v15, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v8, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v13, v3, Lja1;->j:Ljava/lang/Object;

    iput v6, v3, Lja1;->k:I

    iput v5, v3, Lja1;->l:I

    const/4 v2, 0x4

    iput v2, v3, Lja1;->p:I

    invoke-virtual {v7, v8, v0, v14, v3}, Lqa1;->d(Lda1;ZLYb1;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_a

    goto/16 :goto_1c

    :cond_a
    move-object/from16 v16, v13

    move-object v13, v8

    move-object/from16 v8, v16

    :goto_d
    check-cast v2, Ljava/lang/Boolean;

    if-eqz v2, :cond_16

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v2, v7, Lqa1;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v2}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v2

    if-nez v2, :cond_b

    const-string v2, "App is in background, show notification"

    const/4 v9, 0x0

    invoke-static {v2, v9}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_e

    :cond_b
    const/4 v9, 0x0

    iget-boolean v2, v13, Lda1;->c:Z

    if-eqz v2, :cond_c

    const-string v2, "Not firing notificationWillShowInForegroundHandler for restored notifications"

    invoke-static {v2, v9}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_e
    move/from16 v16, v6

    move v6, v5

    move/from16 v5, v16

    goto/16 :goto_16

    :cond_c
    const-string v0, "Fire notificationWillShowInForegroundHandler"

    invoke-static {v0, v9}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v11, v8, LTE1;->a:Z

    :try_start_5
    new-instance v0, Lfc1;

    iget-object v2, v13, Lda1;->b:LH91;

    invoke-direct {v0, v2}, Lfc1;-><init>(LH91;)V

    new-instance v2, Lna1;
    :try_end_5
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_5 .. :try_end_5} :catch_7
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    const/4 v9, 0x0

    move-object/from16 p3, v0

    move-object/from16 p1, v2

    move-object/from16 p2, v7

    move-object/from16 p4, v8

    move-object/from16 p6, v9

    move-object/from16 p5, v15

    :try_start_6
    invoke-direct/range {p1 .. p6}, Lna1;-><init>(Lqa1;Lfc1;LTE1;LH91;LyF;)V
    :try_end_6
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_6 .. :try_end_6} :catch_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    move-object/from16 v0, p1

    move-object/from16 v15, p2

    :try_start_7
    iput-object v15, v3, Lja1;->f:Lqa1;

    iput-object v14, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v13, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v8, v3, Lja1;->i:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v3, Lja1;->j:Ljava/lang/Object;

    iput v6, v3, Lja1;->k:I

    iput v5, v3, Lja1;->l:I

    const/4 v2, 0x5

    iput v2, v3, Lja1;->p:I

    const-wide/16 v11, 0x7530

    invoke-static {v11, v12, v0, v3}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    if-ne v0, v4, :cond_d

    goto/16 :goto_1c

    :cond_d
    move v7, v6

    :goto_f
    move v0, v5

    move v5, v7

    move-object v6, v13

    move-object v7, v15

    goto :goto_14

    :catchall_5
    move-exception v0

    :goto_10
    move v7, v6

    goto :goto_12

    :catch_5
    move-exception v0

    :goto_11
    move v7, v6

    goto :goto_13

    :catchall_6
    move-exception v0

    move-object/from16 v15, p2

    move-object/from16 v8, p4

    goto :goto_10

    :catch_6
    move-exception v0

    move-object/from16 v15, p2

    move-object/from16 v8, p4

    goto :goto_11

    :catchall_7
    move-exception v0

    move-object v15, v7

    goto :goto_10

    :catch_7
    move-exception v0

    move-object v15, v7

    goto :goto_11

    :goto_12
    const-string v6, "notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification."

    invoke-static {v6, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_f

    :goto_13
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay="

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v9, v8, LTE1;->a:Z

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v9, 0x2e

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v0}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_f

    :goto_14
    iget-boolean v8, v8, LTE1;->a:Z

    iput-object v7, v3, Lja1;->f:Lqa1;

    iput-object v6, v3, Lja1;->g:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->j:Ljava/lang/Object;

    iput v5, v3, Lja1;->k:I

    iput v0, v3, Lja1;->l:I

    const/4 v9, 0x6

    iput v9, v3, Lja1;->p:I

    invoke-virtual {v7, v6, v8, v14, v3}, Lqa1;->d(Lda1;ZLYb1;LAF;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v4, :cond_e

    goto/16 :goto_1c

    :cond_e
    :goto_15
    check-cast v8, Ljava/lang/Boolean;

    if-eqz v8, :cond_16

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move-object v13, v6

    move v6, v0

    move v0, v8

    :goto_16
    if-eqz v0, :cond_11

    iget-object v0, v7, Lqa1;->b:LBn0;

    iput-object v7, v3, Lja1;->f:Lqa1;

    iput-object v13, v3, Lja1;->g:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->j:Ljava/lang/Object;

    iput v5, v3, Lja1;->k:I

    const/4 v6, 0x7

    iput v6, v3, Lja1;->p:I

    check-cast v0, Lba1;

    sget-object v6, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v6

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-virtual {v8}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v8

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_10

    invoke-virtual {v0, v13, v3}, Lba1;->g(Lda1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_f

    goto :goto_1c

    :cond_f
    move v6, v5

    move-object v5, v0

    move v0, v6

    move-object v6, v7

    :goto_17
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    move-object v7, v6

    goto :goto_18

    :cond_10
    new-instance v0, Lcom/onesignal/common/exceptions/MainThreadException;

    const-string v2, "Process for showing a notification should never been done on Main Thread!"

    invoke-direct {v0, v2}, Lcom/onesignal/common/exceptions/MainThreadException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    move v0, v5

    move v5, v6

    goto :goto_18

    :cond_12
    move-object v15, v7

    move v0, v6

    :goto_18
    iget-boolean v6, v13, Lda1;->c:Z

    if-nez v6, :cond_14

    if-eqz v5, :cond_13

    const/4 v11, 0x1

    :goto_19
    const/4 v9, 0x0

    goto :goto_1a

    :cond_13
    const/4 v11, 0x0

    goto :goto_19

    :goto_1a
    iput-object v9, v3, Lja1;->f:Lqa1;

    iput-object v9, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->j:Ljava/lang/Object;

    iput v0, v3, Lja1;->k:I

    const/16 v2, 0x8

    iput v2, v3, Lja1;->p:I

    const/4 v6, 0x0

    invoke-virtual {v7, v13, v6, v11, v3}, Lqa1;->b(Lda1;ZZLAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_15

    goto :goto_1c

    :cond_14
    const/4 v9, 0x0

    :cond_15
    :goto_1b
    if-eqz v0, :cond_16

    iput-object v9, v3, Lja1;->f:Lqa1;

    iput-object v9, v3, Lja1;->g:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->h:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->i:Ljava/lang/Object;

    iput-object v9, v3, Lja1;->j:Ljava/lang/Object;

    const/16 v0, 0x9

    iput v0, v3, Lja1;->p:I

    const-wide/16 v5, 0x64

    invoke-static {v5, v6, v3}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_16

    :goto_1c
    return-object v4

    :cond_16
    :goto_1d
    return-object v10

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

.method public final f(Lda1;ZLAF;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const-string v3, "collapse_key"

    instance-of v4, v2, Loa1;

    if-eqz v4, :cond_0

    move-object v4, v2

    check-cast v4, Loa1;

    iget v5, v4, Loa1;->h:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Loa1;->h:I

    goto :goto_0

    :cond_0
    new-instance v4, Loa1;

    invoke-direct {v4, v1, v2}, Loa1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object v2, v4, Loa1;->f:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Loa1;->h:I

    sget-object v7, LTi2;->a:LTi2;

    const/4 v8, 0x1

    if-eqz v6, :cond_2

    if-ne v6, v8, :cond_1

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v7

    :catch_0
    move-exception v0

    move-object/from16 p3, v7

    goto/16 :goto_5

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "Saving Notification job: "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v6, 0x0

    invoke-static {v2, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v2, v0, Lda1;->a:Lorg/json/JSONObject;

    iget-object v9, v0, Lda1;->b:LH91;

    :try_start_1
    const-string v10, "jsonObject"

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v10, Lorg/json/JSONObject;

    const-string v11, "custom"

    invoke-virtual {v2, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v10, v11}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_3

    const-string v11, "do_not_collapse"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_3

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object v14, v3

    goto :goto_1

    :cond_3
    move-object v14, v6

    :goto_1
    const-string v3, "google.sent_time"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    invoke-virtual {v2, v3, v11, v12}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v11

    const-wide/16 v15, 0x3e8

    div-long/2addr v11, v15

    const-string v3, "google.ttl"

    const v13, 0x3f480

    invoke-virtual {v2, v3, v13}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    move-object/from16 p3, v7

    int-to-long v6, v3

    add-long v18, v11, v6

    :try_start_2
    iget-object v3, v1, Lqa1;->d:LPn0;

    const-string v6, "i"

    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "optString(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "grp"

    invoke-static {v7, v2}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v7

    iget-boolean v10, v0, Lda1;->d:Z

    invoke-virtual {v0}, Lda1;->a()I

    move-result v11

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v9, LH91;->g:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v9, LH91;->g:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v16, v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_5

    :cond_4
    const/16 v16, 0x0

    :goto_2
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v9, LH91;->h:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v9, LH91;->h:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v17, v0

    goto :goto_3

    :cond_5
    const/16 v17, 0x0

    :goto_3
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v8, v4, Loa1;->h:I

    move-object v12, v3

    check-cast v12, Lrb1;

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v8, Lub1;

    const/16 v21, 0x0

    move/from16 v15, p2

    move-object/from16 v20, v0

    move-object v9, v6

    move-object v13, v7

    invoke-direct/range {v8 .. v21}, Lub1;-><init>(Ljava/lang/String;ZILrb1;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;LyF;)V

    invoke-static {v2, v8, v4}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v0, v5, :cond_6

    goto :goto_4

    :cond_6
    move-object/from16 v0, p3

    :goto_4
    if-ne v0, v5, :cond_7

    return-object v5

    :cond_7
    return-object p3

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    return-object p3
.end method

.method public final g(Lda1;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lpa1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lpa1;

    iget v1, v0, Lpa1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lpa1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lpa1;

    invoke-direct {v0, p0, p2}, Lpa1;-><init>(Lqa1;LyF;)V

    :goto_0
    iget-object p2, v0, Lpa1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lpa1;->j:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    const/4 v5, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v5, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lpa1;->g:Lda1;

    iget-object v2, v0, Lpa1;->f:Lqa1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lda1;->a()I

    move-result p2

    iput-object p0, v0, Lpa1;->f:Lqa1;

    iput-object p1, v0, Lpa1;->g:Lda1;

    iput v4, v0, Lpa1;->j:I

    iget-object v2, p0, Lqa1;->d:LPn0;

    check-cast v2, Lrb1;

    const/4 v4, 0x0

    invoke-virtual {v2, p2, v4, v0}, Lrb1;->h(IZLAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const-string v4, "Suppressed restore of notification "

    const/4 v6, 0x0

    if-eqz p2, :cond_6

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lda1;->a()I

    move-result v4

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ", marked it dismissed so it stays gone"

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p2, v2, Lqa1;->e:LSn0;

    invoke-virtual {p1}, Lda1;->a()I

    move-result p1

    iput-object v6, v0, Lpa1;->f:Lqa1;

    iput-object v6, v0, Lpa1;->g:Lda1;

    iput v5, v0, Lpa1;->j:I

    check-cast p2, Ldc1;

    invoke-virtual {p2, p1, v0}, Ldc1;->d(ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object v3

    :cond_6
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lda1;->a()I

    move-result p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", row was already dismissed or opened"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v3
.end method
