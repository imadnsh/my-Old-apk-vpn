.class public final Lux2;
.super Landroid/os/HandlerThread;
.source "SourceFile"


# static fields
.field public static n:Lux2;

.field public static o:Ljava/util/List;

.field public static final p:Ljava/util/HashMap;


# instance fields
.field public a:LL6;

.field public b:Ljava/util/ArrayList;

.field public c:Landroid/content/Context;

.field public d:Lcom/speedchecker/android/sdk/Room/AppDatabase;

.field public e:Landroid/location/Location;

.field public f:J

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/Thread;

.field public k:LRw2;

.field public volatile l:Z

.field public m:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lux2;->o:Ljava/util/List;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lux2;->p:Ljava/util/HashMap;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    const-string v0, "MainHandlerThread"

    invoke-direct {p0, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lux2;->a:LL6;

    iput-object v0, p0, Lux2;->e:Landroid/location/Location;

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lux2;->f:J

    iput-object v0, p0, Lux2;->g:Ljava/lang/String;

    iput-object v0, p0, Lux2;->h:Ljava/lang/String;

    iput-object v0, p0, Lux2;->i:Ljava/lang/String;

    iput-object v0, p0, Lux2;->j:Ljava/lang/Thread;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lux2;->l:Z

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Ljava/lang/String;)V
    .locals 8

    const-string v0, "PassiveMeasurement:usedMb-> "

    const-string v1, "PassiveMeasurement::insertToDb: JSON -> "

    monitor-enter p0

    if-eqz p1, :cond_7

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_0

    goto/16 :goto_4

    :cond_0
    :try_start_1
    new-instance v2, LGw2;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v2, LGw2;->b:J

    const-string v3, "logPassive"

    iput-object v3, v2, LGw2;->c:Ljava/lang/String;

    iput-object p1, v2, LGw2;->d:Ljava/lang/String;

    iget-object v3, p0, Lux2;->d:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v3

    filled-new-array {v2}, [LGw2;

    move-result-object v4

    invoke-virtual {v3, v4}, LXx2;->n([LGw2;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v2, LGw2;->d:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v1

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v3

    add-long/2addr v1, v3

    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v3, v4}, LDz2;->e(Ljava/lang/String;)F

    move-result v3

    sget v4, Ldr2;->a:I

    const/16 v5, 0x80

    if-ne v4, v5, :cond_1

    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lis2;->a(Landroid/content/Context;Ljava/lang/Integer;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :cond_1
    :goto_0
    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v4}, LSw2;->I(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :cond_2

    sget v4, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;->i:F

    cmpg-float v3, v3, v4

    if-gez v3, :cond_3

    :cond_2
    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    const/16 v4, 0xa

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lis2;->a(Landroid/content/Context;Ljava/lang/Integer;)V

    :cond_3
    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v3

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v5

    add-long/2addr v3, v5

    sub-long/2addr v3, v1

    long-to-float v1, v3

    const/high16 v2, 0x44800000    # 1024.0f

    div-float/2addr v1, v2

    div-float/2addr v1, v2

    iget-object v2, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-wide v4, 0x9a7ec800L

    sub-long/2addr v2, v4

    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    const-string v5, "SPROBE_PM_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY"

    const-wide/16 v6, 0x0

    invoke-virtual {v4, v5, v6, v7}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-lez v2, :cond_4

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-string v3, "SPROBE_PM_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v0, v3, v1, v2}, LDz2;->p(Ljava/lang/String;J)V

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    const-string v1, "SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LDz2;->n(Ljava/lang/String;F)V

    goto :goto_1

    :cond_4
    iget-object v2, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    const-string v3, "SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v2, v3}, LDz2;->e(Ljava/lang/String;)F

    move-result v2

    add-float/2addr v2, v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    const-string v1, "SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY"

    invoke-virtual {v0, v1, v2}, LDz2;->n(Ljava/lang/String;F)V

    :cond_5
    :goto_1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "state"

    const-string v2, "MHT_VALID_SAMPLE"

    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v1}, Lxy2;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.speedchecker.drivetests"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    const-string v1, "sample"

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    iget-object p1, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {p1, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    sget-object v1, LLz2;->q:LLz2;

    invoke-static {}, Lvy2;->b()Lvy2;

    move-result-object v2

    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lvy2;->a(Landroid/content/Context;)LTp;

    move-result-object v2

    invoke-virtual {v2}, LTp;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v0, v1, v2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    sget-object v1, Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;->DB_LOG_PM:Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;

    invoke-virtual {p1, v0, v1}, LOz2;->c(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :goto_2
    :try_start_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    monitor-exit p0

    return-void

    :cond_7
    :goto_4
    :try_start_3
    const-string p1, "MainHandlerThread::insertToDb: nothing to save. jsonStr.isEmpty == true"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :goto_5
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public final b()V
    .locals 5

    sget-object v0, Lux2;->p:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iget-object v1, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lux2;->o:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget v3, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-direct {v4, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PState;-><init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 13

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "MainHandlerThread::_save()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lux2;->l:Z

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    iget-object v3, p0, Lux2;->e:Landroid/location/Location;

    if-nez v3, :cond_0

    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v3}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v3

    invoke-virtual {v3}, LSx2;->b()Landroid/location/Location;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-static {v3}, LSx2;->a(Landroid/location/Location;)J

    move-result-wide v4

    iput-wide v4, p0, Lux2;->f:J

    goto :goto_0

    :catch_0
    move-exception v1

    goto/16 :goto_13

    :cond_0
    :goto_0
    const-string v4, "StartTimestamp"

    iget-wide v5, p0, Lux2;->m:J

    invoke-virtual {v2, v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v4, "FinishTimestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v2, v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v4, "Location"

    iget-wide v5, p0, Lux2;->f:J

    invoke-static {v3, v5, v6}, LUr2;->d(Landroid/location/Location;J)Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->s:Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    const-wide/16 v6, 0x0

    cmpl-double v4, v4, v6

    if-lez v4, :cond_1

    const-string v4, "BatteryDrain"

    sget-object v5, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->s:Ljava/lang/Double;

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    sget-object v5, Lux2;->o:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    if-eqz v6, :cond_2

    invoke-virtual {v6, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->fillJson(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    goto :goto_1

    :cond_3
    iget-object v5, p0, Lux2;->b:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LPw2;

    invoke-interface {v6}, LPw2;->a()Z

    move-result v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v7, :cond_4

    goto :goto_2

    :cond_4
    :try_start_1
    invoke-interface {v6}, LPw2;->b()Ljava/lang/String;

    move-result-object v7

    const-string v8, "Timer"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_6

    invoke-interface {v6}, LPw2;->b()Ljava/lang/String;

    move-result-object v7

    const-string v8, "ICMPPingBlock"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v6, v4}, LPw2;->a(Lorg/json/JSONObject;)V

    goto :goto_5

    :catch_1
    move-exception v7

    goto :goto_4

    :cond_6
    :goto_3
    invoke-interface {v6, v2}, LPw2;->a(Lorg/json/JSONObject;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_5

    :goto_4
    :try_start_2
    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_5
    invoke-interface {v6}, LPw2;->d()V

    goto :goto_2

    :cond_7
    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v6

    iget-wide v8, v5, LTz2;->n:J

    sub-long/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v7

    iget-wide v9, v5, LTz2;->o:J

    sub-long/2addr v7, v9

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-static {}, Landroid/net/TrafficStats;->getMobileRxBytes()J

    move-result-wide v8

    iget-wide v10, v5, LTz2;->p:J

    sub-long/2addr v8, v10

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-static {}, Landroid/net/TrafficStats;->getMobileTxBytes()J

    move-result-wide v9

    iget-wide v11, v5, LTz2;->q:J

    sub-long/2addr v9, v11

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    filled-new-array {v6, v7, v8, v5}, [Ljava/lang/Long;

    move-result-object v5

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "subId_"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v7

    const-wide/16 v8, 0x0

    if-eqz v7, :cond_9

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "subId_"

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v7, 0x2

    :try_start_3
    aget-object v10, v5, v7

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    cmp-long v10, v10, v8

    if-lez v10, :cond_8

    const-string v10, "MobileTotalRxBytes"

    aget-object v7, v5, v7

    invoke-virtual {v6, v10, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_6

    :catch_2
    move-exception v6

    goto :goto_7

    :cond_8
    :goto_6
    const/4 v7, 0x3

    aget-object v10, v5, v7

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    cmp-long v10, v10, v8

    if-lez v10, :cond_9

    const-string v10, "MobileTotalTxBytes"

    aget-object v7, v5, v7

    invoke-virtual {v6, v10, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_8

    :goto_7
    :try_start_4
    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_9
    :goto_8
    invoke-virtual {v4}, Lorg/json/JSONObject;->length()I

    move-result v6

    if-lez v6, :cond_a

    const-string v6, "Subscriptions"

    invoke-virtual {v2, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_a
    invoke-virtual {v2}, Lorg/json/JSONObject;->length()I

    move-result v4
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    if-lez v4, :cond_18

    :try_start_5
    aget-object v4, v5, v0

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    cmp-long v4, v6, v8

    if-lez v4, :cond_b

    const-string v4, "TotalRxBytes"

    aget-object v6, v5, v0

    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_9

    :catch_3
    move-exception v1

    goto :goto_a

    :cond_b
    :goto_9
    aget-object v4, v5, v1

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    cmp-long v4, v6, v8

    if-lez v4, :cond_c

    const-string v4, "TotalTxBytes"

    aget-object v1, v5, v1

    invoke-virtual {v2, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_b

    :goto_a
    :try_start_6
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    :cond_c
    :goto_b
    :try_start_7
    iget-object v1, p0, Lux2;->g:Ljava/lang/String;

    if-nez v1, :cond_d

    iget-object v1, p0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v1

    invoke-virtual {v1}, LDz2;->y()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lux2;->g:Ljava/lang/String;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    goto :goto_c

    :catch_4
    move-exception v1

    :try_start_8
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_d
    :goto_c
    iget-object v1, p0, Lux2;->g:Ljava/lang/String;

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_d

    :catch_5
    move-exception v1

    goto/16 :goto_11

    :cond_e
    :goto_d
    const-string v1, "ERROR"

    iput-object v1, p0, Lux2;->g:Ljava/lang/String;

    :cond_f
    iget-object v1, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v1, v3}, LSy2;->a(Landroid/content/Context;Landroid/location/Location;)Z

    move-result v1

    if-eqz v1, :cond_10

    const-string v1, "NONE"

    goto :goto_e

    :cond_10
    iget-object v1, p0, Lux2;->g:Ljava/lang/String;

    :goto_e
    iget-object v4, p0, Lux2;->h:Ljava/lang/String;

    if-eqz v4, :cond_11

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_11

    const-string v4, "CustomerTag"

    iget-object v5, p0, Lux2;->h:Ljava/lang/String;

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_11
    iget-object v4, p0, Lux2;->i:Ljava/lang/String;

    if-eqz v4, :cond_12

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_12

    const-string v4, "CustomerID"

    iget-object v5, p0, Lux2;->i:Ljava/lang/String;

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    :cond_12
    :try_start_9
    invoke-static {}, LbA2;->A()LbA2;

    move-result-object v4

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const-string v6, "F_PM_TOTAL_ACTIVE_TIME"

    monitor-enter v4
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6

    :try_start_a
    invoke-virtual {v4, v5}, LbA2;->D(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v4, v5}, LbA2;->B(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v8, v6}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, LbA2;->F(Landroid/content/Context;Ljava/lang/String;)V

    const-string v5, "F_PM_TOTAL_ACTIVE_TIME"

    iget-object v6, v4, LbA2;->a:Ljava/lang/Object;

    check-cast v6, Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v6, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :try_start_b
    monitor-exit v4

    if-eqz v7, :cond_13

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    long-to-float v4, v4

    const/high16 v5, 0x447a0000    # 1000.0f

    div-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    if-lez v4, :cond_13

    const-string v5, "TotalActiveTime"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_10

    :catch_6
    move-exception v4

    goto :goto_f

    :catchall_0
    move-exception v5

    :try_start_c
    monitor-exit v4
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    :try_start_d
    throw v5
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6

    :goto_f
    :try_start_e
    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_13
    :goto_10
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v4

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lbz2;->u(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v4

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v5}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v5

    invoke-virtual {v5}, Lxw2;->g()Z

    move-result v5

    if-eqz v5, :cond_14

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v5, v3, v2}, LBz2;->b(Landroid/content/Context;Landroid/location/Location;Lorg/json/JSONObject;)V

    :cond_14
    if-eqz v4, :cond_15

    const-string v3, "PhoneCount"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_15
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "DefaultSubId"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "DefaultDataSubId"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v3}, LSw2;->P(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_16

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_16

    const-string v4, "WifiBssid"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_5

    :cond_16
    :try_start_f
    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    const-string v4, "connectivity"

    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/net/ConnectivityManager;

    invoke-virtual {v3}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v3

    if-eqz v3, :cond_17

    const-string v4, "DownstreamBandwidth"

    invoke-virtual {v3}, Landroid/net/NetworkCapabilities;->getLinkDownstreamBandwidthKbps()I

    move-result v5

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v4, "UpstreamBandwidth"

    invoke-virtual {v3}, Landroid/net/NetworkCapabilities;->getLinkUpstreamBandwidthKbps()I

    move-result v3

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_7

    :catch_7
    :cond_17
    :try_start_10
    iget-object v3, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v3, v2}, LSw2;->p(Landroid/content/Context;Lorg/json/JSONObject;)V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v3

    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v3

    invoke-static {v3}, LSw2;->d(Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "OverrideNetworkType"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "isVpnActive"

    invoke-static {}, LSw2;->s()Z

    move-result v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "UserID"

    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->v()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "MSISDN"

    iget-object v4, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->u()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "SDK"

    const-string v4, "4.2.299"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "App"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "|"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v5}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "UniqueID"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Brand"

    sget-object v3, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Device"

    sget-object v3, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Hardware"

    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "BuildId"

    sget-object v3, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Manufacturer"

    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "Model"

    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "OSVersion"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "|"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "OS"

    invoke-static {}, LSw2;->y()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_5

    goto :goto_12

    :goto_11
    :try_start_11
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_12
    const-string v1, "Location"

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-static {v2}, LSw2;->l(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lux2;->a(Ljava/lang/String;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_0

    goto :goto_14

    :goto_13
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_18
    :goto_14
    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v1

    invoke-virtual {v1}, LTz2;->g()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, Lux2;->m:J

    iput-boolean v0, p0, Lux2;->l:Z

    return-void
.end method

.method public final onLooperPrepared()V
    .locals 9

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v0

    iput-object v0, p0, Lux2;->d:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    new-instance v0, LRw2;

    iget-object v1, p0, Lux2;->c:Landroid/content/Context;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, LRw2;-><init>(I)V

    const/4 v2, 0x0

    iput-object v2, v0, LRw2;->b:Ljava/lang/Object;

    const-wide/16 v3, -0x1

    iput-wide v3, v0, LRw2;->c:J

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iput-object v5, v0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    invoke-virtual {v0}, LRw2;->d()V

    iput-object v0, p0, Lux2;->k:LRw2;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LRw2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x0

    invoke-direct {v1, v5, v6}, LRw2;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LRw2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x4

    invoke-direct {v1, v6}, LRw2;-><init>(I)V

    iput-wide v3, v1, LRw2;->c:J

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v1, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, v1, LRw2;->b:Ljava/lang/Object;

    invoke-virtual {v1}, LRw2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LRw2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x3

    invoke-direct {v1, v6}, LRw2;-><init>(I)V

    iput-object v2, v1, LRw2;->b:Ljava/lang/Object;

    iput-wide v3, v1, LRw2;->c:J

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v1, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    invoke-virtual {v1}, LRw2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LQx2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x1

    invoke-direct {v1, v5, v6}, LQx2;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LQx2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-direct {v1}, LQx2;-><init>()V

    iput-object v2, v1, LQx2;->b:Landroid/location/Location;

    iput-wide v3, v1, LQx2;->e:J

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v1, LQx2;->f:Ljava/util/HashMap;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, v1, LQx2;->c:Ljava/lang/Object;

    invoke-virtual {v1}, LQx2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LxA2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-direct {v1, v5}, LxA2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LRw2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x1

    invoke-direct {v1, v5, v6}, LRw2;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LVz2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v1, LVz2;->a:Ljava/util/HashMap;

    iput-wide v3, v1, LVz2;->b:J

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    invoke-virtual {v1}, LVz2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LQx2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    const/4 v6, 0x2

    invoke-direct {v1, v5, v6}, LQx2;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LmA2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LmA2;->l:Landroid/location/Location;

    iput-object v2, v1, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    const/4 v6, 0x1

    iput-boolean v6, v1, LmA2;->p:Z

    const/4 v6, 0x0

    iput v6, v1, LmA2;->q:I

    iput-wide v3, v1, LmA2;->r:J

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, v1, LmA2;->a:Landroid/content/Context;

    invoke-virtual {v1}, LmA2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, LsA2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LsA2;->b:Landroid/location/Location;

    iput-wide v3, v1, LsA2;->d:J

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, v1, LsA2;->a:Landroid/content/Context;

    invoke-virtual {v1}, LsA2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->p:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    new-instance v1, Lwy2;

    iget-object v5, p0, Lux2;->c:Landroid/content/Context;

    sget-object v6, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->v:Ljava/lang/Integer;

    sget-object v7, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->u:Ljava/lang/Long;

    sget-object v8, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->t:Ljava/lang/String;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-wide v3, v1, Lwy2;->a:J

    const/16 v3, 0xa

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v1, Lwy2;->e:Ljava/lang/Integer;

    const-wide/16 v3, 0x64

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v1, Lwy2;->f:Ljava/lang/Long;

    iput-object v2, v1, Lwy2;->h:Ljava/lang/Long;

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    iput-object v6, v1, Lwy2;->e:Ljava/lang/Integer;

    iput-object v7, v1, Lwy2;->f:Ljava/lang/Long;

    iput-object v8, v1, Lwy2;->g:Ljava/lang/String;

    invoke-virtual {v1}, Lwy2;->d()V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v0, p0, Lux2;->b:Ljava/util/ArrayList;

    iget-object v1, p0, Lux2;->k:LRw2;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-boolean v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->q:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    invoke-virtual {v0}, Lxw2;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    const/16 v1, 0x64

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    int-to-double v0, v0

    sget-object v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->r:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    mul-double/2addr v2, v4

    cmpg-double v0, v0, v2

    if-gez v0, :cond_1

    iget-object v0, p0, Lux2;->c:Landroid/content/Context;

    invoke-static {v0}, LBz2;->a(Landroid/content/Context;)LBz2;

    move-result-object v0

    invoke-virtual {v0}, LBz2;->e()V

    :cond_1
    invoke-virtual {p0}, Lux2;->b()V

    new-instance v0, LL6;

    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v1

    const/4 v2, 0x5

    invoke-direct {v0, p0, v1, v2}, LL6;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object v0, p0, Lux2;->a:LL6;

    return-void
.end method
