.class public final LZa1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIn0;


# instance fields
.field public final a:LSn0;

.field public final b:LPn0;

.field public final c:LpD;

.field public final d:LFn0;


# direct methods
.method public constructor <init>(LSn0;LPn0;LpD;LFn0;)V
    .locals 1

    const-string v0, "_summaryManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dataController"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_lifecycleService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZa1;->a:LSn0;

    iput-object p2, p0, LZa1;->b:LPn0;

    iput-object p3, p0, LZa1;->c:LpD;

    iput-object p4, p0, LZa1;->d:LFn0;

    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONArray;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, LVa1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LVa1;

    iget v1, v0, LVa1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LVa1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LVa1;

    invoke-direct {v0, p0, p3}, LVa1;-><init>(LZa1;LyF;)V

    :goto_0
    iget-object p3, v0, LVa1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LVa1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LVa1;->f:Lorg/json/JSONArray;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, LVa1;->f:Lorg/json/JSONArray;

    iput v3, v0, LVa1;->i:I

    iget-object p3, p0, LZa1;->b:LPn0;

    check-cast p3, Lrb1;

    invoke-virtual {p3, p2, v0}, Lrb1;->f(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Ljava/util/List;

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LOn0;

    new-instance v0, Lorg/json/JSONObject;

    iget-object p3, p3, LOn0;->c:Ljava/lang/String;

    invoke-direct {v0, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_2

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(Landroid/content/Context;Landroid/content/Intent;ZLAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p4

    instance-of v3, v2, LWa1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LWa1;

    iget v4, v3, LWa1;->l:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LWa1;->l:I

    goto :goto_0

    :cond_0
    new-instance v3, LWa1;

    invoke-direct {v3, v0, v2}, LWa1;-><init>(LZa1;LyF;)V

    :goto_0
    iget-object v2, v3, LWa1;->j:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, LWa1;->l:I

    const/4 v6, 0x0

    sget-object v7, LTi2;->a:LTi2;

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v5, :cond_3

    if-eq v5, v9, :cond_2

    if-ne v5, v8, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v7

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-boolean v1, v3, LWa1;->i:Z

    iget-object v5, v3, LWa1;->h:Ljava/lang/String;

    iget-object v9, v3, LWa1;->g:Landroid/content/Intent;

    iget-object v10, v3, LWa1;->f:LZa1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v2, v10

    move v10, v1

    move-object v1, v9

    :goto_1
    move-object v9, v5

    goto/16 :goto_6

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    const-string v2, "summary"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v0, v3, LWa1;->f:LZa1;

    iput-object v1, v3, LWa1;->g:Landroid/content/Intent;

    iput-object v5, v3, LWa1;->h:Ljava/lang/String;

    move/from16 v2, p3

    iput-boolean v2, v3, LWa1;->i:Z

    iput v9, v3, LWa1;->l:I

    if-eqz v5, :cond_5

    iget-object v9, v0, LZa1;->a:LSn0;

    check-cast v9, Ldc1;

    invoke-virtual {v9, v5, v3}, Ldc1;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_4

    goto :goto_5

    :cond_4
    :goto_2
    move-object v9, v7

    goto :goto_5

    :cond_5
    sget-object v10, Lta1;->a:Lta1;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "context"

    move-object/from16 v11, p1

    invoke-static {v11, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v10

    array-length v12, v10

    move v13, v6

    move v14, v13

    :goto_3
    if-ge v13, v12, :cond_8

    aget-object v15, v10, v13

    invoke-virtual {v15}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v8

    iget v8, v8, Landroid/app/Notification;->flags:I

    and-int/lit16 v8, v8, 0x200

    if-eqz v8, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v15}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v8

    invoke-virtual {v8}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    move-result-object v8

    const-string v15, "os_group_undefined"

    invoke-virtual {v15, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    add-int/lit8 v14, v14, 0x1

    :cond_7
    :goto_4
    add-int/lit8 v13, v13, 0x1

    const/4 v8, 0x2

    goto :goto_3

    :cond_8
    if-ge v14, v9, :cond_4

    sget-object v8, Lta1;->a:Lta1;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v11}, Lta1;->e(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object v8

    const v9, -0x2ad2e222

    invoke-virtual {v8, v9}, Landroid/app/NotificationManager;->cancel(I)V

    goto :goto_2

    :goto_5
    if-ne v9, v4, :cond_9

    goto :goto_8

    :cond_9
    move v10, v2

    move-object v2, v0

    goto :goto_1

    :goto_6
    iget-object v5, v2, LZa1;->b:LPn0;

    const-string v8, "androidNotificationId"

    invoke-virtual {v1, v8, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v13

    iget-object v1, v2, LZa1;->c:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getClearGroupOnSummaryClick()Z

    move-result v11

    const/4 v1, 0x0

    iput-object v1, v3, LWa1;->f:LZa1;

    iput-object v1, v3, LWa1;->g:Landroid/content/Intent;

    iput-object v1, v3, LWa1;->h:Ljava/lang/String;

    const/4 v1, 0x2

    iput v1, v3, LWa1;->l:I

    move-object v12, v5

    check-cast v12, Lrb1;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v8, LPb1;

    const/4 v14, 0x0

    invoke-direct/range {v8 .. v14}, LPb1;-><init>(Ljava/lang/String;ZZLrb1;ILyF;)V

    invoke-static {v1, v8, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LTG;->a:LTG;

    if-ne v1, v2, :cond_a

    goto :goto_7

    :cond_a
    move-object v1, v7

    :goto_7
    if-ne v1, v4, :cond_b

    :goto_8
    return-object v4

    :cond_b
    return-object v7
.end method

.method public final c(Landroid/content/Context;Landroid/content/Intent;LP32;)Ljava/lang/Object;
    .locals 3

    const-string v0, "onesignalData"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "androidNotificationId"

    if-nez v0, :cond_0

    const-string v0, "summary"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p2, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_0
    const-string v0, "action_button"

    const/4 v2, 0x0

    invoke-virtual {p2, v0, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v0, LRa1;

    invoke-direct {v0, p1}, LRa1;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    const/4 v2, 0x0

    iget-object v0, v0, LRa1;->b:Landroid/app/NotificationManager;

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-ge v0, v1, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LZa1;->d(Landroid/content/Context;Landroid/content/Intent;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final d(Landroid/content/Context;Landroid/content/Intent;LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, LXa1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LXa1;

    iget v1, v0, LXa1;->n:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LXa1;->n:I

    goto :goto_0

    :cond_0
    new-instance v0, LXa1;

    invoke-direct {v0, p0, p3}, LXa1;-><init>(LZa1;LyF;)V

    :goto_0
    iget-object p3, v0, LXa1;->l:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LXa1;->n:I

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x1

    sget-object v6, LTi2;->a:LTi2;

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v5, :cond_4

    if-eq v2, v7, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v6

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-boolean p1, v0, LXa1;->k:Z

    iget-object p2, v0, LXa1;->i:Ljava/lang/Object;

    check-cast p2, Lua1;

    iget-object v2, v0, LXa1;->h:Landroid/content/Intent;

    iget-object v4, v0, LXa1;->g:Landroid/content/Context;

    iget-object v5, v0, LXa1;->f:LZa1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    iget-boolean p1, v0, LXa1;->k:Z

    iget-object p2, v0, LXa1;->j:Lua1;

    iget-object v2, v0, LXa1;->i:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v5, v0, LXa1;->h:Landroid/content/Intent;

    iget-object v7, v0, LXa1;->g:Landroid/content/Context;

    iget-object v9, v0, LXa1;->f:LZa1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_4
    iget-boolean p1, v0, LXa1;->k:Z

    iget-object p2, v0, LXa1;->i:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object v2, v0, LXa1;->h:Landroid/content/Intent;

    iget-object v5, v0, LXa1;->g:Landroid/content/Context;

    iget-object v9, v0, LXa1;->f:LZa1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v10, v2

    move v2, p1

    move-object p1, v5

    move-object v5, p3

    move-object p3, p2

    move-object p2, v10

    goto :goto_1

    :cond_5
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const-string p3, "summary"

    invoke-virtual {p2, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    const-string v2, "dismissed"

    const/4 v9, 0x0

    invoke-virtual {p2, v2, v9}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_7

    iput-object p0, v0, LXa1;->f:LZa1;

    iput-object p1, v0, LXa1;->g:Landroid/content/Context;

    iput-object p2, v0, LXa1;->h:Landroid/content/Intent;

    iput-object p3, v0, LXa1;->i:Ljava/lang/Object;

    iput-boolean v2, v0, LXa1;->k:Z

    iput v5, v0, LXa1;->n:I

    invoke-virtual {p0, p1, p2, p3, v0}, LZa1;->e(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_6

    goto/16 :goto_5

    :cond_6
    move-object v9, p0

    :goto_1
    check-cast v5, Lua1;

    if-nez v5, :cond_8

    goto/16 :goto_6

    :cond_7
    move-object v9, p0

    move-object v5, v8

    :cond_8
    iput-object v9, v0, LXa1;->f:LZa1;

    iput-object p1, v0, LXa1;->g:Landroid/content/Context;

    iput-object p2, v0, LXa1;->h:Landroid/content/Intent;

    iput-object p3, v0, LXa1;->i:Ljava/lang/Object;

    iput-object v5, v0, LXa1;->j:Lua1;

    iput-boolean v2, v0, LXa1;->k:Z

    iput v7, v0, LXa1;->n:I

    invoke-virtual {v9, p1, p2, v2, v0}, LZa1;->b(Landroid/content/Context;Landroid/content/Intent;ZLAF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_9

    goto/16 :goto_5

    :cond_9
    move-object v7, v5

    move-object v5, p2

    move-object p2, v7

    move-object v7, p1

    move p1, v2

    move-object v2, p3

    :goto_2
    if-nez v2, :cond_c

    const-string p3, "grp"

    invoke-virtual {v5, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_c

    iget-object v2, v9, LZa1;->a:LSn0;

    iput-object v9, v0, LXa1;->f:LZa1;

    iput-object v7, v0, LXa1;->g:Landroid/content/Context;

    iput-object v5, v0, LXa1;->h:Landroid/content/Intent;

    iput-object p2, v0, LXa1;->i:Ljava/lang/Object;

    iput-object v8, v0, LXa1;->j:Lua1;

    iput-boolean p1, v0, LXa1;->k:Z

    iput v4, v0, LXa1;->n:I

    check-cast v2, Ldc1;

    invoke-virtual {v2, p3, p1, v0}, Ldc1;->b(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_a

    goto :goto_3

    :cond_a
    move-object p3, v6

    :goto_3
    if-ne p3, v1, :cond_b

    goto/16 :goto_5

    :cond_b
    move-object v2, v5

    move-object v4, v7

    move-object v5, v9

    :goto_4
    move-object v7, v4

    move-object v9, v5

    move-object v5, v2

    :cond_c
    new-instance p3, Ljava/lang/StringBuilder;

    const-string v2, "processIntent from context: "

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " and intent: "

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v5}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p3

    if-eqz p3, :cond_d

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v2, "processIntent intent extras: "

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_d
    if-nez p1, :cond_f

    instance-of p1, v7, Landroid/app/Activity;

    if-nez p1, :cond_e

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "NotificationOpenedProcessor processIntent from an non Activity context: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v6

    :cond_e
    iget-object p1, v9, LZa1;->d:LFn0;

    check-cast v7, Landroid/app/Activity;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p2, p2, Lua1;->a:Lorg/json/JSONArray;

    iput-object v8, v0, LXa1;->f:LZa1;

    iput-object v8, v0, LXa1;->g:Landroid/content/Context;

    iput-object v8, v0, LXa1;->h:Landroid/content/Intent;

    iput-object v8, v0, LXa1;->i:Ljava/lang/Object;

    iput-object v8, v0, LXa1;->j:Lua1;

    iput v3, v0, LXa1;->n:I

    check-cast p1, Lva1;

    invoke-virtual {p1, v7, p2, v0}, Lva1;->d(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_f

    :goto_5
    return-object v1

    :cond_f
    :goto_6
    return-object v6
.end method

.method public final e(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 9

    const-string v0, "androidNotificationId"

    const-string v1, "NotificationOpenedProcessor processIntent from an non Activity context: "

    instance-of v2, p4, LYa1;

    if-eqz v2, :cond_0

    move-object v2, p4

    check-cast v2, LYa1;

    iget v3, v2, LYa1;->l:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LYa1;->l:I

    goto :goto_0

    :cond_0
    new-instance v2, LYa1;

    invoke-direct {v2, p0, p4}, LYa1;-><init>(LZa1;LyF;)V

    :goto_0
    iget-object p4, v2, LYa1;->j:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LYa1;->l:I

    const/4 v5, 0x1

    const-string v6, "onesignalData"

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v4, :cond_3

    if-eq v4, v5, :cond_2

    if-ne v4, v7, :cond_1

    iget-object p1, v2, LYa1;->g:Ljava/lang/Object;

    check-cast p1, Lorg/json/JSONObject;

    iget-object p2, v2, LYa1;->f:Ljava/lang/Object;

    check-cast p2, Lorg/json/JSONArray;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v2, LYa1;->i:Lorg/json/JSONObject;

    iget-object p3, v2, LYa1;->h:Ljava/lang/String;

    iget-object p2, v2, LYa1;->g:Ljava/lang/Object;

    check-cast p2, Landroid/content/Intent;

    iget-object v1, v2, LYa1;->f:Ljava/lang/Object;

    check-cast v1, LZa1;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    goto/16 :goto_4

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    new-instance p4, Lorg/json/JSONObject;

    invoke-virtual {p2, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p4, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_3

    :try_start_2
    instance-of v4, p1, Landroid/app/Activity;

    if-nez v4, :cond_4

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v1, p0

    move-object p1, p4

    goto :goto_3

    :catch_1
    move-exception p2

    :goto_1
    move-object v1, p0

    move-object p1, p4

    goto :goto_4

    :cond_4
    iget-object v1, p0, LZa1;->d:LFn0;

    check-cast p1, Landroid/app/Activity;

    iput-object p0, v2, LYa1;->f:Ljava/lang/Object;

    iput-object p2, v2, LYa1;->g:Ljava/lang/Object;

    iput-object p3, v2, LYa1;->h:Ljava/lang/String;

    iput-object p4, v2, LYa1;->i:Lorg/json/JSONObject;

    iput v5, v2, LYa1;->l:I
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    :try_start_3
    check-cast v1, Lva1;

    invoke-virtual {v1, p1, p4, v2}, Lva1;->b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    if-ne p1, v3, :cond_5

    goto :goto_6

    :cond_5
    move-object v1, p4

    move-object p4, p1

    move-object p1, v1

    move-object v1, p0

    :goto_2
    :try_start_4
    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-nez p4, :cond_6

    return-object v8

    :cond_6
    :goto_3
    const/4 p4, 0x0

    invoke-virtual {p2, v0, p4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p4

    invoke-virtual {p1, v0, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, v6, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    sget-object p4, LNz0;->a:LNz0;

    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p2, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lorg/json/JSONArray;

    invoke-direct {p2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {p2, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p2

    const-string p4, "put(...)"

    invoke-static {p2, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_5

    :catch_2
    move-exception p1

    move-object p2, p1

    goto :goto_1

    :catch_3
    move-exception p2

    move-object v1, p0

    move-object p1, v8

    :goto_4
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    move-object p2, v8

    :goto_5
    if-eqz p3, :cond_7

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object p2, v2, LYa1;->f:Ljava/lang/Object;

    iput-object p1, v2, LYa1;->g:Ljava/lang/Object;

    iput-object v8, v2, LYa1;->h:Ljava/lang/String;

    iput-object v8, v2, LYa1;->i:Lorg/json/JSONObject;

    iput v7, v2, LYa1;->l:I

    invoke-virtual {v1, p2, p3, v2}, LZa1;->a(Lorg/json/JSONArray;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v3, :cond_7

    :goto_6
    return-object v3

    :cond_7
    :goto_7
    new-instance p3, Lua1;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {p3, p2, p1}, Lua1;-><init>(Lorg/json/JSONArray;Lorg/json/JSONObject;)V

    return-object p3
.end method
